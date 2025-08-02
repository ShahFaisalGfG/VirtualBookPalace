package com.example.virtualbookpalace;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.SearchView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.virtualbookpalace.Adapters.BookAdapter;
import com.example.virtualbookpalace.Modles.BookModel;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {
    SearchView searchView;
    RecyclerView recyclerView;
    Button userlogout;
    DatabaseReference reference;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        recyclerView = findViewById(R.id.rc_view);
        userlogout = findViewById(R.id.logoutBtn);
        searchView = findViewById(R.id.searchbar);
        reference = FirebaseDatabase.getInstance().getReference("Books");

        userlogout.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                FirebaseAuth.getInstance().signOut();
                startActivity(new Intent(getApplicationContext(), Login.class));
                finish();
            }
        });

        ArrayList<BookModel> list = new ArrayList<>();


        //Getting Data to Display
        reference.addValueEventListener(new ValueEventListener() {
                                            @Override
                                            public void onDataChange(@NonNull DataSnapshot snapshot) {
                                                list.clear();
                                                for (DataSnapshot node : snapshot.getChildren()) {
                                                    BookModel bm = node.getValue(BookModel.class);
                                                    list.add(bm);
                                                }
                                                BookAdapter bookAdapter = new BookAdapter(list, MainActivity.this);
                                                recyclerView.setAdapter(bookAdapter);
                                                LinearLayoutManager linearLayoutManager = new LinearLayoutManager(MainActivity.this);
                                                recyclerView.setLayoutManager(linearLayoutManager);
//                                                GridLayoutManager gridLayoutManager = new GridLayoutManager(MainActivity.this, 2);
//                                                recyclerView.setLayoutManager(gridLayoutManager);

                                            }

                                            @Override
                                            public void onCancelled(@NonNull DatabaseError error) {
                                                Toast.makeText(MainActivity.this, error.getMessage(), Toast.LENGTH_SHORT).show();
                                            }

                                        });

//        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this, LinearLayoutManager.HORIZONTAL,false); // change false to true for reverse scrolling.
//        recyclerView.setLayoutManager(linearLayoutManager);

//        GridLayoutManager gridLayoutManager = new GridLayoutManager(this, 2);
//        recyclerView.setLayoutManager(gridLayoutManager);

//        StaggeredGridLayoutManager staggeredGridLayoutManager = new StaggeredGridLayoutManager(2, StaggeredGridLayoutManager.VERTICAL);
//        recyclerView.setLayoutManager(staggeredGridLayoutManager);

//        StaggeredGridLayoutManager staggeredGridLayoutManager = new StaggeredGridLayoutManager(4, StaggeredGridLayoutManager.HORIZONTAL);
//        recyclerView.setLayoutManager(staggeredGridLayoutManager);

    }

    public void AddToCart(View view) {
    }
}

















