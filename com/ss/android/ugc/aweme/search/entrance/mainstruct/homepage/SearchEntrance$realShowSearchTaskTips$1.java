package com.ss.android.ugc.aweme.search.entrance.mainstruct.homepage;

import X.C1IUN;
import X.InterfaceC853660XUb;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS113S0100000_26;
import Y.ATListenerS632S0100000_26;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.goldbooster_api.IGoldBoosterService;
import com.ss.android.ugc.aweme.service.lite.ISearchGoldService;
import com.ss.android.ugc.aweme.service.lite.ISearchTaskTipsPopupWindow;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class SearchEntrance$realShowSearchTaskTips$1 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ SearchEntrance a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;

    public SearchEntrance$realShowSearchTaskTips$1(SearchEntrance searchEntrance, String str, String str2) {
        this.a = searchEntrance;
        this.b = str;
        this.c = str2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ISearchTaskTipsPopupWindow iSearchTaskTipsPopupWindow;
        View rootView;
        if (this.a.LJJIFFI().isFinishing()) {
            CrashlyticsWrapper.log("fortune", "showSearchTaskTips: activity null");
            return;
        }
        SearchEntrance searchEntrance = this.a;
        searchEntrance.getClass();
        InterfaceC853660XUb topCornerAbility = EzHomePage.getTopCornerAbility();
        if ((topCornerAbility != null && topCornerAbility.KX(searchEntrance.LJI())) || this.a.d) {
            if (Intrinsics.areEqual(((IGoldBoosterService) this.a.h.getValue()).luckyCatFragmentChange().getValue(), Boolean.TRUE)) {
                return;
            }
            SearchEntrance searchEntrance2 = this.a;
            if (searchEntrance2.g == null) {
                searchEntrance2.g = ((IGoldBoosterService) searchEntrance2.h.getValue()).luckyCatFragmentChange().subscribe(new AConsumerS113S0100000_26(new ALambdaS910S0100000_26(this.a, 524), 34));
            }
            SearchEntrance searchEntrance3 = this.a;
            C1IUN c1iun = C1IUN.LIZJ;
            searchEntrance3.f = c1iun.LLLLZI().initButtonTipsPopupWindow(this.a.LJJIFFI());
            ISearchTaskTipsPopupWindow iSearchTaskTipsPopupWindow2 = this.a.f;
            if (iSearchTaskTipsPopupWindow2 != null && (rootView = iSearchTaskTipsPopupWindow2.getRootView()) != null) {
                SearchEntrance searchEntrance4 = this.a;
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(rootView, new ATListenerS632S0100000_26(searchEntrance4, 8));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(rootView, new ACListenerS40S0100000_2(searchEntrance4, 3691));
            }
            String str = this.b;
            if (str != null && (iSearchTaskTipsPopupWindow = this.a.f) != null) {
                iSearchTaskTipsPopupWindow.LIZ(str);
            }
            try {
                int iDip2Px = (int) UIUtils.dip2Px(this.a.LJJIFFI(), 2.0f);
                if (c1iun.LLLLZI().toolABShowEntrance()) {
                    SearchEntrance searchEntrance5 = this.a;
                    ISearchTaskTipsPopupWindow iSearchTaskTipsPopupWindow3 = searchEntrance5.f;
                    if (iSearchTaskTipsPopupWindow3 != null) {
                        iSearchTaskTipsPopupWindow3.LIZIZ(searchEntrance5.x, 8388613, 0, iDip2Px);
                    }
                } else {
                    SearchEntrance searchEntrance6 = this.a;
                    ISearchTaskTipsPopupWindow iSearchTaskTipsPopupWindow4 = searchEntrance6.f;
                    if (iSearchTaskTipsPopupWindow4 != null) {
                        iSearchTaskTipsPopupWindow4.LIZIZ(searchEntrance6.x, 8388611, -16, iDip2Px);
                    }
                }
                if (Intrinsics.areEqual(this.c, this.a.w)) {
                    this.a.getClass();
                }
                ISearchGoldService.Companion companion = ISearchGoldService.Companion;
                companion.getClass();
                Map<String, String> map = ISearchGoldService.Companion.LIZIZ;
                if (map != null) {
                    ((LinkedHashMap) map).clear();
                }
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("pop_name", "search_redpack");
                eventMapBuilderNewBuilder.appendParam("show_way", this.c);
                Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                companion.onLitePopupShowEvent();
                Map linkedHashMap = ISearchGoldService.Companion.LIZIZ;
                if (linkedHashMap == null) {
                    linkedHashMap = new LinkedHashMap();
                    ISearchGoldService.Companion.LIZIZ = linkedHashMap;
                }
                Intrinsics.checkNotNull(mapBuilder);
                linkedHashMap.putAll(mapBuilder);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("lite_popup_show", mapBuilder, "com.ss.android.ugc.aweme.search.entrance.mainstruct.homepage.SearchEntrance", "com.ss.android.ugc.aweme.search.entrance.mainstruct.homepage.SearchEntrance$realShowSearchTaskTips$1", "run", "()V", "0");
                return;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ent.mai4.ho.SearchEntrance$realShowSearchTaskTips$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return;
            }
        }
        CrashlyticsWrapper.log("fortune", "showSearchTaskTips: not visible");
    }
}
