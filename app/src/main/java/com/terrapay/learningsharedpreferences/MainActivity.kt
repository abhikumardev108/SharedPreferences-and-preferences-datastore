package com.terrapay.learningsharedpreferences

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import com.terrapay.learningsharedpreferences.preferencesDatastore.MainScreen
import com.terrapay.learningsharedpreferences.preferencesDatastore.PrefUtils
import com.terrapay.learningsharedpreferences.ui.theme.LearningSharedPreferencesTheme


class MainActivity : ComponentActivity() {

    private val prefUtils by lazy {
        PrefUtils(this)
    }


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LearningSharedPreferencesTheme {

                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    MainScreen(modifier = Modifier.padding(innerPadding), prefUtils)
                }
            }


            /*


            val masterKey = MasterKey.Builder(this)
                .setKeyScheme(MasterKey.KeyScheme.AES256_GCM)
                .build()


            val encryptedSharedPreferences = EncryptedSharedPreferences.create(
                this,
                "my-enc-prefs",
                masterKey,
                EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_SIV,
                EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM
            )



//                val preferences = getSharedPreferences("my-prefs", MODE_PRIVATE)


            val editor = encryptedSharedPreferences.edit()
            editor.putString("email", "abhik@gmail.com")
            editor.putString("password", "Abhi@#12345")
            editor.putInt("age", 23)
            editor.apply()


            Log.d("TAGSDFGH", "${encryptedSharedPreferences.getString("email", "N/A")}")

            Log.d("TAGSDFGH", "${encryptedSharedPreferences.getString("password", "N/A")}")

            Log.d("TAGSDFGH", "${encryptedSharedPreferences.getInt("age", -1)}")

             */

        }
    }
}
