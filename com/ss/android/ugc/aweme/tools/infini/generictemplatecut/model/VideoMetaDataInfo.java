package com.ss.android.ugc.aweme.tools.infini.generictemplatecut.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.tools.infini.generictemplatecut.model.VideoMetaDataInfo;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class VideoMetaDataInfo implements Parcelable {
    public static final Parcelable.Creator<VideoMetaDataInfo> CREATOR = new Parcelable.Creator<VideoMetaDataInfo>() { // from class: X.0wHT
        @Override // android.os.Parcelable.Creator
        public final VideoMetaDataInfo[] newArray(int i) {
            return new VideoMetaDataInfo[i];
        }

        @Override // android.os.Parcelable.Creator
        public final VideoMetaDataInfo createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            int i = parcel.readInt();
            int i2 = parcel.readInt();
            long j = parcel.readLong();
            return new VideoMetaDataInfo(i, i2, parcel.readInt(), parcel.readString(), j, parcel.readString());
        }
    };
    public final int a;
    public final int b;
    public final long c;
    public final String d;
    public final int e;
    public final String f;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.a), Integer.valueOf(this.b), Long.valueOf(this.c), this.d, Integer.valueOf(this.e), this.f};
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof VideoMetaDataInfo) {
            return CheckNpe.checkEqual(((VideoMetaDataInfo) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("VideoMetaDataInfo:%s,%s,%s,%s,%s,%s", LIZ());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.a);
        dest.writeInt(this.b);
        dest.writeLong(this.c);
        dest.writeString(this.d);
        dest.writeInt(this.e);
        dest.writeString(this.f);
    }

    public VideoMetaDataInfo(int i, int i2, int i3, String materialPath, long j, String codecInfo) {
        Intrinsics.checkNotNullParameter(materialPath, "materialPath");
        Intrinsics.checkNotNullParameter(codecInfo, "codecInfo");
        this.a = i;
        this.b = i2;
        this.c = j;
        this.d = materialPath;
        this.e = i3;
        this.f = codecInfo;
    }
}
