package com.example.goldzakatcalculate;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.core.graphics.Insets;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    EditText etWeight, etGoldValue;
    RadioGroup rgType;
    RadioButton rbKeep, rbWear;
    TextView tvTotalValue, tvPayable, tvZakat;
    Button btnCalculate, btnReset;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);

        // Toolbar setup
        Toolbar toolbar = findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);

        // Inputs
        etWeight = findViewById(R.id.etWeight);
        etGoldValue = findViewById(R.id.etGoldValue);

        rgType = findViewById(R.id.rgType);
        rbKeep = findViewById(R.id.rbKeep);
        rbWear = findViewById(R.id.rbWear);

        // Outputs
        tvTotalValue = findViewById(R.id.tvTotalValue);
        tvPayable = findViewById(R.id.tvPayable);
        tvZakat = findViewById(R.id.tvZakat);

        btnCalculate = findViewById(R.id.btnCalculate);
        btnReset = findViewById(R.id.btnReset);

        btnCalculate.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                calculateZakat();
            }
        });

        btnReset.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                resetForm();
            }
        });

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    // ZAKAT CALCULATION FUNCTION
    private void calculateZakat() {
        try {
            double weight = Double.parseDouble(etWeight.getText().toString());
            double goldValue = Double.parseDouble(etGoldValue.getText().toString());

            int selected = rgType.getCheckedRadioButtonId();
            double uruf;

            if (selected == rbKeep.getId()) {
                uruf = 85;  // keep gold
            } else if (selected == rbWear.getId()) {
                uruf = 200; // wear gold
            } else {
                Toast.makeText(this, "Please select gold type", Toast.LENGTH_SHORT).show();
                return;
            }

            // Total Gold Value
            double totalValue = weight * goldValue;

            // Zakat Payable Weight
            double payableWeight = weight - uruf;
            if (payableWeight < 0) payableWeight = 0;

            // Zakat Payable in RM
            double zakatPayable = payableWeight * goldValue;

            // Total Zakat 2.5%
            double totalZakat = zakatPayable * 0.025;

            // Display outputs
            tvTotalValue.setText("Total Gold Value: RM " + String.format("%.2f", totalValue));
            tvPayable.setText("Zakat Payable: RM " + String.format("%.2f", zakatPayable));
            tvZakat.setText("Total Zakat (2.5%): RM " + String.format("%.2f", totalZakat));

        } catch (Exception e) {
            Toast.makeText(this, "Please fill in all fields correctly", Toast.LENGTH_SHORT).show();
        }
    }

    // RESET FUNCTION

    private void resetForm() {
        etWeight.setText("");
        etGoldValue.setText("");
        rgType.clearCheck();

        tvTotalValue.setText("Total Gold Value: RM0.00");
        tvPayable.setText("Zakat Payable: RM0.00");
        tvZakat.setText("Total Zakat: RM0.00");
    }


    // MENU / ACTION BAR
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        MenuInflater inflater = getMenuInflater();
        inflater.inflate(R.menu.menu, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        int selected = item.getItemId();

        if (selected == R.id.menuAbout) {
            Intent intent = new Intent(this, AboutActivity.class);
            startActivity(intent);
            return true;

        } else if (selected == R.id.menuShare) {
            Intent shareIntent = new Intent(Intent.ACTION_SEND);
            shareIntent.setType("text/plain");
            shareIntent.putExtra(Intent.EXTRA_TEXT,
                    "Check out my Zakat Calculator App: https://github.com/2023479758-sketch/GoldZakatCalculate");
            startActivity(Intent.createChooser(shareIntent, "Share App"));
            return true;
        }

        return super.onOptionsItemSelected(item);
    }
}
