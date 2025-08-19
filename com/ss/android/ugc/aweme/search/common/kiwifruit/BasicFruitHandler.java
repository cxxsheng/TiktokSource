package com.ss.android.ugc.aweme.search.common.kiwifruit;

import X.AbstractC1217050hfQ;
import X.AbstractGestureDetectorOnGestureListenerC1212220hXd;
import X.C0ZJO;
import X.C0ZJQ;
import X.C1182310glO;
import X.C1187770guC;
import X.C1212140hXV;
import X.C1212150hXW;
import X.C1212170hXY;
import X.C1212210hXc;
import X.C1212230hXe;
import X.C1212240hXf;
import X.C1212270hXi;
import X.C1212300hXl;
import X.C383720EuN;
import X.C881690Ybc;
import X.InterfaceC1178390gf4;
import X.InterfaceC1181990gks;
import X.InterfaceC1184100goH;
import X.InterfaceC1184130goK;
import X.InterfaceC1212250hXg;
import X.InterfaceC1212260hXh;
import X.InterfaceC1212280hXj;
import X.InterfaceC1227250hvs;
import X.RunnableC1212180hXZ;
import X.ViewOnLayoutChangeListenerC1212160hXX;
import android.content.Context;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.appbar.AppBarLayout;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.commodity.api.KiwiStruct;
import com.ss.android.ugc.aweme.discover.commodity.view.CommodityNestedCoordinatorController;
import com.ss.android.ugc.aweme.discover.commodity.view.SearchGridCoordinatorLayout;
import com.ss.android.ugc.aweme.discover.mixfeed.DynamicPatch;
import com.ss.android.ugc.aweme.search.common.ECSearchResultFragment;
import com.ss.android.ugc.aweme.search.common.kiwifruit.BasicFruitHandler;
import com.ss.android.ugc.aweme.search.common.kiwifruit.KiwiFruitHandlerKt;
import com.ss.android.ugc.aweme.search.common.kiwifruit.behavior.KiwiFruitBehavior;
import com.ss.android.ugc.aweme.search.common.kiwifruit.bullet.KiwiBulletFragment;
import com.ss.android.ugc.aweme.search.common.kiwifruit.tracker.KiwiScrollMobHelper;
import com.ss.android.ugc.aweme.search.common.kiwifruit.viewmodel.KiwiBehaviorStateHandlerImpl;
import com.ss.android.ugc.aweme.search.common.kiwifruit.viewmodel.KiwiFruitViewModel;
import com.ss.android.ugc.aweme.search.components.filter.FilterViewModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.ALambdaS945S0100000_8;
import kotlin.jvm.internal.ALambdaS996S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;
import t.TimonTransmit;

/* loaded from: classes20.dex */
public abstract class BasicFruitHandler extends KiwiFruitViewBinding implements InterfaceC1184100goH, InterfaceC1212280hXj, ByteXGenericLifecycleObserver {
    public final C1212240hXf A;
    public final C1212210hXc B;
    public final KiwiFruitViewModel k;
    public final CoroutineScope l;

    /* renamed from: m, reason: collision with root package name */
    public final C1182310glO f12044m;
    public InterfaceC1212250hXg n;
    public InterfaceC1212260hXh o;
    public KiwiScrollMobHelper p;
    public boolean q;
    public boolean r;
    public final Function1<MotionEvent, Boolean> s;

    /* renamed from: t, reason: collision with root package name */
    public final C1212230hXe f12045t;
    public final Lazy u;
    public final Lazy v;
    public final C1212140hXV w;
    public final C1212150hXW x;
    public final ViewOnLayoutChangeListenerC1212160hXX y;
    public RunnableC1212180hXZ z;

    @Override // X.InterfaceC1184090goG
    public void PM0() {
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onViewDestroy();
        }
    }

    @Override // X.InterfaceC1212280hXj
    public final KiwiFruitViewModel getViewModel() {
        return this.k;
    }

    public final KiwiBehaviorStateHandlerImpl LJIIJ() {
        return ((C383720EuN) this.k).v;
    }

    public final InterfaceC1184130goK LJIIIZ() {
        InterfaceC1212250hXg interfaceC1212250hXg = this.n;
        if (interfaceC1212250hXg != null) {
            return interfaceC1212250hXg.LIZ();
        }
        return null;
    }

    public void LJIIJJI() {
        AbstractC1217050hfQ abstractC1217050hfQ = LIZ().d;
        if (abstractC1217050hfQ != null) {
            abstractC1217050hfQ.LIZJ();
        }
    }

    public final FilterViewModel LJIIIIZZ() {
        InterfaceC1184130goK interfaceC1184130goKLIZ;
        ECSearchResultFragment eCSearchResultFragmentLIZJ;
        InterfaceC1212250hXg interfaceC1212250hXg = this.n;
        if (interfaceC1212250hXg != null && (interfaceC1184130goKLIZ = interfaceC1212250hXg.LIZ()) != null && (eCSearchResultFragmentLIZJ = interfaceC1184130goKLIZ.LIZJ()) != null) {
            return C1187770guC.LIZIZ(eCSearchResultFragmentLIZJ);
        }
        return null;
    }

    public final Context getContext() {
        Context context = this.b.invoke().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return context;
    }

    @Override // X.InterfaceC1184090goG
    public final void hideKiwiSheetWindow() {
        if (!this.k.isKiwiFruitMode()) {
            return;
        }
        if (this.k.getCurrentBehaviorStatus() != 3) {
            LJIIJ().LJFF(3, false);
        }
        this.k.closeTipTask();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onViewDestroy() {
        CoroutineScopeKt.cancel$default(this.l, null, 1, null);
        this.p = null;
        this.n = null;
        KiwiFruitViewModel kiwiFruitViewModel = this.k;
        kiwiFruitViewModel.closeTipTask();
        kiwiFruitViewModel.closeKiwiMode(true);
        kiwiFruitViewModel.o = null;
        EventCenter.unregisterJsEventSubscriber("eventKiwiExpandSubscribe", this.A);
    }

    public void LJI() {
        BuildersKt__Builders_commonKt.launch$default(this.l, null, null, new BasicFruitHandler$attachObserver$1(this, null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(this.l, null, null, new BasicFruitHandler$attachObserver$2(this, null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(this.l, null, null, new BasicFruitHandler$attachObserver$3(this, null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(this.l, null, null, new BasicFruitHandler$attachObserver$4(this, null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(this.l, null, null, new BasicFruitHandler$attachObserver$5(this, null), 3, null);
    }

    @Override // X.InterfaceC1184100goH
    public final void Lt(CommodityKiwiFruitHandler handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.n = handler;
    }

    @Override // X.InterfaceC1184090goG
    public boolean lx0(C1212270hXi data) {
        String str;
        Intrinsics.checkNotNullParameter(data, "data");
        if (this.a != null && (str = data.LIZ) != null && !StringsKt__StringsKt.isBlank(str) && data.LIZJ != null) {
            return true;
        }
        return false;
    }

    public final void LJIILIIL(boolean z) {
        ECSearchResultFragment eCSearchResultFragmentLIZJ;
        InterfaceC1178390gf4 interfaceC1178390gf4LJIIIZ;
        InterfaceC1184130goK interfaceC1184130goKLIZ;
        C1212300hXl c1212300hXlYk1 = this.k.Yk1();
        int i = 0;
        if (c1212300hXlYk1 != null && c1212300hXlYk1.LJIILJJIL) {
            InterfaceC1212250hXg interfaceC1212250hXg = this.n;
            if (interfaceC1212250hXg != null && (interfaceC1184130goKLIZ = interfaceC1212250hXg.LIZ()) != null) {
                eCSearchResultFragmentLIZJ = interfaceC1184130goKLIZ.LIZJ();
            } else {
                eCSearchResultFragmentLIZJ = null;
            }
            Intrinsics.checkNotNull(eCSearchResultFragmentLIZJ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.search.common.ECSearchResultFragment");
            InterfaceC1181990gks interfaceC1181990gksIV = eCSearchResultFragmentLIZJ.IV();
            if (interfaceC1181990gksIV != null && (interfaceC1178390gf4LJIIIZ = interfaceC1181990gksIV.LJIIIZ()) != null) {
                if (!z) {
                    i = 4;
                }
                interfaceC1178390gf4LJIIIZ.LJ(i);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v14, types: [X.0hXW] */
    /* JADX WARN: Type inference failed for: r0v15, types: [X.0hXX] */
    /* JADX WARN: Type inference failed for: r0v16, types: [X.0hXf] */
    /* JADX WARN: Type inference failed for: r0v17, types: [X.0hXc] */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0glO] */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.0hXe] */
    public BasicFruitHandler(KiwiFruitViewModel viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.k = viewModel;
        this.l = CoroutineScopeKt.CoroutineScope(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null).plus(Dispatchers.getMain().getImmediate()));
        this.f12044m = new Object() { // from class: X.0glO
        };
        this.s = new ALambdaS910S0100000_26(this, 406);
        this.f12045t = new C0ZJQ() { // from class: X.0hXe
            @Override // X.C0ZJQ
            public final View getBulletContainer() {
                return this.LIZ.LJ();
            }
        };
        this.u = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 805));
        this.v = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 804));
        this.w = new C1212140hXV(this);
        this.x = new AbstractGestureDetectorOnGestureListenerC1212220hXd() { // from class: X.0hXW
            public boolean a;
            public final int b = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 80, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            public float c;

            @Override // android.view.GestureDetector.OnGestureListener
            public final boolean onDown(MotionEvent e) {
                Intrinsics.checkNotNullParameter(e, "e");
                this.c = 0.0f;
                this.a = this.d.LJIIL(e);
                return false;
            }

            @Override // android.view.GestureDetector.OnGestureListener
            public final boolean onScroll(MotionEvent motionEvent, MotionEvent e2, float f, float f2) {
                Intrinsics.checkNotNullParameter(e2, "e2");
                if (this.a) {
                    BasicFruitHandler basicFruitHandler = this.d;
                    if (basicFruitHandler.q) {
                        float f3 = this.c + f2;
                        this.c = f3;
                        if (f3 >= this.b && basicFruitHandler.k.getCurrentBehaviorStatus() == 4) {
                            this.d.LJIIJ().LJFF(3, true);
                        } else if (this.c < 0.0f) {
                            this.d.q = false;
                            this.c = 0.0f;
                            return false;
                        }
                    }
                }
                return false;
            }
        };
        this.y = new View.OnLayoutChangeListener() { // from class: X.0hXX
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                if (view != null) {
                    BasicFruitHandler basicFruitHandler = this.a;
                    KiwiFruitBehavior kiwiFruitBehaviorLIZ = C1212170hXY.LIZ(basicFruitHandler.LIZ());
                    int height = view.getHeight();
                    int i9 = kiwiFruitBehaviorLIZ.E;
                    int iMin = Math.min(Math.max(0, height - KiwiFruitHandlerKt.LIZIZ()), basicFruitHandler.b.invoke().getHeight() - KiwiFruitHandlerKt.LIZIZ());
                    if (i9 != iMin) {
                        kiwiFruitBehaviorLIZ.h = iMin;
                        kiwiFruitBehaviorLIZ.setPeekHeight(-2);
                    }
                }
            }
        };
        this.A = new JsEventSubscriber() { // from class: X.0hXf
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                this.a.q = true;
            }
        };
        this.B = new NestedScrollView.OnScrollChangeListener() { // from class: X.0hXc
            @Override // androidx.core.widget.NestedScrollView.OnScrollChangeListener
            public final void onScrollChange(NestedScrollView v, int i, int i2, int i3, int i4) {
                Intrinsics.checkNotNullParameter(v, "v");
                if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(v, 0) != null && i2 == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(v, 0).getMeasuredHeight() - v.getMeasuredHeight()) {
                    this.a.q = true;
                }
            }
        };
    }

    public final boolean LJIIL(MotionEvent motionEvent) {
        if (motionEvent != null && LJ().getLeft() <= motionEvent.getX() && LJ().getRight() >= motionEvent.getX() && LJ().getTop() <= motionEvent.getY() && LIZ().getTop() >= motionEvent.getY()) {
            return true;
        }
        return false;
    }

    public final void LJII(boolean z) {
        AppBarLayout.LayoutParams layoutParams;
        final KiwiFruitBehavior kiwiFruitBehaviorLIZ = C1212170hXY.LIZ(LIZ());
        kiwiFruitBehaviorLIZ.D = Boolean.FALSE;
        if (!this.r) {
            if (z) {
                kiwiFruitBehaviorLIZ.f = false;
                ViewExtensionsKt.makeGone(LJFF());
                ViewExtensionsKt.makeGone(LIZLLL());
                ViewGroup.LayoutParams layoutParams2 = LIZLLL().getLayoutParams();
                if ((layoutParams2 instanceof AppBarLayout.LayoutParams) && (layoutParams = (AppBarLayout.LayoutParams) layoutParams2) != null) {
                    layoutParams.setScrollFlags(0);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(LIZLLL(), layoutParams);
                }
                LJIIJ().LJFF(3, false);
            }
            LJIIJ().LJI(kiwiFruitBehaviorLIZ.a);
        } else if (z) {
            LJIIJ().LJFF(3, false);
        } else {
            LJIIJ().LJI(kiwiFruitBehaviorLIZ.a);
        }
        if (this.b.invoke().getHeight() != 0) {
            kiwiFruitBehaviorLIZ.setPeekHeight(this.b.invoke().getHeight());
        } else {
            TimonTransmit.android_view_View_post(this.b.invoke(), new Runnable(this) { // from class: X.0hXa
                public CallbackRunnable _d_p;
                public final /* synthetic */ BasicFruitHandler b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    kiwiFruitBehaviorLIZ.setPeekHeight(this.b.b.invoke().getHeight());
                }
            });
        }
        EventCenter.unregisterJsEventSubscriber("eventKiwiExpandSubscribe", this.A);
    }

    @Override // X.InterfaceC1184090goG
    public boolean closeKiwiMode(Function1<? super C1212300hXl, Boolean> function1, Function1<? super C1212300hXl, Boolean> function12) {
        boolean zBooleanValue;
        boolean zBooleanValue2;
        View view;
        SearchGridCoordinatorLayout searchGridCoordinatorLayout;
        InterfaceC1184130goK interfaceC1184130goKLIZ;
        ECSearchResultFragment eCSearchResultFragmentLIZJ;
        if (function12 != null) {
            zBooleanValue = function12.invoke(this.k.Yk1()).booleanValue();
        } else {
            zBooleanValue = true;
        }
        if (function1 != null) {
            zBooleanValue2 = function1.invoke(this.k.Yk1()).booleanValue();
        } else {
            zBooleanValue2 = true;
        }
        if (!zBooleanValue || !this.k.isKiwiFruitMode()) {
            return false;
        }
        LIZ().setNestedScrollingEnabled(false);
        LIZIZ().setNestedScrollingEnabled(false);
        this.q = false;
        this.o = null;
        this.p = null;
        InterfaceC1212250hXg interfaceC1212250hXg = this.n;
        if (interfaceC1212250hXg != null && (interfaceC1184130goKLIZ = interfaceC1212250hXg.LIZ()) != null && (eCSearchResultFragmentLIZJ = interfaceC1184130goKLIZ.LIZJ()) != null) {
            try {
                Fragment fragmentFindFragmentByTag = eCSearchResultFragmentLIZJ.getChildFragmentManager().findFragmentByTag("CommodityKiwiFruitHandler#KiwiLynxTag");
                if (fragmentFindFragmentByTag != null) {
                    FragmentTransaction fragmentTransactionBeginTransaction = eCSearchResultFragmentLIZJ.getChildFragmentManager().beginTransaction();
                    fragmentTransactionBeginTransaction.remove(fragmentFindFragmentByTag);
                    fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.com.kiw1.bas78", "clokiwmod1", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            view = this.a;
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.sea.com.kiw1.kiw7", "gkiwroov", "java/lang/Throwable", ProfileManager.VERSION);
        }
        if (view == null) {
            view = null;
        }
        if ((view instanceof SearchGridCoordinatorLayout) && (searchGridCoordinatorLayout = (SearchGridCoordinatorLayout) view) != null) {
            Function1<MotionEvent, Boolean> func = this.s;
            Intrinsics.checkNotNullParameter(func, "func");
            searchGridCoordinatorLayout.a.remove(func);
        }
        KiwiFruitViewModel kiwiFruitViewModel = this.k;
        kiwiFruitViewModel.closeTipTask();
        kiwiFruitViewModel.closeKiwiMode(zBooleanValue2);
        kiwiFruitViewModel.o = null;
        EventCenter.unregisterJsEventSubscriber("eventKiwiExpandSubscribe", this.A);
        return true;
    }

    @Override // X.InterfaceC1184090goG
    public boolean ne1(C1212270hXi data, boolean z, C881690Ybc c881690Ybc) {
        Boolean boolIsWrapHeight;
        boolean zAreEqual;
        InterfaceC1184130goK interfaceC1184130goKLIZ;
        boolean z2;
        KiwiBulletFragment kiwiBulletFragment;
        InterfaceC1184130goK interfaceC1184130goKLIZ2;
        ECSearchResultFragment eCSearchResultFragmentLIZJ;
        Object objCreateFailure;
        int cardHeight;
        final Integer lynxShowHeight;
        Intrinsics.checkNotNullParameter(data, "data");
        if (!lx0(data)) {
            return false;
        }
        C1212140hXV c1212140hXV = this.w;
        c1212140hXV.a = false;
        c1212140hXV.b = false;
        LIZ().setNestedScrollingEnabled(true);
        LIZIZ().setNestedScrollingEnabled(true);
        this.q = false;
        this.p = new KiwiScrollMobHelper(this);
        this.o = data.LJ;
        LJ().removeOnLayoutChangeListener(this.y);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initBulletContainer isWrapHeight = ");
        KiwiStruct kiwiStruct = data.LIZJ;
        C1212210hXc c1212210hXc = null;
        if (kiwiStruct != null) {
            boolIsWrapHeight = kiwiStruct.isWrapHeight();
        } else {
            boolIsWrapHeight = null;
        }
        sb.append(boolIsWrapHeight);
        Logger.d("KiwiFruitDebug", StringBuilderCache.release(sb));
        KiwiStruct kiwiStruct2 = data.LIZJ;
        if (kiwiStruct2 != null) {
            zAreEqual = Intrinsics.areEqual(kiwiStruct2.isWrapHeight(), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        if (!zAreEqual) {
            KiwiStruct kiwiStruct3 = data.LIZJ;
            if (kiwiStruct3 != null && (lynxShowHeight = kiwiStruct3.getLynxShowHeight()) != null && lynxShowHeight.intValue() > 0) {
                Runnable runnable = new Runnable() { // from class: X.0hXR
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        FrameLayout frameLayoutLJ = this.a.LJ();
                        ViewGroup.LayoutParams layoutParams = this.a.LJ().getLayoutParams();
                        layoutParams.width = -1;
                        int iMin = Math.min(lynxShowHeight.intValue(), this.a.b.invoke().getHeight() - KiwiFruitHandlerKt.LIZ);
                        layoutParams.height = iMin;
                        if (iMin < 0) {
                            layoutParams.height = 0;
                        }
                        int iLIZIZ = layoutParams.height + KiwiFruitHandlerKt.LIZIZ();
                        layoutParams.height = iLIZIZ;
                        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                            ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = 0;
                        }
                        this.a.k.q = iLIZIZ;
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayoutLJ, layoutParams);
                    }
                };
                if (this.b.invoke().getHeight() > 0) {
                    runnable.run();
                } else {
                    TimonTransmit.android_view_View_post(this.b.invoke(), runnable);
                }
            } else {
                FrameLayout frameLayoutLJ = LJ();
                ViewGroup.LayoutParams layoutParams = LJ().getLayoutParams();
                layoutParams.width = -1;
                layoutParams.height = -1;
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    marginLayoutParams.bottomMargin = KiwiFruitHandlerKt.LIZ - KiwiFruitHandlerKt.LIZIZ();
                    int height = this.b.invoke().getHeight() - marginLayoutParams.bottomMargin;
                    KiwiStruct kiwiStruct4 = data.LIZJ;
                    if (kiwiStruct4 != null && kiwiStruct4.isAladdin()) {
                        DynamicPatch dynamicPatch = data.LIZJ.getDynamicPatch();
                        if (dynamicPatch != null) {
                            cardHeight = dynamicPatch.getCardHeight();
                        } else {
                            cardHeight = 0;
                        }
                        int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, cardHeight, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                        if (1 <= iRoundToInt && iRoundToInt < height) {
                            int iLIZIZ = KiwiFruitHandlerKt.LIZ + (height - iRoundToInt) + (KiwiFruitHandlerKt.LIZIZ() * 2);
                            KiwiFruitHandlerKt.LIZ = iLIZIZ;
                            marginLayoutParams.bottomMargin = iLIZIZ - KiwiFruitHandlerKt.LIZIZ();
                            height = this.b.invoke().getHeight() - marginLayoutParams.bottomMargin;
                        }
                    }
                    this.k.q = height;
                } else {
                    this.k.q = 0;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayoutLJ, layoutParams);
            }
        } else {
            FrameLayout frameLayoutLJ2 = LJ();
            ViewGroup.LayoutParams layoutParams2 = LJ().getLayoutParams();
            layoutParams2.width = -1;
            layoutParams2.height = -2;
            if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
                ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin = KiwiFruitHandlerKt.LIZ - KiwiFruitHandlerKt.LIZIZ();
                this.k.q = 0;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayoutLJ2, layoutParams2);
            LJ().addOnLayoutChangeListener(this.y);
        }
        CommodityNestedCoordinatorController commodityNestedCoordinatorControllerLIZ = KiwiFruitHandlerKt.LIZ(LIZ());
        ALambdaS996S0100000_8 aLambdaS996S0100000_8 = new ALambdaS996S0100000_8(this, 23);
        commodityNestedCoordinatorControllerLIZ.getClass();
        commodityNestedCoordinatorControllerLIZ.LIZJ = aLambdaS996S0100000_8;
        KiwiFruitViewModel kiwiFruitViewModel = this.k;
        C1212230hXe provider = this.f12045t;
        kiwiFruitViewModel.getClass();
        Intrinsics.checkNotNullParameter(provider, "provider");
        kiwiFruitViewModel.o = provider;
        KiwiFruitViewModel kiwiFruitViewModel2 = this.k;
        InterfaceC1212250hXg interfaceC1212250hXg = this.n;
        if (interfaceC1212250hXg != null) {
            interfaceC1184130goKLIZ = interfaceC1212250hXg.LIZ();
        } else {
            interfaceC1184130goKLIZ = null;
        }
        kiwiFruitViewModel2.Zk1(data, z, interfaceC1184130goKLIZ, c881690Ybc);
        KiwiStruct kiwiStruct5 = data.LIZJ;
        if (kiwiStruct5 != null && kiwiStruct5.isAladdin()) {
            z2 = true;
        } else {
            z2 = false;
        }
        KiwiStruct kiwiStruct6 = data.LIZJ;
        if (kiwiStruct6 != null && Intrinsics.areEqual(kiwiStruct6.isAutoPlay(), Boolean.TRUE)) {
            if (z2) {
                c1212210hXc = this.B;
            }
            kiwiBulletFragment = new C0ZJO();
            kiwiBulletFragment.c = z2;
            kiwiBulletFragment.d = c1212210hXc;
        } else {
            if (z2) {
                c1212210hXc = this.B;
            }
            kiwiBulletFragment = new KiwiBulletFragment();
            kiwiBulletFragment.c = z2;
            kiwiBulletFragment.d = c1212210hXc;
        }
        InterfaceC1212250hXg interfaceC1212250hXg2 = this.n;
        if (interfaceC1212250hXg2 != null && (interfaceC1184130goKLIZ2 = interfaceC1212250hXg2.LIZ()) != null && (eCSearchResultFragmentLIZJ = interfaceC1184130goKLIZ2.LIZJ()) != null) {
            try {
                FragmentTransaction fragmentTransactionBeginTransaction = eCSearchResultFragmentLIZJ.getChildFragmentManager().beginTransaction();
                fragmentTransactionBeginTransaction.replace(LJ().getId(), kiwiBulletFragment, "CommodityKiwiFruitHandler#KiwiLynxTag");
                objCreateFailure = Integer.valueOf(fragmentTransactionBeginTransaction.commitAllowingStateLoss());
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.com.kiw1.bas78", "obid", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Result.m1865boximpl(objCreateFailure);
        }
        EventCenter.unregisterJsEventSubscriber("eventKiwiExpandSubscribe", this.A);
        EventCenter.registerJsEventSubscriber("eventKiwiExpandSubscribe", this.A);
        return true;
    }

    @Override // X.InterfaceC1184090goG
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle, Function2<? super C1182310glO, ? super ViewGroup, Unit> onInflateContentView) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(onInflateContentView, "onInflateContentView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2fc6, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        this.a = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        C1182310glO c1182310glO = this.f12044m;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.b.invoke(), R.id.w_2_res_0x7f0a986f);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        onInflateContentView.invoke(c1182310glO, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        final KiwiFruitBehavior kiwiFruitBehaviorLIZ = C1212170hXY.LIZ(LIZ());
        InterfaceC1227250hvs interfaceC1227250hvs = new InterfaceC1227250hvs() { // from class: X.0hXT
            @Override // X.InterfaceC1227250hvs
            public final void LIZ(View bottomSheet) {
                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
            }

            @Override // X.InterfaceC1227250hvs
            public final void onStateChanged(View bottomSheet, int i) {
                InterfaceC1212250hXg interfaceC1212250hXg;
                InterfaceC1184130goK interfaceC1184130goKLIZ;
                Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
                this.LIZ.LJIIJ().LJI(i);
                C1184140goL c1184140goL = ((C383720EuN) this.LIZ.k).w;
                c1184140goL.LIZLLL = i;
                C881690Ybc c881690Ybc = c1184140goL.LIZIZ;
                if (c881690Ybc != null) {
                    c881690Ybc.LJFF();
                }
                boolean z = true;
                if (i == 3) {
                    ViewExtensionsKt.LJIIIIZZ(this.LIZ.LJFF());
                    ViewExtensionsKt.LJII(this.LIZ.LIZJ());
                    this.LIZ.LJIILIIL(false);
                } else {
                    ViewExtensionsKt.makeGone(this.LIZ.LJFF());
                    ViewExtensionsKt.LJIIIIZZ(this.LIZ.LIZJ());
                    this.LIZ.LJIILIIL(true);
                }
                KiwiFruitViewModel kiwiFruitViewModel = this.LIZ.k;
                if (kiwiFruitViewModel.isKiwiFruitMode() && kiwiFruitViewModel.r && kiwiFruitBehaviorLIZ.a != 2 && (interfaceC1212250hXg = this.LIZ.n) != null && (interfaceC1184130goKLIZ = interfaceC1212250hXg.LIZ()) != null) {
                    if (kiwiFruitBehaviorLIZ.a != 3) {
                        z = false;
                    }
                    interfaceC1184130goKLIZ.LIZIZ(false, z);
                }
            }

            @Override // X.InterfaceC1227250hvs
            public final void LIZIZ(int i, int i2, int i3) {
                InterfaceC1212250hXg interfaceC1212250hXg;
                InterfaceC1184130goK interfaceC1184130goKLIZ;
                C881690Ybc c881690Ybc;
                if (i <= 0) {
                    ViewExtensionsKt.LJIIIIZZ(this.LIZ.LJFF());
                } else {
                    ViewExtensionsKt.makeGone(this.LIZ.LJFF());
                }
                if (!this.LIZ.k.isKiwiFruitMode()) {
                    return;
                }
                this.LIZ.LJIIJ().LJ(i3);
                C1184140goL c1184140goL = ((C383720EuN) this.LIZ.k).w;
                c1184140goL.LJ = i2;
                if (c1184140goL.LIZLLL != 2 && (c881690Ybc = c1184140goL.LIZIZ) != null) {
                    c881690Ybc.LJFF();
                }
                InterfaceC1212260hXh interfaceC1212260hXh = this.LIZ.o;
                if (interfaceC1212260hXh != null) {
                    interfaceC1212260hXh.W8(((i3 * 2) - i) - 10.0f);
                }
                KiwiFruitViewModel kiwiFruitViewModel = this.LIZ.k;
                boolean z = true;
                if (kiwiFruitViewModel.isKiwiFruitMode() && kiwiFruitViewModel.r && kiwiFruitBehaviorLIZ.a != 2 && (interfaceC1212250hXg = this.LIZ.n) != null && (interfaceC1184130goKLIZ = interfaceC1212250hXg.LIZ()) != null) {
                    if (kiwiFruitBehaviorLIZ.a != 3) {
                        z = false;
                    }
                    interfaceC1184130goKLIZ.LIZIZ(false, z);
                }
            }
        };
        kiwiFruitBehaviorLIZ.getClass();
        kiwiFruitBehaviorLIZ.C.add(interfaceC1227250hvs);
        kiwiFruitBehaviorLIZ.F = new ALambdaS945S0100000_8(this, 73);
        BuildersKt__Builders_commonKt.launch$default(this.l, null, null, new BasicFruitHandler$initBehavior$3(this, kiwiFruitBehaviorLIZ, null), 3, null);
        BuildersKt__Builders_commonKt.launch$default(this.l, null, null, new BasicFruitHandler$initBehavior$4(this, null), 3, null);
        LJI();
        LJII(true);
        return this.b.invoke();
    }
}
