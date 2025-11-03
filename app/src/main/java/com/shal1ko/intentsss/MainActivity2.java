package com.shal1ko.intentsss;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity2 extends AppCompatActivity {

    TextView name, email, phoneNumber;
    Button callGuy, emailGuy;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main2);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        name = findViewById(R.id.nameTxt);
        email = findViewById(R.id.emailTxt);
        phoneNumber = findViewById(R.id.phoneNumTxt);
        callGuy = findViewById(R.id.callButton);
        emailGuy = findViewById(R.id.emailButton);

        Intent getter = getIntent();

        name.setText(name.getText() + getter.getStringExtra("firstName") + " " + getter.getStringExtra("lastName"));
        email.setText(email.getText() + getter.getStringExtra("email"));
        phoneNumber.setText(phoneNumber.getText() + getter.getStringExtra("phoneNumber"));


        callGuy.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent callIntent = new Intent(Intent.ACTION_DIAL);
                callIntent.setData(Uri.parse("tel:" + getter.getStringExtra("phoneNumber")));
                startActivity(callIntent);

            }
        });

        emailGuy.setOnClickListener(new View.OnClickListener(){
            @Override
            public void onClick(View v){
                Intent emailIntent = new Intent(Intent.ACTION_SENDTO);
                emailIntent.setData(Uri.parse("mailto:" + getter.getStringExtra("email")));
                startActivity(emailIntent);
            }

        });
    }
}