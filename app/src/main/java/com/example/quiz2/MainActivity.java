package com.example.quiz2;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.graphics.Color;
import android.graphics.PorterDuff;
import android.os.Bundle;
import android.os.CountDownTimer;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class MainActivity extends AppCompatActivity {
    Spinner my_spinner, activityChoices;

    ImageView diceImage;
    ImageView diceImage2, diceImate3, diceImage4, diceImage5;
    Button rollButton , GoTOBMI;
    TextView texttoRoll, total;
    Random random = new Random();
    RelativeLayout dice1background, dice2background, background ,dice3background, dice4background, dice5background;

    List<Integer> colors = new ArrayList<>();

    int number_of_dice = 1;

    int dice1 = 0;
    int dice2 = 0;
    int dice3 = 0;
    int dice4 = 0;
    int dice5 = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        my_spinner = (Spinner) findViewById(R.id.my_spinner);
        ArrayList<String> spinnerItem = new ArrayList<>();
        spinnerItem.add("1 Dice");
        spinnerItem.add("2 Dices");
        spinnerItem.add("3 Dices");
        spinnerItem.add("4 Dices");


        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this,
                android.R.layout.simple_spinner_item,
                spinnerItem
        );

        adapter.setDropDownViewResource(android.R.layout.simple_dropdown_item_1line);
        my_spinner.setAdapter(adapter);
        GoTOBMI = (Button) findViewById(R.id.toBMI);


        colors.add(Color.RED);
        colors.add(Color.GREEN);
        colors.add(Color.BLUE);
        colors.add(Color.YELLOW);
        colors.add(Color.CYAN);
        colors.add(Color.MAGENTA);
        colors.add(Color.BLACK);
        colors.add(Color.GRAY);
        colors.add(Color.DKGRAY);
        colors.add(Color.LTGRAY);

        // Add custom colors using RGB or ARGB values
        colors.add(Color.rgb(255, 165, 0)); // Orange
        colors.add(Color.argb(255, 128, 0, 128)); // Purple with full opacity
        colors.add(Color.parseColor("#FF4081")); // Accent color from hex string
        diceImage = (ImageView) findViewById(R.id.diceImage);
        diceImage2 = (ImageView) findViewById(R.id.diceImage2);
        diceImate3 = (ImageView) findViewById(R.id.dice3Image);
        diceImage4 = (ImageView) findViewById(R.id.dice4Image);
        diceImage5 = (ImageView) findViewById(R.id.dice5Image);


        rollButton = (Button) findViewById(R.id.rollButton);
        texttoRoll = (TextView) findViewById(R.id.texttoRoll);
        total = (TextView) findViewById(R.id.total);

        dice1background = ((RelativeLayout) findViewById(R.id.dice1background));
        dice2background = ((RelativeLayout) findViewById(R.id.dice2background));
        dice3background = ((RelativeLayout) findViewById(R.id.dice3background));
        dice4background = ((RelativeLayout) findViewById(R.id.dice4background));
        dice5background = ((RelativeLayout) findViewById(R.id.dice5background));

        background = ((RelativeLayout) findViewById(R.id.background));

        dice1background.setVisibility(View.INVISIBLE);
        diceImage.setVisibility(View.INVISIBLE);
        dice2background.setVisibility(View.INVISIBLE);
        diceImage2.setVisibility(View.INVISIBLE);
        dice3background.setVisibility(View.INVISIBLE);
        diceImate3.setVisibility(View.INVISIBLE);
        dice4background.setVisibility(View.INVISIBLE);
        diceImage4.setVisibility(View.INVISIBLE);
        dice5background.setVisibility(View.INVISIBLE);
        diceImage5.setVisibility(View.INVISIBLE);


        rollButton();


        my_spinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                String selectedItem = parent.getItemAtPosition(position).toString();
                if (selectedItem == "1 Dice"){
                    number_of_dice = 1;
                    Toast.makeText(getApplicationContext(),"" + number_of_dice,Toast.LENGTH_LONG).show();
                }else if (selectedItem == "2 Dices"){
                    Toast.makeText(getApplicationContext(),"" + number_of_dice,Toast.LENGTH_LONG).show();
                    number_of_dice = 2;
                }else if (selectedItem == "3 Dices"){
                    number_of_dice = 3;
                    Toast.makeText(getApplicationContext(),"" + number_of_dice,Toast.LENGTH_LONG).show();
                }else if (selectedItem == "4 Dices"){
                    number_of_dice = 4;
                    Toast.makeText(getApplicationContext(),"" + number_of_dice,Toast.LENGTH_LONG).show();
                }
                setNumber_of_dice();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {

            }


        });
        GoTOBMI.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, BMICalculator.class);
                startActivity(intent);
            }
        });


    }

    public void setNumber_of_dice(){
        dice1background.setVisibility(View.INVISIBLE);
        diceImage.setVisibility(View.INVISIBLE);
        dice2background.setVisibility(View.INVISIBLE);
        diceImage2.setVisibility(View.INVISIBLE);
        dice3background.setVisibility(View.INVISIBLE);
        diceImate3.setVisibility(View.INVISIBLE);
        dice4background.setVisibility(View.INVISIBLE);
        diceImage4.setVisibility(View.INVISIBLE);
        dice5background.setVisibility(View.INVISIBLE);
        diceImage5.setVisibility(View.INVISIBLE);
        if (number_of_dice == 1){
            dice1background.setVisibility(View.INVISIBLE);
            diceImage.setVisibility(View.INVISIBLE);
            dice2background.setVisibility(View.INVISIBLE);
            diceImage2.setVisibility(View.INVISIBLE);
            dice3background.setVisibility(View.INVISIBLE);
            diceImate3.setVisibility(View.INVISIBLE);
            dice4background.setVisibility(View.INVISIBLE);
            diceImage4.setVisibility(View.INVISIBLE);
            dice5background.setVisibility(View.VISIBLE);
            diceImage5.setVisibility(View.VISIBLE);



        }else if (number_of_dice == 2){

            dice1background.setVisibility(View.VISIBLE);
            diceImage.setVisibility(View.VISIBLE);
            dice2background.setVisibility(View.VISIBLE);
            diceImage2.setVisibility(View.VISIBLE);
            dice3background.setVisibility(View.INVISIBLE);
            diceImate3.setVisibility(View.INVISIBLE);
            dice4background.setVisibility(View.INVISIBLE);
            diceImage4.setVisibility(View.INVISIBLE);
            dice5background.setVisibility(View.INVISIBLE);
            diceImage5.setVisibility(View.INVISIBLE);

        }
        else if (number_of_dice == 3){
            dice1background.setVisibility(View.VISIBLE);
            diceImage.setVisibility(View.VISIBLE);
            dice2background.setVisibility(View.VISIBLE);
            diceImage2.setVisibility(View.VISIBLE);
            dice3background.setVisibility(View.INVISIBLE);
            diceImate3.setVisibility(View.INVISIBLE);
            dice4background.setVisibility(View.INVISIBLE);
            diceImage4.setVisibility(View.INVISIBLE);
            dice5background.setVisibility(View.VISIBLE);
            diceImage5.setVisibility(View.VISIBLE);

        } else if (number_of_dice == 4){

            dice1background.setVisibility(View.VISIBLE);
            diceImage.setVisibility(View.VISIBLE);
            dice2background.setVisibility(View.VISIBLE);
            diceImage2.setVisibility(View.VISIBLE);
            dice3background.setVisibility(View.VISIBLE);
            diceImate3.setVisibility(View.VISIBLE);
            dice4background.setVisibility(View.VISIBLE);
            diceImage4.setVisibility(View.VISIBLE);
            dice5background.setVisibility(View.INVISIBLE);
            dice5background.setEnabled(false);
            diceImage5.setVisibility(View.INVISIBLE);
            diceImage5.setEnabled(false);

        }

    }


    public void rollButton(){

        rollButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                dice1background.setBackgroundColor(Color.argb(0, 0, 0, 0)); // Alpha = 0 (fully transparent)
                dice2background.setBackgroundColor(Color.argb(0, 0, 0, 0));
                dice3background.setBackgroundColor(Color.argb(0, 0, 0, 0));
                dice4background.setBackgroundColor(Color.argb(0, 0, 0, 0));
                dice5background.setBackgroundColor(Color.argb(0, 0, 0, 0));
                startRollingForTenSeconds();


            }
        });
    }

    public void rollingProcess(){
        int randomizedNumber1 = random.nextInt(6) + 1;
        int randomizedNumber2 = random.nextInt(6) + 1;
        int randomizedNumber3 = random.nextInt(6) + 1;
        int randomizedNumber4 = random.nextInt(6) + 1;
        int randomizedNumber5 = random.nextInt(6) + 1;

        int randomColor = random.nextInt(colors.size());
//        if (dice1background.getVisibility() == View.VISIBLE) {
//            dice1background.setBackgroundColor(colors.get(randomColor));
//        }
//        if (dice2background.getVisibility() == View.VISIBLE) {
//            dice2background.setBackgroundColor(colors.get(randomColor));
//        }
//        if (dice3background.getVisibility() == View.VISIBLE) {
//            dice3background.setBackgroundColor(colors.get(randomColor));
//        }
//        if (dice4background.getVisibility() == View.VISIBLE) {
//            dice4background.setBackgroundColor(colors.get(randomColor));
//        }
//        if (dice5background.getVisibility() == View.VISIBLE) {
//            dice5background.setBackgroundColor(colors.get(randomColor));
//        }

        background.setBackgroundColor(colors.get(randomColor));
        if (diceImage.getVisibility() == View.VISIBLE) {
            setDiceImage(diceImage, randomizedNumber1,1);
        }
        if (diceImage2.getVisibility() == View.VISIBLE) {
            setDiceImage(diceImage2, randomizedNumber2,2);
        }
        if (diceImate3.getVisibility() == View.VISIBLE) {
            setDiceImage(diceImate3, randomizedNumber3,3);
        }
        if (diceImage4.getVisibility() == View.VISIBLE) {
            setDiceImage(diceImage4, randomizedNumber4,4);
        }
        if (diceImage5.getVisibility() == View.VISIBLE) {
            setDiceImage(diceImage5, randomizedNumber5, 5);
        }

        android.view.animation.Animation shake = android.view.animation.AnimationUtils.loadAnimation(this, R.anim.shake);
        dice1background.startAnimation(shake);
        dice2background.startAnimation(shake);
        dice3background.startAnimation(shake);
        dice4background.startAnimation(shake);
        dice5background.startAnimation(shake);

    }

    private void startRollingForTenSeconds(){
        rollButton.setEnabled(false);
        texttoRoll.setText("Rolling...");
        new CountDownTimer(1000, 200) {
            @Override
            public void onTick(long millisUntilFinished) {
                rollingProcess();
            }

            @Override
            public void onFinish() {
                rollingProcess();
                rollButton.setEnabled(true);
                android.view.animation.Animation bounce = android.view.animation.AnimationUtils.loadAnimation(getBaseContext(), R.anim.bounce);
                dice1background.startAnimation(bounce);
                dice2background.startAnimation(bounce);
                dice3background.startAnimation(bounce);
                dice4background.startAnimation(bounce);
                dice5background.startAnimation(bounce);

                background.setBackgroundColor(Color.WHITE);
                Calculate_Dice();

                texttoRoll.setText("Please top the Button.");


            }
        }.start();


    }

    private void setDiceImage(ImageView targetImageView, int number, int dice_number){
        int randomColor = random.nextInt(colors.size());
        targetImageView.setColorFilter(colors.get(randomColor), PorterDuff.Mode.ADD);
        switch (number){
            case 1:
                targetImageView.setImageResource(R.drawable.dice_1);
                if (dice_number == 1){
                    dice1 = 1;
                }else if (dice_number == 2){
                    dice2 = 1;
                }
                else if (dice_number == 3){
                    dice3 = 1;
                }
                else if (dice_number == 4){
                    dice4 = 1;
                }else if (dice_number == 5){
                    dice5 = 1;
                }
                break;
            case 2:
                targetImageView.setImageResource(R.drawable.dice_2);
                if (dice_number == 1){
                    dice1 = 2;
                }else if (dice_number == 2){
                    dice2 = 2;
                }
                else if (dice_number == 3){
                    dice3 = 2;
                }
                else if (dice_number == 4){
                    dice4 = 2;
                }else if (dice_number == 5){
                    dice5 = 2;
                }

                break;
            case 3:
                targetImageView.setImageResource(R.drawable.dice_3);
                if (dice_number == 1){
                    dice1 = 3;
                }else if (dice_number == 2){
                    dice2 = 3;
                }
                else if (dice_number == 3){
                    dice3 = 3;
                }
                else if (dice_number == 4){
                    dice4 = 3;
                }else if (dice_number == 5){
                    dice5 = 3;
                }
                break;
            case 4:
                targetImageView.setImageResource(R.drawable.dice_4);
                if (dice_number == 1){
                    dice1 = 4;
                }else if (dice_number == 2){
                    dice2 = 4;
                }
                else if (dice_number == 3){
                    dice3 = 4;
                }
                else if (dice_number == 4){
                    dice4 = 4;
                }else if (dice_number == 5){
                    dice5 = 4;
                }
                break;
            case 5:
                targetImageView.setImageResource(R.drawable.dice_5);
                if (dice_number == 1){
                    dice1 = 5;
                }else if (dice_number == 2){
                    dice2 = 5;
                }
                else if (dice_number == 3){
                    dice3 = 5;
                }
                else if (dice_number == 4){
                    dice4 = 5;
                }else if (dice_number == 5){
                    dice5 = 5;
                }
                break;
            case 6:
                targetImageView.setImageResource(R.drawable.dice_6);
                if (dice_number == 1){
                    dice1 = 6;
                }else if (dice_number == 2){
                    dice2 = 6;
                }
                else if (dice_number == 3){
                    dice3 = 6;
                }
                else if (dice_number == 4){
                    dice4 = 6;
                }else if (dice_number == 5){
                    dice5 = 6;
                }
                break;
        }
    }


    public void Calculate_Dice() {
        int result = 0;
        if (number_of_dice == 1) {
            result = dice5;
            total.setText("Total: " + result);
        }else if (number_of_dice == 2){
            result = dice1 + dice2;
            total.setText("Total: " + dice1 + " + " + dice2 + " = " + result);
        }else if (number_of_dice == 3){
            result = dice1 + dice2 + dice3;
            total.setText("Total: " + dice1 + " + " + dice2 + " + " + dice5 + " = " + result);
        }else if (number_of_dice == 4){
            result = dice1 + dice2 + dice3 + dice4;
            total.setText("Total: " + dice1 + " + " + dice2 + " + " + dice3 + " + " + dice4 + " = " + result);
        }
    }


}