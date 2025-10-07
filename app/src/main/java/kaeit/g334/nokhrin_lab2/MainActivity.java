package kaeit.g334.nokhrin_lab2;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.lang.reflect.Array;

public class MainActivity extends AppCompatActivity {

    Spinner spFrom;
    Spinner spTo;
    EditText etFrom;
    TextView tvTo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        spFrom = findViewById(R.id.spinner_from);
        spTo = findViewById(R.id.spinner_to);
        etFrom = findViewById(R.id.plain_from);
        tvTo = findViewById(R.id.inf_to);


        ArrayAdapter <String> adp = new <String> ArrayAdapter(this, android.R.layout.simple_list_item_1);

        adp.add("mm");
        adp.add("cm");
        adp.add("m");
        adp.add("km");


        spFrom.setAdapter(adp);
        spTo.setAdapter(adp);
    }

    public void on_convert(View v)
    {
        String inputText = etFrom.getText().toString().trim();
        if (inputText.isEmpty()) {
            Toast.makeText(this, "Error: Введите значение для конвертации", Toast.LENGTH_LONG).show();
            tvTo.setText("Error");
            return;
        }

        double from = Double.parseDouble(etFrom.getText().toString());

        String sFrom = (String) spFrom.getSelectedItem();
        String sTo = (String) spTo.getSelectedItem();

        double to = 0.0;

        if (sFrom.equals("mm")) {

            if (sTo.equals("mm")) to = from * 1.0;
            if (sTo.equals("cm")) to = from * 0.1;
            if (sTo.equals("m")) to = from * 0.001;
            if (sTo.equals("km")) to = from * 0.000001;
        }

        tvTo.setText(String.valueOf(to));

    }
}
