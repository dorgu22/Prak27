package com.example.prak27

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.prak27.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    private val bigText = """
        Сегодня 12.03.2024 я пошёл гулять в парк. Время было 14:35, светило солнце.
        Мы договорились встретиться с другом в 15:00. Но он пришёл только в 15:47.

        Ребёнок ответил на звонок так: "Алё", "Да?", "Кто это?", "Мама занята!", "Папы нет дома!",
        "Я не знаю!", "Перезвоните позже", "Сейчас подойду", "Ща позову!", "Аллёоо?"

        В тексте также есть слова: бег, бегу, бегут, бегал, бегающий, перебегать.
        Некоторые слова длиннее пяти символов: состояние, информация, природа, значение.

        Также встречаются даты: 01.01.2000, 29/11/1999, 2024-12-03.
        И время: 03:15, 7:05, 23:59, 00:00.
    """.trimIndent()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.textView.text = bigText

        binding.btnCheckWord.setOnClickListener {
            val word = "парк"
            val regex = Regex("\\b$word\\b", RegexOption.IGNORE_CASE)
            binding.resultView.text =
                if (regex.containsMatchIn(bigText)) "Слово '$word' найдено"
                else "Слово '$word' НЕ найдено"
        }

        binding.btnCheckWordEndings.setOnClickListener {
            val root = "бег"
            val regex = Regex("$root[а-яА-Я]*")
            val matches = regex.findAll(bigText).map { it.value }.toSet()

            binding.resultView.text =
                if (matches.isNotEmpty()) "Найдены слова: $matches"
                else "Не найдено ни одного"
        }

        binding.btnSameRoot.setOnClickListener {
            val root = "бег"
            val regex = Regex("$root[а-яА-Я]*")
            val matches = regex.findAll(bigText).map { it.value }.toList()
            binding.resultView.text = "Слова с корнем '$root': $matches"
        }

        binding.btnLongWords.setOnClickListener {
            val regex = Regex("\\b[a-zA-Zа-яА-Я]{6,}\\b")
            val count = regex.findAll(bigText).count()
            binding.resultView.text = "Количество длинных слов: $count"
        }

        binding.btnFindDates.setOnClickListener {
            val regex = Regex(
                "\\b\\d{2}[./-]\\d{2}[./-]\\d{4}\\b|\\b\\d{4}-\\d{2}-\\d{2}\\b"
            )
            val dates = regex.findAll(bigText).map { it.value }.toList()
            binding.resultView.text = "Найденные даты: $dates"
        }

        binding.btnFindTime.setOnClickListener {
            val regex = Regex("\\b([01]?\\d|2[0-3]):[0-5]\\d\\b")
            val times = regex.findAll(bigText).map { it.value }.toList()
            binding.resultView.text = "Найденное время: $times"
        }

        binding.btnSplitText.setOnClickListener {
            val word = "время"
            val parts = bigText.split(Regex(word, RegexOption.IGNORE_CASE))
            binding.resultView.text = "Текст разделён на ${parts.size} частей:\n$parts"
        }

        binding.btnChildAnswers.setOnClickListener {
            val childPatterns = listOf(
                "алё", "аллё", "да", "кто это", "мама занята",
                "папы нет дома", "перезвоните", "не знаю", "ща позову",
                "сейчас подойду"
            )

            val regex = Regex(childPatterns.joinToString("|"), RegexOption.IGNORE_CASE)

            val answers = regex.findAll(bigText).map { it.value }.toList()

            binding.resultView.text = "Ответы ребёнка: $answers"
        }
    }
}