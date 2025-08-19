package com.bytedance.ies.ugc.aweme.classroom.bean;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class Goods implements Serializable {

    @SerializedName("biz_type")
    public final Integer bizType;

    @SerializedName("default_sku_id")
    public final long defaultSkuId;

    @SerializedName("default_sku_id_str")
    public final String defaultSkuIdStr;

    @SerializedName("ecom_product_detail_schema")
    public final String ecomProductDetailSchema;

    @SerializedName("goods_id")
    public final long goodsId;

    @SerializedName("goods_id_str")
    public final String goodsIdStr;

    @SerializedName("labels")
    public final List<Label> labels;

    @SerializedName("product_id")
    public final long productId;

    @SerializedName("product_id_str")
    public final String productIdStr;

    @SerializedName("purchase_info")
    public final GoodsPurchaseInfo purchaseInfo;

    @SerializedName("sku_info_list")
    public final List<SkuInfo> skuInfoList;

    @SerializedName("square_cover")
    public final List<ImageInfo> squareCover;

    @SerializedName("student_number")
    public final long studentNumber;

    @SerializedName("goods_title")
    public final String title;

    @SerializedName("version")
    public final long version;

    public final Goods copy(long j, String str, long j2, String str2, long j3, String str3, List<ImageInfo> list, long j4, GoodsPurchaseInfo goodsPurchaseInfo, List<Label> list2, String str4, long j5, String str5, List<SkuInfo> list3, Integer num) {
        return new Goods(j, str, j2, str2, j3, str3, list, j4, goodsPurchaseInfo, list2, str4, j5, str5, list3, num);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Goods)) {
            return false;
        }
        Goods goods = (Goods) obj;
        return this.goodsId == goods.goodsId && Intrinsics.areEqual(this.goodsIdStr, goods.goodsIdStr) && this.productId == goods.productId && Intrinsics.areEqual(this.productIdStr, goods.productIdStr) && this.version == goods.version && Intrinsics.areEqual(this.title, goods.title) && Intrinsics.areEqual(this.squareCover, goods.squareCover) && this.studentNumber == goods.studentNumber && Intrinsics.areEqual(this.purchaseInfo, goods.purchaseInfo) && Intrinsics.areEqual(this.labels, goods.labels) && Intrinsics.areEqual(this.ecomProductDetailSchema, goods.ecomProductDetailSchema) && this.defaultSkuId == goods.defaultSkuId && Intrinsics.areEqual(this.defaultSkuIdStr, goods.defaultSkuIdStr) && Intrinsics.areEqual(this.skuInfoList, goods.skuInfoList) && Intrinsics.areEqual(this.bizType, goods.bizType);
    }

    public int hashCode() {
        long j = this.goodsId;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        String str = this.goodsIdStr;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j2 = this.productId;
        int i2 = (((i + iHashCode) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        String str2 = this.productIdStr;
        int iHashCode2 = str2 == null ? 0 : str2.hashCode();
        long j3 = this.version;
        int i3 = (((i2 + iHashCode2) * 31) + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        String str3 = this.title;
        int iHashCode3 = (i3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<ImageInfo> list = this.squareCover;
        int iHashCode4 = list == null ? 0 : list.hashCode();
        long j4 = this.studentNumber;
        int i4 = (((iHashCode3 + iHashCode4) * 31) + ((int) (j4 ^ (j4 >>> 32)))) * 31;
        GoodsPurchaseInfo goodsPurchaseInfo = this.purchaseInfo;
        int iHashCode5 = (i4 + (goodsPurchaseInfo == null ? 0 : goodsPurchaseInfo.hashCode())) * 31;
        List<Label> list2 = this.labels;
        int iHashCode6 = (iHashCode5 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str4 = this.ecomProductDetailSchema;
        int iHashCode7 = str4 == null ? 0 : str4.hashCode();
        long j5 = this.defaultSkuId;
        int i5 = (((iHashCode6 + iHashCode7) * 31) + ((int) ((j5 >>> 32) ^ j5))) * 31;
        String str5 = this.defaultSkuIdStr;
        int iHashCode8 = (i5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        List<SkuInfo> list3 = this.skuInfoList;
        int iHashCode9 = (iHashCode8 + (list3 == null ? 0 : list3.hashCode())) * 31;
        Integer num = this.bizType;
        return iHashCode9 + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        return "Goods(goodsId=" + this.goodsId + ", goodsIdStr=" + this.goodsIdStr + ", productId=" + this.productId + ", productIdStr=" + this.productIdStr + ", version=" + this.version + ", title=" + this.title + ", squareCover=" + this.squareCover + ", studentNumber=" + this.studentNumber + ", purchaseInfo=" + this.purchaseInfo + ", labels=" + this.labels + ", ecomProductDetailSchema=" + this.ecomProductDetailSchema + ", defaultSkuId=" + this.defaultSkuId + ", defaultSkuIdStr=" + this.defaultSkuIdStr + ", skuInfoList=" + this.skuInfoList + ", bizType=" + this.bizType + ')';
    }

    public final Integer getBizType() {
        return this.bizType;
    }

    public final long getDefaultSkuId() {
        return this.defaultSkuId;
    }

    public final String getDefaultSkuIdStr() {
        return this.defaultSkuIdStr;
    }

    public final String getEcomProductDetailSchema() {
        return this.ecomProductDetailSchema;
    }

    public final long getGoodsId() {
        return this.goodsId;
    }

    public final String getGoodsIdStr() {
        return this.goodsIdStr;
    }

    public final List<Label> getLabels() {
        return this.labels;
    }

    public final long getProductId() {
        return this.productId;
    }

    public final String getProductIdStr() {
        return this.productIdStr;
    }

    public final GoodsPurchaseInfo getPurchaseInfo() {
        return this.purchaseInfo;
    }

    public final List<SkuInfo> getSkuInfoList() {
        return this.skuInfoList;
    }

    public final List<ImageInfo> getSquareCover() {
        return this.squareCover;
    }

    public final long getStudentNumber() {
        return this.studentNumber;
    }

    public final String getTitle() {
        return this.title;
    }

    public final long getVersion() {
        return this.version;
    }

    public Goods() {
        this(0L, null, 0L, null, 0L, null, null, 0L, null, null, null, 0L, "0", null, 0);
    }

    public Goods(long j, String str, long j2, String str2, long j3, String str3, List<ImageInfo> list, long j4, GoodsPurchaseInfo goodsPurchaseInfo, List<Label> list2, String str4, long j5, String str5, List<SkuInfo> list3, Integer num) {
        this.goodsId = j;
        this.goodsIdStr = str;
        this.productId = j2;
        this.productIdStr = str2;
        this.version = j3;
        this.title = str3;
        this.squareCover = list;
        this.studentNumber = j4;
        this.purchaseInfo = goodsPurchaseInfo;
        this.labels = list2;
        this.ecomProductDetailSchema = str4;
        this.defaultSkuId = j5;
        this.defaultSkuIdStr = str5;
        this.skuInfoList = list3;
        this.bizType = num;
    }
}
