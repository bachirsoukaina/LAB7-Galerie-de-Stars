package com.example.lab7_galerie_de_stars.core999;

import com.example.lab7_galerie_de_stars.contract999.GalleryContract999;
import com.example.lab7_galerie_de_stars.entity999.Celebrity999;

import java.util.ArrayList;
import java.util.List;

public class CelebrityStore999 implements GalleryContract999<Celebrity999> {

    private static CelebrityStore999 STORE999;
    private final List<Celebrity999> roster999 = new ArrayList<>();

    private CelebrityStore999() { populate999(); }

    public static CelebrityStore999 getStore999() {
        if (STORE999 == null) STORE999 = new CelebrityStore999();
        return STORE999;
    }

    private void populate999() {
        roster999.add(new Celebrity999("Margot Robbie",
                "https://randomuser.me/api/portraits/women/1.jpg", 4.8f));
        roster999.add(new Celebrity999("Ryan Reynolds",
                "https://randomuser.me/api/portraits/men/2.jpg", 4.6f));
        roster999.add(new Celebrity999("Zendaya",
                "https://randomuser.me/api/portraits/women/3.jpg", 4.9f));
        roster999.add(new Celebrity999("Chris Hemsworth",
                "https://randomuser.me/api/portraits/men/4.jpg", 4.7f));
        roster999.add(new Celebrity999("Natalie Portman",
                "https://randomuser.me/api/portraits/women/5.jpg", 4.5f));
        roster999.add(new Celebrity999("Keanu Reeves",
                "https://randomuser.me/api/portraits/men/6.jpg", 4.9f));
        roster999.add(new Celebrity999("Viola Davis",
                "https://randomuser.me/api/portraits/women/7.jpg", 4.8f));
        roster999.add(new Celebrity999("Pedro Pascal",
                "https://randomuser.me/api/portraits/men/8.jpg", 4.7f));
    }

    @Override
    public boolean addEntry999(Celebrity999 o) { return roster999.add(o); }

    @Override
    public boolean editEntry999(Celebrity999 o) {
        for (Celebrity999 c : roster999) {
            if (c.getCid999() == o.getCid999()) {
                c.setFullName999(o.getFullName999());
                c.setPhotoUrl999(o.getPhotoUrl999());
                c.setScore999(o.getScore999());
                return true;
            }
        }
        return false;
    }

    @Override
    public boolean removeEntry999(Celebrity999 o) { return roster999.remove(o); }

    @Override
    public Celebrity999 lookupById999(int id) {
        for (Celebrity999 c : roster999) if (c.getCid999() == id) return c;
        return null;
    }

    @Override
    public List<Celebrity999> listAll999() { return roster999; }
}
