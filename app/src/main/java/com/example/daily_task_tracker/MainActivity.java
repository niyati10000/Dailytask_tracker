package com.example.daily_task_tracker;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    CheckBox c1,c2,c3,c4,c5,c6,c7,c8,c9,c10,c11;
    Button b1,b2;
    TextView t1;
    int i=0;
    @SuppressLint("WrongViewCast")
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

       c1=findViewById(R.id.checkBox);
       c2=findViewById(R.id.checkBox2);
       c3=findViewById(R.id.checkBox3);
       c4=findViewById(R.id.checkBox4);
       c5=findViewById(R.id.checkBox5);
       c6=findViewById(R.id.checkBox6);
       c7=findViewById(R.id.checkBox7);
       c8=findViewById(R.id.checkBox8);
       c9=findViewById(R.id.checkBox9);
       c10=findViewById(R.id.checkBox10);
       c11=findViewById(R.id.checkBox11);

       b1=findViewById(R.id.button);
       b2=findViewById(R.id.button2);

       c1.setChecked(true);
       c2.setChecked(true);
       c3.setChecked(true);
       c4.setChecked(true);
       c5.setChecked(true);
       c6.setChecked(true);
       c7.setChecked(true);
       c8.setChecked(true);
       c9.setChecked(true);
       c10.setChecked(true);
       c11.setChecked(true);

       b1.setOnClickListener(new View.OnClickListener() {
           @Override
           public void onClick(View v) {
               i=0;
               if(c1.isChecked()){
                   i++;
                   c1.setBackgroundResource(R.color.white);
               }
               else
                   c1.setBackgroundResource(R.color.blue);
               if(c2.isChecked()){
                   i++;
                   c2.setBackgroundResource(R.color.white);
               }
               else
                   c2.setBackgroundResource(R.color.blue);
               if(c3.isChecked()){
                   i++;
                   c3.setBackgroundResource(R.color.white);
               }
               else
                   c3.setBackgroundResource(R.color.blue);
               if(c5.isChecked()){
                   i++;
                   c5.setBackgroundResource(R.color.white);
               }
               else
                   c5.setBackgroundResource(R.color.blue);
               if(c6.isChecked()){
                   i++;
                   c6.setBackgroundResource(R.color.white);
               }
               else
                   c6.setBackgroundResource(R.color.blue);
               if(c7.isChecked()){
                   i++;
                   c7.setBackgroundResource(R.color.white);
               }
               else
                   c7.setBackgroundResource(R.color.blue);
               if(c8.isChecked()){
                   i++;
                   c8.setBackgroundResource(R.color.white);
               }
               else
                   c8.setBackgroundResource(R.color.blue);
               if(c9.isChecked()){
                   i++;
                   c9.setBackgroundResource(R.color.white);
               }
               else
                   c9.setBackgroundResource(R.color.blue);
               if(c10.isChecked()){
                   i++;
                   c10.setBackgroundResource(R.color.white);
               }
               else
                   c10.setBackgroundResource(R.color.blue);
               if(c11.isChecked()){
                   i++;
                   c11.setBackgroundResource(R.color.white);
               }
               else
                   c11.setBackgroundResource(R.color.blue);

               Toast.makeText(MainActivity.this, "out of all your today's activity total is "+i, Toast.LENGTH_SHORT).show();

           }
       });

       b2.setOnClickListener(new View.OnClickListener() {
           @Override
           public void onClick(View v) {
               c1.setChecked(false);
               c2.setChecked(false);
               c3.setChecked(false);
               c4.setChecked(false);
               c5.setChecked(false);
               c6.setChecked(false);
               c7.setChecked(false);
               c8.setChecked(false);
               c9.setChecked(false);
               c10.setChecked(false);
               c11.setChecked(false);
           }
       });
    }
}