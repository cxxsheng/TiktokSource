package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class Coordinate implements Serializable, Parcelable {
    public static final Parcelable.Creator<Coordinate> CREATOR = new C445510HSg(Coordinate.class);

    @SerializedName("centerX")
    public final Float centerX;

    @SerializedName("centerY")
    public final Float centerY;

    public final Coordinate copy(Float f, Float f2) {
        return new Coordinate(f, f2);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Coordinate)) {
            return false;
        }
        Coordinate coordinate = (Coordinate) obj;
        return Intrinsics.areEqual((Object) this.centerX, (Object) coordinate.centerX) && Intrinsics.areEqual((Object) this.centerY, (Object) coordinate.centerY);
    }

    public int hashCode() {
        Float f = this.centerX;
        int iHashCode = (f == null ? 0 : f.hashCode()) * 31;
        Float f2 = this.centerY;
        return iHashCode + (f2 != null ? f2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Coordinate(centerX=");
        sb.append(this.centerX);
        sb.append(", centerY=");
        sb.append(this.centerY);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        if (this.centerX == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeFloat(this.centerX.floatValue());
        }
        if (this.centerY == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeFloat(this.centerY.floatValue());
        }
    }

    public final Float getCenterX() {
        return this.centerX;
    }

    public final Float getCenterY() {
        return this.centerY;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Coordinate() {
        Float fValueOf = Float.valueOf(0.0f);
        this(fValueOf, fValueOf);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public Coordinate(Parcel parcel) {
        Float fValueOf = Float.valueOf(0.0f);
        this(fValueOf, fValueOf);
        if (parcel.readByte() == 0) {
            this.centerX = null;
        } else {
            this.centerX = Float.valueOf(parcel.readFloat());
        }
        if (parcel.readByte() == 0) {
            this.centerY = null;
        } else {
            this.centerY = Float.valueOf(parcel.readFloat());
        }
    }

    public Coordinate(Float f, Float f2) {
        this.centerX = f;
        this.centerY = f2;
    }
}
