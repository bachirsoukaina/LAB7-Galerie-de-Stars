package com.example.lab7_galerie_de_stars.contract999;

import java.util.List;

public interface GalleryContract999<T> {
    boolean addEntry999(T o);
    boolean editEntry999(T o);
    boolean removeEntry999(T o);
    T       lookupById999(int id);
    List<T> listAll999();
}
