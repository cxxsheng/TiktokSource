package com.ss.ugc.aweme;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.share.command.UrlStruct;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class GrouponProductInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<GrouponProductInfo> CREATOR = new C445510HSg(GrouponProductInfo.class);

    @SerializedName("brand_name")
    public final String brandName;

    @SerializedName("head_image")
    public final UrlStruct headImage;
    public boolean isGet;
    public GrouponPriceInfo priceInfoR;

    @SerializedName("price_info")
    public String priceInfoS;

    @SerializedName("product_name")
    public final String productName;

    public final GrouponProductInfo copy(String str, String str2, String str3, UrlStruct urlStruct) {
        return new GrouponProductInfo(str, str2, str3, urlStruct);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GrouponProductInfo)) {
            return false;
        }
        GrouponProductInfo grouponProductInfo = (GrouponProductInfo) obj;
        return Intrinsics.areEqual(this.brandName, grouponProductInfo.brandName) && Intrinsics.areEqual(this.productName, grouponProductInfo.productName) && Intrinsics.areEqual(this.priceInfoS, grouponProductInfo.priceInfoS) && Intrinsics.areEqual(this.headImage, grouponProductInfo.headImage);
    }

    public int hashCode() {
        String str = this.brandName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.productName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.priceInfoS;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        UrlStruct urlStruct = this.headImage;
        return iHashCode3 + (urlStruct != null ? urlStruct.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GrouponProductInfo(brandName=");
        sb.append(this.brandName);
        sb.append(", productName=");
        sb.append(this.productName);
        sb.append(", priceInfoS=");
        sb.append(this.priceInfoS);
        sb.append(", headImage=");
        sb.append(this.headImage);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.brandName);
        parcel.writeString(this.productName);
        parcel.writeString(this.priceInfoS);
        parcel.writeParcelable(this.headImage, i);
        parcel.writeParcelable(this.priceInfoR, i);
        parcel.writeByte(this.isGet ? (byte) 1 : (byte) 0);
    }

    public final String getBrandName() {
        return this.brandName;
    }

    public final UrlStruct getHeadImage() {
        return this.headImage;
    }

    public final GrouponPriceInfo getPriceInfoR() {
        return this.priceInfoR;
    }

    public final String getPriceInfoS() {
        return this.priceInfoS;
    }

    public final String getProductName() {
        return this.productName;
    }

    public final boolean isGet() {
        return this.isGet;
    }

    public GrouponProductInfo() {
        this(null, null, null, null);
    }

    public final void setGet(boolean z) {
        this.isGet = z;
    }

    public final void setPriceInfoR(GrouponPriceInfo grouponPriceInfo) {
        this.priceInfoR = grouponPriceInfo;
    }

    public final void setPriceInfoS(String str) {
        this.priceInfoS = str;
    }

    public GrouponProductInfo(Parcel parcel) {
        boolean z;
        this(null, null, null, null);
        this.brandName = parcel.readString();
        this.productName = parcel.readString();
        this.priceInfoS = parcel.readString();
        this.headImage = (UrlStruct) parcel.readParcelable(UrlStruct.class.getClassLoader());
        this.priceInfoR = (GrouponPriceInfo) parcel.readParcelable(GrouponPriceInfo.class.getClassLoader());
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.isGet = z;
    }

    public GrouponProductInfo(String str, String str2, String str3, UrlStruct urlStruct) {
        this.brandName = str;
        this.productName = str2;
        this.priceInfoS = str3;
        this.headImage = urlStruct;
    }
}
