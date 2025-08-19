package com.ss.ugc.aweme.pixelplastic;

import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.ugc.aweme.pixelplastic.GenericFeatureMobParams;
import java.io.Serializable;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class GenericFeatureMobParams implements Parcelable, Serializable {
    public static final Parcelable.Creator<GenericFeatureMobParams> CREATOR = new Parcelable.Creator<GenericFeatureMobParams>() { // from class: X.0yne
        @Override // android.os.Parcelable.Creator
        public final GenericFeatureMobParams[] newArray(int i) {
            return new GenericFeatureMobParams[i];
        }

        @Override // android.os.Parcelable.Creator
        public final GenericFeatureMobParams createFromParcel(Parcel parcel) {
            boolean z;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            int i = parcel.readInt();
            if (parcel.readInt() != 0) {
                z = true;
            } else {
                z = false;
            }
            return new GenericFeatureMobParams(i, z, parcel.readInt(), parcel.readInt(), parcel.readLong(), parcel.readLong(), parcel.readString(), parcel.readInt(), parcel.readInt(), parcel.readLong(), parcel.readLong(), parcel.readLong(), parcel.readLong(), parcel.readInt(), parcel.readInt());
        }
    };
    public final int albumCacheCount;
    public final long albumDurationAvg;
    public final long albumDurationMax;
    public final int albumResultCount;
    public final String albumType;
    public final int featureC300ResultCount;
    public final int featureClip128ResultCount;
    public final int materialCount;
    public final boolean needVe;
    public final int veCacheCount;
    public final long veDurationAvg;
    public final long veDurationMax;
    public long veExtractDurationAvg;
    public long veExtractDurationMax;
    public final int veResultCount;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.materialCount), Boolean.valueOf(this.needVe), Integer.valueOf(this.veResultCount), Integer.valueOf(this.veCacheCount), Long.valueOf(this.veDurationAvg), Long.valueOf(this.veDurationMax), this.albumType, Integer.valueOf(this.albumResultCount), Integer.valueOf(this.albumCacheCount), Long.valueOf(this.albumDurationAvg), Long.valueOf(this.albumDurationMax), Long.valueOf(this.veExtractDurationAvg), Long.valueOf(this.veExtractDurationMax), Integer.valueOf(this.featureC300ResultCount), Integer.valueOf(this.featureClip128ResultCount)};
    }

    public final GenericFeatureMobParams copy(int i, boolean z, int i2, int i3, long j, long j2, String albumType, int i4, int i5, long j3, long j4, long j5, long j6, int i6, int i7) {
        Intrinsics.checkNotNullParameter(albumType, "albumType");
        return new GenericFeatureMobParams(i, z, i2, i3, j, j2, albumType, i4, i5, j3, j4, j5, j6, i6, i7);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof GenericFeatureMobParams) {
            return CheckNpe.checkEqual(((GenericFeatureMobParams) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("GenericFeatureMobParams:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.materialCount);
        dest.writeInt(this.needVe ? 1 : 0);
        dest.writeInt(this.veResultCount);
        dest.writeInt(this.veCacheCount);
        dest.writeLong(this.veDurationAvg);
        dest.writeLong(this.veDurationMax);
        dest.writeString(this.albumType);
        dest.writeInt(this.albumResultCount);
        dest.writeInt(this.albumCacheCount);
        dest.writeLong(this.albumDurationAvg);
        dest.writeLong(this.albumDurationMax);
        dest.writeLong(this.veExtractDurationAvg);
        dest.writeLong(this.veExtractDurationMax);
        dest.writeInt(this.featureC300ResultCount);
        dest.writeInt(this.featureClip128ResultCount);
    }

    public final int getAlbumCacheCount() {
        return this.albumCacheCount;
    }

    public final long getAlbumDurationAvg() {
        return this.albumDurationAvg;
    }

    public final long getAlbumDurationMax() {
        return this.albumDurationMax;
    }

    public final int getAlbumResultCount() {
        return this.albumResultCount;
    }

    public final String getAlbumType() {
        return this.albumType;
    }

    public final int getFeatureC300ResultCount() {
        return this.featureC300ResultCount;
    }

    public final int getFeatureClip128ResultCount() {
        return this.featureClip128ResultCount;
    }

    public final int getMaterialCount() {
        return this.materialCount;
    }

    public final boolean getNeedVe() {
        return this.needVe;
    }

    public final int getVeCacheCount() {
        return this.veCacheCount;
    }

    public final long getVeDurationAvg() {
        return this.veDurationAvg;
    }

    public final long getVeDurationMax() {
        return this.veDurationMax;
    }

    public final long getVeExtractDurationAvg() {
        return this.veExtractDurationAvg;
    }

    public final long getVeExtractDurationMax() {
        return this.veExtractDurationMax;
    }

    public final int getVeResultCount() {
        return this.veResultCount;
    }

    public GenericFeatureMobParams() {
        this(0, false, 0, 0, 0L, 0L, "", 0, 0, 0L, 0L, 0L, 0L, 0, 0);
    }

    public final void setVeExtractDurationAvg(long j) {
        this.veExtractDurationAvg = j;
    }

    public final void setVeExtractDurationMax(long j) {
        this.veExtractDurationMax = j;
    }

    public GenericFeatureMobParams(int i, boolean z, int i2, int i3, long j, long j2, String albumType, int i4, int i5, long j3, long j4, long j5, long j6, int i6, int i7) {
        Intrinsics.checkNotNullParameter(albumType, "albumType");
        this.materialCount = i;
        this.needVe = z;
        this.veResultCount = i2;
        this.veCacheCount = i3;
        this.veDurationAvg = j;
        this.veDurationMax = j2;
        this.albumType = albumType;
        this.albumResultCount = i4;
        this.albumCacheCount = i5;
        this.albumDurationAvg = j3;
        this.albumDurationMax = j4;
        this.veExtractDurationAvg = j5;
        this.veExtractDurationMax = j6;
        this.featureC300ResultCount = i6;
        this.featureClip128ResultCount = i7;
    }
}
