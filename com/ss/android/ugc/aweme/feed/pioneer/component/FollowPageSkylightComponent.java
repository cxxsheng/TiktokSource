package com.ss.android.ugc.aweme.feed.pioneer.component;

import X.AbstractC21647719h2;
import X.AnonymousClass1411;
import X.AnonymousClass1412;
import X.AnonymousClass1414;
import X.AnonymousClass1417;
import X.AnonymousClass1418;
import X.AnonymousClass1431;
import X.AnonymousClass1437;
import X.C039G;
import X.C08CP;
import X.C0O4K;
import X.C0XW4;
import X.C1022310cbK;
import X.C1024710cfC;
import X.C1233880i6Z;
import X.C1351460lAD;
import X.C140P;
import X.C141A;
import X.C141C;
import X.C141D;
import X.C141G;
import X.C141I;
import X.C141J;
import X.C141K;
import X.C141Q;
import X.C141R;
import X.C141Y;
import X.C142P;
import X.C143N;
import X.C143X;
import X.C14HE;
import X.C16EX;
import X.C20206113v6;
import X.C20206213v7;
import X.C20206313v8;
import X.C20223413xt;
import X.C20234613zh;
import X.C202385140u;
import X.C202386140v;
import X.C202387140w;
import X.C202396141f;
import X.C20267814Cb;
import X.C2255108lm;
import X.C2397141Ilx;
import X.C376701Rq;
import X.C556160Lkp;
import X.C565630M0g;
import X.InterfaceC1657860t8P;
import X.InterfaceC1690540tz7;
import X.InterfaceC20137713k4;
import X.InterfaceC202389140y;
import X.InterfaceC927910a94;
import X.ViewTreeObserverOnGlobalLayoutListenerC1140910fgc;
import Y.AConsumerS127S0100000_40;
import Y.AObjectS177S0100000_40;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.alog.Log;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.RefreshTrigger;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.experiment.FollowSkyLightUnreadDotUnderTakeStyle;
import com.ss.android.ugc.aweme.experiment.OptDrawLeakV1;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.familiar.feed.api.IFamiliarStoryService;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.FollowSkylightRefreshStatusAndAction;
import com.ss.android.ugc.aweme.feed.pioneer.FollowPageState;
import com.ss.android.ugc.aweme.feed.pioneer.abs.AbsFollowPageViewComponent;
import com.ss.android.ugc.aweme.feed.pioneer.component.FollowPageSkylightComponent;
import com.ss.android.ugc.aweme.feed.pioneer.impl.FollowFeedDataContextImpl;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.cleanmode.CleanModeServiceImpl;
import com.ss.android.ugc.aweme.feed.skylight.container.adapter.holder.SkyLightLiveAnimHelper;
import com.ss.android.ugc.aweme.feed.skylight.container.ui.SecType;
import com.ss.android.ugc.aweme.feed.skylight.utils.SkyLightLogger;
import com.ss.android.ugc.aweme.feed.ui.LiveSkyLightTouchEventFrameLayout;
import com.ss.android.ugc.aweme.feed.util.IFollowLoadStateHook;
import com.ss.android.ugc.aweme.follow.presenter.FollowFeedListWrapper;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.homepage.touch.ab.MsgReachFrameConfigAB;
import com.ss.android.ugc.aweme.homepage.touch.ab.MsgReachTabType;
import com.ss.android.ugc.aweme.legou.biz.api.ILegouBizService;
import com.ss.android.ugc.aweme.legou.biz.api.LegouBizServiceDefault;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.luckybird.api.ILuckybirdService;
import com.ss.android.ugc.luckybird.pendant.LuckyBirdServiceImpl;
import com.ss.android.ugc.pendant.IPendantConfig;
import com.ss.android.ugc.pendant.IVideoPendant;
import com.ss.android.ugc.pendant_base.impl.PendantConfigImpl;
import com.ss.android.ugc.pendant_base.impl.PendantFactoryImpl;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS263S0300000_40;
import kotlin.jvm.internal.ALambdaS871S0100000_40;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.ALambdaS924S0100000_40;
import kotlin.jvm.internal.ALambdaS977S0100000_40;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import t.TimonTransmit;

/* loaded from: classes36.dex */
public class FollowPageSkylightComponent extends AbsFollowPageViewComponent implements InterfaceC927910a94, C141C, C141K, InterfaceC202389140y {
    public static final /* synthetic */ Collection u;
    public View f;
    public InterfaceC1657860t8P g;
    public FrameLayout h;
    public ViewGroup i;
    public ViewGroup j;
    public LiveSkyLightTouchEventFrameLayout k;
    public C202386140v l;

    /* renamed from: m, reason: collision with root package name */
    public AnonymousClass1417 f9921m;
    public C202385140u n;
    public ViewGroup o;
    public boolean r;
    public final CompositeDisposable p = new CompositeDisposable();
    public final C20223413xt q = new C20223413xt();
    public boolean s = true;

    /* renamed from: t, reason: collision with root package name */
    public final ViewTreeObserverOnGlobalLayoutListenerC1140910fgc f9922t = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0fgc
        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
        public final void onGlobalLayout() {
            Float f;
            InterfaceC1128680fMt interfaceC1128680fMt;
            ILuckybirdService iLuckybirdServiceLIZ;
            FollowPageSkylightComponent followPageSkylightComponent = this.a;
            FrameLayout frameLayout = followPageSkylightComponent.h;
            if (frameLayout != null && followPageSkylightComponent.f9921m != null) {
                int height = frameLayout.getHeight();
                if (AppContextManager.INSTANCE.isDouyinLite()) {
                    IVideoPendant iVideoPendantLIZIZ = PendantFactoryImpl.LJII().LIZIZ();
                    AnonymousClass1417 anonymousClass1417 = this.a.f9921m;
                    if (anonymousClass1417 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mSkyLightHelper");
                        anonymousClass1417 = null;
                    }
                    int iLJIIJJI = C14HE.LJIIJJI();
                    FrameLayout frameLayout2 = this.a.h;
                    if (frameLayout2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mSkyLightTopContainer");
                        frameLayout2 = null;
                    }
                    int height2 = frameLayout2.getHeight();
                    anonymousClass1417.getClass();
                    float f2 = height2 - iLJIIJJI;
                    if (iVideoPendantLIZIZ != null) {
                        iVideoPendantLIZIZ.updateFeedTopMargin(f2);
                    }
                    FrameLayout frameLayout3 = this.a.h;
                    if (frameLayout3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mSkyLightTopContainer");
                        frameLayout3 = null;
                    }
                    if (frameLayout3.getVisibility() == 0 && (iLuckybirdServiceLIZ = LuckyBirdServiceImpl.LIZ()) != null) {
                        iLuckybirdServiceLIZ.LJIIL(null, f2, false);
                    }
                    IPendantConfig iPendantConfigLIZ = PendantConfigImpl.LIZ();
                    if (iPendantConfigLIZ != null) {
                        FollowPageSkylightComponent followPageSkylightComponent2 = this.a;
                        if ((!iPendantConfigLIZ.isHitPendantPerformance() || (iPendantConfigLIZ.isHitPendantPerformance() && iPendantConfigLIZ.isHitAllowancePendant())) && (interfaceC1128680fMt = (InterfaceC1128680fMt) C1128380fMP.LIZ(InterfaceC1128680fMt.class)) != null) {
                            AnonymousClass1417 anonymousClass14172 = followPageSkylightComponent2.f9921m;
                            if (anonymousClass14172 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mSkyLightHelper");
                                anonymousClass14172 = null;
                            }
                            int iLJIIJJI2 = C14HE.LJIIJJI();
                            FrameLayout frameLayout4 = followPageSkylightComponent2.h;
                            if (frameLayout4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mSkyLightTopContainer");
                                frameLayout4 = null;
                            }
                            int height3 = frameLayout4.getHeight();
                            anonymousClass14172.getClass();
                            interfaceC1128680fMt.LLIIII(height3 - iLJIIJJI2);
                        }
                    }
                }
                ILegouBizService iLegouBizServiceLJJIJLIJ = LegouBizServiceDefault.LJJIJLIJ();
                if (iLegouBizServiceLJJIJLIJ != null) {
                    AnonymousClass1417 anonymousClass14173 = this.a.f9921m;
                    if (anonymousClass14173 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mSkyLightHelper");
                        anonymousClass14173 = null;
                    }
                    C14HE.LJIIJJI();
                    FrameLayout frameLayout5 = this.a.h;
                    if (frameLayout5 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mSkyLightTopContainer");
                        frameLayout5 = null;
                    }
                    frameLayout5.getHeight();
                    anonymousClass14173.getClass();
                    iLegouBizServiceLJJIJLIJ.LIZIZ();
                }
                AnonymousClass1417 anonymousClass14174 = this.a.f9921m;
                if (anonymousClass14174 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mSkyLightHelper");
                    anonymousClass14174 = null;
                }
                if (anonymousClass14174.LJIL && height != 0) {
                    AnonymousClass1417 anonymousClass14175 = this.a.f9921m;
                    if (anonymousClass14175 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mSkyLightHelper");
                        anonymousClass14175 = null;
                    }
                    int iLJIIJJI3 = C14HE.LJIIJJI();
                    FrameLayout frameLayout6 = this.a.h;
                    if (frameLayout6 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mSkyLightTopContainer");
                        frameLayout6 = null;
                    }
                    int height4 = frameLayout6.getHeight();
                    anonymousClass14175.getClass();
                    float f3 = height4 - iLJIIJJI3;
                    if (f3 != this.a.LJIJ().getTranslationY()) {
                        Object tag = this.a.LJIJ().getTag();
                        if (tag instanceof Float) {
                            f = (Float) tag;
                        } else {
                            f = null;
                        }
                        if (Intrinsics.areEqual(f, f3)) {
                            return;
                        }
                        AnonymousClass1417 anonymousClass14176 = this.a.f9921m;
                        if (anonymousClass14176 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("mSkyLightHelper");
                            anonymousClass14176 = null;
                        }
                        anonymousClass14176.LJIL(this.a.LJIJ(), this.a.LJIJ().getTranslationY(), f3, true, null, false);
                    }
                }
            }
        }
    };

    static {
        ArrayList arrayList = new ArrayList(9);
        u = arrayList;
        arrayList.add(new C0O4K(201, 0, FollowPageState.ON_VIEW_CREATED, false, "onViewCreated"));
        arrayList.add(new C0O4K(202, 0, FollowPageState.ON_DESTROY_VIEW, false, "destroyView"));
        arrayList.add(new C0O4K(203, 0, FollowPageState.ON_RESUME, false, "onResume"));
        arrayList.add(new C0O4K(204, 0, FollowPageState.ON_STOP, false, "onStop"));
        arrayList.add(new C0O4K(205, 0, FollowPageState.ON_DESTROY, false, "onDestroy"));
        arrayList.add(new C0O4K(206, 0, FollowPageState.ON_PAUSE, false, "onPause"));
        arrayList.add(new C0O4K(207, 0, FollowPageState.ON_HANDLE_PAGE_RESUME, false, "handlePageResume"));
        arrayList.add(new C0O4K(208, 0, FollowPageState.ON_HANDLE_PAGE_STOP, false, "handlePageStop"));
        arrayList.add(new C0O4K(209, 0, FollowPageState.USER_VISIBLE_HINT, false, "onUserVisibleHintChanged"));
    }

    @Override // X.C141C
    public final void LIZJ() {
    }

    @Override // com.ss.android.ugc.aweme.feed.pioneer.abs.AbsFollowPageComponent, X.C0O4J
    public final Collection<C0O4K<FollowPageState>> getComponentMessages() {
        return u;
    }

    @Override // com.ss.android.ugc.aweme.feed.pioneer.abs.AbsFollowPageComponent, X.C0O4J
    public final String key() {
        return "FollowPageSkylightComponent";
    }

    @Override // X.InterfaceC202389140y
    public final boolean LJ() {
        return this.r;
    }

    @Override // X.C141C
    public final FragmentActivity getActivity() {
        return LJIILIIL();
    }

    public final ViewGroup LJIJ() {
        ViewGroup viewGroup = this.j;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mFeedScrollableContainer");
            return null;
        }
        return viewGroup;
    }

    @Override // X.InterfaceC202389140y
    public final Lifecycle getLifecycle() {
        Fragment fragment = this.b;
        if (fragment != null) {
            return fragment.getLifecycle();
        }
        return null;
    }

    @Override // X.C141C
    public final boolean getUserVisibleHint() {
        Fragment fragment = this.b;
        if (fragment != null) {
            return fragment.getUserVisibleHint();
        }
        return false;
    }

    @Override // X.InterfaceC927910a94
    public final boolean isSkylightShowing() {
        AnonymousClass1417 anonymousClass1417 = this.f9921m;
        if (anonymousClass1417 != null && anonymousClass1417.LJIL) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC927910a94
    public final MutableLiveData oB0() {
        C202386140v c202386140v = this.l;
        if (c202386140v == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mFollowSkylightViewModel");
            c202386140v = null;
        }
        return c202386140v.c;
    }

    @Override // X.InterfaceC927910a94
    public final MutableLiveData rk1() {
        C202386140v c202386140v = this.l;
        if (c202386140v == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mFollowSkylightViewModel");
            c202386140v = null;
        }
        return c202386140v.d;
    }

    @Override // X.C141C
    public final IFeedViewHolder LIZ() {
        C20206113v6 c20206113v6LIZJ;
        C20234613zh c20234613zhLIZIZ;
        InterfaceC20137713k4 interfaceC20137713k4LJIIZILJ = LJIIZILJ();
        if (interfaceC20137713k4LJIIZILJ != null && (c20206113v6LIZJ = interfaceC20137713k4LJIIZILJ.LIZJ()) != null && (c20234613zhLIZIZ = c20206113v6LIZJ.LIZIZ()) != null) {
            return c20234613zhLIZIZ.getCurFeedViewHolder();
        }
        return null;
    }

    @Override // X.C141K
    public final View LIZLLL() {
        C140P c140p = (C140P) LJIIJ(C140P.class);
        if (c140p != null) {
            return c140p.v8();
        }
        return null;
    }

    @Override // X.C141C
    public final boolean LJI() {
        FollowFeedDataContextImpl dataContext;
        InterfaceC20137713k4 interfaceC20137713k4LJIIZILJ = LJIIZILJ();
        if (interfaceC20137713k4LJIIZILJ != null && (dataContext = interfaceC20137713k4LJIIZILJ.getDataContext()) != null) {
            return dataContext.LJIIIZ();
        }
        return false;
    }

    @Override // X.C141C
    public final boolean LJIIIIZZ() {
        FollowFeedDataContextImpl dataContext;
        InterfaceC20137713k4 interfaceC20137713k4LJIIZILJ = LJIIZILJ();
        if (interfaceC20137713k4LJIIZILJ != null && (dataContext = interfaceC20137713k4LJIIZILJ.getDataContext()) != null) {
            return dataContext.LJII();
        }
        return false;
    }

    @Override // X.C141K
    public final View LJIIL() {
        C140P c140p = (C140P) LJIIJ(C140P.class);
        if (c140p != null) {
            return c140p.I5();
        }
        return null;
    }

    public final InterfaceC20137713k4 LJIIZILJ() {
        C140P c140p = (C140P) LJIIJ(C140P.class);
        if (c140p != null) {
            return c140p.gZ0();
        }
        return null;
    }

    @Override // X.C141C
    public final boolean isViewValid() {
        C140P c140p = (C140P) LJIIJ(C140P.class);
        if (c140p != null) {
            return c140p.isViewValid();
        }
        return false;
    }

    @Override // X.InterfaceC927910a94
    public final void Zh0() {
        C202385140u c202385140u = this.n;
        if (c202385140u != null) {
            c202385140u.getClass();
            if (System.currentTimeMillis() - c202385140u.c < TimeUnit.SECONDS.toMillis(1L)) {
                return;
            }
        }
        this.q.LJ(LJIILIIL(), new FollowSkylightRefreshStatusAndAction(2), this.s);
        if (this.s) {
            this.s = false;
        }
    }

    public final void LJIL() {
        View view = this.f;
        View view2 = null;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mFeedContainerMask");
            view = null;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        Intrinsics.checkNotNullExpressionValue(layoutParams, "getLayoutParams(...)");
        if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.topMargin = C14HE.LJIIJJI();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("reLayoutContainerMaskView topMargin = ");
            sb.append(marginLayoutParams.topMargin);
            CrashlyticsWrapper.log("FollowPageSkylightComponent", StringBuilderCache.release(sb));
            View view3 = this.f;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mFeedContainerMask");
            } else {
                view2 = view3;
            }
            view2.requestLayout();
        }
    }

    @Override // X.InterfaceC202389140y
    public final void LJIIIZ() {
        Boolean boolValueOf;
        C20223413xt c20223413xt = this.q;
        FragmentActivity fragmentActivityLJIILIIL = LJIILIIL();
        boolean z = this.r;
        if (!z) {
            String str = c20223413xt.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("auto refresh failed, isPageResumed is ");
            sb.append(z);
            C20223413xt.LIZJ(str, StringBuilderCache.release(sb));
            return;
        }
        if (c20223413xt.LIZJ != null && !(!r0.LIZ())) {
            if (c20223413xt.LIZLLL == null || !(!r0.LJIIL())) {
                return;
            }
            FollowSkylightRefreshStatusAndAction followSkylightRefreshStatusAndAction = new FollowSkylightRefreshStatusAndAction(4);
            C20223413xt.LIZ(fragmentActivityLJIILIIL, followSkylightRefreshStatusAndAction);
            C202386140v c202386140v = c20223413xt.LIZIZ;
            if (c202386140v != null) {
                c202386140v.e = followSkylightRefreshStatusAndAction;
            }
            AnonymousClass1417 anonymousClass1417 = c20223413xt.LIZLLL;
            if (anonymousClass1417 != null) {
                anonymousClass1417.LJIILJJIL(followSkylightRefreshStatusAndAction, CollectionsKt__CollectionsKt.emptyList());
            }
            C202385140u c202385140u = c20223413xt.LIZJ;
            if (c202385140u == null) {
                return;
            }
            c202385140u.LIZIZ();
            return;
        }
        String str2 = c20223413xt.LIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("auto refresh failed, mRefreshManager is ");
        sb2.append(z);
        sb2.append("; isOutTime is ");
        C202385140u c202385140u2 = c20223413xt.LIZJ;
        if (c202385140u2 != null) {
            boolValueOf = Boolean.valueOf(c202385140u2.LIZ());
        } else {
            boolValueOf = null;
        }
        sb2.append(boolValueOf);
        C20223413xt.LIZJ(str2, StringBuilderCache.release(sb2));
    }

    @Subscribe
    public final void onEvent(AnonymousClass1411 anonymousClass1411) {
        this.q.LJ(LJIILIIL(), new FollowSkylightRefreshStatusAndAction(3), false);
    }

    @Override // X.C141C
    public final void LIZIZ(boolean z) {
        InterfaceC1690540tz7 interfaceC1690540tz7;
        C20206113v6 c20206113v6LIZJ;
        C20234613zh c20234613zhLIZIZ;
        InterfaceC1657860t8P interfaceC1657860t8P = this.g;
        IFeedViewHolder curFeedViewHolder = null;
        if (interfaceC1657860t8P == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mStoryFeedViewModel");
            interfaceC1657860t8P = null;
        }
        interfaceC1657860t8P.Gt0(z);
        InterfaceC20137713k4 interfaceC20137713k4LJIIZILJ = LJIIZILJ();
        if (interfaceC20137713k4LJIIZILJ != null && (c20206113v6LIZJ = interfaceC20137713k4LJIIZILJ.LIZJ()) != null && (c20234613zhLIZIZ = c20206113v6LIZJ.LIZIZ()) != null) {
            curFeedViewHolder = c20234613zhLIZIZ.getCurFeedViewHolder();
        }
        if ((curFeedViewHolder instanceof InterfaceC1690540tz7) && (interfaceC1690540tz7 = (InterfaceC1690540tz7) curFeedViewHolder) != null) {
            interfaceC1690540tz7.showLiveSkyLightTopContainer(z);
        }
    }

    public final void LJJ(boolean z) {
        if (!isViewValid()) {
            return;
        }
        if (z && !FeedPinchService.INSTANCE.isPinchStableView(LJIILIIL(), "homepage_follow")) {
            ViewGroup viewGroup = this.o;
            if (viewGroup != null) {
                viewGroup.setVisibility(0);
                return;
            }
            return;
        }
        ViewGroup viewGroup2 = this.o;
        if (viewGroup2 == null) {
            return;
        }
        viewGroup2.setVisibility(8);
    }

    @Subscribe
    public final void onFollowPublishVideoEvent(C1024710cfC event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (getUserVisibleHint() && event.LIZ != null && !Intrinsics.areEqual(event.LJ, "FAMILIAR") && this.r) {
            C20223413xt c20223413xt = this.q;
            boolean zIsViewValid = isViewValid();
            if (c20223413xt.LIZLLL() && zIsViewValid) {
                AnonymousClass1417 anonymousClass1417 = c20223413xt.LIZLLL;
                if (anonymousClass1417 != null) {
                    anonymousClass1417.LJIIJ();
                }
                C20223413xt.LIZJ(c20223413xt.LIZ, "hide skylight and button");
            }
        }
    }

    @Subscribe
    public void onPublishStatusChanged(C16EX status) {
        Intrinsics.checkNotNullParameter(status, "status");
        if (status.LIZ == 2 && this.q.LIZLLL() && this.r && getUserVisibleHint()) {
            this.q.LIZIZ(isViewValid());
        }
    }

    @Subscribe
    public final void onDislikeAwemeEvent(C1351460lAD event) {
        String strCurrentShowTab;
        Intrinsics.checkNotNullParameter(event, "event");
        FragmentActivity fragmentActivityLJIILIIL = LJIILIIL();
        if (fragmentActivityLJIILIIL == null || event.LJ != fragmentActivityLJIILIIL.hashCode()) {
            return;
        }
        if (OptDrawLeakV1.LIZ("followSkylight") > 0) {
            IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
            String strCurrentShowTab2 = null;
            if (bottomTabAbility != null) {
                strCurrentShowTab = bottomTabAbility.currentShowTab();
            } else {
                strCurrentShowTab = null;
            }
            if (Intrinsics.areEqual(strCurrentShowTab, "homepage_home")) {
                ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
                if (topTabAbility != null) {
                    strCurrentShowTab2 = topTabAbility.currentShowTab();
                }
                if (!Intrinsics.areEqual(strCurrentShowTab2, "homepage_follow")) {
                    return;
                }
            } else {
                return;
            }
        }
        LJJ(!event.LIZ);
    }

    public final void LJIJJLI(boolean z) {
        boolean z2;
        C20267814Cb c20267814Cb;
        AnonymousClass1417 anonymousClass1417 = this.f9921m;
        if (anonymousClass1417 == null) {
            return;
        }
        if (this.r != z) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.r = z;
        if (z2) {
            SkyLightLiveAnimHelper.LIZJ = z;
            anonymousClass1417.LJIILJJIL.setCanPlaySkyLightAnimation(z);
        }
        if (SkyLightLiveAnimHelper.LIZIZ && !SkyLightLiveAnimHelper.LIZ().isRunning()) {
            SkyLightLiveAnimHelper.LIZIZ();
        }
        AnonymousClass1417 anonymousClass14172 = null;
        if (z) {
            if (FollowSkyLightUnreadDotUnderTakeStyle.LIZJ && C1022310cbK.LIZIZ(C142P.LJIJI)) {
                C376701Rq c376701Rq = MsgReachFrameConfigAB.LIZ;
                if (MsgReachFrameConfigAB.LIZIZ("homepage_follow", MsgReachTabType.TOP_TAB) || ((c20267814Cb = C142P.LJIJJ) != null && Intrinsics.areEqual(c20267814Cb.LJIIIIZZ, Boolean.TRUE))) {
                    C142P.LJIJI = null;
                    C142P.LJIJJ = null;
                    C202386140v c202386140v = this.l;
                    if (c202386140v == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mFollowSkylightViewModel");
                        c202386140v = null;
                    }
                    c202386140v.j.postValue(Unit.INSTANCE);
                }
            }
            C202385140u c202385140u = this.n;
            if (c202385140u == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mRefreshManager");
                c202385140u = null;
            }
            if (c202385140u.LIZ()) {
                LJIIIZ();
            }
            C20223413xt c20223413xt = this.q;
            boolean zIsViewValid = isViewValid();
            c20223413xt.getClass();
            if (IExternalService.Companion.getOrDefault$default(IExternalService.Companion, null, 1, null).publishService().isPublishing() && c20223413xt.LIZLLL()) {
                c20223413xt.LIZIZ(zIsViewValid);
            }
            AnonymousClass1417 anonymousClass14173 = this.f9921m;
            if (anonymousClass14173 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mSkyLightHelper");
            } else {
                anonymousClass14172 = anonymousClass14173;
            }
            anonymousClass14172.getClass();
            anonymousClass14172.LJIILJJIL.LJI("FollowPageState.ON_RESUME");
            return;
        }
        AnonymousClass1417 anonymousClass14174 = this.f9921m;
        if (anonymousClass14174 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSkyLightHelper");
        } else {
            anonymousClass14172 = anonymousClass14174;
        }
        anonymousClass14172.getClass();
        AnonymousClass1414.LIZ("FollowPageState.ON_PAUSE");
        anonymousClass14172.LJIILJJIL.LJFF();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v62, types: [android.view.View, java.lang.Object] */
    @Override // X.InterfaceC202376140l
    public final View LJJJIL(ViewGroup parent) throws Throwable {
        String str;
        ViewGroup viewGroup;
        FollowFeedDataContextImpl dataContext;
        Observable<Triple<IFollowLoadStateHook.Type, Boolean, RefreshTrigger>> observableLJ;
        Observable<Triple<IFollowLoadStateHook.Type, Boolean, RefreshTrigger>> observableDoOnNext;
        Disposable disposableSubscribe;
        FollowFeedDataContextImpl dataContext2;
        PublishSubject<FollowFeedListWrapper> publishSubject;
        Observable<FollowFeedListWrapper> observableDoOnNext2;
        Disposable disposableSubscribe2;
        C20206213v7 c20206213v7LIZIZ;
        Observable<Integer> observableLIZIZ;
        Observable<Integer> observableDoOnNext3;
        Disposable disposableSubscribe3;
        C20206213v7 c20206213v7LIZIZ2;
        Observable<Integer> observableLIZ;
        Observable<Integer> observableDoOnNext4;
        Disposable disposableSubscribe4;
        C20206113v6 c20206113v6LIZJ;
        Observable<Integer> observableLIZJ;
        Observable<Integer> observableDoOnNext5;
        Disposable disposableSubscribe5;
        C202386140v c202386140v;
        MutableLiveData<Boolean> mutableLiveData;
        C202386140v c202386140v2;
        MutableLiveData<Unit> mutableLiveData2;
        Intrinsics.checkNotNullParameter(parent, "parent");
        this.i = parent;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.izl);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.h = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.izb);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.j = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.e05);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.f = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        FragmentActivity fragmentActivityLJIILIIL = LJIILIIL();
        Intrinsics.checkNotNull(fragmentActivityLJIILIIL);
        this.l = C2255108lm.LIZ(fragmentActivityLJIILIIL);
        IFamiliarStoryService familiarStoryService = FamiliarFeedService.INSTANCE.getFamiliarStoryService();
        Fragment fragment = this.b;
        Intrinsics.checkNotNull(fragment);
        Fragment fragment2 = this.b;
        Intrinsics.checkNotNull(fragment2);
        this.g = familiarStoryService.LJIIL(fragment, fragment2, "homepage_follow");
        C202386140v c202386140v3 = this.l;
        if (c202386140v3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mFollowSkylightViewModel");
            c202386140v3 = null;
        }
        this.f9921m = new AnonymousClass1417(c202386140v3);
        this.n = new C202385140u(this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.izk);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.k = (LiveSkyLightTouchEventFrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        C20223413xt c20223413xt = this.q;
        AnonymousClass1417 anonymousClass1417 = this.f9921m;
        if (anonymousClass1417 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSkyLightHelper");
            anonymousClass1417 = null;
        }
        C202385140u c202385140u = this.n;
        if (c202385140u == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRefreshManager");
            c202385140u = null;
        }
        C202386140v c202386140v4 = this.l;
        if (c202386140v4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mFollowSkylightViewModel");
            c202386140v4 = null;
        }
        c20223413xt.LIZLLL = anonymousClass1417;
        c20223413xt.LIZJ = c202385140u;
        c20223413xt.LIZIZ = c202386140v4;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (C143X.LIZIZ(R.layout.__res_0x7f0d11c7)) {
            str = "nita_cache";
        } else {
            str = "nita";
        }
        View viewLIZ = C143X.LIZ(LJIILIIL(), R.layout.__res_0x7f0d11c7);
        if (viewLIZ == null) {
            viewLIZ = C2397141Ilx.LIZIZ.LJJLIIIJL(R.layout.__res_0x7f0d11c7);
            str = "follow_service";
        }
        if (viewLIZ == null) {
            FragmentActivity fragmentActivityLJIILIIL2 = LJIILIIL();
            Intrinsics.checkNotNull(fragmentActivityLJIILIIL2);
            LayoutInflater layoutInflaterFrom = LayoutInflater.from(fragmentActivityLJIILIIL2);
            ViewGroup viewGroup2 = this.i;
            if (viewGroup2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mFeedRootView");
                viewGroup2 = null;
            }
            ?? Com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, R.layout.__res_0x7f0d11c7, viewGroup2, true);
            Intrinsics.checkNotNull(Com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            str = "default";
            viewGroup = Com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        } else {
            ViewGroup viewGroup3 = this.i;
            ViewGroup viewGroup4 = viewGroup3;
            if (viewGroup3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mFeedRootView");
                viewGroup4 = null;
            }
            viewGroup4.addView(viewLIZ);
            viewGroup = viewGroup4;
        }
        ViewGroup viewGroup5 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.i7f);
        if (viewGroup5 != null) {
            this.o = viewGroup5;
            AnonymousClass1417 anonymousClass14172 = this.f9921m;
            if (anonymousClass14172 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mSkyLightHelper");
                anonymousClass14172 = null;
            }
            anonymousClass14172.getClass();
            anonymousClass14172.LJJ = new C0XW4(viewGroup5, new ALambdaS871S0100000_40(anonymousClass14172, 140), anonymousClass14172.LIZ);
        }
        C1233880i6Z.LIZ("sky_entrance_view_cost", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
        C1233880i6Z.LIZ("sky_entrance_view_from", str);
        final AnonymousClass1417 anonymousClass14173 = this.f9921m;
        if (anonymousClass14173 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSkyLightHelper");
            anonymousClass14173 = null;
        }
        FragmentActivity context = LJIILIIL();
        Intrinsics.checkNotNull(context);
        Fragment fragment3 = this.b;
        Intrinsics.checkNotNull(fragment3);
        C202385140u refreshManager = this.n;
        if (refreshManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRefreshManager");
            refreshManager = null;
        }
        anonymousClass14173.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fragment3, "fragment");
        Intrinsics.checkNotNullParameter(refreshManager, "refreshManager");
        anonymousClass14173.LIZIZ = this;
        AnonymousClass1412 anonymousClass1412 = anonymousClass14173.LJIILL;
        C202396141f c202396141f = new C202396141f(context, fragment3, anonymousClass14173);
        anonymousClass1412.getClass();
        anonymousClass1412.LJ = c202396141f;
        anonymousClass1412.LIZLLL = CollectionsKt__CollectionsKt.mutableListOf(anonymousClass1412.LIZ, anonymousClass1412.LIZIZ, anonymousClass1412.LIZJ);
        C141J.LIZ.getClass();
        if (C141J.LIZ()) {
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Iterator it = anonymousClass1412.LIZLLL.iterator();
            while (it.hasNext()) {
                C141R c141r = (C141R) it.next();
                Iterator it2 = c141r.LJIIJ().iterator();
                while (it2.hasNext()) {
                    linkedHashMap.put(it2.next(), c141r);
                }
            }
            Iterator it3 = SecType.LIZLLL.getValue().iterator();
            while (it3.hasNext()) {
                Object obj = linkedHashMap.get(it3.next());
                if (obj != null) {
                    linkedHashSet.add(obj);
                }
            }
            anonymousClass1412.LIZLLL = CollectionsKt___CollectionsKt.toMutableList((Collection) linkedHashSet);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("bizs size after sort: ");
            sb.append(anonymousClass1412.LIZLLL.size());
            Log.i("IBizConfig", StringBuilderCache.release(sb));
        }
        anonymousClass1412.LJFF.put(1, anonymousClass1412.LIZ);
        anonymousClass1412.LJFF.put(16, anonymousClass1412.LIZ);
        anonymousClass1412.LJFF.put(12, anonymousClass1412.LIZIZ);
        anonymousClass1412.LJFF.put(15, anonymousClass1412.LIZJ);
        for (C141R<Object> c141r2 : anonymousClass1412.LIZLLL) {
            Lazy<List<SecType>> lazy = SecType.LIZLLL;
            List<SecType> sectionTypes = c141r2.LJIIJ();
            Intrinsics.checkNotNullParameter(sectionTypes, "sectionTypes");
            SecType.LJ.addAll(sectionTypes);
            Iterator it4 = c141r2.LJIIJ().iterator();
            while (it4.hasNext()) {
                anonymousClass1412.LJI.put(it4.next(), c141r2);
            }
        }
        Iterator it5 = anonymousClass1412.LIZLLL.iterator();
        while (it5.hasNext()) {
            ((C141R) it5.next()).LJI(c202396141f);
        }
        C202386140v c202386140v5 = anonymousClass14173.LIZ;
        if (c202386140v5 != null) {
            c202386140v5.p = anonymousClass14173.LJIILL;
            c202386140v5.q = fragment3;
        }
        anonymousClass14173.LJ = new C141Q(anonymousClass14173, anonymousClass14173.LJIILL);
        FrameLayout frameLayout = this.h;
        if (frameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSkyLightTopContainer");
            frameLayout = null;
        }
        Intrinsics.checkNotNullExpressionValue(frameLayout, "getSkyLightTopContainer(...)");
        anonymousClass14173.LJFF = frameLayout;
        LiveSkyLightTouchEventFrameLayout liveSkyLightTouchEventFrameLayout = this.k;
        if (liveSkyLightTouchEventFrameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mFlContentContainer");
            liveSkyLightTouchEventFrameLayout = null;
        }
        Intrinsics.checkNotNullExpressionValue(liveSkyLightTouchEventFrameLayout, "getFlContentContainer(...)");
        anonymousClass14173.LJI = liveSkyLightTouchEventFrameLayout;
        ViewGroup viewGroupLJIJ = LJIJ();
        Intrinsics.checkNotNullExpressionValue(viewGroupLJIJ, "getOutContainer(...)");
        anonymousClass14173.LJII = viewGroupLJIJ;
        anonymousClass14173.LIZJ = this;
        anonymousClass14173.LIZLLL = refreshManager;
        anonymousClass14173.LJIILLIIL = fragment3;
        AnonymousClass1418 anonymousClass1418 = anonymousClass14173.LJIILJJIL;
        ViewGroup rootView = anonymousClass14173.LJFF;
        if (rootView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSkyLightTopContainer");
            rootView = null;
        }
        anonymousClass1418.getClass();
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        anonymousClass1418.a = new AnonymousClass1431(context);
        anonymousClass1418.b = rootView;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(rootView);
        Fragment fragment4 = anonymousClass14173.LJIILLIIL;
        if (fragment4 != null && (c202386140v2 = anonymousClass14173.LIZ) != null && (mutableLiveData2 = c202386140v2.n) != null) {
            mutableLiveData2.observe(fragment4, new C202387140w(new ALambdaS924S0100000_40(anonymousClass14173, 126)));
        }
        AnonymousClass1418 anonymousClass14182 = anonymousClass14173.LJIILJJIL;
        AnonymousClass1437 anonymousClass1437 = new AnonymousClass1437() { // from class: com.ss.android.ugc.aweme.feed.skylight.container.FollowLiveSkyLightHelper$setSkyLightCallBack$2
            @Override // X.AnonymousClass1437
            public final void LIZJ() {
                anonymousClass14173.LJIILJJIL(new FollowSkylightRefreshStatusAndAction(7), CollectionsKt__CollectionsKt.emptyList());
                C202385140u c202385140u2 = anonymousClass14173.LIZLLL;
                if (c202385140u2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mRefreshManager");
                    c202385140u2 = null;
                }
                c202385140u2.LIZIZ();
            }

            @Override // X.AnonymousClass1437
            public final boolean getUserVisibleHint() {
                C141C c141c = anonymousClass14173.LIZJ;
                if (c141c == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mSkyLightDep");
                    c141c = null;
                }
                return c141c.getUserVisibleHint();
            }

            @Override // X.AnonymousClass1437
            public final void onLoadMore() {
                C141A c141a = new C141A(new FollowSkylightRefreshStatusAndAction(9), null, null, anonymousClass14173.LIZ(), null, 0L, 222);
                AnonymousClass1417 anonymousClass14174 = anonymousClass14173;
                C141R<Object> c141r3 = anonymousClass14174.LJIILL.LJII;
                if (c141r3 == null) {
                    C141G.LIZ("cur paging biz is null!");
                    return;
                }
                ALambdaS263S0300000_40 aLambdaS263S0300000_40 = new ALambdaS263S0300000_40((C141R) c141r3, (C141R<Object>) anonymousClass14174, (AnonymousClass1417) c141a, (C141A) 12);
                ALambdaS871S0100000_40 aLambdaS871S0100000_40 = new ALambdaS871S0100000_40(anonymousClass14173, 141);
                C141Q c141q = anonymousClass14173.LJ;
                if (c141q == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mPresenter");
                    c141q = null;
                }
                c141q.LIZIZ(c141a, aLambdaS263S0300000_40, aLambdaS871S0100000_40);
            }

            @Override // X.AnonymousClass1437
            public final void LIZ(List<? extends C141Y> list, C141Y c141y) {
                C141D c141d = anonymousClass14173.LJJIIJ;
                if (c141d != null) {
                    c141d.LIZ("scroll_stop", list, c141y);
                }
            }

            @Override // X.AnonymousClass1437
            public final void LIZIZ(List<? extends C141Y> list, C141Y c141y) {
                C141D c141d = anonymousClass14173.LJJIIJ;
                if (c141d != null) {
                    c141d.LIZ("refresh", list, c141y);
                }
            }
        };
        anonymousClass14182.getClass();
        AnonymousClass1431 anonymousClass1431 = anonymousClass14182.a;
        if (anonymousClass1431 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mListView");
            anonymousClass1431 = null;
        }
        anonymousClass1431.setSkyLightClickCallBack(anonymousClass1437);
        Fragment fragment5 = anonymousClass14173.LJIILLIIL;
        if (fragment5 != null && (c202386140v = anonymousClass14173.LIZ) != null && (mutableLiveData = c202386140v.f) != null) {
            Intrinsics.checkNotNull(fragment5, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
            mutableLiveData.observe(fragment5, anonymousClass14173.LJJIII);
        }
        Fragment fragment6 = anonymousClass14173.LJIILLIIL;
        if (fragment6 != null) {
            C556160Lkp.LIZ.LJJJ(C08CP.LIZ(new ALambdaS897S0100000_13(fragment6, 165)), anonymousClass14173.LJJI);
        }
        EventBusWrapper.register(anonymousClass14173);
        AnonymousClass1417 anonymousClass14174 = this.f9921m;
        if (anonymousClass14174 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSkyLightHelper");
            anonymousClass14174 = null;
        }
        ViewGroup feedRootView = this.i;
        if (feedRootView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mFeedRootView");
            feedRootView = null;
        }
        anonymousClass14174.getClass();
        Intrinsics.checkNotNullParameter(feedRootView, "feedRootView");
        anonymousClass14174.LJIILIIL = new WeakReference<>(feedRootView);
        ViewGroup viewGroup6 = this.i;
        if (viewGroup6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mFeedRootView");
            viewGroup6 = null;
        }
        viewGroup6.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#121212"));
        AnonymousClass1417 anonymousClass14175 = this.f9921m;
        if (anonymousClass14175 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSkyLightHelper");
            anonymousClass14175 = null;
        }
        FrameLayout topContainer = this.h;
        if (topContainer == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSkyLightTopContainer");
            topContainer = null;
        }
        anonymousClass14175.getClass();
        Intrinsics.checkNotNullParameter(topContainer, "topContainer");
        topContainer.setPadding(topContainer.getPaddingLeft(), UnitUtils.dp2px(50.0d) + ScreenUtils.getStatusBarHeight(), topContainer.getPaddingRight(), topContainer.getPaddingBottom());
        LiveSkyLightTouchEventFrameLayout liveSkyLightTouchEventFrameLayout2 = this.k;
        if (liveSkyLightTouchEventFrameLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mFlContentContainer");
            liveSkyLightTouchEventFrameLayout2 = null;
        }
        liveSkyLightTouchEventFrameLayout2.setScrollPredicate(new ALambdaS977S0100000_40(this, 11));
        LiveSkyLightTouchEventFrameLayout liveSkyLightTouchEventFrameLayout3 = this.k;
        if (liveSkyLightTouchEventFrameLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mFlContentContainer");
            liveSkyLightTouchEventFrameLayout3 = null;
        }
        liveSkyLightTouchEventFrameLayout3.setCallBack(new ALambdaS977S0100000_40(this, 12));
        this.q.LJ(LJIILIIL(), new FollowSkylightRefreshStatusAndAction(1), false);
        InterfaceC20137713k4 interfaceC20137713k4LJIIZILJ = LJIIZILJ();
        if (interfaceC20137713k4LJIIZILJ != null && (c20206113v6LIZJ = interfaceC20137713k4LJIIZILJ.LIZJ()) != null && (observableLIZJ = c20206113v6LIZJ.LIZJ()) != null && (observableDoOnNext5 = observableLIZJ.doOnNext(new AConsumerS127S0100000_40((Function1) new ALambdaS924S0100000_40(this, 93), 39))) != null && (disposableSubscribe5 = observableDoOnNext5.subscribe()) != null) {
            this.p.add(disposableSubscribe5);
        }
        InterfaceC20137713k4 interfaceC20137713k4LJIIZILJ2 = LJIIZILJ();
        if (interfaceC20137713k4LJIIZILJ2 != null && (c20206213v7LIZIZ2 = interfaceC20137713k4LJIIZILJ2.LIZIZ()) != null && (observableLIZ = c20206213v7LIZIZ2.LIZ()) != null && (observableDoOnNext4 = observableLIZ.doOnNext(new AConsumerS127S0100000_40((Function1) new ALambdaS924S0100000_40(this, 94), 39))) != null && (disposableSubscribe4 = observableDoOnNext4.subscribe()) != null) {
            this.p.add(disposableSubscribe4);
        }
        InterfaceC20137713k4 interfaceC20137713k4LJIIZILJ3 = LJIIZILJ();
        if (interfaceC20137713k4LJIIZILJ3 != null && (c20206213v7LIZIZ = interfaceC20137713k4LJIIZILJ3.LIZIZ()) != null && (observableLIZIZ = c20206213v7LIZIZ.LIZIZ()) != null && (observableDoOnNext3 = observableLIZIZ.doOnNext(new AConsumerS127S0100000_40((Function1) new ALambdaS924S0100000_40(this, 95), 39))) != null && (disposableSubscribe3 = observableDoOnNext3.subscribe()) != null) {
            this.p.add(disposableSubscribe3);
        }
        InterfaceC20137713k4 interfaceC20137713k4LJIIZILJ4 = LJIIZILJ();
        if (interfaceC20137713k4LJIIZILJ4 != null && (dataContext2 = interfaceC20137713k4LJIIZILJ4.getDataContext()) != null && (publishSubject = dataContext2.LIZIZ) != null && (observableDoOnNext2 = publishSubject.doOnNext(new AConsumerS127S0100000_40((Function1) new ALambdaS924S0100000_40(this, 96), 39))) != null && (disposableSubscribe2 = observableDoOnNext2.subscribe()) != null) {
            this.p.add(disposableSubscribe2);
        }
        InterfaceC20137713k4 interfaceC20137713k4LJIIZILJ5 = LJIIZILJ();
        if (interfaceC20137713k4LJIIZILJ5 != null && (dataContext = interfaceC20137713k4LJIIZILJ5.getDataContext()) != null && (observableLJ = dataContext.LJ()) != null && (observableDoOnNext = observableLJ.doOnNext(new AConsumerS127S0100000_40((Function1) new ALambdaS924S0100000_40(this, 97), 39))) != null && (disposableSubscribe = observableDoOnNext.subscribe()) != null) {
            this.p.add(disposableSubscribe);
        }
        Fragment fragment7 = this.b;
        if (fragment7 != null) {
            CleanModeServiceImpl.LJJIIJ().observeHolderClean(fragment7, "homepage_follow", new AObjectS177S0100000_40(this, 41));
        }
        FrameLayout frameLayout2 = this.h;
        if (frameLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mSkyLightTopContainer");
            return null;
        }
        return frameLayout2;
    }

    @Override // com.ss.android.ugc.aweme.feed.pioneer.abs.AbsFollowPageComponent
    public final void LJIILL(int i, Bundle bundle, C039G c039g) {
        Boolean bool;
        AnonymousClass1417 anonymousClass1417;
        Boolean bool2;
        Boolean bool3;
        C141Q c141q = null;
        View view = null;
        FrameLayout frameLayout = null;
        AnonymousClass1417 anonymousClass14172 = null;
        AnonymousClass1417 anonymousClass14173 = null;
        if (i == 201) {
            C565630M0g c565630M0g = AbstractC21647719h2.w;
            FragmentActivity fragmentActivityLJIILIIL = LJIILIIL();
            Intrinsics.checkNotNull(fragmentActivityLJIILIIL);
            c565630M0g.getClass();
            C565630M0g.LIZ(fragmentActivityLJIILIIL);
            FrameLayout frameLayout2 = this.h;
            if (frameLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mSkyLightTopContainer");
                frameLayout2 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(frameLayout2.getViewTreeObserver(), this.f9922t);
            View view2 = this.f;
            if (view2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mFeedContainerMask");
            } else {
                view = view2;
            }
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.140z
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJIL();
                }
            });
            EventBusWrapper.register(this);
            return;
        }
        if (i == 202) {
            FrameLayout frameLayout3 = this.h;
            if (frameLayout3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mSkyLightTopContainer");
            } else {
                frameLayout = frameLayout3;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(frameLayout.getViewTreeObserver(), this.f9922t);
            return;
        }
        if (i == 203) {
            LJIJJLI(true);
            AnonymousClass1417 anonymousClass14174 = this.f9921m;
            if (anonymousClass14174 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mSkyLightHelper");
            } else {
                anonymousClass14172 = anonymousClass14174;
            }
            anonymousClass14172.getClass();
            Set<C143N> set = SkyLightLiveAnimHelper.LIZ;
            ILiveService liveService = TTLiveService.getLiveService();
            if (liveService != null && (bool3 = (Boolean) liveService.getLiveSettingValue("live_unnecessary_anim_optimize_enable", Boolean.FALSE)) != null && bool3.booleanValue()) {
                if (anonymousClass14172.LJIJ) {
                    anonymousClass14172.LJIILJJIL.LJIIJJI();
                    anonymousClass14172.LJIJ = false;
                }
                if (anonymousClass14172.LJIJI) {
                    SkyLightLiveAnimHelper.LIZIZ();
                    anonymousClass14172.LJIJI = false;
                    return;
                }
                return;
            }
            return;
        }
        if (i == 204) {
            AnonymousClass1417 anonymousClass14175 = this.f9921m;
            if (anonymousClass14175 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mSkyLightHelper");
                anonymousClass14175 = null;
            }
            anonymousClass14175.getClass();
            Set<C143N> set2 = SkyLightLiveAnimHelper.LIZ;
            ILiveService liveService2 = TTLiveService.getLiveService();
            if (liveService2 != null && (bool2 = (Boolean) liveService2.getLiveSettingValue("live_unnecessary_anim_optimize_enable", Boolean.FALSE)) != null && bool2.booleanValue()) {
                if (anonymousClass14175.LJIILJJIL.LIZLLL()) {
                    anonymousClass14175.LJIILJJIL.LIZ();
                    anonymousClass14175.LJIJ = true;
                }
                if (SkyLightLiveAnimHelper.LIZ().isRunning()) {
                    SkyLightLiveAnimHelper.LIZ().cancel();
                    SkyLightLiveAnimHelper.LIZIZ = false;
                    anonymousClass14175.LJIJI = true;
                }
            }
            AnonymousClass1417 anonymousClass14176 = this.f9921m;
            if (anonymousClass14176 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mSkyLightHelper");
            } else {
                anonymousClass14173 = anonymousClass14176;
            }
            anonymousClass14173.getClass();
            AnonymousClass1414.LIZ("FollowPageState.ON_STOP");
            anonymousClass14173.LJIILJJIL.LJFF();
            return;
        }
        if (i == 205) {
            AnonymousClass1417 anonymousClass14177 = this.f9921m;
            if (anonymousClass14177 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mSkyLightHelper");
                anonymousClass14177 = null;
            }
            anonymousClass14177.LJIILJJIL.LJ();
            C141Q c141q2 = anonymousClass14177.LJ;
            if (c141q2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mPresenter");
            } else {
                c141q = c141q2;
            }
            C141I c141i = c141q.LIZJ;
            if (c141i != null) {
                c141i.LIZLLL.dispose();
            }
            EventBusWrapper.unregister(anonymousClass14177);
            Iterator<T> it = anonymousClass14177.LJIILL.LIZLLL.iterator();
            while (it.hasNext()) {
                ((C141R) it.next()).LIZLLL();
            }
            this.p.dispose();
            EventBusWrapper.unregister(this);
            return;
        }
        if (i == 206) {
            LJIJJLI(false);
            return;
        }
        if (i == 207) {
            LJIJJLI(true);
            return;
        }
        if (i == 208) {
            LJIJJLI(false);
            return;
        }
        if (i == 209 && (c039g instanceof C20206313v8) && (bool = ((C20206313v8) c039g).LIZ) != null && (anonymousClass1417 = this.f9921m) != null && bool.booleanValue() && !anonymousClass1417.LJJIFFI) {
            anonymousClass1417.LJJIFFI = true;
            if (anonymousClass1417.LJIL) {
                anonymousClass1417.LJIIZILJ = System.currentTimeMillis();
                SkyLightLogger.LIZLLL(0, 0, "auto_show", anonymousClass1417.LJIIJ);
                anonymousClass1417.LJIILJJIL.LJIIJ();
            }
        }
    }
}
