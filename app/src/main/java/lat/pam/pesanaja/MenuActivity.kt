package lat.pam.pesanaja

import android.content.Intent
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MenuActivity : AppCompatActivity() {

    private lateinit var radioGroupMakanan: RadioGroup
    private lateinit var radioGroupMinuman: RadioGroup
    private lateinit var btnKirim: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_menu)

        radioGroupMakanan = findViewById(R.id.radioGroupMakanan)
        radioGroupMinuman = findViewById(R.id.radioGroupMinuman)
        btnKirim = findViewById(R.id.btnPesan)

        btnKirim.setOnClickListener {
            val idMakanan = radioGroupMakanan.checkedRadioButtonId
            val idMinuman = radioGroupMinuman.checkedRadioButtonId

            if (idMakanan == -1) {
                Toast.makeText(this, "Pilih makanan dulu!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            if (idMinuman == -1) {
                Toast.makeText(this, "Pilih minuman dulu!", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }

            val namaMakanan = findViewById<RadioButton>(idMakanan).text.toString()
            val namaMinuman = findViewById<RadioButton>(idMinuman).text.toString()

            val intent = Intent(this, OrderActivity::class.java)
            intent.putExtra("PESANAN_MAKANAN", namaMakanan)
            intent.putExtra("PESANAN_MINUMAN", namaMinuman)
            startActivity(intent)
        }
    }
}