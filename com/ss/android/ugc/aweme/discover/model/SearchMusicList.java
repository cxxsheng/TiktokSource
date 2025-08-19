package com.ss.android.ugc.aweme.discover.model;

import X.C1167510gNW;
import X.C899360Z9v;
import X.InterfaceC1167540gNZ;
import X.InterfaceC1183860gnt;
import X.InterfaceC1331780keT;
import com.bytedance.frameworks.baselib.network.http.BaseHttpRequestInfo;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.commercialize.model.SearchAdInfo;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.GlobalDoodleConfig;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.SearchBackgroundConfig;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.WaterfallSearchBackgroundConfig;
import com.ss.android.ugc.aweme.discover.model.immersive.SearchImmersiveConfig;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.music.model.Music;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes15.dex */
public class SearchMusicList extends BaseResponse implements InterfaceC1183860gnt, InterfaceC1331780keT, InterfaceC1167540gNZ, ISearchBusinessModel {

    @SerializedName("ad_info")
    public SearchAdInfo adInfo;

    @SerializedName("cursor")
    public int cursor;

    @SerializedName("global_doodle_config")
    public GlobalDoodleConfig globalDoodleConfig;

    @SerializedName("has_more")
    public boolean hasMore;

    @SerializedName("music_header_info_list")
    public List<SearchMusic> headerInfoList;

    @SerializedName("log_pb")
    public LogPbBean logPb;

    @SerializedName(alternate = {"music_list"}, value = "music")
    public List<Music> musicList;

    @SerializedName("qc")
    public String qc;

    @SerializedName("query_correct_info")
    public QueryCorrectInfo queryCorrectInfo;

    @SerializedName("render_type")
    public int renderType;
    public String requestId = "";
    public BaseHttpRequestInfo requestInfo;

    @SerializedName("search_channel")
    public String searchChannel;

    @SerializedName("music_info_list")
    public List<SearchMusic> searchMusicList;

    @SerializedName("search_nil_info")
    public SearchNilInfo searchNilInfo;

    @SerializedName("search_nil_text")
    public C899360Z9v searchNilText;

    @SerializedName("time_cost")
    public JsonObject serverTimeCost;

    @SerializedName("suicide_prevent")
    public SearchPreventSuicide suicidePrevent;

    @SerializedName("tab_hide")
    public int tabHide;

    @Override // com.ss.android.ugc.aweme.discover.model.ISearchBusinessModel
    public final WaterfallSearchBackgroundConfig LJIL() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.discover.model.ISearchBusinessModel
    public final void LJJJJIZL() {
    }

    @Override // com.ss.android.ugc.aweme.discover.model.ISearchBusinessModel
    public final SearchImmersiveConfig LJJJJZI() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.discover.model.ISearchBusinessModel
    public final void LJJLI() {
    }

    @Override // com.ss.android.ugc.aweme.discover.model.ISearchBusinessModel
    public final GuideSearchWordsExtra LJJLIIIIJ() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.discover.model.ISearchBusinessModel
    public final String LJJLIIIJ() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.discover.model.ISearchBusinessModel
    public final Boolean getDisableFeedScroll() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.discover.model.ISearchBusinessModel
    public final List<GuideSearchWord> getGuideSearchWordList() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.discover.model.ISearchBusinessModel
    public final GuideSearchWordsV2 getGuideSearchWordsV2() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.discover.model.ISearchBusinessModel
    public final SearchBackgroundConfig getSearchBackgroundConfig() {
        return null;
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

    public final List<SearchMusic> LJJLIIIJLJLI() {
        return this.headerInfoList;
    }

    public final String LJJLIIIJLLLLLLLZ() {
        return this.searchChannel;
    }

    public final List<SearchMusic> LJJLIIJ() {
        return this.searchMusicList;
    }

    public final int getCursor() {
        return this.cursor;
    }

    @Override // com.ss.android.ugc.aweme.discover.model.ISearchBusinessModel
    public final int getErrorCode() {
        return this.error_code;
    }

    @Override // com.ss.android.ugc.aweme.discover.model.ISearchBusinessModel
    public final GlobalDoodleConfig getGlobalDoodleConfig() {
        return this.globalDoodleConfig;
    }

    @Override // com.ss.android.ugc.aweme.discover.model.ISearchBusinessModel
    public final LogPbBean getLogPb() {
        return this.logPb;
    }

    @Override // com.ss.android.ugc.aweme.discover.model.ISearchBusinessModel
    public final String getMessage() {
        return this.message;
    }

    @Override // com.ss.android.ugc.aweme.discover.model.ISearchBusinessModel
    public final QueryCorrectInfo getQueryCorrectInfo() {
        return this.queryCorrectInfo;
    }

    @Override // X.InterfaceC1331780keT
    public final String getRequestId() {
        return this.requestId;
    }

    @Override // X.InterfaceC1167540gNZ
    public final BaseHttpRequestInfo getRequestInfo() {
        return this.requestInfo;
    }

    @Override // com.ss.android.ugc.aweme.discover.model.ISearchBusinessModel
    public final SearchNilInfo getSearchNilInfo() {
        return this.searchNilInfo;
    }

    @Override // X.InterfaceC1183860gnt
    public final boolean hasMore() {
        return this.hasMore;
    }

    @Override // X.InterfaceC1183860gnt
    public final int getListCount() {
        List<Music> list = this.musicList;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.discover.model.ISearchBusinessModel
    public final SearchNilText LJJJJL() {
        C899360Z9v c899360Z9v = this.searchNilText;
        if (c899360Z9v == null) {
            return null;
        }
        return new SearchNilText(c899360Z9v.content, c899360Z9v.link, c899360Z9v.url);
    }

    @Override // X.InterfaceC1167540gNZ
    public final C1167510gNW getRequestLog() {
        BaseHttpRequestInfo baseHttpRequestInfo = this.requestInfo;
        if (baseHttpRequestInfo == null) {
            return null;
        }
        return (C1167510gNW) GsonProtectorUtils.fromJson(InterfaceC1167540gNZ.LLZIL, baseHttpRequestInfo.requestLog, C1167510gNW.class);
    }

    public final void LJJLJ(ArrayList<Music> arrayList) {
        this.musicList = arrayList;
    }

    public final void setCursor(int i) {
        this.cursor = i;
    }

    public final void setHasMore(boolean z) {
        this.hasMore = z;
    }

    @Override // X.InterfaceC1331780keT
    public final void setRequestId(String str) {
        this.requestId = str;
    }

    @Override // X.InterfaceC1167540gNZ
    public final void setRequestInfo(BaseHttpRequestInfo baseHttpRequestInfo) {
        this.requestInfo = baseHttpRequestInfo;
    }
}
