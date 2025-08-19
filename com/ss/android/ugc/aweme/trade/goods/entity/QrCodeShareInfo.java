package com.ss.android.ugc.aweme.trade.goods.entity;

import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.utils.JsonToStringAdapter;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class QrCodeShareInfo implements Serializable {

    @SerializedName("brand_count")
    public final Integer brandCount;

    @SerializedName("brand_info")
    public final BrandInfo brandInfo;

    @SerializedName("consumption_times")
    public final Integer consumptionTimes;

    @SerializedName("cover")
    public final List<GroupbuyCoverUrl> covers;

    @SerializedName("discount")
    public final Float discount;

    @SerializedName("origin_price_yuan")
    public final Float originPrice;

    @SerializedName("poi_count")
    public final Integer poiCount;

    @SerializedName("poi_info")
    public final PoiInfo poiInfo;

    @SerializedName("sku_post_coupon_price_yuan")
    public final Float price;

    @SerializedName("product_type")
    public final Integer productType;

    @SerializedName("share_business_ext")
    @JsonAdapter(JsonToStringAdapter.class)
    public final String shareBusinessExt;

    @SerializedName("price_marketing_text")
    public final String specialSaleText;

    @SerializedName("product_id")
    public final String spuId;

    @SerializedName("product_name")
    public final String spuName;

    public final QrCodeShareInfo copy(String str, String str2, Float f, Float f2, Integer num, String str3, Integer num2, Float f3, List<GroupbuyCoverUrl> list, PoiInfo poiInfo, Integer num3, Integer num4, BrandInfo brandInfo, String str4) {
        return new QrCodeShareInfo(str, str2, f, f2, num, str3, num2, f3, list, poiInfo, num3, num4, brandInfo, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof QrCodeShareInfo)) {
            return false;
        }
        QrCodeShareInfo qrCodeShareInfo = (QrCodeShareInfo) obj;
        return Intrinsics.areEqual(this.spuId, qrCodeShareInfo.spuId) && Intrinsics.areEqual(this.spuName, qrCodeShareInfo.spuName) && Intrinsics.areEqual((Object) this.price, (Object) qrCodeShareInfo.price) && Intrinsics.areEqual((Object) this.originPrice, (Object) qrCodeShareInfo.originPrice) && Intrinsics.areEqual(this.productType, qrCodeShareInfo.productType) && Intrinsics.areEqual(this.specialSaleText, qrCodeShareInfo.specialSaleText) && Intrinsics.areEqual(this.consumptionTimes, qrCodeShareInfo.consumptionTimes) && Intrinsics.areEqual((Object) this.discount, (Object) qrCodeShareInfo.discount) && Intrinsics.areEqual(this.covers, qrCodeShareInfo.covers) && Intrinsics.areEqual(this.poiInfo, qrCodeShareInfo.poiInfo) && Intrinsics.areEqual(this.poiCount, qrCodeShareInfo.poiCount) && Intrinsics.areEqual(this.brandCount, qrCodeShareInfo.brandCount) && Intrinsics.areEqual(this.brandInfo, qrCodeShareInfo.brandInfo) && Intrinsics.areEqual(this.shareBusinessExt, qrCodeShareInfo.shareBusinessExt);
    }

    public int hashCode() {
        String str = this.spuId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.spuName;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Float f = this.price;
        int iHashCode3 = (iHashCode2 + (f == null ? 0 : f.hashCode())) * 31;
        Float f2 = this.originPrice;
        int iHashCode4 = (iHashCode3 + (f2 == null ? 0 : f2.hashCode())) * 31;
        Integer num = this.productType;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        String str3 = this.specialSaleText;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num2 = this.consumptionTimes;
        int iHashCode7 = (iHashCode6 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Float f3 = this.discount;
        int iHashCode8 = (iHashCode7 + (f3 == null ? 0 : f3.hashCode())) * 31;
        List<GroupbuyCoverUrl> list = this.covers;
        int iHashCode9 = (iHashCode8 + (list == null ? 0 : list.hashCode())) * 31;
        PoiInfo poiInfo = this.poiInfo;
        int iHashCode10 = (iHashCode9 + (poiInfo == null ? 0 : poiInfo.hashCode())) * 31;
        Integer num3 = this.poiCount;
        int iHashCode11 = (iHashCode10 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.brandCount;
        int iHashCode12 = (iHashCode11 + (num4 == null ? 0 : num4.hashCode())) * 31;
        BrandInfo brandInfo = this.brandInfo;
        int iHashCode13 = (iHashCode12 + (brandInfo == null ? 0 : brandInfo.hashCode())) * 31;
        String str4 = this.shareBusinessExt;
        return iHashCode13 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        return "QrCodeShareInfo(spuId=" + this.spuId + ", spuName=" + this.spuName + ", price=" + this.price + ", originPrice=" + this.originPrice + ", productType=" + this.productType + ", specialSaleText=" + this.specialSaleText + ", consumptionTimes=" + this.consumptionTimes + ", discount=" + this.discount + ", covers=" + this.covers + ", poiInfo=" + this.poiInfo + ", poiCount=" + this.poiCount + ", brandCount=" + this.brandCount + ", brandInfo=" + this.brandInfo + ", shareBusinessExt=" + this.shareBusinessExt + ')';
    }

    public final Integer getBrandCount() {
        return this.brandCount;
    }

    public final BrandInfo getBrandInfo() {
        return this.brandInfo;
    }

    public final Integer getConsumptionTimes() {
        return this.consumptionTimes;
    }

    public final List<GroupbuyCoverUrl> getCovers() {
        return this.covers;
    }

    public final Float getDiscount() {
        return this.discount;
    }

    public final Float getOriginPrice() {
        return this.originPrice;
    }

    public final Integer getPoiCount() {
        return this.poiCount;
    }

    public final PoiInfo getPoiInfo() {
        return this.poiInfo;
    }

    public final Float getPrice() {
        return this.price;
    }

    public final Integer getProductType() {
        return this.productType;
    }

    public final String getShareBusinessExt() {
        return this.shareBusinessExt;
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

    public QrCodeShareInfo() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public QrCodeShareInfo(String str, String str2, Float f, Float f2, Integer num, String str3, Integer num2, Float f3, List<GroupbuyCoverUrl> list, PoiInfo poiInfo, Integer num3, Integer num4, BrandInfo brandInfo, String str4) {
        this.spuId = str;
        this.spuName = str2;
        this.price = f;
        this.originPrice = f2;
        this.productType = num;
        this.specialSaleText = str3;
        this.consumptionTimes = num2;
        this.discount = f3;
        this.covers = list;
        this.poiInfo = poiInfo;
        this.poiCount = num3;
        this.brandCount = num4;
        this.brandInfo = brandInfo;
        this.shareBusinessExt = str4;
    }
}
