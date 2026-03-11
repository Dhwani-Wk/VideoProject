package com.example.videoproject;

import android.os.Bundle;
import android.widget.Button;
import android.widget.VideoView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
;

public class MainActivity extends AppCompatActivity {

    private VideoView videoView;
    private Button prevButton,playButton,nextButton;

    private int[]videoResIds = {
            R.raw.testing,
                R.raw.testing1,
    }
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        videoView = findViewById(R.id.videoView);
        prevButton= findViewById(R.id.btn_prev);


    }
}