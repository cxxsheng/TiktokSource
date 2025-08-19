package com.ss.android.ugc.aweme.discover.commodity.helper;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class SearchCommodityAutoPlayConfig {

    @SerializedName("active_display_ratio")
    public Float activeDisplayRatio;

    @SerializedName("auto_play_session")
    public long autoPlaySession;

    @SerializedName("filter_card_type")
    public List<String> filterCardType;

    @SerializedName("focus_area_bottom")
    public final float focusAreaBottom;

    @SerializedName("focus_area_top")
    public final float focusAreaTop;

    @SerializedName("is_search_result_muted")
    public final int isSearchResultMuted;

    @SerializedName("live_play_session")
    public long livePlaySession;

    @SerializedName("right_first_vertical_variant")
    public final float rightFirstVerticalVariant;

    @SerializedName("roll_in_area_percent")
    public final float rollInAreaPercent;

    @SerializedName("roll_out_area_percent")
    public final float rollOutAreaPercent;

    @SerializedName("single_column_card_active_ratio")
    public float singleCoumnCardActiveRatio;

    @SerializedName("video_play_session")
    public long videoPlaySession;

    @SerializedName("has_video_static_card_whitelist")
    public List<String> whiteList;

    public final SearchCommodityAutoPlayConfig copy(float f, float f2, float f3, float f4, long j, float f5, long j2, long j3, List<String> list, float f6, int i, List<String> list2, Float f7) {
        return new SearchCommodityAutoPlayConfig(f, f2, f3, f4, j, f5, j2, j3, list, f6, i, list2, f7);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SearchCommodityAutoPlayConfig)) {
            return false;
        }
        SearchCommodityAutoPlayConfig searchCommodityAutoPlayConfig = (SearchCommodityAutoPlayConfig) obj;
        return Float.compare(this.focusAreaTop, searchCommodityAutoPlayConfig.focusAreaTop) == 0 && Float.compare(this.focusAreaBottom, searchCommodityAutoPlayConfig.focusAreaBottom) == 0 && Float.compare(this.rollInAreaPercent, searchCommodityAutoPlayConfig.rollInAreaPercent) == 0 && Float.compare(this.rollOutAreaPercent, searchCommodityAutoPlayConfig.rollOutAreaPercent) == 0 && this.autoPlaySession == searchCommodityAutoPlayConfig.autoPlaySession && Float.compare(this.rightFirstVerticalVariant, searchCommodityAutoPlayConfig.rightFirstVerticalVariant) == 0 && this.videoPlaySession == searchCommodityAutoPlayConfig.videoPlaySession && this.livePlaySession == searchCommodityAutoPlayConfig.livePlaySession && Intrinsics.areEqual(this.whiteList, searchCommodityAutoPlayConfig.whiteList) && Float.compare(this.singleCoumnCardActiveRatio, searchCommodityAutoPlayConfig.singleCoumnCardActiveRatio) == 0 && this.isSearchResultMuted == searchCommodityAutoPlayConfig.isSearchResultMuted && Intrinsics.areEqual(this.filterCardType, searchCommodityAutoPlayConfig.filterCardType) && Intrinsics.areEqual((Object) this.activeDisplayRatio, (Object) searchCommodityAutoPlayConfig.activeDisplayRatio);
    }

    public int hashCode() {
        int iFloatToIntBits = ((((((Float.floatToIntBits(this.focusAreaTop) * 31) + Float.floatToIntBits(this.focusAreaBottom)) * 31) + Float.floatToIntBits(this.rollInAreaPercent)) * 31) + Float.floatToIntBits(this.rollOutAreaPercent)) * 31;
        long j = this.autoPlaySession;
        int iFloatToIntBits2 = (((iFloatToIntBits + ((int) (j ^ (j >>> 32)))) * 31) + Float.floatToIntBits(this.rightFirstVerticalVariant)) * 31;
        long j2 = this.videoPlaySession;
        int i = (iFloatToIntBits2 + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.livePlaySession;
        int i2 = (i + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        List<String> list = this.whiteList;
        int iHashCode = (((((i2 + (list == null ? 0 : list.hashCode())) * 31) + Float.floatToIntBits(this.singleCoumnCardActiveRatio)) * 31) + this.isSearchResultMuted) * 31;
        List<String> list2 = this.filterCardType;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        Float f = this.activeDisplayRatio;
        return iHashCode2 + (f != null ? f.hashCode() : 0);
    }

    public String toString() {
        return "SearchCommodityAutoPlayConfig(focusAreaTop=" + this.focusAreaTop + ", focusAreaBottom=" + this.focusAreaBottom + ", rollInAreaPercent=" + this.rollInAreaPercent + ", rollOutAreaPercent=" + this.rollOutAreaPercent + ", autoPlaySession=" + this.autoPlaySession + ", rightFirstVerticalVariant=" + this.rightFirstVerticalVariant + ", videoPlaySession=" + this.videoPlaySession + ", livePlaySession=" + this.livePlaySession + ", whiteList=" + this.whiteList + ", singleCoumnCardActiveRatio=" + this.singleCoumnCardActiveRatio + ", isSearchResultMuted=" + this.isSearchResultMuted + ", filterCardType=" + this.filterCardType + ", activeDisplayRatio=" + this.activeDisplayRatio + ')';
    }

    public final Float getActiveDisplayRatio() {
        return this.activeDisplayRatio;
    }

    public final long getAutoPlaySession() {
        return this.autoPlaySession;
    }

    public final List<String> getFilterCardType() {
        return this.filterCardType;
    }

    public final float getFocusAreaBottom() {
        return this.focusAreaBottom;
    }

    public final float getFocusAreaTop() {
        return this.focusAreaTop;
    }

    public final long getLivePlaySession() {
        return this.livePlaySession;
    }

    public final float getRightFirstVerticalVariant() {
        return this.rightFirstVerticalVariant;
    }

    public final float getRollInAreaPercent() {
        return this.rollInAreaPercent;
    }

    public final float getRollOutAreaPercent() {
        return this.rollOutAreaPercent;
    }

    public final float getSingleCoumnCardActiveRatio() {
        return this.singleCoumnCardActiveRatio;
    }

    public final long getVideoPlaySession() {
        return this.videoPlaySession;
    }

    public final List<String> getWhiteList() {
        return this.whiteList;
    }

    public final int isSearchResultMuted() {
        return this.isSearchResultMuted;
    }

    public SearchCommodityAutoPlayConfig() {
        this(0.0f, 0.0f, 1.0f, 0.7f, 5000L, 10.0f, 5000L, 5000L, CollectionsKt__CollectionsJVMKt.listOf("toutiao_article"), 0.5f, 1, CollectionsKt__CollectionsKt.emptyList(), null);
    }

    public final void setActiveDisplayRatio(Float f) {
        this.activeDisplayRatio = f;
    }

    public final void setAutoPlaySession(long j) {
        this.autoPlaySession = j;
    }

    public final void setFilterCardType(List<String> list) {
        this.filterCardType = list;
    }

    public final void setLivePlaySession(long j) {
        this.livePlaySession = j;
    }

    public final void setSingleCoumnCardActiveRatio(float f) {
        this.singleCoumnCardActiveRatio = f;
    }

    public final void setVideoPlaySession(long j) {
        this.videoPlaySession = j;
    }

    public final void setWhiteList(List<String> list) {
        this.whiteList = list;
    }

    public SearchCommodityAutoPlayConfig(float f, float f2, float f3, float f4, long j, float f5, long j2, long j3, List<String> list, float f6, int i, List<String> list2, Float f7) {
        this.focusAreaTop = f;
        this.focusAreaBottom = f2;
        this.rollInAreaPercent = f3;
        this.rollOutAreaPercent = f4;
        this.autoPlaySession = j;
        this.rightFirstVerticalVariant = f5;
        this.videoPlaySession = j2;
        this.livePlaySession = j3;
        this.whiteList = list;
        this.singleCoumnCardActiveRatio = f6;
        this.isSearchResultMuted = i;
        this.filterCardType = list2;
        this.activeDisplayRatio = f7;
    }
}
