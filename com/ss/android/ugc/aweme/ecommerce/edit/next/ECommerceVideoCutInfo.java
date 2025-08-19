package com.ss.android.ugc.aweme.ecommerce.edit.next;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.ecommerce.edit.next.ECommerceVideoCutInfo;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class ECommerceVideoCutInfo implements Parcelable, Serializable {
    public static final Parcelable.Creator<ECommerceVideoCutInfo> CREATOR = new Parcelable.Creator<ECommerceVideoCutInfo>() { // from class: X.0RgZ
        @Override // android.os.Parcelable.Creator
        public final ECommerceVideoCutInfo[] newArray(int i) {
            return new ECommerceVideoCutInfo[i];
        }

        @Override // android.os.Parcelable.Creator
        public final ECommerceVideoCutInfo createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ECommerceVideoCutInfo(parcel.readLong(), parcel.readLong(), parcel.readFloat(), parcel.readInt());
        }
    };
    public final long end;
    public final int rotate;
    public final float speed;
    public final long start;

    private Object[] getObjects() {
        return new Object[]{Long.valueOf(this.start), Long.valueOf(this.end), Float.valueOf(this.speed), Integer.valueOf(this.rotate)};
    }

    public final ECommerceVideoCutInfo copy(long j, long j2, float f, int i) {
        return new ECommerceVideoCutInfo(j, j2, f, i);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ECommerceVideoCutInfo) {
            return CheckNpe.checkEqual(((ECommerceVideoCutInfo) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("ECommerceVideoCutInfo:%s,%s,%s,%s", getObjects());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeLong(this.start);
        dest.writeLong(this.end);
        dest.writeFloat(this.speed);
        dest.writeInt(this.rotate);
    }

    public final long getEnd() {
        return this.end;
    }

    public final int getRotate() {
        return this.rotate;
    }

    public final float getSpeed() {
        return this.speed;
    }

    public final long getStart() {
        return this.start;
    }

    public ECommerceVideoCutInfo(long j, long j2, float f, int i) {
        this.start = j;
        this.end = j2;
        this.speed = f;
        this.rotate = i;
    }
}
