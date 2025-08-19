package com.ss.android.ugc.aweme.poi.model.feed;

import X.C1914590zoU;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class PoiUgcFeedHead implements Serializable {
    public static final C1914590zoU Companion = new Object() { // from class: X.0zoU
    };
    public static final long serialVersionUID = 1;

    @SerializedName("effective_tag_rates_count")
    public final int effectiveTagRatesCount;

    @SerializedName("header_module_title")
    public final String headerModuleTitle;

    @SerializedName("impressions")
    public final List<PoiUgcImpression> impressions;

    @SerializedName("load_more_text_bottom")
    public final String loadMoreTextBottom;

    @SerializedName("load_more_text_top_right")
    public final String loadMoreTextTopRight;

    @SerializedName("mob_params")
    public final String mobParams;

    @SerializedName("recommended_level")
    public final int recommendLevel;

    @SerializedName("recommended_score")
    public final String recommendedScore;

    @SerializedName("recommended_score_rules_page_redirect_url")
    public final String rulesUrl;

    @SerializedName("score_module")
    public final ScoreModule scoreModule;

    @SerializedName("show_impressions")
    public final int showImpressions;

    @SerializedName("tags")
    public final List<PoiUgcTag> tags;

    @SerializedName("user_avatars")
    public final List<UrlModel> userAvatars;

    @SerializedName("valid_count")
    public final int validCount;

    @SerializedName("visited_count")
    public final int visitedCount;

    public final PoiUgcFeedHead copy(int i, int i2, int i3, String str, List<PoiUgcTag> list, List<PoiUgcImpression> list2, int i4, List<? extends UrlModel> list3, String rulesUrl, String loadMoreTextTopRight, String loadMoreTextBottom, int i5, ScoreModule scoreModule, String str2, String str3) {
        Intrinsics.checkNotNullParameter(rulesUrl, "rulesUrl");
        Intrinsics.checkNotNullParameter(loadMoreTextTopRight, "loadMoreTextTopRight");
        Intrinsics.checkNotNullParameter(loadMoreTextBottom, "loadMoreTextBottom");
        return new PoiUgcFeedHead(i, i2, i3, str, list, list2, i4, list3, rulesUrl, loadMoreTextTopRight, loadMoreTextBottom, i5, scoreModule, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoiUgcFeedHead)) {
            return false;
        }
        PoiUgcFeedHead poiUgcFeedHead = (PoiUgcFeedHead) obj;
        return this.recommendLevel == poiUgcFeedHead.recommendLevel && this.visitedCount == poiUgcFeedHead.visitedCount && this.effectiveTagRatesCount == poiUgcFeedHead.effectiveTagRatesCount && Intrinsics.areEqual(this.recommendedScore, poiUgcFeedHead.recommendedScore) && Intrinsics.areEqual(this.tags, poiUgcFeedHead.tags) && Intrinsics.areEqual(this.impressions, poiUgcFeedHead.impressions) && this.showImpressions == poiUgcFeedHead.showImpressions && Intrinsics.areEqual(this.userAvatars, poiUgcFeedHead.userAvatars) && Intrinsics.areEqual(this.rulesUrl, poiUgcFeedHead.rulesUrl) && Intrinsics.areEqual(this.loadMoreTextTopRight, poiUgcFeedHead.loadMoreTextTopRight) && Intrinsics.areEqual(this.loadMoreTextBottom, poiUgcFeedHead.loadMoreTextBottom) && this.validCount == poiUgcFeedHead.validCount && Intrinsics.areEqual(this.scoreModule, poiUgcFeedHead.scoreModule) && Intrinsics.areEqual(this.headerModuleTitle, poiUgcFeedHead.headerModuleTitle) && Intrinsics.areEqual(this.mobParams, poiUgcFeedHead.mobParams);
    }

    public int hashCode() {
        int i = ((((this.recommendLevel * 31) + this.visitedCount) * 31) + this.effectiveTagRatesCount) * 31;
        String str = this.recommendedScore;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        List<PoiUgcTag> list = this.tags;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<PoiUgcImpression> list2 = this.impressions;
        int iHashCode3 = (((iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31) + this.showImpressions) * 31;
        List<UrlModel> list3 = this.userAvatars;
        int iHashCode4 = (((((((((iHashCode3 + (list3 == null ? 0 : list3.hashCode())) * 31) + this.rulesUrl.hashCode()) * 31) + this.loadMoreTextTopRight.hashCode()) * 31) + this.loadMoreTextBottom.hashCode()) * 31) + this.validCount) * 31;
        ScoreModule scoreModule = this.scoreModule;
        int iHashCode5 = (iHashCode4 + (scoreModule == null ? 0 : scoreModule.hashCode())) * 31;
        String str2 = this.headerModuleTitle;
        int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.mobParams;
        return iHashCode6 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "PoiUgcFeedHead(recommendLevel=" + this.recommendLevel + ", visitedCount=" + this.visitedCount + ", effectiveTagRatesCount=" + this.effectiveTagRatesCount + ", recommendedScore=" + this.recommendedScore + ", tags=" + this.tags + ", impressions=" + this.impressions + ", showImpressions=" + this.showImpressions + ", userAvatars=" + this.userAvatars + ", rulesUrl=" + this.rulesUrl + ", loadMoreTextTopRight=" + this.loadMoreTextTopRight + ", loadMoreTextBottom=" + this.loadMoreTextBottom + ", validCount=" + this.validCount + ", scoreModule=" + this.scoreModule + ", headerModuleTitle=" + this.headerModuleTitle + ", mobParams=" + this.mobParams + ')';
    }

    public final int getEffectiveTagRatesCount() {
        return this.effectiveTagRatesCount;
    }

    public final String getHeaderModuleTitle() {
        return this.headerModuleTitle;
    }

    public final List<PoiUgcImpression> getImpressions() {
        return this.impressions;
    }

    public final String getLoadMoreTextBottom() {
        return this.loadMoreTextBottom;
    }

    public final String getLoadMoreTextTopRight() {
        return this.loadMoreTextTopRight;
    }

    public final String getMobParams() {
        return this.mobParams;
    }

    public final int getRecommendLevel() {
        return this.recommendLevel;
    }

    public final String getRecommendedScore() {
        return this.recommendedScore;
    }

    public final String getRulesUrl() {
        return this.rulesUrl;
    }

    public final ScoreModule getScoreModule() {
        return this.scoreModule;
    }

    public final int getShowImpressions() {
        return this.showImpressions;
    }

    public final List<PoiUgcTag> getTags() {
        return this.tags;
    }

    public final List<UrlModel> getUserAvatars() {
        return this.userAvatars;
    }

    public final int getValidCount() {
        return this.validCount;
    }

    public final int getVisitedCount() {
        return this.visitedCount;
    }

    public PoiUgcFeedHead() {
        this(1, 0, 0, null, null, null, 0, null, "", "", "", 0, null, null, "");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PoiUgcFeedHead(int i, int i2, int i3, String str, List<PoiUgcTag> list, List<PoiUgcImpression> list2, int i4, List<? extends UrlModel> list3, String rulesUrl, String loadMoreTextTopRight, String loadMoreTextBottom, int i5, ScoreModule scoreModule, String str2, String str3) {
        Intrinsics.checkNotNullParameter(rulesUrl, "rulesUrl");
        Intrinsics.checkNotNullParameter(loadMoreTextTopRight, "loadMoreTextTopRight");
        Intrinsics.checkNotNullParameter(loadMoreTextBottom, "loadMoreTextBottom");
        this.recommendLevel = i;
        this.visitedCount = i2;
        this.effectiveTagRatesCount = i3;
        this.recommendedScore = str;
        this.tags = list;
        this.impressions = list2;
        this.showImpressions = i4;
        this.userAvatars = list3;
        this.rulesUrl = rulesUrl;
        this.loadMoreTextTopRight = loadMoreTextTopRight;
        this.loadMoreTextBottom = loadMoreTextBottom;
        this.validCount = i5;
        this.scoreModule = scoreModule;
        this.headerModuleTitle = str2;
        this.mobParams = str3;
    }
}
