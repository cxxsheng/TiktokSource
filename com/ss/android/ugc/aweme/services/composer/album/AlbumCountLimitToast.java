package com.ss.android.ugc.aweme.services.composer.album;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class AlbumCountLimitToast implements Serializable, Parcelable {
    public static final Parcelable.Creator<AlbumCountLimitToast> CREATOR = new Creator();
    public String content;
    public int gravity;
    public double xOffset;
    public double yOffset;

    public static final class Creator implements Parcelable.Creator<AlbumCountLimitToast> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final AlbumCountLimitToast createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new AlbumCountLimitToast(parcel.readString(), parcel.readInt(), parcel.readDouble(), parcel.readDouble());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final AlbumCountLimitToast[] newArray(int i) {
            return new AlbumCountLimitToast[i];
        }
    }

    public final AlbumCountLimitToast copy(String str, int i, double d, double d2) {
        return new AlbumCountLimitToast(str, i, d, d2);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AlbumCountLimitToast)) {
            return false;
        }
        AlbumCountLimitToast albumCountLimitToast = (AlbumCountLimitToast) obj;
        return Intrinsics.areEqual(this.content, albumCountLimitToast.content) && this.gravity == albumCountLimitToast.gravity && Double.compare(this.xOffset, albumCountLimitToast.xOffset) == 0 && Double.compare(this.yOffset, albumCountLimitToast.yOffset) == 0;
    }

    public int hashCode() {
        String str = this.content;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.gravity) * 31;
        long jDoubleToLongBits = Double.doubleToLongBits(this.xOffset);
        int i = (iHashCode + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)))) * 31;
        long jDoubleToLongBits2 = Double.doubleToLongBits(this.yOffset);
        return i + ((int) (jDoubleToLongBits2 ^ (jDoubleToLongBits2 >>> 32)));
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AlbumCountLimitToast(content=");
        sb.append(this.content);
        sb.append(", gravity=");
        sb.append(this.gravity);
        sb.append(", xOffset=");
        sb.append(this.xOffset);
        sb.append(", yOffset=");
        sb.append(this.yOffset);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.content);
        dest.writeInt(this.gravity);
        dest.writeDouble(this.xOffset);
        dest.writeDouble(this.yOffset);
    }

    public final String getContent() {
        return this.content;
    }

    public final int getGravity() {
        return this.gravity;
    }

    public final double getXOffset() {
        return this.xOffset;
    }

    public final double getYOffset() {
        return this.yOffset;
    }

    public final void setContent(String str) {
        this.content = str;
    }

    public final void setGravity(int i) {
        this.gravity = i;
    }

    public final void setXOffset(double d) {
        this.xOffset = d;
    }

    public final void setYOffset(double d) {
        this.yOffset = d;
    }

    public AlbumCountLimitToast(String str, int i, double d, double d2) {
        this.content = str;
        this.gravity = i;
        this.xOffset = d;
        this.yOffset = d2;
    }
}
