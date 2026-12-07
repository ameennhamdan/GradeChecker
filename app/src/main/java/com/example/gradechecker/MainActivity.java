package com.example.gradechecker;

import android.os.Bundle;

import com.google.android.material.snackbar.Snackbar;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.navigation.NavController;
import androidx.navigation.ui.AppBarConfiguration;
import androidx.navigation.ui.NavigationUI;
import androidx.navigation.fragment.NavHostFragment;

import com.example.gradechecker.databinding.ActivityMainBinding;

import android.util.Log;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {
    private static final String TAG = "GradeChecker";
    private EditText etMark;
    private TextView tvGrade;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etMark = findViewById(R.id.etMark);
        tvGrade = findViewById(R.id.tvGrade);
        Button btnCheck = findViewById(R.id.btnCheck);

        btnCheck.setOnClickListener(v -> {
            String text = etMark.getText().toString();
            if (text.isEmpty()) {
                etMark.setError("Enter a mark");
                return;
            }
            int mark = Integer.parseInt(text);

            Log.d(TAG, "mark = " + mark);
            tvGrade.setText("Grade: " + toGrade(mark));
        });
    }

    private String toGrade(int mark) {
        if (mark >= 80) return "A";
        else if (mark >= 65) return "B";
        else if (mark >= 50) return "C";
        else if (mark >= 40) return "D";
        else return "F (fail)";
    }
}

