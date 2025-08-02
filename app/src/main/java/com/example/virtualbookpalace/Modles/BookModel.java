package com.example.virtualbookpalace.Modles;

public class BookModel {
//    int bookimg;
    String id;
    String bookname, bookauthor, bookpages, bookisbn, bookprice;

    public BookModel(){}

    public BookModel(String id, String bookname, String bookauthor, String bookpages, String bookprice, String bookisbn) {
        this.id = id;
        this.bookname = bookname;
        this.bookauthor = bookauthor;
        this.bookpages = bookpages;
        this.bookprice = bookprice;
        this.bookisbn = bookisbn;
    }
    public BookModel(String bookname, String bookauthor, String bookpages) {
        this.bookname = bookname;
        this.bookauthor = bookauthor;
        this.bookpages = bookpages;
    }

//    public BookModel(int bookimg, String bookname, String bookauthor, String bookpages) {
//        this.bookimg = bookimg;
//        this.bookname = bookname;
//        this.bookauthor = bookauthor;
//        this.bookpages = bookpages;
//    }

//    public int getBookimg() {
//        return bookimg;
//    }
//
//    public void setBookimg(int bookimg) {
//        this.bookimg = bookimg;
//    }

    public String getBookname() {
        return bookname;
    }

    public String getBookisbn() {
        return bookisbn;
    }

    public void setBookisbn(String bookisbn) {
        this.bookisbn = bookisbn;
    }

    public String getBookprice() {
        return bookprice;
    }

    public void setBookprice(String bookprice) {
        this.bookprice = bookprice;
    }

    public void setBookname(String bookname) {
        this.bookname = bookname;
    }

    public String getBookauthor() {
        return bookauthor;
    }

    public void setBookauthor(String bookauthor) {
        this.bookauthor = bookauthor;
    }

    public String getBookpages() {
        return bookpages;
    }

    public void setBookpages(String bookpages) {
        this.bookpages = bookpages;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }
}
