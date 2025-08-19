package com.ss.android.ugc.aweme.discover.model;

import X.C1167510gNW;
import X.InterfaceC1167540gNZ;
import X.InterfaceC1331780keT;
import com.bytedance.frameworks.baselib.network.http.BaseHttpRequestInfo;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.JsonObject;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.commercialize.model.SearchAdInfo;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchEasterEggConfig;
import com.ss.android.ugc.aweme.discover.model.global.BottomBarConfig;
import com.ss.android.ugc.aweme.discover.model.global.HotspotConfig;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.GlobalDoodleConfig;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.SearchBackgroundConfig;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.WaterfallSearchBackgroundConfig;
import com.ss.android.ugc.aweme.discover.model.immersive.SearchImmersiveConfig;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import java.util.List;

/* loaded from: classes15.dex */
public class SearchApiResult extends BaseResponse implements InterfaceC1331780keT, InterfaceC1167540gNZ, ISearchBusinessModel {

    @SerializedName("ad_info")
    public SearchAdInfo adInfo;

    @SerializedName("bottom_bar_config")
    public BottomBarConfig bottomBarConfig;

    @SerializedName("feed_disable_scroll")
    public Boolean feedDisableScroll;

    @SerializedName("global_doodle_config")
    public GlobalDoodleConfig globalDoodleConfig;

    @SerializedName("global_doodle_update")
    public boolean globalDoodleUpdate;

    @SerializedName("hide_guide_search_words")
    public String guideSearchHideExtra;

    @SerializedName("guide_search_words")
    public List<GuideSearchWord> guideSearchWordList;

    @SerializedName("guide_search_words_extra")
    public GuideSearchWordsExtra guideSearchWordsExtra;

    @SerializedName("guide_search_wordsv2")
    public GuideSearchWordsV2 guideSearchWordsV2;

    @SerializedName("hotspot_config")
    public HotspotConfig hotspotConfig;

    @SerializedName("log_pb")
    public LogPbBean logPb;

    @SerializedName("polling_time")
    public int pollingInterval;

    @SerializedName("query_correct_info")
    public QueryCorrectInfo queryCorrectInfo;
    public String requestId = "";
    public BaseHttpRequestInfo requestInfo;

    @SerializedName("search_background_config")
    public SearchBackgroundConfig searchBackgroundConfig;

    @SerializedName("search_background_update")
    public boolean searchBackgroundUpdate;

    @SerializedName("search_easter_egg_config")
    public SearchEasterEggConfig searchEasterEggConfig;

    @SerializedName("search_immersive_config")
    public SearchImmersiveConfig searchImmersiveConfig;

    @SerializedName("search_nil_info")
    public SearchNilInfo searchNilInfo;

    @SerializedName("search_nil_text")
    public SearchNilText searchNilText;

    @SerializedName("time_cost")
    @JsonAdapter(JsonNullToJsonObjectAdapter.class)
    public JsonObject serverTimeCost;

    @SerializedName("sub_channel")
    public String subChannel;

    @SerializedName("suicide_prevent")
    public SearchPreventSuicide suicidePrevent;

    @SerializedName("waterfall_search_background_config")
    public WaterfallSearchBackgroundConfig waterfallSearchBackgroundConfig;

    @SerializedName("waterfall_search_background_update")
    public boolean waterfallSearchBackgroundUpdate;

    @Override // com.ss.android.ugc.aweme.discover.model.ISearchBusinessModel
    public final void LJJJJIZL() {
        this.guideSearchWordList = null;
    }

    @Override // com.ss.android.ugc.aweme.discover.model.ISearchBusinessModel
    public final void LJJLI() {
        this.guideSearchWordsExtra = null;
    }

    @Override // com.ss.android.ugc.aweme.discover.model.ISearchBusinessModel
    public final JsonObject LIZJ() {
        return this.serverTimeCost;
    }

    @Override // com.ss.android.ugc.aweme.discover.model.ISearchBusinessModel
    public final SearchPreventSuicide LJIIJJI() {
        return this.suicidePrevent;
    }

    @Override // com.ss.android.ugc.aweme.discover.model.ISearchBusinessModel
    public final SearchAdInfo LJIJJ() {
        return this.adInfo;
    }

    @Override // com.ss.android.ugc.aweme.discover.model.ISearchBusinessModel
    public final WaterfallSearchBackgroundConfig LJIL() {
        return this.waterfallSearchBackgroundConfig;
    }

    @Override // com.ss.android.ugc.aweme.discover.model.ISearchBusinessModel
    public final SearchNilText LJJJJL() {
        return this.searchNilText;
    }

    @Override // com.ss.android.ugc.aweme.discover.model.ISearchBusinessModel
    public final SearchImmersiveConfig LJJJJZI() {
        return this.searchImmersiveConfig;
    }

    @Override // com.ss.android.ugc.aweme.discover.model.ISearchBusinessModel
    public final GuideSearchWordsExtra LJJLIIIIJ() {
        return this.guideSearchWordsExtra;
    }

    @Override // com.ss.android.ugc.aweme.discover.model.ISearchBusinessModel
    public final String LJJLIIIJ() {
        return this.guideSearchHideExtra;
    }

    @Override // com.ss.android.ugc.aweme.discover.model.ISearchBusinessModel
    public Boolean getDisableFeedScroll() {
        return this.feedDisableScroll;
    }

    @Override // com.ss.android.ugc.aweme.discover.model.ISearchBusinessModel
    public final int getErrorCode() {
        return this.error_code;
    }

    @Override // com.ss.android.ugc.aweme.discover.model.ISearchBusinessModel
    public GlobalDoodleConfig getGlobalDoodleConfig() {
        return this.globalDoodleConfig;
    }

    @Override // com.ss.android.ugc.aweme.discover.model.ISearchBusinessModel
    public List<GuideSearchWord> getGuideSearchWordList() {
        return this.guideSearchWordList;
    }

    @Override // com.ss.android.ugc.aweme.discover.model.ISearchBusinessModel
    public GuideSearchWordsV2 getGuideSearchWordsV2() {
        return this.guideSearchWordsV2;
    }

    @Override // com.ss.android.ugc.aweme.discover.model.ISearchBusinessModel
    public LogPbBean getLogPb() {
        return this.logPb;
    }

    @Override // com.ss.android.ugc.aweme.discover.model.ISearchBusinessModel
    public final String getMessage() {
        return this.message;
    }

    @Override // com.ss.android.ugc.aweme.discover.model.ISearchBusinessModel
    public QueryCorrectInfo getQueryCorrectInfo() {
        return this.queryCorrectInfo;
    }

    @Override // X.InterfaceC1331780keT
    public String getRequestId() {
        return this.requestId;
    }

    @Override // X.InterfaceC1167540gNZ
    public final BaseHttpRequestInfo getRequestInfo() {
        return this.requestInfo;
    }

    public SearchBackgroundConfig getSearchBackgroundConfig() {
        return this.searchBackgroundConfig;
    }

    @Override // com.ss.android.ugc.aweme.discover.model.ISearchBusinessModel
    public SearchNilInfo getSearchNilInfo() {
        return this.searchNilInfo;
    }

    @Override // X.InterfaceC1167540gNZ
    public final C1167510gNW getRequestLog() {
        BaseHttpRequestInfo baseHttpRequestInfo = this.requestInfo;
        if (baseHttpRequestInfo == null) {
            return null;
        }
        return (C1167510gNW) GsonProtectorUtils.fromJson(InterfaceC1167540gNZ.LLZIL, baseHttpRequestInfo.requestLog, C1167510gNW.class);
    }

    public final void LJJLIIIJLJLI(GlobalDoodleConfig globalDoodleConfig) {
        this.globalDoodleConfig = globalDoodleConfig;
    }

    public final void LJJLIIIJLLLLLLLZ(GuideSearchWordsV2 guideSearchWordsV2) {
        this.guideSearchWordsV2 = guideSearchWordsV2;
    }

    public final void LJJLIIJ(SearchNilInfo searchNilInfo) {
        this.searchNilInfo = searchNilInfo;
    }

    public final void LJJLJ(SearchNilText searchNilText) {
        this.searchNilText = searchNilText;
    }

    public void setLogPb(LogPbBean logPbBean) {
        this.logPb = logPbBean;
    }

    public void setQueryCorrectInfo(QueryCorrectInfo queryCorrectInfo) {
        this.queryCorrectInfo = queryCorrectInfo;
    }

    public void setRequestId(String str) {
        this.requestId = str;
    }

    @Override // X.InterfaceC1167540gNZ
    public void setRequestInfo(BaseHttpRequestInfo baseHttpRequestInfo) {
        this.requestInfo = baseHttpRequestInfo;
    }

    public void setSearchBackgroundConfig(SearchBackgroundConfig searchBackgroundConfig) {
        this.searchBackgroundConfig = searchBackgroundConfig;
    }
}
