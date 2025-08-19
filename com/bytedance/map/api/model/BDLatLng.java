package com.bytedance.map.api.model;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes41.dex */
public class BDLatLng {
    public double LIZ;
    public double LIZIZ;
    public final boolean LIZJ;

    public double getLatitude() {
        return this.LIZ;
    }

    public double getLongitude() {
        return this.LIZIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BDLatLng{mLatitude=");
        sb.append(this.LIZ);
        sb.append(", mLongitude=");
        sb.append(this.LIZIZ);
        sb.append(", mIsMainPoint");
        sb.append(this.LIZJ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public BDLatLng(double d, double d2) {
        this.LIZ = d;
        this.LIZIZ = d2;
    }

    public BDLatLng(BDLatLng bDLatLng, boolean z) {
        if (bDLatLng == null) {
            return;
        }
        this.LIZ = bDLatLng.getLatitude();
        this.LIZIZ = bDLatLng.getLongitude();
        this.LIZJ = z;
    }
}
