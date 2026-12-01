prefs().edit().putString("day_$day", updated).apply()
                        showLessons(day)
                        LessonWidget.refresh(this@MainActivity)
                    }
                })
                list.addView(row)
            }
        }
    }

    private fun addLesson() {
        val day = dayPicker.selectedItemPosition
        val name = EditText(this).apply { hint = "Название урока" }
        val room = EditText(this).apply { hint = "Кабинет" }
        val start = EditText(this).apply { hint = "Начало, например 08:30" }
        val end = EditText(this).apply { hint = "Конец, например 09:15" }

        val layout = LinearLayout(this).apply {
            orientation = LinearLayout.VERTICAL
            addView(name)
            addView(room)
            addView(start)
            addView(end)
        }

        AlertDialogHelper.show(this, layout) {
            val n = name.text.toString().trim()
            val r = room.text.toString().trim()
            val s = start.text.toString().trim()
            val e = end.text.toString().trim()
            if (n.isNotEmpty() && r.isNotEmpty() &&
                s.matches(Regex("\\d{1,2}:\\d{2}")) &&
                e.matches(Regex("\\d{1,2}:\\d{2}"))) {
                val old = prefs().getString("day_$day", "") ?: ""
                val updated = (old.lines().filter { it.isNotBlank() } +
                    "$n|$s|$e|$r").joinToString("\n")
                prefs().edit().putString("day_$day", updated).apply()
                showLessons(day)
                LessonWidget.refresh(this)
            } else {
                Toast.makeText(this, "Проверь данные урока", Toast.LENGTH_SHORT).show()
            }
        }
    }
}

object AlertDialogHelper {
    fun show(activity: Activity, view: View, onSave: () -> Unit) {
        android.app.AlertDialog.Builder(activity)
            .setTitle("Новый урок")
            .setView(view)
            .setPositiveButton("Добавить") { _, _ -> onSave() }
            .setNegativeButton("Отмена", null)
            .show()
    }
}
