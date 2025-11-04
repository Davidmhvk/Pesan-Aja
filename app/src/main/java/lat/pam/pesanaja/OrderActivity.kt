package lat.pam.pesanaja

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class OrderActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_order)

        val btnKirim = findViewById<Button>(R.id.btnKirim)

        btnKirim.setOnClickListener {
            val intent = Intent(this, DeliveryActivity::class.java)
            startActivity(intent)
        }

        val makanan = intent.getStringExtra("PESANAN_MAKANAN")
        val minuman = intent.getStringExtra("PESANAN_MINUMAN")

        val textPesanan = findViewById<TextView>(R.id.textpesanan)

        textPesanan.text = "Pesanan Anda:\n\n🍽 Makanan: $makanan\n🥤 Minuman: $minuman"
    }
}