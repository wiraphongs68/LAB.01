package com.example.lab_01;

import android.os.Bundle;
import android.util.Log;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {
    int numMessage;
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
        numMessage = 10;
        Log.i("number + Message=",""+numMessage);
        numMessage++;
        numMessage = numMessage+1;
        Log.i("number + Message=",""+numMessage);
        Boolean isFrind = true ;
        Log.i("this is frind =",""+isFrind);

        String contact = "Wiraphong";
        String message = "I LOVE FREEFIRE";

        Toast.makeText(this,contact,Toast.LENGTH_SHORT).show();
        Toast.makeText(this,message,Toast.LENGTH_SHORT).show();

        Log.i("message:","In countUp method");
        int x = 0;
        while(true){
            x++;

            if(x == 3){
                break;
            }
            Log.i("x =",""+ x);
        }
        String mess = joinThese("Method","are","cool");
        Log.i("message=",mess);
        float area = getAreaCircle(5f);
        Log.i("area= ",""+area);

    }
    String joinThese(String a,String b,String c){
     return a+b+c;
    }
    float getAreaCircle(float radius){
        return 3.14f*radius*radius;
    }
}