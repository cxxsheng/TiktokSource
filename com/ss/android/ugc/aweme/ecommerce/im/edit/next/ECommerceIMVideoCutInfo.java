package com.ss.android.ugc.aweme.ecommerce.im.edit.next;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.ecommerce.im.edit.next.ECommerceIMVideoCutInfo;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class ECommerceIMVideoCutInfo implements Parcelable, Serializable {
    public static final Parcelable.Creator<ECommerceIMVideoCutInfo> CREATOR = new Parcelable.Creator<ECommerceIMVideoCutInfo>() { // from class: X.0Rgi
        @Override // android.os.Parcelable.Creator
        public final ECommerceIMVideoCutInfo[] newArray(int i) {
            return new ECommerceIMVideoCutInfo[i];
        }

        @Override // android.os.Parcelable.Creator
        public final ECommerceIMVideoCutInfo createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ECommerceIMVideoCutInfo(parcel.readLong(), parcel.readLong(), parcel.readFloat(), parcel.readInt());
        }
    };
    public final long end;
    public final int rotate;
    public final float speed;
    public final long start;

    private Object[] getObjects() {
        return new Object[]{Long.valueOf(this.start), Long.valueOf(this.end), Float.valueOf(this.speed), Integer.valueOf(this.rotate)};
    }

    public final ECommerceIMVideoCutInfo copy(long j, long j2, float f, int i) {
        return new ECommerceIMVideoCutInfo(j, j2, f, i);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ECommerceIMVideoCutInfo) {
            return CheckNpe.checkEqual(((ECommerceIMVideoCutInfo) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("ECommerceIMVideoCutInfo:%s,%s,%s,%s", getObjects());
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

    public ECommerceIMVideoCutInfo(long j, long j2, float f, int i) {
        this.start = j;
        this.end = j2;
        this.speed = f;
        this.rotate = i;
    }
}
