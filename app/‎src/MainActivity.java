package com.tecno.screenfix;

import android.app.Activity;
import android.os.Bundle;
import android.graphics.Color;
import android.view.Gravity;
import android.view.View;
import android.view.WindowManager;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

public class MainActivity extends Activity {
    private View testArea;
    private TextView status;
    private int index = -1;
    private final int[] colors = {Color.WHITE, Color.BLACK, Color.RED, Color.GREEN, Color.BLUE, Color.GRAY};
    private final String[] names = {"Белый", "Чёрный", "Красный", "Зелёный", "Синий", "Серый"};

    @Override public void onCreate(Bundle state) {
        super.onCreate(state);
        getWindow().setFlags(WindowManager.LayoutParams.FLAG_FULLSCREEN, WindowManager.LayoutParams.FLAG_FULLSCREEN);
        LinearLayout root = new LinearLayout(this);
        root.setOrientation(LinearLayout.VERTICAL);
        root.setPadding(22, 24, 22, 18);
        root.setBackgroundColor(Color.rgb(17, 19, 25));

        TextView title = new TextView(this);
        title.setText("TECNO Screen Fix");
        title.setTextColor(Color.WHITE);
        title.setTextSize(25);
        title.setGravity(Gravity.CENTER);
        root.addView(title, new LinearLayout.LayoutParams(-1, -2));

        TextView info = new TextView(this);
        info.setText("Диагностика экрана • Spark 40 Pro+");
        info.setTextColor(Color.LTGRAY);
        info.setTextSize(14);
        info.setGravity(Gravity.CENTER);
        root.addView(info, new LinearLayout.LayoutParams(-1, -2));

        testArea = new View(this);
        testArea.setBackgroundColor(Color.WHITE);
        LinearLayout.LayoutParams areaParams = new LinearLayout.LayoutParams(-1, 0, 1);
        areaParams.setMargins(0, 18, 0, 14);
        root.addView(testArea, areaParams);

        status = new TextView(this);
        status.setText("Нажми «Следующий цвет». Проверь, остаётся ли пятно в одном месте.");
        status.setTextColor(Color.WHITE);
        status.setTextSize(14);
        status.setGravity(Gravity.CENTER);
        root.addView(status, new LinearLayout.LayoutParams(-1, -2));

        Button next = new Button(this);
        next.setText("Следующий цвет");
        next.setOnClickListener(v -> showNext());
        root.addView(next, new LinearLayout.LayoutParams(-1, -2));

        Button exit = new Button(this);
        exit.setText("Выйти из теста");
        exit.setOnClickListener(v -> finish());
        root.addView(exit, new LinearLayout.LayoutParams(-1, -2));

        TextView warning = new TextView(this);
        warning.setText("Важно: приложение только проверяет отображение. Оно не восстанавливает матрицу и не исправляет физические повреждения.");
        warning.setTextColor(Color.LTGRAY);
        warning.setTextSize(12);
        warning.setGravity(Gravity.CENTER);
        LinearLayout.LayoutParams wp = new LinearLayout.LayoutParams(-1, -2);
        wp.topMargin = 8;
        root.addView(warning, wp);
        setContentView(root);
    }

    private void showNext() {
        index = (index + 1) % colors.length;
        testArea.setBackgroundColor(colors[index]);
        status.setText("Тестовый цвет: " + names[index] + " (" + (index + 1) + "/" + colors.length + ")");
    }
}
