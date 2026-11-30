package com.example.calculator;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

// The calculator screen. It does NO maths itself: it only
// 1) listens for button presses,
// 2) tells the engine which key was pressed,
// 3) copies the engine's current entry onto the display.
public class MainActivity extends AppCompatActivity implements View.OnClickListener {

    // The "brain". One engine for the whole screen.
    private final CalculatorEngine engine = new CalculatorEngine();

    // The display TextView, found once in onCreate.
    private TextView tvDisplay;

    // Digit buttons in order: DIGIT_IDS[i] is the button for digit i.
    // Index 0 -> btn_0, index 7 -> btn_7, ...
    private static final int[] DIGIT_IDS = {
            R.id.btn_0, R.id.btn_1, R.id.btn_2, R.id.btn_3, R.id.btn_4,
            R.id.btn_5, R.id.btn_6, R.id.btn_7, R.id.btn_8, R.id.btn_9
    };

    // Every other button.
    private static final int[] OTHER_IDS = {
            R.id.btn_dot, R.id.btn_add, R.id.btn_sub, R.id.btn_mul, R.id.btn_div,
            R.id.btn_equals, R.id.btn_ce, R.id.btn_c, R.id.btn_sign
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        View root = findViewById(R.id.main);
        int padLeft = root.getPaddingLeft();
        int padTop = root.getPaddingTop();
        int padRight = root.getPaddingRight();
        int padBottom = root.getPaddingBottom();

        ViewCompat.setOnApplyWindowInsetsListener(root, (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(padLeft + systemBars.left, padTop + systemBars.top,
                    padRight + systemBars.right, padBottom + systemBars.bottom);
            return insets;
        });

        tvDisplay = findViewById(R.id.tv_display);

        // Give every button the SAME listener: this activity.
        // All clicks end up in onClick(View v) below.
        for (int id : DIGIT_IDS) {
            findViewById(id).setOnClickListener(this);
        }
        for (int id : OTHER_IDS) {
            findViewById(id).setOnClickListener(this);
        }

        updateDisplay();
    }

    // Called for EVERY button. v is the button that was pressed.
    @Override
    public void onClick(View v) {
        int id = v.getId();

        // 1) Digit? Find its position in DIGIT_IDS; the position IS the digit.
        for (int i = 0; i < DIGIT_IDS.length; i++) {
            if (id == DIGIT_IDS[i]) {
                engine.inputDigit((char) ('0' + i));   // 0 -> '0', 7 -> '7'
                updateDisplay();
                return;                                // done, skip the rest
            }
        }

        // 2) Every other key maps to one engine method.
        //    (if / else-if, not switch: see the note in the explanation)
        if (id == R.id.btn_dot) {
            engine.inputDecimal();
        } else if (id == R.id.btn_add) {
            engine.inputOperator('+');
        } else if (id == R.id.btn_sub) {
            engine.inputOperator('-');
        } else if (id == R.id.btn_mul) {
            engine.inputOperator('*');                 // button shows ×, engine uses *
        } else if (id == R.id.btn_div) {
            engine.inputOperator('/');                 // button shows ÷, engine uses /
        } else if (id == R.id.btn_equals) {
            engine.inputEquals();
        } else if (id == R.id.btn_ce) {
            engine.clearEntry();
        } else if (id == R.id.btn_c) {
            engine.clear();
        } else if (id == R.id.btn_sign) {
            engine.toggleSign();
        }

        updateDisplay();
    }

    // The ONLY place the display is written. After every key press,
    // the screen shows whatever the engine says.
    private void updateDisplay() {
        tvDisplay.setText(engine.getCurrentEntry());
    }
}
