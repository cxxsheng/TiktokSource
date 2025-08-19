package com.ss.android.ugc.aweme.feed.bottombar.provider;

import X.C1080210e6i;
import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.BottomBarContent;
import com.ss.android.ugc.aweme.feed.model.BottomBarInfo;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.ui.QUIAction;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.search.SearchServiceDelegate;
import com.ss.android.ugc.aweme.search.api.ISearchMobEventService;
import com.ss.ugc.aweme.PlayProgressStruct;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes18.dex */
public final class FeedBottomSearchMusicBarProvider implements IBottomBarProvider {
    public static volatile FeedBottomSearchMusicBarProvider a;

    public static FeedBottomSearchMusicBarProvider LJIIIZ() {
        if (a == null) {
            synchronized (FeedBottomSearchMusicBarProvider.class) {
                if (a == null) {
                    a = new FeedBottomSearchMusicBarProvider();
                }
            }
        }
        return a;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final List<String> LJIILJJIL() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final boolean LJIJI() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final String LJIJJLI() {
        return "related_search_music";
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final boolean LJIIIIZZ() {
        return C1080210e6i.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final boolean LIZIZ(VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final HashMap<String, String> LIZJ(VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        return null;
    }

    public final HashMap<String, String> LJ(VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final BottomBarContent LJI(BottomBarInfo bottomBarInfo) {
        return C1080210e6i.LJ(bottomBarInfo);
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final boolean LJIILIIL(VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        return false;
    }

    public final HashMap<String, String> LJIJJ(VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        return null;
    }

    public static String LJIIZILJ(BottomBarInfo bottomBarInfo) {
        String str;
        String strOptString;
        Object objCreateFailure;
        if (bottomBarInfo == null || (str = bottomBarInfo.extra) == null) {
            return "";
        }
        try {
            strOptString = new JSONObject(str).optString("meta_song_id", "");
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        } catch (Throwable th) {
            th = th;
            strOptString = "";
        }
        try {
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th2) {
            th = th2;
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.bo.pro4.FeedBottomSearchMusicBarProvider", "getMusicMetaSongId", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            Result.m1865boximpl(objCreateFailure);
            return strOptString;
        }
        Result.m1865boximpl(objCreateFailure);
        return strOptString;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final String LJIILL(VideoItemParams videoItemParams, String str) {
        C1080210e6i.LJI(str, videoItemParams);
        return str;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final boolean LJIIJ(BottomBarInfo bottomBarInfo, VideoItemParams videoItemParams) {
        C1080210e6i.LIZ(videoItemParams, bottomBarInfo);
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final BottomBarContent LJIIL(View view, BottomBarInfo bottomBarInfo) {
        return C1080210e6i.LIZLLL(view, bottomBarInfo);
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final void LJIJ(View view, VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final int LJIL(int i, VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        return i;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final void LJJIFFI(View view, VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(view, "view");
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final HashMap LIZ(BottomBarInfo bottomBarInfo, VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        LJIJJ(videoItemParams);
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final HashMap LJIILLIIL(BottomBarInfo bottomBarInfo, VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        LJ(videoItemParams);
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final void LIZLLL(VideoItemParams videoItemParams, View view, BottomBarInfo bottomBarInfo) {
        C1080210e6i.LJIIJJI(videoItemParams, view);
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final void LJFF(VideoItemParams videoItemParams, View view, BottomBarInfo bottomBarInfo) {
        C1080210e6i.LJIIJ(videoItemParams, view, bottomBarInfo);
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final void LJIIJJI(VideoItemParams videoItemParams, View view, BottomBarInfo bottomBarInfo) {
        C1080210e6i.LJII(videoItemParams, view, bottomBarInfo);
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final void LJJ(VideoItemParams videoItemParams, View view, BottomBarInfo bottomBarInfo) {
        C1080210e6i.LJIIL(videoItemParams, view);
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final void LJJI(ArrayList<QUIModule> arrayList, QModel qModel, QUIAction qUIAction) {
        C1080210e6i.LJFF(arrayList, qUIAction);
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final HashMap<String, String> LJII(VideoItemParams videoItemParams, Aweme aweme, int i) {
        C1080210e6i.LIZIZ(videoItemParams, aweme);
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final boolean onBarClick(VideoItemParams videoItemParams, View bar, BottomBarInfo barInfo) {
        String str;
        long j;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(bar, "bar");
        Intrinsics.checkNotNullParameter(barInfo, "barInfo");
        Aweme aweme = videoItemParams.getAweme();
        String eventType = videoItemParams.getEventType();
        if (aweme != null && eventType != null) {
            SearchServiceDelegate searchServiceDelegate = SearchServiceDelegate.LIZIZ;
            ISearchMobEventService iSearchMobEventServiceLLLII = searchServiceDelegate.LLLII();
            BottomBarContent bottomBarContent = barInfo.mainContent;
            if (bottomBarContent == null || (str = bottomBarContent.text) == null) {
                str = "";
            }
            String aid = aweme.getAid();
            if (aid == null) {
                aid = "";
            }
            HashMap map = new HashMap();
            map.put("words_position", "0");
            PlayProgressStruct playProgressStruct = aweme.playProgress;
            if (playProgressStruct != null) {
                j = playProgressStruct.playProgress;
            } else {
                j = 0;
            }
            map.put("video_play_duration", String.valueOf(j));
            iSearchMobEventServiceLLLII.mobTrendingWordsClick("related_search_anchor_qishui", str, "", eventType, aid, null, null, null, null, map, null, null, null, videoItemParams.fragment);
            searchServiceDelegate.LLLII().mobClickTickerIconEntrance(aweme, LJIIZILJ(barInfo), "feed_bottom_music_anchor", videoItemParams.fragment);
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.bottombar.provider.IBottomBarProvider
    public final void onBarShow(VideoItemParams videoItemParams, View bar, BottomBarInfo barInfo) {
        String str;
        long j;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        Intrinsics.checkNotNullParameter(bar, "bar");
        Intrinsics.checkNotNullParameter(barInfo, "barInfo");
        C1080210e6i.LJIIIZ(videoItemParams, bar, barInfo);
        Aweme aweme = videoItemParams.getAweme();
        String eventType = videoItemParams.getEventType();
        if (aweme != null && eventType != null) {
            SearchServiceDelegate searchServiceDelegate = SearchServiceDelegate.LIZIZ;
            ISearchMobEventService iSearchMobEventServiceLLLII = searchServiceDelegate.LLLII();
            BottomBarContent bottomBarContent = barInfo.mainContent;
            if (bottomBarContent == null || (str = bottomBarContent.text) == null) {
                str = "";
            }
            String aid = aweme.getAid();
            if (aid == null) {
                aid = "";
            }
            HashMap map = new HashMap();
            map.put("words_position", "0");
            PlayProgressStruct playProgressStruct = aweme.playProgress;
            if (playProgressStruct != null) {
                j = playProgressStruct.playProgress;
            } else {
                j = 0;
            }
            map.put("video_play_duration", String.valueOf(j));
            iSearchMobEventServiceLLLII.mobTrendingWordsShow("related_search_anchor_qishui", str, "", eventType, aid, null, null, null, null, map, null, null, null, videoItemParams.fragment);
            searchServiceDelegate.LLLII().mobShowTickerIconEntrance(aweme, LJIIZILJ(barInfo), videoItemParams.fragment);
        }
    }
}
