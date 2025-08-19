package com.ss.android.ugc.aweme.commerce.sdk.mall.homepage.tab;

import X.AnonymousClass0177;
import X.C1027220cjF;
import X.C1351600lAR;
import X.C1BKW;
import X.C1BNM;
import X.C1BOT;
import X.C1BQV;
import X.C1BTA;
import X.C1E7Q;
import X.C1FJM;
import X.C2178961A9j;
import X.C2207191BJy;
import X.C2254581D6f;
import X.C2254681D6p;
import X.C2306601FAh;
import X.C2306751FAw;
import X.C232600oL;
import X.C616680O0p;
import X.InterfaceC2200951AyI;
import X.InterfaceC2210001BUt;
import X.InterfaceC2210841BXz;
import X.InterfaceC2306631FAk;
import X.InterfaceC583650Mo4;
import X.RunnableC2254561D6d;
import X.RunnableC2254701D6r;
import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.IEnterTabPredict;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.commerce.sdk.bubble.MallBubbleManager;
import com.ss.android.ugc.aweme.commerce.sdk.mall.homepage.MallTabAbility;
import com.ss.android.ugc.aweme.commerce.sdk.mall.preload.MixedMallPreloadUtil;
import com.ss.android.ugc.aweme.commerce.sdk.service.CommerceService;
import com.ss.android.ugc.aweme.commerce.service.ICommerceService;
import com.ss.android.ugc.aweme.commerce.service.mall.IECMallOpenService;
import com.ss.android.ugc.aweme.commerce.service.models.IconConfig;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.homepage.api.constant.MainPageMobEvent;
import com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes44.dex */
public final class MallHomeTab extends C1BQV implements C1FJM, InterfaceC2200951AyI, IEnterTabPredict {
    public long c;
    public long d;
    public String e;
    public String f;
    public String g;
    public String h;
    public IconConfig i;
    public long j;
    public C2254581D6f k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f9104m;
    public final RunnableC2254701D6r n;
    public DialogShowingManager o;
    public boolean p;
    public boolean q;
    public boolean r;
    public final RunnableC2254561D6d s;

    /* renamed from: t, reason: collision with root package name */
    public final C2254681D6p f9105t;
    public final Lazy u;

    @Override // X.C1BQV, X.C1BN7
    public final Integer LIZIZ() {
        return null;
    }

    @Override // X.C1FJM
    public final String LJJIII() {
        return "default";
    }

    @Override // X.C1BQV, X.C1BN7
    public final int LJJIJ() {
        return 1;
    }

    @Override // X.C1FJM
    public final String LJJIJIIJIL(int i, String str) {
        return null;
    }

    @Override // X.C1BQV
    public final boolean LJJJIL() {
        return false;
    }

    @Override // X.C1FJM
    public final void j4() {
    }

    @Override // X.C1BQV
    public final void LJJJLIIL() {
        this.r = false;
        this.q = false;
        MixedMallPreloadUtil.LIZ.getClass();
        MixedMallPreloadUtil.LJIILL("homepage_top_tab");
    }

    @Override // X.InterfaceC2200951AyI
    public final Fragment getFragment() {
        WeakReference<Fragment> weakReference = this.a.LIZJ;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    @Override // X.C1BQV, X.C1BN7
    public final boolean isDarkMode() {
        return C1027220cjF.LIZIZ().getTabMallTheme();
    }

    @Override // X.C1BQV, X.C1BN7
    public final boolean l3() {
        return C1027220cjF.LIZIZ().isTabMallBottomBarTheme();
    }

    @Override // X.C1BQV, X.C1BN7
    public final String title() {
        return C1027220cjF.LIZIZ().getHomepageTopMallTitle();
    }

    @Override // com.ss.android.ugc.aweme.api.tab.IEnterTabPredict
    public final IEnterTabPredict.SCENE[] LJJIIJ() {
        if (ABManager.getInstance().getIntValue(true, "ec_mall_tab_callback_refactor", 31744, 1) > 0) {
            return new IEnterTabPredict.SCENE[]{IEnterTabPredict.SCENE.SCENE_KEY_DOWN, IEnterTabPredict.SCENE.SCENE_ON_PAGE_SCROLL_START, IEnterTabPredict.SCENE.SCENE_AFTER_FORMER_PAGE_STOP, IEnterTabPredict.SCENE.SCENE_BEFORE_FORMER_PAGE_STOP};
        }
        return new IEnterTabPredict.SCENE[0];
    }

    @Override // X.C1BQV
    public final void LJJJJZI() {
        Context context;
        super.LJJJJZI();
        if (!this.r && AnonymousClass0177.LIZ(3)) {
            this.r = true;
            MixedMallPreloadUtil.LIZ.getClass();
            MixedMallPreloadUtil.LJIIL("top_xtab", false);
            if (C232600oL.LIZ() && (context = this.a.LIZIZ) != null) {
                C1027220cjF.LIZIZ().preloadLayout(context, CollectionsKt__CollectionsJVMKt.listOf(Integer.valueOf(R.layout.__res_0x7f0d343d)), true);
            }
        }
    }

    @Override // X.InterfaceC2200951AyI
    public final void si1() {
        Integer numValueOf;
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility != null && (numValueOf = Integer.valueOf(topTabAbility.getBadgeStyle(tabId()))) != null && numValueOf.intValue() == 3) {
            return;
        }
        LJJLI(2);
    }

    @Override // X.InterfaceC2200951AyI
    public final void Jr0() {
        if (C1E7Q.LIZIZ.LIZ() && C1BTA.LIZIZ.LJIJJ("homepage_mall") && !this.b.LJIJ(false)) {
            ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
            if (topTabAbility != null && topTabAbility.getBadgeStyle(tabId()) == 3) {
                return;
            }
            ThreadUtils.LIZIZ(new Runnable() { // from class: X.1D6n
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    MallTabAbility.LIZJ(new C2306751FAw(null, null, "mall_order_update_dot", null, "order_message", null, null, null, null, 1992));
                }
            });
            this.c = System.currentTimeMillis();
            String str = this.a.LJI;
            if (str == null) {
                str = "";
            }
            this.e = str;
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", this.e);
            eventMapBuilderNewBuilder.appendParam("previous_page", C1027220cjF.LIZIZ().getPreviousPage());
            eventMapBuilderNewBuilder.appendParam("action_type", "show");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_ecom_notice", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.commerce.sdk.mall.homepage.tab.MallHomeTab", "com.ss.android.ugc.aweme.commerce.sdk.mall.homepage.tab.MallHomeTab", "showOrderRedPoint", "()V", "0");
        }
    }

    @Override // X.C1BQV
    public final void LJJJJZ() {
        Context context;
        String lottieId;
        super.LJJJJZ();
        SystemClock.elapsedRealtime();
        EventBusWrapper.register(this);
        IconConfig iconConfigLIZJ = C616680O0p.LIZJ();
        this.i = iconConfigLIZJ;
        if (iconConfigLIZJ != null && (lottieId = iconConfigLIZJ.getLottieId()) != null && lottieId.length() > 0) {
            String tabId = tabId();
            Intrinsics.checkNotNullParameter(tabId, "tabId");
            C1BOT.LIZ.put(tabId, 1);
        }
        C1027220cjF.LIZIZ().getHomepageTopMallTitle();
        if (!this.r && AnonymousClass0177.LIZ(1)) {
            this.r = true;
            MixedMallPreloadUtil.LIZ.getClass();
            MixedMallPreloadUtil.LJIIL("top_xtab", false);
            if (C232600oL.LIZ() && (context = this.a.LIZIZ) != null) {
                C1027220cjF.LIZIZ().preloadLayout(context, CollectionsKt__CollectionsJVMKt.listOf(Integer.valueOf(R.layout.__res_0x7f0d343d)), true);
            }
        }
    }

    @Override // X.C1BQV
    public final void LJJJLZIJ() {
        Context context;
        if (ABManager.getInstance().getIntValue(true, "mall_tab_opt_preload", 31744, 0) == 1 && !this.q) {
            ICommerceService iCommerceServiceCreateICommerceServicebyMonsterPlugin = CommerceService.createICommerceServicebyMonsterPlugin(false);
            if (iCommerceServiceCreateICommerceServicebyMonsterPlugin != null) {
                iCommerceServiceCreateICommerceServicebyMonsterPlugin.prefetchMallApis("homepage_top_tab");
            }
            this.q = true;
        }
        if (!this.r && AnonymousClass0177.LIZ(4)) {
            this.r = true;
            MixedMallPreloadUtil.LIZ.getClass();
            MixedMallPreloadUtil.LJIIL("top_xtab", false);
            if (C232600oL.LIZ() && (context = this.a.LIZIZ) != null) {
                C1027220cjF.LIZIZ().preloadLayout(context, CollectionsKt__CollectionsJVMKt.listOf(Integer.valueOf(R.layout.__res_0x7f0d343d)), true);
            }
        }
        super.LJJJLZIJ();
    }

    @Override // X.C1BQV
    public final void LJJJZ() {
        Context context;
        if (!this.q) {
            ICommerceService iCommerceServiceCreateICommerceServicebyMonsterPlugin = CommerceService.createICommerceServicebyMonsterPlugin(false);
            if (iCommerceServiceCreateICommerceServicebyMonsterPlugin != null) {
                iCommerceServiceCreateICommerceServicebyMonsterPlugin.prefetchMallApis("homepage_top_tab");
            }
            this.q = true;
        }
        if (!this.r && AnonymousClass0177.LIZ(2)) {
            this.r = true;
            MixedMallPreloadUtil.LIZ.getClass();
            MixedMallPreloadUtil.LJIIL("top_xtab", false);
            if (C232600oL.LIZ() && (context = this.a.LIZIZ) != null) {
                C1027220cjF.LIZIZ().preloadLayout(context, CollectionsKt__CollectionsJVMKt.listOf(Integer.valueOf(R.layout.__res_0x7f0d343d)), true);
            }
        }
        super.LJJJZ();
    }

    public final void LJJLIIIIJ() {
        Long startTime;
        Long endTime;
        String lottieId;
        ITopTabAbility topTabAbility;
        IconConfig iconConfig = this.i;
        Long endTime2 = null;
        if (iconConfig != null && (lottieId = iconConfig.getLottieId()) != null && (topTabAbility = EzHomePage.getTopTabAbility()) != null) {
            topTabAbility.showAnimation(tabId(), lottieId, null, new InterfaceC2210841BXz() { // from class: X.1D6l
                @Override // X.InterfaceC2210841BXz
                public final void onCancel(String reason) {
                    Intrinsics.checkNotNullParameter(reason, "reason");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("setIconAnima canceled: ");
                    sb.append(reason);
                    ALog.i("MallHomeTabTag", StringBuilderCache.release(sb));
                    this.LIZ.l = false;
                }

                @Override // X.InterfaceC2210841BXz
                public final void onResult(boolean z) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("setIconAnima result: ");
                    sb.append(z);
                    ALog.i("MallHomeTabTag", StringBuilderCache.release(sb));
                    this.LIZ.l = z;
                }
            });
        }
        if (this.p) {
            QmiHandler.removeCallbacks2(LJJIL(), this.s);
        }
        long jLIZLLL = C616680O0p.LIZLLL();
        IconConfig iconConfig2 = this.i;
        if (iconConfig2 != null && (endTime = iconConfig2.getEndTime()) != null) {
            LJJIL().postDelayed(this.s, endTime.longValue() - jLIZLLL);
            this.p = true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("icon startTime: ");
        IconConfig iconConfig3 = this.i;
        if (iconConfig3 != null) {
            startTime = iconConfig3.getStartTime();
        } else {
            startTime = null;
        }
        sb.append(startTime);
        sb.append(", endTime: ");
        IconConfig iconConfig4 = this.i;
        if (iconConfig4 != null) {
            endTime2 = iconConfig4.getEndTime();
        }
        sb.append(endTime2);
        sb.append(", serverTime: ");
        sb.append(jLIZLLL);
        ALog.i("MallHomeTabTag", StringBuilderCache.release(sb));
    }

    @Override // X.C1BQV, X.C1BN7
    public final void LJJIIJZLJL(C2207191BJy c2207191BJy) {
        super.LJJIIJZLJL(c2207191BJy);
        this.h = "click";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.1D6r] */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.1D6d] */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.1D6p] */
    public MallHomeTab(C1BNM tabContext) {
        super(tabContext);
        Intrinsics.checkNotNullParameter(tabContext, "tabContext");
        this.e = "";
        this.f = "";
        this.g = "";
        this.h = "slide";
        this.n = new Runnable() { // from class: X.1D6r
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LJJLIIIIJ();
            }
        };
        this.s = new Runnable() { // from class: X.1D6d
            public CallbackRunnable _d_p;

            /* JADX WARN: Removed duplicated region for block: B:11:0x0072  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() {
                /*
                    r7 = this;
                    com.ss.android.ugc.aweme.commerce.sdk.mall.homepage.tab.MallHomeTab r0 = r7.a
                    r5 = 0
                    r0.p = r5
                    com.ss.android.ugc.aweme.commerce.service.models.IconConfig r6 = X.C616680O0p.LIZJ()
                    if (r6 == 0) goto Lb4
                    com.ss.android.ugc.aweme.commerce.sdk.mall.homepage.tab.MallHomeTab r0 = r7.a
                    r0.i = r6
                    long r2 = X.C616680O0p.LIZLLL()
                    com.ss.android.ugc.aweme.commerce.sdk.mall.homepage.tab.MallHomeTab r0 = r7.a
                    com.ss.android.ugc.aweme.commerce.service.models.IconConfig r0 = r0.i
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
                    java.lang.Long r0 = r0.getStartTime()
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
                    long r4 = r0.longValue()
                    int r0 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
                    if (r0 > 0) goto L72
                    com.ss.android.ugc.aweme.commerce.sdk.mall.homepage.tab.MallHomeTab r0 = r7.a
                    com.ss.android.ugc.aweme.commerce.service.models.IconConfig r0 = r0.i
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
                    java.lang.Long r0 = r0.getEndTime()
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
                    long r4 = r0.longValue()
                    int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
                    if (r0 >= 0) goto L72
                    com.ss.android.ugc.aweme.commerce.sdk.mall.homepage.tab.MallHomeTab r0 = r7.a
                    r0.LJJLIIIIJ()
                L44:
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "icon startTime: "
                    r1.append(r0)
                    java.lang.Long r0 = r6.getStartTime()
                    r1.append(r0)
                    java.lang.String r0 = ", endTime: "
                    r1.append(r0)
                    java.lang.Long r0 = r6.getEndTime()
                    r1.append(r0)
                    java.lang.String r0 = ", serverTime: "
                    r1.append(r0)
                    r1.append(r2)
                    java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    java.lang.String r0 = "MallHomeTabTag"
                    com.ss.android.agilelogger.ALog.i(r0, r1)
                L71:
                    return
                L72:
                    com.ss.android.ugc.aweme.commerce.sdk.mall.homepage.tab.MallHomeTab r0 = r7.a
                    com.ss.android.ugc.aweme.commerce.service.models.IconConfig r0 = r0.i
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
                    java.lang.Long r0 = r0.getStartTime()
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
                    long r4 = r0.longValue()
                    int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
                    if (r0 >= 0) goto L44
                    com.ss.android.ugc.aweme.commerce.sdk.mall.homepage.tab.MallHomeTab r0 = r7.a
                    android.os.Handler r1 = r0.LJJIL()
                    com.ss.android.ugc.aweme.commerce.sdk.mall.homepage.tab.MallHomeTab r0 = r7.a
                    X.1D6r r0 = r0.n
                    com.bytedance.qmi.handler.base.QmiHandler.removeCallbacks2(r1, r0)
                    com.ss.android.ugc.aweme.commerce.sdk.mall.homepage.tab.MallHomeTab r0 = r7.a
                    android.os.Handler r5 = r0.LJJIL()
                    com.ss.android.ugc.aweme.commerce.sdk.mall.homepage.tab.MallHomeTab r0 = r7.a
                    X.1D6r r4 = r0.n
                    com.ss.android.ugc.aweme.commerce.service.models.IconConfig r0 = r0.i
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
                    java.lang.Long r0 = r0.getStartTime()
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
                    long r0 = r0.longValue()
                    long r0 = r0 - r2
                    r5.postDelayed(r4, r0)
                    goto L44
                Lb4:
                    com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility r4 = com.ss.android.ugc.aweme.ability.EzHomePage.getTopTabAbility()
                    r3 = 0
                    if (r4 == 0) goto Lce
                    com.ss.android.ugc.aweme.commerce.sdk.mall.homepage.tab.MallHomeTab r0 = r7.a
                    java.lang.String r2 = r0.tabId()
                    com.ss.android.ugc.aweme.commerce.service.ICommerceService r0 = X.C1027220cjF.LIZIZ()
                    java.lang.String r1 = r0.getHomepageTopMallTitle()
                    java.lang.Boolean r0 = java.lang.Boolean.FALSE
                    r4.updateTitle(r2, r1, r0, r5)
                Lce:
                    com.ss.android.ugc.aweme.commerce.sdk.mall.homepage.tab.MallHomeTab r0 = r7.a
                    r0.l = r5
                    X.1BQW r0 = r0.b
                    boolean r0 = r0.LJIJ(r5)
                    if (r0 == 0) goto L71
                    com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility r0 = com.ss.android.ugc.aweme.ability.EzHomePage.getTopTabAbility()
                    if (r0 == 0) goto L71
                    r0.updateIndicator(r3)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.RunnableC2254561D6d.run():void");
            }
        };
        this.f9105t = new InterfaceC583650Mo4() { // from class: X.1D6p
            @Override // X.InterfaceC583650Mo4
            public final void LIZ(String flag) {
                Intrinsics.checkNotNullParameter(flag, "flag");
                C1BTA.LIZIZ.LJFF("homepage_mall", Intrinsics.areEqual(flag, "cache"), true);
            }
        };
        this.u = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(82));
    }

    @Override // com.ss.android.ugc.aweme.api.tab.IEnterTabPredict
    public final void LJJII(IEnterTabPredict.SCENE predictScene) {
        Intrinsics.checkNotNullParameter(predictScene, "predictScene");
        int i = C2178961A9j.LIZ[predictScene.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        LJJJJLL(1.0f);
                        return;
                    }
                    return;
                }
                LJJJJZI();
                return;
            }
            LJJJZ();
            return;
        }
        LJJJLZIJ();
    }

    @Subscribe
    public final void onMobEnterFromEvent(C1351600lAR enterFromEvent) {
        boolean z;
        Intrinsics.checkNotNullParameter(enterFromEvent, "enterFromEvent");
        String str = this.f;
        if (str.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            str = enterFromEvent.LIZ;
            Intrinsics.checkNotNullExpressionValue(str, "getEventType(...)");
        }
        this.g = str;
        String str2 = enterFromEvent.LIZ;
        Intrinsics.checkNotNullExpressionValue(str2, "getEventType(...)");
        this.f = str2;
    }

    @Override // X.C1BQV, X.C1BN7
    public final void LJIJ(Bundle bundle) {
        ActivityResultCaller activityResultCaller;
        InterfaceC2210001BUt interfaceC2210001BUt;
        String str;
        InterfaceC2210001BUt interfaceC2210001BUt2;
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility != null) {
            topTabAbility.isTabScrolling();
        }
        ITopTabAbility topTabAbility2 = EzHomePage.getTopTabAbility();
        if (topTabAbility2 != null) {
            topTabAbility2.isTabScrolling();
        }
        ActivityResultCaller fragment = getFragment();
        String strCurrentSelectTab = null;
        if ((fragment instanceof InterfaceC2210001BUt) && (interfaceC2210001BUt2 = (InterfaceC2210001BUt) fragment) != null) {
            interfaceC2210001BUt2.gf();
        }
        this.f9104m = false;
        WeakReference<Fragment> weakReference = this.a.LIZJ;
        if (weakReference != null) {
            activityResultCaller = (Fragment) weakReference.get();
        } else {
            activityResultCaller = null;
        }
        if ((activityResultCaller instanceof InterfaceC2210001BUt) && (interfaceC2210001BUt = (InterfaceC2210001BUt) activityResultCaller) != null) {
            ITopTabAbility topTabAbility3 = EzHomePage.getTopTabAbility();
            if (topTabAbility3 != null) {
                strCurrentSelectTab = topTabAbility3.currentSelectTab(false);
            }
            int iLJIJI = C1BTA.LIZIZ.LJIJI(strCurrentSelectTab);
            if (iLJIJI != 0) {
                if (iLJIJI != 1) {
                    if (iLJIJI != 7) {
                        if (iLJIJI != 22) {
                            str = "";
                        } else {
                            str = "homepage_familiar";
                        }
                    } else {
                        str = "homepage_fresh";
                    }
                } else {
                    str = "homepage_follow";
                }
            } else {
                str = "homepage_hot";
            }
            interfaceC2210001BUt.dC("", str, false);
        }
        C1027220cjF.LIZIZ().setReplaceToTopMallTab(false);
        MallBubbleManager.LIZ.getClass();
        MallBubbleManager.LJFF();
    }

    @Override // X.C1BQV
    public final void LJJJJLL(float f) {
        Context context;
        if (ABManager.getInstance().getIntValue(true, "mall_tab_opt_preload", 31744, 0) == 1 && f > 0.0f && !this.q) {
            ICommerceService iCommerceServiceCreateICommerceServicebyMonsterPlugin = CommerceService.createICommerceServicebyMonsterPlugin(false);
            if (iCommerceServiceCreateICommerceServicebyMonsterPlugin != null) {
                iCommerceServiceCreateICommerceServicebyMonsterPlugin.prefetchMallApis("homepage_top_tab");
            }
            this.q = true;
        }
        if (!this.r && ABManager.getInstance().getIntValue(true, "ec_mall_preload_execute_opt", 31744, 0) > 0) {
            this.r = true;
            MixedMallPreloadUtil.LIZ.getClass();
            MixedMallPreloadUtil.LJIIL("top_xtab", false);
            if (C232600oL.LIZ() && (context = this.a.LIZIZ) != null) {
                C1027220cjF.LIZIZ().preloadLayout(context, CollectionsKt__CollectionsJVMKt.listOf(Integer.valueOf(R.layout.__res_0x7f0d343d)), true);
            }
        }
        super.LJJJJLL(f);
    }

    @Override // X.C1BQV
    public final void LJJJLL(Bundle bundle) {
        InterfaceC2306631FAk interfaceC2306631FAk;
        EventBusWrapper.unregister(this);
        QmiHandler.removeCallbacksAndMessages2(LJJIL(), null);
        this.o = null;
        C1027220cjF.LIZIZ().setReplaceToTopMallTab(false);
        C1027220cjF.LIZIZ().releaseMallDataEngine(true);
        this.f9104m = false;
        C2254581D6f c2254581D6f = this.k;
        if (c2254581D6f != null) {
            C2306601FAh c2306601FAh = MallTabAbility.LIZIZ;
            c2306601FAh.getClass();
            C2306751FAw c2306751FAw = c2306601FAh.b;
            if (c2306751FAw != null) {
                interfaceC2306631FAk = c2306751FAw.LJI;
            } else {
                interfaceC2306631FAk = null;
            }
            if (Intrinsics.areEqual(c2254581D6f, interfaceC2306631FAk)) {
                c2306601FAh.b = null;
            }
        }
        this.k = null;
        IECMallOpenService iECMallOpenService = (IECMallOpenService) this.u.getValue();
        if (iECMallOpenService != null) {
            iECMallOpenService.LJFF(this.f9105t);
        }
        this.r = false;
        this.q = false;
        MixedMallPreloadUtil.LIZ.getClass();
        MixedMallPreloadUtil.LJIILL("homepage_top_tab");
    }

    public final void LJJLI(final int i) {
        Integer numValueOf;
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility == null || (numValueOf = Integer.valueOf(topTabAbility.getBadgeStyle(tabId()))) == null || numValueOf.intValue() == 0 || numValueOf.intValue() == 2) {
            return;
        }
        this.d = System.currentTimeMillis();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", this.e);
        eventMapBuilderNewBuilder.appendParam("previous_page", C1027220cjF.LIZIZ().getPreviousPage());
        eventMapBuilderNewBuilder.appendParam("action_type", "click");
        eventMapBuilderNewBuilder.appendParam("show_click_interval_ms", this.d - this.c);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_ecom_notice", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.commerce.sdk.mall.homepage.tab.MallHomeTab", "com.ss.android.ugc.aweme.commerce.sdk.mall.homepage.tab.MallHomeTab", "hideMallTabDot", "(I)V", "0");
        ThreadUtils.LIZIZ(new Runnable() { // from class: X.1D6t
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                MallTabAbility.LIZIZ(i);
            }
        });
        C1027220cjF.LIZIZ().markOrderLogisticsMessagRead(3);
    }

    @Override // X.C1BQV, X.C1BN7
    public final void LJIILL(Bundle bundle) {
        ActivityResultCaller activityResultCaller;
        String str;
        String str2;
        InterfaceC2210001BUt interfaceC2210001BUt;
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility != null) {
            topTabAbility.isTabScrolling();
        }
        ActivityResultCaller fragment = getFragment();
        String string = null;
        if ((fragment instanceof InterfaceC2210001BUt) && (interfaceC2210001BUt = (InterfaceC2210001BUt) fragment) != null) {
            interfaceC2210001BUt.gf();
        }
        this.f9104m = true;
        LJJLI(1);
        if (this.l) {
            String str3 = this.h;
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("EVENT_ORIGIN_FEATURE", "TEMAI");
            if (Intrinsics.areEqual(str3, "click")) {
                str2 = this.g;
            } else {
                str2 = this.f;
            }
            eventMapBuilderNewBuilder.appendParam("enter_from", str2);
            eventMapBuilderNewBuilder.appendParam("action_type", str3);
            eventMapBuilderNewBuilder.appendParam("show_click_interval_ms", System.currentTimeMillis() - this.j);
            eventMapBuilderNewBuilder.appendParam("previous_page", C1027220cjF.LIZIZ().getPreviousPage());
            TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_ecom_icon", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.commerce.sdk.mall.homepage.tab.MallHomeTab", "com.ss.android.ugc.aweme.commerce.sdk.mall.homepage.tab.MallHomeTab", "logIconClickEvent", "(Ljava/lang/String;)V", "0");
            this.h = "slide";
        }
        WeakReference<Fragment> weakReference = this.a.LIZJ;
        if (weakReference != null) {
            activityResultCaller = (Fragment) weakReference.get();
        } else {
            activityResultCaller = null;
        }
        if (activityResultCaller instanceof InterfaceC2210001BUt) {
            InterfaceC2210001BUt interfaceC2210001BUt2 = (InterfaceC2210001BUt) activityResultCaller;
            C1BTA c1bta = C1BTA.LIZIZ;
            if (bundle != null) {
                string = bundle.getString("pre_tab_id");
            }
            int iLJIJI = c1bta.LJIJI(string);
            if (iLJIJI != 0) {
                if (iLJIJI != 1) {
                    if (iLJIJI != 7) {
                        if (iLJIJI != 22) {
                            str = "";
                        } else {
                            str = "homepage_familiar";
                        }
                    } else {
                        str = "homepage_fresh";
                    }
                } else {
                    str = "homepage_follow";
                }
            } else {
                str = "homepage_hot";
            }
            interfaceC2210001BUt2.dC(str, "", true);
        }
        C1027220cjF.LIZIZ().clearMallRedPointData();
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x0181  */
    /* JADX WARN: Type inference failed for: r14v0, types: [X.1D6f, X.1FAk] */
    @Override // X.C1BQV, X.C1BN7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(android.os.Bundle r19) {
        /*
            Method dump skipped, instructions count: 413
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.mall.homepage.tab.MallHomeTab.LIZ(android.os.Bundle):void");
    }

    @Override // X.C1BQV, X.C1BN7
    public final void LLLILZLLLI(String refreshType, Map params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(refreshType, "refreshType");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("refresh_homepage_ecom", (Map<String, String>) params, "com.ss.android.ugc.aweme.commerce.sdk.mall.homepage.tab.MallHomeTab", "com.ss.android.ugc.aweme.commerce.sdk.mall.homepage.tab.MallHomeTab", "onRefreshMob", "(Ljava/util/Map;Ljava/lang/String;)V", "0");
    }

    @Override // X.C1BQV, X.C1BN7
    public final Map<String, String> LJLL(MainPageMobEvent event, C1BKW publicMobParams) {
        InterfaceC2210001BUt interfaceC2210001BUt;
        Map<String, String> mapLJLL;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(publicMobParams, "publicMobParams");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("tab_id", "homepage_mall");
        ActivityResultCaller fragment = getFragment();
        if ((fragment instanceof InterfaceC2210001BUt) && (interfaceC2210001BUt = (InterfaceC2210001BUt) fragment) != null && (mapLJLL = interfaceC2210001BUt.LJLL(event, publicMobParams)) != null) {
            linkedHashMap.putAll(mapLJLL);
        }
        return linkedHashMap;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x003b A[PHI: r1
      0x003b: PHI (r1v3 java.lang.String) = (r1v1 java.lang.String), (r1v4 java.lang.String) binds: [B:18:0x0039, B:16:0x0036] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.C1BQV, X.C1BN7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJI(android.os.Bundle r6, java.lang.String r7) {
        /*
            r5 = this;
            java.lang.String r0 = "enterType"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            X.1BTA r1 = X.C1BTA.LIZIZ
            java.lang.String r0 = "homepage_mall"
            boolean r0 = r1.LJJIIJ(r0)
            if (r0 != 0) goto L47
            java.lang.String r0 = "switch_top_tab"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r7, r0)
            if (r0 == 0) goto L47
            com.ss.android.ugc.aweme.ability.EzHomePage r0 = com.ss.android.ugc.aweme.ability.EzHomePage.INSTANCE
            com.ss.android.ugc.aweme.ability.IMFPageAbility r0 = r0.getIMFPageAbility()
            r4 = 0
            if (r0 == 0) goto L48
            androidx.fragment.app.Fragment r3 = r0.Dq0()
        L24:
            boolean r0 = r3 instanceof X.InterfaceC2210001BUt
            if (r0 == 0) goto L47
            X.1BUt r3 = (X.InterfaceC2210001BUt) r3
            if (r3 == 0) goto L47
            java.lang.String r2 = ""
            if (r6 == 0) goto L38
            java.lang.String r0 = "enter_from"
            java.lang.String r1 = r6.getString(r0)
            if (r1 != 0) goto L3b
        L38:
            r1 = r2
            if (r6 == 0) goto L44
        L3b:
            java.lang.String r0 = "enter_method"
            java.lang.String r0 = r6.getString(r0)
            if (r0 == 0) goto L44
            r2 = r0
        L44:
            r3.mo(r1, r2, r4)
        L47:
            return
        L48:
            r3 = r4
            goto L24
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.mall.homepage.tab.MallHomeTab.LJI(android.os.Bundle, java.lang.String):void");
    }

    @Override // X.InterfaceC2308071FFy
    public final void LJIIIZ(int i, Throwable th, String str, boolean z) {
        this.j = System.currentTimeMillis();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("EVENT_ORIGIN_FEATURE", "TEMAI");
        eventMapBuilderNewBuilder.appendParam("enter_from", this.f);
        eventMapBuilderNewBuilder.appendParam("action_type", "show");
        eventMapBuilderNewBuilder.appendParam("previous_page", C1027220cjF.LIZIZ().getPreviousPage());
        eventMapBuilderNewBuilder.appendParam("status", Boolean.valueOf(z));
        eventMapBuilderNewBuilder.appendParam("type", i);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_ecom_icon", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.commerce.sdk.mall.homepage.tab.MallHomeTab", "com.ss.android.ugc.aweme.commerce.sdk.mall.homepage.tab.MallHomeTab", "onMaterialLoadFinished", "(IZLjava/lang/String;Ljava/lang/Throwable;)V", "0");
    }
}
