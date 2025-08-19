package com.ss.android.ugc.aweme.feed.model.poi;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class LifeFeedSpu implements Serializable, Parcelable {
    public static final Parcelable.Creator<LifeFeedSpu> CREATOR = new C445510HSg(LifeFeedSpu.class);

    @SerializedName("activity_price")
    public Long activityPrice;

    @SerializedName("activity_price_suffix")
    public String activityPriceSuffix;

    @SerializedName("activity_text")
    public String activityText;

    @SerializedName("detail_schema")
    public String detailSchema;

    @SerializedName("discount_info")
    public String discountInfo;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public LifeFeedSpuExtraInfo extraInfo;

    @SerializedName("id")
    public Long id;

    @SerializedName("images")
    public List<? extends UrlModel> images;

    @SerializedName("name")
    public String name;

    @SerializedName("origin_price")
    public Long originPrice;

    @SerializedName("price_tag")
    public LifeFeedSpuSinglePriceInfo priceTag;

    @SerializedName("rate_comments")
    public List<String> rateComments;

    @SerializedName("sale_tags")
    public List<String> saleTags;

    @SerializedName("sold_count")
    public Long soldCount;

    @SerializedName("sold_count_tag")
    public String soldCountTag;

    public final LifeFeedSpu copy(Long l, String str, List<? extends UrlModel> list, Long l2, Long l3, String str2, String str3, List<String> list2, String str4, Long l4, String str5, List<String> list3, LifeFeedSpuExtraInfo lifeFeedSpuExtraInfo, String str6, LifeFeedSpuSinglePriceInfo lifeFeedSpuSinglePriceInfo) {
        return new LifeFeedSpu(l, str, list, l2, l3, str2, str3, list2, str4, l4, str5, list3, lifeFeedSpuExtraInfo, str6, lifeFeedSpuSinglePriceInfo);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LifeFeedSpu)) {
            return false;
        }
        LifeFeedSpu lifeFeedSpu = (LifeFeedSpu) obj;
        return Intrinsics.areEqual(this.id, lifeFeedSpu.id) && Intrinsics.areEqual(this.name, lifeFeedSpu.name) && Intrinsics.areEqual(this.images, lifeFeedSpu.images) && Intrinsics.areEqual(this.activityPrice, lifeFeedSpu.activityPrice) && Intrinsics.areEqual(this.originPrice, lifeFeedSpu.originPrice) && Intrinsics.areEqual(this.activityText, lifeFeedSpu.activityText) && Intrinsics.areEqual(this.discountInfo, lifeFeedSpu.discountInfo) && Intrinsics.areEqual(this.saleTags, lifeFeedSpu.saleTags) && Intrinsics.areEqual(this.soldCountTag, lifeFeedSpu.soldCountTag) && Intrinsics.areEqual(this.soldCount, lifeFeedSpu.soldCount) && Intrinsics.areEqual(this.detailSchema, lifeFeedSpu.detailSchema) && Intrinsics.areEqual(this.rateComments, lifeFeedSpu.rateComments) && Intrinsics.areEqual(this.extraInfo, lifeFeedSpu.extraInfo) && Intrinsics.areEqual(this.activityPriceSuffix, lifeFeedSpu.activityPriceSuffix) && Intrinsics.areEqual(this.priceTag, lifeFeedSpu.priceTag);
    }

    public int hashCode() {
        Long l = this.id;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        String str = this.name;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        List<? extends UrlModel> list = this.images;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        Long l2 = this.activityPrice;
        int iHashCode4 = (iHashCode3 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.originPrice;
        int iHashCode5 = (iHashCode4 + (l3 == null ? 0 : l3.hashCode())) * 31;
        String str2 = this.activityText;
        int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.discountInfo;
        int iHashCode7 = (iHashCode6 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<String> list2 = this.saleTags;
        int iHashCode8 = (iHashCode7 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str4 = this.soldCountTag;
        int iHashCode9 = (iHashCode8 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Long l4 = this.soldCount;
        int iHashCode10 = (iHashCode9 + (l4 == null ? 0 : l4.hashCode())) * 31;
        String str5 = this.detailSchema;
        int iHashCode11 = (iHashCode10 + (str5 == null ? 0 : str5.hashCode())) * 31;
        List<String> list3 = this.rateComments;
        int iHashCode12 = (iHashCode11 + (list3 == null ? 0 : list3.hashCode())) * 31;
        LifeFeedSpuExtraInfo lifeFeedSpuExtraInfo = this.extraInfo;
        int iHashCode13 = (iHashCode12 + (lifeFeedSpuExtraInfo == null ? 0 : lifeFeedSpuExtraInfo.hashCode())) * 31;
        String str6 = this.activityPriceSuffix;
        int iHashCode14 = (iHashCode13 + (str6 == null ? 0 : str6.hashCode())) * 31;
        LifeFeedSpuSinglePriceInfo lifeFeedSpuSinglePriceInfo = this.priceTag;
        return iHashCode14 + (lifeFeedSpuSinglePriceInfo != null ? lifeFeedSpuSinglePriceInfo.hashCode() : 0);
    }

    public String toString() {
        return "LifeFeedSpu(id=" + this.id + ", name=" + this.name + ", images=" + this.images + ", activityPrice=" + this.activityPrice + ", originPrice=" + this.originPrice + ", activityText=" + this.activityText + ", discountInfo=" + this.discountInfo + ", saleTags=" + this.saleTags + ", soldCountTag=" + this.soldCountTag + ", soldCount=" + this.soldCount + ", detailSchema=" + this.detailSchema + ", rateComments=" + this.rateComments + ", extraInfo=" + this.extraInfo + ", activityPriceSuffix=" + this.activityPriceSuffix + ", priceTag=" + this.priceTag + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        if (this.id == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.id.longValue());
        }
        parcel.writeString(this.name);
        parcel.writeTypedList(this.images);
        if (this.activityPrice == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.activityPrice.longValue());
        }
        if (this.originPrice == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.originPrice.longValue());
        }
        parcel.writeString(this.activityText);
        parcel.writeString(this.discountInfo);
        parcel.writeStringList(this.saleTags);
        parcel.writeString(this.soldCountTag);
        if (this.soldCount == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.soldCount.longValue());
        }
        parcel.writeString(this.detailSchema);
        parcel.writeStringList(this.rateComments);
        parcel.writeParcelable(this.extraInfo, i);
        parcel.writeString(this.activityPriceSuffix);
        parcel.writeParcelable(this.priceTag, i);
    }

    public final Long getActivityPrice() {
        return this.activityPrice;
    }

    public final String getActivityPriceSuffix() {
        return this.activityPriceSuffix;
    }

    public final String getActivityText() {
        return this.activityText;
    }

    public final String getDetailSchema() {
        return this.detailSchema;
    }

    public final String getDiscountInfo() {
        return this.discountInfo;
    }

    public final LifeFeedSpuExtraInfo getExtraInfo() {
        return this.extraInfo;
    }

    public final Long getId() {
        return this.id;
    }

    public final List<UrlModel> getImages() {
        return this.images;
    }

    public final String getName() {
        return this.name;
    }

    public final Long getOriginPrice() {
        return this.originPrice;
    }

    public final LifeFeedSpuSinglePriceInfo getPriceTag() {
        return this.priceTag;
    }

    public final List<String> getRateComments() {
        return this.rateComments;
    }

    public final List<String> getSaleTags() {
        return this.saleTags;
    }

    public final Long getSoldCount() {
        return this.soldCount;
    }

    public final String getSoldCountTag() {
        return this.soldCountTag;
    }

    public LifeFeedSpu() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public final void setActivityPrice(Long l) {
        this.activityPrice = l;
    }

    public final void setActivityPriceSuffix(String str) {
        this.activityPriceSuffix = str;
    }

    public final void setActivityText(String str) {
        this.activityText = str;
    }

    public final void setDetailSchema(String str) {
        this.detailSchema = str;
    }

    public final void setDiscountInfo(String str) {
        this.discountInfo = str;
    }

    public final void setExtraInfo(LifeFeedSpuExtraInfo lifeFeedSpuExtraInfo) {
        this.extraInfo = lifeFeedSpuExtraInfo;
    }

    public final void setId(Long l) {
        this.id = l;
    }

    public final void setImages(List<? extends UrlModel> list) {
        this.images = list;
    }

    public final void setName(String str) {
        this.name = str;
    }

    public final void setOriginPrice(Long l) {
        this.originPrice = l;
    }

    public final void setPriceTag(LifeFeedSpuSinglePriceInfo lifeFeedSpuSinglePriceInfo) {
        this.priceTag = lifeFeedSpuSinglePriceInfo;
    }

    public final void setRateComments(List<String> list) {
        this.rateComments = list;
    }

    public final void setSaleTags(List<String> list) {
        this.saleTags = list;
    }

    public final void setSoldCount(Long l) {
        this.soldCount = l;
    }

    public final void setSoldCountTag(String str) {
        this.soldCountTag = str;
    }

    public LifeFeedSpu(Parcel parcel) {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
        if (parcel.readByte() == 0) {
            this.id = null;
        } else {
            this.id = Long.valueOf(parcel.readLong());
        }
        this.name = parcel.readString();
        this.images = parcel.createTypedArrayList(UrlModel.CREATOR);
        if (parcel.readByte() == 0) {
            this.activityPrice = null;
        } else {
            this.activityPrice = Long.valueOf(parcel.readLong());
        }
        if (parcel.readByte() == 0) {
            this.originPrice = null;
        } else {
            this.originPrice = Long.valueOf(parcel.readLong());
        }
        this.activityText = parcel.readString();
        this.discountInfo = parcel.readString();
        this.saleTags = parcel.createStringArrayList();
        this.soldCountTag = parcel.readString();
        this.soldCount = parcel.readByte() != 0 ? Long.valueOf(parcel.readLong()) : null;
        this.detailSchema = parcel.readString();
        this.rateComments = parcel.createStringArrayList();
        this.extraInfo = (LifeFeedSpuExtraInfo) parcel.readParcelable(LifeFeedSpuExtraInfo.class.getClassLoader());
        this.activityPriceSuffix = parcel.readString();
        this.priceTag = (LifeFeedSpuSinglePriceInfo) parcel.readParcelable(LifeFeedSpuSinglePriceInfo.class.getClassLoader());
    }

    public LifeFeedSpu(Long l, String str, List<? extends UrlModel> list, Long l2, Long l3, String str2, String str3, List<String> list2, String str4, Long l4, String str5, List<String> list3, LifeFeedSpuExtraInfo lifeFeedSpuExtraInfo, String str6, LifeFeedSpuSinglePriceInfo lifeFeedSpuSinglePriceInfo) {
        this.id = l;
        this.name = str;
        this.images = list;
        this.activityPrice = l2;
        this.originPrice = l3;
        this.activityText = str2;
        this.discountInfo = str3;
        this.saleTags = list2;
        this.soldCountTag = str4;
        this.soldCount = l4;
        this.detailSchema = str5;
        this.rateComments = list3;
        this.extraInfo = lifeFeedSpuExtraInfo;
        this.activityPriceSuffix = str6;
        this.priceTag = lifeFeedSpuSinglePriceInfo;
    }
}
