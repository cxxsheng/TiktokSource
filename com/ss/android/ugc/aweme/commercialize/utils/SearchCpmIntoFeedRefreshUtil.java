package com.ss.android.ugc.aweme.commercialize.utils;

import X.InterfaceC772820UDd;
import bolts.Task;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.commercialize.utils.SearchCpmIntoFeedRefreshUtil;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.mob.SearchCpmIntoFeedRefreshMobEvent;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class SearchCpmIntoFeedRefreshUtil implements InterfaceC772820UDd {
    public static Aweme LIZIZ;
    public static String LIZJ;
    public static final SearchCpmIntoFeedRefreshUtil LIZ = new SearchCpmIntoFeedRefreshUtil();
    public static final SearchCpmIntoFeedRefreshUtil$recentAwemeIdMap$1 LIZLLL = new SearchCpmIntoFeedRefreshUtil$recentAwemeIdMap$1();

    public static boolean LIZ(Aweme aweme) {
        Room roomLIZ;
        if (aweme != null && aweme.getAwemeType() == 101 && AwemeUtilsKt.LIZ(aweme) != null && ((roomLIZ = AwemeUtilsKt.LIZ(aweme)) == null || roomLIZ.getId() != 0)) {
            return true;
        }
        return false;
    }

    public static void LIZIZ(final String str, final String str2, final String str3, final String str4, final String str5) {
        if (LIZIZ == null) {
            return;
        }
        if (Intrinsics.areEqual("normal_search", str) || Intrinsics.areEqual("search_sug", str) || Intrinsics.areEqual("video_search", str) || Intrinsics.areEqual("click_recom", str) || Intrinsics.areEqual("related_search_keyword", str) || Intrinsics.areEqual("related_search_keywords", str) || Intrinsics.areEqual("guide_search", str) || Intrinsics.areEqual("switch_tab", str) || Intrinsics.areEqual("click_bubble", str) || Intrinsics.areEqual("search_history", str) || Intrinsics.areEqual("recom_search", str) || Intrinsics.areEqual("default_search_keyword", str) || Intrinsics.areEqual("ad_related_search_anchor", str) || (Intrinsics.areEqual(str, "related_search_anchor") && Intrinsics.areEqual(LIZJ, "homepage_hot"))) {
            Task.call(new Callable() { // from class: X.0hVl
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    SearchCpmIntoFeedRefreshMobEvent searchCpmIntoFeedRefreshMobEvent;
                    String aid;
                    String nickname;
                    String desc;
                    User author;
                    String requestId;
                    String creativeIdStr;
                    String title;
                    AwemeRawAd awemeRawAdLIZIZ;
                    Long lValueOf;
                    String idString;
                    Room roomLIZ;
                    Room roomLIZ2;
                    com.bytedance.android.live.base.model.user.User owner;
                    Room roomLIZ3;
                    SearchCpmIntoFeedRefreshUtil searchCpmIntoFeedRefreshUtil = SearchCpmIntoFeedRefreshUtil.LIZ;
                    String str6 = str;
                    String str7 = str2;
                    String str8 = str3;
                    String str9 = str4;
                    String str10 = str5;
                    searchCpmIntoFeedRefreshUtil.getClass();
                    StringBuffer stringBuffer = new StringBuffer();
                    for (Map.Entry<String, String> entry : SearchCpmIntoFeedRefreshUtil.LIZLLL.entrySet()) {
                        entry.getValue();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(entry.getValue());
                        sb.append(',');
                        stringBuffer.append(StringBuilderCache.release(sb));
                    }
                    String strSubstring = stringBuffer.substring(0, stringBuffer.length() - 1);
                    if (SearchCpmIntoFeedRefreshUtil.LIZ(SearchCpmIntoFeedRefreshUtil.LIZIZ)) {
                        searchCpmIntoFeedRefreshMobEvent = new SearchCpmIntoFeedRefreshMobEvent("search_cpm_into_feed_refresh_live");
                        Aweme aweme = SearchCpmIntoFeedRefreshUtil.LIZIZ;
                        String title2 = null;
                        if (aweme != null && (roomLIZ3 = AwemeUtilsKt.LIZ(aweme)) != null) {
                            lValueOf = Long.valueOf(roomLIZ3.getId());
                        } else {
                            lValueOf = null;
                        }
                        searchCpmIntoFeedRefreshMobEvent.LJJI("from_room_id", String.valueOf(lValueOf));
                        Aweme aweme2 = SearchCpmIntoFeedRefreshUtil.LIZIZ;
                        if (aweme2 != null && (roomLIZ2 = AwemeUtilsKt.LIZ(aweme2)) != null && (owner = roomLIZ2.getOwner()) != null) {
                            idString = owner.getIdString();
                        } else {
                            idString = null;
                        }
                        searchCpmIntoFeedRefreshMobEvent.LJJI("from_anchor_id", idString);
                        Aweme aweme3 = SearchCpmIntoFeedRefreshUtil.LIZIZ;
                        if (aweme3 != null && (roomLIZ = AwemeUtilsKt.LIZ(aweme3)) != null) {
                            title2 = roomLIZ.getTitle();
                        }
                        searchCpmIntoFeedRefreshMobEvent.LIZLLL("video_description", title2);
                    } else {
                        searchCpmIntoFeedRefreshMobEvent = new SearchCpmIntoFeedRefreshMobEvent("search_cpm_into_feed_refresh");
                        Aweme aweme4 = SearchCpmIntoFeedRefreshUtil.LIZIZ;
                        if (aweme4 == null || (aid = aweme4.getAid()) == null) {
                            aid = "";
                        }
                        searchCpmIntoFeedRefreshMobEvent.LJJI("from_video_id", aid);
                        searchCpmIntoFeedRefreshMobEvent.LJJI("video_list", strSubstring);
                        Aweme aweme5 = SearchCpmIntoFeedRefreshUtil.LIZIZ;
                        if (aweme5 == null || (author = aweme5.getAuthor()) == null || (nickname = author.getNickname()) == null) {
                            nickname = "";
                        }
                        searchCpmIntoFeedRefreshMobEvent.LIZLLL("video_up", nickname);
                        Aweme aweme6 = SearchCpmIntoFeedRefreshUtil.LIZIZ;
                        if (aweme6 == null || (desc = aweme6.getDesc()) == null) {
                            desc = "";
                        }
                        searchCpmIntoFeedRefreshMobEvent.LIZLLL("video_description", desc);
                    }
                    Aweme aweme7 = SearchCpmIntoFeedRefreshUtil.LIZIZ;
                    if (aweme7 == null || (requestId = aweme7.getRequestId()) == null) {
                        requestId = "";
                    }
                    searchCpmIntoFeedRefreshMobEvent.LJJI("from_feed_rid", requestId);
                    Aweme aweme8 = SearchCpmIntoFeedRefreshUtil.LIZIZ;
                    if (aweme8 == null || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme8)) == null || (creativeIdStr = awemeRawAdLIZIZ.getCreativeIdStr()) == null) {
                        creativeIdStr = "";
                    }
                    searchCpmIntoFeedRefreshMobEvent.LJJI("from_cid", creativeIdStr);
                    String str11 = SearchCpmIntoFeedRefreshUtil.LIZJ;
                    if (str11 == null) {
                        str11 = "";
                    }
                    searchCpmIntoFeedRefreshMobEvent.LJJI("from_channel_id", str11);
                    Aweme aweme9 = SearchCpmIntoFeedRefreshUtil.LIZIZ;
                    if (aweme9 == null || (title = aweme9.getTitle()) == null) {
                        title = "";
                    }
                    searchCpmIntoFeedRefreshMobEvent.LJJI("from_title", title);
                    if (str7 == null) {
                        str7 = "";
                    }
                    searchCpmIntoFeedRefreshMobEvent.LJJI("query", str7);
                    if (str8 == null) {
                        str8 = "";
                    }
                    searchCpmIntoFeedRefreshMobEvent.LJJLL(str8);
                    if (str6 == null) {
                        str6 = "";
                    }
                    searchCpmIntoFeedRefreshMobEvent.LJJI("search_source", str6);
                    if (str9 == null) {
                        str9 = "";
                    }
                    searchCpmIntoFeedRefreshMobEvent.LJJI("link_list", str9);
                    if (str10 == null) {
                        str10 = "";
                    }
                    searchCpmIntoFeedRefreshMobEvent.LJ("feed_extra", str10, InterfaceC1992507kW.LIZ);
                    searchCpmIntoFeedRefreshMobEvent.post();
                    return Unit.INSTANCE;
                }
            }, MobClickHelper.getExecutorService());
        }
    }
}
