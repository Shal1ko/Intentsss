package com.shal1ko.intentsss;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    Button fin;
    EditText firstName, lastName, phoneNumber, email;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        fin=findViewById(R.id.finishButton);
        firstName=findViewById(R.id.firstname);
        lastName=findViewById(R.id.lastname);
        phoneNumber=findViewById(R.id.phoneNum);
        email=findViewById(R.id.emailAddr);

        fin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent i = new Intent(getApplicationContext(), MainActivity2.class);
                i.putExtra("firstName", firstName.getText().toString());
                i.putExtra("lastName", lastName.getText().toString());
                i.putExtra("phoneNumber", phoneNumber.getText().toString());
                i.putExtra("email", email.getText().toString());
                startActivity(i);
            }
        });

    }
}