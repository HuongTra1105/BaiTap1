package com.example.baitap1;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    EditText num1, den1, num2, den2;
    Button btnAdd;
    TextView tvResult;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        num1 = findViewById(R.id.num1);
        den1 = findViewById(R.id.den1);
        num2 = findViewById(R.id.num2);
        den2 = findViewById(R.id.den2);
        btnAdd = findViewById(R.id.btnAdd);
        tvResult = findViewById(R.id.tvResult);

        btnAdd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                calculateFraction();
            }
        });
    }
    private void calculateFraction() {
        try {
            // Lấy dữ liệu từ EditText
            int n1 = Integer.parseInt(num1.getText().toString());
            int d1 = Integer.parseInt(den1.getText().toString());
            int n2 = Integer.parseInt(num2.getText().toString());
            int d2 = Integer.parseInt(den2.getText().toString());

            if (d1 == 0 || d2 == 0) {
                tvResult.setText("Mẫu số không được bằng 0!");
                return;
            }
            int tu = n1 * d2 + n2 * d1;
            int mau = d1 * d2;

            int gcd = UCLN(tu, mau);
            tu /= gcd;
            mau /= gcd;

            tvResult.setText("Kết quả: " + tu + "/" + mau);

        } catch (NumberFormatException e) {
            tvResult.setText("Vui lòng nhập đủ số!");
        }
    }
    private int UCLN(int a, int b) {
        return b == 0 ? a : UCLN(b, a % b);
        }
}
