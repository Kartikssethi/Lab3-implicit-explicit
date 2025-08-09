package com.example.lab3;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    Button cont;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        cont =findViewById(R.id.explicit);
        cont.setOnClickListener(new View.OnClickListener() {

            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this,MainActivity2.class);
                startActivity(intent);

            }
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    public void LaunchMap(View view) {
        Intent intent = new Intent(android.content.Intent.ACTION_VIEW);
        intent.setData(Uri.parse("https://www.google.com/maps/place/Juhu+Airport/@19.1070208,72.8399872,14z/data=!4m6!3m5!1s0x3be7c9bc0dacd7df:0xe1bfc67b69d8796b!8m2!3d19.0952497!4d72.8325715!16zL20vMDVmN2Q5?entry=ttu&g_ep=EgoyMDI1MDczMC4wIKXMDSoASAFQAw%3D%3D"));
        Intent chooserIntent= Intent.createChooser(intent,"Launch Map");
        startActivity(chooserIntent);
    }

    public void Launch_Market(View view) {
        Intent intent = new Intent(Intent.ACTION_VIEW);
        intent.setData(Uri.parse("https://play.google.com/store/apps/details?id=com.gdscmpstme.mpstme_ontrack&hl=en_IN"));
        Intent chooserIntent= Intent.createChooser(intent,"Launch Market");
        startActivity(chooserIntent);


    }

    public void SendEmail(View view) {
    Intent intent = new Intent(Intent.ACTION_SEND);
    intent.setData(Uri.parse("mailto:"));
    intent.putExtra(Intent.EXTRA_EMAIL, new String[]{"youremai@gmail.com"});
    intent.putExtra(Intent.EXTRA_SUBJECT,"hi, from My App");
    intent.putExtra(Intent.EXTRA_TEXT,"hi, whats up \n"+"this is kartik");
    intent.setType("text/html");
    Intent chooserIntent = Intent.createChooser(intent, "Send Email");
    startActivity(chooserIntent);


    }
}