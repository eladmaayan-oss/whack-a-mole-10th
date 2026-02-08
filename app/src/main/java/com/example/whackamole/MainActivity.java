package com.example.whackamole;

import android.os.Bundle;
import androidx.gridlayout.widget.GridLayout;

import android.os.Handler;
import android.view.View;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.Random;

public class MainActivity extends AppCompatActivity {

    GridLayout MyGrid;
    final int holesNum = 9;
    int moleIndex = 0;
    private Runnable moleRunnable;
    private Handler handler;
    int currentMoleIndex = -1;
    Random rnd;
    private ArrayList<ImageView> holes;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Initialize();
        CreateBoard();
        handler.post(moleRunnable);



    }

    private void Initialize() {
        handler = new Handler();
        holes = new ArrayList<>();
        rnd = new Random();
        MyGrid = findViewById(R.id.MyGrid);
        moleRunnable = new Runnable() {
            @Override
            public void run() {
                if (currentMoleIndex != -1) {
                    holes.get(currentMoleIndex).setImageResource(R.drawable.hole);
                }
                    moleIndex = rnd.nextInt(holesNum);
                holes.get(moleIndex).setImageResource(R.drawable.mole);
                currentMoleIndex = moleIndex;
                handler.postDelayed(this, 1000);

            }
        };
    }

    private void CreateBoard() {
        int colomns = (int)Math.sqrt(holesNum);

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
            hole.setTag(i);
            hole.setImageResource(R.drawable.hole);
            hole.setLayoutParams(params);
            hole.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                   int clickedHole = (int) v.getTag();

                }
            });
            holes.add(hole);
            MyGrid.addView(hole);

        }
    }
}