package com.ss.android.ugc.aweme.smartvideo;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.smartvideo.MobCutsameData;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class MobCutsameData implements Parcelable, Serializable {
    public static final Parcelable.Creator<MobCutsameData> CREATOR = new Parcelable.Creator<MobCutsameData>() { // from class: X.0TVq
        @Override // android.os.Parcelable.Creator
        public final MobCutsameData[] newArray(int i) {
            return new MobCutsameData[i];
        }

        @Override // android.os.Parcelable.Creator
        public final MobCutsameData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new MobCutsameData(parcel.readInt(), parcel.readInt());
        }
    };
    public final int picCnt;
    public final int videoCnt;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.picCnt), Integer.valueOf(this.videoCnt)};
    }

    public final MobCutsameData copy(int i, int i2) {
        return new MobCutsameData(i, i2);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof MobCutsameData) {
            return CheckNpe.checkEqual(((MobCutsameData) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("MobCutsameData:%s,%s", LIZ());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.picCnt);
        dest.writeInt(this.videoCnt);
    }

    public final int getPicCnt() {
        return this.picCnt;
    }

    public final int getVideoCnt() {
        return this.videoCnt;
    }

    public MobCutsameData() {
        this(0, 0);
    }

    public MobCutsameData(int i, int i2) {
        this.picCnt = i;
        this.videoCnt = i2;
    }
}
