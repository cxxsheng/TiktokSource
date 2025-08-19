package com.ss.android.ugc.aweme.services.composer.album;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.sticker.EffectSdkExtra;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class AlbumAlgorithmFilter implements Serializable, Parcelable {
    public static final Parcelable.Creator<AlbumAlgorithmFilter> CREATOR = new Creator();
    public String algorithmHint;
    public EffectSdkExtra effectSdkExtra;

    public static final class Creator implements Parcelable.Creator<AlbumAlgorithmFilter> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final AlbumAlgorithmFilter createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new AlbumAlgorithmFilter((EffectSdkExtra) parcel.readParcelable(AlbumAlgorithmFilter.class.getClassLoader()), parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final AlbumAlgorithmFilter[] newArray(int i) {
            return new AlbumAlgorithmFilter[i];
        }
    }

    public final AlbumAlgorithmFilter copy(EffectSdkExtra effectSdkExtra, String str) {
        return new AlbumAlgorithmFilter(effectSdkExtra, str);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AlbumAlgorithmFilter)) {
            return false;
        }
        AlbumAlgorithmFilter albumAlgorithmFilter = (AlbumAlgorithmFilter) obj;
        return Intrinsics.areEqual(this.effectSdkExtra, albumAlgorithmFilter.effectSdkExtra) && Intrinsics.areEqual(this.algorithmHint, albumAlgorithmFilter.algorithmHint);
    }

    public int hashCode() {
        EffectSdkExtra effectSdkExtra = this.effectSdkExtra;
        int iHashCode = (effectSdkExtra == null ? 0 : effectSdkExtra.hashCode()) * 31;
        String str = this.algorithmHint;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AlbumAlgorithmFilter(effectSdkExtra=");
        sb.append(this.effectSdkExtra);
        sb.append(", algorithmHint=");
        sb.append(this.algorithmHint);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeParcelable(this.effectSdkExtra, i);
        dest.writeString(this.algorithmHint);
    }

    public final String getAlgorithmHint() {
        return this.algorithmHint;
    }

    public final EffectSdkExtra getEffectSdkExtra() {
        return this.effectSdkExtra;
    }

    public final void setAlgorithmHint(String str) {
        this.algorithmHint = str;
    }

    public final void setEffectSdkExtra(EffectSdkExtra effectSdkExtra) {
        this.effectSdkExtra = effectSdkExtra;
    }

    public AlbumAlgorithmFilter(EffectSdkExtra effectSdkExtra, String str) {
        this.effectSdkExtra = effectSdkExtra;
        this.algorithmHint = str;
    }
}
