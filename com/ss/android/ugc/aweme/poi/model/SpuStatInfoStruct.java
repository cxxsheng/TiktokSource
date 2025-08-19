package com.ss.android.ugc.aweme.poi.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class SpuStatInfoStruct implements Serializable, Parcelable {
    public static final Parcelable.Creator<SpuStatInfoStruct> CREATOR = new C445510HSg(SpuStatInfoStruct.class);

    @SerializedName("click_user_count")
    public final Long clickUserCount;

    @SerializedName("low_price")
    public final Long lowPrice;

    @SerializedName("sale_count")
    public final Long saleCount;

    @SerializedName("sale_count_l30")
    public final Long saleCountRecently;

    @SerializedName("sale_count_show")
    public final String saleCountShow;

    public final SpuStatInfoStruct copy(Long l, Long l2, Long l3, Long l4, String str) {
        return new SpuStatInfoStruct(l, l2, l3, l4, str);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SpuStatInfoStruct)) {
            return false;
        }
        SpuStatInfoStruct spuStatInfoStruct = (SpuStatInfoStruct) obj;
        return Intrinsics.areEqual(this.clickUserCount, spuStatInfoStruct.clickUserCount) && Intrinsics.areEqual(this.lowPrice, spuStatInfoStruct.lowPrice) && Intrinsics.areEqual(this.saleCount, spuStatInfoStruct.saleCount) && Intrinsics.areEqual(this.saleCountRecently, spuStatInfoStruct.saleCountRecently) && Intrinsics.areEqual(this.saleCountShow, spuStatInfoStruct.saleCountShow);
    }

    public int hashCode() {
        Long l = this.clickUserCount;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Long l2 = this.lowPrice;
        int iHashCode2 = (iHashCode + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.saleCount;
        int iHashCode3 = (iHashCode2 + (l3 == null ? 0 : l3.hashCode())) * 31;
        Long l4 = this.saleCountRecently;
        int iHashCode4 = (iHashCode3 + (l4 == null ? 0 : l4.hashCode())) * 31;
        String str = this.saleCountShow;
        return iHashCode4 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SpuStatInfoStruct(clickUserCount=");
        sb.append(this.clickUserCount);
        sb.append(", lowPrice=");
        sb.append(this.lowPrice);
        sb.append(", saleCount=");
        sb.append(this.saleCount);
        sb.append(", saleCountRecently=");
        sb.append(this.saleCountRecently);
        sb.append(", saleCountShow=");
        sb.append(this.saleCountShow);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        if (this.clickUserCount == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.clickUserCount.longValue());
        }
        if (this.lowPrice == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.lowPrice.longValue());
        }
        if (this.saleCount == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.saleCount.longValue());
        }
        if (this.saleCountRecently == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.saleCountRecently.longValue());
        }
        parcel.writeString(this.saleCountShow);
    }

    public final Long getClickUserCount() {
        return this.clickUserCount;
    }

    public final Long getLowPrice() {
        return this.lowPrice;
    }

    public final Long getSaleCount() {
        return this.saleCount;
    }

    public final Long getSaleCountRecently() {
        return this.saleCountRecently;
    }

    public final String getSaleCountShow() {
        return this.saleCountShow;
    }

    public SpuStatInfoStruct() {
        this(null, null, null, null, null);
    }

    public SpuStatInfoStruct(Parcel parcel) {
        this(null, null, null, null, null);
        if (parcel.readByte() == 0) {
            this.clickUserCount = null;
        } else {
            this.clickUserCount = Long.valueOf(parcel.readLong());
        }
        if (parcel.readByte() == 0) {
            this.lowPrice = null;
        } else {
            this.lowPrice = Long.valueOf(parcel.readLong());
        }
        if (parcel.readByte() == 0) {
            this.saleCount = null;
        } else {
            this.saleCount = Long.valueOf(parcel.readLong());
        }
        if (parcel.readByte() == 0) {
            this.saleCountRecently = null;
        } else {
            this.saleCountRecently = Long.valueOf(parcel.readLong());
        }
        this.saleCountShow = parcel.readString();
    }

    public SpuStatInfoStruct(Long l, Long l2, Long l3, Long l4, String str) {
        this.clickUserCount = l;
        this.lowPrice = l2;
        this.saleCount = l3;
        this.saleCountRecently = l4;
        this.saleCountShow = str;
    }
}
