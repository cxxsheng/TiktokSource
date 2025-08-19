package com.ss.android.ugc.aweme.trade.goods.entity;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class ImExtraParams implements Serializable {

    @SerializedName("groupbuy_cover_urls")
    public List<GroupbuyCoverUrl> coverUrls;

    @SerializedName("groupbuy_discount_price")
    public String discountPrice;

    @SerializedName("groupbuy_goods_name")
    public String goodsName;

    @SerializedName("groupbuy_price")
    public String goodsPrice;

    @SerializedName("groupbuy_type")
    public String goodsType;

    @SerializedName("share_source")
    public Integer shareSource;

    @SerializedName("groupbuy_track_params")
    public ImExtraTrackParams trackParams;

    public final ImExtraParams copy(String str, String str2, String str3, String str4, List<GroupbuyCoverUrl> list, ImExtraTrackParams imExtraTrackParams, Integer num) {
        return new ImExtraParams(str, str2, str3, str4, list, imExtraTrackParams, num);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ImExtraParams)) {
            return false;
        }
        ImExtraParams imExtraParams = (ImExtraParams) obj;
        return Intrinsics.areEqual(this.goodsName, imExtraParams.goodsName) && Intrinsics.areEqual(this.goodsType, imExtraParams.goodsType) && Intrinsics.areEqual(this.goodsPrice, imExtraParams.goodsPrice) && Intrinsics.areEqual(this.discountPrice, imExtraParams.discountPrice) && Intrinsics.areEqual(this.coverUrls, imExtraParams.coverUrls) && Intrinsics.areEqual(this.trackParams, imExtraParams.trackParams) && Intrinsics.areEqual(this.shareSource, imExtraParams.shareSource);
    }

    public int hashCode() {
        String str = this.goodsName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.goodsType;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.goodsPrice;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.discountPrice;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        List<GroupbuyCoverUrl> list = this.coverUrls;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        ImExtraTrackParams imExtraTrackParams = this.trackParams;
        int iHashCode6 = (iHashCode5 + (imExtraTrackParams == null ? 0 : imExtraTrackParams.hashCode())) * 31;
        Integer num = this.shareSource;
        return iHashCode6 + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImExtraParams(goodsName=");
        sb.append(this.goodsName);
        sb.append(", goodsType=");
        sb.append(this.goodsType);
        sb.append(", goodsPrice=");
        sb.append(this.goodsPrice);
        sb.append(", discountPrice=");
        sb.append(this.discountPrice);
        sb.append(", coverUrls=");
        sb.append(this.coverUrls);
        sb.append(", trackParams=");
        sb.append(this.trackParams);
        sb.append(", shareSource=");
        sb.append(this.shareSource);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<GroupbuyCoverUrl> getCoverUrls() {
        return this.coverUrls;
    }

    public final String getDiscountPrice() {
        return this.discountPrice;
    }

    public final String getGoodsName() {
        return this.goodsName;
    }

    public final String getGoodsPrice() {
        return this.goodsPrice;
    }

    public final String getGoodsType() {
        return this.goodsType;
    }

    public final Integer getShareSource() {
        return this.shareSource;
    }

    public final ImExtraTrackParams getTrackParams() {
        return this.trackParams;
    }

    public ImExtraParams() {
        this(null, null, null, null, null, null, null);
    }

    public final void setCoverUrls(List<GroupbuyCoverUrl> list) {
        this.coverUrls = list;
    }

    public final void setDiscountPrice(String str) {
        this.discountPrice = str;
    }

    public final void setGoodsName(String str) {
        this.goodsName = str;
    }

    public final void setGoodsPrice(String str) {
        this.goodsPrice = str;
    }

    public final void setGoodsType(String str) {
        this.goodsType = str;
    }

    public final void setShareSource(Integer num) {
        this.shareSource = num;
    }

    public final void setTrackParams(ImExtraTrackParams imExtraTrackParams) {
        this.trackParams = imExtraTrackParams;
    }

    public ImExtraParams(String str, String str2, String str3, String str4, List<GroupbuyCoverUrl> list, ImExtraTrackParams imExtraTrackParams, Integer num) {
        this.goodsName = str;
        this.goodsType = str2;
        this.goodsPrice = str3;
        this.discountPrice = str4;
        this.coverUrls = list;
        this.trackParams = imExtraTrackParams;
        this.shareSource = num;
    }
}
