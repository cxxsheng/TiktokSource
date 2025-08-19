package com.ss.android.ttvecamera;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ttvecamera.TEFrameRateRange;
import java.util.List;

/* loaded from: classes30.dex */
public class TEFrameRateRange implements Parcelable {
    public static final Parcelable.Creator<TEFrameRateRange> CREATOR = new Parcelable.Creator<TEFrameRateRange>() { // from class: X.0w1K
        @Override // android.os.Parcelable.Creator
        public final TEFrameRateRange[] newArray(int i) {
            return new TEFrameRateRange[i];
        }

        @Override // android.os.Parcelable.Creator
        public final TEFrameRateRange createFromParcel(Parcel parcel) {
            return new TEFrameRateRange(parcel);
        }
    };
    public int a;
    public int b;
    public final int c;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final int hashCode() {
        return (this.a * 65537) + 1 + this.b;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[");
        sb.append(this.a / this.c);
        sb.append(", ");
        sb.append(this.b / this.c);
        sb.append("]");
        return StringBuilderCache.release(sb);
    }

    public TEFrameRateRange(Parcel parcel) {
        this.c = 1;
        this.a = parcel.readInt();
        this.b = parcel.readInt();
        this.c = parcel.readInt();
    }

    public static int LIZ(List<int[]> list) {
        if (list.size() <= 0 || list.get(0)[1] <= 1000) {
            return 1;
        }
        return 1000;
    }

    public final int[] LIZIZ(int i) {
        int i2 = this.a;
        int i3 = this.c;
        return new int[]{(i2 / i3) * i, (this.b / i3) * i};
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof TEFrameRateRange)) {
            return false;
        }
        TEFrameRateRange tEFrameRateRange = (TEFrameRateRange) obj;
        if (this.a != tEFrameRateRange.a || this.b != tEFrameRateRange.b) {
            return false;
        }
        return true;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.a);
        parcel.writeInt(this.b);
        parcel.writeInt(this.c);
    }

    public TEFrameRateRange(int i, int i2) {
        this.c = 1;
        this.a = i;
        this.b = i2;
        this.c = i2 > 1000 ? 1000 : 1;
    }
}
