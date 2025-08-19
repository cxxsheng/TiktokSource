package com.ss.android.ugc.aweme.poi.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.poi.SimplePoiInfoStruct;
import com.ss.android.ugc.aweme.utils.StringJsonAdapterFactory;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class PoiSpuStruct implements Serializable, Parcelable {
    public static final Parcelable.Creator<PoiSpuStruct> CREATOR = new C445510HSg(PoiSpuStruct.class);

    @SerializedName("consumption_times")
    public final int consumptionTimes;

    @SerializedName("customer_info")
    public final PoiSpuCustomerStruct customerInfo;

    @SerializedName("customer_name")
    public final String customerName;

    @SerializedName("customer_source")
    public final Integer customerSource;

    @SerializedName("decision_info_list")
    public final List<DecisionInfo> decisionInfoList;

    @SerializedName("discount")
    public final Double discount;

    @SerializedName("discount_info")
    public final String discountInfo;

    @SerializedName("entry")
    public final PoiSpuEntryStruct entryStruct;

    @SerializedName("icon_light_url")
    public final UrlModel iconLightUrl;

    @SerializedName("icon_service_type")
    public final PoiIconServiceType iconServiceType;

    @SerializedName("icon_url")
    public final UrlModel iconUrl;

    @SerializedName("image_tag")
    public final PoiSpuTag imageTag;

    @SerializedName("image_url")
    public final List<UrlModel> imageUrl;

    @SerializedName("mul_applicable_poi_page_url")
    public final String mulApplicablePoiPageUrl;

    @SerializedName("origin_price")
    public final Long originPrice;

    @SerializedName("poi_count")
    public final int poiCount;

    @SerializedName("poi_info")
    public final SimplePoiInfoStruct poiInfo;

    @SerializedName("ext_json")
    @JsonAdapter(StringJsonAdapterFactory.class)
    public final PoiSpuJsonExtStruct poiSpuJsonExtStruct;

    @SerializedName("price")
    public final Long price;

    @SerializedName("price_suffix")
    public final String priceSuffix;

    @SerializedName("product_type_from_center")
    public final Integer productTypeFromCenter;

    @SerializedName("sale_tags")
    public final List<PoiSpuTag> saleTags;

    @SerializedName("service_type_bury")
    public final String serviceTypeBury;

    @SerializedName("special_sale_text")
    public final String specialSaleText;

    @SerializedName("spu_id")
    public final String spuId;

    @SerializedName("spu_img_url")
    public final UrlModel spuImageUrl;

    @SerializedName("spu_name")
    public final String spuName;

    @SerializedName("spu_stat")
    public final SpuStatInfoStruct spuStat;

    @SerializedName("spu_type")
    public final Integer spuType;

    @SerializedName("status")
    public final Integer status;

    @SerializedName("valid_time_end")
    public final long validTimeEnd;

    public final PoiSpuStruct copy(String str, Integer num, Integer num2, Integer num3, String str2, PoiSpuCustomerStruct poiSpuCustomerStruct, String str3, List<? extends UrlModel> list, String str4, List<PoiSpuTag> list2, Long l, Long l2, PoiSpuEntryStruct poiSpuEntryStruct, List<DecisionInfo> list3, PoiSpuTag poiSpuTag, UrlModel urlModel, UrlModel urlModel2, SpuStatInfoStruct spuStatInfoStruct, SimplePoiInfoStruct simplePoiInfoStruct, int i, long j, int i2, PoiIconServiceType poiIconServiceType, String str5, Double d, String str6, UrlModel urlModel3, PoiSpuJsonExtStruct poiSpuJsonExtStruct, Integer num4, String str7, String str8) {
        return new PoiSpuStruct(str, num, num2, num3, str2, poiSpuCustomerStruct, str3, list, str4, list2, l, l2, poiSpuEntryStruct, list3, poiSpuTag, urlModel, urlModel2, spuStatInfoStruct, simplePoiInfoStruct, i, j, i2, poiIconServiceType, str5, d, str6, urlModel3, poiSpuJsonExtStruct, num4, str7, str8);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoiSpuStruct)) {
            return false;
        }
        PoiSpuStruct poiSpuStruct = (PoiSpuStruct) obj;
        return Intrinsics.areEqual(this.spuId, poiSpuStruct.spuId) && Intrinsics.areEqual(this.status, poiSpuStruct.status) && Intrinsics.areEqual(this.spuType, poiSpuStruct.spuType) && Intrinsics.areEqual(this.customerSource, poiSpuStruct.customerSource) && Intrinsics.areEqual(this.customerName, poiSpuStruct.customerName) && Intrinsics.areEqual(this.customerInfo, poiSpuStruct.customerInfo) && Intrinsics.areEqual(this.spuName, poiSpuStruct.spuName) && Intrinsics.areEqual(this.imageUrl, poiSpuStruct.imageUrl) && Intrinsics.areEqual(this.serviceTypeBury, poiSpuStruct.serviceTypeBury) && Intrinsics.areEqual(this.saleTags, poiSpuStruct.saleTags) && Intrinsics.areEqual(this.price, poiSpuStruct.price) && Intrinsics.areEqual(this.originPrice, poiSpuStruct.originPrice) && Intrinsics.areEqual(this.entryStruct, poiSpuStruct.entryStruct) && Intrinsics.areEqual(this.decisionInfoList, poiSpuStruct.decisionInfoList) && Intrinsics.areEqual(this.imageTag, poiSpuStruct.imageTag) && Intrinsics.areEqual(this.iconUrl, poiSpuStruct.iconUrl) && Intrinsics.areEqual(this.iconLightUrl, poiSpuStruct.iconLightUrl) && Intrinsics.areEqual(this.spuStat, poiSpuStruct.spuStat) && Intrinsics.areEqual(this.poiInfo, poiSpuStruct.poiInfo) && this.poiCount == poiSpuStruct.poiCount && this.validTimeEnd == poiSpuStruct.validTimeEnd && this.consumptionTimes == poiSpuStruct.consumptionTimes && Intrinsics.areEqual(this.iconServiceType, poiSpuStruct.iconServiceType) && Intrinsics.areEqual(this.priceSuffix, poiSpuStruct.priceSuffix) && Intrinsics.areEqual((Object) this.discount, (Object) poiSpuStruct.discount) && Intrinsics.areEqual(this.discountInfo, poiSpuStruct.discountInfo) && Intrinsics.areEqual(this.spuImageUrl, poiSpuStruct.spuImageUrl) && Intrinsics.areEqual(this.poiSpuJsonExtStruct, poiSpuStruct.poiSpuJsonExtStruct) && Intrinsics.areEqual(this.productTypeFromCenter, poiSpuStruct.productTypeFromCenter) && Intrinsics.areEqual(this.mulApplicablePoiPageUrl, poiSpuStruct.mulApplicablePoiPageUrl) && Intrinsics.areEqual(this.specialSaleText, poiSpuStruct.specialSaleText);
    }

    public int hashCode() {
        String str = this.spuId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.status;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.spuType;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.customerSource;
        int iHashCode4 = (iHashCode3 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str2 = this.customerName;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        PoiSpuCustomerStruct poiSpuCustomerStruct = this.customerInfo;
        int iHashCode6 = (iHashCode5 + (poiSpuCustomerStruct == null ? 0 : poiSpuCustomerStruct.hashCode())) * 31;
        String str3 = this.spuName;
        int iHashCode7 = (iHashCode6 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<UrlModel> list = this.imageUrl;
        int iHashCode8 = (iHashCode7 + (list == null ? 0 : list.hashCode())) * 31;
        String str4 = this.serviceTypeBury;
        int iHashCode9 = (iHashCode8 + (str4 == null ? 0 : str4.hashCode())) * 31;
        List<PoiSpuTag> list2 = this.saleTags;
        int iHashCode10 = (iHashCode9 + (list2 == null ? 0 : list2.hashCode())) * 31;
        Long l = this.price;
        int iHashCode11 = (iHashCode10 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.originPrice;
        int iHashCode12 = (iHashCode11 + (l2 == null ? 0 : l2.hashCode())) * 31;
        PoiSpuEntryStruct poiSpuEntryStruct = this.entryStruct;
        int iHashCode13 = (iHashCode12 + (poiSpuEntryStruct == null ? 0 : poiSpuEntryStruct.hashCode())) * 31;
        List<DecisionInfo> list3 = this.decisionInfoList;
        int iHashCode14 = (iHashCode13 + (list3 == null ? 0 : list3.hashCode())) * 31;
        PoiSpuTag poiSpuTag = this.imageTag;
        int iHashCode15 = (iHashCode14 + (poiSpuTag == null ? 0 : poiSpuTag.hashCode())) * 31;
        UrlModel urlModel = this.iconUrl;
        int iHashCode16 = (iHashCode15 + (urlModel == null ? 0 : urlModel.hashCode())) * 31;
        UrlModel urlModel2 = this.iconLightUrl;
        int iHashCode17 = (iHashCode16 + (urlModel2 == null ? 0 : urlModel2.hashCode())) * 31;
        SpuStatInfoStruct spuStatInfoStruct = this.spuStat;
        int iHashCode18 = (iHashCode17 + (spuStatInfoStruct == null ? 0 : spuStatInfoStruct.hashCode())) * 31;
        SimplePoiInfoStruct simplePoiInfoStruct = this.poiInfo;
        int iHashCode19 = (((iHashCode18 + (simplePoiInfoStruct == null ? 0 : simplePoiInfoStruct.hashCode())) * 31) + this.poiCount) * 31;
        long j = this.validTimeEnd;
        int i = (((iHashCode19 + ((int) (j ^ (j >>> 32)))) * 31) + this.consumptionTimes) * 31;
        PoiIconServiceType poiIconServiceType = this.iconServiceType;
        int iHashCode20 = (i + (poiIconServiceType == null ? 0 : poiIconServiceType.hashCode())) * 31;
        String str5 = this.priceSuffix;
        int iHashCode21 = (iHashCode20 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Double d = this.discount;
        int iHashCode22 = (iHashCode21 + (d == null ? 0 : d.hashCode())) * 31;
        String str6 = this.discountInfo;
        int iHashCode23 = (iHashCode22 + (str6 == null ? 0 : str6.hashCode())) * 31;
        UrlModel urlModel3 = this.spuImageUrl;
        int iHashCode24 = (iHashCode23 + (urlModel3 == null ? 0 : urlModel3.hashCode())) * 31;
        PoiSpuJsonExtStruct poiSpuJsonExtStruct = this.poiSpuJsonExtStruct;
        int iHashCode25 = (iHashCode24 + (poiSpuJsonExtStruct == null ? 0 : poiSpuJsonExtStruct.hashCode())) * 31;
        Integer num4 = this.productTypeFromCenter;
        int iHashCode26 = (iHashCode25 + (num4 == null ? 0 : num4.hashCode())) * 31;
        String str7 = this.mulApplicablePoiPageUrl;
        int iHashCode27 = (iHashCode26 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.specialSaleText;
        return iHashCode27 + (str8 != null ? str8.hashCode() : 0);
    }

    public String toString() {
        return "PoiSpuStruct(spuId=" + this.spuId + ", status=" + this.status + ", spuType=" + this.spuType + ", customerSource=" + this.customerSource + ", customerName=" + this.customerName + ", customerInfo=" + this.customerInfo + ", spuName=" + this.spuName + ", imageUrl=" + this.imageUrl + ", serviceTypeBury=" + this.serviceTypeBury + ", saleTags=" + this.saleTags + ", price=" + this.price + ", originPrice=" + this.originPrice + ", entryStruct=" + this.entryStruct + ", decisionInfoList=" + this.decisionInfoList + ", imageTag=" + this.imageTag + ", iconUrl=" + this.iconUrl + ", iconLightUrl=" + this.iconLightUrl + ", spuStat=" + this.spuStat + ", poiInfo=" + this.poiInfo + ", poiCount=" + this.poiCount + ", validTimeEnd=" + this.validTimeEnd + ", consumptionTimes=" + this.consumptionTimes + ", iconServiceType=" + this.iconServiceType + ", priceSuffix=" + this.priceSuffix + ", discount=" + this.discount + ", discountInfo=" + this.discountInfo + ", spuImageUrl=" + this.spuImageUrl + ", poiSpuJsonExtStruct=" + this.poiSpuJsonExtStruct + ", productTypeFromCenter=" + this.productTypeFromCenter + ", mulApplicablePoiPageUrl=" + this.mulApplicablePoiPageUrl + ", specialSaleText=" + this.specialSaleText + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.spuId);
        if (this.status == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.status.intValue());
        }
        if (this.spuType == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.spuType.intValue());
        }
        if (this.customerSource == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.customerSource.intValue());
        }
        parcel.writeString(this.customerName);
        parcel.writeParcelable(this.customerInfo, i);
        parcel.writeString(this.spuName);
        parcel.writeTypedList(this.imageUrl);
        parcel.writeString(this.serviceTypeBury);
        parcel.writeTypedList(this.saleTags);
        if (this.price == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.price.longValue());
        }
        if (this.originPrice == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.originPrice.longValue());
        }
        parcel.writeParcelable(this.entryStruct, i);
        parcel.writeTypedList(this.decisionInfoList);
        parcel.writeParcelable(this.imageTag, i);
        parcel.writeParcelable(this.iconUrl, i);
        parcel.writeParcelable(this.iconLightUrl, i);
        parcel.writeParcelable(this.spuStat, i);
        parcel.writeParcelable(this.poiInfo, i);
        parcel.writeInt(this.poiCount);
        parcel.writeLong(this.validTimeEnd);
        parcel.writeInt(this.consumptionTimes);
        parcel.writeParcelable(this.iconServiceType, i);
        parcel.writeString(this.priceSuffix);
        if (this.discount == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeDouble(this.discount.doubleValue());
        }
        parcel.writeString(this.discountInfo);
        parcel.writeParcelable(this.spuImageUrl, i);
        parcel.writeParcelable(this.poiSpuJsonExtStruct, i);
        if (this.productTypeFromCenter == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.productTypeFromCenter.intValue());
        }
        parcel.writeString(this.mulApplicablePoiPageUrl);
        parcel.writeString(this.specialSaleText);
    }

    public final int getConsumptionTimes() {
        return this.consumptionTimes;
    }

    public final PoiSpuCustomerStruct getCustomerInfo() {
        return this.customerInfo;
    }

    public final String getCustomerName() {
        return this.customerName;
    }

    public final Integer getCustomerSource() {
        return this.customerSource;
    }

    public final List<DecisionInfo> getDecisionInfoList() {
        return this.decisionInfoList;
    }

    public final Double getDiscount() {
        return this.discount;
    }

    public final String getDiscountInfo() {
        return this.discountInfo;
    }

    public final PoiSpuEntryStruct getEntryStruct() {
        return this.entryStruct;
    }

    public final UrlModel getIconLightUrl() {
        return this.iconLightUrl;
    }

    public final PoiIconServiceType getIconServiceType() {
        return this.iconServiceType;
    }

    public final UrlModel getIconUrl() {
        return this.iconUrl;
    }

    public final PoiSpuTag getImageTag() {
        return this.imageTag;
    }

    public final List<UrlModel> getImageUrl() {
        return this.imageUrl;
    }

    public final String getMulApplicablePoiPageUrl() {
        return this.mulApplicablePoiPageUrl;
    }

    public final Long getOriginPrice() {
        return this.originPrice;
    }

    public final int getPoiCount() {
        return this.poiCount;
    }

    public final SimplePoiInfoStruct getPoiInfo() {
        return this.poiInfo;
    }

    public final PoiSpuJsonExtStruct getPoiSpuJsonExtStruct() {
        return this.poiSpuJsonExtStruct;
    }

    public final Long getPrice() {
        return this.price;
    }

    public final String getPriceSuffix() {
        return this.priceSuffix;
    }

    public final Integer getProductTypeFromCenter() {
        return this.productTypeFromCenter;
    }

    public final List<PoiSpuTag> getSaleTags() {
        return this.saleTags;
    }

    public final String getServiceTypeBury() {
        return this.serviceTypeBury;
    }

    public final String getSpecialSaleText() {
        return this.specialSaleText;
    }

    public final String getSpuId() {
        return this.spuId;
    }

    public final UrlModel getSpuImageUrl() {
        return this.spuImageUrl;
    }

    public final String getSpuName() {
        return this.spuName;
    }

    public final SpuStatInfoStruct getSpuStat() {
        return this.spuStat;
    }

    public final Integer getSpuType() {
        return this.spuType;
    }

    public final Integer getStatus() {
        return this.status;
    }

    public final long getValidTimeEnd() {
        return this.validTimeEnd;
    }

    public PoiSpuStruct() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1, 0L, 0, null, null, null, null, null, null, null, null, null);
    }

    public PoiSpuStruct(Parcel parcel) {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1, 0L, 0, null, null, null, null, null, null, null, null, null);
        this.spuId = parcel.readString();
        if (parcel.readByte() == 0) {
            this.status = null;
        } else {
            this.status = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readByte() == 0) {
            this.spuType = null;
        } else {
            this.spuType = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readByte() == 0) {
            this.customerSource = null;
        } else {
            this.customerSource = Integer.valueOf(parcel.readInt());
        }
        this.customerName = parcel.readString();
        this.customerInfo = (PoiSpuCustomerStruct) parcel.readParcelable(PoiSpuCustomerStruct.class.getClassLoader());
        this.spuName = parcel.readString();
        this.imageUrl = parcel.createTypedArrayList(UrlModel.CREATOR);
        this.serviceTypeBury = parcel.readString();
        this.saleTags = parcel.createTypedArrayList(PoiSpuTag.CREATOR);
        if (parcel.readByte() == 0) {
            this.price = null;
        } else {
            this.price = Long.valueOf(parcel.readLong());
        }
        if (parcel.readByte() == 0) {
            this.originPrice = null;
        } else {
            this.originPrice = Long.valueOf(parcel.readLong());
        }
        this.entryStruct = (PoiSpuEntryStruct) parcel.readParcelable(PoiSpuEntryStruct.class.getClassLoader());
        this.decisionInfoList = parcel.createTypedArrayList(DecisionInfo.CREATOR);
        this.imageTag = (PoiSpuTag) parcel.readParcelable(PoiSpuTag.class.getClassLoader());
        this.iconUrl = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.iconLightUrl = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.spuStat = (SpuStatInfoStruct) parcel.readParcelable(SpuStatInfoStruct.class.getClassLoader());
        this.poiInfo = (SimplePoiInfoStruct) parcel.readParcelable(SimplePoiInfoStruct.class.getClassLoader());
        this.poiCount = parcel.readInt();
        this.validTimeEnd = parcel.readLong();
        this.consumptionTimes = parcel.readInt();
        this.iconServiceType = (PoiIconServiceType) parcel.readParcelable(PoiIconServiceType.class.getClassLoader());
        this.priceSuffix = parcel.readString();
        if (parcel.readByte() == 0) {
            this.discount = null;
        } else {
            this.discount = Double.valueOf(parcel.readDouble());
        }
        this.discountInfo = parcel.readString();
        this.spuImageUrl = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.poiSpuJsonExtStruct = (PoiSpuJsonExtStruct) parcel.readParcelable(PoiSpuJsonExtStruct.class.getClassLoader());
        if (parcel.readByte() == 0) {
            this.productTypeFromCenter = null;
        } else {
            this.productTypeFromCenter = Integer.valueOf(parcel.readInt());
        }
        this.mulApplicablePoiPageUrl = parcel.readString();
        this.specialSaleText = parcel.readString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PoiSpuStruct(String str, Integer num, Integer num2, Integer num3, String str2, PoiSpuCustomerStruct poiSpuCustomerStruct, String str3, List<? extends UrlModel> list, String str4, List<PoiSpuTag> list2, Long l, Long l2, PoiSpuEntryStruct poiSpuEntryStruct, List<DecisionInfo> list3, PoiSpuTag poiSpuTag, UrlModel urlModel, UrlModel urlModel2, SpuStatInfoStruct spuStatInfoStruct, SimplePoiInfoStruct simplePoiInfoStruct, int i, long j, int i2, PoiIconServiceType poiIconServiceType, String str5, Double d, String str6, UrlModel urlModel3, PoiSpuJsonExtStruct poiSpuJsonExtStruct, Integer num4, String str7, String str8) {
        this.spuId = str;
        this.status = num;
        this.spuType = num2;
        this.customerSource = num3;
        this.customerName = str2;
        this.customerInfo = poiSpuCustomerStruct;
        this.spuName = str3;
        this.imageUrl = list;
        this.serviceTypeBury = str4;
        this.saleTags = list2;
        this.price = l;
        this.originPrice = l2;
        this.entryStruct = poiSpuEntryStruct;
        this.decisionInfoList = list3;
        this.imageTag = poiSpuTag;
        this.iconUrl = urlModel;
        this.iconLightUrl = urlModel2;
        this.spuStat = spuStatInfoStruct;
        this.poiInfo = simplePoiInfoStruct;
        this.poiCount = i;
        this.validTimeEnd = j;
        this.consumptionTimes = i2;
        this.iconServiceType = poiIconServiceType;
        this.priceSuffix = str5;
        this.discount = d;
        this.discountInfo = str6;
        this.spuImageUrl = urlModel3;
        this.poiSpuJsonExtStruct = poiSpuJsonExtStruct;
        this.productTypeFromCenter = num4;
        this.mulApplicablePoiPageUrl = str7;
        this.specialSaleText = str8;
    }
}
