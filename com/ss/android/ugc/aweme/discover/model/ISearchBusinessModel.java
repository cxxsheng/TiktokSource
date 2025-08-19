package com.ss.android.ugc.aweme.discover.model;

import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.commercialize.model.SearchAdInfo;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.GlobalDoodleConfig;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.SearchBackgroundConfig;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.WaterfallSearchBackgroundConfig;
import com.ss.android.ugc.aweme.discover.model.immersive.SearchImmersiveConfig;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import java.util.List;

/* loaded from: classes15.dex */
public interface ISearchBusinessModel {
    JsonObject LIZJ();

    SearchPreventSuicide LJIIJJI();

    SearchAdInfo LJIJJ();

    WaterfallSearchBackgroundConfig LJIL();

    void LJJJJIZL();

    SearchNilText LJJJJL();

    SearchImmersiveConfig LJJJJZI();

    void LJJLI();

    GuideSearchWordsExtra LJJLIIIIJ();

    String LJJLIIIJ();

    Boolean getDisableFeedScroll();

    int getErrorCode();

    GlobalDoodleConfig getGlobalDoodleConfig();

    List<GuideSearchWord> getGuideSearchWordList();

    GuideSearchWordsV2 getGuideSearchWordsV2();

    LogPbBean getLogPb();

    String getMessage();

    QueryCorrectInfo getQueryCorrectInfo();

    String getRequestId();

    SearchBackgroundConfig getSearchBackgroundConfig();

    SearchNilInfo getSearchNilInfo();

    void setRequestId(String str);
}
