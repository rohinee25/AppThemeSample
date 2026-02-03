package me.rohinee.samplethemeapp;

import android.graphics.Color;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        
        // IMPORTANT: Set status bar color BEFORE setContentView
        setStatusBarColor();
        
        setContentView(R.layout.activity_main);
    }
    
    /**
     * Method to set status bar color programmatically
     * The status bar is the top system bar showing battery, time, WiFi, etc.
     */
    private void setStatusBarColor() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.LOLLIPOP) {
            Window window = getWindow();
            
            // Clear any translucent status bar flags
            window.clearFlags(WindowManager.LayoutParams.FLAG_TRANSLUCENT_STATUS);
            
            // Enable drawing system bar backgrounds
            window.addFlags(WindowManager.LayoutParams.FLAG_DRAWS_SYSTEM_BAR_BACKGROUNDS);
            
            // Set the status bar color directly using Color.parseColor for a vibrant orange
            // This is the bar at the VERY TOP showing battery, time, WiFi icons
            window.setStatusBarColor(Color.parseColor("#FFFF5722")); // Vibrant Orange
            
            // Use light (white) icons on the dark orange background
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.M) {
                View decorView = window.getDecorView();
                // Remove light status bar flag to use white/light icons
                decorView.setSystemUiVisibility(1);
            }
        }
    }
}
