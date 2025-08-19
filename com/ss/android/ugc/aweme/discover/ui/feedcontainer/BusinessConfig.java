package com.ss.android.ugc.aweme.discover.ui.feedcontainer;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.commercialize.model.SearchAdInfo;
import com.ss.android.ugc.aweme.discover.model.ActivityTag;
import com.ss.android.ugc.aweme.discover.model.Feedback;
import com.ss.android.ugc.aweme.discover.model.GuideSearchWordsExtra;
import com.ss.android.ugc.aweme.discover.model.QueryCorrectInfo;
import com.ss.android.ugc.aweme.discover.model.SearchFilterBarStruct;
import com.ss.android.ugc.aweme.discover.model.SearchNilInfo;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.FeelGoodInfo;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.GlobalDoodleConfig;
import com.ss.android.ugc.aweme.feed.detail_page_panel.ui.bottom.SearchGuideConfig;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import java.io.Serializable;
import java.util.Map;

/* loaded from: classes15.dex */
public class BusinessConfig implements Serializable {

    @SerializedName("activity_tag")
    public ActivityTag activityTag;

    @SerializedName("ad_info")
    public SearchAdInfo adInfo;

    @SerializedName("card_count")
    public Integer cardCount = 0;

    @SerializedName("extra_fresh_struct")
    public Map<String, FeedStructModel> extraFreshStruct;

    @SerializedName("feedback")
    public Feedback feedback;

    @SerializedName("feelgood_msg")
    public FeelGoodInfo feelgoodInfo;

    @SerializedName("filter_bar")
    public SearchFilterBarStruct filterBarStruct;

    @SerializedName("general_search_config")
    public GlobalDoodleConfig globalDoodleConfig;

    @SerializedName("guide_search_words_extra")
    public GuideSearchWordsExtra guideSearchWordsExtra;

    @SerializedName("has_more")
    public Integer hasMore;

    @SerializedName("keyword")
    public String keyword;

    @SerializedName("multi_mod")
    public int multiMod;

    @SerializedName("next_page")
    public Map<String, String> nextPage;

    @SerializedName("pre_loadmore_config")
    public PreLoadmoreConfig preLoadmoreConfig;

    @SerializedName("query_correct_info")
    public QueryCorrectInfo queryCorrectInfo;

    @SerializedName("search_guide_config")
    public SearchGuideConfig searchGuideConfig;

    @SerializedName("search_nil_info")
    public SearchNilInfo searchNilInfo;

    public final ActivityTag getActivityTag() {
        return this.activityTag;
    }

    public final SearchAdInfo getAdInfo() {
        return this.adInfo;
    }

    public final Integer getCardCount() {
        return this.cardCount;
    }

    public final Map<String, FeedStructModel> getExtraFreshStruct() {
        return this.extraFreshStruct;
    }

    public final Feedback getFeedback() {
        return this.feedback;
    }

    public final FeelGoodInfo getFeelgoodInfo() {
        return this.feelgoodInfo;
    }

    public final SearchFilterBarStruct getFilterBarStruct() {
        return this.filterBarStruct;
    }

    public final GlobalDoodleConfig getGlobalDoodleConfig() {
        return this.globalDoodleConfig;
    }

    public final GuideSearchWordsExtra getGuideSearchWordsExtra() {
        return this.guideSearchWordsExtra;
    }

    public final Integer getHasMore() {
        return this.hasMore;
    }

    public final String getKeyword() {
        return this.keyword;
    }

    public final int getMultiMod() {
        return this.multiMod;
    }

    public final Map<String, String> getNextPage() {
        return this.nextPage;
    }

    public final PreLoadmoreConfig getPreLoadmoreConfig() {
        return this.preLoadmoreConfig;
    }

    public final QueryCorrectInfo getQueryCorrectInfo() {
        return this.queryCorrectInfo;
    }

    public final SearchGuideConfig getSearchGuideConfig() {
        return this.searchGuideConfig;
    }

    public final SearchNilInfo getSearchNilInfo() {
        return this.searchNilInfo;
    }

    public final void setActivityTag(ActivityTag activityTag) {
        this.activityTag = activityTag;
    }

    public final void setAdInfo(SearchAdInfo searchAdInfo) {
        this.adInfo = searchAdInfo;
    }

    public final void setCardCount(Integer num) {
        this.cardCount = num;
    }

    public final void setExtraFreshStruct(Map<String, FeedStructModel> map) {
        this.extraFreshStruct = map;
    }

    public final void setFeedback(Feedback feedback) {
        this.feedback = feedback;
    }

    public final void setFeelgoodInfo(FeelGoodInfo feelGoodInfo) {
        this.feelgoodInfo = feelGoodInfo;
    }

    public final void setFilterBarStruct(SearchFilterBarStruct searchFilterBarStruct) {
        this.filterBarStruct = searchFilterBarStruct;
    }

    public final void setGlobalDoodleConfig(GlobalDoodleConfig globalDoodleConfig) {
        this.globalDoodleConfig = globalDoodleConfig;
    }

    public final void setGuideSearchWordsExtra(GuideSearchWordsExtra guideSearchWordsExtra) {
        this.guideSearchWordsExtra = guideSearchWordsExtra;
    }

    public final void setHasMore(Integer num) {
        this.hasMore = num;
    }

    public final void setKeyword(String str) {
        this.keyword = str;
    }

    public final void setMultiMod(int i) {
        this.multiMod = i;
    }

    public final void setNextPage(Map<String, String> map) {
        this.nextPage = map;
    }

    public final void setPreLoadmoreConfig(PreLoadmoreConfig preLoadmoreConfig) {
        this.preLoadmoreConfig = preLoadmoreConfig;
    }

    public final void setQueryCorrectInfo(QueryCorrectInfo queryCorrectInfo) {
        this.queryCorrectInfo = queryCorrectInfo;
    }

    public final void setSearchGuideConfig(SearchGuideConfig searchGuideConfig) {
        this.searchGuideConfig = searchGuideConfig;
    }

    public final void setSearchNilInfo(SearchNilInfo searchNilInfo) {
        this.searchNilInfo = searchNilInfo;
    }
}
