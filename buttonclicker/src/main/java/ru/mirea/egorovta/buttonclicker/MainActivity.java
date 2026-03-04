package ru.mirea.egorovta.buttonclicker;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    private TextView tvOut;
    private Button btnWhoAmI;
    private Button btnItIsNotMe;
    private CheckBox checkBox;
    private boolean isWhoAmIPressed = false;
    private boolean isItNotMePressed = false;

    private final String defaultText = "Нажмите кнопку";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        tvOut = findViewById(R.id.tvOut);
        btnWhoAmI = findViewById(R.id.btnWhoAmI);
        btnItIsNotMe = findViewById(R.id.btnItIsNotMe);
        checkBox = findViewById(R.id.checkBox);
        tvOut.setText(defaultText);
        checkBox.setChecked(false);
        btnWhoAmI.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                isWhoAmIPressed = !isWhoAmIPressed;
                if (isWhoAmIPressed) {
                    isItNotMePressed = false;
                    tvOut.setText("Мой номер по списку № 10");
                } else {
                    if (isItNotMePressed) {
                        tvOut.setText("Это не я сделал");
                    } else {
                        tvOut.setText(defaultText);
                    }
                }
                checkBox.setChecked(isWhoAmIPressed || isItNotMePressed);
            }
        });
    }
    public void onItIsNotMeClick(View view) {
        isItNotMePressed = !isItNotMePressed;

        if (isItNotMePressed) {
            isWhoAmIPressed = false;
            tvOut.setText("Это не я сделал");
        } else {
            if (isWhoAmIPressed) {
                tvOut.setText("Мой номер по списку № 5");
            } else {
                tvOut.setText(defaultText);
            }
        }
        checkBox.setChecked(isWhoAmIPressed || isItNotMePressed);
    }
}