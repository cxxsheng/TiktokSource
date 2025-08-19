package com.ss.android.ugc.aweme.feed.model.nearby;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class LocalExposureStruct implements Serializable, Parcelable {
    public static final Parcelable.Creator<LocalExposureStruct> CREATOR = new C445510HSg(LocalExposureStruct.class);

    @SerializedName("bar")
    public LocalExposureFloatingBarStruct bar;

    @SerializedName("mask")
    public LocalExposureMaskStruct mask;

    public final LocalExposureStruct copy(LocalExposureMaskStruct localExposureMaskStruct, LocalExposureFloatingBarStruct localExposureFloatingBarStruct) {
        return new LocalExposureStruct(localExposureMaskStruct, localExposureFloatingBarStruct);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LocalExposureStruct)) {
            return false;
        }
        LocalExposureStruct localExposureStruct = (LocalExposureStruct) obj;
        return Intrinsics.areEqual(this.mask, localExposureStruct.mask) && Intrinsics.areEqual(this.bar, localExposureStruct.bar);
    }

    public int hashCode() {
        LocalExposureMaskStruct localExposureMaskStruct = this.mask;
        int iHashCode = (localExposureMaskStruct == null ? 0 : localExposureMaskStruct.hashCode()) * 31;
        LocalExposureFloatingBarStruct localExposureFloatingBarStruct = this.bar;
        return iHashCode + (localExposureFloatingBarStruct != null ? localExposureFloatingBarStruct.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LocalExposureStruct(mask=");
        sb.append(this.mask);
        sb.append(", bar=");
        sb.append(this.bar);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.mask, i);
        parcel.writeParcelable(this.bar, i);
    }

    public final LocalExposureFloatingBarStruct getBar() {
        return this.bar;
    }

    public final LocalExposureMaskStruct getMask() {
        return this.mask;
    }

    public LocalExposureStruct() {
        this(null, null);
    }

    public final void setBar(LocalExposureFloatingBarStruct localExposureFloatingBarStruct) {
        this.bar = localExposureFloatingBarStruct;
    }

    public final void setMask(LocalExposureMaskStruct localExposureMaskStruct) {
        this.mask = localExposureMaskStruct;
    }

    public LocalExposureStruct(Parcel parcel) {
        this(null, null);
        this.mask = (LocalExposureMaskStruct) parcel.readParcelable(LocalExposureMaskStruct.class.getClassLoader());
        this.bar = (LocalExposureFloatingBarStruct) parcel.readParcelable(LocalExposureFloatingBarStruct.class.getClassLoader());
    }

    public LocalExposureStruct(LocalExposureMaskStruct localExposureMaskStruct, LocalExposureFloatingBarStruct localExposureFloatingBarStruct) {
        this.mask = localExposureMaskStruct;
        this.bar = localExposureFloatingBarStruct;
    }
}
