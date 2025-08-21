package com.jjmobile.cryptbox

import android.annotation.SuppressLint
import android.content.ClipData
import android.content.ClipboardManager
import android.content.Context
import android.os.Build
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.ImageButton
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.annotation.RequiresApi
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.jjmobile.cryptbox.databinding.ActivityGenerateKeyBinding
import java.security.SecureRandom
import kotlin.io.encoding.Base64

class GenerateKeyActivity : AppCompatActivity() {
    private lateinit var binding: ActivityGenerateKeyBinding
    @RequiresApi(Build.VERSION_CODES.O)
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityGenerateKeyBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.generateKeyBtn.setOnClickListener {
            if(binding.labelInput.text.isEmpty()){
                Toast.makeText(applicationContext, "Crie um apelido para a chave", Toast.LENGTH_LONG).show()
            }else{
                val key: String = generateKey()
                showDialog(key)
            }
        }
    }

    @RequiresApi(Build.VERSION_CODES.O)
    fun generateKey(size: Int = 100): String{
        val random = SecureRandom()
        val chave = ByteArray(size)
        random.nextBytes(chave)
        return chave.joinToString("") { "%02x".format(it) }
    }

    @SuppressLint("MissingInflatedId")
    fun showDialog(key: String){
        val builder = AlertDialog.Builder(this)
        val view = layoutInflater.inflate(R.layout.key_dialog, null)
        val closeBtn = view.findViewById<ImageButton>(R.id.closeKeyDialogBtn)
        val copyBtn = view.findViewById<Button>(R.id.copyGeneratedKeyBtn)
        val generatedKeyEdit = view.findViewById<EditText>(R.id.generatedKeyEdit)
        builder.setView(view)
        val dialog: AlertDialog = builder.create()

        generatedKeyEdit.setText(key)
        closeBtn.setOnClickListener {
            dialog.dismiss()
        }
        copyBtn.setOnClickListener {
            val clipboarManager = getSystemService(Context.CLIPBOARD_SERVICE) as ClipboardManager
            val clipData = ClipData.newPlainText("key", key)
            clipboarManager.setPrimaryClip(clipData)
            Toast.makeText(applicationContext, "Chave copiada", Toast.LENGTH_LONG).show()
        }
        dialog.show()
    }
}