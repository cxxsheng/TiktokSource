package com.bytedance.android.shopping.anchorv4.voavhs.baseinfo;

import com.bytedance.android.shopping.anchorv4.bottom.CollectMeta;
import com.bytedance.android.shopping.anchorv4.bottom.LikeMeta;
import com.bytedance.android.shopping.anchorv4.bottom.SkuMeta;
import com.bytedance.android.shopping.anchorv4.dto.adapter.JsonToStringAdapter;
import com.bytedance.android.shopping.anchorv4.nav.ShareMeta;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class AnchorV4BaseInfoBusinessMeta implements Serializable {

    @SerializedName("aboard_info")
    @JsonAdapter(JsonToStringAdapter.class)
    public final String aboardInfo;

    @SerializedName("banner_meta_list")
    public final List<AnchorV4BannerMeta> bannerMetaList;

    @SerializedName("collect")
    public final CollectMeta collect;

    @SerializedName("is_preselected")
    public final Boolean isPreselected;

    @SerializedName("like")
    public final LikeMeta like;

    @SerializedName("rank_url")
    public final String rankUrl;

    @SerializedName("share")
    public final ShareMeta share;

    @SerializedName("sku_meta")
    public final SkuMeta skuMeta;

    @SerializedName("tax_desc")
    @JsonAdapter(JsonToStringAdapter.class)
    public final String taxDesc;

    @SerializedName("term_count")
    public final Integer termCount;

    @SerializedName("window_url")
    public final String windowUrl;

    public final AnchorV4BaseInfoBusinessMeta copy(List<AnchorV4BannerMeta> list, String str, String str2, String str3, SkuMeta skuMeta, Boolean bool, Integer num, LikeMeta likeMeta, CollectMeta collectMeta, ShareMeta shareMeta, String str4) {
        return new AnchorV4BaseInfoBusinessMeta(list, str, str2, str3, skuMeta, bool, num, likeMeta, collectMeta, shareMeta, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnchorV4BaseInfoBusinessMeta)) {
            return false;
        }
        AnchorV4BaseInfoBusinessMeta anchorV4BaseInfoBusinessMeta = (AnchorV4BaseInfoBusinessMeta) obj;
        return Intrinsics.areEqual(this.bannerMetaList, anchorV4BaseInfoBusinessMeta.bannerMetaList) && Intrinsics.areEqual(this.rankUrl, anchorV4BaseInfoBusinessMeta.rankUrl) && Intrinsics.areEqual(this.aboardInfo, anchorV4BaseInfoBusinessMeta.aboardInfo) && Intrinsics.areEqual(this.taxDesc, anchorV4BaseInfoBusinessMeta.taxDesc) && Intrinsics.areEqual(this.skuMeta, anchorV4BaseInfoBusinessMeta.skuMeta) && Intrinsics.areEqual(this.isPreselected, anchorV4BaseInfoBusinessMeta.isPreselected) && Intrinsics.areEqual(this.termCount, anchorV4BaseInfoBusinessMeta.termCount) && Intrinsics.areEqual(this.like, anchorV4BaseInfoBusinessMeta.like) && Intrinsics.areEqual(this.collect, anchorV4BaseInfoBusinessMeta.collect) && Intrinsics.areEqual(this.share, anchorV4BaseInfoBusinessMeta.share) && Intrinsics.areEqual(this.windowUrl, anchorV4BaseInfoBusinessMeta.windowUrl);
    }

    public int hashCode() {
        List<AnchorV4BannerMeta> list = this.bannerMetaList;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.rankUrl;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.aboardInfo;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.taxDesc;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        SkuMeta skuMeta = this.skuMeta;
        int iHashCode5 = (iHashCode4 + (skuMeta == null ? 0 : skuMeta.hashCode())) * 31;
        Boolean bool = this.isPreselected;
        int iHashCode6 = (iHashCode5 + (bool == null ? 0 : bool.hashCode())) * 31;
        Integer num = this.termCount;
        int iHashCode7 = (iHashCode6 + (num == null ? 0 : num.hashCode())) * 31;
        LikeMeta likeMeta = this.like;
        int iHashCode8 = (iHashCode7 + (likeMeta == null ? 0 : likeMeta.hashCode())) * 31;
        CollectMeta collectMeta = this.collect;
        int iHashCode9 = (iHashCode8 + (collectMeta == null ? 0 : collectMeta.hashCode())) * 31;
        ShareMeta shareMeta = this.share;
        int iHashCode10 = (iHashCode9 + (shareMeta == null ? 0 : shareMeta.hashCode())) * 31;
        String str4 = this.windowUrl;
        return iHashCode10 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        return "AnchorV4BaseInfoBusinessMeta(bannerMetaList=" + this.bannerMetaList + ", rankUrl=" + this.rankUrl + ", aboardInfo=" + this.aboardInfo + ", taxDesc=" + this.taxDesc + ", skuMeta=" + this.skuMeta + ", isPreselected=" + this.isPreselected + ", termCount=" + this.termCount + ", like=" + this.like + ", collect=" + this.collect + ", share=" + this.share + ", windowUrl=" + this.windowUrl + ')';
    }

    public final String getAboardInfo() {
        return this.aboardInfo;
    }

    public final List<AnchorV4BannerMeta> getBannerMetaList() {
        return this.bannerMetaList;
    }

    public final CollectMeta getCollect() {
        return this.collect;
    }

    public final LikeMeta getLike() {
        return this.like;
    }

    public final String getRankUrl() {
        return this.rankUrl;
    }

    public final ShareMeta getShare() {
        return this.share;
    }

    public final SkuMeta getSkuMeta() {
        return this.skuMeta;
    }

    public final String getTaxDesc() {
        return this.taxDesc;
    }

    public final Integer getTermCount() {
        return this.termCount;
    }

    public final String getWindowUrl() {
        return this.windowUrl;
    }

    public final Boolean isPreselected() {
        return this.isPreselected;
    }

    public AnchorV4BaseInfoBusinessMeta() {
        this(null, null, null, null, null, null, null, null, null, null, null);
    }

    public AnchorV4BaseInfoBusinessMeta(List<AnchorV4BannerMeta> list, String str, String str2, String str3, SkuMeta skuMeta, Boolean bool, Integer num, LikeMeta likeMeta, CollectMeta collectMeta, ShareMeta shareMeta, String str4) {
        this.bannerMetaList = list;
        this.rankUrl = str;
        this.aboardInfo = str2;
        this.taxDesc = str3;
        this.skuMeta = skuMeta;
        this.isPreselected = bool;
        this.termCount = num;
        this.like = likeMeta;
        this.collect = collectMeta;
        this.share = shareMeta;
        this.windowUrl = str4;
    }
}
