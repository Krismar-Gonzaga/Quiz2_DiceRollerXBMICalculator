package com.example.quiz2;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;


public class BMICalculator extends AppCompatActivity {
    Button calculate, gotoDiceRoller;
    EditText weightInput, heightInput ;
    EditText bmiResult;
    TextView category, prevvalue, nextvalue;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activitybmicalculator);


        weightInput = (EditText) findViewById(R.id.weightInput);
        heightInput = (EditText) findViewById(R.id.heightInput);
        calculate = (Button) findViewById(R.id.calculate);
        bmiResult = (EditText) findViewById(R.id.bmiResult);
        category = (TextView) findViewById(R.id.category);
        prevvalue = ((TextView) findViewById(R.id.prevvalue));
        nextvalue = ((TextView) findViewById(R.id.nextvalue));
        gotoDiceRoller = ((Button) findViewById(R.id.toDiceRoller));


        bmiResult.setEnabled(false);
        calculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                boolean isfilled = fieldChecker();
                if (isfilled) {
                    CalculateProcess();
                }
            }
        });

        gotoDiceRoller.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getBaseContext(),MainActivity.class);
                startActivity(intent);
            }
        });

    }

    public boolean fieldChecker(){
        String weightInputValue = weightInput.getText().toString().trim();
        String heightInputvalue = heightInput.getText().toString().trim();

        if(weightInputValue.isEmpty() || heightInputvalue.isEmpty()){
            Toast.makeText(this, "Weight and Height are required!", Toast.LENGTH_SHORT).show();
            return false;
        }else{
            return true;
        }
    }

    public float calculateBmi(String weightInput, String heightInput){
        Float result = Float.valueOf(weightInput) / (Float.valueOf(heightInput) * Float.valueOf(heightInput));
        return result;
    }

    public void CalculateProcess(){
        if (fieldChecker()){
            String weightInputValue = weightInput.getText().toString().trim();
            String heightInputvalue = heightInput.getText().toString().trim();
            float bmi = calculateBmi(weightInputValue, heightInputvalue);
            String status = "";

            if (bmi < 16) {

                status = "Very severely underweight";
                double totalnext;
                totalnext =  16 - bmi;
                prevvalue.setText("No Preview");
                nextvalue.setText("You need " + "+ " + String.format("%.2f", totalnext) + " more to be Severely underweight.");

            }
            else if (bmi >= 16 && bmi <= 16.9) {

                status = "Severely underweight";
                double totalprev = bmi - 15.9;
                prevvalue.setText("You need " + "- " + String.format("%.2f", totalprev) + " to be Very severely underweight.");

                double totalnext = 17 - bmi;
                nextvalue.setText( "You need " + "+ " + String.format("%.2f", totalnext) + " more to be Underweight.");


            }
            else if (bmi >= 17 && bmi <= 18.4) {
                status = "Underweight";

                double totalprev = bmi - 16.9;
                prevvalue.setText("You need " + "- " + String.format("%.2f", totalprev) + " to be Severely underweight.");

                double totalnext = 18.5 - bmi;
                nextvalue.setText( "You need " + "+ " + String.format("%.2f", totalnext) + " more to be Normal.");
            }
            else if (bmi >= 18.5 && bmi <= 24.9) {
                status = "Normal";
                double totalprev = bmi - 18.9;
                prevvalue.setText("You need " + "- " + String.format("%.2f", totalprev) + " to be Underweight .");

                double totalnext = 25 - bmi;
                nextvalue.setText( "You need " + "+ " + String.format("%.2f", totalnext) + " more to be Overweight.");
            }
            else if (bmi >= 25 && bmi <= 29.9) {
                status = "Overweight";
                double totalprev = bmi - 24.9;
                prevvalue.setText("You need " + "- " + String.format("%.2f", totalprev) + " to be Normal.");

                double totalnext = 30 - bmi;
                nextvalue.setText( "You need " + "+ " + String.format("%.2f", totalnext) + " more to be Obese Class 1 - Moderately Obese.");
            }
            else if (bmi >= 30 && bmi <= 34.9) {
                status = "Obese Class 1 - Moderately Obese";
                double totalprev = bmi - 29.9;
                prevvalue.setText("You need " + "- " + String.format("%.2f", totalprev) + " to be Overweight.");

                double totalnext = 35 - bmi;
                nextvalue.setText( "You need " + "+ " + String.format("%.2f", totalnext) + " more to be Obese Class 2 - Severely Obese");
            }
            else if (bmi >= 35 && bmi <= 39.9 ) {
                status = "Obese Class 2 - Severely Obese";
                double totalprev = bmi - 34.9;
                prevvalue.setText("You need " + "- " + String.format("%.2f", totalprev) + " to be Obese Class 1 - Moderately Obese.");
                nextvalue.setText( "You need 40 or more bmi to be Obese Class 3 - Very Severely Obese");
            }
            else {
                status = "Obese Class 3 - Very Severely Obese";
                double totalprev = bmi - 39.9;
                prevvalue.setText("You need " + "- " + String.format("%.2f", totalprev) + " to be Obese Class 2 - Severely Obese.");
                nextvalue.setText("No more next");

            }


            bmiResult.setTextColor(getResources().getColor(R.color.black));
            bmiResult.setText(String.format("%.3f", bmi));
            category.setTextColor(getResources().getColor(R.color.black));
            category.setText(status);

        }
    }

//    public void advisoryProcess(float bmiresult){
//        double result;
//        if (bmiresult < 18.5){
//            result =  18.5 - bmiresult;
//            advicetext.setText("You need " + String.format("%.2f", result) + " more to be normal.");
//        }else if (bmiresult >= 25){
//            result = bmiresult - 25;
//            advicetext.setText("You need " + String.format("%.2f", result) + " to be normal.");
//
//        }else{
//            advicetext.setText("");
//        }
//    }

}