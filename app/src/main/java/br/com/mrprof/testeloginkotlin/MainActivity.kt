package br.com.mrprof.testeloginkotlin

import android.os.Bundle
import android.webkit.WebChromeClient
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import br.com.mrprof.testeloginkotlin.databinding.ActivityMainBinding
import com.google.android.gms.auth.api.signin.GoogleSignInClient

class MainActivity : AppCompatActivity() {

    private lateinit var bindig: ActivityMainBinding;
    private lateinit var googleSingInCliente: GoogleSignInClient;

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        bindig = ActivityMainBinding.inflate(layoutInflater)

        val view = bindig.root

        setContentView(view)

        val textBotaoLogar = bindig.btnLogarGoogle.getChildAt(0) as TextView;
        textBotaoLogar.text = "Login com o Google"

//        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
//            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
//            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
//            insets
//        }
    }
}