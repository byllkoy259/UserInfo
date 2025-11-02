package vn.edu.hust.userinfo

import android.graphics.Color
import android.graphics.drawable.Drawable
import android.os.Bundle
import android.view.View
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    // Khai báo các View (Đối tượng giao diện)
    private lateinit var firstNameText: EditText
    private lateinit var lastNameText: EditText
    private lateinit var genderGroup: RadioGroup
    private lateinit var birthdayText: EditText
    private lateinit var birthdaySelectButton: Button
    private lateinit var calendarView: CalendarView
    private lateinit var addressText: EditText
    private lateinit var emailText: EditText
    private lateinit var checkBox: CheckBox
    private lateinit var registerButton: Button
    private lateinit var genderLabel: TextView

    private var defaultEditTextBackground: Drawable? = null
    private var defaultLabelColor: Int = 0

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_main)

        firstNameText = findViewById(R.id.firstNameText)
        lastNameText = findViewById(R.id.lastNameText)
        genderGroup = findViewById(R.id.genderGroup)
        birthdayText = findViewById(R.id.birthdayText)
        birthdaySelectButton = findViewById(R.id.birthdaySelectButton)
        calendarView = findViewById(R.id.calendarView)
        addressText = findViewById(R.id.addressText)
        emailText = findViewById(R.id.emailText)
        checkBox = findViewById(R.id.checkBox)
        registerButton = findViewById(R.id.registerButton)
        genderLabel = findViewById(R.id.genderLabel)

        defaultEditTextBackground = firstNameText.background
        defaultLabelColor = checkBox.textColors.defaultColor

        birthdaySelectButton.setOnClickListener {
            if (calendarView.visibility == View.GONE) {
                calendarView.visibility = View.VISIBLE
            } else {
                calendarView.visibility = View.GONE
            }
        }

        // Xử lý khi người dùng chọn ngày trên CalendarView
        calendarView.setOnDateChangeListener { view, year, month, dayOfMonth ->
            val selectedDate = "$dayOfMonth/${month + 1}/$year"
            birthdayText.setText(selectedDate)
            calendarView.visibility = View.GONE
        }

        registerButton.setOnClickListener {
            if (validateForm()) {
                Toast.makeText(this, "Registration Successful!", Toast.LENGTH_SHORT).show()
            } else {
                Toast.makeText(this, "Please fill all required fields.", Toast.LENGTH_SHORT).show()
            }
        }
    }

    private fun validateForm(): Boolean {
        var isValid = true

        // Kiểm tra First Name
        if (firstNameText.text.isBlank()) {
            firstNameText.setBackgroundColor(Color.RED)
            isValid = false
        } else {
            firstNameText.background = defaultEditTextBackground
        }

        // Kiểm tra Last Name
        if (lastNameText.text.isBlank()) {
            lastNameText.setBackgroundColor(Color.RED)
            isValid = false
        } else {
            lastNameText.background = defaultEditTextBackground
        }

        // Kiểm tra Gender
        if (genderGroup.checkedRadioButtonId == -1) {
            genderLabel.setTextColor(Color.RED)
            isValid = false
        } else {
            genderLabel.setTextColor(defaultLabelColor)
        }

        // Kiểm tra Birthday
        if (birthdayText.text.isBlank()) {
            birthdayText.setBackgroundColor(Color.RED)
            isValid = false
        } else {
            birthdayText.background = defaultEditTextBackground
        }

        // Kiểm tra Address
        if (addressText.text.isBlank()) {
            addressText.setBackgroundColor(Color.RED)
            isValid = false
        } else {
            addressText.background = defaultEditTextBackground
        }

        // Kiểm tra Email
        if (emailText.text.isBlank()) {
            emailText.setBackgroundColor(Color.RED)
            isValid = false
        } else {
            emailText.background = defaultEditTextBackground
        }

        // Kiểm tra Terms of Use
        if (!checkBox.isChecked) {
            checkBox.setTextColor(Color.RED)
            isValid = false
        } else {
            checkBox.setTextColor(defaultLabelColor)
        }

        return isValid
    }
}