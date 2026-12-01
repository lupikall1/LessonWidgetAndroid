views.setTextViewText(R.id.subject, selected?.name ?: "Уроки закончились")
                views.setTextViewText(
                    R.id.room,
                    selected?.let {
                        if (it.room.isBlank()) "" else "Каб. ${it.room}"
                    } ?: ""
                )
                views.setTextViewText(
                    R.id.time,
                    selected?.let { "${it.start} – ${it.end}" } ?: "—"
                )
                views.setTextViewText(R.id.day, title)

                val upcoming = today
                    .filter { minutes(it.start) > now }
                    .take(5)
                    .joinToString("\n\n") {
                        "${it.name}\n${it.start}–${it.end} • каб. ${it.room}"
                    }

                views.setTextViewText(
                    R.id.upcoming,
                    if (upcoming.isBlank()) "Больше уроков нет" else upcoming
                )
            }

            val dark = prefs.getBoolean("dark", true)
            val background = if (dark) {
                Color.rgb(38, 40, 50)
            } else {
                Color.rgb(235, 239, 245)
            }

            val foreground = if (dark) Color.WHITE else Color.BLACK

            views.setInt(
                R.id.card,
                "setBackgroundColor",
                background
            )
            views.setTextColor(R.id.subject, foreground)
            views.setTextColor(R.id.room, foreground)
            views.setTextColor(R.id.time, foreground)
            views.setTextColor(R.id.day, foreground)
            views.setTextColor(R.id.upcoming, foreground)

            val launch = context.packageManager
                .getLaunchIntentForPackage(context.packageName)

            if (launch != null) {
                val pending = android.app.PendingIntent.getActivity(
                    context,
                    0,
                    launch,
                    android.app.PendingIntent.FLAG_UPDATE_CURRENT or
                            android.app.PendingIntent.FLAG_IMMUTABLE
                )
                views.setOnClickPendingIntent(R.id.card, pending)
            }

            manager.updateAppWidget(id, views)
        }
    }
}
