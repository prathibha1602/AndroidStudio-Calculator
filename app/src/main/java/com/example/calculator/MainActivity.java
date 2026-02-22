package com.example.calculator;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.material.button.MaterialButton;
import org.mozilla.javascript.Context;
import org.mozilla.javascript.Scriptable;

public class MainActivity extends AppCompatActivity implements View.OnClickListener{

    TextView resulttv,solutiontv;



    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        resulttv=findViewById(R.id.result_tv);
        solutiontv=findViewById(R.id.solution_tv);

        assignId(R.id.button_c);
        assignId(R.id.button_ob);
        assignId(R.id.button_cb);
        assignId(R.id.button_0);
        assignId(R.id.button_1);
        assignId(R.id.button_2);
        assignId(R.id.button_3);
        assignId(R.id.button_4);
        assignId(R.id.button_5);
        assignId(R.id.button_6);
        assignId(R.id.button_7);
        assignId(R.id.button_8);
        assignId(R.id.button_9);
        assignId(R.id.button_divide);
        assignId(R.id.button_subtract);
        assignId(R.id.button_multiply);
        assignId(R.id.button_equals);
        assignId(R.id.button_plus);
        assignId(R.id.button_ac);
        assignId(R.id.button_dot);


        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    void assignId(int id){
        MaterialButton btn = findViewById(id);
        btn.setOnClickListener(this);
    }

    @Override
    public void onClick(View view) {
    MaterialButton button=(MaterialButton) view;
    String buttonText=button.getText().toString();
    String datatocal= solutiontv.getText().toString();

    if(buttonText.equals("AC")){
        solutiontv.setText("");
        resulttv.setText("0");
        return;
    }
    if(buttonText.equals("=")){
        solutiontv.setText(resulttv.getText());
        return;
    }
    if(buttonText.equals("C")){
            if(datatocal.length() > 0){
                datatocal = datatocal.substring(0, datatocal.length() - 1);
            }
    }
    else{
        datatocal=datatocal+buttonText;
    }

    solutiontv.setText(datatocal);
    String finalResult = getResult(datatocal);
    if(!finalResult.equals("Err")){
        resulttv.setText(finalResult);
    }
    }
    String getResult(String data){
        try {
            Context context=Context.enter();
            context.setOptimizationLevel(-1);
            Scriptable scriptable=context.initStandardObjects();
            String finalResult= context.evaluateString(scriptable,data,"javascript",1,null).toString();
            if(finalResult.endsWith(".0")){
                finalResult=finalResult.replace(".0","");
            }
            return finalResult;
        }catch (Exception e){
            return "Err";
        }
    }
}