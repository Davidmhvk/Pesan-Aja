package lat.pam.pesanaja

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.RadioGroup
import android.widget.Toast
import android.widget.RadioButton
import androidx.appcompat.app.AppCompatActivity


class MenuActivity : AppCompatActivity() {
    private lateinit var radioGroup: RadioGroup
    private lateinit var btnKirim: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_menu)

        radioGroup = findViewById(R.id.radioGroupMakanan)
        btnKirim = findViewById(R.id.btnPesan)

        btnKirim.setOnClickListener {
            val checkedId = radioGroup.checkedRadioButtonId

            if (checkedId == -1) {
                Toast.makeText(this, "Pilih makanan dulu!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val radioButton = findViewById<RadioButton>(checkedId)
            val pilihan = radioButton.text.toString()

            val intent = Intent(this, OrderActivity::class.java)
            intent.putExtra("PESANAN", pilihan)
            startActivity(intent)
        }
    }
}