package com.bytedane.aweme.map.api.data;

import android.graphics.Bitmap;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class MyLocationConfig {
    public final Pair<Float, Float> anchor;
    public final boolean enable;
    public final Bitmap iconBitmap;
    public final long interval;
    public final MyLocationChangeListener onMyLocationChangeListener;
    public final int radiusFillColor;
    public final boolean show;
    public final int strokeColor;
    public final float strokeWidth;
    public final int type;
    public final boolean withGcj02;

    public final MyLocationConfig copy(int i, boolean z, boolean z2, Bitmap bitmap, Pair<Float, Float> anchor, int i2, int i3, float f, long j, MyLocationChangeListener myLocationChangeListener, boolean z3) {
        Intrinsics.checkNotNullParameter(anchor, "anchor");
        return new MyLocationConfig(i, z, z2, bitmap, anchor, i2, i3, f, j, myLocationChangeListener, z3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MyLocationConfig)) {
            return false;
        }
        MyLocationConfig myLocationConfig = (MyLocationConfig) obj;
        return this.type == myLocationConfig.type && this.enable == myLocationConfig.enable && this.show == myLocationConfig.show && Intrinsics.areEqual(this.iconBitmap, myLocationConfig.iconBitmap) && Intrinsics.areEqual(this.anchor, myLocationConfig.anchor) && this.strokeColor == myLocationConfig.strokeColor && this.radiusFillColor == myLocationConfig.radiusFillColor && Float.compare(this.strokeWidth, myLocationConfig.strokeWidth) == 0 && this.interval == myLocationConfig.interval && Intrinsics.areEqual(this.onMyLocationChangeListener, myLocationConfig.onMyLocationChangeListener) && this.withGcj02 == myLocationConfig.withGcj02;
    }

    public int hashCode() {
        int i = ((((this.type * 31) + (this.enable ? 1231 : 1237)) * 31) + (this.show ? 1231 : 1237)) * 31;
        Bitmap bitmap = this.iconBitmap;
        int iHashCode = (((((((((i + (bitmap == null ? 0 : bitmap.hashCode())) * 31) + this.anchor.hashCode()) * 31) + this.strokeColor) * 31) + this.radiusFillColor) * 31) + Float.floatToIntBits(this.strokeWidth)) * 31;
        long j = this.interval;
        int i2 = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        MyLocationChangeListener myLocationChangeListener = this.onMyLocationChangeListener;
        return ((i2 + (myLocationChangeListener != null ? myLocationChangeListener.hashCode() : 0)) * 31) + (this.withGcj02 ? 1231 : 1237);
    }

    public String toString() {
        return "MyLocationConfig(type=" + this.type + ", enable=" + this.enable + ", show=" + this.show + ", iconBitmap=" + this.iconBitmap + ", anchor=" + this.anchor + ", strokeColor=" + this.strokeColor + ", radiusFillColor=" + this.radiusFillColor + ", strokeWidth=" + this.strokeWidth + ", interval=" + this.interval + ", onMyLocationChangeListener=" + this.onMyLocationChangeListener + ", withGcj02=" + this.withGcj02 + ')';
    }

    public final Pair<Float, Float> getAnchor() {
        return this.anchor;
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final Bitmap getIconBitmap() {
        return this.iconBitmap;
    }

    public final long getInterval() {
        return this.interval;
    }

    public final MyLocationChangeListener getOnMyLocationChangeListener() {
        return this.onMyLocationChangeListener;
    }

    public final int getRadiusFillColor() {
        return this.radiusFillColor;
    }

    public final boolean getShow() {
        return this.show;
    }

    public final int getStrokeColor() {
        return this.strokeColor;
    }

    public final float getStrokeWidth() {
        return this.strokeWidth;
    }

    public final int getType() {
        return this.type;
    }

    public final boolean getWithGcj02() {
        return this.withGcj02;
    }

    public MyLocationConfig() {
        this(0, true, true, null, TuplesKt.to(Float.valueOf(0.5f), Float.valueOf(0.5f)), 0, 0, 0.0f, 60000L, null, false);
    }

    public MyLocationConfig(int i, boolean z, boolean z2, Bitmap bitmap, Pair<Float, Float> anchor, int i2, int i3, float f, long j, MyLocationChangeListener myLocationChangeListener, boolean z3) {
        Intrinsics.checkNotNullParameter(anchor, "anchor");
        this.type = i;
        this.enable = z;
        this.show = z2;
        this.iconBitmap = bitmap;
        this.anchor = anchor;
        this.strokeColor = i2;
        this.radiusFillColor = i3;
        this.strokeWidth = f;
        this.interval = j;
        this.onMyLocationChangeListener = myLocationChangeListener;
        this.withGcj02 = z3;
    }
}
