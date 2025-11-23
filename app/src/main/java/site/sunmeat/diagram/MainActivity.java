package site.sunmeat.diagram;

import android.graphics.Color;
import android.graphics.Paint;
import android.os.Bundle;
import android.widget.Toast;

import com.github.mikephil.charting.components.*;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.core.view.WindowInsetsControllerCompat;
import com.github.mikephil.charting.charts.PieChart;
import com.github.mikephil.charting.charts.LineChart;
import com.github.mikephil.charting.components.Description;
import com.github.mikephil.charting.components.Legend;
import com.github.mikephil.charting.data.Entry;
import com.github.mikephil.charting.data.LineData;
import com.github.mikephil.charting.data.LineDataSet;
import com.github.mikephil.charting.data.PieData;
import com.github.mikephil.charting.data.PieDataSet;
import com.github.mikephil.charting.data.PieEntry;
import com.github.mikephil.charting.formatter.IndexAxisValueFormatter;
import com.github.mikephil.charting.formatter.PercentFormatter;
import com.github.mikephil.charting.highlight.Highlight;
import com.github.mikephil.charting.listener.OnChartValueSelectedListener;
import com.github.mikephil.charting.utils.ColorTemplate;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity implements OnChartValueSelectedListener {

    String[] info =  {"Пн", "Вт", "Ср", "Чт", "Пт", "Сб", "Нд"};

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);


        WindowCompat.setDecorFitsSystemWindows(getWindow(), false);
        WindowInsetsControllerCompat controller =
                new WindowInsetsControllerCompat(getWindow(), getWindow().getDecorView());
        controller.hide(WindowInsetsCompat.Type.systemBars());
        controller.setSystemBarsBehavior(
                WindowInsetsControllerCompat.BEHAVIOR_SHOW_TRANSIENT_BARS_BY_SWIPE);

        LineChart chart = findViewById(R.id.linechart);

        List<Entry> values = new ArrayList<>();
        values.add(new Entry(0, 5));
        values.add(new Entry(1, 4));
        values.add(new Entry(2, 3));
        values.add(new Entry(3, 3));
        values.add(new Entry(4, 5));
        values.add(new Entry(5, 8));
        values.add(new Entry(6, 8));


        LineDataSet dataSet = new LineDataSet(values, "");

        dataSet.setLineWidth(3f);
        dataSet.setColor(ColorTemplate.COLORFUL_COLORS[0]);
        dataSet.setCircleColor(ColorTemplate.COLORFUL_COLORS[3]);
        dataSet.setCircleRadius(5f);
        dataSet.setValueTextSize(12f);
        dataSet.setValueTextColor(Color.DKGRAY);

        LineData data = new LineData(dataSet);
        chart.setData(data);

        Legend l = chart.getLegend();
        l.setVerticalAlignment(Legend.LegendVerticalAlignment.TOP);
        l.setHorizontalAlignment(Legend.LegendHorizontalAlignment.RIGHT);
        l.setDrawInside(false);

        XAxis x = chart.getXAxis();
        x.setPosition(XAxis.XAxisPosition.BOTTOM);
        x.setGranularity(1f);
        x.setValueFormatter(new IndexAxisValueFormatter(info));

        Description d = new Description();
        d.setTextSize(16);
        d.setPosition(65, 50);
        d.setTextAlign(Paint.Align.LEFT);
        d.setText("Кількість годин сну за тиждень:");
        chart.setDescription(d);

        chart.animateXY(1500, 1500);

        chart.setOnChartValueSelectedListener(this);
    }

    @Override
    public void onValueSelected(Entry e, Highlight h) {
        if (e == null) return;

        int ind = (int) h.getX();

        Toast.makeText(this,
                "Value: " + e.getY() + " → " + info[ind],
                Toast.LENGTH_SHORT).show();
    }

    @Override
    public void onNothingSelected() {
        //nothing
    }
}