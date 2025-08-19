package com.ss.android.ugc.aweme.playlet.service;

import X.C1297240jkl;
import X.C2045207t1;
import Y.AConsumerS133S0100000_46;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.homepage.land.router.HomePageRouteServiceImpl;
import com.ss.android.ugc.aweme.playlet.api.PlayletDetailApi;
import com.ss.android.ugc.aweme.playlet.cinema.PlayletCinemaFragment;
import com.ss.android.ugc.aweme.playlet.cinema.preload.PlayletCinemaTabDataPreload;
import com.ss.android.ugc.aweme.playlet.model.PlayletCinemaCardFeedStruct;
import com.ss.android.ugc.aweme.playlet.tab.exp.PlayletTabColdStartFetchExp;
import com.ss.ugc.aweme.SeriesStructV2;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS10S0200001_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class PlayletCinemaServiceImpl implements IPlayletCinemaService {
    public static volatile PlayletCinemaServiceImpl LJFF;
    public boolean LIZIZ;
    public PlayletCinemaCardFeedStruct LIZJ;
    public String LIZLLL = "";
    public Disposable LJ;

    public static PlayletCinemaServiceImpl LJIJI() {
        if (LJFF == null) {
            synchronized (PlayletCinemaServiceImpl.class) {
                if (LJFF == null) {
                    LJFF = new PlayletCinemaServiceImpl();
                }
            }
        }
        return LJFF;
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletCinemaService
    public final void LIZIZ() {
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletCinemaService
    public final void LJIIJJI() {
        this.LIZIZ = true;
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletCinemaService
    public final PlayletCinemaCardFeedStruct LJIIL() {
        return this.LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletCinemaService
    public final String LJIILLIIL() {
        return this.LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletCinemaService
    public final void LJIIZILJ() {
        PlayletCinemaTabDataPreload.LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletCinemaService
    public final PlayletCinemaFragment fragment() {
        return new PlayletCinemaFragment();
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletCinemaService
    public final Map<String, String> getCommonLogParams() {
        return MapsKt__MapsKt.toMutableMap(C2045207t1.LIZ);
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletCinemaService
    public final int LIZJ() {
        return PlayletTabColdStartFetchExp.LIZ().getPlayletTabRequestDelay();
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletCinemaService
    public final boolean LIZLLL() {
        return PlayletTabColdStartFetchExp.LIZ().getEnablePlayletTabColdStartPreload();
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletCinemaService
    public final void LJIILIIL() {
        this.LIZLLL = "";
        C2045207t1.LIZ.remove("first_page_openway");
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletCinemaService
    public final String LJIILJJIL() {
        String str = C2045207t1.LIZ.get("enter_way");
        if (str == null) {
            return "click";
        }
        return str;
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletCinemaService
    public final boolean LJ() {
        String strCurrentShowTab;
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility != null) {
            strCurrentShowTab = topTabAbility.currentShowTab();
        } else {
            strCurrentShowTab = null;
        }
        return TextUtils.equals("homepage_playlet_cinema", strCurrentShowTab);
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletCinemaService
    public final Map<String, String> LJIIJ() {
        Set<String> setKeySet;
        String string;
        Bundle routeParams = HomePageRouteServiceImpl.LJIIIIZZ().getRouteParams();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (routeParams != null && (setKeySet = routeParams.keySet()) != null) {
            for (String str : setKeySet) {
                Object obj = routeParams.get(str);
                if (obj == null || (string = obj.toString()) == null) {
                    string = "";
                }
                linkedHashMap.put(str, string);
            }
        }
        return linkedHashMap;
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletCinemaService
    public final void LJI() {
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("enter_from", "homepage_playlet_cinema"), TuplesKt.to("first_page", "homepage_playlet_cinema"), TuplesKt.to("previous_page", "homepage_playlet_cinema"), TuplesKt.to("tab_type", "homepage_playlet_cinema"), TuplesKt.to("tab_name", "短剧"), TuplesKt.to("rank_num", String.valueOf(LJIJ(false))), TuplesKt.to("enter_method", "homepage_playlet_cinema"), TuplesKt.to("sub_enter_method", "feed"));
        mapMutableMapOf.putAll(LJIIJ());
        C2045207t1.LIZ = mapMutableMapOf;
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletCinemaService
    public final void LJIIIIZZ(String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        this.LIZLLL = from;
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletCinemaService
    public final void LIZ(Map<String, String> params) {
        Intrinsics.checkNotNullParameter(params, "params");
        C2045207t1.LIZ.putAll(params);
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletCinemaService
    public final void LJFF(boolean z) {
        C2045207t1.LIZJ.setValue(TuplesKt.to(Boolean.TRUE, Boolean.valueOf(z)));
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletCinemaService
    public final void LJII(boolean z) {
        C2045207t1.LIZLLL.setValue(TuplesKt.to(Boolean.TRUE, Boolean.valueOf(z)));
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletCinemaService
    public final void startPerformanceMonitor(String pageName) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        C1297240jkl.LIZ(pageName).LIZLLL(System.currentTimeMillis(), false);
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletCinemaService
    public final int LJIJ(boolean z) {
        int tabCount;
        if (z) {
            ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
            int tabPosition = 0;
            if (topTabAbility != null) {
                tabCount = topTabAbility.getTabCount();
            } else {
                tabCount = 0;
            }
            ITopTabAbility topTabAbility2 = EzHomePage.getTopTabAbility();
            if (topTabAbility2 != null) {
                tabPosition = topTabAbility2.getTabPosition("homepage_playlet_cinema");
            }
            return tabCount - tabPosition;
        }
        String str = C2045207t1.LIZ.get("rank_num");
        if (str == null) {
            str = GeckoXAdapter.INVALID_BUCKET_ID;
        }
        return Integer.parseInt(str);
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletCinemaService
    public final void LJIIIZ(String refreshType) {
        String str;
        Intrinsics.checkNotNullParameter(refreshType, "refreshType");
        if (TextUtils.equals(refreshType, "click_top_tab")) {
            str = "click_playlet_tab";
        } else if (TextUtils.equals(refreshType, "click_bottom_tab")) {
            str = "bottom_bar";
        } else {
            str = "other";
        }
        Map<? extends String, ? extends String> mutableMap = MapsKt__MapsKt.toMutableMap(C2045207t1.LIZ);
        mutableMap.remove("previous_page");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam(mutableMap);
        eventMapBuilderNewBuilder.appendParam("refresh_way", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_playlet_tab_refresh", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.playlet.cinema.mob.PlayletCinemaTabLogger", "com.ss.android.ugc.aweme.playlet.cinema.mob.PlayletCinemaTabLogger", "reportPageRefresh", "(Ljava/lang/String;)V", ProfileManager.VERSION);
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletCinemaService
    public final void LJIILL(String insertAwemeId, Aweme insertAweme, float f) {
        String str;
        Intrinsics.checkNotNullParameter(insertAwemeId, "insertAwemeId");
        Intrinsics.checkNotNullParameter(insertAweme, "insertAweme");
        SeriesStructV2 seriesStructV2 = insertAweme.seriesInfo;
        if (seriesStructV2 != null && (str = seriesStructV2.seriesId) != null && str.length() != 0) {
            Disposable disposable = this.LJ;
            if (disposable != null) {
                disposable.dispose();
            }
            this.LJ = null;
            this.LJ = PlayletDetailApi.Companion.LIZ(PlayletDetailApi.LIZ).getPlayletInfo(str).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS133S0100000_46((Function1) new ALambdaS10S0200001_33(this, insertAweme, f, 1), 115), new AConsumerS133S0100000_46((Function1) AFLambdaS356S0000000_4.get$arr$(512), 115));
            return;
        }
        ALog.e("PlayletCinemaServiceImpl", "insertRecentlyWatchingSeriesToFirst seriesId is empty");
    }
}
