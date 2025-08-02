package com.example.virtualbookpalace.Adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.virtualbookpalace.Modles.BookModel;
import com.example.virtualbookpalace.R;

import java.util.ArrayList;

public class BookAdapter extends RecyclerView.Adapter<BookAdapter.viewHolder>{
ArrayList<BookModel> list;
Context context;

    public ArrayList<BookModel> getList() {
        return list;
    }

    public void setList(ArrayList<BookModel> list) {
        this.list = list;
    }

    public Context getContext() {
        return context;
    }

    public void setContext(Context context) {
        this.context = context;
    }

    public BookAdapter(ArrayList<BookModel> list, Context context) {
        this.list = list;
        this.context = context;
    }

    @NonNull
    @Override
    public viewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.rc_view_element,parent,false);
        return new viewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull viewHolder holder, int position) {
        BookModel bookModel = list.get(position);
        holder.bookname.setText(bookModel.getBookname());
        //holder.bookimg.setImageResource(bookModel.getBookimg());
        holder.bookauthor.setText(bookModel.getBookauthor());
        holder.bookpages.setText(bookModel.getBookpages());
    }

    @Override
    public int getItemCount() {
        return list.size();
    }

    public class viewHolder extends RecyclerView.ViewHolder{
        ImageView bookimg;
        TextView bookname, bookauthor, bookpages;

        public viewHolder(@NonNull View itemView) {
            super(itemView);
            bookimg = itemView.findViewById(R.id.bookimg);
            bookauthor = itemView.findViewById(R.id.bookauthor);
            bookname = itemView.findViewById(R.id.bookname);
            bookpages = itemView.findViewById(R.id.bookpages);
        }
    }
}














