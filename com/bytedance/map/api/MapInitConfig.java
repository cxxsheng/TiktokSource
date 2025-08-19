package com.bytedance.map.api;

import X.C1A1P;
import android.content.Context;
import com.bytedance.map.api.model.BDLatLng;

/* loaded from: classes41.dex */
public class MapInitConfig {
    public final Context LIZ;
    public final int LIZIZ;
    public final float LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;
    public int mMapContainer;

    public BDLatLng getCenter() {
        return null;
    }

    public boolean isCompassEnabled() {
        return false;
    }

    public boolean isRotateGesturesEnabled() {
        return false;
    }

    public boolean isScaleControlsEnabled() {
        return false;
    }

    public boolean isTiltGesturesEnabled() {
        return false;
    }

    public boolean isZoomControlsEnabled() {
        return false;
    }

    public Context getContext() {
        return this.LIZ;
    }

    public int getMapContainer() {
        return this.mMapContainer;
    }

    public float getZoom() {
        return this.LIZJ;
    }

    public boolean isScrollGesturesEnabled() {
        return this.LJ;
    }

    public boolean isZoomGesturesEnabled() {
        return this.LIZLLL;
    }

    public MapInitConfig(C1A1P c1a1p) {
        this.LIZIZ = 1;
        this.LIZJ = 10.0f;
        this.LIZLLL = true;
        this.LJ = true;
        this.LIZ = c1a1p.LIZ;
        this.LIZIZ = 1;
        this.mMapContainer = c1a1p.LIZIZ;
        this.LIZJ = 10.0f;
        this.LIZLLL = true;
        this.LJ = true;
    }
}
