package com.ss.android.ugc.aweme.homepage.tab.business;

import X.C03F0;
import X.C1001400c3b;
import X.C1231970i3U;
import X.C18NZ;
import X.C1AI0;
import X.C1BK6;
import X.C1BKR;
import X.C1BKW;
import X.C1BKX;
import X.C1BNM;
import X.C1BQV;
import X.C1BWQ;
import X.C20234413zf;
import X.C21626919dg;
import X.C2207131BJs;
import X.C2207191BJy;
import X.C2208361BOl;
import X.C2208461BOv;
import X.C2208721BPv;
import X.C2401111IsM;
import X.C782180UfV;
import X.C782190UfW;
import X.C962220b2P;
import X.C962230b2Q;
import X.C976340bPB;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.android.ug.expore.LowMauUserOptServiceImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.c2recommend.FeedC2RecommendServiceImpl;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2RecommendPreRenderAb;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.feed.api.IFeedC2RecommendService;
import com.ss.android.ugc.aweme.homepage.api.constant.MainPageMobEvent;
import com.ss.android.ugc.aweme.homepage.multitabs.utils.MultiTabChangeEvent;
import com.ss.android.ugc.aweme.homepage.tab.business.RecommendHomeTab;
import com.ss.android.ugc.aweme.poi.dcard.DCardServiceImpl;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class RecommendHomeTab extends C1BQV {
    public final C1BWQ c;
    public final String d;
    public final Lazy e;
    public final C1BK6 f;
    public final C2207131BJs g;
    public final Lazy h;
    public final Lazy i;

    @Override // X.C1BQV, X.C1BN7
    public final void LJIIZILJ() {
        String tabText = title();
        Intrinsics.checkNotNullParameter(tabText, "tabText");
        C1001400c3b.LIZIZ = tabText;
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility != null) {
            topTabAbility.updateTitle(tabId(), tabText, Boolean.FALSE, false);
        }
    }

    public final String LJJLI() {
        C2208461BOv c2208461BOv = C2208461BOv.LIZ;
        if (C2208461BOv.LIZIZ().LIZLLL().contains("homepage_hot_container")) {
            return "homepage_hot_container";
        }
        return tabId();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C1BQV, X.C1BN7
    public final String title() {
        T t2;
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            if (ComplianceServiceProvider.businessService().isPersonalRecommendOn()) {
                t2 = "推荐";
            } else {
                t2 = "探索";
            }
            callResult.value = t2;
        }
        return (String) callScope.getCallResult().value;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x006d, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r2, com.ss.android.ugc.aweme.c2feed.viewmodel.PreviewModeGesture.SLIDE_VERTICAL_AND_ENTER_DOUBLE.INSTANCE) != false) goto L32;
     */
    @Override // X.C1BQV, X.C1BN7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean isDarkMode() {
        /*
            r3 = this;
            boolean r0 = com.ss.android.ugc.aweme.c2recommend.experiment.C2FeedSwitchPreviewEntry.LIZIZ()
            r1 = 0
            if (r0 == 0) goto L7c
            kotlin.Lazy r0 = r3.h
            java.lang.Object r0 = r0.getValue()
            com.ss.android.ugc.aweme.c2feed.viewmodel.C2PreviewViewModel r0 = (com.ss.android.ugc.aweme.c2feed.viewmodel.C2PreviewViewModel) r0
            if (r0 == 0) goto L7a
            kotlinx.coroutines.flow.MutableStateFlow<com.ss.android.ugc.aweme.c2feed.viewmodel.PreviewState> r0 = r0.e
            if (r0 == 0) goto L7a
            java.lang.Object r2 = r0.getValue()
        L19:
            com.ss.android.ugc.aweme.c2feed.viewmodel.PreviewState$SINGLE_PREVIEW_TO_NORMAL r0 = com.ss.android.ugc.aweme.c2feed.viewmodel.PreviewState.SINGLE_PREVIEW_TO_NORMAL.INSTANCE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 == 0) goto L7c
            kotlin.Lazy r0 = r3.h
            java.lang.Object r0 = r0.getValue()
            com.ss.android.ugc.aweme.c2feed.viewmodel.C2PreviewViewModel r0 = (com.ss.android.ugc.aweme.c2feed.viewmodel.C2PreviewViewModel) r0
            if (r0 == 0) goto L78
            androidx.lifecycle.MutableLiveData<com.ss.android.ugc.aweme.c2feed.viewmodel.PreviewModeGesture> r0 = r0.n
            if (r0 == 0) goto L78
            java.lang.Object r2 = r0.getValue()
        L33:
            com.ss.android.ugc.aweme.c2feed.viewmodel.PreviewModeGesture$CLICK_DOUBLE r0 = com.ss.android.ugc.aweme.c2feed.viewmodel.PreviewModeGesture.CLICK_DOUBLE.INSTANCE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 != 0) goto L6f
            kotlin.Lazy r0 = r3.h
            java.lang.Object r0 = r0.getValue()
            com.ss.android.ugc.aweme.c2feed.viewmodel.C2PreviewViewModel r0 = (com.ss.android.ugc.aweme.c2feed.viewmodel.C2PreviewViewModel) r0
            if (r0 == 0) goto L76
            androidx.lifecycle.MutableLiveData<com.ss.android.ugc.aweme.c2feed.viewmodel.PreviewModeGesture> r0 = r0.n
            if (r0 == 0) goto L76
            java.lang.Object r2 = r0.getValue()
        L4d:
            com.ss.android.ugc.aweme.c2feed.viewmodel.PreviewModeGesture$CLICK_DOUBLE_AND_REFRESH r0 = com.ss.android.ugc.aweme.c2feed.viewmodel.PreviewModeGesture.CLICK_DOUBLE_AND_REFRESH.INSTANCE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 != 0) goto L6f
            kotlin.Lazy r0 = r3.h
            java.lang.Object r0 = r0.getValue()
            com.ss.android.ugc.aweme.c2feed.viewmodel.C2PreviewViewModel r0 = (com.ss.android.ugc.aweme.c2feed.viewmodel.C2PreviewViewModel) r0
            if (r0 == 0) goto L74
            androidx.lifecycle.MutableLiveData<com.ss.android.ugc.aweme.c2feed.viewmodel.PreviewModeGesture> r0 = r0.n
            if (r0 == 0) goto L74
            java.lang.Object r2 = r0.getValue()
        L67:
            com.ss.android.ugc.aweme.c2feed.viewmodel.PreviewModeGesture$SLIDE_VERTICAL_AND_ENTER_DOUBLE r0 = com.ss.android.ugc.aweme.c2feed.viewmodel.PreviewModeGesture.SLIDE_VERTICAL_AND_ENTER_DOUBLE.INSTANCE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 == 0) goto L7c
        L6f:
            boolean r0 = com.ss.android.ugc.aweme.setting.TiktokSkinHelper.isNightMode()
            return r0
        L74:
            r2 = r1
            goto L67
        L76:
            r2 = r1
            goto L4d
        L78:
            r2 = r1
            goto L33
        L7a:
            r2 = r1
            goto L19
        L7c:
            boolean r0 = com.ss.android.ugc.aweme.experiment.HpC2FeedAnimationOpt.LIZ()
            if (r0 == 0) goto La7
            boolean r0 = com.ss.android.ugc.aweme.c2recommend.experiment.C2FeedSwitchPreviewEntry.LIZIZ()
            if (r0 == 0) goto La7
            kotlin.Lazy r0 = r3.h
            java.lang.Object r0 = r0.getValue()
            com.ss.android.ugc.aweme.c2feed.viewmodel.C2PreviewViewModel r0 = (com.ss.android.ugc.aweme.c2feed.viewmodel.C2PreviewViewModel) r0
            if (r0 == 0) goto L9a
            kotlinx.coroutines.flow.MutableStateFlow<com.ss.android.ugc.aweme.c2feed.viewmodel.PreviewState> r0 = r0.e
            if (r0 == 0) goto L9a
            java.lang.Object r1 = r0.getValue()
        L9a:
            com.ss.android.ugc.aweme.c2feed.viewmodel.PreviewState$SINGLE_PREVIEW_TO_DOUBLE_NORMAL r0 = com.ss.android.ugc.aweme.c2feed.viewmodel.PreviewState.SINGLE_PREVIEW_TO_DOUBLE_NORMAL.INSTANCE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto La7
            boolean r0 = com.ss.android.ugc.aweme.setting.TiktokSkinHelper.isNightMode()
            return r0
        La7:
            r0 = 1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.homepage.tab.business.RecommendHomeTab.isDarkMode():boolean");
    }

    @Override // X.C1BQV, X.C1BN7
    public final void LJJIIJZLJL(C2207191BJy c2207191BJy) {
        EventBusWrapper.post(new Object() { // from class: X.1BKJ
        });
    }

    @Override // X.C1BQV
    public final void LJJJLL(Bundle bundle) {
        C2208361BOl.LJI(this.f);
        ComplianceServiceProvider.businessService().removePersonalRecommendStatusListener(this.g);
    }

    @Override // X.C1BQV, X.C1BN7
    public final void LJIILL(Bundle bundle) {
        C21626919dg c21626919dg = (C21626919dg) this.e.getValue();
        if (c21626919dg != null) {
            c21626919dg.Zk1("homepage_hot");
        }
        IFeedC2RecommendService iFeedC2RecommendServiceLIZ = FeedC2RecommendServiceImpl.LIZ();
        if (iFeedC2RecommendServiceLIZ != null) {
            iFeedC2RecommendServiceLIZ.switchToC2(false);
        }
    }

    public final void LJJLIIIIJ(String str) {
        C20234413zf c20234413zf;
        if (LowMauUserOptServiceImpl.LJIIIIZZ().LIZJ(this.a, str)) {
            WeakReference<Fragment> weakReference = this.a.LIZJ;
            Fragment fragment = null;
            if (weakReference != null) {
                fragment = weakReference.get();
            }
            if ((fragment instanceof C20234413zf) && (c20234413zf = (C20234413zf) fragment) != null) {
                C1231970i3U c1231970i3U = c20234413zf.v;
                if (c1231970i3U != null) {
                    DCardServiceImpl.LJIJ().LJ(c1231970i3U.getCurIndex() + 1);
                }
                c20234413zf.dW(true);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.1BK6] */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.1BJs] */
    public RecommendHomeTab(C1BNM tabContext) {
        super(tabContext);
        Intrinsics.checkNotNullParameter(tabContext, "tabContext");
        this.c = new C1BWQ();
        this.d = "RecommendHomeTab";
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 782));
        this.f = new MultiTabChangeEvent() { // from class: X.1BK6
            @Override // com.ss.android.ugc.aweme.homepage.multitabs.utils.MultiTabChangeEvent
            public final void LIZ(MultiTabChangeEvent.Reason reason, C781740Uen params) {
                Intrinsics.checkNotNullParameter(reason, "reason");
                Intrinsics.checkNotNullParameter(params, "params");
                int i = C1BKM.LIZ[reason.ordinal()];
                if (i != 1 && i != 2) {
                    return;
                }
                C1BTG c1btg = C1BTG.LIZIZ;
                String str = this.LIZ.d;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(reason);
                sb.append(", refresh C2RecommendExp.");
                c1btg.LIZLLL(str, StringBuilderCache.release(sb));
                C2RecommendPreRenderAb.LIZ.LIZLLL();
            }
        };
        this.g = new C18NZ() { // from class: X.1BJs
            @Override // X.C18NZ
            public final void LJJLL(boolean z) {
                final RecommendHomeTab recommendHomeTab = this.a;
                ThreadUtils.runOnUiThread(new Runnable() { // from class: X.1BJr
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        RecommendHomeTab recommendHomeTab2 = recommendHomeTab;
                        String tabText = recommendHomeTab2.title();
                        Intrinsics.checkNotNullParameter(tabText, "tabText");
                        C1001400c3b.LIZIZ = tabText;
                        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
                        if (topTabAbility != null) {
                            topTabAbility.updateTitle(recommendHomeTab2.tabId(), tabText, Boolean.FALSE, false);
                        }
                    }
                });
            }
        };
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 781));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 780));
    }

    @Override // X.C1BQV, X.C1BN7
    public final void LIZ(Bundle bundle) {
        C976340bPB c976340bPB;
        FragmentActivity fragmentActivityLJJIJLIJ = LJJIJLIJ();
        if (fragmentActivityLJJIJLIJ != null) {
            c976340bPB = (C976340bPB) ViewModelProviders.of(fragmentActivityLJJIJLIJ).get(C976340bPB.class);
        } else {
            c976340bPB = null;
        }
        FragmentActivity fragmentActivityLJJIJLIJ2 = LJJIJLIJ();
        if (fragmentActivityLJJIJLIJ2 != null && c976340bPB != null) {
            MutableLiveData<C962230b2Q> mutableLiveData = c976340bPB.a;
            if (mutableLiveData != null) {
                mutableLiveData.observe(fragmentActivityLJJIJLIJ2, new C03F0(new RecommendHomeTab$onTabCreated$1$1(this)));
            }
            MutableLiveData<C962220b2P> mutableLiveData2 = c976340bPB.b;
            if (mutableLiveData2 != null) {
                mutableLiveData2.observe(fragmentActivityLJJIJLIJ2, new C03F0(new RecommendHomeTab$onTabCreated$1$2(this)));
            }
        }
        C2208361BOl.LIZ(this.f);
        ComplianceServiceProvider.businessService().addPersonalRecommendStatusListener(this.g);
    }

    @Override // X.C1BQV, X.C1BN7
    public final void LJI(Bundle bundle, String enterType) {
        Intrinsics.checkNotNullParameter(enterType, "enterType");
        C782180UfV c782180UfVLIZ = C782190UfW.LIZ(LJJIJLIJ());
        if (c782180UfVLIZ != null) {
            c782180UfVLIZ.a.setValue(Boolean.TRUE);
        }
        LJJLIIIIJ(enterType);
    }

    @Override // X.C1BQV, X.C1BN7
    public final void LJIILIIL(String exitType, Map params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(exitType, "exitType");
        C1BKX.LIZJ(params, exitType);
        C782180UfV c782180UfVLIZ = C782190UfW.LIZ(LJJIJLIJ());
        if (c782180UfVLIZ != null) {
            c782180UfVLIZ.a.setValue(Boolean.FALSE);
        }
    }

    @Override // X.C1BQV, X.C1BN7
    public final void LJJ(Bundle bundle, String exitType) {
        Intrinsics.checkNotNullParameter(exitType, "exitType");
        C782180UfV c782180UfVLIZ = C782190UfW.LIZ(LJJIJLIJ());
        if (c782180UfVLIZ != null) {
            c782180UfVLIZ.a.setValue(Boolean.FALSE);
        }
    }

    @Override // X.C1BQV, X.C1BN7
    public final void LLLILZLLLI(String refreshType, Map params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(refreshType, "refreshType");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) params);
        eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_hot");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("refresh_homepage_hot", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.homepage.tab.business.RecommendHomeTab", "com.ss.android.ugc.aweme.homepage.tab.business.RecommendHomeTab", "onRefreshMob", "(Ljava/util/Map;Ljava/lang/String;)V", "0");
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [T, kotlin.Unit] */
    @Override // X.C1BQV, X.C1BN7
    public final Map<String, String> LJLL(MainPageMobEvent event, C1BKW publicMobParams) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(publicMobParams, "publicMobParams");
        if (event == MainPageMobEvent.EVENT_ENTER_HOMEPAGE_TAB && Intrinsics.areEqual(publicMobParams.LIZ, "homepage_hangout")) {
            return C1BKR.LIZIZ.LJIIIZ();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        return linkedHashMap;
    }

    @Override // X.C1BQV, X.C1BN7
    public final void LIZLLL(String enterType, Map params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(enterType, "enterType");
        C782180UfV c782180UfVLIZ = C782190UfW.LIZ(LJJIJLIJ());
        if (c782180UfVLIZ != null) {
            c782180UfVLIZ.a.setValue(Boolean.TRUE);
        }
        LJJLIIIIJ(enterType);
        if (Intrinsics.areEqual(params.get("is_top_tab_landing"), "true")) {
            return;
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        HashMap<? extends String, ? extends String> map = (HashMap) params;
        eventMapBuilderNewBuilder.appendParam(map);
        if (Intrinsics.areEqual(enterType, "switch_top_tab")) {
            if (C2401111IsM.LIZIZ.LJLIL()) {
                eventMapBuilderNewBuilder.appendParam("back_to_homepage_hot_popup", 1);
            }
            if (Intrinsics.areEqual(map.get("enter_from"), C2208721BPv.LIZJ(31))) {
                C1AI0 c1ai0 = C1AI0.LIZIZ;
                if (c1ai0.getRouteParams().a) {
                    eventMapBuilderNewBuilder.appendParam("back_to_homepage_hot_popup", ProfileManager.VERSION);
                }
                c1ai0.getRouteParams().a = false;
            }
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_homepage_hot", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.homepage.tab.business.RecommendHomeTab", "com.ss.android.ugc.aweme.homepage.tab.business.RecommendHomeTab", "onEnterMob", "(Ljava/util/Map;Ljava/lang/String;)V", "0");
    }
}
