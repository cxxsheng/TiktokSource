package com.ss.android.ugc.campaign.api.coin.fusion;

import X.C1136920faB;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConf;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class FusionCoinAdapterBean {

    @SerializedName("bubble")
    public final FlameBubbleStruct bubble;

    @SerializedName("coin_pendant_conf")
    public final CoinPendantConf coinPendantConf;

    @SerializedName("flame_amount")
    public final Integer flameAmount;

    @SerializedName("gold_count")
    public final Integer goldCount;

    @SerializedName("has_next")
    public final int hasNext;

    @SerializedName("is_grey")
    public final boolean isGrey;

    @SerializedName("long_video_limit_time")
    public final Integer longVideoLimitTime;

    @SerializedName("next_cycle_time")
    public final Long nextCycleTime;

    @SerializedName("next_token")
    public final String nextToken;

    @SerializedName("page_list")
    public final List<String> pageList;

    @SerializedName("schema_url")
    public final String schemaUrl;

    @SerializedName("slide_next_token")
    public final String slideToken;

    @SerializedName("source_origin")
    public final String sourceOrigin;

    @SerializedName("strong_show")
    public final StrongShowStruct strongShow;

    @SerializedName("sub_pendant_config")
    public final C1136920faB subPendant;

    public final FusionCoinAdapterBean copy(Long l, String str, String str2, CoinPendantConf coinPendantConf, int i, List<String> list, boolean z, Integer num, String str3, Integer num2, StrongShowStruct strongShowStruct, String str4, C1136920faB c1136920faB, Integer num3, FlameBubbleStruct flameBubbleStruct) {
        return new FusionCoinAdapterBean(l, str, str2, coinPendantConf, i, list, z, num, str3, num2, strongShowStruct, str4, c1136920faB, num3, flameBubbleStruct);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FusionCoinAdapterBean)) {
            return false;
        }
        FusionCoinAdapterBean fusionCoinAdapterBean = (FusionCoinAdapterBean) obj;
        return Intrinsics.areEqual(this.nextCycleTime, fusionCoinAdapterBean.nextCycleTime) && Intrinsics.areEqual(this.nextToken, fusionCoinAdapterBean.nextToken) && Intrinsics.areEqual(this.slideToken, fusionCoinAdapterBean.slideToken) && Intrinsics.areEqual(this.coinPendantConf, fusionCoinAdapterBean.coinPendantConf) && this.hasNext == fusionCoinAdapterBean.hasNext && Intrinsics.areEqual(this.pageList, fusionCoinAdapterBean.pageList) && this.isGrey == fusionCoinAdapterBean.isGrey && Intrinsics.areEqual(this.goldCount, fusionCoinAdapterBean.goldCount) && Intrinsics.areEqual(this.sourceOrigin, fusionCoinAdapterBean.sourceOrigin) && Intrinsics.areEqual(this.flameAmount, fusionCoinAdapterBean.flameAmount) && Intrinsics.areEqual(this.strongShow, fusionCoinAdapterBean.strongShow) && Intrinsics.areEqual(this.schemaUrl, fusionCoinAdapterBean.schemaUrl) && Intrinsics.areEqual(this.subPendant, fusionCoinAdapterBean.subPendant) && Intrinsics.areEqual(this.longVideoLimitTime, fusionCoinAdapterBean.longVideoLimitTime) && Intrinsics.areEqual(this.bubble, fusionCoinAdapterBean.bubble);
    }

    public int hashCode() {
        Long l = this.nextCycleTime;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        String str = this.nextToken;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.slideToken;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        CoinPendantConf coinPendantConf = this.coinPendantConf;
        int iHashCode4 = (((iHashCode3 + (coinPendantConf == null ? 0 : coinPendantConf.hashCode())) * 31) + this.hasNext) * 31;
        List<String> list = this.pageList;
        int iHashCode5 = (((iHashCode4 + (list == null ? 0 : list.hashCode())) * 31) + (this.isGrey ? 1231 : 1237)) * 31;
        Integer num = this.goldCount;
        int iHashCode6 = (iHashCode5 + (num == null ? 0 : num.hashCode())) * 31;
        String str3 = this.sourceOrigin;
        int iHashCode7 = (iHashCode6 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num2 = this.flameAmount;
        int iHashCode8 = (iHashCode7 + (num2 == null ? 0 : num2.hashCode())) * 31;
        StrongShowStruct strongShowStruct = this.strongShow;
        int iHashCode9 = (iHashCode8 + (strongShowStruct == null ? 0 : strongShowStruct.hashCode())) * 31;
        String str4 = this.schemaUrl;
        int iHashCode10 = (iHashCode9 + (str4 == null ? 0 : str4.hashCode())) * 31;
        C1136920faB c1136920faB = this.subPendant;
        int iHashCode11 = (iHashCode10 + (c1136920faB == null ? 0 : c1136920faB.hashCode())) * 31;
        Integer num3 = this.longVideoLimitTime;
        int iHashCode12 = (iHashCode11 + (num3 == null ? 0 : num3.hashCode())) * 31;
        FlameBubbleStruct flameBubbleStruct = this.bubble;
        return iHashCode12 + (flameBubbleStruct != null ? flameBubbleStruct.hashCode() : 0);
    }

    public String toString() {
        return "FusionCoinAdapterBean(nextCycleTime=" + this.nextCycleTime + ", nextToken=" + this.nextToken + ", slideToken=" + this.slideToken + ", coinPendantConf=" + this.coinPendantConf + ", hasNext=" + this.hasNext + ", pageList=" + this.pageList + ", isGrey=" + this.isGrey + ", goldCount=" + this.goldCount + ", sourceOrigin=" + this.sourceOrigin + ", flameAmount=" + this.flameAmount + ", strongShow=" + this.strongShow + ", schemaUrl=" + this.schemaUrl + ", subPendant=" + this.subPendant + ", longVideoLimitTime=" + this.longVideoLimitTime + ", bubble=" + this.bubble + ')';
    }

    public final FlameBubbleStruct getBubble() {
        return this.bubble;
    }

    public final CoinPendantConf getCoinPendantConf() {
        return this.coinPendantConf;
    }

    public final Integer getFlameAmount() {
        return this.flameAmount;
    }

    public final Integer getGoldCount() {
        return this.goldCount;
    }

    public final int getHasNext() {
        return this.hasNext;
    }

    public final Integer getLongVideoLimitTime() {
        return this.longVideoLimitTime;
    }

    public final Long getNextCycleTime() {
        return this.nextCycleTime;
    }

    public final String getNextToken() {
        return this.nextToken;
    }

    public final List<String> getPageList() {
        return this.pageList;
    }

    public final String getSchemaUrl() {
        return this.schemaUrl;
    }

    public final String getSlideToken() {
        return this.slideToken;
    }

    public final String getSourceOrigin() {
        return this.sourceOrigin;
    }

    public final StrongShowStruct getStrongShow() {
        return this.strongShow;
    }

    public final C1136920faB getSubPendant() {
        return this.subPendant;
    }

    public final boolean isGrey() {
        return this.isGrey;
    }

    public FusionCoinAdapterBean(Long l, String str, String str2, CoinPendantConf coinPendantConf, int i, List<String> list, boolean z, Integer num, String str3, Integer num2, StrongShowStruct strongShowStruct, String str4, C1136920faB c1136920faB, Integer num3, FlameBubbleStruct flameBubbleStruct) {
        this.nextCycleTime = l;
        this.nextToken = str;
        this.slideToken = str2;
        this.coinPendantConf = coinPendantConf;
        this.hasNext = i;
        this.pageList = list;
        this.isGrey = z;
        this.goldCount = num;
        this.sourceOrigin = str3;
        this.flameAmount = num2;
        this.strongShow = strongShowStruct;
        this.schemaUrl = str4;
        this.subPendant = c1136920faB;
        this.longVideoLimitTime = num3;
        this.bubble = flameBubbleStruct;
    }
}
