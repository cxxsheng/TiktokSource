package com.ss.android.ugc.aweme.homepage.tab.business;

import X.C038E;
import X.C098S;
import X.C0XXV;
import X.C1001400c3b;
import X.C1013603r1;
import X.C14LF;
import X.C150100b2;
import X.C1757960vjr;
import X.C1757980vjt;
import X.C18NZ;
import X.C1BCM;
import X.C1BJE;
import X.C1BJW;
import X.C1BK0;
import X.C1BNM;
import X.C1BTG;
import X.C2205031BBq;
import X.C2206801BIl;
import X.C2207141BJt;
import X.C2207181BJx;
import X.C2207191BJy;
import X.C2207411BKu;
import X.C2207821BMj;
import X.C2207841BMl;
import X.C2207911BMs;
import X.C2266561Dgp;
import X.C23597096i;
import X.C782180UfV;
import X.C782190UfW;
import X.C788130Up6;
import X.C789102vu;
import X.C836930Wlc;
import X.C8404039z;
import X.InterfaceC1665400tKZ;
import X.InterfaceC1676770tcu;
import X.InterfaceC1682730tmW;
import X.InterfaceC2207921BMt;
import X.InterfaceC854610XXs;
import X.InterpolatorC1218690hi4;
import Y.AObjectS75S0200000_19;
import android.content.Context;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationSet;
import android.view.animation.ScaleAnimation;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.Transformations;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.crash.Ensure;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.dux.popover.menu.DuxPopoverEntranceMenuView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.HomePageTopTabIndicatorType;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.c2feed.exp.C2RecFloatPlayerExp;
import com.ss.android.ugc.aweme.c2feed.exp.C2RecommendExp;
import com.ss.android.ugc.aweme.c2feed.helper.C2OtherEntranceViewModel;
import com.ss.android.ugc.aweme.c2feed.helper.EnterMethod;
import com.ss.android.ugc.aweme.c2feed.viewmodel.C2AcViewModel;
import com.ss.android.ugc.aweme.c2page.api.IC2LaunchPreloadTask;
import com.ss.android.ugc.aweme.c2page.common.model.C2PreloadType;
import com.ss.android.ugc.aweme.c2recommend.entrance.bottomtab.data.C2BottomTabEntranceShowStatusStore;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2EnterAnimationExp;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2FeedSwitchPreviewEntry;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2FeedTopRecEntryReversedExp;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2HomePageLongPressExp;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2PinchEntranceConfigExp;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2RecommendFeedNewEntryExp;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2RecommendPreRenderAb;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2TouchDownPreloadExp;
import com.ss.android.ugc.aweme.c2recommend.refreshopt.guide.FeedDoubleHomepageRefreshGuideComponent;
import com.ss.android.ugc.aweme.c2recommend.refreshopt.guide.FeedLongPressHomepageRefreshComponent;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.exp.C2RecResumePlayInversionExp;
import com.ss.android.ugc.aweme.exp.C2SwitchDirectlyAnimExp;
import com.ss.android.ugc.aweme.experiment.C2RefreshOptExp;
import com.ss.android.ugc.aweme.feed.helper.C2TabChangeHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.snapshot.SnapShotGestureController;
import com.ss.android.ugc.aweme.feed.snapshot.SnapShotManager;
import com.ss.android.ugc.aweme.feed.snapshot.SnapShotPlayer;
import com.ss.android.ugc.aweme.feed.snapshot.SurfaceSnapShotAB;
import com.ss.android.ugc.aweme.homepage.experiment.C2RecommendEntryAnimationExp;
import com.ss.android.ugc.aweme.homepage.tab.business.XRecommendHomeTab;
import com.ss.android.ugc.aweme.o.c2feed.core.utils.C2VariableStore;
import com.ss.android.ugc.aweme.setting.services.C2PreviewSettingImpl;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.ALambdaS31S1101000_46;
import kotlin.jvm.internal.ALambdaS42S1101000_46;
import kotlin.jvm.internal.ALambdaS518S0200000_46;
import kotlin.jvm.internal.ALambdaS5S1310000_46;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.reflect.KProperty;

/* loaded from: classes42.dex */
public final class XRecommendHomeTab extends C2207821BMj implements InterfaceC854610XXs {
    public static final C2207181BJx o;
    public static final /* synthetic */ KProperty<Object>[] p;
    public static final String q;
    public static boolean r;
    public static boolean s;
    public final C1013603r1 d;
    public final C2207141BJt e;
    public final XRecommendHomeTab$onBottomTabClickListener$1 f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public final C1BJE j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f10375m;
    public long n;

    @Override // X.C1BQV, X.C1BN7
    public final void LJIIZILJ() {
        LJJLIIIJILLIZJL();
    }

    @Override // X.C1BQV
    public final void LJJJJZ() {
        super.LJJJJZ();
    }

    @Override // X.C1BQV, X.C1BN7
    public final boolean LJJIFFI() {
        C2RecommendPreRenderAb.LIZ.getClass();
        return !C2RecommendPreRenderAb.LJI();
    }

    @Override // X.C1BQV
    public final long LJJIJL() {
        return C2RecommendExp.LIZ().LIZIZ();
    }

    public final C2OtherEntranceViewModel LJJLIIIJ() {
        return (C2OtherEntranceViewModel) this.h.getValue();
    }

    @Override // X.InterfaceC854610XXs
    public final String getCurrentTabId() {
        C2207911BMs c2207911BMs = this.c.LIZIZ().LIZLLL;
        if (c2207911BMs != null) {
            return c2207911BMs.LIZ;
        }
        return null;
    }

    @Override // X.C1BQV
    public final HomePageTopTabIndicatorType LJJIZ() {
        C2RecommendPreRenderAb.LIZ.getClass();
        if (C2RecommendPreRenderAb.LJI()) {
            if (C150100b2.LIZ) {
                return super.LJJIZ();
            }
            return HomePageTopTabIndicatorType.C2;
        }
        return super.LJJIZ();
    }

    @Override // X.InterfaceC854610XXs
    public final boolean qW() {
        C2RecommendPreRenderAb.LIZ.getClass();
        if (C2RecommendPreRenderAb.LIZ() && C2RecommendPreRenderAb.LJFF()) {
            return true;
        }
        return false;
    }

    @Override // X.C2207821BMj, X.C1BQV, X.C1BN7
    public final Fragment fragment() {
        C1BTG c1btg = C1BTG.LIZIZ;
        String str = q;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fragment() ");
        sb.append(this);
        c1btg.LIZLLL(str, StringBuilderCache.release(sb));
        C2207411BKu c2207411BKu = this.c;
        Context context = this.a.LIZIZ;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        FragmentActivity fragmentActivity = (FragmentActivity) context;
        c2207411BKu.getClass();
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        c2207411BKu.LIZ.LIZJ(fragmentActivity);
        C2207841BMl c2207841BMl = new C2207841BMl() { // from class: X.1BKL
            @Override // X.C2207841BMl, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
            public final String getSceneFullName() {
                return "com/ss/android/ugc/aweme/homepage/ui/recommend/XRecommendFragment";
            }

            @Override // X.C2207841BMl, X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
            public final String getSceneSimpleName() {
                return "XRecommendFragment";
            }

            @Override // X.C1B2O
            public final void vV(long j) {
            }

            /* JADX WARN: Removed duplicated region for block: B:16:0x004f  */
            /* JADX WARN: Removed duplicated region for block: B:27:0x008e  */
            @Override // X.C2207841BMl, X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final android.view.View onCreateView(android.view.LayoutInflater r13, android.view.ViewGroup r14, android.os.Bundle r15) {
                /*
                    r12 = this;
                    java.lang.String r0 = "inflater"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
                    boolean r6 = com.ss.android.ugc.aweme.c2recommend.experiment.C2FeedSwitchPreviewEntry.LIZIZ()
                    r5 = 0
                    java.lang.String r4 = "1"
                    java.lang.String r3 = "java/lang/Throwable"
                    java.lang.String r2 = "ocv"
                    java.lang.String r1 = "c.s.a.u.aw.ho.ui.rec2.xre4"
                    r0 = -1
                    r9 = 0
                    if (r6 != 0) goto L5b
                    boolean r6 = com.ss.android.ugc.aweme.c2recommend.experiment.C2RecommendFeedNewEntryExp.LJII()
                    if (r6 != 0) goto L5b
                    androidx.fragment.app.FragmentActivity r8 = r12.getActivity()
                    if (r8 == 0) goto L4f
                    com.bytedance.nita.Nita r7 = com.bytedance.nita.Nita.INSTANCE     // Catch: java.lang.Throwable -> L39
                    java.lang.String r6 = "RecommendTabNitaView"
                    com.bytedance.nita.api.INitaView r6 = r7.getNitaView(r6)     // Catch: java.lang.Throwable -> L39
                    com.bytedance.nita.api.AbsGlobalNitaView r6 = (com.bytedance.nita.api.AbsGlobalNitaView) r6     // Catch: java.lang.Throwable -> L39
                    r7 = 2131563899(0x7f0d157b, float:1.8753268E38)
                    r10 = 4
                    r11 = 0
                    android.view.View r6 = com.bytedance.nita.api.AbsGlobalNitaView.getReuseViewWithActvity$default(r6, r7, r8, r9, r10, r11)     // Catch: java.lang.Throwable -> L39
                    kotlin.Result.m1866constructorimpl(r6)     // Catch: java.lang.Throwable -> L39
                    goto L44
                L39:
                    r6 = move-exception
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r6, r1, r2, r3, r4)
                    java.lang.Object r6 = kotlin.ResultKt.createFailure(r6)
                    kotlin.Result.m1866constructorimpl(r6)
                L44:
                    boolean r1 = kotlin.Result.m1872isFailureimpl(r6)
                    if (r1 != 0) goto L4b
                    r5 = r6
                L4b:
                    android.view.View r5 = (android.view.View) r5
                    if (r5 != 0) goto L99
                L4f:
                    android.content.Context r2 = r12.getContext()
                    r1 = 2131563899(0x7f0d157b, float:1.8753268E38)
                    android.view.View r5 = X.C2234501CQz.LIZIZ(r2, r1, r14, r9, r0)
                    goto L99
                L5b:
                    androidx.fragment.app.FragmentActivity r8 = r12.getActivity()
                    if (r8 == 0) goto L8e
                    com.bytedance.nita.Nita r7 = com.bytedance.nita.Nita.INSTANCE     // Catch: java.lang.Throwable -> L78
                    java.lang.String r6 = "PreviewRecommendTabNitaView"
                    com.bytedance.nita.api.INitaView r6 = r7.getNitaView(r6)     // Catch: java.lang.Throwable -> L78
                    com.bytedance.nita.api.AbsGlobalNitaView r6 = (com.bytedance.nita.api.AbsGlobalNitaView) r6     // Catch: java.lang.Throwable -> L78
                    r7 = 2131563900(0x7f0d157c, float:1.875327E38)
                    r10 = 4
                    r11 = 0
                    android.view.View r6 = com.bytedance.nita.api.AbsGlobalNitaView.getReuseViewWithActvity$default(r6, r7, r8, r9, r10, r11)     // Catch: java.lang.Throwable -> L78
                    kotlin.Result.m1866constructorimpl(r6)     // Catch: java.lang.Throwable -> L78
                    goto L83
                L78:
                    r6 = move-exception
                    com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r6, r1, r2, r3, r4)
                    java.lang.Object r6 = kotlin.ResultKt.createFailure(r6)
                    kotlin.Result.m1866constructorimpl(r6)
                L83:
                    boolean r1 = kotlin.Result.m1872isFailureimpl(r6)
                    if (r1 != 0) goto L8a
                    r5 = r6
                L8a:
                    android.view.View r5 = (android.view.View) r5
                    if (r5 != 0) goto L99
                L8e:
                    android.content.Context r2 = r12.getContext()
                    r1 = 2131563900(0x7f0d157c, float:1.875327E38)
                    android.view.View r5 = X.C2234501CQz.LIZIZ(r2, r1, r14, r9, r0)
                L99:
                    r0 = 2131412947(0x7f0ac7d3, float:1.84471E38)
                    android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r5, r0)
                    X.1BMn r0 = (X.InterfaceC2207861BMn) r0
                    r12.p = r0
                    return r5
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1BKL.onCreateView(android.view.LayoutInflater, android.view.ViewGroup, android.os.Bundle):android.view.View");
            }
        };
        LJJLIIIIJ(c2207841BMl);
        return c2207841BMl;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.C1BQV, X.C1BN7
    public final String title() {
        T tTitle;
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            if (ComplianceServiceProvider.businessService().isPersonalRecommendOn()) {
                tTitle = super.title();
            } else {
                tTitle = "探索";
            }
            callResult.value = tTitle;
        }
        return (String) callScope.getCallResult().value;
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.1BJx] */
    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(XRecommendHomeTab.class, "cardPosVM", "getCardPosVM()Lcom/ss/android/ugc/aweme/c2_base/viewmodel/C2PlayableCardPosVM;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        MutablePropertyReference1Impl mutablePropertyReference1Impl2 = new MutablePropertyReference1Impl(XRecommendHomeTab.class, "c2EntranceAbility", "getC2EntranceAbility()Lcom/ss/android/ugc/aweme/ability/IEntranceAbility;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl2);
        MutablePropertyReference1Impl mutablePropertyReference1Impl3 = new MutablePropertyReference1Impl(XRecommendHomeTab.class, "buttonVM", "getButtonVM()Lcom/ss/android/ugc/aweme/c2_base/viewmodel/C2SelectedBtnStatusVM;", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl3);
        p = new KProperty[]{mutablePropertyReference1Impl, mutablePropertyReference1Impl2, mutablePropertyReference1Impl3};
        o = new Object() { // from class: X.1BJx
        };
        q = "XRecommendHomeTab";
    }

    @Override // X.C1BQV
    public final void LJJJLZIJ() {
        String str;
        super.LJJJLZIJ();
        C2RecommendPreRenderAb.LIZ.getClass();
        if (!C2RecommendPreRenderAb.LJI()) {
            return;
        }
        this.n = System.currentTimeMillis();
        if (C2TouchDownPreloadExp.LIZ() <= 0 || this.f10375m) {
            return;
        }
        C2207911BMs c2207911BMsLIZ = this.c.LIZ();
        if (c2207911BMsLIZ != null) {
            str = c2207911BMsLIZ.LIZ;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, "homepage_hot")) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("preload_page", "homepage_square");
            Context context = this.a.LIZIZ;
            if (context != null) {
                linkedHashMap.put("preload_context", context);
            }
            C038E c038e = IC2LaunchPreloadTask.LIZ;
            C2PreloadType c2PreloadType = C2PreloadType.TAB_TOUCH_DOWN;
            c038e.getClass();
            C038E.LIZ(c2PreloadType, linkedHashMap);
            Task.callInBackground(new Callable() { // from class: X.0XYL
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("enter_method", EnterMethod.REPEAT_CLICK_TOP_TAB.getMethod());
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("c2_prefetch_push", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.homepage.tab.business.XRecommendHomeTab", "com.ss.android.ugc.aweme.homepage.tab.business.XRecommendHomeTab$onTabViewTouchDown$2", "call", "()V", "0");
                    return Unit.INSTANCE;
                }
            });
            this.f10375m = true;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJJLIIIJILLIZJL() {
        T tTitle;
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            if (ComplianceServiceProvider.businessService().isPersonalRecommendOn()) {
                tTitle = super.title();
            } else {
                tTitle = "探索";
            }
            callResult.value = tTitle;
        }
        String tabText = (String) callScope.getCallResult().value;
        Intrinsics.checkNotNullParameter(tabText, "tabText");
        C1001400c3b.LIZIZ = tabText;
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility != null) {
            topTabAbility.updateTitle(tabId(), tabText, Boolean.FALSE, false);
        }
    }

    @Override // X.C1BQV
    public final void LJJJJL(int i) {
        super.LJJJJL(i);
        ALog.i(q, "onHotSwitchStart, refresh ab.");
        C2RecommendPreRenderAb.LIZ.LIZLLL();
    }

    public static void LJJLIIIJJI(boolean z) {
        String str;
        if (!r) {
            Pair[] pairArr = new Pair[1];
            if (z) {
                str = "homepage_bottom";
            } else {
                str = "homepage_hot_top";
            }
            pairArr[0] = TuplesKt.to("entrance_type", str);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_square_entrance_show", (Map<String, String>) MapsKt__MapsKt.mutableMapOf(pairArr), "com.ss.android.ugc.aweme.homepage.tab.business.XRecommendHomeTab", "com.ss.android.ugc.aweme.homepage.tab.business.XRecommendHomeTab", "sendEntranceShow", "(Z)V", "0");
            r = true;
        }
    }

    public final void LJJLIIIJL(final boolean z) {
        FragmentActivity fragmentActivityLJJIJLIJ = LJJIJLIJ();
        if (fragmentActivityLJJIJLIJ != null) {
            IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
            if (bottomTabAbility != null) {
                bottomTabAbility.Bs();
            }
            C782180UfV c782180UfVLIZ = C782190UfW.LIZ(fragmentActivityLJJIJLIJ);
            if (c782180UfVLIZ != null) {
                Observer observer = new Observer() { // from class: X.0Xam
                    /* JADX WARN: Removed duplicated region for block: B:51:0x00d1  */
                    /* JADX WARN: Removed duplicated region for block: B:52:0x00d3  */
                    /* JADX WARN: Removed duplicated region for block: B:59:0x00e6  */
                    /* JADX WARN: Removed duplicated region for block: B:60:0x00e8  */
                    @Override // androidx.lifecycle.Observer
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void onChanged(java.lang.Object r10) {
                        /*
                            r9 = this;
                            java.lang.Integer r10 = (java.lang.Integer) r10
                            com.ss.android.ugc.aweme.c2recommend.experiment.C2RecommendPreRenderAb r0 = com.ss.android.ugc.aweme.c2recommend.experiment.C2RecommendPreRenderAb.LIZ
                            r0.getClass()
                            boolean r0 = com.ss.android.ugc.aweme.c2recommend.experiment.C2RecommendPreRenderAb.LIZ()
                            if (r0 == 0) goto L33
                            r3 = 0
                            r5 = 1
                            if (r10 == 0) goto Lf4
                            int r0 = r10.intValue()
                            if (r0 == r5) goto L1e
                            int r1 = r10.intValue()
                            r0 = 2
                            if (r1 != r0) goto Lf4
                        L1e:
                            boolean r0 = X.C1517805q9.LIZ()
                            if (r0 == 0) goto L34
                            boolean r0 = com.ss.android.ugc.aweme.c2recommend.experiment.C2FeedSwitchPreviewEntry.LIZIZ()
                            if (r0 == 0) goto L34
                            com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility r0 = com.ss.android.ugc.aweme.ability.EzHomePage.getBottomTabAbility()
                            if (r0 == 0) goto L33
                            r0.xZ0(r3)
                        L33:
                            return
                        L34:
                            boolean r0 = r1
                            if (r0 == 0) goto Lea
                            com.ss.android.ugc.aweme.api.IC2PreviewSettingService r0 = com.ss.android.ugc.aweme.setting.services.C2PreviewSettingImpl.LJ()
                            boolean r0 = r0.isOpen()
                            if (r0 != 0) goto L4c
                            com.ss.android.ugc.aweme.api.IC2PreviewSettingService r0 = com.ss.android.ugc.aweme.setting.services.C2PreviewSettingImpl.LJ()
                            boolean r0 = r0.LIZ()
                            if (r0 == 0) goto L33
                        L4c:
                            X.1BJV r0 = X.C1BJV.LIZ
                            r0.getClass()
                            com.ss.android.ugc.aweme.ability.EzHomePage r0 = com.ss.android.ugc.aweme.ability.EzHomePage.INSTANCE
                            androidx.lifecycle.LifecycleOwner r2 = r0.getMainActivityLifecycleOwner()
                            if (r2 == 0) goto Le8
                            X.0Up6 r1 = X.C788130Up6.LIZ
                            java.lang.Class<X.0Xan> r0 = X.InterfaceC855700Xan.class
                            r1.getClass()
                            com.ss.android.ugc.aweme.ability.interf.IAbility r0 = X.C788130Up6.LJFF(r0, r2)
                            X.0Xan r0 = (X.InterfaceC855700Xan) r0
                            if (r0 == 0) goto Le8
                            java.util.Map r8 = r0.xa1()
                        L6c:
                            boolean r0 = com.ss.android.ugc.aweme.c2recommend.experiment.C2HomePageLongPressExp.LIZJ()
                            java.lang.String r4 = "homepage_square"
                            if (r0 == 0) goto Le6
                            if (r8 == 0) goto Lc7
                            java.util.Set r0 = r8.keySet()
                            if (r0 == 0) goto Le6
                            boolean r0 = r0.contains(r4)
                            if (r0 != r5) goto Le6
                            com.ss.android.ugc.aweme.api.IC2PreviewSettingService r0 = com.ss.android.ugc.aweme.setting.services.C2PreviewSettingImpl.LJ()
                            java.lang.String r0 = r0.getSetting()
                            boolean r0 = X.C855670Xak.LIZ(r0)
                            if (r0 == 0) goto Le6
                            X.0Xaq r7 = X.C855730Xaq.LIZJ
                            java.util.Locale r6 = java.util.Locale.ROOT
                            java.lang.String r0 = "NORMAL"
                            java.lang.String r1 = r0.toLowerCase(r6)
                            java.lang.String r2 = "toLowerCase(...)"
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
                            java.lang.String r0 = "key_c2_hometab_show_with_icon"
                            java.lang.String r1 = r7.LIZIZ(r0, r1)
                            java.lang.String r0 = "STRENGTHEN"
                            java.lang.String r0 = r0.toLowerCase(r6)
                            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r2)
                            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                            if (r0 == 0) goto Le6
                            r2 = 1
                        Lb5:
                            if (r8 == 0) goto Ld1
                            java.util.Set r1 = r8.keySet()
                            if (r1 == 0) goto Ld1
                            java.lang.String r0 = "homepage_hot"
                            boolean r0 = r1.contains(r0)
                            if (r0 != r5) goto Ld1
                            if (r2 != 0) goto L33
                        Lc7:
                            com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility r0 = com.ss.android.ugc.aweme.ability.EzHomePage.getBottomTabAbility()
                            if (r0 == 0) goto L33
                            r0.QO0(r3)
                            return
                        Ld1:
                            if (r2 == 0) goto Lc7
                            com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility r0 = com.ss.android.ugc.aweme.ability.EzHomePage.getTopTabAbility()
                            if (r0 == 0) goto Le4
                            java.lang.String r0 = r0.currentShowTab(r5)
                        Ldd:
                            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r4)
                            if (r0 == 0) goto Lc7
                            return
                        Le4:
                            r0 = r3
                            goto Ldd
                        Le6:
                            r2 = 0
                            goto Lb5
                        Le8:
                            r8 = r3
                            goto L6c
                        Lea:
                            com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility r0 = com.ss.android.ugc.aweme.ability.EzHomePage.getBottomTabAbility()
                            if (r0 == 0) goto L33
                            r0.QO0(r3)
                            return
                        Lf4:
                            com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility r0 = com.ss.android.ugc.aweme.ability.EzHomePage.getBottomTabAbility()
                            if (r0 == 0) goto L33
                            r0.xZ0(r3)
                            return
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C855690Xam.onChanged(java.lang.Object):void");
                    }
                };
                MutableLiveData mutableLiveData = new MutableLiveData();
                AObjectS75S0200000_19 aObjectS75S0200000_19 = new AObjectS75S0200000_19(mutableLiveData, c782180UfVLIZ, 9);
                c782180UfVLIZ.a.observe(fragmentActivityLJJIJLIJ, aObjectS75S0200000_19);
                c782180UfVLIZ.b.observe(fragmentActivityLJJIJLIJ, aObjectS75S0200000_19);
                c782180UfVLIZ.c.observe(fragmentActivityLJJIJLIJ, aObjectS75S0200000_19);
                Transformations.distinctUntilChanged(mutableLiveData).observe(fragmentActivityLJJIJLIJ, observer);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.03r1] */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.1BJt] */
    /* JADX WARN: Type inference failed for: r0v3, types: [com.ss.android.ugc.aweme.homepage.tab.business.XRecommendHomeTab$onBottomTabClickListener$1] */
    public XRecommendHomeTab(final C1BNM tabContext) {
        super(tabContext);
        Intrinsics.checkNotNullParameter(tabContext, "tabContext");
        this.d = new InterfaceC2207921BMt() { // from class: X.03r1
            public boolean LIZ = true;

            @Override // X.InterfaceC2207921BMt
            public final void LJFF(Fragment fragment) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
            }

            @Override // X.InterfaceC2207921BMt
            public final void LIZ(String tabId) {
                String strCurrentShowTab;
                C2209671BTm viewModel;
                MutableLiveData<String> mutableLiveData;
                Intrinsics.checkNotNullParameter(tabId, "tabId");
                if (this.LIZ) {
                    this.LIZ = false;
                    ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
                    if (topTabAbility != null) {
                        strCurrentShowTab = topTabAbility.currentShowTab(true);
                    } else {
                        strCurrentShowTab = null;
                    }
                    String str = XRecommendHomeTab.q;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onAfterTabSelected:");
                    sb.append(strCurrentShowTab);
                    ALog.i(str, StringBuilderCache.release(sb));
                    ITopTabAbility topTabAbility2 = EzHomePage.getTopTabAbility();
                    if (topTabAbility2 != null && (viewModel = topTabAbility2.getViewModel()) != null && (mutableLiveData = viewModel.e) != null) {
                        mutableLiveData.setValue(strCurrentShowTab);
                    }
                }
            }

            @Override // X.InterfaceC2207921BMt
            public final void LIZIZ(int i, String tabId) {
                Intrinsics.checkNotNullParameter(tabId, "tabId");
            }
        };
        this.e = new C18NZ() { // from class: X.1BJt
            @Override // X.C18NZ
            public final void LJJLL(boolean z) {
                final XRecommendHomeTab xRecommendHomeTab = this.a;
                ThreadUtils.runOnUiThread(new Runnable() { // from class: X.1BJu
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        xRecommendHomeTab.LJJLIIIJILLIZJL();
                    }
                });
            }
        };
        this.f = new C1BK0() { // from class: com.ss.android.ugc.aweme.homepage.tab.business.XRecommendHomeTab$onBottomTabClickListener$1
            /* JADX WARN: Type inference failed for: r0v58, types: [T, X.0WEq] */
            @Override // X.C1BK0
            public final boolean LIZ(String tabId) throws Throwable {
                View tabView;
                final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                View tabView2;
                Fragment fragment;
                FragmentActivity activity;
                int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
                int i;
                String strLJIIJ;
                MutableLiveData<Boolean> mutableLiveData;
                Intrinsics.checkNotNullParameter(tabId, "tabId");
                if ((((Boolean) C2RefreshOptExp.LJI.getValue()).booleanValue() || ((Boolean) C2RefreshOptExp.LJ.getValue()).booleanValue() || ((Boolean) C2RefreshOptExp.LJIIIIZZ.getValue()).booleanValue()) && C0XXV.LIZ.length() > 0) {
                    if (Intrinsics.areEqual(C0XXV.LIZ, "double_click_icon")) {
                        C1757960vjr c1757960vjr = FeedDoubleHomepageRefreshGuideComponent.r;
                        c1757960vjr.getClass();
                        FeedDoubleHomepageRefreshGuideComponent.f8850t.LIZIZ(c1757960vjr, C1757960vjr.LIZ[0], Boolean.TRUE);
                    } else if (Intrinsics.areEqual(C0XXV.LIZ, "press_button_icon")) {
                        C1757980vjt c1757980vjt = FeedLongPressHomepageRefreshComponent.s;
                        c1757980vjt.getClass();
                        FeedLongPressHomepageRefreshComponent.u.LIZIZ(c1757980vjt, C1757980vjt.LIZ[0], Boolean.TRUE);
                        return false;
                    }
                    return false;
                }
                C2RecommendPreRenderAb.LIZ.getClass();
                if (!C2RecommendPreRenderAb.LJ()) {
                    return false;
                }
                C782180UfV c782180UfVLIZ = C782190UfW.LIZ(this.LIZ.LJJIJLIJ());
                if ((c782180UfVLIZ != null && (mutableLiveData = c782180UfVLIZ.c) != null && Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.TRUE)) || C2FeedSwitchPreviewEntry.LIZIZ()) {
                    return false;
                }
                if (C2RecommendPreRenderAb.LIZIZ() == 2) {
                    IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
                    String str = null;
                    if (bottomTabAbility == null || (tabView2 = bottomTabAbility.getTabView("homepage_home")) == null) {
                        return false;
                    }
                    C2266561Dgp.LIZ.getClass();
                    C2266561Dgp.LIZLLL("homepage_home");
                    WeakReference<Fragment> weakReference = tabContext.LIZJ;
                    if (weakReference == null || (fragment = weakReference.get()) == null || (activity = fragment.getActivity()) == null) {
                        return false;
                    }
                    Ref.ObjectRef objectRef = new Ref.ObjectRef();
                    C2207911BMs c2207911BMsLIZ = this.LIZ.c.LIZ();
                    if (c2207911BMsLIZ != null) {
                        str = c2207911BMsLIZ.LIZ;
                    }
                    String str2 = "homepage_hot";
                    boolean zAreEqual = Intrinsics.areEqual(str, "homepage_hot");
                    if (zAreEqual) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#E6FFFFFF");
                        iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#393B44");
                    } else {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(activity, R.color.TextPrimary);
                        iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(activity, R.color.__res_0x7f06012a);
                    }
                    DuxPopover.Builder builder = new DuxPopover.Builder(activity);
                    builder.setUseDefaultView(false);
                    builder.setBgColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
                    builder.LJJIIJZLJL = true;
                    builder.setOutSideTouchable(true);
                    builder.LIZIZ = true;
                    builder.setAutoDismissDelayMillis(Long.MIN_VALUE);
                    DuxPopoverEntranceMenuView.Builder builder2 = new DuxPopoverEntranceMenuView.Builder(activity);
                    XRecommendHomeTab xRecommendHomeTab = this.LIZ;
                    if (zAreEqual) {
                        i = R.drawable.__res_0x7f082482;
                    } else {
                        i = R.drawable.__res_0x7f082483;
                    }
                    C2205031BBq c2205031BBqLIZ = C2RecommendExp.LIZ();
                    if (zAreEqual) {
                        strLJIIJ = c2205031BBqLIZ.LJIIIZ();
                    } else {
                        strLJIIJ = c2205031BBqLIZ.LJIIJ();
                    }
                    builder2.LIZIZ(strLJIIJ, Integer.valueOf(i), new ALambdaS518S0200000_46(xRecommendHomeTab, (XRecommendHomeTab) objectRef, (Ref.ObjectRef<Runnable>) 108));
                    builder2.LIZIZ("刷新", Integer.valueOf(R.drawable.__res_0x7f082481), new ALambdaS5S1310000_46(xRecommendHomeTab, (XRecommendHomeTab) activity, (FragmentActivity) tabId, (String) zAreEqual, (boolean) objectRef, (Ref.ObjectRef<Runnable>) 2));
                    builder2.LJI = zAreEqual;
                    AFLambdaS353S0000000_1 process = AFLambdaS353S0000000_1.get$arr$(302);
                    Intrinsics.checkNotNullParameter(process, "process");
                    builder2.LIZIZ = process;
                    DuxPopoverEntranceMenuView duxPopoverEntranceMenuViewLIZJ = builder2.LIZJ();
                    duxPopoverEntranceMenuViewLIZJ.setElevation(100.0f);
                    builder.setView(duxPopoverEntranceMenuViewLIZJ);
                    builder.LIZ(48);
                    final DuxPopover duxPopoverBuild = builder.build();
                    objectRef.element = new Runnable() { // from class: X.0WEq
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(duxPopoverBuild);
                        }
                    };
                    C23597096i.LIZ(duxPopoverBuild, activity, tabView2, 48, UnitUtils.dp2px(-5.0d));
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    this.LIZ.getClass();
                    if (!zAreEqual) {
                        str2 = "homepage_square";
                    }
                    eventMapBuilderNewBuilder.appendParam("enter_from", str2);
                    if (zAreEqual) {
                        Intrinsics.checkNotNull(eventMapBuilderNewBuilder);
                        C8404039z.LIZ(eventMapBuilderNewBuilder, activity);
                    }
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_tab_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.homepage.tab.business.XRecommendHomeTab", "com.ss.android.ugc.aweme.homepage.tab.business.XRecommendHomeTab$onBottomTabClickListener$1", "onInterceptBottomTabClick", "(Ljava/lang/String;)Z", "0");
                    return true;
                }
                if (((Boolean) C2SwitchDirectlyAnimExp.LIZ.getValue()).booleanValue()) {
                    IHomeBottomTabAbility bottomTabAbility2 = EzHomePage.getBottomTabAbility();
                    if (bottomTabAbility2 != null) {
                        bottomTabAbility2.gB(C836930Wlc.LIZ());
                    }
                } else {
                    IHomeBottomTabAbility bottomTabAbility3 = EzHomePage.getBottomTabAbility();
                    if (bottomTabAbility3 != null && (tabView = bottomTabAbility3.getTabView("homepage_home")) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(tabView, R.id.nf__res_0x7f0a5a76)) != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.animate().scaleX(0.5f).scaleY(0.5f).setDuration(120L).withEndAction(new Runnable() { // from class: X.03pu
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.animate().scaleX(1.0f).scaleY(1.0f).setDuration(120L).start();
                            }
                        }).start();
                    }
                }
                this.LIZ.LJJLIIJ(-1, EnterMethod.REPEAT_CLICK_BOTTOM_TAB.getMethod());
                return true;
            }
        };
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 788));
        new C1BJE(new ALambdaS877S0100000_46(this, 787));
        this.h = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 786));
        this.i = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 784));
        this.j = new C1BJE(new ALambdaS877S0100000_46(this, 785));
        new C1BJE(new ALambdaS877S0100000_46(this, 783));
    }

    @Override // X.C2207821BMj, X.C1BQV
    public final void LJJJLL(Bundle bundle) {
        IHomeBottomTabAbility bottomTabAbility;
        C2207411BKu c2207411BKu = this.c;
        C1013603r1 tabChangeListener = this.d;
        c2207411BKu.getClass();
        Intrinsics.checkNotNullParameter(tabChangeListener, "tabChangeListener");
        c2207411BKu.LIZ.LJ(tabChangeListener);
        C788130Up6.LIZ.getClass();
        C788130Up6.LJIIIIZZ(InterfaceC854610XXs.class, this);
        ComplianceServiceProvider.businessService().removePersonalRecommendStatusListener(this.e);
        C2RecommendPreRenderAb.LIZ.getClass();
        if ((C2RecommendPreRenderAb.LJ() || C2FeedSwitchPreviewEntry.LIZIZ()) && (bottomTabAbility = EzHomePage.getBottomTabAbility()) != null) {
            bottomTabAbility.xZ0(null);
        }
        super.LJJJLL(bundle);
    }

    @Override // X.C2207821BMj, X.C1BQV, X.C1BN7
    public final void LIZ(Bundle bundle) {
        int iLIZ;
        Lazy lazy = C2FeedTopRecEntryReversedExp.LIZ;
        C789102vu c789102vu = (C789102vu) lazy.getValue();
        if (c789102vu != null && c789102vu.LIZIZ()) {
            C14LF c14lf = C14LF.LIZIZ;
            if (!c14lf.LIZ()) {
                int iLIZIZ = c14lf.LIZIZ();
                C789102vu c789102vu2 = (C789102vu) lazy.getValue();
                if (c789102vu2 != null) {
                    iLIZ = c789102vu2.LIZ();
                } else {
                    iLIZ = 1;
                }
                if (iLIZIZ >= iLIZ && bundle == null) {
                    c14lf.LIZLLL();
                    c14lf.LJ();
                }
            }
        }
        C788130Up6 c788130Up6 = C788130Up6.LIZ;
        Object obj = this.a.LIZIZ;
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        c788130Up6.getClass();
        C788130Up6.LIZ(InterfaceC854610XXs.class, this, (LifecycleOwner) obj);
        C2207411BKu c2207411BKu = this.c;
        C1013603r1 tabChangeListener = this.d;
        c2207411BKu.getClass();
        Intrinsics.checkNotNullParameter(tabChangeListener, "tabChangeListener");
        c2207411BKu.LIZ.LJFF(tabChangeListener);
        ComplianceServiceProvider.businessService().addPersonalRecommendStatusListener(this.e);
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility != null) {
            bottomTabAbility.DW(tabId(), this.f);
        }
        C2RecommendPreRenderAb.LIZ.getClass();
        if (C2RecommendPreRenderAb.LJI()) {
            LJJLIIIJJI(false);
        }
        if (C2FeedSwitchPreviewEntry.LIZIZ()) {
            if (C2PreviewSettingImpl.LJ().isOpen()) {
                ThreadUtils.runOnUiThread(new Runnable() { // from class: X.1BJq
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        XRecommendHomeTab.o.getClass();
                        if (!XRecommendHomeTab.s) {
                            boolean zLIZ = C2BottomTabEntranceShowStatusStore.LIZ();
                            Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("entrance_type", "home_view"));
                            if (zLIZ) {
                                mapMutableMapOf.put("entrance_to_status", "strengthen");
                            }
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_square_entrance_show", (Map<String, String>) mapMutableMapOf, "com.ss.android.ugc.aweme.homepage.tab.business.XRecommendHomeTab", "com.ss.android.ugc.aweme.homepage.tab.business.XRecommendHomeTab$sendHomeViewShow$1", "run", "()V", "0");
                            XRecommendHomeTab.s = true;
                        }
                    }
                });
            }
            if (C2HomePageLongPressExp.LIZJ() && Intrinsics.areEqual(C2PreviewSettingImpl.LJ().getSetting(), "direct_switch_c2") && !s) {
                boolean zLIZ = C2BottomTabEntranceShowStatusStore.LIZ();
                Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("entrance_type", "bottom_homepage_tab"));
                if (zLIZ) {
                    mapMutableMapOf.put("entrance_to_status", "strengthen");
                }
                TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_square_entrance_show", (Map<String, String>) mapMutableMapOf, "com.ss.android.ugc.aweme.homepage.tab.business.XRecommendHomeTab", "com.ss.android.ugc.aweme.homepage.tab.business.XRecommendHomeTab", "sendDirectBottomEntranceShow", "()V", "0");
                s = true;
            }
            LJJLIIIJL(true);
            return;
        }
        if (!C2RecommendPreRenderAb.LJ()) {
            return;
        }
        LJJLIIIJJI(true);
        LJJLIIIJL(false);
    }

    @Override // X.C1BQV, X.C1BN7
    public final void LJJIIJZLJL(C2207191BJy c2207191BJy) {
        String str;
        int x;
        super.LJJIIJZLJL(c2207191BJy);
        C2RecommendPreRenderAb.LIZ.getClass();
        if (C2RecommendPreRenderAb.LJI()) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            C2207911BMs c2207911BMsLIZ = this.c.LIZ();
            if (c2207911BMsLIZ != null) {
                str = c2207911BMsLIZ.LIZ;
            } else {
                str = null;
            }
            eventMapBuilderNewBuilder.appendParam("enter_from", str);
            eventMapBuilderNewBuilder.appendParam("time_cost", System.currentTimeMillis() - this.n);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("rec_tab_click_time", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.homepage.tab.business.XRecommendHomeTab", "com.ss.android.ugc.aweme.homepage.tab.business.XRecommendHomeTab", "onTabClick", "(Lcom/ss/android/ugc/aweme/api/tab/TabCommonModel$TabClickParams;)V", "0");
            MotionEvent motionEvent = c2207191BJy.LIZ;
            if (motionEvent != null && c2207191BJy.LIZIZ != 0) {
                x = ((int) ((motionEvent.getX() / c2207191BJy.LIZIZ) / 0.25f)) + 1;
            } else {
                x = -1;
            }
            if (((Boolean) C2RecommendEntryAnimationExp.LIZ.getValue()).booleanValue()) {
                float f = 1.0f;
                if (!this.l && !this.k) {
                    InterpolatorC1218690hi4 interpolatorC1218690hi4 = new InterpolatorC1218690hi4(0.65f, 0.0f, 0.35f, 1.0f);
                    ScaleAnimation scaleAnimation = new ScaleAnimation(1.0f, 0.85f, 1.0f, 0.85f, 1, 0.5f, 1, 1.0f);
                    scaleAnimation.setDuration(80L);
                    scaleAnimation.setInterpolator(interpolatorC1218690hi4);
                    f = 1.0f;
                    ScaleAnimation scaleAnimation2 = new ScaleAnimation(1.0f, 1.0f, 1.0f, 1.0f, 1, 0.5f, 1, 1.0f);
                    scaleAnimation2.setDuration(40L);
                    scaleAnimation2.setStartOffset(80L);
                    AnimationSet animationSet = new AnimationSet(false);
                    animationSet.addAnimation(scaleAnimation);
                    animationSet.addAnimation(scaleAnimation2);
                    animationSet.setAnimationListener(new Animation.AnimationListener() { // from class: X.1BJv
                        @Override // android.view.animation.Animation.AnimationListener
                        public final void onAnimationRepeat(Animation animation) {
                        }

                        @Override // android.view.animation.Animation.AnimationListener
                        public final void onAnimationEnd(Animation animation) {
                            this.a.k = false;
                        }

                        @Override // android.view.animation.Animation.AnimationListener
                        public final void onAnimationStart(Animation animation) {
                            this.a.k = true;
                        }
                    });
                    ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
                    if (topTabAbility != null) {
                        topTabAbility.playViewAnimation(tabId(), 1, animationSet);
                    }
                }
                if (!this.l && !this.k) {
                    InterpolatorC1218690hi4 interpolatorC1218690hi42 = new InterpolatorC1218690hi4(0.65f, 0.0f, 0.35f, f);
                    ScaleAnimation scaleAnimation3 = new ScaleAnimation(f, 0.85f, f, 0.85f, 1, 0.5f, 1, 0.0f);
                    scaleAnimation3.setDuration(80L);
                    scaleAnimation3.setInterpolator(interpolatorC1218690hi42);
                    ScaleAnimation scaleAnimation4 = new ScaleAnimation(f, f, f, f, 1, 0.5f, 1, 0.0f);
                    scaleAnimation4.setDuration(40L);
                    scaleAnimation4.setStartOffset(80L);
                    AnimationSet animationSet2 = new AnimationSet(false);
                    animationSet2.addAnimation(scaleAnimation3);
                    animationSet2.addAnimation(scaleAnimation4);
                    animationSet2.setAnimationListener(new Animation.AnimationListener() { // from class: X.1BJw
                        @Override // android.view.animation.Animation.AnimationListener
                        public final void onAnimationRepeat(Animation animation) {
                        }

                        @Override // android.view.animation.Animation.AnimationListener
                        public final void onAnimationEnd(Animation animation) {
                            this.a.l = false;
                        }

                        @Override // android.view.animation.Animation.AnimationListener
                        public final void onAnimationStart(Animation animation) {
                            this.a.l = true;
                        }
                    });
                    ITopTabAbility topTabAbility2 = EzHomePage.getTopTabAbility();
                    if (topTabAbility2 != null) {
                        topTabAbility2.playViewAnimation(tabId(), 2, animationSet2);
                    }
                }
            }
            LJJLIIJ(x, EnterMethod.REPEAT_CLICK_TOP_TAB.getMethod());
            if (SurfaceSnapShotAB.LIZIZ() && !SnapShotPlayer.LIZJ) {
                SnapShotManager.LIZ().LIZ(SnapShotGestureController.QuitAction.SNAPSHOT_NOT_PLAY);
            }
        }
    }

    @Override // X.C2207821BMj, X.C1BQV, X.C1BN7
    public final void LJIILIIL(String exitType, Map params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(exitType, "exitType");
        super.LJIILIIL(exitType, params);
    }

    @Override // X.C2207821BMj, X.C1BQV, X.C1BN7
    public final void LIZLLL(String enterType, Map params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(enterType, "enterType");
        Object obj = this.a.LIZIZ;
        if (obj instanceof LifecycleOwner) {
            C788130Up6 c788130Up6 = C788130Up6.LIZ;
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
            c788130Up6.getClass();
            InterfaceC1676770tcu interfaceC1676770tcu = (InterfaceC1676770tcu) C788130Up6.LJFF(InterfaceC1676770tcu.class, (LifecycleOwner) obj);
            if (interfaceC1676770tcu != null) {
                interfaceC1676770tcu.Px();
                if (!TypeIntrinsics.isMutableMap(params)) {
                    params = MapsKt__MapsKt.toMutableMap(params);
                }
                params.put("is_top_tab_landing", "true");
            }
        }
        super.LIZLLL(enterType, params);
    }

    @Override // X.C2207821BMj, X.C1BQV, X.C1BN7
    public final void LJI(Bundle bundle, String enterType) {
        Intrinsics.checkNotNullParameter(enterType, "enterType");
        Object obj = this.a.LIZIZ;
        if (obj instanceof LifecycleOwner) {
            C788130Up6 c788130Up6 = C788130Up6.LIZ;
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
            c788130Up6.getClass();
            InterfaceC1676770tcu interfaceC1676770tcu = (InterfaceC1676770tcu) C788130Up6.LJFF(InterfaceC1676770tcu.class, (LifecycleOwner) obj);
            if (interfaceC1676770tcu != null) {
                interfaceC1676770tcu.Px();
                if (bundle != null) {
                    bundle.putBoolean("is_top_tab_landing", true);
                }
            }
        }
        super.LJI(bundle, enterType);
    }

    @Override // X.C2207821BMj, X.C1BQV, X.C1BN7
    public final void LLLILZLLLI(String refreshType, Map params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(refreshType, "refreshType");
        if (C0XXV.LIZ.length() > 0) {
            ((HashMap) params).put("refresh_method", C0XXV.LIZ);
            C0XXV.LIZ = "";
        }
        super.LLLILZLLLI(refreshType, params);
    }

    /* JADX WARN: Type inference failed for: r0v58, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v10, types: [T, java.lang.Object] */
    public final void LJJLIIJ(int i, String str) {
        Aweme currentItem;
        Aweme currentItem2;
        Aweme currentItem3;
        Boolean boolValueOf;
        Object currentItem4 = null;
        if (C2RecommendFeedNewEntryExp.LJI()) {
            InterfaceC1682730tmW interfaceC1682730tmW = (InterfaceC1682730tmW) this.g.getValue();
            if (interfaceC1682730tmW != null) {
                currentItem3 = interfaceC1682730tmW.getCurrentItem();
            } else {
                currentItem3 = null;
            }
            if (C1BCM.LIZIZ(currentItem3)) {
                C1BJE c1bje = this.j;
                KProperty<Object>[] kPropertyArr = p;
                KProperty<Object> property = kPropertyArr[1];
                c1bje.getClass();
                Intrinsics.checkNotNullParameter(property, "property");
                Function0<? extends T> function0 = c1bje.LIZ;
                Intrinsics.checkNotNull(function0);
                ?? Invoke = function0.invoke();
                c1bje.LIZIZ = Invoke;
                C1BJW c1bjw = (C1BJW) Invoke;
                if (c1bjw != null) {
                    boolValueOf = Boolean.valueOf(c1bjw.No());
                } else {
                    boolValueOf = null;
                }
                if (C098S.LIZIZ(boolValueOf)) {
                    Ensure.ensureNotReachHere("switchToC2 in animator");
                    return;
                }
                C2207911BMs c2207911BMsLIZ = this.c.LIZ();
                if (c2207911BMsLIZ != null) {
                    currentItem4 = c2207911BMsLIZ.LIZ;
                }
                if (Intrinsics.areEqual(currentItem4, "homepage_hot")) {
                    C2VariableStore.INSTANCE.getClass();
                    C2VariableStore.LJIIIZ("homepage_hot").LJII = System.currentTimeMillis();
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("preload_viewpager", this.c.LIZ.getViewPager());
                    linkedHashMap.put("preload_page", "homepage_square");
                    Context context = this.a.LIZIZ;
                    if (context != null) {
                        linkedHashMap.put("preload_context", context);
                    }
                    C2206801BIl.LIZ(linkedHashMap);
                    C2TabChangeHelper.LIZLLL(false, (C2AcViewModel) this.i.getValue(), (InterfaceC1665400tKZ) this.g.getValue(), new ALambdaS31S1101000_46(this, str, i, 2));
                    return;
                }
                C1BJE c1bje2 = this.j;
                KProperty<Object> property2 = kPropertyArr[1];
                c1bje2.getClass();
                Intrinsics.checkNotNullParameter(property2, "property");
                Function0<? extends T> function02 = c1bje2.LIZ;
                Intrinsics.checkNotNull(function02);
                ?? Invoke2 = function02.invoke();
                c1bje2.LIZIZ = Invoke2;
                C1BJW c1bjw2 = (C1BJW) Invoke2;
                if (c1bjw2 != null) {
                    c1bjw2.BA(new ALambdaS42S1101000_46(this, str, i, 5));
                    return;
                } else {
                    LJJLIIIJLJLI(i, str, true, true);
                    return;
                }
            }
        }
        if (C2RecFloatPlayerExp.LIZIZ() && C2RecommendFeedNewEntryExp.LJII()) {
            C2207911BMs c2207911BMsLIZ2 = this.c.LIZ();
            if (c2207911BMsLIZ2 != null) {
                currentItem4 = c2207911BMsLIZ2.LIZ;
            }
            if (Intrinsics.areEqual(currentItem4, "homepage_hot")) {
                C2OtherEntranceViewModel c2OtherEntranceViewModelLJJLIIIJ = LJJLIIIJ();
                if (c2OtherEntranceViewModelLJJLIIIJ != null) {
                    c2OtherEntranceViewModelLJJLIIIJ.xl1(LJJIJLIJ(), str, "homepage_hot", new ALambdaS42S1101000_46(this, str, i, 6), null);
                    return;
                } else {
                    LJJLIIIJLJLI(i, str, true, true);
                    return;
                }
            }
            C2OtherEntranceViewModel c2OtherEntranceViewModelLJJLIIIJ2 = LJJLIIIJ();
            if (c2OtherEntranceViewModelLJJLIIIJ2 != null) {
                C2OtherEntranceViewModel.wl1(c2OtherEntranceViewModelLJJLIIIJ2, LJJIJLIJ(), str, "homepage_square", null, false, false, new ALambdaS42S1101000_46(this, str, i, 7), 56);
                return;
            } else {
                LJJLIIIJLJLI(i, str, true, true);
                return;
            }
        }
        if (C2PinchEntranceConfigExp.LIZIZ() && C2RecommendFeedNewEntryExp.LJII()) {
            C2207911BMs c2207911BMsLIZ3 = this.c.LIZ();
            if (c2207911BMsLIZ3 != null) {
                currentItem4 = c2207911BMsLIZ3.LIZ;
            }
            if (Intrinsics.areEqual(currentItem4, "homepage_hot")) {
                C2OtherEntranceViewModel c2OtherEntranceViewModelLJJLIIIJ3 = LJJLIIIJ();
                if (c2OtherEntranceViewModelLJJLIIIJ3 != null) {
                    c2OtherEntranceViewModelLJJLIIIJ3.ul1(LJJIJLIJ(), str, "homepage_hot", new ALambdaS42S1101000_46(this, str, i, 8), null);
                    return;
                } else {
                    LJJLIIIJLJLI(i, str, true, true);
                    return;
                }
            }
            C2OtherEntranceViewModel c2OtherEntranceViewModelLJJLIIIJ4 = LJJLIIIJ();
            if (c2OtherEntranceViewModelLJJLIIIJ4 != null) {
                C2OtherEntranceViewModel.wl1(c2OtherEntranceViewModelLJJLIIIJ4, LJJIJLIJ(), str, "homepage_square", null, false, false, new ALambdaS42S1101000_46(this, str, i, 9), 56);
                return;
            } else {
                LJJLIIIJLJLI(i, str, true, true);
                return;
            }
        }
        if (C2RecommendFeedNewEntryExp.LJII()) {
            InterfaceC1682730tmW interfaceC1682730tmW2 = (InterfaceC1682730tmW) this.g.getValue();
            if (interfaceC1682730tmW2 != null) {
                currentItem = interfaceC1682730tmW2.getCurrentItem();
            } else {
                currentItem = null;
            }
            if (C1BCM.LIZIZ(currentItem)) {
                InterfaceC1682730tmW interfaceC1682730tmW3 = (InterfaceC1682730tmW) this.g.getValue();
                if (interfaceC1682730tmW3 != null) {
                    currentItem2 = interfaceC1682730tmW3.getCurrentItem();
                } else {
                    currentItem2 = null;
                }
                if (C1BCM.LIZJ(currentItem2)) {
                    C2207911BMs c2207911BMsLIZ4 = this.c.LIZ();
                    if (c2207911BMsLIZ4 != null) {
                        currentItem4 = c2207911BMsLIZ4.LIZ;
                    }
                    if (Intrinsics.areEqual(currentItem4, "homepage_hot")) {
                        if (!C2EnterAnimationExp.LIZ()) {
                            return;
                        }
                        if (!C2RecResumePlayInversionExp.LIZ()) {
                            C2OtherEntranceViewModel c2OtherEntranceViewModelLJJLIIIJ5 = LJJLIIIJ();
                            if (c2OtherEntranceViewModelLJJLIIIJ5 != null) {
                                c2OtherEntranceViewModelLJJLIIIJ5.ql1(LJJIJLIJ(), str, "homepage_hot", new ALambdaS42S1101000_46(this, str, i, 10), null);
                                return;
                            } else {
                                LJJLIIIJLJLI(i, str, true, true);
                                return;
                            }
                        }
                        C2OtherEntranceViewModel c2OtherEntranceViewModelLJJLIIIJ6 = LJJLIIIJ();
                        if (c2OtherEntranceViewModelLJJLIIIJ6 != null) {
                            c2OtherEntranceViewModelLJJLIIIJ6.sl1(LJJIJLIJ(), str, "homepage_hot", new ALambdaS42S1101000_46(this, str, i, 3), null, false);
                            return;
                        } else {
                            LJJLIIIJLJLI(i, str, true, true);
                            return;
                        }
                    }
                    C2OtherEntranceViewModel c2OtherEntranceViewModelLJJLIIIJ7 = LJJLIIIJ();
                    if (c2OtherEntranceViewModelLJJLIIIJ7 != null) {
                        C2OtherEntranceViewModel.wl1(c2OtherEntranceViewModelLJJLIIIJ7, LJJIJLIJ(), str, "homepage_square", null, false, false, new ALambdaS42S1101000_46(this, str, i, 4), 56);
                        return;
                    } else {
                        LJJLIIIJLJLI(i, str, true, true);
                        return;
                    }
                }
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("switchTabByExp, no need to switch ");
        InterfaceC1682730tmW interfaceC1682730tmW4 = (InterfaceC1682730tmW) this.g.getValue();
        if (interfaceC1682730tmW4 != null) {
            currentItem4 = interfaceC1682730tmW4.getCurrentItem();
        }
        sb.append(currentItem4);
        StringBuilderCache.release(sb);
        LJJLIIIJLJLI(i, str, true, true);
    }

    public final void LJJLIIIJLJLI(int i, String str, boolean z, boolean z2) {
        String str2;
        String str3;
        C2207911BMs c2207911BMsLIZ = this.c.LIZ();
        String str4 = null;
        if (c2207911BMsLIZ != null) {
            str2 = c2207911BMsLIZ.LIZ;
        } else {
            str2 = null;
        }
        boolean zAreEqual = Intrinsics.areEqual(str2, "homepage_hot");
        Bundle bundle = new Bundle();
        bundle.putBoolean("smoothScroll", false);
        bundle.putString("enterType", str);
        bundle.putString("parentTabId", tabId());
        if (i > 0) {
            bundle.putString("click_position", String.valueOf(i));
        }
        if (zAreEqual) {
            str3 = "homepage_hot";
        } else {
            str3 = "homepage_square";
        }
        bundle.putString("enter_from", str3);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("XRecommendHomeTab_switchTab_");
        sb.append(str);
        bundle.putString("route_cid", StringBuilderCache.release(sb));
        C2207911BMs c2207911BMsLIZ2 = this.c.LIZ();
        if (c2207911BMsLIZ2 != null) {
            str4 = c2207911BMsLIZ2.LIZ;
        }
        if (!Intrinsics.areEqual(str4, "homepage_hot") && str4 != null) {
            if (Intrinsics.areEqual(str4, "homepage_square")) {
                this.c.LIZIZ().LJI(bundle, "homepage_hot");
                return;
            }
            return;
        }
        if (z) {
            C2VariableStore.INSTANCE.getClass();
            C2VariableStore.LJIIIZ("homepage_hot").LJII = System.currentTimeMillis();
        }
        if (z2) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("preload_viewpager", this.c.LIZ.getViewPager());
            linkedHashMap.put("preload_page", "homepage_square");
            Context context = this.a.LIZIZ;
            if (context != null) {
                linkedHashMap.put("preload_context", context);
            }
            C2206801BIl.LIZ(linkedHashMap);
        }
        DualRecommendHomeTab.k = i;
        this.c.LIZIZ().LJI(bundle, "homepage_square");
    }
}
