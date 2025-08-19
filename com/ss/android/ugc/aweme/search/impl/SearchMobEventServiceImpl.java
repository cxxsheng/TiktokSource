package com.ss.android.ugc.aweme.search.impl;

import X.AbstractC20793016Ib;
import androidx.fragment.app.Fragment;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.dsp.DspBaseHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.search.api.ISearchMobEventService;
import com.ss.android.ugc.aweme.search.comment.mob.event.ClickTickerIconEntranceEvent;
import com.ss.android.ugc.aweme.search.comment.mob.event.ShowTickerIconEntranceEvent;
import com.ss.android.ugc.aweme.search.mob.BaseMobEvent;
import com.ss.android.ugc.aweme.search.mob.GeneralMobEvent;
import com.ss.android.ugc.aweme.search.mob.SearchEtCopyPasteMobEvent;
import com.ss.android.ugc.aweme.search.mob.TrendingShowMaskedMobEvent;
import com.ss.android.ugc.aweme.search.mob.TrendingShowMobEvent;
import com.ss.android.ugc.aweme.search.mob.TrendingWordsClickMobEvent;
import com.ss.android.ugc.aweme.search.mob.TrendingWordsShowMaskedMobEvent;
import com.ss.android.ugc.aweme.search.mob.TrendingWordsShowMobEvent;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class SearchMobEventServiceImpl implements ISearchMobEventService {

    public static final class Event extends BaseMobEvent<Event> {
        public Event() {
            super("show_search");
        }
    }

    @Override // com.ss.android.ugc.aweme.search.api.ISearchMobEventService
    public final void mobGeneralEvent(String eventName, AbstractC20793016Ib<?> originEvent, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(originEvent, "originEvent");
        GeneralMobEvent generalMobEvent = new GeneralMobEvent(eventName);
        generalMobEvent.cloneParams(originEvent);
        if (map != null) {
            generalMobEvent.LIZIZ(map);
        }
        generalMobEvent.post();
    }

    @Override // com.ss.android.ugc.aweme.search.api.ISearchMobEventService
    public final void onSearchEntranceShow(String str, Aweme aweme, Map<String, String> map) {
        String aid;
        Event event = new Event();
        event.LJJI("enter_from", str);
        String authorUid = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        event.LJJI("group_id", aid);
        if (aweme != null) {
            authorUid = aweme.getAuthorUid();
        }
        event.LJJIFFI(authorUid);
        if (map != null) {
            event.appendExtraParams(map);
        }
        event.post();
    }

    @Override // com.ss.android.ugc.aweme.search.api.ISearchMobEventService
    public final void mobShowTickerIconEntrance(Aweme aweme, String str, Fragment fragment) {
        String str2;
        String groupIdForMob;
        Music music;
        String mid;
        if (DspBaseHelper.LJIIJ().LJFF(false)) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        ShowTickerIconEntranceEvent showTickerIconEntranceEvent = new ShowTickerIconEntranceEvent();
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        PageFinder pageFinderVia = PageFinder.via(fragment);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        showTickerIconEntranceEvent.LJJIIZ(btmSDK.createReportParams("a1128.b0438.c82576.d0", pageFinderVia));
        String str3 = "";
        if (aweme == null || (groupIdForMob = aweme.getGroupIdForMob()) == null) {
            groupIdForMob = "";
        }
        showTickerIconEntranceEvent.LJJI("group_id", groupIdForMob);
        if (aweme != null && (music = aweme.getMusic()) != null && (mid = music.getMid()) != null) {
            str3 = mid;
        }
        showTickerIconEntranceEvent.LJJI("music_id", str3);
        showTickerIconEntranceEvent.LJJI("is_install_luna", str2);
        showTickerIconEntranceEvent.LJJI("meta_song_id", str);
        showTickerIconEntranceEvent.LJJI("ticker_icon_type", "luna_logo");
        showTickerIconEntranceEvent.LJJI("is_related_bar", ProfileManager.VERSION);
        showTickerIconEntranceEvent.post();
    }

    @Override // com.ss.android.ugc.aweme.search.api.ISearchMobEventService
    public final void searchEtPasteText(String enterFrom, String actionType, String str, String str2) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        SearchEtCopyPasteMobEvent searchEtCopyPasteMobEvent = new SearchEtCopyPasteMobEvent();
        searchEtCopyPasteMobEvent.LJJIJIIJI(enterFrom);
        searchEtCopyPasteMobEvent.LJJJJI(actionType);
        searchEtCopyPasteMobEvent.LJJIFFI(str);
        searchEtCopyPasteMobEvent.LJJIJIL(str2);
        searchEtCopyPasteMobEvent.post();
    }

    @Override // com.ss.android.ugc.aweme.search.api.ISearchMobEventService
    public final void mobClickTickerIconEntrance(Aweme aweme, String str, String str2, Fragment fragment) {
        String str3;
        String groupIdForMob;
        Music music;
        String mid;
        if (DspBaseHelper.LJIIJ().LJFF(false)) {
            str3 = ProfileManager.VERSION;
        } else {
            str3 = "0";
        }
        ClickTickerIconEntranceEvent clickTickerIconEntranceEvent = new ClickTickerIconEntranceEvent();
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        PageFinder pageFinderVia = PageFinder.via(fragment);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        clickTickerIconEntranceEvent.LJJIIZ(btmSDK.createReportParams("a1128.b0438.c82576.d0", pageFinderVia));
        String str4 = "";
        if (aweme == null || (groupIdForMob = aweme.getGroupIdForMob()) == null) {
            groupIdForMob = "";
        }
        clickTickerIconEntranceEvent.LJJI("group_id", groupIdForMob);
        if (aweme != null && (music = aweme.getMusic()) != null && (mid = music.getMid()) != null) {
            str4 = mid;
        }
        clickTickerIconEntranceEvent.LJJI("music_id", str4);
        clickTickerIconEntranceEvent.LJJI("is_install_luna", str3);
        clickTickerIconEntranceEvent.LJJI("meta_song_id", str);
        clickTickerIconEntranceEvent.LJJI("ticker_icon_type", "luna_logo");
        clickTickerIconEntranceEvent.LJJI("page", str2);
        clickTickerIconEntranceEvent.LJJI("is_related_bar", ProfileManager.VERSION);
        clickTickerIconEntranceEvent.post();
    }

    @Override // com.ss.android.ugc.aweme.search.api.ISearchMobEventService
    public final void mobTrendingShowMasked(int i, String wordsSource, String searchPosition, String enterGroupId, Map<String, String> extra, Fragment fragment) {
        Intrinsics.checkNotNullParameter(wordsSource, "wordsSource");
        Intrinsics.checkNotNullParameter(searchPosition, "searchPosition");
        Intrinsics.checkNotNullParameter(enterGroupId, "enterGroupId");
        Intrinsics.checkNotNullParameter(extra, "extra");
        TrendingShowMaskedMobEvent trendingShowMaskedMobEvent = new TrendingShowMaskedMobEvent();
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        PageFinder pageFinderVia = PageFinder.via(fragment);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        trendingShowMaskedMobEvent.LJJIIZ(btmSDK.createReportParams("a1128.b0438.c82576.d0", pageFinderVia));
        trendingShowMaskedMobEvent.LLIIJI(Integer.valueOf(i));
        trendingShowMaskedMobEvent.LLIIL(wordsSource);
        trendingShowMaskedMobEvent.LJZI(searchPosition);
        trendingShowMaskedMobEvent.LJJIJIIJIL(enterGroupId);
        trendingShowMaskedMobEvent.appendExtraParams(extra);
        TrendingShowMaskedMobEvent trendingShowMaskedMobEvent2 = trendingShowMaskedMobEvent;
        trendingShowMaskedMobEvent2.LJLJLJ();
        trendingShowMaskedMobEvent2.post();
    }

    @Override // com.ss.android.ugc.aweme.search.api.ISearchMobEventService
    public final void mobTrendingWordsShowMasked(String wordsSource, String wordsContent, String groupId, String searchPosition, String enterGroupId, Map<String, String> extra, Fragment fragment) {
        Intrinsics.checkNotNullParameter(wordsSource, "wordsSource");
        Intrinsics.checkNotNullParameter(wordsContent, "wordsContent");
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        Intrinsics.checkNotNullParameter(searchPosition, "searchPosition");
        Intrinsics.checkNotNullParameter(enterGroupId, "enterGroupId");
        Intrinsics.checkNotNullParameter(extra, "extra");
        TrendingWordsShowMaskedMobEvent trendingWordsShowMaskedMobEvent = new TrendingWordsShowMaskedMobEvent();
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        PageFinder pageFinderVia = PageFinder.via(fragment);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        trendingWordsShowMaskedMobEvent.LJJIIZ(btmSDK.createReportParams("a1128.b0438.c82576.d0", pageFinderVia));
        trendingWordsShowMaskedMobEvent.LLIIL(wordsSource);
        trendingWordsShowMaskedMobEvent.LLIIIZ(wordsContent);
        trendingWordsShowMaskedMobEvent.LJJIJIL(groupId);
        trendingWordsShowMaskedMobEvent.LJZI(searchPosition);
        trendingWordsShowMaskedMobEvent.LJJIJIIJIL(enterGroupId);
        trendingWordsShowMaskedMobEvent.appendExtraParams(extra);
        TrendingWordsShowMaskedMobEvent trendingWordsShowMaskedMobEvent2 = trendingWordsShowMaskedMobEvent;
        trendingWordsShowMaskedMobEvent2.LJLJLJ();
        trendingWordsShowMaskedMobEvent2.post();
    }

    @Override // com.ss.android.ugc.aweme.search.api.ISearchMobEventService
    public final void mobTrendingShow(int i, String wordsSource, String searchPosition, String enterGroupId, String str, String str2, String str3, Map<String, String> map, Fragment fragment) {
        Intrinsics.checkNotNullParameter(wordsSource, "wordsSource");
        Intrinsics.checkNotNullParameter(searchPosition, "searchPosition");
        Intrinsics.checkNotNullParameter(enterGroupId, "enterGroupId");
        TrendingShowMobEvent trendingShowMobEvent = new TrendingShowMobEvent();
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        PageFinder pageFinderVia = PageFinder.via(fragment);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        trendingShowMobEvent.LJJIIZ(btmSDK.createReportParams("a1128.b0438.c82576.d0", pageFinderVia));
        trendingShowMobEvent.LLIIJI(Integer.valueOf(i));
        trendingShowMobEvent.LLIIL(wordsSource);
        trendingShowMobEvent.LJZI(searchPosition);
        trendingShowMobEvent.LJJIJIIJIL(enterGroupId);
        trendingShowMobEvent.LJZL(str);
        trendingShowMobEvent.LJJI("words_list", str2);
        Intrinsics.checkNotNull(trendingShowMobEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.TrendingWordsMobEvent");
        trendingShowMobEvent.LJJI("real_words_list", str3);
        Intrinsics.checkNotNull(trendingShowMobEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.TrendingWordsMobEvent");
        trendingShowMobEvent.LJLJLJ();
        trendingShowMobEvent.appendExtraParams(map);
        trendingShowMobEvent.post();
    }

    @Override // com.ss.android.ugc.aweme.search.api.ISearchMobEventService
    public final void mobTrendingWordsClick(String wordsSource, String wordsContent, String groupId, String searchPosition, String enterGroupId, String str, String str2, String str3, Integer num, Map<String, String> map, String str4, String str5, String str6, Fragment fragment) {
        Intrinsics.checkNotNullParameter(wordsSource, "wordsSource");
        Intrinsics.checkNotNullParameter(wordsContent, "wordsContent");
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        Intrinsics.checkNotNullParameter(searchPosition, "searchPosition");
        Intrinsics.checkNotNullParameter(enterGroupId, "enterGroupId");
        TrendingWordsClickMobEvent trendingWordsClickMobEvent = new TrendingWordsClickMobEvent();
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        PageFinder pageFinderVia = PageFinder.via(fragment);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        trendingWordsClickMobEvent.LJJIIZ(btmSDK.createReportParams("a1128.b0438.c82576.d0", pageFinderVia));
        trendingWordsClickMobEvent.LLIIL(wordsSource);
        trendingWordsClickMobEvent.LLIIIZ(wordsContent);
        trendingWordsClickMobEvent.LJJIJIL(groupId);
        trendingWordsClickMobEvent.LJZI(searchPosition);
        trendingWordsClickMobEvent.LJJIJIIJIL(enterGroupId);
        trendingWordsClickMobEvent.LJZL(str);
        trendingWordsClickMobEvent.LJJI("words_list", str2);
        Intrinsics.checkNotNull(trendingWordsClickMobEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.TrendingWordsMobEvent");
        trendingWordsClickMobEvent.LJJI("real_words_list", str3);
        Intrinsics.checkNotNull(trendingWordsClickMobEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.TrendingWordsMobEvent");
        trendingWordsClickMobEvent.LJJLIIJ(num);
        trendingWordsClickMobEvent.LLFZ(str4);
        trendingWordsClickMobEvent.LLI(str5);
        trendingWordsClickMobEvent.appendExtraParams(map);
        TrendingWordsClickMobEvent trendingWordsClickMobEvent2 = trendingWordsClickMobEvent;
        trendingWordsClickMobEvent2.LJLJLJ();
        trendingWordsClickMobEvent2.LJJI("refresh_way", str6);
        trendingWordsClickMobEvent2.post();
    }

    @Override // com.ss.android.ugc.aweme.search.api.ISearchMobEventService
    public final void mobTrendingWordsShow(String wordsSource, String wordsContent, String groupId, String searchPosition, String enterGroupId, String str, String str2, String str3, Integer num, Map<String, String> map, String str4, String str5, String str6, Fragment fragment) {
        Intrinsics.checkNotNullParameter(wordsSource, "wordsSource");
        Intrinsics.checkNotNullParameter(wordsContent, "wordsContent");
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        Intrinsics.checkNotNullParameter(searchPosition, "searchPosition");
        Intrinsics.checkNotNullParameter(enterGroupId, "enterGroupId");
        TrendingWordsShowMobEvent trendingWordsShowMobEvent = new TrendingWordsShowMobEvent();
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        PageFinder pageFinderVia = PageFinder.via(fragment);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        trendingWordsShowMobEvent.LJJIIZ(btmSDK.createReportParams("a1128.b0438.c82576.d0", pageFinderVia));
        trendingWordsShowMobEvent.LLIIL(wordsSource);
        trendingWordsShowMobEvent.LLIIIZ(wordsContent);
        trendingWordsShowMobEvent.LJJIJIL(groupId);
        trendingWordsShowMobEvent.LJZI(searchPosition);
        trendingWordsShowMobEvent.LJJIJIIJIL(enterGroupId);
        trendingWordsShowMobEvent.LJZL(str);
        trendingWordsShowMobEvent.LJJI("words_list", str2);
        Intrinsics.checkNotNull(trendingWordsShowMobEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.TrendingWordsMobEvent");
        trendingWordsShowMobEvent.LJJI("real_words_list", str3);
        Intrinsics.checkNotNull(trendingWordsShowMobEvent, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.mob.TrendingWordsMobEvent");
        trendingWordsShowMobEvent.LJJLIIJ(num);
        trendingWordsShowMobEvent.LLFZ(str4);
        trendingWordsShowMobEvent.LLI(str5);
        trendingWordsShowMobEvent.appendExtraParams(map);
        TrendingWordsShowMobEvent trendingWordsShowMobEvent2 = trendingWordsShowMobEvent;
        trendingWordsShowMobEvent2.LJJI("refresh_way", str6);
        trendingWordsShowMobEvent2.LJLJLJ();
        trendingWordsShowMobEvent2.post();
    }
}
