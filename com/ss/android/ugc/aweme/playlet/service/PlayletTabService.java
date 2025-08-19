package com.ss.android.ugc.aweme.playlet.service;

import X.C103Z;
import X.C1297240jkl;
import X.C1297660jlR;
import X.C1697520uAN;
import X.C1B22;
import X.C2202011B0a;
import X.C2202021B0b;
import X.C412260FzJ;
import X.C677050QaK;
import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.homepage.land.router.HomePageRouteServiceImpl;
import com.ss.android.ugc.aweme.playlet.api.PlayletTabFeedApi;
import com.ss.android.ugc.aweme.playlet.exp.PlayletTabDefaultStyleExp;
import com.ss.android.ugc.aweme.playlet.exp.PlayletTabSingleFirstFrameOptExperiment;
import com.ss.android.ugc.aweme.playlet.history.PlayletProgressHistoryManager;
import com.ss.android.ugc.aweme.playlet.history.exp.PlayletEnableUseHistoryExp;
import com.ss.android.ugc.aweme.playlet.model.PlayletTabLandingParam;
import com.ss.android.ugc.aweme.playlet.model.PlayletTabPopupResponse;
import com.ss.android.ugc.aweme.playlet.recreation.ReCreationKeva;
import com.ss.android.ugc.aweme.playlet.tab.PlayletOfflineCacheLoader;
import com.ss.android.ugc.aweme.playlet.tab.PlayletTabContainerFragment;
import com.ss.android.ugc.aweme.playlet.tab.PlayletTabDataPreload;
import com.ss.android.ugc.aweme.playlet.tab.PlayletTabLogger;
import com.ss.android.ugc.aweme.playlet.tab.exp.PlayletTabColdStartFetchExp;
import com.ss.android.ugc.aweme.playlet.tab.landing.MPFPlayletTabLandingComponent;
import com.ss.android.ugc.aweme.utils.FragmentBundleDataDelegateKt;
import io.reactivex.Observable;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes42.dex */
public final class PlayletTabService implements IPlayletTabService {
    public static volatile PlayletTabService LIZLLL;
    public PlayletTabLandingParam LIZIZ;
    public String LIZJ = "new_playlet_tab";

    public static PlayletTabService LJJIJIIJIL() {
        if (LIZLLL == null) {
            synchronized (PlayletTabService.class) {
                if (LIZLLL == null) {
                    LIZLLL = new PlayletTabService();
                }
            }
        }
        return LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletTabService
    public final void LJIIZILJ() {
        Map<String, String> map = PlayletTabLogger.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletTabService
    public final PlayletTabLandingParam LJJI() {
        return this.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletTabService
    public final void LJJIIJ() {
        Map<String, String> map = PlayletTabLogger.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletTabService
    public final String LJJIJ() {
        return this.LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletTabService
    public final MPFPlayletTabLandingComponent LJII() {
        return new MPFPlayletTabLandingComponent();
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletTabService
    public final Aweme LJJII() {
        return PlayletOfflineCacheLoader.getCache();
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletTabService
    public final Map<String, String> getCommonLogParams() {
        return PlayletTabLogger.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletTabService
    public final int LIZJ() {
        return PlayletTabColdStartFetchExp.LIZ().getPlayletTabRequestDelay();
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletTabService
    public final boolean LIZLLL() {
        return PlayletTabColdStartFetchExp.LIZ().getEnablePlayletTabColdStartPreload();
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletTabService
    public final String LJIIIIZZ() {
        PlayletTabLandingParam playletTabLandingParam = this.LIZIZ;
        if (playletTabLandingParam != null) {
            return playletTabLandingParam.getExtraParams();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletTabService
    public final boolean LJIILL() {
        return ((C2202021B0b) PlayletTabSingleFirstFrameOptExperiment.LIZIZ.getValue()).LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletTabService
    public final String LJIJ() {
        return ReCreationKeva.LIZ().getString("re_creation_playlet_item_id", "");
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletTabService
    public final void LJJIFFI() {
        PlayletTabLandingParam playletTabLandingParam = this.LIZIZ;
        if (playletTabLandingParam != null) {
            playletTabLandingParam.setGuideSeriesIds("");
        }
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletTabService
    public final void LJJIIZI() {
        PlayletTabLandingParam playletTabLandingParam = this.LIZIZ;
        if (playletTabLandingParam != null) {
            playletTabLandingParam.setInsertAIds("");
            playletTabLandingParam.setInsertAwemeList(null);
        }
    }

    public static IPlayletTabService LJJIJIIJI() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPlayletTabService.class, false);
        if (serviceFromMap != null) {
            return (IPlayletTabService) serviceFromMap;
        }
        return LJJIJIIJIL();
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletTabService
    public final boolean LJIJJLI() {
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility != null && topTabAbility.getTabPosition("homepage_playlet_stream") >= 0) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletTabService
    public final void LJJIIJZLJL() {
        PlayletTabLandingParam playletTabLandingParam = this.LIZIZ;
        if (playletTabLandingParam != null) {
            playletTabLandingParam.setFrom("");
        }
        PlayletTabLandingParam playletTabLandingParam2 = this.LIZIZ;
        if (playletTabLandingParam2 != null) {
            playletTabLandingParam2.setExtraParams("");
        }
        PlayletTabLandingParam playletTabLandingParam3 = this.LIZIZ;
        if (playletTabLandingParam3 != null) {
            playletTabLandingParam3.setForceInsertSource("");
        }
        PlayletTabLandingParam playletTabLandingParam4 = this.LIZIZ;
        if (playletTabLandingParam4 != null) {
            playletTabLandingParam4.setFromTriggerLanding(Boolean.FALSE);
        }
        Map<String, String> map = PlayletTabLogger.LIZ;
        Map<String, String> map2 = PlayletTabLogger.LIZ;
        if (map2 != null) {
            map2.remove("first_page_openway");
        }
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletTabService
    public final void LJIIIZ(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletTabService
    public final boolean LJIJJ(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        return fragment instanceof PlayletTabContainerFragment;
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletTabService
    public final PlayletTabContainerFragment LJJ(int i) {
        return new PlayletTabContainerFragment(i);
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletTabService
    public final View LJJIII(FragmentActivity fragmentActivity) {
        return C677050QaK.LIZ(R.layout.__res_0x7f0d0877, fragmentActivity);
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletTabService
    public final void LIZ(Map<String, String> commonParam) {
        Intrinsics.checkNotNullParameter(commonParam, "commonParam");
        Map<String, String> map = PlayletTabLogger.LIZ;
        Map<String, String> map2 = PlayletTabLogger.LIZ;
        if (map2 != null) {
            map2.putAll(commonParam);
        }
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletTabService
    public final void LJ(String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        C1297240jkl.LIZIZ("homepage_playlet_stream").LIZJ(type);
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletTabService
    public final void LJIIL(boolean z) {
        MutableLiveData<Boolean> mutableLiveData = PlayletTabLogger.LIZJ;
        if (mutableLiveData != null) {
            mutableLiveData.setValue(Boolean.valueOf(z));
        }
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletTabService
    public final void LJIILJJIL(int i) {
        MutableLiveData<Integer> mutableLiveData = PlayletTabLogger.LIZLLL;
        if (mutableLiveData != null) {
            mutableLiveData.setValue(Integer.valueOf(i));
        }
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletTabService
    public final void LJIJI(int i) {
        PlayletTabDataPreload.LIZ.LJ(C2202011B0a.LIZ(i), "cold_start");
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletTabService
    public final C1B22 LIZIZ(int i) {
        FragmentBundleDataDelegateKt.put(new Bundle(), "FullFeedExtensionsFactoryKey", "homepage_playlet_stream");
        return C2202011B0a.LIZIZ(i);
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletTabService
    public final void LJIILLIIL(PlayletTabLandingParam tabLandingParam) {
        Intrinsics.checkNotNullParameter(tabLandingParam, "tabLandingParam");
        this.LIZIZ = tabLandingParam;
        String from = tabLandingParam.getFrom();
        if (from != null && from.length() > 0) {
            this.LIZJ = from;
        }
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletTabService
    public final void LJIIJ(String str) {
        Map<String, String> map = PlayletTabLogger.LIZ;
        PlayletTabLogger.LIZIZ = System.currentTimeMillis();
        long jCurrentTimeMillis = System.currentTimeMillis();
        C1297660jlR c1297660jlRLIZIZ = C1297240jkl.LIZIZ("homepage_playlet_stream");
        c1297660jlRLIZIZ.LIZLLL(jCurrentTimeMillis, false);
        c1297660jlRLIZIZ.LJ(str);
        if (!PlayletTabDefaultStyleExp.LIZ()) {
            C1297660jlR c1297660jlRLIZIZ2 = C1297240jkl.LIZIZ("homepage_playlet_cinema");
            c1297660jlRLIZIZ2.LIZLLL(jCurrentTimeMillis, false);
            c1297660jlRLIZIZ2.LJ(str);
        }
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletTabService
    public final void LJFF(Map<String, String> map) {
        Set<String> setKeySet;
        String string;
        Map<String, String> map2 = PlayletTabLogger.LIZ;
        Bundle routeParams = HomePageRouteServiceImpl.LJIIIIZZ().getRouteParams();
        if (routeParams != null && (setKeySet = routeParams.keySet()) != null) {
            for (String str : setKeySet) {
                if (!Intrinsics.areEqual(str, "enter_from") && map != null) {
                    Intrinsics.checkNotNull(str);
                    Object obj = routeParams.get(str);
                    if (obj == null || (string = obj.toString()) == null) {
                        string = "";
                    }
                    map.put(str, string);
                }
            }
        }
        PlayletTabLogger.LIZ = map;
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletTabService
    public final void LJJIIZ(long j, String aId) {
        Intrinsics.checkNotNullParameter(aId, "aId");
        PlayletProgressHistoryManager playletProgressHistoryManager = PlayletProgressHistoryManager.LIZ;
        PlayletProgressHistoryManager.LJFF(j, aId);
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletTabService
    public final Observable<PlayletTabPopupResponse> LJI(String scene, String fromChannel) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(fromChannel, "fromChannel");
        return new C412260FzJ().LIZ(scene, fromChannel);
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletTabService
    public final void LJIL(Context context, Aweme aweme, String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        PlayletProgressHistoryManager.LIZ.LJ(context, aweme, enterFrom);
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletTabService
    public final long LJIILIIL(Context context, String str, String str2) {
        PlayletProgressHistoryManager playletProgressHistoryManager = PlayletProgressHistoryManager.LIZ;
        Object obj = null;
        if (context != null && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && PlayletEnableUseHistoryExp.LIZ()) {
            PlayletProgressHistoryManager.LIZ(context);
            List list = (List) PlayletProgressHistoryManager.LIZJ(context).get(str);
            if (list != null) {
                Iterator it = list.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    if (StringsKt__StringsJVMKt.equals$default(str2, ((C1697520uAN) next).LIZ, false, 2, null)) {
                        obj = next;
                        break;
                    }
                }
                C1697520uAN c1697520uAN = (C1697520uAN) obj;
                if (c1697520uAN != null) {
                    return c1697520uAN.LIZJ;
                }
                return 0L;
            }
            return 0L;
        }
        return 0L;
    }

    @Override // com.ss.android.ugc.aweme.playlet.service.IPlayletTabService
    public final Observable LJIIJJI(int i, int i2, long j, int i3) {
        PlayletTabFeedApi.LIZ.getClass();
        return C103Z.LIZIZ.getPlayletDesktopList(0L, i, i2, j, i3);
    }
}
