import android.os.Bundle
import android.view.View
import android.widget.Button
import android.widget.CheckBox
import android.widget.LinearLayout
import android.widget.SeekBar
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.example.myapplication.R
class MainActivity : AppCompatActivity() {

    // Объявляем ссылки на элементы интерфейса
    private lateinit var tvLengthLabel: TextView
    private lateinit var sbLength: SeekBar
    private lateinit var tvCountLabel: TextView
    private lateinit var sbCount: SeekBar
    private lateinit var cbLower: CheckBox
    private lateinit var cbUpper: CheckBox
    private lateinit var cbDigits: CheckBox
    private lateinit var cbSpecial: CheckBox
    private lateinit var btnGenerate: Button
    private lateinit var tvError: TextView
    private lateinit var tvResultLabel: TextView
    private lateinit var llPasswords: LinearLayout

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Связываем переменные с элементами из XML по их ID
        tvLengthLabel = findViewById(R.id.tvLengthLabel)
        sbLength = findViewById(R.id.sbLength)
        tvCountLabel = findViewById(R.id.tvCountLabel)
        sbCount = findViewById(R.id.sbCount)
        cbLower = findViewById(R.id.cbLower)
        cbUpper = findViewById(R.id.cbUpper)
        cbDigits = findViewById(R.id.cbDigits)
        cbSpecial = findViewById(R.id.cbSpecial)
        btnGenerate = findViewById(R.id.btnGenerate)
        tvError = findViewById(R.id.tvError)
        tvResultLabel = findViewById(R.id.tvResultLabel)
        llPasswords = findViewById(R.id.llPasswords)

        // Слушатель для ползунка длины пароля
        sbLength.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(seekBar: SeekBar?, progress: Int, fromUser: Boolean) {
                tvLengthLabel.text = "Длина пароля: $progress (6-20)"
            }
            override fun onStartTrackingTouch(seekBar: SeekBar?) {}
            override fun onStopTrackingTouch(seekBar: SeekBar?) {}
        })

        // Слушатель для ползунка количества паролей
        sbCount.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            override fun onProgressChanged(seekBar: SeekBar?, progress: Int, fromUser: Boolean) {
                tvCountLabel.text = "Количество паролей: $progress (1-15)"
            }
            override fun onStartTrackingTouch(seekBar: SeekBar?) {}
            override fun onStopTrackingTouch(seekBar: SeekBar?) {}
        })

        // Обработчик нажатия на кнопку "Сгенерировать"
        btnGenerate.setOnClickListener {
            val length = sbLength.progress
            val count = sbCount.progress
            val useLower = cbLower.isChecked
            val useUpper = cbUpper.isChecked
            val useDigits = cbDigits.isChecked
            val useSpecial = cbSpecial.isChecked

            // Вызов бизнес-логики из класса PasswordGenerator
            val result = PasswordGenerator.generatePasswords(
                length, count, useLower, useUpper, useDigits, useSpecial
            )

            result.onSuccess { passwords ->
                // Если успех: скрываем ошибку, показываем результат
                tvError.visibility = View.GONE
                tvResultLabel.visibility = View.VISIBLE
                displayPasswords(passwords)
            }.onFailure { exception ->
                // Если ошибка (не выбраны типы символов): показываем ошибку, скрываем результат
                tvError.text = exception.message
                tvError.visibility = View.VISIBLE
                tvResultLabel.visibility = View.GONE
                llPasswords.removeAllViews()
            }
        }
    }

    // Метод для динамического добавления паролей на экран
    private fun displayPasswords(passwords: List<String>) {
        llPasswords.removeAllViews() // Очищаем старые пароли
        passwords.forEachIndexed { index, password ->
            val textView = TextView(this).apply {
                text = "Пароль ${index + 1}: $password"
                textSize = 16f
                setPadding(0, 8, 0, 8)
                setTextIsSelectable(true) // Позволяет пользователю выделять и копировать пароль
            }
            llPasswords.addView(textView)
        }
    }
}