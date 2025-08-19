package com.bytedance.locallife.model.poi.resp;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class PoiSpuStruct implements Serializable {

    @SerializedName("consumption_times")
    public final int consumptionTimes;

    @SerializedName("customer_name")
    public final String customerName;

    @SerializedName("customer_source")
    public final Integer customerSource;

    @SerializedName("discount")
    public final Double discount;

    @SerializedName("discount_info")
    public final String discountInfo;

    @SerializedName("icon_service_type")
    public final PoiIconServiceType iconServiceType;

    @SerializedName("image_tag")
    public final PoiSpuTag imageTag;

    @SerializedName("mul_applicable_poi_page_url")
    public final String mulApplicablePoiPageUrl;

    @SerializedName("origin_price")
    public final Long originPrice;

    @SerializedName("poi_count")
    public final int poiCount;

    @SerializedName("poi_info")
    public final SimplePoiInfoStruct poiInfo;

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

    @SerializedName("spu_name")
    public final String spuName;

    @SerializedName("spu_stat")
    public final SpuStatInfoStruct spuStat;

    @SerializedName("spu_type")
    public final Integer spuType;

    @SerializedName("status")
    public final Integer status;

    @SerializedName("track_params")
    public final HashMap<String, Object> trackParams;

    @SerializedName("valid_time_end")
    public final long validTimeEnd;

    public final PoiSpuStruct copy(String str, Integer num, Integer num2, Integer num3, String str2, String str3, String str4, List<PoiSpuTag> list, Long l, Long l2, PoiSpuTag poiSpuTag, SpuStatInfoStruct spuStatInfoStruct, SimplePoiInfoStruct simplePoiInfoStruct, int i, long j, int i2, PoiIconServiceType poiIconServiceType, String str5, Double d, String str6, Integer num4, String str7, String str8, HashMap<String, Object> map) {
        return new PoiSpuStruct(str, num, num2, num3, str2, str3, str4, list, l, l2, poiSpuTag, spuStatInfoStruct, simplePoiInfoStruct, i, j, i2, poiIconServiceType, str5, d, str6, num4, str7, str8, map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoiSpuStruct)) {
            return false;
        }
        PoiSpuStruct poiSpuStruct = (PoiSpuStruct) obj;
        return Intrinsics.areEqual(this.spuId, poiSpuStruct.spuId) && Intrinsics.areEqual(this.status, poiSpuStruct.status) && Intrinsics.areEqual(this.spuType, poiSpuStruct.spuType) && Intrinsics.areEqual(this.customerSource, poiSpuStruct.customerSource) && Intrinsics.areEqual(this.customerName, poiSpuStruct.customerName) && Intrinsics.areEqual(this.spuName, poiSpuStruct.spuName) && Intrinsics.areEqual(this.serviceTypeBury, poiSpuStruct.serviceTypeBury) && Intrinsics.areEqual(this.saleTags, poiSpuStruct.saleTags) && Intrinsics.areEqual(this.price, poiSpuStruct.price) && Intrinsics.areEqual(this.originPrice, poiSpuStruct.originPrice) && Intrinsics.areEqual(this.imageTag, poiSpuStruct.imageTag) && Intrinsics.areEqual(this.spuStat, poiSpuStruct.spuStat) && Intrinsics.areEqual(this.poiInfo, poiSpuStruct.poiInfo) && this.poiCount == poiSpuStruct.poiCount && this.validTimeEnd == poiSpuStruct.validTimeEnd && this.consumptionTimes == poiSpuStruct.consumptionTimes && Intrinsics.areEqual(this.iconServiceType, poiSpuStruct.iconServiceType) && Intrinsics.areEqual(this.priceSuffix, poiSpuStruct.priceSuffix) && Intrinsics.areEqual((Object) this.discount, (Object) poiSpuStruct.discount) && Intrinsics.areEqual(this.discountInfo, poiSpuStruct.discountInfo) && Intrinsics.areEqual(this.productTypeFromCenter, poiSpuStruct.productTypeFromCenter) && Intrinsics.areEqual(this.mulApplicablePoiPageUrl, poiSpuStruct.mulApplicablePoiPageUrl) && Intrinsics.areEqual(this.specialSaleText, poiSpuStruct.specialSaleText) && Intrinsics.areEqual(this.trackParams, poiSpuStruct.trackParams);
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
        String str3 = this.spuName;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.serviceTypeBury;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        List<PoiSpuTag> list = this.saleTags;
        int iHashCode8 = (iHashCode7 + (list == null ? 0 : list.hashCode())) * 31;
        Long l = this.price;
        int iHashCode9 = (iHashCode8 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.originPrice;
        int iHashCode10 = (iHashCode9 + (l2 == null ? 0 : l2.hashCode())) * 31;
        PoiSpuTag poiSpuTag = this.imageTag;
        int iHashCode11 = (iHashCode10 + (poiSpuTag == null ? 0 : poiSpuTag.hashCode())) * 31;
        SpuStatInfoStruct spuStatInfoStruct = this.spuStat;
        int iHashCode12 = (iHashCode11 + (spuStatInfoStruct == null ? 0 : spuStatInfoStruct.hashCode())) * 31;
        SimplePoiInfoStruct simplePoiInfoStruct = this.poiInfo;
        int iHashCode13 = (((iHashCode12 + (simplePoiInfoStruct == null ? 0 : simplePoiInfoStruct.hashCode())) * 31) + this.poiCount) * 31;
        long j = this.validTimeEnd;
        int i = (((iHashCode13 + ((int) (j ^ (j >>> 32)))) * 31) + this.consumptionTimes) * 31;
        PoiIconServiceType poiIconServiceType = this.iconServiceType;
        int iHashCode14 = (i + (poiIconServiceType == null ? 0 : poiIconServiceType.hashCode())) * 31;
        String str5 = this.priceSuffix;
        int iHashCode15 = (iHashCode14 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Double d = this.discount;
        int iHashCode16 = (iHashCode15 + (d == null ? 0 : d.hashCode())) * 31;
        String str6 = this.discountInfo;
        int iHashCode17 = (iHashCode16 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Integer num4 = this.productTypeFromCenter;
        int iHashCode18 = (iHashCode17 + (num4 == null ? 0 : num4.hashCode())) * 31;
        String str7 = this.mulApplicablePoiPageUrl;
        int iHashCode19 = (iHashCode18 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.specialSaleText;
        int iHashCode20 = (iHashCode19 + (str8 == null ? 0 : str8.hashCode())) * 31;
        HashMap<String, Object> map = this.trackParams;
        return iHashCode20 + (map != null ? map.hashCode() : 0);
    }

    public String toString() {
        return "PoiSpuStruct(spuId=" + this.spuId + ", status=" + this.status + ", spuType=" + this.spuType + ", customerSource=" + this.customerSource + ", customerName=" + this.customerName + ", spuName=" + this.spuName + ", serviceTypeBury=" + this.serviceTypeBury + ", saleTags=" + this.saleTags + ", price=" + this.price + ", originPrice=" + this.originPrice + ", imageTag=" + this.imageTag + ", spuStat=" + this.spuStat + ", poiInfo=" + this.poiInfo + ", poiCount=" + this.poiCount + ", validTimeEnd=" + this.validTimeEnd + ", consumptionTimes=" + this.consumptionTimes + ", iconServiceType=" + this.iconServiceType + ", priceSuffix=" + this.priceSuffix + ", discount=" + this.discount + ", discountInfo=" + this.discountInfo + ", productTypeFromCenter=" + this.productTypeFromCenter + ", mulApplicablePoiPageUrl=" + this.mulApplicablePoiPageUrl + ", specialSaleText=" + this.specialSaleText + ", trackParams=" + this.trackParams + ')';
    }

    public final int getConsumptionTimes() {
        return this.consumptionTimes;
    }

    public final String getCustomerName() {
        return this.customerName;
    }

    public final Integer getCustomerSource() {
        return this.customerSource;
    }

    public final Double getDiscount() {
        return this.discount;
    }

    public final String getDiscountInfo() {
        return this.discountInfo;
    }

    public final PoiIconServiceType getIconServiceType() {
        return this.iconServiceType;
    }

    public final PoiSpuTag getImageTag() {
        return this.imageTag;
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

    public final HashMap<String, Object> getTrackParams() {
        return this.trackParams;
    }

    public final long getValidTimeEnd() {
        return this.validTimeEnd;
    }

    public PoiSpuStruct() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, 1, 0L, 0, null, null, null, null, null, null, null, null);
    }

    public PoiSpuStruct(String str, Integer num, Integer num2, Integer num3, String str2, String str3, String str4, List<PoiSpuTag> list, Long l, Long l2, PoiSpuTag poiSpuTag, SpuStatInfoStruct spuStatInfoStruct, SimplePoiInfoStruct simplePoiInfoStruct, int i, long j, int i2, PoiIconServiceType poiIconServiceType, String str5, Double d, String str6, Integer num4, String str7, String str8, HashMap<String, Object> map) {
        this.spuId = str;
        this.status = num;
        this.spuType = num2;
        this.customerSource = num3;
        this.customerName = str2;
        this.spuName = str3;
        this.serviceTypeBury = str4;
        this.saleTags = list;
        this.price = l;
        this.originPrice = l2;
        this.imageTag = poiSpuTag;
        this.spuStat = spuStatInfoStruct;
        this.poiInfo = simplePoiInfoStruct;
        this.poiCount = i;
        this.validTimeEnd = j;
        this.consumptionTimes = i2;
        this.iconServiceType = poiIconServiceType;
        this.priceSuffix = str5;
        this.discount = d;
        this.discountInfo = str6;
        this.productTypeFromCenter = num4;
        this.mulApplicablePoiPageUrl = str7;
        this.specialSaleText = str8;
        this.trackParams = map;
    }
}
