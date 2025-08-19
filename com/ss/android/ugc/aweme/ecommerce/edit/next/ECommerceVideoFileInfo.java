package com.ss.android.ugc.aweme.ecommerce.edit.next;

import X.C706440Rgd;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ecommerce.edit.next.ECommerceVideoFileInfo;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class ECommerceVideoFileInfo implements Parcelable, Serializable {
    public final int bitrate;
    public final long duration;
    public final int fps;
    public final int height;
    public final int width;
    public static final C706440Rgd Companion = new Object() { // from class: X.0Rgd
    };
    public static final Parcelable.Creator<ECommerceVideoFileInfo> CREATOR = new Parcelable.Creator<ECommerceVideoFileInfo>() { // from class: X.0Rga
        @Override // android.os.Parcelable.Creator
        public final ECommerceVideoFileInfo[] newArray(int i) {
            return new ECommerceVideoFileInfo[i];
        }

        @Override // android.os.Parcelable.Creator
        public final ECommerceVideoFileInfo createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ECommerceVideoFileInfo(parcel.readInt(), parcel.readInt(), parcel.readLong(), parcel.readInt(), parcel.readInt());
        }
    };

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.width), Integer.valueOf(this.height), Long.valueOf(this.duration), Integer.valueOf(this.fps), Integer.valueOf(this.bitrate)};
    }

    public final ECommerceVideoFileInfo copy(int i, int i2, long j, int i3, int i4) {
        return new ECommerceVideoFileInfo(i, i2, j, i3, i4);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ECommerceVideoFileInfo) {
            return CheckNpe.checkEqual(((ECommerceVideoFileInfo) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("ECommerceVideoFileInfo:%s,%s,%s,%s,%s", getObjects());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.width);
        dest.writeInt(this.height);
        dest.writeLong(this.duration);
        dest.writeInt(this.fps);
        dest.writeInt(this.bitrate);
    }

    public final int getBitrate() {
        return this.bitrate;
    }

    public final long getDuration() {
        return this.duration;
    }

    public final int getFps() {
        return this.fps;
    }

    public final int getHeight() {
        return this.height;
    }

    public final int getWidth() {
        return this.width;
    }

    public final String getResolution() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.width);
        sb.append('*');
        sb.append(this.height);
        return StringBuilderCache.release(sb);
    }

    public ECommerceVideoFileInfo(int i, int i2, long j, int i3, int i4) {
        this.width = i;
        this.height = i2;
        this.duration = j;
        this.fps = i3;
        this.bitrate = i4;
    }
}
