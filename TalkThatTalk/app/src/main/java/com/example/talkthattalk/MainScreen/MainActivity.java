package com.example.talkthattalk.MainScreen;

import androidx.annotation.DrawableRes;
import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import com.example.talkthattalk.Modes;
import com.example.talkthattalk.R;
import com.example.talkthattalk.UI.CustomButton;

import org.w3c.dom.Text;

import java.util.Random;

public class MainActivity extends AppCompatActivity {

    CustomButton upB, downB, randomB, modeB, speakB;
    TextView freq, state;
    ImageView led;
    double frequen = 000.0;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        freq = findViewById(R.id.frequency);
        state = findViewById(R.id.modeLabel);
        freq.setText(Double.valueOf(frequen).toString());
        MyButtons th = new MyButtons();
        new Thread (th).start();


    }


    class MyButtons implements Runnable, View.OnClickListener {

        @Override
        public void run() {
            upB = findViewById(R.id.up);
            downB = findViewById(R.id.down);
            randomB = findViewById(R.id.random);
            modeB = findViewById(R.id.modes);
            speakB = findViewById(R.id.speak);



            upB.setOnClickListener(this::onClick);
            downB.setOnClickListener(this::onClick);
            randomB.setOnClickListener(this::onClick);
            modeB.setOnClickListener(this::onClick);
            speakB.setOnClickListener(this::onClick);
        }

        @Override
        public void onClick(View v) {
            switch (v.getId()) {
                case R.id.up:
                    frequen += 000.1;
                    runOnUiThread(new Runnable() {
                        @Override
                        public void run() {

                            freq.setText(String.format("%.1f", frequen));
                        }
                    });
                    break;
                case R.id.down:
                    if (frequen > 0.1000000000000000000000000000) {
                        frequen -= 000.1;
                        runOnUiThread(new Runnable() {
                            @Override
                            public void run() {

                                freq.setText(String.format("%.1f", frequen));
                            }
                        });
                    }

                    break;
                case R.id.random:
                    double min = 0.1;
                    double max = 100.0;
                    Random ran = new Random();
                    frequen = min + (max - min) * ran.nextDouble();
                    runOnUiThread(new Runnable() {
                        @Override
                        public void run() {

                            freq.setText(String.format("%.1f", frequen));
                        }
                    });
                    break;
                case R.id.speak:

                    break;
                case R.id.modes:
                    switch (Modes.curMode) {
                        case TALK:
                            Modes.setMode(Modes.MUSIC_PARTY);
                            runOnUiThread(new Runnable() {
                                @Override
                                public void run() {
                                    state.setText("Music Party");
                                }
                            });
                            break;
                        case MUSIC_PARTY:
                            Modes.setMode(Modes.TALK);
                            runOnUiThread(new Runnable() {
                                @Override
                                public void run() {
                                    state.setText("Talk");
                                }
                            });
                            break;
                    }

                    break;
            }
        }
    }
}