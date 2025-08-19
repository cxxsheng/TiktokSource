package com.bytedance.map.api.model;

import android.graphics.Color;
import java.util.List;

/* loaded from: classes41.dex */
public class BDPolygonOptions {
    public String LIZ;
    public List<BDLatLng> LIZIZ;
    public int LIZJ = Color.argb(0, 255, 255, 255);
    public int LIZLLL = Color.argb(255, 0, 0, 0);
    public float LJ = 10.0f;

    public float getZIndex() {
        return 0.0f;
    }

    public int getFillColor() {
        return this.LIZJ;
    }

    public String getId() {
        return this.LIZ;
    }

    public List<BDLatLng> getLatLngs() {
        return this.LIZIZ;
    }

    public int getStrokeColor() {
        return this.LIZLLL;
    }

    public float getStrokeWidth() {
        return this.LJ;
    }
}
