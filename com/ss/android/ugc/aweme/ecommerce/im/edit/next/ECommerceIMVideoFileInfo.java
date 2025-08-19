package com.ss.android.ugc.aweme.ecommerce.im.edit.next;

import X.C706530Rgm;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ecommerce.im.edit.next.ECommerceIMVideoFileInfo;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class ECommerceIMVideoFileInfo implements Parcelable, Serializable {
    public final int bitrate;
    public final long duration;
    public final int fps;
    public final int height;
    public final int width;
    public static final C706530Rgm Companion = new Object() { // from class: X.0Rgm
    };
    public static final Parcelable.Creator<ECommerceIMVideoFileInfo> CREATOR = new Parcelable.Creator<ECommerceIMVideoFileInfo>() { // from class: X.0Rgj
        @Override // android.os.Parcelable.Creator
        public final ECommerceIMVideoFileInfo[] newArray(int i) {
            return new ECommerceIMVideoFileInfo[i];
        }

        @Override // android.os.Parcelable.Creator
        public final ECommerceIMVideoFileInfo createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ECommerceIMVideoFileInfo(parcel.readInt(), parcel.readInt(), parcel.readLong(), parcel.readInt(), parcel.readInt());
        }
    };

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.width), Integer.valueOf(this.height), Long.valueOf(this.duration), Integer.valueOf(this.fps), Integer.valueOf(this.bitrate)};
    }

    public final ECommerceIMVideoFileInfo copy(int i, int i2, long j, int i3, int i4) {
        return new ECommerceIMVideoFileInfo(i, i2, j, i3, i4);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ECommerceIMVideoFileInfo) {
            return CheckNpe.checkEqual(((ECommerceIMVideoFileInfo) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("ECommerceIMVideoFileInfo:%s,%s,%s,%s,%s", getObjects());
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

    public ECommerceIMVideoFileInfo(int i, int i2, long j, int i3, int i4) {
        this.width = i;
        this.height = i2;
        this.duration = j;
        this.fps = i3;
        this.bitrate = i4;
    }
}
