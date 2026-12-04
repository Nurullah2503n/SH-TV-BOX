package com.sh.tvbox.activities;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.sh.tvbox.R;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        findViewById(R.id.btnLiveTv).setOnClickListener(v ->
                startActivity(new Intent(this, TVActivity.class)));
        findViewById(R.id.btnSeries).setOnClickListener(v ->
                startActivity(new Intent(this, DiziActivity.class)));
        findViewById(R.id.btnMovies).setOnClickListener(v ->
                startActivity(new Intent(this, FilmDetayActivity.class)));
    }
}
