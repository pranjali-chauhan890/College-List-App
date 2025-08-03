package com.v2v.college_list_app;


import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class CollegeAdapter extends RecyclerView.Adapter<CollegeAdapter.CollegeViewHolder> {

    Context context;
    List<College> collegeList;

    public CollegeAdapter(Context context, List<College> collegeList) {
        this.context = context;
        this.collegeList = collegeList;
    }

    @NonNull
    @Override
    public CollegeViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.college_item, parent, false);
        return new CollegeViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CollegeViewHolder holder, int position) {
        College college = collegeList.get(position);
        holder.nameTV.setText(college.getName());
        holder.locationTV.setText(college.getLocation());
    }

    @Override
    public int getItemCount() {
        return collegeList.size();
    }

    public static class CollegeViewHolder extends RecyclerView.ViewHolder {
        TextView nameTV, locationTV;

        public CollegeViewHolder(@NonNull View itemView) {
            super(itemView);
            nameTV = itemView.findViewById(R.id.collegeName);
            locationTV = itemView.findViewById(R.id.collegeLocation);
        }
    }
}
