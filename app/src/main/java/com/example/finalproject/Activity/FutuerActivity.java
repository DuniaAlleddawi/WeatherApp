package com.example.finalproject.Activity;

import android.content.Intent;
import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.finalproject.Adapters.FutureAdapters;
import com.example.finalproject.Domains.FutureDomain;
import com.example.finalproject.R;

import java.util.ArrayList;

public class FutuerActivity extends AppCompatActivity {
  private RecyclerView.Adapter adapterTommorow;

    public RecyclerView recyclerView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_futuer);
        initRecyclerView();
        setVariable();
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
    }

    private void setVariable() {
        ConstraintLayout backBtn=findViewById(R.id.backBtn);
        backBtn.setOnClickListener(v -> startActivity(new Intent(FutuerActivity.this,MainActivity.class)));
    }



    private void initRecyclerView() {
        ArrayList<FutureDomain> items=new ArrayList<>();
        items.add(new FutureDomain("Sat","cloudy","cloudy",24,10));
        items.add(new FutureDomain("Sun","rainy","rainy",20,13));
        items.add(new FutureDomain("Mon","sun","sun",30,18));
        items.add(new FutureDomain("Tue","windy","windy",16,12));
        items.add(new FutureDomain("Wen","storm","storm",22,13));
        items.add(new FutureDomain("Thu","cloudy_sunny","cloudy_sunny",26,15));
        items.add(new FutureDomain("Fri","sun","sun",36,22));

         recyclerView = findViewById(R.id.view2);
         recyclerView.setLayoutManager(new LinearLayoutManager(this,LinearLayoutManager.VERTICAL,false));

         adapterTommorow = new FutureAdapters(items);
         recyclerView.setAdapter(adapterTommorow);

    }

}