package com.example.whackamole;

import android.os.Bundle;
import androidx.gridlayout.widget.GridLayout;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    GridLayout MyGrid;
    final int holesNum = 9;
    private ArrayList<ImageView> holes = new ArrayList<>();
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        CreateBoard();

    }

    private void CreateBoard() {
        int colomns = (int)Math.sqrt(holesNum);
        MyGrid = findViewById(R.id.MyGrid);
        for (int i = 0; i < holesNum; i++)
        {
            int col = i % colomns;
            int row = i / colomns;

            GridLayout.LayoutParams params = new GridLayout.LayoutParams(
                    GridLayout.spec(row),
                    GridLayout.spec(col)
            );
            params.width = 250;
            params.height = 250;
            params.setMargins(10,10,10,10);

            ImageView hole = new ImageView(this);
            hole.setImageResource(R.drawable.hole);
            hole.setLayoutParams(params);
            MyGrid.addView(hole);

        }
    }
}