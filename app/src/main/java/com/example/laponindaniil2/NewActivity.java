package com.example.laponindaniil2;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class NewActivity extends AppCompatActivity {

    private static final String TAG = "Lifecycle_Second";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_new);
        Log.d(TAG, "onCreate() вызван");

        // Получение данных
        Intent intent = getIntent();
        String fio = intent.getStringExtra("KEY_FIO");
        String group = intent.getStringExtra("KEY_GROUP");
        String age = intent.getStringExtra("KEY_AGE");
        String grade = intent.getStringExtra("KEY_GRADE");

        // Вывод данных
        TextView tvFio = findViewById(R.id.tvFio);
        TextView tvGroup = findViewById(R.id.tvGroup);
        TextView tvAge = findViewById(R.id.tvAge);
        TextView tvGrade = findViewById(R.id.tvGrade);

        tvFio.setText("ФИО: " + (fio != null ? fio : "не указано"));
        tvGroup.setText("Группа: " + (group != null ? group : "не указано"));
        tvAge.setText("Возраст: " + (age != null ? age : "не указано"));
        tvGrade.setText("Оценка: " + (grade != null ? grade : "не указано"));
    }

    // Методы жизненного цикла
    @Override protected void onStart() { super.onStart(); Log.d(TAG, "onStart() вызван"); }
    @Override protected void onResume() { super.onResume(); Log.d(TAG, "onResume() вызван"); }
    @Override protected void onPause() { super.onPause(); Log.d(TAG, "onPause() вызван"); }
    @Override protected void onStop() { super.onStop(); Log.d(TAG, "onStop() вызван"); }
    @Override protected void onDestroy() { super.onDestroy(); Log.d(TAG, "onDestroy() вызван"); }
}