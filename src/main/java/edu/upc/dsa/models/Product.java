package edu.upc.dsa.models;

import edu.upc.dsa.util.RandomUtils;

import java.util.Date;

public class Product {
    Date data;

    public Date getData() {
        System.out.println();
        return data;
    }

    public void setData(Date data) {
        this.data = data;
    }

    String id;
    String titulo;
    String singer;
    static int lastId;

    public Product() {
        this.setId(RandomUtils.getId());
    }
    public Product(String title, String singer) {
        this(null, title, singer);
    }

    public Product(String id, String title, String singer) {
        this();
        if (id != null) this.setId(id);
        this.setSinger(singer);
        this.setTitle(title);
    }

    public String getId() {
        return this.id;
    }

    public void setId(String id) {
        this.id=id;
    }


    public String getTitle() {
        return titulo;
    }

    public void setTitle(String title) {
        this.titulo = title;
    }

    public String getSinger() {
        return singer;
    }

    public void setSinger(String singer) {
        this.singer = singer;
    }

    @Override
    public String toString() {
        return "Track [id="+id+", title=" + titulo + ", singer=" + singer +"]";
    }

}