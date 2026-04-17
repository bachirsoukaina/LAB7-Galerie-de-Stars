package com.example.lab7_galerie_de_stars.entity999;

public class Celebrity999 {
    private static int COUNTER999 = 0;

    private final int cid999;
    private String fullName999;
    private String photoUrl999;
    private float score999;

    public Celebrity999(String fullName999, String photoUrl999, float score999) {
        this.cid999      = ++COUNTER999;
        this.fullName999 = fullName999;
        this.photoUrl999 = photoUrl999;
        this.score999    = score999;
    }

    public int    getCid999()                  { return cid999; }
    public String getFullName999()             { return fullName999; }
    public void   setFullName999(String v)     { this.fullName999 = v; }
    public String getPhotoUrl999()             { return photoUrl999; }
    public void   setPhotoUrl999(String v)     { this.photoUrl999 = v; }
    public float  getScore999()                { return score999; }
    public void   setScore999(float v)         { this.score999 = v; }

    @Override
    public String toString() { return fullName999 + " [" + score999 + "]"; }
}
