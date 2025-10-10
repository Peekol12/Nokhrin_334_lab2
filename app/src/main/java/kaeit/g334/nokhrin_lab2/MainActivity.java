package kaeit.g334.nokhrin_lab2;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    Spinner spFrom;
    Spinner spTo;
    EditText etFrom;
    TextView tvTo;

    RadioButton rbtLgth;
    RadioButton rbtTime;
    RadioButton rbtWgh;
    RadioGroup radioGroup;

    ArrayAdapter<String> adp;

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

        // Инициализация RadioButton и RadioGroup
        rbtLgth = findViewById(R.id.rb_len);
        rbtTime = findViewById(R.id.rb_time);
        rbtWgh = findViewById(R.id.rb_weh);
        radioGroup = findViewById(R.id.rgroup);

        // Ваш код адаптера
        adp = new ArrayAdapter<String>(this, android.R.layout.simple_list_item_1);

        // Начальная загрузка единиц длины (по умолчанию)
        loadLengthUnits();

        spFrom.setAdapter(adp);
        spTo.setAdapter(adp);

        // Обработчик переключения RadioButton
        radioGroup.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(RadioGroup group, int checkedId) {
                if (checkedId == R.id.rb_len) {
                    loadLengthUnits();
                } else if (checkedId == R.id.rb_weh) {
                    loadWeightUnits();
                } else if (checkedId == R.id.rb_time) {
                    loadTimeUnits();
                }
            }
        });
    }

    private void loadLengthUnits() {
        adp.clear();
        adp.add("mm");
        adp.add("cm");
        adp.add("m");
        adp.add("km");
        adp.notifyDataSetChanged();
    }

    private void loadWeightUnits() {
        adp.clear();
        adp.add("g");
        adp.add("kg");
        adp.add("t");
        adp.add("lb");
        adp.notifyDataSetChanged();
    }

    private void loadTimeUnits() {
        adp.clear();
        adp.add("sec");
        adp.add("min");
        adp.add("hour");
        adp.add("day");
        adp.notifyDataSetChanged();
    }

    public void on_convert(View v) {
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

        // Определяем тип конвертации по выбранному RadioButton
        if (rbtLgth.isChecked()) {
            to = convertLength(from, sFrom, sTo);
        } else if (rbtWgh.isChecked()) {
            to = convertWeight(from, sFrom, sTo);
        } else if (rbtTime.isChecked()) {
            to = convertTime(from, sFrom, sTo);
        }

        tvTo.setText(String.valueOf(to));
    }

    private double convertLength(double from, String sFrom, String sTo) {
        double to = 0.0;

        if (sFrom.equals("mm")) {
            if (sTo.equals("mm")) to = from * 1.0;
            if (sTo.equals("cm")) to = from * 0.1;
            if (sTo.equals("m")) to = from * 0.001;
            if (sTo.equals("km")) to = from * 0.000001;
        } else if (sFrom.equals("cm")) {
            if (sTo.equals("mm")) to = from * 10.0;
            if (sTo.equals("cm")) to = from * 1.0;
            if (sTo.equals("m")) to = from * 0.01;
            if (sTo.equals("km")) to = from * 0.00001;
        } else if (sFrom.equals("m")) {
            if (sTo.equals("mm")) to = from * 1000.0;
            if (sTo.equals("cm")) to = from * 100.0;
            if (sTo.equals("m")) to = from * 1.0;
            if (sTo.equals("km")) to = from * 0.001;
        } else if (sFrom.equals("km")) {
            if (sTo.equals("mm")) to = from * 1000000.0;
            if (sTo.equals("cm")) to = from * 100000.0;
            if (sTo.equals("m")) to = from * 1000.0;
            if (sTo.equals("km")) to = from * 1.0;
        }

        return to;
    }

    private double convertWeight(double from, String sFrom, String sTo) {
        double to = 0.0;

        if (sFrom.equals("g")) {
            if (sTo.equals("g")) to = from * 1.0;
            if (sTo.equals("kg")) to = from * 0.001;
            if (sTo.equals("t")) to = from * 0.000001;
            if (sTo.equals("lb")) to = from * 0.00220462;
        } else if (sFrom.equals("kg")) {
            if (sTo.equals("g")) to = from * 1000.0;
            if (sTo.equals("kg")) to = from * 1.0;
            if (sTo.equals("t")) to = from * 0.001;
            if (sTo.equals("lb")) to = from * 2.20462;
        } else if (sFrom.equals("t")) {
            if (sTo.equals("g")) to = from * 1000000.0;
            if (sTo.equals("kg")) to = from * 1000.0;
            if (sTo.equals("t")) to = from * 1.0;
            if (sTo.equals("lb")) to = from * 2204.62;
        } else if (sFrom.equals("lb")) {
            if (sTo.equals("g")) to = from * 453.592;
            if (sTo.equals("kg")) to = from * 0.453592;
            if (sTo.equals("t")) to = from * 0.000453592;
            if (sTo.equals("lb")) to = from * 1.0;
        }

        return to;
    }

    private double convertTime(double from, String sFrom, String sTo) {
        double to = 0.0;

        if (sFrom.equals("sec")) {
            if (sTo.equals("sec")) to = from * 1.0;
            if (sTo.equals("min")) to = from / 60.0;
            if (sTo.equals("hour")) to = from / 3600.0;
            if (sTo.equals("day")) to = from / 86400.0;
        } else if (sFrom.equals("min")) {
            if (sTo.equals("sec")) to = from * 60.0;
            if (sTo.equals("min")) to = from * 1.0;
            if (sTo.equals("hour")) to = from / 60.0;
            if (sTo.equals("day")) to = from / 1440.0;
        } else if (sFrom.equals("hour")) {
            if (sTo.equals("sec")) to = from * 3600.0;
            if (sTo.equals("min")) to = from * 60.0;
            if (sTo.equals("hour")) to = from * 1.0;
            if (sTo.equals("day")) to = from / 24.0;
        } else if (sFrom.equals("day")) {
            if (sTo.equals("sec")) to = from * 86400.0;
            if (sTo.equals("min")) to = from * 1440.0;
            if (sTo.equals("hour")) to = from * 24.0;
            if (sTo.equals("day")) to = from * 1.0;
        }

        return to;
    }
}