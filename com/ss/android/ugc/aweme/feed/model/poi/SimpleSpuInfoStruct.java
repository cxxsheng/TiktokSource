package com.ss.android.ugc.aweme.feed.model.poi;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class SimpleSpuInfoStruct implements Parcelable {
    public static final Parcelable.Creator<SimpleSpuInfoStruct> CREATOR = new C445510HSg(SimpleSpuInfoStruct.class);

    @SerializedName("price")
    public final Long price;

    @SerializedName("spu_name")
    public final String spuName;

    @SerializedName("spu_stat")
    public final SpuStatInfoStruct spuStat;

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SimpleSpuInfoStruct)) {
            return false;
        }
        SimpleSpuInfoStruct simpleSpuInfoStruct = (SimpleSpuInfoStruct) obj;
        return Intrinsics.areEqual(this.spuStat, simpleSpuInfoStruct.spuStat) && Intrinsics.areEqual(this.spuName, simpleSpuInfoStruct.spuName) && Intrinsics.areEqual(this.price, simpleSpuInfoStruct.price);
    }

    public final int hashCode() {
        SpuStatInfoStruct spuStatInfoStruct = this.spuStat;
        int iHashCode = (spuStatInfoStruct == null ? 0 : spuStatInfoStruct.hashCode()) * 31;
        String str = this.spuName;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Long l = this.price;
        return iHashCode2 + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SimpleSpuInfoStruct(spuStat=");
        sb.append(this.spuStat);
        sb.append(", spuName=");
        sb.append(this.spuName);
        sb.append(", price=");
        sb.append(this.price);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.spuStat, i);
        parcel.writeString(this.spuName);
        if (this.price == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.price.longValue());
        }
    }

    public final Long LIZ() {
        return this.price;
    }

    public final String LIZIZ() {
        return this.spuName;
    }

    public final SpuStatInfoStruct LIZJ() {
        return this.spuStat;
    }

    public SimpleSpuInfoStruct() {
        this(null, null, null);
    }

    public SimpleSpuInfoStruct(Parcel parcel) {
        Long lValueOf;
        this(null, null, null);
        this.spuStat = (SpuStatInfoStruct) parcel.readParcelable(SpuStatInfoStruct.class.getClassLoader());
        this.spuName = parcel.readString();
        if (parcel.readByte() == 0) {
            lValueOf = null;
        } else {
            lValueOf = Long.valueOf(parcel.readLong());
        }
        this.price = lValueOf;
    }

    public SimpleSpuInfoStruct(SpuStatInfoStruct spuStatInfoStruct, String str, Long l) {
        this.spuStat = spuStatInfoStruct;
        this.spuName = str;
        this.price = l;
    }
}
