package com.example.contact;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.ImageButton;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class contact_detail extends AppCompatActivity {

    TextView contactName, contactNumber;
    ImageButton callBtn, smsBtn, whatsappBtn;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_contact_details);

        contactName = findViewById(R.id.contactName);
        contactNumber = findViewById(R.id.contactNumber);

        callBtn = findViewById(R.id.callBtn);
        smsBtn = findViewById(R.id.smsBtn);
        whatsappBtn = findViewById(R.id.whatsappBtn);

        String name = getIntent().getStringExtra("name");
        String number = getIntent().getStringExtra("number");

        contactName.setText(name);
        contactNumber.setText(number);

        callBtn.setOnClickListener(v -> {
            Intent callIntent = new Intent(Intent.ACTION_DIAL);
            callIntent.setData(Uri.parse("tel:" + number));
            startActivity(callIntent);
        });

        smsBtn.setOnClickListener(v -> {
            Intent smsIntent = new Intent(Intent.ACTION_VIEW);
            smsIntent.setData(Uri.parse("sms:" + number));
            startActivity(smsIntent);
        });

        whatsappBtn.setOnClickListener(v -> {
            Intent whatsappIntent = new Intent(Intent.ACTION_VIEW);
            whatsappIntent.setData(Uri.parse("https://wa.me/" + number));
            startActivity(whatsappIntent);
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }
}