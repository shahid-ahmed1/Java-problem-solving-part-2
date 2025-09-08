package com.shahid.problemsolvingpart2;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
  Button button;
  EditText userInput;
  TextView textView;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        button = findViewById(R.id.button);
        userInput = findViewById(R.id.userInput);
        textView = findViewById(R.id.textView);


        button.setOnClickListener(v -> {
            String stUserInput = userInput.getText().toString();
            if (stUserInput.length() >0 && stUserInput.length() < 4 ){

                Toast.makeText(this, "Please Enter valid a Year", Toast.LENGTH_SHORT).show();
            return;
            }

            if (stUserInput.length() > 0){
                int IntUserInput = Integer.parseInt(stUserInput);
                if (IntUserInput % 400 == 0){
                    textView.setText("This Year Leap Year");
                } else if (IntUserInput % 4 == 0 && IntUserInput % 100 != 0) {
                    textView.setText("This Year Leap Year");
                }
                else {
                    textView.setText("This Year Not Leap Year");
                }
            }
            else {
                Toast.makeText(this, "Please Enter a Year", Toast.LENGTH_SHORT).show();
            }

        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}