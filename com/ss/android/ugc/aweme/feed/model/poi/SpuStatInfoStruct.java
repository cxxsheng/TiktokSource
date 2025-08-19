package com.ss.android.ugc.aweme.feed.model.poi;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class SpuStatInfoStruct implements Parcelable {
    public static final Parcelable.Creator<SpuStatInfoStruct> CREATOR = new C445510HSg(SpuStatInfoStruct.class);

    @SerializedName("discount")
    public final String discount;

    @SerializedName("low_price")
    public final String lowPrice;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SpuStatInfoStruct)) {
            return false;
        }
        SpuStatInfoStruct spuStatInfoStruct = (SpuStatInfoStruct) obj;
        return Intrinsics.areEqual(this.discount, spuStatInfoStruct.discount) && Intrinsics.areEqual(this.lowPrice, spuStatInfoStruct.lowPrice);
    }

    public final int hashCode() {
        String str = this.discount;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.lowPrice;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SpuStatInfoStruct(discount=");
        sb.append(this.discount);
        sb.append(", lowPrice=");
        sb.append(this.lowPrice);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.discount);
        parcel.writeString(this.lowPrice);
    }

    public final String LIZ() {
        return this.discount;
    }

    public SpuStatInfoStruct() {
        this(null, null);
    }

    public SpuStatInfoStruct(Parcel parcel) {
        this(null, null);
        this.discount = parcel.readString();
        this.lowPrice = parcel.readString();
    }

    public SpuStatInfoStruct(String str, String str2) {
        this.discount = str;
        this.lowPrice = str2;
    }
}
