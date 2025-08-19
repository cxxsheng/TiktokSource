package com.bytedance.map.api.model;

import android.graphics.Bitmap;
import android.graphics.Color;
import java.util.List;

/* loaded from: classes41.dex */
public class BDPolylineOptions {
    public final String LIZ;
    public final List<BDLatLng> LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final boolean LJ;
    public final float LJFF;
    public final float LJI;
    public final Bitmap LJII;
    public final boolean LJIIIIZZ;

    public float getAlpha() {
        return this.LJFF;
    }

    public int getColor() {
        return this.LIZJ;
    }

    public Bitmap getCustomTexture() {
        return this.LJII;
    }

    public String getId() {
        return this.LIZ;
    }

    public List<BDLatLng> getLatLngs() {
        return this.LIZIZ;
    }

    public int getWidth() {
        return this.LIZLLL;
    }

    public float getZIndex() {
        return this.LJI;
    }

    public boolean isDottedLine() {
        return this.LJ;
    }

    public boolean isUseTexture() {
        return this.LJIIIIZZ;
    }

    public BDPolylineOptions() {
        this.LIZJ = Color.argb(255, 0, 0, 0);
        this.LIZLLL = 10;
        this.LJ = false;
        this.LJFF = 1.0f;
        this.LJI = 0.0f;
        this.LJIIIIZZ = false;
    }

    public BDPolylineOptions(String str, List<BDLatLng> list, int i, int i2, float f, boolean z, float f2, Bitmap bitmap) {
        this.LIZJ = Color.argb(255, 0, 0, 0);
        this.LIZLLL = 10;
        this.LJ = false;
        this.LJFF = 1.0f;
        this.LJI = 0.0f;
        this.LJIIIIZZ = false;
        this.LIZ = str;
        this.LIZIZ = list;
        this.LIZLLL = i;
        this.LIZJ = i2;
        this.LJFF = f;
        this.LJ = z;
        this.LJI = f2;
        if (bitmap != null) {
            this.LJII = bitmap;
            this.LJIIIIZZ = true;
        }
    }
}
