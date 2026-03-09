package com.example.laponindaniil2;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private EditText editFio, editGroup, editAge, editGrade;
    private static final String TAG = "Lifecycle_Main";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        Log.d(TAG, "onCreate() вызван");

        // Инициализация элементов
        editFio = findViewById(R.id.editFio);
        editGroup = findViewById(R.id.editGroup);
        editAge = findViewById(R.id.editAge);
        editGrade = findViewById(R.id.editGrade);

        // Программный переход
        Button btnProgrammatic = findViewById(R.id.btnProgrammatic);
        btnProgrammatic.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                openSecondActivityProgrammatically();
            }
        });
    }

    // Метод для декларативного перехода (вызывается из XML)
    public void onDeclarativeButtonClick(View view) {
        sendDataToSecondActivity();
    }

    private void openSecondActivityProgrammatically() {
        sendDataToSecondActivity();
    }

    private void sendDataToSecondActivity() {
        String fio = editFio.getText().toString().trim();
        String group = editGroup.getText().toString().trim();
        String age = editAge.getText().toString().trim();
        String grade = editGrade.getText().toString().trim();

        Intent intent = new Intent(MainActivity.this, NewActivity.class);
        intent.putExtra("KEY_FIO", fio);
        intent.putExtra("KEY_GROUP", group);
        intent.putExtra("KEY_AGE", age);
        intent.putExtra("KEY_GRADE", grade);

        startActivity(intent);
    }

    // Методы жизненного цикла
    @Override protected void onStart() { super.onStart(); Log.d(TAG, "onStart() вызван"); }
    @Override protected void onResume() { super.onResume(); Log.d(TAG, "onResume() вызван"); }
    @Override protected void onPause() { super.onPause(); Log.d(TAG, "onPause() вызван"); }
    @Override protected void onStop() { super.onStop(); Log.d(TAG, "onStop() вызван"); }
    @Override protected void onDestroy() { super.onDestroy(); Log.d(TAG, "onDestroy() вызван"); }
}