package com.example.mathapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.mathapp.ui.theme.MathAppTheme

class MainActivity : ComponentActivity() {
    private lateinit var input1: EditText
    private lateinit var input2: EditText
    private lateinit var addBtn: Button
    private lateinit var result: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        //inflate the layout set the content view of the activity
        setContentView(R.layout.activity_main)
        //initialize UI Components
        input1 = findViewById(R.id.input_1)
        input2 = findViewById(R.id.input_2)
        addBtn = findViewById(R.id.result_btn)
        result = findViewById(R.id.result_output)

        //Add button add click listener
        //add_btn.setOnClickListener(View v){}
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hello $name!",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    MathAppTheme {
        Greeting("Android")
    }
}