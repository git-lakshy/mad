package com.example.lab3;

import android.app.WallpaperManager;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

import java.io.IOException;

public class MainActivity extends AppCompatActivity {
    private final int[] wallpapers = {
            R.drawable.wallpaper1, R.drawable.wallpaper2, R.drawable.wallpaper3,
            R.drawable.wallpaper4, R.drawable.wallpaper5, R.drawable.wallpaper6
    };
    private int next = 0;

    Button changeWallpaper;
    WallpaperManager wpm;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        wpm = WallpaperManager.getInstance(this);
        changeWallpaper = findViewById(R.id.btn);
        changeWallpaper.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                setWallpaper();
            }
        });
    }

    // Sets the next wallpaper once for each button click.
    private void setWallpaper() {
        final int wallpaper = wallpapers[next];
        next = (next + 1) % wallpapers.length;
        // Setting a wallpaper is slow, so do it away from the UI thread.
        new Thread(() -> {
            try {
                wpm.setResource(wallpaper);
            } catch (IOException e) {
                e.printStackTrace();
            }
        }).start();
    }
}
