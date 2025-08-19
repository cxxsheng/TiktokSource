package com.bytedance.map.api.model;

import android.graphics.Bitmap;
import android.view.View;

/* loaded from: classes41.dex */
public class BDMarkerOptions {
    public final String LIZ;
    public BDLatLng LIZIZ;
    public Bitmap LIZJ;
    public View LIZLLL;
    public final float LJ;
    public final float LJFF;
    public final float LJI;
    public final float LJII;
    public final boolean LJIIIIZZ;
    public final float LJIIIZ;
    public final boolean LJIIJ;
    public final boolean LJIIJJI;

    public int getOffSetY() {
        return 0;
    }

    public int getOffsetX() {
        return 0;
    }

    public boolean isInfoWindowEnable() {
        return false;
    }

    public boolean isShowInfoWindow() {
        return false;
    }

    public float getAlpha() {
        return this.LJII;
    }

    public float getAnchorX() {
        return this.LJ;
    }

    public float getAnchorY() {
        return this.LJFF;
    }

    public Bitmap getIcon() {
        return this.LIZJ;
    }

    public String getId() {
        return this.LIZ;
    }

    public BDLatLng getLatLng() {
        return this.LIZIZ;
    }

    public float getRotateAngle() {
        return this.LJI;
    }

    public View getView() {
        return this.LIZLLL;
    }

    public float getZIndex() {
        return this.LJIIIZ;
    }

    public boolean isClickable() {
        return this.LJIIJ;
    }

    public boolean isDraggable() {
        return this.LJIIIIZZ;
    }

    public boolean isEnableCustomView() {
        return this.LJIIJJI;
    }

    public BDMarkerOptions() {
        this.LJ = 0.5f;
        this.LJFF = 0.5f;
        this.LJII = 1.0f;
        this.LJIIJ = true;
    }

    public BDMarkerOptions(BDLatLng bDLatLng, float f, float f2, float f3, float f4, float f5, boolean z, String str, boolean z2) {
        this(bDLatLng, null, null, f, f2, f3, f4, f5, z, str);
        this.LJIIJJI = z2;
    }

    public BDMarkerOptions(BDLatLng bDLatLng, Bitmap bitmap, View view, float f, float f2, float f3, float f4, float f5, boolean z, String str) {
        this.LJ = 0.5f;
        this.LJFF = 0.5f;
        this.LJII = 1.0f;
        this.LJIIJ = true;
        this.LIZIZ = bDLatLng;
        this.LIZJ = bitmap;
        this.LIZLLL = view;
        this.LJI = f;
        this.LJII = f2;
        this.LJIIIIZZ = false;
        this.LJ = f3;
        this.LJFF = f4;
        this.LJIIIZ = f5;
        this.LJIIJ = z;
        this.LIZ = str;
    }
}
