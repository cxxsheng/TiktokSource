package com.ss.android.ugc.aweme.poi.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class PoiTradeGoodsLifeComment implements Serializable {

    @SerializedName("btm_stand_data")
    public final String btmStandData;

    @SerializedName("life_extra")
    public final LifeExtra lifeExtra;

    @SerializedName("log_extra")
    public final String logExtra;

    @SerializedName("mp_app_id")
    public final String microAppId;

    @SerializedName("minor_extend_actions")
    public final List<Integer> minorExtendActions;

    @SerializedName("minor_extend_time")
    public final long minorExtendTime;

    @SerializedName("minor_tags")
    public final List<PoiAnchorContentStruct> minorTags;

    @SerializedName("poi_combo_url")
    public final String poiComboUrl;

    @SerializedName("spu_id")
    public final String spuId;

    @SerializedName("anchor_suffix")
    public final PoiTradeGoodsLifeCommentAnchorSuffix tradeGoodsCommentAnchorSuffix;

    @SerializedName("comment_anchor")
    public final PoiTradeGoodsCommentAnchorTags tradeGoodsCommentAnchorTags;

    public final PoiTradeGoodsLifeComment copy(String str, String str2, PoiTradeGoodsCommentAnchorTags poiTradeGoodsCommentAnchorTags, PoiTradeGoodsLifeCommentAnchorSuffix poiTradeGoodsLifeCommentAnchorSuffix, List<PoiAnchorContentStruct> list, long j, List<Integer> list2, String str3, LifeExtra lifeExtra, String str4, String str5) {
        return new PoiTradeGoodsLifeComment(str, str2, poiTradeGoodsCommentAnchorTags, poiTradeGoodsLifeCommentAnchorSuffix, list, j, list2, str3, lifeExtra, str4, str5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoiTradeGoodsLifeComment)) {
            return false;
        }
        PoiTradeGoodsLifeComment poiTradeGoodsLifeComment = (PoiTradeGoodsLifeComment) obj;
        return Intrinsics.areEqual(this.spuId, poiTradeGoodsLifeComment.spuId) && Intrinsics.areEqual(this.microAppId, poiTradeGoodsLifeComment.microAppId) && Intrinsics.areEqual(this.tradeGoodsCommentAnchorTags, poiTradeGoodsLifeComment.tradeGoodsCommentAnchorTags) && Intrinsics.areEqual(this.tradeGoodsCommentAnchorSuffix, poiTradeGoodsLifeComment.tradeGoodsCommentAnchorSuffix) && Intrinsics.areEqual(this.minorTags, poiTradeGoodsLifeComment.minorTags) && this.minorExtendTime == poiTradeGoodsLifeComment.minorExtendTime && Intrinsics.areEqual(this.minorExtendActions, poiTradeGoodsLifeComment.minorExtendActions) && Intrinsics.areEqual(this.logExtra, poiTradeGoodsLifeComment.logExtra) && Intrinsics.areEqual(this.lifeExtra, poiTradeGoodsLifeComment.lifeExtra) && Intrinsics.areEqual(this.poiComboUrl, poiTradeGoodsLifeComment.poiComboUrl) && Intrinsics.areEqual(this.btmStandData, poiTradeGoodsLifeComment.btmStandData);
    }

    public int hashCode() {
        String str = this.spuId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.microAppId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        PoiTradeGoodsCommentAnchorTags poiTradeGoodsCommentAnchorTags = this.tradeGoodsCommentAnchorTags;
        int iHashCode3 = (iHashCode2 + (poiTradeGoodsCommentAnchorTags == null ? 0 : poiTradeGoodsCommentAnchorTags.hashCode())) * 31;
        PoiTradeGoodsLifeCommentAnchorSuffix poiTradeGoodsLifeCommentAnchorSuffix = this.tradeGoodsCommentAnchorSuffix;
        int iHashCode4 = (iHashCode3 + (poiTradeGoodsLifeCommentAnchorSuffix == null ? 0 : poiTradeGoodsLifeCommentAnchorSuffix.hashCode())) * 31;
        List<PoiAnchorContentStruct> list = this.minorTags;
        int iHashCode5 = list == null ? 0 : list.hashCode();
        long j = this.minorExtendTime;
        int i = (((iHashCode4 + iHashCode5) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        List<Integer> list2 = this.minorExtendActions;
        int iHashCode6 = (i + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str3 = this.logExtra;
        int iHashCode7 = (iHashCode6 + (str3 == null ? 0 : str3.hashCode())) * 31;
        LifeExtra lifeExtra = this.lifeExtra;
        int iHashCode8 = (iHashCode7 + (lifeExtra == null ? 0 : lifeExtra.hashCode())) * 31;
        String str4 = this.poiComboUrl;
        int iHashCode9 = (iHashCode8 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.btmStandData;
        return iHashCode9 + (str5 != null ? str5.hashCode() : 0);
    }

    public String toString() {
        return "PoiTradeGoodsLifeComment(spuId=" + this.spuId + ", microAppId=" + this.microAppId + ", tradeGoodsCommentAnchorTags=" + this.tradeGoodsCommentAnchorTags + ", tradeGoodsCommentAnchorSuffix=" + this.tradeGoodsCommentAnchorSuffix + ", minorTags=" + this.minorTags + ", minorExtendTime=" + this.minorExtendTime + ", minorExtendActions=" + this.minorExtendActions + ", logExtra=" + this.logExtra + ", lifeExtra=" + this.lifeExtra + ", poiComboUrl=" + this.poiComboUrl + ", btmStandData=" + this.btmStandData + ')';
    }

    public final String getBtmStandData() {
        return this.btmStandData;
    }

    public final LifeExtra getLifeExtra() {
        return this.lifeExtra;
    }

    public final String getLogExtra() {
        return this.logExtra;
    }

    public final String getMicroAppId() {
        return this.microAppId;
    }

    public final List<Integer> getMinorExtendActions() {
        return this.minorExtendActions;
    }

    public final long getMinorExtendTime() {
        return this.minorExtendTime;
    }

    public final List<PoiAnchorContentStruct> getMinorTags() {
        return this.minorTags;
    }

    public final String getPoiComboUrl() {
        return this.poiComboUrl;
    }

    public final String getSpuId() {
        return this.spuId;
    }

    public final PoiTradeGoodsLifeCommentAnchorSuffix getTradeGoodsCommentAnchorSuffix() {
        return this.tradeGoodsCommentAnchorSuffix;
    }

    public final PoiTradeGoodsCommentAnchorTags getTradeGoodsCommentAnchorTags() {
        return this.tradeGoodsCommentAnchorTags;
    }

    public PoiTradeGoodsLifeComment() {
        this(null, null, null, null, CollectionsKt__CollectionsKt.emptyList(), -1L, CollectionsKt__CollectionsKt.emptyList(), null, null, null, null);
    }

    public PoiTradeGoodsLifeComment(String str, String str2, PoiTradeGoodsCommentAnchorTags poiTradeGoodsCommentAnchorTags, PoiTradeGoodsLifeCommentAnchorSuffix poiTradeGoodsLifeCommentAnchorSuffix, List<PoiAnchorContentStruct> list, long j, List<Integer> list2, String str3, LifeExtra lifeExtra, String str4, String str5) {
        this.spuId = str;
        this.microAppId = str2;
        this.tradeGoodsCommentAnchorTags = poiTradeGoodsCommentAnchorTags;
        this.tradeGoodsCommentAnchorSuffix = poiTradeGoodsLifeCommentAnchorSuffix;
        this.minorTags = list;
        this.minorExtendTime = j;
        this.minorExtendActions = list2;
        this.logExtra = str3;
        this.lifeExtra = lifeExtra;
        this.poiComboUrl = str4;
        this.btmStandData = str5;
    }
}
