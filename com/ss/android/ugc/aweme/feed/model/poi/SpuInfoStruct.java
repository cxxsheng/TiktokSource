package com.ss.android.ugc.aweme.feed.model.poi;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class SpuInfoStruct implements Serializable, Parcelable {
    public static final Parcelable.Creator<SpuInfoStruct> CREATOR = new C445510HSg(SpuInfoStruct.class);

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final String content;

    @SerializedName("discount")
    public final String discount;

    @SerializedName("head_image")
    public final UrlModel headImage;

    @SerializedName("origin_price")
    public final String originPrice;

    @SerializedName("price")
    public final String price;

    @SerializedName("spu_id")
    public final String spuId;

    @SerializedName("spu_name")
    public final String spuName;

    public final SpuInfoStruct copy(String str, String str2, String str3, UrlModel urlModel, String str4, String str5, String str6) {
        return new SpuInfoStruct(str, str2, str3, urlModel, str4, str5, str6);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SpuInfoStruct)) {
            return false;
        }
        SpuInfoStruct spuInfoStruct = (SpuInfoStruct) obj;
        return Intrinsics.areEqual(this.price, spuInfoStruct.price) && Intrinsics.areEqual(this.originPrice, spuInfoStruct.originPrice) && Intrinsics.areEqual(this.spuName, spuInfoStruct.spuName) && Intrinsics.areEqual(this.headImage, spuInfoStruct.headImage) && Intrinsics.areEqual(this.spuId, spuInfoStruct.spuId) && Intrinsics.areEqual(this.discount, spuInfoStruct.discount) && Intrinsics.areEqual(this.content, spuInfoStruct.content);
    }

    public int hashCode() {
        String str = this.price;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.originPrice;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.spuName;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        UrlModel urlModel = this.headImage;
        int iHashCode4 = (iHashCode3 + (urlModel == null ? 0 : urlModel.hashCode())) * 31;
        String str4 = this.spuId;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.discount;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.content;
        return iHashCode6 + (str6 != null ? str6.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SpuInfoStruct(price=");
        sb.append(this.price);
        sb.append(", originPrice=");
        sb.append(this.originPrice);
        sb.append(", spuName=");
        sb.append(this.spuName);
        sb.append(", headImage=");
        sb.append(this.headImage);
        sb.append(", spuId=");
        sb.append(this.spuId);
        sb.append(", discount=");
        sb.append(this.discount);
        sb.append(", content=");
        sb.append(this.content);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.price);
        parcel.writeString(this.originPrice);
        parcel.writeString(this.spuName);
        parcel.writeParcelable(this.headImage, i);
        parcel.writeString(this.spuId);
        parcel.writeString(this.discount);
        parcel.writeString(this.content);
    }

    public final String getContent() {
        return this.content;
    }

    public final String getDiscount() {
        return this.discount;
    }

    public final UrlModel getHeadImage() {
        return this.headImage;
    }

    public final String getOriginPrice() {
        return this.originPrice;
    }

    public final String getPrice() {
        return this.price;
    }

    public final String getSpuId() {
        return this.spuId;
    }

    public final String getSpuName() {
        return this.spuName;
    }

    public SpuInfoStruct() {
        this(null, null, null, null, null, null, null);
    }

    public SpuInfoStruct(Parcel parcel) {
        this(null, null, null, null, null, null, null);
        this.price = parcel.readString();
        this.originPrice = parcel.readString();
        this.spuName = parcel.readString();
        this.headImage = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.spuId = parcel.readString();
        this.discount = parcel.readString();
        this.content = parcel.readString();
    }

    public SpuInfoStruct(String str, String str2, String str3, UrlModel urlModel, String str4, String str5, String str6) {
        this.price = str;
        this.originPrice = str2;
        this.spuName = str3;
        this.headImage = urlModel;
        this.spuId = str4;
        this.discount = str5;
        this.content = str6;
    }
}
