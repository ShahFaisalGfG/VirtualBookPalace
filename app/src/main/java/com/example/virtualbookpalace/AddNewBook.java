package com.example.virtualbookpalace;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.example.virtualbookpalace.Adapters.BookAdapter;
import com.example.virtualbookpalace.Modles.BookModel;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import com.google.firebase.storage.FirebaseStorage;
import com.google.firebase.storage.StorageReference;
import com.google.firebase.storage.UploadTask;


import java.util.ArrayList;
import java.util.Objects;

public class AddNewBook extends AppCompatActivity {
    ImageView newbookimage;
    EditText newbookname, newbookauthor, newbookisbn, newbookpages, newbookprice;
    DatabaseReference databaseReference;

    //For storing image from
    String bookimage;
    DatabaseReference reference;
    FirebaseDatabase firebaseDatabase;
    FirebaseStorage firebaseStorage;
    ActivityResultLauncher<String> launcher;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_new_book);
        reference = FirebaseDatabase.getInstance().getReference("Books");
        //binding
        newbookimage = (ImageView) findViewById(R.id.newbookimage);
        newbookname = (EditText) findViewById(R.id.newbookname);
        newbookauthor = (EditText) findViewById(R.id.newbookauthor);
        newbookisbn = (EditText) findViewById(R.id.newbookisbn);
        newbookpages = (EditText) findViewById(R.id.newbookpages);
        newbookprice = (EditText) findViewById(R.id.newbookprice);

        firebaseDatabase = FirebaseDatabase.getInstance();
        firebaseStorage = FirebaseStorage.getInstance();

        //retrieving image from th database
//        firebaseDatabase.getReference().child("image").addValueEventListener(new ValueEventListener() {
//            @Override
//            public void onDataChange(@NonNull DataSnapshot snapshot) {
//                String image = snapshot.getValue(String.class);
//                Picasso.get().load(image).into(newbookimage);
//            }
//
//            @Override
//            public void onCancelled(@NonNull DatabaseError error) {
//
//            }
//        });

//        launcher = registerForActivityResult(new ActivityResultContracts.GetContent(), new ActivityResultCallback<Uri>() {
//            @Override
//            public void onActivityResult(Uri result) {
//                newbookimage.setImageURI(result);
//
//                final StorageReference storageReference = Objects.requireNonNull(firebaseStorage.getReference()).child("bookimages");
//                storageReference.putFile(result).addOnSuccessListener(new OnSuccessListener<UploadTask.TaskSnapshot>() {
//                    @Override
//                    public void onSuccess(UploadTask.TaskSnapshot taskSnapshot) {
//                        storageReference.getDownloadUrl().addOnSuccessListener(new OnSuccessListener<Uri>() {
//                            @Override
//                            public void onSuccess(Uri uri) {
//                                bookimage = result.toString();
//                                firebaseDatabase.getReference().child("bookimages").setValue(result.toString()).addOnSuccessListener(new OnSuccessListener<Void>() {
//                                    @Override
//                                    public void onSuccess(Void unused) {
//                                        Toast.makeText(AddNewBook.this, "Image Uploaded", Toast.LENGTH_SHORT).show();
//                                    }
//                                });
//                            }
//                        });
//                    }
//                });
//            }
//        });

        //create connection
        databaseReference = FirebaseDatabase.getInstance().getReference().child("Books");
    }

    public void AddSaveNewBook(View view) {
        String NBname = newbookname.getText().toString();
        String NBauthor = newbookauthor.getText().toString();
        String NBisbn = newbookisbn.getText().toString();
        String NBpages = newbookpages.getText().toString();
        String NBprice = newbookprice.getText().toString();

        ArrayList<BookModel> list = new ArrayList<>();
        list.add(new BookModel(NBname, NBauthor, NBpages));
        String id = reference.push().getKey();
        BookModel bm = new BookModel(id, NBname, NBauthor, NBpages, NBprice,NBisbn);


        //Novel n = new Novel(id, Name, Chp_no, Description, Data);
        reference.child(id).setValue(bm).addOnCompleteListener(new OnCompleteListener<Void>() {
            @Override
            public void onComplete(@NonNull Task<Void> task) {
                Toast.makeText(AddNewBook.this, "Data Saved Suck sessfully", Toast.LENGTH_SHORT).show();
                newbookname.setText("");
                newbookauthor.setText("");
                newbookisbn.setText("");
                newbookpages.setText("");
                newbookprice.setText("");

            }
        });


/*    public void AddNewBookImg(View view) {
        launcher.launch("image/*");
    }*/
    }
}


















