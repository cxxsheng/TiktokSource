package com.ss.android.ugc.aweme.homepage.bubble.ability;

import X.AbstractC1022140cb3;
import X.AbstractC1022410cbU;
import X.AbstractC21647719h2;
import X.C0LNW;
import X.C0XYV;
import X.C1021710caM;
import X.C1022180cb7;
import X.C112J;
import X.C112K;
import X.C11DT;
import X.C1BTA;
import X.C1BTH;
import X.C1BTI;
import X.C1BTJ;
import X.C1BTK;
import X.C1BUJ;
import X.C1BXY;
import X.C1D5G;
import X.C1FBP;
import X.C1FBW;
import X.C1FC9;
import X.C1FKJ;
import X.C20199513u2;
import X.C2210231BVq;
import X.C2254751D6w;
import X.C2266561Dgp;
import X.C2301211Evc;
import X.C319690CYi;
import X.C387201Vr;
import X.C565630M0g;
import X.C972920bJf;
import X.InterfaceC1005100c9Z;
import X.InterfaceC1352940lCb;
import X.InterfaceC1790950wb4;
import X.InterfaceC19820012Zv;
import X.InterfaceC19823112aQ;
import X.InterfaceC2266531Dgm;
import X.InterfaceC2306861FBh;
import X.InterfaceC972890bJc;
import android.content.Context;
import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.experiment.HomePageTabBubbleShowJudgeExp;
import com.ss.android.ugc.aweme.homepage.bubble.ability.HomeTabTabBubbleAbility;
import com.ss.android.ugc.aweme.homepage.bubble.ability.listener.FailType;
import com.ss.android.ugc.aweme.homepage.bubble.popview.HomePageTabTrigger;
import com.ss.android.ugc.aweme.homepage.config.HomePageLeftEntranceList;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGuideDefaultCidReport;
import com.ss.android.ugc.aweme.homepage.tab.mob.HomepageGuideComponentMobHelper;
import com.ss.android.ugc.aweme.homepage.touch.ab.HomepageBubbleEnableInterceptMobExp;
import com.ss.android.ugc.aweme.homepage.touch.ab.MsgReachAddPopViewInterceptCallbackExp;
import com.ss.android.ugc.aweme.homepage.touch.ab.MsgReachBubblePreVerifyOptimize;
import com.ss.android.ugc.aweme.main.experiment.HomeRejectDefaultBubbleComponentAB;
import com.ss.android.ugc.aweme.main.experiment.HomeRejectDefaultComponentWhiteList;
import com.ss.android.ugc.aweme.service.BootHomeStyleService;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS185S0400000_50;
import kotlin.jvm.internal.ALambdaS323S0300000_50;
import kotlin.jvm.internal.ALambdaS358S0300000_50;
import kotlin.jvm.internal.ALambdaS625S0200000_50;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.ALambdaS982S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes44.dex */
public final class HomeTabTabBubbleAbility implements C1D5G, InterfaceC972890bJc {
    public final Context a;
    public C20199513u2 b;
    public AbstractC1022410cbU c;
    public C20199513u2 d;
    public Long e;
    public final C1FBP f;
    public boolean g;
    public String h;
    public long i;
    public final int j;
    public final Lazy k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f10362m;

    @Override // X.C1D5G
    public final AbstractC1022410cbU Ux() {
        return this.c;
    }

    @Override // X.C1D5G
    public final C20199513u2 V01() {
        return this.d;
    }

    @Override // X.C1D5G
    public final Long rm() {
        return this.e;
    }

    @Override // X.C1D5G
    public final void C70() {
        this.f.LIZ = null;
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.1FBW] */
    @Override // X.C1D5G
    public final C1FBW ST() {
        return new InterfaceC19820012Zv() { // from class: X.1FBW
            @Override // X.InterfaceC19820012Zv
            public final void LIZ(C19820212Zx param) {
                AbstractC1022410cbU abstractC1022410cbU;
                String str;
                Object obj;
                Intrinsics.checkNotNullParameter(param, "param");
                if (Intrinsics.areEqual(param.LIZ.getId(), "HomePageTabBubble")) {
                    HomePageTabTrigger homePageTabTrigger = HomePageTabTrigger.LIZ;
                    homePageTabTrigger.getClass();
                    C1FBX c1fbx = (C1FBX) PopViewManager.LIZLLL(C0LNW.LIZ(homePageTabTrigger));
                    if (c1fbx != null && (abstractC1022410cbU = c1fbx.LIZ) != null && (str = abstractC1022410cbU.LIZ) != null) {
                        Map<String, ? extends Object> map = abstractC1022410cbU.LJIIL;
                        String str2 = null;
                        if (map != null) {
                            obj = map.get("bubble_source");
                        } else {
                            obj = null;
                        }
                        if (obj instanceof String) {
                            str2 = (String) obj;
                        }
                        InterfaceC2306861FBh interfaceC2306861FBh = HomepageGuideComponentMobHelper.LIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("interceptor_is_");
                        sb.append(param.LIZIZ.getId());
                        String interceptDetailReason = StringBuilderCache.release(sb);
                        if (str2 == null) {
                            str2 = "";
                        }
                        Intrinsics.checkNotNullParameter(interceptDetailReason, "interceptDetailReason");
                        HomepageGuideComponentMobHelper.LIZ.LIZJ(str, "intercept_before_popview_show", interceptDetailReason, str2);
                    }
                }
            }
        };
    }

    @Override // X.C1D5G
    public final AbstractC1022410cbU uu0() {
        return this.f.LIZ;
    }

    public final C0XYV LIZJ() {
        return (C0XYV) this.k.getValue();
    }

    @Override // X.C1D5G
    public final boolean Xn() {
        C0XYV c0xyvLIZJ = LIZJ();
        if (c0xyvLIZJ != null) {
            return c0xyvLIZJ.Yk1();
        }
        return false;
    }

    @Override // X.C1D5G
    public final boolean canShow() {
        return !PopViewManager.LJIIIZ(HomePageTabTrigger.LIZ);
    }

    @Override // X.C1D5G
    public final String yE() {
        AbstractC1022410cbU abstractC1022410cbU = this.c;
        if (abstractC1022410cbU != null) {
            return abstractC1022410cbU.LIZ;
        }
        return null;
    }

    @Override // X.C1D5G
    public final void r90() {
        if (Intrinsics.areEqual(this.h, "homepage_pad_hot")) {
            this.g = false;
            this.h = null;
            this.i = 0L;
        }
    }

    @Override // X.C1D5G
    public final void rS0(boolean z) {
        C0XYV c0xyvLIZJ = LIZJ();
        if (c0xyvLIZJ != null) {
            c0xyvLIZJ.al1(null, z);
        }
    }

    @Override // X.C1D5G
    public final void Bh1(String tabId) {
        String str;
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        AbstractC1022410cbU abstractC1022410cbU = this.c;
        if (abstractC1022410cbU != null) {
            str = abstractC1022410cbU.LIZ;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str, tabId)) {
            PopViewManager.LIZ(HomePageTabTrigger.LIZ);
        }
    }

    @Override // X.C1D5G
    public final void mg1(Observer<C1021710caM> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        C0XYV c0xyvLIZJ = LIZJ();
        if (c0xyvLIZJ != null) {
            c0xyvLIZJ.f.removeObserver(observer);
        }
    }

    public HomeTabTabBubbleAbility(FragmentActivity context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
        this.f = new C1FBP();
        this.j = 5000;
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 159));
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 370));
        this.f10362m = LazyKt__LazyJVMKt.lazy((HomeTabTabBubbleAbility$handler$2) new Function0<Handler>() { // from class: com.ss.android.ugc.aweme.homepage.bubble.ability.HomeTabTabBubbleAbility$handler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "HomeTabTabBubbleAbility$handler$2_invoke");
                return transmitHandler;
            }
        });
    }

    public static String LIZIZ(String str) {
        if (Intrinsics.areEqual(str, "homepage_hot") && C1BTA.LIZIZ.LJIIJ("homepage_hot_container", "homepage_home")) {
            return "homepage_hot_container";
        }
        if (Intrinsics.areEqual(str, "homepage_hot_container") && C1BTA.LIZIZ.LJIIJ("homepage_hot", "homepage_home")) {
            return "homepage_hot";
        }
        return str;
    }

    @Override // X.C1D5G
    public final void ai0(String businessId) {
        C20199513u2 c20199513u2V01;
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        C2266561Dgp.LIZ.getClass();
        C1D5G mPFHomeTabBubbleAbility = EzHomePage.getMPFHomeTabBubbleAbility();
        if (mPFHomeTabBubbleAbility != null) {
            c20199513u2V01 = mPFHomeTabBubbleAbility.V01();
        } else {
            c20199513u2V01 = null;
        }
        if (c20199513u2V01 instanceof C1BTI) {
            PopViewManager.LIZ(HomePageTabTrigger.LIZ);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hideBottomTabBubble by ");
        sb.append(businessId);
        ALog.i("HomeTabBubble", StringBuilderCache.release(sb));
    }

    @Override // X.C1D5G
    public final void df0(String businessId) {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        C2266561Dgp.LIZ.getClass();
        C2266561Dgp.LJFF();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hideAllBubble by ");
        sb.append(businessId);
        ALog.i("HomeTabBubble", StringBuilderCache.release(sb));
    }

    public static int LIZLLL(String str) {
        if (Intrinsics.areEqual(str, FailType.BUBBLE_COMPONENT_ID_EMPTY.getMessage())) {
            return 8;
        }
        if (!Intrinsics.areEqual(str, FailType.TAB_NOT_FIND.getMessage()) && !Intrinsics.areEqual(str, FailType.TAB_IS_HIDE.getMessage())) {
            if (!Intrinsics.areEqual(str, FailType.HAS_OTHER_POPUP_WINDOW_SHOWING.getMessage()) && !Intrinsics.areEqual(str, FailType.HAS_AWESOME_SPLASH_SHOWING.getMessage()) && !Intrinsics.areEqual(str, FailType.HAS_BUBBLE_SHOWING.getMessage()) && !Intrinsics.areEqual(str, FailType.BUBBLE_BLOCKED.getMessage()) && !Intrinsics.areEqual(str, FailType.HAS_SKYLIGHT_SHOWING.getMessage())) {
                return 999;
            }
            return 9;
        }
        return 7;
    }

    public final String LIZ(AbstractC1022410cbU abstractC1022410cbU) {
        Class<?> cls;
        Class<?> cls2;
        if (PopViewManager.LJIIIZ(HomePageTabTrigger.LIZ)) {
            return FailType.HAS_BUBBLE_SHOWING.getMessage();
        }
        if (this.g && SystemClock.elapsedRealtime() <= this.i && !Intrinsics.areEqual(abstractC1022410cbU.LJFF, this.h)) {
            C2266561Dgp c2266561Dgp = C2266561Dgp.LIZ;
            String str = abstractC1022410cbU.LJFF;
            c2266561Dgp.getClass();
            C20199513u2 c20199513u2LIZLLL = C2266561Dgp.LIZLLL(str);
            if (c20199513u2LIZLLL != null) {
                cls = c20199513u2LIZLLL.getClass();
            } else {
                cls = null;
            }
            String str2 = this.h;
            if (str2 == null) {
                str2 = "";
            }
            C20199513u2 c20199513u2LIZLLL2 = C2266561Dgp.LIZLLL(str2);
            if (c20199513u2LIZLLL2 != null) {
                cls2 = c20199513u2LIZLLL2.getClass();
            } else {
                cls2 = null;
            }
            if (Intrinsics.areEqual(cls, cls2)) {
                return FailType.BUBBLE_BLOCKED.getMessage();
            }
        }
        C2266561Dgp c2266561Dgp2 = C2266561Dgp.LIZ;
        Context context = this.a;
        String str3 = abstractC1022410cbU.LIZ;
        c2266561Dgp2.getClass();
        if (!C2266561Dgp.LJIIIZ(1, context, str3)) {
            return null;
        }
        abstractC1022410cbU.LJIJJLI = C1FC9.LIZLLL;
        C1BUJ c1buj = C1BUJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkCanShowBubble: false, tabId: ");
        sb.append(abstractC1022410cbU.LIZ);
        sb.append(", ad video is showing");
        c1buj.LIZLLL("Bubble", StringBuilderCache.release(sb));
        return FailType.HAS_AWESOME_SPLASH_SHOWING.getMessage();
    }

    @Override // X.C1D5G
    public final void A3(String tabId, InterfaceC1352940lCb listener) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(listener, "listener");
        InterfaceC2266531Dgm interfaceC2266531Dgm = (InterfaceC2266531Dgm) this.l.getValue();
        if (interfaceC2266531Dgm != null) {
            interfaceC2266531Dgm.A3(tabId, listener);
        }
    }

    @Override // X.C1D5G
    public final void PS0(LifecycleOwner owner, Observer<C1021710caM> observer) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        C0XYV c0xyvLIZJ = LIZJ();
        if (c0xyvLIZJ != null) {
            c0xyvLIZJ.f.observe(owner, observer);
        }
    }

    @Override // X.C1D5G
    public final void h6(String tabId, InterfaceC1352940lCb listener) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(listener, "listener");
        InterfaceC2266531Dgm interfaceC2266531Dgm = (InterfaceC2266531Dgm) this.l.getValue();
        if (interfaceC2266531Dgm != null) {
            interfaceC2266531Dgm.h6(tabId, listener);
        }
    }

    @Override // X.C1D5G
    public final void Cb0(final AbstractC1022410cbU baseBubble, final InterfaceC1005100c9Z interfaceC1005100c9Z) {
        String str;
        Intrinsics.checkNotNullParameter(baseBubble, "baseBubble");
        C2266561Dgp c2266561Dgp = C2266561Dgp.LIZ;
        String str2 = baseBubble.LIZ;
        c2266561Dgp.getClass();
        C20199513u2 c20199513u2LIZLLL = C2266561Dgp.LIZLLL(str2);
        if (!(c20199513u2LIZLLL instanceof C1BTK)) {
            if (c20199513u2LIZLLL instanceof C1BTI) {
                str = "bottom_tab";
            } else if (c20199513u2LIZLLL instanceof C1BTH) {
                str = "top_left";
            } else if (c20199513u2LIZLLL instanceof C1BTJ) {
                str = "top_right";
            } else {
                str = "";
            }
        } else {
            str = "top_tab";
        }
        if (str.length() > 0) {
            BootHomeStyleService.LIZ.getClass();
            BootHomeStyleService.Companion.LIZ().LJIILJJIL(new Runnable() { // from class: X.1FBK
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.LJ(baseBubble, interfaceC1005100c9Z);
                }
            }, str);
        } else {
            LJ(baseBubble, interfaceC1005100c9Z);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC972890bJc
    public final void Kn0(C1022180cb7 baseBubble, Function1 callback) {
        LifecycleOwner lifecycleOwner;
        String str;
        String strU5;
        String str2;
        Intrinsics.checkNotNullParameter(baseBubble, "baseBubble");
        Intrinsics.checkNotNullParameter(callback, "callback");
        String strLIZIZ = LIZIZ(baseBubble.LIZ);
        Intrinsics.checkNotNullParameter(strLIZIZ, "<set-?>");
        baseBubble.LIZ = strLIZIZ;
        String strLIZ = LIZ(baseBubble);
        if (strLIZ != null) {
            C2210231BVq.LIZ(callback, LIZLLL(strLIZ), null, null, strLIZ, null, 22);
            return;
        }
        List<Pair<C11DT, WeakReference<C112J>>> listLJ = PopViewManager.LJ(HomePageTabTrigger.LIZ);
        if (!(listLJ instanceof Collection) || !listLJ.isEmpty()) {
            Iterator<T> it = listLJ.iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                C112J c112j = (C112J) ((Reference) pair.getSecond()).get();
                if (c112j == null || (lifecycleOwner = c112j.LIZIZ) == null || lifecycleOwner.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.RESUMED)) {
                    if (!((C11DT) pair.getFirst()).canShowWithOtherTriggerPop()) {
                        C2210231BVq.LIZ(callback, 9, null, null, null, null, 28);
                        return;
                    }
                }
            }
        }
        C112K c112k = C112J.LIZJ;
        Context context = this.a;
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        C112J c112jLIZ = C112K.LIZ(c112k, context, (LifecycleOwner) context);
        String str3 = "";
        if (((Boolean) MsgReachBubblePreVerifyOptimize.LIZ.getValue()).booleanValue()) {
            String str4 = baseBubble.LIZ;
            if (C2254751D6w.LIZIZ.LIZIZ() && !Intrinsics.areEqual(str4, HomePageLeftEntranceList.HOMEPAGE_LEFT_AIRPLANE.getId())) {
                String[] strArr = new String[2];
                if (!TextUtils.isEmpty(baseBubble.LJFF)) {
                    str2 = baseBubble.LJFF;
                } else {
                    str2 = str4;
                }
                strArr[0] = str2;
                EzHomePage ezHomePage = EzHomePage.INSTANCE;
                C1BXY homeTabPzAbility = ezHomePage.getHomeTabPzAbility();
                if (homeTabPzAbility != null) {
                    C2266561Dgp.LIZ.getClass();
                    String strU52 = homeTabPzAbility.U5(C2266561Dgp.LIZLLL(str4));
                    if (strU52 != null) {
                        str3 = strU52;
                    }
                }
                strArr[1] = str3;
                List<String> listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) strArr);
                C1BXY homeTabPzAbility2 = ezHomePage.getHomeTabPzAbility();
                if (homeTabPzAbility2 != null) {
                    homeTabPzAbility2.Jq(str4, baseBubble.LIZIZ, listListOf, baseBubble.LJIILL, new ALambdaS185S0400000_50(this, (HomeTabTabBubbleAbility) c112jLIZ, (C112J) baseBubble, (AbstractC1022410cbU) callback, (Function1<? super C972920bJf, Unit>) 1));
                    return;
                } else {
                    ALog.i("HomeTabBubble", "verifyPopViewTaskV2, getHomeTabPzAbility = null");
                    LJIIIIZZ(c112jLIZ, baseBubble, callback);
                    return;
                }
            }
            LJIIIIZZ(c112jLIZ, baseBubble, callback);
            return;
        }
        String str5 = baseBubble.LIZ;
        Integer num = baseBubble.LJIIJJI;
        final Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = 999;
        InterfaceC1005100c9Z interfaceC1005100c9Z = new InterfaceC1005100c9Z() { // from class: X.1FBN
            @Override // X.InterfaceC1005100c9Z
            public final void LIZ() {
            }

            @Override // X.InterfaceC1005100c9Z
            public final void onDismiss() {
            }

            @Override // X.InterfaceC1005100c9Z
            public final void onShow() {
            }

            @Override // X.InterfaceC1005100c9Z
            public final void onFail(String failMessage) {
                Intrinsics.checkNotNullParameter(failMessage, "failMessage");
                Ref.IntRef intRef2 = intRef;
                this.getClass();
                intRef2.element = HomeTabTabBubbleAbility.LIZLLL(failMessage);
            }
        };
        C2266561Dgp.LIZ.getClass();
        C2301211Evc c2301211EvcLJIIIIZZ = C2266561Dgp.LJIIIIZZ(c112jLIZ, str5, baseBubble, interfaceC1005100c9Z, num);
        if (c2301211EvcLJIIIIZZ == null) {
            C2210231BVq.LIZ(callback, intRef.element, null, null, "initBubbleProperties return null", baseBubble.LJIJJLI, 6);
            return;
        }
        if (C2254751D6w.LIZIZ.LIZIZ() && !Intrinsics.areEqual(baseBubble.LIZ, HomePageLeftEntranceList.HOMEPAGE_LEFT_AIRPLANE.getId())) {
            if (!TextUtils.isEmpty(baseBubble.LJFF)) {
                str = baseBubble.LJFF;
            } else {
                str = str5;
            }
            String[] strArr2 = new String[2];
            strArr2[0] = str;
            EzHomePage ezHomePage2 = EzHomePage.INSTANCE;
            C1BXY homeTabPzAbility3 = ezHomePage2.getHomeTabPzAbility();
            if (homeTabPzAbility3 != null && (strU5 = homeTabPzAbility3.U5(c2301211EvcLJIIIIZZ.LIZIZ)) != null) {
                str3 = strU5;
            }
            strArr2[1] = str3;
            List<String> listListOf2 = CollectionsKt__CollectionsKt.listOf((Object[]) strArr2);
            C1BXY homeTabPzAbility4 = ezHomePage2.getHomeTabPzAbility();
            if (homeTabPzAbility4 != null) {
                homeTabPzAbility4.Jq(str5, baseBubble.LIZIZ, listListOf2, baseBubble.LJIILL, new ALambdaS982S0100000_46(callback, (Function1<? super C972920bJf, Unit>) 90));
                return;
            } else {
                C2210231BVq.LIZIZ(callback, 0, null, "getHomeTabPzAbility null", 2);
                return;
            }
        }
        C2210231BVq.LIZIZ(callback, 0, null, null, 4);
    }

    public final void LJ(final AbstractC1022410cbU abstractC1022410cbU, final InterfaceC1005100c9Z interfaceC1005100c9Z) {
        InterfaceC1005100c9Z interfaceC1005100c9Z2;
        String str;
        String strHo0;
        C1022180cb7 c1022180cb7;
        String[] strArrLIZ;
        String strLIZIZ = LIZIZ(abstractC1022410cbU.LIZ);
        Intrinsics.checkNotNullParameter(strLIZIZ, "<set-?>");
        abstractC1022410cbU.LIZ = strLIZIZ;
        String str2 = null;
        if (interfaceC1005100c9Z == null) {
            interfaceC1005100c9Z2 = null;
        } else {
            interfaceC1005100c9Z2 = new InterfaceC1005100c9Z(this, interfaceC1005100c9Z) { // from class: X.1FBO
                public final WeakReference<AbstractC1022410cbU> LIZ;
                public final String LIZIZ;
                public final String LIZJ;
                public final String LIZLLL;
                public final String LJ;
                public boolean LJFF;
                public final /* synthetic */ InterfaceC1005100c9Z LJII;
                public final /* synthetic */ HomeTabTabBubbleAbility LJIIIIZZ;

                @Override // X.InterfaceC1005100c9Z
                public final void LIZ() {
                    this.LJII.LIZ();
                    HomeTabTabBubbleAbility homeTabTabBubbleAbility = this.LJIIIIZZ;
                    homeTabTabBubbleAbility.c = null;
                    homeTabTabBubbleAbility.d = null;
                }

                @Override // X.InterfaceC1005100c9Z
                public final void onDismiss() {
                    String str3;
                    String str4;
                    this.LJII.onDismiss();
                    C0XYV c0xyvLIZJ = this.LJIIIIZZ.LIZJ();
                    if (c0xyvLIZJ != null) {
                        HomeTabTabBubbleAbility homeTabTabBubbleAbility = this.LJIIIIZZ;
                        AbstractC1022410cbU abstractC1022410cbU2 = homeTabTabBubbleAbility.c;
                        if (abstractC1022410cbU2 != null) {
                            str3 = abstractC1022410cbU2.LIZIZ;
                            str4 = abstractC1022410cbU2.LIZ;
                        } else {
                            str3 = null;
                            str4 = null;
                        }
                        c0xyvLIZJ.f.setValue(new C1021710caM(homeTabTabBubbleAbility.d, str3, str4, false));
                    }
                    HomeTabTabBubbleAbility homeTabTabBubbleAbility2 = this.LJIIIIZZ;
                    homeTabTabBubbleAbility2.c = null;
                    homeTabTabBubbleAbility2.d = null;
                    this.LIZ.clear();
                }

                @Override // X.InterfaceC1005100c9Z
                public final void onShow() {
                    String str3;
                    this.LJI.LJIL = Long.valueOf(System.currentTimeMillis());
                    this.LJIIIIZZ.e = Long.valueOf(SystemClock.elapsedRealtime());
                    this.LJII.onShow();
                    HomeTabTabBubbleAbility homeTabTabBubbleAbility = this.LJIIIIZZ;
                    AbstractC1022410cbU abstractC1022410cbU2 = this.LJI;
                    homeTabTabBubbleAbility.c = abstractC1022410cbU2;
                    homeTabTabBubbleAbility.f.LIZ = abstractC1022410cbU2;
                    homeTabTabBubbleAbility.d = homeTabTabBubbleAbility.b;
                    C0XYV c0xyvLIZJ = homeTabTabBubbleAbility.LIZJ();
                    if (c0xyvLIZJ != null) {
                        HomeTabTabBubbleAbility homeTabTabBubbleAbility2 = this.LJIIIIZZ;
                        AbstractC1022410cbU abstractC1022410cbU3 = homeTabTabBubbleAbility2.c;
                        String str4 = null;
                        if (abstractC1022410cbU3 != null) {
                            str3 = abstractC1022410cbU3.LIZIZ;
                            str4 = abstractC1022410cbU3.LIZ;
                        } else {
                            str3 = null;
                        }
                        c0xyvLIZJ.f.setValue(new C1021710caM(homeTabTabBubbleAbility2.b, str3, str4, true));
                    }
                }

                @Override // X.InterfaceC1005100c9Z
                public final void onFail(String failMessage) {
                    String string;
                    AbstractC1022140cb3 abstractC1022140cb3;
                    Intrinsics.checkNotNullParameter(failMessage, "failMessage");
                    if (this.LJFF) {
                        return;
                    }
                    this.LJFF = true;
                    InterfaceC2306861FBh interfaceC2306861FBh = HomepageGuideComponentMobHelper.LIZ;
                    String tabId = this.LIZIZ;
                    String bizId = this.LIZJ;
                    String componentId = this.LIZLLL;
                    String bubbleType = this.LJ;
                    AbstractC1022410cbU abstractC1022410cbU2 = this.LIZ.get();
                    if (abstractC1022410cbU2 != null && (abstractC1022140cb3 = abstractC1022410cbU2.LJIJJLI) != null) {
                        string = abstractC1022140cb3.toString();
                    } else {
                        string = null;
                    }
                    Intrinsics.checkNotNullParameter(tabId, "tabId");
                    Intrinsics.checkNotNullParameter(bizId, "bizId");
                    Intrinsics.checkNotNullParameter(bubbleType, "bubbleType");
                    Intrinsics.checkNotNullParameter(componentId, "componentId");
                    HomepageGuideComponentMobHelper.LIZ.LJI(tabId, bizId, bubbleType, componentId, failMessage, string);
                    this.LJII.onFail(failMessage);
                    this.LIZ.clear();
                    if (Intrinsics.areEqual(failMessage, FailType.HAS_BUBBLE_SHOWING.getMessage())) {
                        return;
                    }
                    HomeTabTabBubbleAbility homeTabTabBubbleAbility = this.LJIIIIZZ;
                    homeTabTabBubbleAbility.c = null;
                    homeTabTabBubbleAbility.d = null;
                }

                {
                    Object objCreateFailure;
                    this.LJII = interfaceC1005100c9Z;
                    this.LJIIIIZZ = this;
                    this.LIZ = new WeakReference<>(this.LJI);
                    this.LIZIZ = this.LJI.LIZ;
                    this.LIZJ = this.LJI.LJFF;
                    this.LIZLLL = this.LJI.LIZIZ;
                    try {
                        InterfaceC2306861FBh interfaceC2306861FBh = HomepageGuideComponentMobHelper.LIZ;
                        objCreateFailure = HomepageGuideComponentMobHelper.LIZ(this.LJI);
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ho.bub.abi.HomeTabTabBubbleAbility$getWrapperBubbleListener$1", "<i", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    String str3 = (String) (Result.m1872isFailureimpl(objCreateFailure) ? null : objCreateFailure);
                    this.LJ = str3 == null ? "" : str3;
                }
            };
        }
        String strLIZ = LIZ(abstractC1022410cbU);
        if (strLIZ != null) {
            if (interfaceC1005100c9Z2 != null) {
                interfaceC1005100c9Z2.onFail(strLIZ);
                return;
            }
            return;
        }
        if (abstractC1022410cbU.LJ) {
            this.g = true;
            this.h = abstractC1022410cbU.LJFF;
            this.i = SystemClock.elapsedRealtime() + this.j;
        }
        if (TextUtils.isEmpty(abstractC1022410cbU.LIZIZ)) {
            if (HomeGuideDefaultCidReport.LIZ()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("HomeTabBubble-showBubble-");
                sb.append(abstractC1022410cbU.LJFF);
                Ensure.ensureNotReachHereWithLogType("PizzaException", new RuntimeException(StringBuilderCache.release(sb)), "TabBubbleGuide#DefaultCid");
            }
            Lazy lazy = HomeRejectDefaultBubbleComponentAB.LIZ;
            String tabId = abstractC1022410cbU.LIZ;
            Intrinsics.checkNotNullParameter(tabId, "tabId");
            if (((Boolean) HomeRejectDefaultBubbleComponentAB.LIZ.getValue()).booleanValue()) {
                Lazy lazy2 = HomeRejectDefaultComponentWhiteList.LIZ;
                C387201Vr c387201Vr = (C387201Vr) HomeRejectDefaultComponentWhiteList.LIZ.getValue();
                if (c387201Vr == null || (strArrLIZ = c387201Vr.LIZ()) == null || !ArraysKt___ArraysKt.contains(strArrLIZ, tabId)) {
                    C1BUJ c1buj = C1BUJ.LIZIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("HomeTabTabBubbleAbility BubbleListener onFail:");
                    FailType failType = FailType.BUBBLE_COMPONENT_ID_EMPTY;
                    sb2.append(failType.getMessage());
                    sb2.append(". \ttabId:");
                    sb2.append(abstractC1022410cbU.LIZ);
                    sb2.append("\tbizId:");
                    sb2.append(abstractC1022410cbU.LJFF);
                    c1buj.LIZLLL("Bubble", StringBuilderCache.release(sb2));
                    if (interfaceC1005100c9Z2 != null) {
                        interfaceC1005100c9Z2.onFail(failType.getMessage());
                    }
                    InterfaceC2306861FBh interfaceC2306861FBh = HomepageGuideComponentMobHelper.LIZ;
                    String str3 = abstractC1022410cbU.LIZ;
                    String str4 = abstractC1022410cbU.LJFF;
                    if ((abstractC1022410cbU instanceof C1022180cb7) && (c1022180cb7 = (C1022180cb7) abstractC1022410cbU) != null) {
                        str2 = c1022180cb7.LJJ;
                    }
                    HomepageGuideComponentMobHelper.LJIIIIZZ(2, str3, str4, str2);
                    return;
                }
            }
        }
        if (C2254751D6w.LIZIZ.LIZIZ() && HomePageTabBubbleShowJudgeExp.LIZ(abstractC1022410cbU.LIZ)) {
            ALambdaS358S0300000_50 aLambdaS358S0300000_50 = new ALambdaS358S0300000_50(abstractC1022410cbU, this, interfaceC1005100c9Z2, 2);
            String str5 = abstractC1022410cbU.LIZ;
            if (!TextUtils.isEmpty(abstractC1022410cbU.LJFF)) {
                str = abstractC1022410cbU.LJFF;
            } else {
                str = str5;
            }
            String str6 = "";
            if (TextUtils.isEmpty(abstractC1022410cbU.LIZIZ)) {
                C1BXY homeTabPzAbility = EzHomePage.INSTANCE.getHomeTabPzAbility();
                if (homeTabPzAbility == null || (strHo0 = homeTabPzAbility.Ho0(2, str)) == null) {
                    strHo0 = "";
                }
                abstractC1022410cbU.LIZIZ = strHo0;
            }
            String[] strArr = new String[2];
            strArr[0] = str;
            EzHomePage ezHomePage = EzHomePage.INSTANCE;
            C1BXY homeTabPzAbility2 = ezHomePage.getHomeTabPzAbility();
            if (homeTabPzAbility2 != null) {
                C2266561Dgp.LIZ.getClass();
                String strU5 = homeTabPzAbility2.U5(C2266561Dgp.LIZLLL(str5));
                if (strU5 != null) {
                    str6 = strU5;
                }
            }
            strArr[1] = str6;
            List<String> listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) strArr);
            C1BXY homeTabPzAbility3 = ezHomePage.getHomeTabPzAbility();
            if (homeTabPzAbility3 != null) {
                homeTabPzAbility3.sp0(str5, abstractC1022410cbU.LIZIZ, listListOf, abstractC1022410cbU.LJIILL, new ALambdaS625S0200000_50((Function2) aLambdaS358S0300000_50, (Function2<? super Boolean, ? super InterfaceC1790950wb4, Unit>) abstractC1022410cbU, (AbstractC1022410cbU) 2));
                return;
            }
            return;
        }
        LJI(abstractC1022410cbU, interfaceC1005100c9Z2, null);
    }

    public final void LJIIIIZZ(C112J c112j, AbstractC1022410cbU abstractC1022410cbU, Function1<? super C972920bJf, Unit> function1) {
        final Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = 999;
        InterfaceC1005100c9Z interfaceC1005100c9Z = new InterfaceC1005100c9Z() { // from class: X.1FBM
            @Override // X.InterfaceC1005100c9Z
            public final void LIZ() {
            }

            @Override // X.InterfaceC1005100c9Z
            public final void onDismiss() {
            }

            @Override // X.InterfaceC1005100c9Z
            public final void onShow() {
            }

            @Override // X.InterfaceC1005100c9Z
            public final void onFail(String failMessage) {
                Intrinsics.checkNotNullParameter(failMessage, "failMessage");
                Ref.IntRef intRef2 = intRef;
                this.getClass();
                intRef2.element = HomeTabTabBubbleAbility.LIZLLL(failMessage);
            }
        };
        C2266561Dgp c2266561Dgp = C2266561Dgp.LIZ;
        String str = abstractC1022410cbU.LIZ;
        Integer num = abstractC1022410cbU.LJIIJJI;
        c2266561Dgp.getClass();
        if (C2266561Dgp.LJIIIIZZ(c112j, str, abstractC1022410cbU, interfaceC1005100c9Z, num) == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("verifyBubbleForTabStatus, tab verify failed, result: ");
            sb.append(intRef.element);
            ALog.i("HomeTabBubble", StringBuilderCache.release(sb));
            C2210231BVq.LIZ(function1, intRef.element, null, null, "initBubbleProperties return null", abstractC1022410cbU.LJIJJLI, 6);
            return;
        }
        ALog.i("HomeTabBubble", "verifyBubbleForTabStatus, tab verify success");
        C2210231BVq.LIZIZ(function1, 0, null, null, 4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJI(AbstractC1022410cbU abstractC1022410cbU, final InterfaceC1005100c9Z interfaceC1005100c9Z, InterfaceC1790950wb4 interfaceC1790950wb4) {
        Object objCreateFailure;
        Pair pair;
        AbstractC21647719h2 abstractC21647719h2LIZ;
        FragmentActivity fragmentActivity;
        Set<String> setLIZLLL;
        String tabId = abstractC1022410cbU.LIZ;
        Lazy lazy = HomePageTabBubbleShowJudgeExp.LIZ;
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        C319690CYi c319690CYi = (C319690CYi) HomePageTabBubbleShowJudgeExp.LIZ.getValue();
        if (c319690CYi != null && c319690CYi.LIZIZ() && (c319690CYi.LIZ() || ((setLIZLLL = c319690CYi.LIZLLL()) != null && setLIZLLL.contains(tabId)))) {
            Context context = this.a;
            String str = abstractC1022410cbU.LIZ;
            String str2 = null;
            try {
                if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null) {
                    AbstractC21647719h2.w.getClass();
                    abstractC21647719h2LIZ = C565630M0g.LIZ(fragmentActivity);
                } else {
                    abstractC21647719h2LIZ = null;
                }
                objCreateFailure = C1FKJ.LIZ(str, abstractC21647719h2LIZ, context);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ho.bub.abi.HomeTabTabBubbleAbility", "canShowByAppEnvironment", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                EnsureManager.ensureNotReachHere(thM1869exceptionOrNullimpl);
                C1BUJ c1buj = C1BUJ.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("HomeTabBubble canShowByAppEnvironment error by params empty. ");
                sb.append(thM1869exceptionOrNullimpl.getMessage());
                c1buj.LIZ("Bubble", StringBuilderCache.release(sb));
                pair = new Pair(Boolean.TRUE, null);
            } else if (Result.m1873isSuccessimpl(objCreateFailure)) {
                Pair pair2 = (Pair) objCreateFailure;
                boolean zBooleanValue = ((Boolean) pair2.getFirst()).booleanValue();
                AbstractC1022140cb3 abstractC1022140cb3 = (AbstractC1022140cb3) pair2.getSecond();
                abstractC1022410cbU.LJIJJLI = abstractC1022140cb3;
                Boolean boolValueOf = Boolean.valueOf(zBooleanValue);
                if (abstractC1022140cb3 != null) {
                    str2 = abstractC1022140cb3.LIZ;
                }
                pair = new Pair(boolValueOf, str2);
            } else {
                pair = new Pair(Boolean.TRUE, null);
            }
            boolean zBooleanValue2 = ((Boolean) pair.getFirst()).booleanValue();
            String message = (String) pair.getSecond();
            if (!zBooleanValue2) {
                if (interfaceC1005100c9Z != null) {
                    if (message == null) {
                        message = FailType.TAB_IS_HIDE.getMessage();
                    }
                    interfaceC1005100c9Z.onFail(message);
                    return;
                }
                return;
            }
        }
        Object obj = this.a;
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
        HomePageTabTrigger homePageTabTrigger = HomePageTabTrigger.LIZ;
        homePageTabTrigger.getClass();
        PopViewManager.LJIIIIZZ((LifecycleOwner) obj, new String[]{C0LNW.LIZ(homePageTabTrigger)}, new ALambdaS323S0300000_50(abstractC1022410cbU, interfaceC1005100c9Z, interfaceC1790950wb4, 9));
        C2266561Dgp c2266561Dgp = C2266561Dgp.LIZ;
        String str3 = abstractC1022410cbU.LIZ;
        c2266561Dgp.getClass();
        this.b = C2266561Dgp.LIZLLL(str3);
        C112K c112k = C112J.LIZJ;
        Context context2 = this.a;
        C112J c112jLIZ = C112K.LIZ(c112k, context2, (LifecycleOwner) context2);
        final WeakReference weakReference = new WeakReference(abstractC1022410cbU);
        PopViewManager.LJIIL(c112jLIZ, homePageTabTrigger, new InterfaceC19823112aQ() { // from class: X.1FBQ
            public boolean LIZ;

            /* JADX WARN: Removed duplicated region for block: B:20:0x004e  */
            @Override // X.InterfaceC19823112aQ
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onTriggerStart() {
                /*
                    Method dump skipped, instructions count: 312
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1FBQ.onTriggerStart():void");
            }

            @Override // X.InterfaceC19823112aQ
            public final void onTriggerEnd(AbstractC19822712aM endReason) {
                String str4;
                Object obj2;
                Intrinsics.checkNotNullParameter(endReason, "endReason");
                String str5 = null;
                QmiHandler.removeCallbacksAndMessages2((Handler) this.f10362m.getValue(), null);
                C1BUJ c1buj2 = C1BUJ.LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onTriggerEnd, endReason:");
                sb2.append(endReason.LIZ);
                sb2.append(", removeCallbacks stopTriggerRunnable");
                c1buj2.LIZLLL("Bubble", StringBuilderCache.release(sb2));
                if (!this.LIZ) {
                    AbstractC1022410cbU abstractC1022410cbU2 = weakReference.get();
                    if (((Boolean) MsgReachAddPopViewInterceptCallbackExp.LIZ.getValue()).booleanValue()) {
                        c1buj2.LIZ("Bubble", "onTriggerEnd before trigger start");
                        if (abstractC1022410cbU2 != null) {
                            final String str6 = endReason.LIZ;
                            abstractC1022410cbU2.LJIJJLI = new C1FBT(str6) { // from class: X.1FBR
                                /* JADX WARN: Illegal instructions before constructor call */
                                {
                                    Intrinsics.checkNotNullParameter(str6, "interceptReason");
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append("pop_view_trigger_intercept=");
                                    sb3.append(str6);
                                    super(StringBuilderCache.release(sb3));
                                }
                            };
                        }
                        InterfaceC1005100c9Z interfaceC1005100c9Z2 = interfaceC1005100c9Z;
                        if (interfaceC1005100c9Z2 != null) {
                            interfaceC1005100c9Z2.onFail(FailType.POPVIEW_TRIGGER_INTERCEPT.getMessage());
                        }
                    }
                    if (((Boolean) HomepageBubbleEnableInterceptMobExp.LIZ.getValue()).booleanValue() && abstractC1022410cbU2 != null && (str4 = abstractC1022410cbU2.LIZ) != null) {
                        Map<String, ? extends Object> map = abstractC1022410cbU2.LJIIL;
                        if (map != null) {
                            obj2 = map.get("bubble_source");
                        } else {
                            obj2 = null;
                        }
                        if (obj2 instanceof String) {
                            str5 = (String) obj2;
                        }
                        InterfaceC2306861FBh interfaceC2306861FBh = HomepageGuideComponentMobHelper.LIZ;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("trigger_end_reason_is_");
                        sb3.append(endReason.LIZ);
                        String interceptDetailReason = StringBuilderCache.release(sb3);
                        if (str5 == null) {
                            str5 = "";
                        }
                        Intrinsics.checkNotNullParameter(interceptDetailReason, "interceptDetailReason");
                        HomepageGuideComponentMobHelper.LIZ.LIZJ(str4, "intercept_before_popview_trigger_start", interceptDetailReason, str5);
                    }
                }
            }
        });
    }
}
