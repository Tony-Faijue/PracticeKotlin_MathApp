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

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        //inflate the layout set the content view of the activity
        setContentView(R.layout.activity_main)

        //initialize UI Components
        val input1: EditText = findViewById(R.id.input_1)
        val input2: EditText = findViewById(R.id.input_2)
        val addBtn: Button = findViewById(R.id.add_btn)
        val subBtn: Button = findViewById(R.id.sub_btn)
        val muxBtn: Button = findViewById(R.id.mux_btn)
        val divBtn: Button = findViewById(R.id.div_btn)

        val result: TextView = findViewById(R.id.result_output)

        //Add button onclick listeners
        addBtn.setOnClickListener(){
            val num1: Double = input1.text.toString().toDouble()
            val num2: Double = input2.text.toString().toDouble()
            val sum: Double = num1 + num2
            result.setText(sum.toString())
        }
        subBtn.setOnClickListener(){
            val num1: Double = input1.text.toString().toDouble()
            val num2: Double = input2.text.toString().toDouble()
            val sum: Double = num1 - num2
            result.setText(sum.toString())
        }
        muxBtn.setOnClickListener(){
            val num1: Double = input1.text.toString().toDouble()
            val num2: Double = input2.text.toString().toDouble()
            val sum: Double = num1 * num2
            result.setText(sum.toString())
        }
        divBtn.setOnClickListener(){
            val num1: Double = input1.text.toString().toDouble()
            val num2: Double = input2.text.toString().toDouble()
            val sum: Double = num1 / num2
            result.setText(sum.toString())
        }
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