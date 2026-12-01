package com.example.lessonwidget

import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProvider
import android.content.ComponentName
import android.content.Context
import android.content.Intent
import android.widget.RemoteViews
import java.util.Calendar

private data class Lesson(val name:String,val start:String,val end:String,val room:String)
class LessonWidget: AppWidgetProvider() {
 override fun onUpdate(context:Context, manager:AppWidgetManager, ids:IntArray) { ids.forEach { update(context,manager,it) } }
 override fun onReceive(context:Context,intent:Intent) { super.onReceive(context,intent); if(intent.action=="com.example.lessonwidget.UPDATE") refresh(context) }
 companion object {
  fun refresh(context:Context) { val m=AppWidgetManager.getInstance(context); m.getAppWidgetIds(ComponentName(context,LessonWidget::class.java)).forEach{update(context,m,it)} }
  private fun toMin(s:String):Int { val p=s.trim().split(":"); return p[0].toInt()*60+p[1].toInt() }
  private fun dayIndex(c:Calendar):Int = if(c.get(Calendar.DAY_OF_WEEK)==Calendar.SUNDAY) 6 else c.get(Calendar.DAY_OF_WEEK)-2
  private fun parse(raw:String):List<Lesson> = raw.lines().mapNotNull { line -> val p=line.trim().split("|"); if(p.size>=3 && p[0].isNotBlank()) try { Lesson(p[0].trim(),p[1].trim(),p[2].trim(),p.getOrElse(3){""}.trim()) } catch(e:Exception){null} else null }.sortedBy{toMin(it.start)}
  private fun update(ctx:Context,m:AppWidgetManager,id:Int) {
   val v=RemoteViews(ctx.packageName,R.layout.widget_layout); val prefs=ctx.getSharedPreferences("schedule",0); val c=Calendar.getInstance(); val day=dayIndex(c); val now=c.get(Calendar.HOUR_OF_DAY)*60+c.get(Calendar.MINUTE)
   val today=parse(prefs.getString("day_$day",null) ?: if(day==0) "История|8:30|9:10|55\nАлгебра|9:20|10:00|3\nИЗО|10:20|11:00|30" else "")
   val candidates=today.filter{toMin(it.start)>now}
   var main=candidates.firstOrNull(); var rest=candidates.drop(1)
   var label="Сегодня"
   if(main==null){ val nextDay=(day+1)%7; val tomorrow=parse(prefs.getString("day_$nextDay",null) ?: ""); main=tomorrow.firstOrNull(); rest=tomorrow.drop(1); label="Завтра" }
   if(main==null){v.setTextViewText(R.id.subject,"Расписание пусто");v.setTextViewText(R.id.room,"Открой приложение");v.setTextViewText(R.id.time,"—");v.setTextViewText(R.id.day,"Настрой уроки");v.setTextViewText(R.id.upcoming,"Добавь расписание на день")}
   else { v.setTextViewText(R.id.subject,main.name); v.setTextViewText(R.id.room,if(main.room.isEmpty())"" else "каб. ${main.room}");v.setTextViewText(R.id.time,"${main.start} – ${main.end}");v.setTextViewText(R.id.day,label); val lines=rest.take(3).joinToString("\n\n"){ "${it.name}\n${it.start} • ${if(it.room.isEmpty()) "" else "каб. ${it.room}"}" }; v.setTextViewText(R.id.upcoming,if(lines.isBlank())"Больше уроков нет" else lines) }
   val launch=ctx.packageManager.getLaunchIntentForPackage(ctx.packageName); if(launch!=null){ val pi=android.app.PendingIntent.getActivity(ctx,0,launch,android.app.PendingIntent.FLAG_UPDATE_CURRENT or android.app.PendingIntent.FLAG_IMMUTABLE); v.setOnClickPendingIntent(R.id.card,pi) }
   m.updateAppWidget(id,v)
  }
 }
}
