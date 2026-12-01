package com.example.lessonwidget

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.*

class MainActivity : Activity() {
    private val days = arrayOf("Понедельник", "Вторник", "Среда", "Четверг", "Пятница", "Суббота", "Воскресенье")
    private lateinit var editor: EditText
    private lateinit var picker: Spinner
    private var loading = false
    private val sample = arrayOf(
        "История|8:30|9:10|55\nАлгебра|9:20|10:00|3\nИЗО|10:20|11:00|30\nАнглийский|11:20|12:00|46",
        "", "", "", "", "", ""
    )
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val prefs = getSharedPreferences("schedule", 0)
        val root = LinearLayout(this).apply { orientation = LinearLayout.VERTICAL; setPadding(24,24,24,24); setBackgroundColor(Color.rgb(20,20,20)) }
        fun label(text:String, size:Float=16f) = TextView(this).apply { this.text=text; textSize=size; setTextColor(Color.WHITE) }
        root.addView(label("Расписание",26f))
        root.addView(label("Заполняй уроки построчно: Предмет|Начало|Конец|Кабинет\nПример: Алгебра|9:20|10:00|3",14f).apply { setPadding(0,12,0,16) })
        picker = Spinner(this)
        picker.adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, days)
        root.addView(picker)
        editor = EditText(this).apply { setTextColor(Color.WHITE); setHintTextColor(Color.GRAY); setHint("Предмет|8:30|9:10|кабинет"); gravity=Gravity.TOP; minLines=8; inputType=android.text.InputType.TYPE_CLASS_TEXT or android.text.InputType.TYPE_TEXT_FLAG_MULTI_LINE; setPadding(12,12,12,12) }
        root.addView(editor, LinearLayout.LayoutParams(-1,0,1f))
        loading = true
        picker.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
            override fun onNothingSelected(parent:AdapterView<*>?) {}
            override fun onItemSelected(parent:AdapterView<*>?, view:android.view.View?, position:Int, id:Long) { if(!loading) loadDay(position) }
        }
        loadDay(0); loading=false
        root.addView(Button(this).apply { text="Сохранить этот день"; setOnClickListener { saveDay(picker.selectedItemPosition); Toast.makeText(this@MainActivity,"Сохранено",Toast.LENGTH_SHORT).show() } })
        root.addView(Button(this).apply { text="Сохранить всё и обновить виджет"; setOnClickListener { saveDay(picker.selectedItemPosition); LessonWidget.refresh(this@MainActivity); Toast.makeText(this@MainActivity,"Виджет обновлён",Toast.LENGTH_SHORT).show() } })
        root.addView(label("Добавь виджет: удерживай пустое место на рабочем столе → Виджеты → Расписание.",13f).apply { setPadding(0,16,0,0) })
        setContentView(root)
    }
    private fun loadDay(day:Int) { val prefs=getSharedPreferences("schedule",0); editor.setText(prefs.getString("day_$day", sample.getOrElse(day){""}) ?: "") }
    private fun saveDay(day:Int) { getSharedPreferences("schedule",0).edit().putString("day_$day",editor.text.toString()).apply() }
}
