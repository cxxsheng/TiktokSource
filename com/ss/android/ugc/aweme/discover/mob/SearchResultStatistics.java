package com.ss.android.ugc.aweme.discover.mob;

import X.C0YR2;
import X.C0ZDV;
import X.C1066960dlL;
import X.C1176270gbe;
import X.C1178580gfN;
import X.C1191480h0B;
import X.C1191620h0P;
import X.C1191630h0Q;
import X.C1972707hK;
import X.C471040ISl;
import X.InterfaceC1992507kW;
import Y.ACallableS392S0100000_4;
import android.text.TextUtils;
import bolts.Task;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.discover.mixfeed.SearchMixFeed;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import com.ss.android.ugc.aweme.discover.model.Movie;
import com.ss.android.ugc.aweme.discover.model.SearchChallenge;
import com.ss.android.ugc.aweme.discover.model.SearchMovie;
import com.ss.android.ugc.aweme.discover.model.SearchPoi;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.poi.SimplePoiInfoStruct;
import com.ss.android.ugc.aweme.profile.event.ProfileMobEvent;
import com.ss.android.ugc.aweme.search.mob.ISearchCommonMobParamProvider;
import com.ss.android.ugc.aweme.search.mob.SearchCommonMobParam;
import com.ss.android.ugc.aweme.search.mob.SearchResultShowMobEvent;
import com.ss.android.ugc.aweme.search.mob.SearchStatisticsMobEvent;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

@Deprecated(message = "")
/* loaded from: classes20.dex */
public final class SearchResultStatistics implements ISearchResultStatistics {
    public static final SearchResultStatistics INSTANCE = new SearchResultStatistics();
    public static final String[] TOKEN_TYPE = {"tag", "poi"};
    public static final Map<String, String> SHOWN_LIST = MapsKt__MapsKt.mapOf(TuplesKt.to("tag", "tag_list"), TuplesKt.to("poi", "poi_list"));
    public static Map<String, ? extends HashSet<C471040ISl>> mShownListMap = MapsKt__MapsKt.mapOf(TuplesKt.to("tag", new HashSet()), TuplesKt.to("poi", new HashSet()));
    public static final Set<String> WHITE_LIST = SetsKt__SetsKt.setOf((Object[]) new String[]{"tag_detail", "movie_detail", "discovery"});

    private final void clearShownList() {
        Iterator<Map.Entry<String, ? extends HashSet<C471040ISl>>> it = mShownListMap.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().clear();
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.mob.ISearchResultStatistics
    public void sendMusicFavouriteEvent(C1191480h0B params) {
        Intrinsics.checkNotNullParameter(params, "params");
        throw null;
    }

    private final int getSearchType(String str) {
        if (Intrinsics.areEqual(str, "tag")) {
            return 2;
        }
        return -1;
    }

    public final String getSearchId(String labelName) {
        SearchCommonMobParam searchCommonMobParamLIZ;
        String str;
        Intrinsics.checkNotNullParameter(labelName, "labelName");
        ISearchCommonMobParamProvider iSearchCommonMobParamProviderLIZ = C1178580gfN.LIZ.LIZ();
        if (iSearchCommonMobParamProviderLIZ == null || (searchCommonMobParamLIZ = iSearchCommonMobParamProviderLIZ.LIZ()) == null || (str = searchCommonMobParamLIZ.LIZ) == null) {
            return "";
        }
        return str;
    }

    private final void checkParams(SearchEnterParam searchEnterParam) {
        boolean z;
        String authorId;
        String groupId;
        StringBuilder sb = new StringBuilder(128);
        sb.append("搜索核心埋点enter_search参数缺失:");
        String enterSearchFrom = searchEnterParam.getEnterSearchFrom();
        String enterSearchFrom2 = searchEnterParam.getEnterSearchFrom();
        boolean z2 = true;
        if (enterSearchFrom2 != null && enterSearchFrom2.length() != 0) {
            z = false;
        } else {
            sb.append("enter_from为空,");
            z = true;
        }
        Set<String> set = WHITE_LIST;
        if (!CollectionsKt___CollectionsKt.contains(set, enterSearchFrom) && ((groupId = searchEnterParam.getGroupId()) == null || groupId.length() == 0)) {
            sb.append("group_id为空,");
            z = true;
        }
        if (!CollectionsKt___CollectionsKt.contains(set, enterSearchFrom) && ((authorId = searchEnterParam.getAuthorId()) == null || authorId.length() == 0)) {
            sb.append("author_id为空,");
        } else {
            z2 = z;
        }
        sb.append("请联系wenjiahao！");
        if (z2) {
            Task.call(new ACallableS392S0100000_4(sb, 9), Task.UI_THREAD_EXECUTOR);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.mob.ISearchResultStatistics
    public void sendFollowEvent(C1191630h0Q params) {
        String strLIZLLL;
        Intrinsics.checkNotNullParameter(params, "params");
        if (params.LIZLLL) {
            strLIZLLL = C1176270gbe.LIZLLL();
        } else {
            strLIZLLL = C1176270gbe.LIZLLL();
        }
        SearchStatisticsMobEvent searchStatisticsMobEvent = new SearchStatisticsMobEvent(params.LIZ);
        searchStatisticsMobEvent.LJJIJIIJI(params.LIZJ);
        searchStatisticsMobEvent.LJJJLZIJ(params.LJ);
        searchStatisticsMobEvent.LJJLIIIJL(C1972707hK.LIZ.LIZIZ(strLIZLLL));
        searchStatisticsMobEvent.LJLI(C1176270gbe.LJ);
        searchStatisticsMobEvent.LJ("to_user_id", params.LIZIZ, InterfaceC1992507kW.LIZ);
        if (!TextUtils.isEmpty(params.LJI)) {
            try {
                ProfileMobEvent.Name.valueOf(params.LIZ);
                ProfileMobEvent.LIZ(new JSONObject(params.LJI), searchStatisticsMobEvent);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.mob.sea121", "senfole", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        searchStatisticsMobEvent.post();
    }

    private final void checkParams(C0ZDV c0zdv) {
        boolean z;
        String str;
        String str2;
        String str3;
        StringBuilder sb = new StringBuilder(128);
        sb.append("搜索核心埋点search参数缺失:");
        boolean z2 = true;
        if (c0zdv.LJII && ((str3 = c0zdv.LJFF) == null || str3.length() == 0)) {
            sb.append("log_pb为空,");
            z = true;
        } else {
            z = false;
        }
        if (c0zdv.LJI == null) {
            sb.append("enter_from,group_id,author_id为空,");
            z = true;
        }
        String str4 = c0zdv.LIZLLL;
        if ((str4 == null || str4.length() == 0) && (((str = c0zdv.LJIILL) == null || str.length() == 0) && ((str2 = c0zdv.LJIILLIIL) == null || str2.length() == 0))) {
            sb.append("enter_method为空,");
        } else {
            z2 = z;
        }
        sb.append("请联系wenjiahao！");
        if (z2) {
            Task.call(new ACallableS392S0100000_4(sb, 10), Task.UI_THREAD_EXECUTOR);
        }
    }

    public final <T> void addShownList(List<? extends T> list) {
        C471040ISl c471040ISl;
        String cid;
        String poiId;
        if (list != null) {
            for (T t2 : list) {
                String challengeId = null;
                if (t2 instanceof SearchMixFeed) {
                    SearchResultStatistics searchResultStatistics = INSTANCE;
                    SearchMixFeed searchMixFeed = (SearchMixFeed) t2;
                    searchResultStatistics.addShownList(searchMixFeed.getChallengeList());
                    searchResultStatistics.addShownList(searchMixFeed.getPoiList());
                } else {
                    String str = "tag";
                    if (t2 instanceof SearchChallenge) {
                        Challenge challenge = ((SearchChallenge) t2).getChallenge();
                        if (challenge == null || (cid = challenge.getCid()) == null) {
                            cid = "";
                        }
                        c471040ISl = new C471040ISl(cid, false);
                    } else if (t2 instanceof SearchPoi) {
                        SimplePoiInfoStruct simplePoiInfoStructLIZ = ((SearchPoi) t2).LIZ();
                        if (simplePoiInfoStructLIZ == null || (poiId = simplePoiInfoStructLIZ.getPoiId()) == null) {
                            poiId = "";
                        }
                        c471040ISl = new C471040ISl(poiId, false);
                        str = "poi";
                    } else if (t2 instanceof SearchMovie) {
                        Movie movie = ((SearchMovie) t2).getMovie();
                        if (movie != null) {
                            challengeId = movie.getChallengeId();
                        }
                        c471040ISl = new C471040ISl(String.valueOf(challengeId), true);
                    }
                    HashSet<C471040ISl> hashSet = mShownListMap.get(str);
                    if (hashSet != null) {
                        hashSet.add(c471040ISl);
                    }
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.mob.ISearchResultStatistics
    public void sendVideoPlayEvent(C1191620h0P params) {
        String authorUid;
        String aid;
        String str;
        String aid2;
        String str2;
        int duration;
        String strValueOf;
        Intrinsics.checkNotNullParameter(params, "params");
        String strLIZLLL = C1176270gbe.LIZLLL();
        SearchStatisticsMobEvent searchStatisticsMobEvent = new SearchStatisticsMobEvent(params.LIZ);
        searchStatisticsMobEvent.LJJIJIIJI(params.LIZJ);
        Aweme aweme = params.LIZIZ;
        Video video = null;
        if (aweme != null) {
            authorUid = aweme.getAuthorUid();
        } else {
            authorUid = null;
        }
        searchStatisticsMobEvent.LJJIFFI(authorUid);
        Aweme aweme2 = params.LIZIZ;
        if (aweme2 != null) {
            aid = aweme2.getAid();
        } else {
            aid = null;
        }
        searchStatisticsMobEvent.LJJIJIL(aid);
        searchStatisticsMobEvent.LJJLIIIJL(C1972707hK.LIZ.LIZIZ(strLIZLLL));
        searchStatisticsMobEvent.LJJLIIIJ(strLIZLLL);
        searchStatisticsMobEvent.LJJJ(params.LJFF);
        if (Intrinsics.areEqual(C1176270gbe.LJFF, "general_search")) {
            str = "general";
        } else {
            str = C1176270gbe.LJFF;
        }
        searchStatisticsMobEvent.LJLIIIL(str);
        searchStatisticsMobEvent.LJLI(C1176270gbe.LJ);
        searchStatisticsMobEvent.LJJLIIJ(Integer.valueOf(C1176270gbe.LJI));
        if (Intrinsics.areEqual(params.LIZ, "search_video_play") || Intrinsics.areEqual(params.LIZ, "search_play_time")) {
            Aweme aweme3 = params.LIZIZ;
            if (aweme3 == null || (aid2 = aweme3.getAid()) == null) {
                aid2 = "";
            }
            searchStatisticsMobEvent.LIZLLL("list_item_id", aid2);
        }
        Aweme aweme4 = params.LIZIZ;
        if (aweme4 != null) {
            Intrinsics.checkNotNull(aweme4);
            for (Map.Entry entry : ((HashMap) C0YR2.LIZLLL(aweme4, params.LIZ, params.LIZJ)).entrySet()) {
                String str3 = (String) entry.getValue();
                if (str3 instanceof String) {
                    searchStatisticsMobEvent.LIZLLL((String) entry.getKey(), str3);
                } else {
                    searchStatisticsMobEvent.LIZLLL((String) entry.getKey(), str3);
                }
            }
        }
        long j = params.LIZLLL;
        if (j >= 0) {
            searchStatisticsMobEvent.LIZLLL("duration", String.valueOf(j));
            Aweme aweme5 = params.LIZIZ;
            if (aweme5 != null && aweme5.getVideo() != null) {
                Aweme aweme6 = params.LIZIZ;
                if (aweme6 != null) {
                    video = aweme6.getVideo();
                }
                Intrinsics.checkNotNull(video);
                duration = video.getDuration();
            } else {
                duration = 0;
            }
            float f = (params.LIZLLL * 1.0f) / duration;
            if (f > 1.0f) {
                strValueOf = ProfileManager.VERSION;
            } else {
                strValueOf = String.valueOf(f);
            }
            searchStatisticsMobEvent.LIZLLL("percentage", strValueOf);
        }
        if (C1066960dlL.LIZ) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        searchStatisticsMobEvent.LIZLLL("is_fullscreen", str2);
        if (!TextUtils.isEmpty(params.LJI)) {
            try {
                ProfileMobEvent.Name.valueOf(params.LIZ);
                ProfileMobEvent.LIZ(new JSONObject(params.LJI), searchStatisticsMobEvent);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.mob.sea121", "senviple", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        searchStatisticsMobEvent.post();
    }

    @Deprecated(message = "DA说上报一个list形式的show埋点已经废弃了")
    public final void sendSearchResultShow(String labelName, String keyword) {
        Intrinsics.checkNotNullParameter(labelName, "labelName");
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        if (getSearchType(labelName) < 0) {
            return;
        }
        String strLIZLLL = C1176270gbe.LIZLLL();
        HashSet<C471040ISl> hashSet = mShownListMap.get(labelName);
        if (hashSet == null) {
            hashSet = new HashSet<>();
        }
        if (hashSet.size() > 0) {
            String str = "general_search";
            if (!TextUtils.equals(labelName, "general_search")) {
                str = "search_result";
            }
            SearchResultShowMobEvent searchResultShowMobEvent = new SearchResultShowMobEvent(null);
            searchResultShowMobEvent.LJJIJIIJI(str);
            searchResultShowMobEvent.LJZ(labelName);
            searchResultShowMobEvent.LJJZ(keyword);
            searchResultShowMobEvent.LJJLIIIJ(strLIZLLL);
            searchResultShowMobEvent.LJJLL(strLIZLLL);
            searchResultShowMobEvent.LJJLIIIJL(C1972707hK.LIZ.LIZIZ(strLIZLLL));
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(hashSet, 10));
            Iterator<C471040ISl> it = hashSet.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(it.next().LIZIZ ? 1 : 0));
            }
            searchResultShowMobEvent.LJLLI(arrayList.toString());
            searchResultShowMobEvent.appendExtraParams(C0YR2.LIZLLL(null, "search_result_show", str));
            String str2 = SHOWN_LIST.get(labelName);
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(hashSet, 10));
            Iterator<C471040ISl> it2 = hashSet.iterator();
            while (it2.hasNext()) {
                arrayList2.add(it2.next().LIZ);
            }
            String string = arrayList2.toString();
            searchResultShowMobEvent.getClass();
            searchResultShowMobEvent.LJ(str2, string, InterfaceC1992507kW.LIZ);
            searchResultShowMobEvent.post();
        }
        clearShownList();
    }

    public final void sendChallengeFavouriteEvent(String event, String enterFrom, String tagId, boolean z) {
        String strLIZLLL;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(tagId, "tagId");
        if (z) {
            strLIZLLL = C1176270gbe.LIZLLL();
        } else {
            strLIZLLL = C1176270gbe.LIZLLL();
        }
        SearchStatisticsMobEvent searchStatisticsMobEvent = new SearchStatisticsMobEvent(event);
        searchStatisticsMobEvent.LJJIJIIJI(enterFrom);
        searchStatisticsMobEvent.LJJLIIIJL(C1972707hK.LIZ.LIZIZ(strLIZLLL));
        searchStatisticsMobEvent.LJLI(C1176270gbe.LJ);
        searchStatisticsMobEvent.post();
    }

    public final void sendPoiFavouriteEvent(String event, String enterFrom, String poiId, boolean z) {
        String strLIZLLL;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(poiId, "poiId");
        if (z) {
            strLIZLLL = C1176270gbe.LIZLLL();
        } else {
            strLIZLLL = C1176270gbe.LIZLLL();
        }
        SearchStatisticsMobEvent searchStatisticsMobEvent = new SearchStatisticsMobEvent(event);
        searchStatisticsMobEvent.LJJIJIIJI(enterFrom);
        searchStatisticsMobEvent.LJJLIIIJL(C1972707hK.LIZ.LIZIZ(strLIZLLL));
        searchStatisticsMobEvent.LJLI(C1176270gbe.LJ);
        searchStatisticsMobEvent.LJ("poi_id", poiId, InterfaceC1992507kW.LIZ);
        searchStatisticsMobEvent.post();
    }
}
