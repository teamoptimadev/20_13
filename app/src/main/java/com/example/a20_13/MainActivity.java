package com.example.a20_13;



import androidx.appcompat.app.AppCompatActivity;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

public class MainActivity extends AppCompatActivity {

    EditText editPrincipal, editRate, editMonths;
    Button btnCalculate;
    TextView textResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        editPrincipal = findViewById(R.id.editPrincipal);
        editRate = findViewById(R.id.editRate);
        editMonths = findViewById(R.id.editMonths);
        btnCalculate = findViewById(R.id.btnCalculate);
        textResult = findViewById(R.id.textResult);

        btnCalculate.setOnClickListener(v -> calculateEMI());
    }

    private void calculateEMI() {
        double P = Double.parseDouble(editPrincipal.getText().toString());
        double annualRate = Double.parseDouble(editRate.getText().toString());
        int months = Integer.parseInt(editMonths.getText().toString());

        double R = annualRate / 12 / 100;


        double emi = (P * R * Math.pow(1 + R, months)) /
                (Math.pow(1 + R, months) - 1);

        StringBuilder breakdown = new StringBuilder();
        breakdown.append("EMI per month: ₹").append(String.format("%.2f", emi)).append("\n\n");
        breakdown.append("Month-wise Payment Breakdown:\n\n");

        double balance = P;

        for (int i = 1; i <= months; i++) {
            double interest = balance * R;
            double principal = emi - interest;
            balance -= principal;

            breakdown.append("Month ").append(i).append(":\n")
                    .append("  Principal: ₹").append(String.format("%.2f", principal)).append("\n")
                    .append("  Interest: ₹").append(String.format("%.2f", interest)).append("\n")
                    .append("  Balance: ₹").append(String.format("%.2f", Math.max(balance, 0))).append("\n\n");
        }

        textResult.setText(breakdown.toString());
    }
}
