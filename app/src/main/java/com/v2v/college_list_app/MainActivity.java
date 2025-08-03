package com.v2v.college_list_app;


import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    EditText nameET, locationET;
    Button button;
    RecyclerView recyclerView;
    List<College> collegeList;
    CollegeAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        nameET = findViewById(R.id.name);
        locationET = findViewById(R.id.location);
        button = findViewById(R.id.btn);
        recyclerView = findViewById(R.id.recyclerView);

        collegeList = new ArrayList<>();
        adapter = new CollegeAdapter(this, collegeList);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);

        // Pre-added items
        collegeList.add(new College("VESIT", "Chembur"));
        collegeList.add(new College("DMPC", "MSBTE"));
        adapter.notifyDataSetChanged();

        // Add on button click
        button.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(MainActivity.this, "added sucessfully", Toast.LENGTH_SHORT).show();
                String name = nameET.getText().toString().trim();
                String location = locationET.getText().toString().trim();

                if (!name.isEmpty() && !location.isEmpty()) {
                    collegeList.add(new College(name, location));
                    adapter.notifyItemInserted(collegeList.size() - 1);

                    nameET.setText("");
                    locationET.setText("");
                }
            }
        });
    }
}