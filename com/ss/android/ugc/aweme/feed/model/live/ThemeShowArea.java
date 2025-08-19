package com.ss.android.ugc.aweme.feed.model.live;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes51.dex */
public final class ThemeShowArea implements Serializable, Parcelable {
    public static final Parcelable.Creator<ThemeShowArea> CREATOR = new C445510HSg(ThemeShowArea.class);
    public static final Companion Companion = new Companion();

    @SerializedName("h")
    public long h;

    @SerializedName("w")
    public long w;

    @SerializedName("x")
    public long x;

    @SerializedName("y")
    public long y;

    public static final class Companion {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.x);
        parcel.writeLong(this.y);
        parcel.writeLong(this.h);
        parcel.writeLong(this.w);
    }

    public ThemeShowArea() {
    }

    public final long getH() {
        return this.h;
    }

    public final long getW() {
        return this.w;
    }

    public final long getX() {
        return this.x;
    }

    public final long getY() {
        return this.y;
    }

    public final void setH(long j) {
        this.h = j;
    }

    public final void setW(long j) {
        this.w = j;
    }

    public final void setX(long j) {
        this.x = j;
    }

    public final void setY(long j) {
        this.y = j;
    }

    public ThemeShowArea(Parcel parcel) {
        this.x = parcel.readLong();
        this.y = parcel.readLong();
        this.h = parcel.readLong();
        this.w = parcel.readLong();
    }
}
