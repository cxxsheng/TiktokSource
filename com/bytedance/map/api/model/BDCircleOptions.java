package com.bytedance.map.api.model;

import android.graphics.Color;

/* loaded from: classes41.dex */
public class BDCircleOptions {
    public String LIZ;
    public BDLatLng LIZIZ;
    public double LIZJ;
    public int LIZLLL = Color.argb(0, 255, 255, 255);
    public int LJ = Color.argb(255, 0, 0, 0);
    public float LJFF = 10.0f;

    public float getzIndex() {
        return 0.0f;
    }

    public BDLatLng getCenter() {
        return this.LIZIZ;
    }

    public int getFillColor() {
        return this.LIZLLL;
    }

    public String getId() {
        return this.LIZ;
    }

    public double getRadius() {
        return this.LIZJ;
    }

    public int getStrokeColor() {
        return this.LJ;
    }

    public float getStrokeWidth() {
        return this.LJFF;
    }
}
