package com.ss.android.ugc.aweme.sidebar;

import X.AbstractC21647719h2;
import X.C0K7Y;
import X.C0USV;
import X.C0XF5;
import X.C0XG6;
import X.C0XGE;
import X.C0XGF;
import X.C0XHA;
import X.C0XHH;
import X.C0XHP;
import X.C0XJ6;
import X.C0XJZ;
import X.C0XOP;
import X.C0XOT;
import X.C0XOV;
import X.C0XOW;
import X.C0XP3;
import X.C0XP9;
import X.C0XPC;
import X.C0XPL;
import X.C0XR4;
import X.C0XR7;
import X.C0XR8;
import X.C0XR9;
import X.C0XRA;
import X.C0XRS;
import X.C0XRT;
import X.C0XRW;
import X.C0XRZ;
import X.C0XT5;
import X.C1241530iIu;
import X.C1BN0;
import X.C1BQX;
import X.C1BUW;
import X.C20092213cj;
import X.C2207311BKk;
import X.C2264731Dds;
import X.C347330Dcm;
import X.C395330FVg;
import X.C565630M0g;
import X.C788130Up6;
import X.C849830XFi;
import X.C849850XFk;
import X.C849890XFo;
import X.C852320XOx;
import X.C852620XQb;
import X.C852640XQd;
import X.C852740XQn;
import X.C852830XQw;
import X.C852940XRh;
import X.C852950XRi;
import X.C852960XRj;
import X.C852970XRk;
import X.C852990XRm;
import X.C853040XRr;
import X.C853070XRu;
import X.C853200XSh;
import X.C853320XSt;
import X.C868130Xuq;
import X.InterfaceC2208891BQm;
import X.InterfaceC829820Wa9;
import X.InterfaceC852380XPd;
import X.InterfaceC852610XQa;
import X.InterfaceC858790Xfm;
import X.RunnableC852820XQv;
import Y.ACListenerS57S0100000_20;
import Y.AConsumerS107S0100000_20;
import Y.AConsumerS77S1200000_20;
import Y.AOSubscribeS86S1100000_20;
import Y.AObjectS158S0100000_20;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.Window;
import android.view.accessibility.AccessibilityEvent;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProviders;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageShowParams;
import com.bytedance.crash.Ensure;
import com.bytedance.dux.drawable.DoubleColorBallAnimationView;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.nita.Nita;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.ability.IMFPageAbility;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.base.ui.CommonPageFragment;
import com.ss.android.ugc.aweme.base.ui.ScrollableViewPager;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.homepage.api.CombineRequestScene;
import com.ss.android.ugc.aweme.homepage.operation.business.SideBarOfflineBizType;
import com.ss.android.ugc.aweme.homepage.touch.IMsgReachSideBarEntranceService;
import com.ss.android.ugc.aweme.homepage.ui.view.MainScrollableViewPager;
import com.ss.android.ugc.aweme.im.sdk.providedservices.IMCoreService;
import com.ss.android.ugc.aweme.main.base.IScrollSwitchAbility;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.service.BootHomeStyleService;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.sidebar.HomeSideBarDataViewModel;
import com.ss.android.ugc.aweme.sidebar.HomeSideBarFragmentV2;
import com.ss.android.ugc.aweme.sidebar.SideBarMobHelper;
import com.ss.android.ugc.aweme.sidebar.SideBarNestedScrollView;
import com.ss.android.ugc.aweme.sidebar.api.SideBarDataExecutor;
import com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent;
import com.ss.android.ugc.aweme.sidebar.entrance.HomeSideBarContainerViewModel;
import com.ss.android.ugc.aweme.sidebar.mob.SideBarMonitorHelper;
import com.ss.android.ugc.aweme.sidebar.perfmonitor.SideBarCellCompoCostPerfMonitor;
import com.ss.android.ugc.aweme.sidebar.setting.HomeSideBarDarkBgSetting;
import com.ss.android.ugc.aweme.sidebar.setting.HomeSideBarFrameSyncOpt;
import com.ss.android.ugc.aweme.sidebar.setting.HomeSideBarScrollHotAreaExper;
import com.ss.android.ugc.aweme.sidebar.setting.HomeSideBarUiStyle;
import com.ss.android.ugc.aweme.sidebar.setting.SideBarAfterAnimShowBubbleEnableExp;
import com.ss.android.ugc.aweme.sidebar.setting.SideBarCombineRequestIntervalSettings;
import com.ss.android.ugc.aweme.sidebar.setting.SideBarFirstFrameTaskDelay;
import com.ss.android.ugc.aweme.sidebar.setting.SideBarLoadOptV1AB;
import com.ss.android.ugc.aweme.sidebar.setting.SideBarPreloadThresholdAB;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.NavigationBarUtil;
import com.ss.android.ugc.aweme.views.CheckHiddenFrameLayout;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.AFLambdaS378S0000000_20;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes14.dex */
public final class HomeSideBarFragmentV2 extends AbsHomeSideBarFragment implements ViewPager.OnPageChangeListener, InterfaceC858790Xfm {
    public HomeSideBarDataViewModel A;
    public C0XRT B;
    public boolean C1;
    public View D;
    public LinearLayout E;
    public ConstraintLayout F;
    public View G;
    public DoubleColorBallAnimationView H;
    public C0XOW H1;
    public boolean I;
    public int K;
    public boolean L0;
    public boolean M;
    public boolean N;

    /* renamed from: O, reason: collision with root package name */
    public boolean f12656O;
    public volatile boolean P;
    public boolean P0;
    public SideBarNestedScrollView S;
    public ViewGroup T;
    public boolean U;
    public boolean V;
    public final Lazy V0;
    public AObjectS158S0100000_20 W;

    /* renamed from: X, reason: collision with root package name */
    public float f12657X;

    /* renamed from: Y, reason: collision with root package name */
    public MainScrollableViewPager f12658Y;
    public long Z;
    public final Lazy b1;
    public final Lazy g1;
    public final Lazy p1;
    public C868130Xuq u1;
    public C0XRS v1;
    public boolean x1;
    public C0XGF y;
    public C0XR4 y1;
    public HomeSideBarContainerViewModel z;
    public final C0XG6 x = new C0XG6();
    public final CompositeDisposable C = new CompositeDisposable();

    /* renamed from: J, reason: collision with root package name */
    public final Lazy f12655J = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(588));
    public String L = "";
    public final Object Q = new Object();
    public boolean R = true;
    public final C0XR7 H0 = new C0XR7();

    @Override // X.InterfaceC853080XRv
    public final boolean A6() {
        throw null;
    }

    @Override // com.ss.android.ugc.aweme.sidebar.AbsHomeSideBarFragment, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/sidebar/HomeSideBarFragmentV2";
    }

    @Override // com.ss.android.ugc.aweme.sidebar.AbsHomeSideBarFragment, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "HomeSideBarFragmentV2";
    }

    @Override // X.InterfaceC1853410yDo
    public final String getTetrisPageName() {
        return "page_side_bar";
    }

    @Override // X.InterfaceC853080XRv
    public final SideBarNestedScrollView A2() {
        return this.S;
    }

    @Override // com.ss.android.ugc.aweme.sidebar.AbsHomeSideBarFragment
    public final String getEnterMethod() {
        return this.c;
    }

    @Override // X.InterfaceC858790Xfm
    public final boolean SU() {
        return C0XT5.LIZ();
    }

    @Override // X.InterfaceC853080XRv
    public final Bitmap Yw() {
        View view = this.D;
        if (view != null) {
            return C347330Dcm.LIZ(view);
        }
        return null;
    }

    @Override // X.InterfaceC853080XRv
    public final int Z3() {
        View view = this.D;
        if (view != null) {
            return view.getWidth();
        }
        return 0;
    }

    @Override // X.InterfaceC853080XRv
    public final int pi() {
        return ((Number) this.v.getValue()).intValue();
    }

    @Override // com.ss.android.ugc.aweme.sidebar.AbsHomeSideBarFragment
    public final String uV() {
        String str = this.k;
        if (str.length() == 0) {
            return this.d;
        }
        return str;
    }

    public final void AV() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            this.H0.LIZ(activity);
        }
        HomeSideBarContainerViewModel homeSideBarContainerViewModel = this.z;
        if (homeSideBarContainerViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sideBarViewModel");
            homeSideBarContainerViewModel = null;
        }
        C0XPC c0xpcBl1 = homeSideBarContainerViewModel.bl1();
        if (c0xpcBl1 != null) {
            BV(c0xpcBl1);
        }
    }

    public final void JV() {
        if (this.U) {
            BaseSideBarCellComponent baseSideBarCellComponentLIZIZ = this.x.LIZIZ("more_function_page");
            if (baseSideBarCellComponentLIZIZ != null) {
                baseSideBarCellComponentLIZIZ.LJIIJJI();
            }
        } else {
            this.x.LJIIJJI();
        }
        this.V = false;
    }

    @Override // X.InterfaceC853080XRv
    public final void Y1() {
        C1BQX.LIZIZ.LIZLLL("HomeSideBarFragV2", "preFetch call");
        SideBarDataExecutor.LIZ(new Runnable() { // from class: X.0XQx
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                HomeSideBarContainerViewModel homeSideBarContainerViewModel = this.a.z;
                HomeSideBarContainerViewModel homeSideBarContainerViewModel2 = null;
                if (homeSideBarContainerViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("sideBarViewModel");
                    homeSideBarContainerViewModel = null;
                }
                C0XPC c0xpcBl1 = homeSideBarContainerViewModel.bl1();
                if (c0xpcBl1 != null) {
                    this.a.BV(c0xpcBl1);
                }
                if (!this.a.isDestroyed()) {
                    HomeSideBarDataViewModel homeSideBarDataViewModel = this.a.A;
                    if (homeSideBarDataViewModel == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("sideBarDataViewModel");
                        homeSideBarDataViewModel = null;
                    }
                    HomeSideBarContainerViewModel homeSideBarContainerViewModel3 = this.a.z;
                    if (homeSideBarContainerViewModel3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("sideBarViewModel");
                    } else {
                        homeSideBarContainerViewModel2 = homeSideBarContainerViewModel3;
                    }
                    homeSideBarDataViewModel.Yk1(homeSideBarContainerViewModel2.h, this.a.R);
                    this.a.R = false;
                    return;
                }
                C0XOO.LIZ();
            }
        });
    }

    public final void wV() {
        C0XRZ c0xrz;
        if (!this.U) {
            this.x.LJIIL();
        }
        LifecycleOwner lifecycleOwnerLIZIZ = this.x.LIZIZ("more_function_page");
        if ((lifecycleOwnerLIZIZ instanceof C0XRZ) && (c0xrz = (C0XRZ) lifecycleOwnerLIZIZ) != null) {
            c0xrz.LJIIL();
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        if (C0XJZ.LIZJ > 0) {
            C0XJZ.LIZLLL = SystemClock.elapsedRealtime() - C0XJZ.LIZJ;
            C0XJZ.LIZJ = SystemClock.elapsedRealtime();
        }
        if (this.P0) {
            JV();
        }
        C0XR9 c0xr9LIZJ = C852830XQw.LIZJ();
        if (c0xr9LIZJ != null) {
            c0xr9LIZJ.LIZ();
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        if (C0XJZ.LIZJ > 0) {
            C0XJZ.LIZJ = SystemClock.elapsedRealtime();
        }
        IV();
        C0XOW c0xow = this.H1;
        this.H1 = null;
        if (c0xow != null) {
            SideBarMobHelper.LJFF(System.currentTimeMillis() - c0xow.LJI, c0xow.LIZ, c0xow.LIZJ, c0xow.LIZLLL, c0xow.LJ, c0xow.LJFF);
        }
    }

    @Override // X.InterfaceC853080XRv
    public final ViewGroup x3() {
        KeyEvent.Callback callbackInflate;
        ViewStub viewStub;
        if (this.T == null) {
            View view = getView();
            ViewGroup viewGroup = null;
            if (view != null && (viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.rkb)) != null) {
                callbackInflate = viewStub.inflate();
            } else {
                callbackInflate = null;
            }
            if (callbackInflate instanceof ViewGroup) {
                viewGroup = (ViewGroup) callbackInflate;
            }
            this.T = viewGroup;
        }
        return this.T;
    }

    public final void IV() {
        if (this.P0 && isResumed()) {
            if (SideBarLoadOptV1AB.LIZIZ()) {
                MV();
            }
            C395330FVg c395330FVgLIZIZ = C852830XQw.LIZIZ();
            if (c395330FVgLIZIZ != null) {
                c395330FVgLIZIZ.LIZJ("dispatch_component_show");
            }
            this.V = true;
            if (this.U) {
                BaseSideBarCellComponent baseSideBarCellComponentLIZIZ = this.x.LIZIZ("more_function_page");
                if (baseSideBarCellComponentLIZIZ != null) {
                    baseSideBarCellComponentLIZIZ.LJIJ();
                }
            } else {
                this.x.LJIJ();
            }
            C395330FVg c395330FVgLIZIZ2 = C852830XQw.LIZIZ();
            if (c395330FVgLIZIZ2 != null) {
                c395330FVgLIZIZ2.LIZIZ("dispatch_component_show");
            }
            ThreadUtils.runOnUiThread((Runnable) this.b1.getValue());
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        C868130Xuq c868130Xuq = this.u1;
        if (c868130Xuq != null) {
            C20092213cj.b.LJI(c868130Xuq);
        }
        C0XRT c0xrt = null;
        this.u1 = null;
        C0XRS c0xrs = this.v1;
        if (c0xrs != null) {
            ThreadUtils.LIZ(c0xrs);
        }
        this.v1 = null;
        this.K = 0;
        this.L = "";
        EzHomePage.INSTANCE.clearHomeSideBarLifecycleOwner(this);
        this.C.dispose();
        this.x.LJIIIZ();
        this.x.LIZJ();
        HomeSideBarServiceProxy homeSideBarServiceProxy = HomeSideBarServiceProxy.INSTANCE;
        C0XRT c0xrt2 = this.B;
        if (c0xrt2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("homeSideBarAbility");
        } else {
            c0xrt = c0xrt2;
        }
        homeSideBarServiceProxy.notifySideBarAbilityEnable(false, c0xrt);
        homeSideBarServiceProxy.onSideBarPageDestroy();
        EventBusWrapper.unregister(this);
        InterfaceC852610XQa interfaceC852610XQaLIZLLL = C853320XSt.LIZIZ.LIZLLL("homepage");
        if (interfaceC852610XQaLIZLLL != null) {
            interfaceC852610XQaLIZLLL.LIZLLL((C852620XQb) this.g1.getValue());
        }
        C852740XQn c852740XQn = C852740XQn.LIZIZ;
        if (c852740XQn.isEnable()) {
            c852740XQn.LIZ((C852640XQd) this.p1.getValue());
        }
        ((LinkedHashMap) C852830XQw.LIZIZ).clear();
        C0XJ6 c0xj6 = C0XJ6.LIZ;
        C0XJ6.LJFF();
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        View view;
        ViewGroup viewGroup;
        super.onDestroyView();
        View view2 = this.G;
        if (view2 != null) {
            CommonPageFragment commonPageFragmentDl1 = getScrollStateManager().dl1("page_feed");
            if (commonPageFragmentDl1 != null) {
                view = commonPageFragmentDl1.getView();
            } else {
                view = null;
            }
            if ((view instanceof ViewGroup) && (viewGroup = (ViewGroup) view) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view2);
            }
        }
        xV();
        this.f12656O = false;
        this.y1 = null;
        C0XRW iHomePageRecyclePitayaAbility = EzHomePage.getIHomePageRecyclePitayaAbility();
        if (iHomePageRecyclePitayaAbility != null) {
            iHomePageRecyclePitayaAbility.dn0(null);
        }
        MainScrollableViewPager mainScrollableViewPager = this.f12658Y;
        if (mainScrollableViewPager != null) {
            mainScrollableViewPager.LJJIJLIJ(this);
        }
        MainScrollableViewPager mainScrollableViewPager2 = this.f12658Y;
        if (mainScrollableViewPager2 != null) {
            ((ArrayList) mainScrollableViewPager2.P4).remove(this.V0.getValue());
        }
        this.C1 = true;
    }

    public final void xV() {
        C1BN0 mPFTabChangeAbility;
        C0XGF c0xgf = this.y;
        if (c0xgf != null) {
            C0XGE c0xge = c0xgf.LIZIZ;
            if (c0xge != null && (mPFTabChangeAbility = EzHomePage.getMPFTabChangeAbility(null)) != null) {
                mPFTabChangeAbility.zM0(c0xge, "root");
            }
            c0xgf.LIZIZ = null;
            c0xgf.LIZJ = null;
            c0xgf.LIZLLL = null;
            c0xgf.LJFF = false;
        }
        this.y = null;
        this.x.LJII();
        LinearLayout linearLayout = this.E;
        if (linearLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(linearLayout);
        }
        ConstraintLayout constraintLayout = this.F;
        if (constraintLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(constraintLayout);
        }
        this.N = false;
        ((LinkedHashMap) C849890XFo.LIZ).clear();
        ((LinkedHashMap) C849890XFo.LIZIZ).clear();
        C849890XFo.LIZJ.clear();
    }

    public HomeSideBarFragmentV2() {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.V0 = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS851S0100000_20(this, 706));
        this.b1 = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS851S0100000_20(this, 704));
        this.g1 = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 707));
        this.p1 = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 705));
        if (C0XT5.LIZ()) {
            BootHomeStyleService.LIZ.getClass();
            BootHomeStyleService.Companion.LIZ().LJIILIIL(new Runnable() { // from class: X.0XPb
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0XPa
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            LifecycleOwner mainActivityLifecycleOwner = EzHomePage.INSTANCE.getMainActivityLifecycleOwner();
                            if (mainActivityLifecycleOwner != null) {
                                C788130Up6.LIZ.getClass();
                                IScrollSwitchAbility iScrollSwitchAbility = (IScrollSwitchAbility) C788130Up6.LJFF(IScrollSwitchAbility.class, mainActivityLifecycleOwner);
                                if (iScrollSwitchAbility != null) {
                                    iScrollSwitchAbility.g41("page_side_bar");
                                } else {
                                    C1BQX.LIZIZ.LIZ("HomeSideBarFragV2", "get IScrollSwitchAbility null");
                                }
                            }
                        }
                    });
                }
            }, "side");
        }
    }

    /* JADX WARN: Type inference failed for: r0v16, types: [X.0XR4] */
    public final void zV() {
        FragmentActivity activity;
        FragmentActivity activity2;
        if (this.x1) {
            return;
        }
        C1BQX c1bqx = C1BQX.LIZIZ;
        c1bqx.LIZLLL("HomeSideBarFragV2", "doOnRenderFirstFrame call");
        this.x1 = true;
        C868130Xuq c868130Xuq = this.u1;
        if (c868130Xuq != null) {
            C20092213cj.b.LJI(c868130Xuq);
        }
        this.u1 = null;
        C0XRS c0xrs = this.v1;
        if (c0xrs != null) {
            ThreadUtils.LIZ(c0xrs);
        }
        this.v1 = null;
        if (SideBarLoadOptV1AB.LIZ() || SideBarLoadOptV1AB.LIZLLL()) {
            ThreadUtils.LIZJ(((Number) SideBarFirstFrameTaskDelay.LIZ.getValue()).longValue() - 1000, new Runnable() { // from class: X.0XRC
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ExecutorService backgroundExecutor = ThreadPoolHelper.getBackgroundExecutor();
                    final HomeSideBarFragmentV2 homeSideBarFragmentV2 = this.a;
                    backgroundExecutor.submit(new Runnable() { // from class: X.0XQp
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            HomeSideBarFragmentV2 homeSideBarFragmentV22 = homeSideBarFragmentV2;
                            if (!homeSideBarFragmentV22.s && !homeSideBarFragmentV22.isDestroyed()) {
                                FragmentActivity activity3 = homeSideBarFragmentV2.getActivity();
                                if (activity3 != null && activity3.isFinishing()) {
                                    return;
                                }
                                FragmentActivity activity4 = homeSideBarFragmentV2.getActivity();
                                if (activity4 != null && activity4.isDestroyed()) {
                                    return;
                                }
                                if (SideBarLoadOptV1AB.LIZLLL()) {
                                    if (System.currentTimeMillis() - ((Keva) homeSideBarFragmentV2.f12655J.getValue()).getLong("LAST_OPEN_TIME", 0L) > ((Number) SideBarPreloadThresholdAB.LIZ.getValue()).intValue() * 86400000) {
                                        return;
                                    }
                                    homeSideBarFragmentV2.AV();
                                    return;
                                }
                                if (!SideBarLoadOptV1AB.LIZ()) {
                                    return;
                                }
                                homeSideBarFragmentV2.AV();
                            }
                        }
                    });
                }
            });
        }
        if (this.C1 || isDestroyed() || getActivity() == null || (((activity = getActivity()) != null && activity.isFinishing()) || ((activity2 = getActivity()) != null && activity2.isDestroyed()))) {
            c1bqx.LIZLLL("HomeSideBarFragV2", "fragment or activity destroyed, not registerMemoryClean");
            return;
        }
        if (this.y1 == null) {
            this.y1 = new InterfaceC2208891BQm() { // from class: X.0XR4
                @Override // X.InterfaceC2208891BQm
                public final void LIZ() {
                }

                @Override // X.InterfaceC2208891BQm
                public final void LIZIZ(final Function1<? super Boolean, Unit> recycleResult) {
                    Intrinsics.checkNotNullParameter(recycleResult, "recycleResult");
                    C1BQX.LIZIZ.LIZLLL("HomeSideBarFragV2", "onSideBarRecycle call");
                    final HomeSideBarFragmentV2 homeSideBarFragmentV2 = this.LIZ;
                    ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0XQy
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            HomeSideBarFragmentV2 homeSideBarFragmentV22 = homeSideBarFragmentV2;
                            if (!homeSideBarFragmentV22.s && !homeSideBarFragmentV22.C1) {
                                homeSideBarFragmentV22.KV("SideBarRecycle");
                                recycleResult.invoke(Boolean.TRUE);
                                return;
                            }
                            C1BQX c1bqx2 = C1BQX.LIZIZ;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("onSideBarRecycle not run. sideBarOpening: ");
                            sb.append(homeSideBarFragmentV2.s);
                            sb.append(", onDestroyViewCalled: ");
                            sb.append(homeSideBarFragmentV2.C1);
                            c1bqx2.LIZLLL("HomeSideBarFragV2", StringBuilderCache.release(sb));
                            recycleResult.invoke(Boolean.FALSE);
                        }
                    });
                }
            };
        }
        C0XRW iHomePageRecyclePitayaAbility = EzHomePage.getIHomePageRecyclePitayaAbility();
        if (iHomePageRecyclePitayaAbility == null) {
            return;
        }
        iHomePageRecyclePitayaAbility.dn0(this.y1);
    }

    public final void MV() {
        String strLIZIZ;
        final View viewLJJ;
        List<C849850XFk> listLJI;
        C849850XFk c849850XFk;
        List<C0XHP> listLIZJ;
        C0XHP c0xhp;
        final View view;
        ViewGroup viewGroup;
        if (this.G == null && getContext() != null) {
            View view2 = new View(getContext());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, new FrameLayout.LayoutParams(-1, -1));
            view2.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(view2.getContext(), R.color.__res_0x7f060261));
            view2.setTag("home_sidebar");
            view2.setImportantForAccessibility(1);
            view2.setContentDescription(view2.getContext().getString(R.string.__res_0x7f113959));
            this.G = view2;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS57S0100000_20(this, 173));
            View view3 = this.G;
            if (view3 != null) {
                view3.setVisibility(8);
            }
            View view4 = this.G;
            if (view4 != null) {
                view4.setAlpha(0.0f);
            }
            CommonPageFragment commonPageFragmentDl1 = getScrollStateManager().dl1("page_feed");
            if (commonPageFragmentDl1 != null) {
                view = commonPageFragmentDl1.getView();
            } else {
                view = null;
            }
            if ((view instanceof ViewGroup) && (viewGroup = (ViewGroup) view) != null) {
                viewGroup.addView(this.G);
            }
            View view5 = this.G;
            if (view5 != null) {
                ViewCompat.setAccessibilityDelegate(view5, new AccessibilityDelegateCompat() { // from class: X.0XQs
                    @Override // androidx.core.view.AccessibilityDelegateCompat
                    public final boolean dispatchPopulateAccessibilityEvent(View host, AccessibilityEvent event) {
                        ViewGroup viewGroup2;
                        int id;
                        Intrinsics.checkNotNullParameter(host, "host");
                        Intrinsics.checkNotNullParameter(event, "event");
                        if (event.getEventType() == 32768 && this.a.G != null) {
                            Integer numValueOf = Integer.valueOf(host.getId());
                            View view6 = this.a.G;
                            Integer numValueOf2 = null;
                            if (view6 != null) {
                                numValueOf2 = Integer.valueOf(view6.getId());
                            }
                            if (Intrinsics.areEqual(numValueOf, numValueOf2)) {
                                View view7 = view;
                                if ((view7 instanceof ViewGroup) && (viewGroup2 = (ViewGroup) view7) != null) {
                                    HomeSideBarFragmentV2 homeSideBarFragmentV2 = this.a;
                                    View view8 = homeSideBarFragmentV2.G;
                                    if (view8 != null) {
                                        id = view8.getId();
                                    } else {
                                        id = -1;
                                    }
                                    if (C2264731Dds.LIZJ()) {
                                        int childCount = viewGroup2.getChildCount();
                                        for (int i = 0; i < childCount; i++) {
                                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup2, i);
                                            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null) {
                                                ((ArrayList) homeSideBarFragmentV2.u).add(Integer.valueOf(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getImportantForAccessibility()));
                                                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getId() != id) {
                                                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setImportantForAccessibility(4);
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        return super.dispatchPopulateAccessibilityEvent(host, event);
                    }
                });
            }
        }
        View view6 = this.G;
        if (view6 != null) {
            view6.setClickable(true);
            view6.setVisibility(0);
            view6.setAlpha(1.0f);
            getScrollStateManager().i.setValue(Boolean.TRUE);
            if (C2264731Dds.LIZJ()) {
                HomeSideBarContainerViewModel homeSideBarContainerViewModel = this.z;
                if (homeSideBarContainerViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("sideBarViewModel");
                    homeSideBarContainerViewModel = null;
                }
                C0XPC c0xpcBl1 = homeSideBarContainerViewModel.bl1();
                if (c0xpcBl1 == null || (listLJI = c0xpcBl1.LJI()) == null || (c849850XFk = (C849850XFk) CollectionsKt___CollectionsKt.first((List) listLJI)) == null || (listLIZJ = c849850XFk.LIZJ()) == null || (c0xhp = (C0XHP) CollectionsKt___CollectionsKt.first((List) listLIZJ)) == null || (strLIZIZ = c0xhp.LIZIZ()) == null) {
                    strLIZIZ = "";
                }
                BaseSideBarCellComponent baseSideBarCellComponentLIZIZ = this.x.LIZIZ(strLIZIZ);
                if (baseSideBarCellComponentLIZIZ != null && (viewLJJ = BaseSideBarCellComponent.LJJ(baseSideBarCellComponentLIZIZ)) != null) {
                    TimonTransmit.android_view_View_postDelayed(viewLJJ, new Runnable() { // from class: X.0XRI
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            viewLJJ.requestFocus();
                            viewLJJ.setImportantForAccessibility(1);
                            viewLJJ.performAccessibilityAction(64, null);
                            viewLJJ.sendAccessibilityEvent(32768);
                        }
                    }, 600L);
                }
            }
        }
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        PageShowParams pageShowParams = new PageShowParams();
        pageShowParams.setReuse(true);
        btmSDK.onPageShow((Fragment) this, (Boolean) null, pageShowParams);
    }

    @Override // X.InterfaceC853080XRv
    public final void GJ(String enterStatus) {
        Intrinsics.checkNotNullParameter(enterStatus, "enterStatus");
        this.k = enterStatus;
    }

    @Override // X.InterfaceC853080XRv
    public final void Gw(String componentId) {
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        this.j = componentId;
    }

    @Override // X.InterfaceC853080XRv
    public final void mP(String businessId) {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        this.h = businessId;
    }

    @Override // X.InterfaceC853080XRv
    public final void setEnterFrom(String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.g = enterFrom;
    }

    @Override // X.InterfaceC853080XRv
    public final void setQuitMethod(String method) {
        Intrinsics.checkNotNullParameter(method, "method");
        this.n = method;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void testShowCellDotEvent(C852950XRi event) {
        Intrinsics.checkNotNullParameter(event, "event");
        throw null;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void testShowCellNumberDotEvent(C852960XRj event) {
        Intrinsics.checkNotNullParameter(event, "event");
        throw null;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void testShowCellSubTitleEvent(C852970XRk event) {
        Intrinsics.checkNotNullParameter(event, "event");
        throw null;
    }

    @Override // X.InterfaceC853080XRv
    public final void x1(String businessId) {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        this.l = businessId;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrollStateChanged(int i) {
        this.p = i;
        if (i == 1) {
            this.f12653m = "slide";
            this.n = "slide";
        } else {
            if (i != 0) {
                return;
            }
            if (this.o) {
                wV();
            }
            LLLIZZ(this.q);
        }
    }

    public final void NV(C0XPC c0xpc) {
        this.x.LJIILIIL();
        FV(c0xpc);
        IV();
        this.M = true;
        HomeSideBarDataViewModel homeSideBarDataViewModel = this.A;
        HomeSideBarContainerViewModel homeSideBarContainerViewModel = null;
        if (homeSideBarDataViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sideBarDataViewModel");
            homeSideBarDataViewModel = null;
        }
        HomeSideBarContainerViewModel homeSideBarContainerViewModel2 = this.z;
        if (homeSideBarContainerViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sideBarViewModel");
        } else {
            homeSideBarContainerViewModel = homeSideBarContainerViewModel2;
        }
        homeSideBarDataViewModel.Yk1(homeSideBarContainerViewModel.h, true);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onsideBarCellItemClickEvent(C0XOW event) {
        C0XR9 c0xr9LIZJ;
        Intrinsics.checkNotNullParameter(event, "event");
        if (!TextUtils.isEmpty(event.LIZIZ) && (c0xr9LIZJ = C852830XQw.LIZJ()) != null) {
            String businessId = event.LIZ;
            String schema = event.LIZIZ;
            Intrinsics.checkNotNullParameter(businessId, "businessId");
            Intrinsics.checkNotNullParameter(schema, "schema");
            c0xr9LIZJ.LIZ = new C0XR8(businessId, SystemClock.uptimeMillis(), schema);
        }
        if (!Intrinsics.areEqual(event.LIZ, "expand_more")) {
            this.H1 = event;
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void testShowCellBubbleEvent(C852940XRh event) {
        Intrinsics.checkNotNullParameter(event, "event");
        C1BQX c1bqx = C1BQX.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("testShowCellBubbleEvent event:");
        sb.append(event);
        c1bqx.LIZLLL("HomeSideBarFragV2", StringBuilderCache.release(sb));
        if (this.B == null) {
            Intrinsics.throwUninitializedPropertyAccessException("homeSideBarAbility");
        }
        throw null;
    }

    public final void KV(String str) {
        synchronized (this.Q) {
            C1BQX c1bqx = C1BQX.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("releaseComponents, from=");
            sb.append(str);
            c1bqx.LIZLLL("HomeSideBarFragV2", StringBuilderCache.release(sb));
            if (this.P0 && isResumed()) {
                this.x.LJIILJJIL();
            }
            C0XHA.g = "";
            C0XRT c0xrt = this.B;
            C0XRT c0xrt2 = null;
            if (c0xrt == null) {
                Intrinsics.throwUninitializedPropertyAccessException("homeSideBarAbility");
                c0xrt = null;
            }
            c0xrt.LJJLIIIIJ("component_release");
            xV();
            this.x.LJIIIZ();
            this.x.LIZJ();
            HomeSideBarContainerViewModel homeSideBarContainerViewModel = this.z;
            if (homeSideBarContainerViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sideBarViewModel");
                homeSideBarContainerViewModel = null;
            }
            homeSideBarContainerViewModel.h.clear();
            C0XRT c0xrt3 = this.B;
            if (c0xrt3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("homeSideBarAbility");
            } else {
                c0xrt2 = c0xrt3;
            }
            c0xrt2.LJJLIIIJLLLLLLLZ();
            this.P = false;
            this.M = false;
            this.U = false;
            this.R = true;
        }
    }

    @Override // X.InterfaceC853080XRv
    public final void LLLIZZ(final String businessId) {
        int i;
        C0XHH c0xhh;
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        if (businessId.length() == 0) {
            return;
        }
        this.L0 = true;
        C1BQX c1bqx = C1BQX.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("scrollToBizView, current state:");
        sb.append(this.x.a);
        sb.append(" bizId:");
        sb.append(businessId);
        sb.append(", current in sidebar:");
        sb.append(this.o);
        c1bqx.LIZLLL("HomeSideBarFragV2", StringBuilderCache.release(sb));
        LifecycleOwner lifecycleOwner = (BaseSideBarCellComponent) this.x.LIZIZ(businessId);
        int i2 = this.x.a;
        if (i2 >= 2) {
            if (i2 < 5 && (lifecycleOwner instanceof C0XHH) && (c0xhh = (C0XHH) lifecycleOwner) != null) {
                c0xhh.LJI();
            }
        } else {
            C0XHA.g = businessId;
        }
        if (this.o && this.p == 0 && (i = this.x.a) >= 2 && i < 5) {
            this.q = "";
            ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0XQq
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C0XRZ c0xrz;
                    final HomeSideBarFragmentV2 homeSideBarFragmentV2 = this.a;
                    String str = businessId;
                    BaseSideBarCellComponent baseSideBarCellComponentLIZIZ = homeSideBarFragmentV2.x.LIZIZ(str);
                    if (baseSideBarCellComponentLIZIZ == null) {
                        LifecycleOwner lifecycleOwnerLIZIZ = homeSideBarFragmentV2.x.LIZIZ("more_function_page");
                        if ((lifecycleOwnerLIZIZ instanceof C0XRZ) && (c0xrz = (C0XRZ) lifecycleOwnerLIZIZ) != null) {
                            c0xrz.LLLIZZ(str);
                            return;
                        }
                        return;
                    }
                    View viewLJJ = BaseSideBarCellComponent.LJJ(baseSideBarCellComponentLIZIZ);
                    if (viewLJJ != null) {
                        SideBarNestedScrollView sideBarNestedScrollView = homeSideBarFragmentV2.S;
                        if (sideBarNestedScrollView != null) {
                            sideBarNestedScrollView.LJFF(viewLJJ);
                        }
                    } else {
                        C1BQX c1bqx2 = C1BQX.LIZIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("scrollToBizImmediately business_id:");
                        sb2.append(str);
                        sb2.append(", not found view");
                        c1bqx2.LIZLLL("HomeSideBarFragV2", StringBuilderCache.release(sb2));
                    }
                    ThreadUtils.LIZJ(300L, new Runnable() { // from class: X.0XRG
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            HomeSideBarFragmentV2 homeSideBarFragmentV22 = homeSideBarFragmentV2;
                            homeSideBarFragmentV22.L0 = false;
                            C0XRT c0xrt = homeSideBarFragmentV22.B;
                            if (c0xrt == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("homeSideBarAbility");
                                c0xrt = null;
                            }
                            c0xrt.LJJIJIL();
                        }
                    });
                }
            });
        } else {
            this.q = businessId;
        }
    }

    @Subscribe(sticky = true, threadMode = ThreadMode.MAIN)
    public final void onSideBarWillHotSwitchEvent(C0XP3 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        int i = event.LIZ;
        if (i == 2 || (i == 1 && !this.s)) {
            C1BQX c1bqx = C1BQX.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("hot switch now type = ");
            sb.append(event.LIZ);
            sb.append(", isSideBarOpen = ");
            sb.append(this.s);
            c1bqx.LIZLLL("HomeSideBarFragV2", StringBuilderCache.release(sb));
            int i2 = event.LIZ;
            C1241530iIu.LIZIZ.LIZ().post(new RunnableC852820XQv(event.LIZIZ, i2, this));
        } else {
            String str = event.LIZIZ;
            this.K = i;
            this.L = str;
            C1BQX.LIZIZ.LIZLLL("HomeSideBarFragV2", "wait for hot switch");
        }
        EventBus.getDefault().removeStickyEvent(event);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onSidebarSwitchEvent(C0K7Y event) {
        Intrinsics.checkNotNullParameter(event, "event");
        C1BQX c1bqx = C1BQX.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onSidebarSwitchEvent:");
        sb.append(event.LIZIZ);
        sb.append(", ");
        sb.append(event.LIZJ);
        c1bqx.LIZLLL("HomeSideBarFragV2", StringBuilderCache.release(sb));
        C0XRT c0xrt = null;
        if (event.LIZ) {
            C0XRT c0xrt2 = this.B;
            if (c0xrt2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("homeSideBarAbility");
            } else {
                c0xrt = c0xrt2;
            }
            c0xrt.LJJJJLI(event.LIZIZ, false);
            return;
        }
        if (!event.LIZJ) {
            return;
        }
        C0XRT c0xrt3 = this.B;
        if (c0xrt3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("homeSideBarAbility");
        } else {
            c0xrt = c0xrt3;
        }
        c0xrt.LJLL(true);
    }

    public final boolean BV(C0XPC c0xpc) {
        C849850XFk c849850XFk;
        Object next;
        if (this.P) {
            return false;
        }
        C395330FVg c395330FVgLIZIZ = C852830XQw.LIZIZ();
        if (c395330FVgLIZIZ != null) {
            c395330FVgLIZIZ.LIZJ("init_components");
        }
        synchronized (this.Q) {
            if (this.P) {
                return false;
            }
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            CV(c0xpc.LJI(), arrayList, arrayList2);
            CV(c0xpc.LIZ(), arrayList, arrayList2);
            HomeSideBarContainerViewModel homeSideBarContainerViewModel = this.z;
            HomeSideBarContainerViewModel homeSideBarContainerViewModel2 = null;
            if (homeSideBarContainerViewModel == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sideBarViewModel");
                homeSideBarContainerViewModel = null;
            }
            homeSideBarContainerViewModel.getClass();
            homeSideBarContainerViewModel.f = arrayList;
            List<C849850XFk> listLJI = c0xpc.LJI();
            if (listLJI != null) {
                Iterator<T> it = listLJI.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (Intrinsics.areEqual(((C849850XFk) next).LJIIIZ(), SideBarConst$ModuleUiType.MORE_FUNCTION_VIEW_MODULE.getValue())) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                c849850XFk = (C849850XFk) next;
            } else {
                c849850XFk = null;
            }
            if (c849850XFk == null) {
                HomeSideBarContainerViewModel homeSideBarContainerViewModel3 = this.z;
                if (homeSideBarContainerViewModel3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("sideBarViewModel");
                    homeSideBarContainerViewModel3 = null;
                }
                homeSideBarContainerViewModel3.o = true;
            }
            String strLIZIZ = c0xpc.LIZIZ();
            if (strLIZIZ == null) {
                strLIZIZ = "";
            }
            HomeSideBarContainerViewModel homeSideBarContainerViewModel4 = this.z;
            if (homeSideBarContainerViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sideBarViewModel");
                homeSideBarContainerViewModel4 = null;
            }
            SideBarMobHelper.LJIJJLI(homeSideBarContainerViewModel4.j, strLIZIZ, arrayList, arrayList2);
            this.P = true;
            C1BQX c1bqx = C1BQX.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("initComponentsManager, loadedIds:");
            HomeSideBarContainerViewModel homeSideBarContainerViewModel5 = this.z;
            if (homeSideBarContainerViewModel5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sideBarViewModel");
                homeSideBarContainerViewModel5 = null;
            }
            sb.append(homeSideBarContainerViewModel5.fl1());
            sb.append(", dynamicBizId:");
            HomeSideBarContainerViewModel homeSideBarContainerViewModel6 = this.z;
            if (homeSideBarContainerViewModel6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sideBarViewModel");
            } else {
                homeSideBarContainerViewModel2 = homeSideBarContainerViewModel6;
            }
            sb.append(homeSideBarContainerViewModel2.h);
            sb.append(", unloadBizIds:");
            sb.append(arrayList2);
            c1bqx.LIZLLL("HomeSideBarFragV2", StringBuilderCache.release(sb));
            C395330FVg c395330FVgLIZIZ2 = C852830XQw.LIZIZ();
            if (c395330FVgLIZIZ2 != null) {
                c395330FVgLIZIZ2.LIZIZ("init_components");
            }
            return true;
        }
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [X.0Xuq, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.0XRS, java.lang.Runnable] */
    @Override // com.ss.android.ugc.aweme.sidebar.AbsHomeSideBarFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            AbstractC21647719h2.w.getClass();
            AbstractC21647719h2 abstractC21647719h2LIZ = C565630M0g.LIZ(activity);
            Intrinsics.checkNotNullParameter(abstractC21647719h2LIZ, "<set-?>");
            this.f12654t = abstractC21647719h2LIZ;
            C0XRT c0xrt = null;
            if (C0XT5.LIZ()) {
                InterfaceC829820Wa9 homeSideBarAbility = EzHomePage.INSTANCE.getHomeSideBarAbility();
                Intrinsics.checkNotNull(homeSideBarAbility, "null cannot be cast to non-null type com.ss.android.ugc.aweme.ability.ISideBarAbilityExt");
                this.B = (C0XRT) homeSideBarAbility;
                C853070XRu c853070XRu = new C853070XRu(this, this.x);
                C0XRT c0xrt2 = this.B;
                if (c0xrt2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("homeSideBarAbility");
                    c0xrt2 = null;
                }
                c0xrt2.LJLIIIL(c853070XRu, this);
            } else {
                C853040XRr c853040XRr = new C853040XRr(this, this.x);
                this.B = c853040XRr;
                C788130Up6.LIZ.getClass();
                C788130Up6.LIZ(InterfaceC829820Wa9.class, c853040XRr, this);
                EzHomePage.INSTANCE.setHomeSideBarLifecycleOwner(this);
            }
            HomeSideBarServiceProxy homeSideBarServiceProxy = HomeSideBarServiceProxy.INSTANCE;
            C0XRT c0xrt3 = this.B;
            if (c0xrt3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("homeSideBarAbility");
            } else {
                c0xrt = c0xrt3;
            }
            homeSideBarServiceProxy.notifySideBarAbilityEnable(true, c0xrt);
            this.A = (HomeSideBarDataViewModel) ViewModelProviders.of(activity).get(HomeSideBarDataViewModel.class);
            HomeSideBarContainerViewModel homeSideBarContainerViewModel = (HomeSideBarContainerViewModel) ViewModelProviders.of(activity).get(HomeSideBarContainerViewModel.class);
            homeSideBarContainerViewModel.r.observe(this, new AObjectS158S0100000_20(this, 99));
            homeSideBarContainerViewModel.s.observe(this, new AObjectS158S0100000_20(this, 100));
            this.z = homeSideBarContainerViewModel;
            EventBusWrapper.register(this);
            InterfaceC852610XQa interfaceC852610XQaLIZLLL = C853320XSt.LIZIZ.LIZLLL("homepage");
            if (interfaceC852610XQaLIZLLL != null) {
                interfaceC852610XQaLIZLLL.LJ(this, (C852620XQb) this.g1.getValue());
            }
            C852740XQn c852740XQn = C852740XQn.LIZIZ;
            if (c852740XQn.isEnable()) {
                c852740XQn.LIZIZ((C852640XQd) this.p1.getValue());
            }
        }
        if (SideBarLoadOptV1AB.LIZ() || SideBarLoadOptV1AB.LIZLLL()) {
            Nita.INSTANCE.addNitaView(new C2207311BKk());
        }
        if (this.u1 == null) {
            ?? r1 = new OnUIPlayListener() { // from class: X.0Xuq
                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ OnUIPlayListener getWrapperedListener() {
                    return OnUIPlayListener.CC.$default$getWrapperedListener(this);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onBufferedPercent(String str, long j, int i) {
                    OnUIPlayListener.CC.$default$onBufferedPercent(this, str, j, i);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onBufferedTimeMs(String str, long j) {
                    OnUIPlayListener.CC.$default$onBufferedTimeMs(this, str, j);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onBuffering(String str, boolean z) {
                    OnUIPlayListener.CC.$default$onBuffering(this, str, z);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onBuffering(String str, boolean z, PlayerEvent playerEvent) {
                    OnUIPlayListener.CC.$default$onBuffering(this, str, z, playerEvent);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onBuffering(boolean z) {
                    OnUIPlayListener.CC.$default$onBuffering(this, z);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onCompleteLoaded(String str, boolean z) {
                    OnUIPlayListener.CC.$default$onCompleteLoaded(this, str, z);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onDecoderBuffering(String str, boolean z) {
                    OnUIPlayListener.CC.$default$onDecoderBuffering(this, str, z);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onDecoderBuffering(String str, boolean z, PlayerEvent playerEvent) {
                    OnUIPlayListener.CC.$default$onDecoderBuffering(this, str, z, playerEvent);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onDecoderBuffering(boolean z) {
                    OnUIPlayListener.CC.$default$onDecoderBuffering(this, z);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onFrameAboutToBeRendered(int i, long j, long j2, Map map) {
                    OnUIPlayListener.CC.$default$onFrameAboutToBeRendered(this, i, j, j2, map);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
                    OnUIPlayListener.CC.$default$onManualResolutionChanged(this, str, manualResolution, i);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onMaskInfoCallback(String str, BarrageMaskData barrageMaskData) {
                    OnUIPlayListener.CC.$default$onMaskInfoCallback(this, str, barrageMaskData);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onPausePlay(String str) {
                    OnUIPlayListener.CC.$default$onPausePlay(this, str);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onPausePlay(String str, PlayerEvent playerEvent) {
                    OnUIPlayListener.CC.$default$onPausePlay(this, str, playerEvent);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onPlayCompleted(String str) {
                    OnUIPlayListener.CC.$default$onPlayCompleted(this, str);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onPlayCompleted(String str, int i) {
                    OnUIPlayListener.CC.$default$onPlayCompleted(this, str, i);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onPlayCompletedFirstTime(String str) {
                    OnUIPlayListener.CC.$default$onPlayCompletedFirstTime(this, str);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onPlayCompletedFirstTime(String str, PlayerEvent playerEvent) {
                    OnUIPlayListener.CC.$default$onPlayCompletedFirstTime(this, str, playerEvent);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onPlayFailed(MediaError mediaError) {
                    OnUIPlayListener.CC.$default$onPlayFailed(this, mediaError);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onPlayFailed(String str, MediaError mediaError) {
                    OnUIPlayListener.CC.$default$onPlayFailed(this, str, mediaError);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onPlayFailed(String str, MediaError mediaError, PlayerEvent playerEvent) {
                    OnUIPlayListener.CC.$default$onPlayFailed(this, str, mediaError, playerEvent);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onPlayPause(String str) {
                    OnUIPlayListener.CC.$default$onPlayPause(this, str);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onPlayPrepare(String str) {
                    OnUIPlayListener.CC.$default$onPlayPrepare(this, str);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onPlayPrepared(String str) {
                    OnUIPlayListener.CC.$default$onPlayPrepared(this, str);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onPlayProgressChange(float f) {
                    OnUIPlayListener.CC.$default$onPlayProgressChange(this, f);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onPlayProgressChange(String str, long j, long j2) {
                    OnUIPlayListener.CC.$default$onPlayProgressChange(this, str, j, j2);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onPlayProgressChange(String str, long j, long j2, boolean z) {
                    OnUIPlayListener.CC.$default$onPlayProgressChange(this, str, j, j2, z);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onPlayRelease(String str) {
                    OnUIPlayListener.CC.$default$onPlayRelease(this, str);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onPlayStop(String str) {
                    OnUIPlayListener.CC.$default$onPlayStop(this, str);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onPlayStop(String str, JSONObject jSONObject) {
                    OnUIPlayListener.CC.$default$onPlayStop(this, str, jSONObject);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onPlayStop(String str, JSONObject jSONObject, PlayerEvent playerEvent) {
                    OnUIPlayListener.CC.$default$onPlayStop(this, str, jSONObject, playerEvent);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onPlayStop(String str, boolean z) {
                    OnUIPlayListener.CC.$default$onPlayStop(this, str, z);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onPlayerInternalEvent(String str, int i, JSONObject jSONObject) {
                    OnUIPlayListener.CC.$default$onPlayerInternalEvent(this, str, i, jSONObject);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onPlaying(String str) {
                    OnUIPlayListener.CC.$default$onPlaying(this, str);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onPlaying(String str, PlayerEvent playerEvent) {
                    OnUIPlayListener.CC.$default$onPlaying(this, str, playerEvent);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onPreRenderSessionMissed(String str) {
                    OnUIPlayListener.CC.$default$onPreRenderSessionMissed(this, str);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onPreparePlay(String str) {
                    OnUIPlayListener.CC.$default$onPreparePlay(this, str);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onPreparePlay(String str, PlayerEvent playerEvent) {
                    OnUIPlayListener.CC.$default$onPreparePlay(this, str, playerEvent);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onRenderFirstFrame(PlayerFirstFrameEvent playerFirstFrameEvent) {
                    OnUIPlayListener.CC.$default$onRenderFirstFrame(this, playerFirstFrameEvent);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onRenderFirstFrameFromResume(String str) {
                    OnUIPlayListener.CC.$default$onRenderFirstFrameFromResume(this, str);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onRenderReady(PlayerEvent playerEvent) {
                    OnUIPlayListener.CC.$default$onRenderReady(this, playerEvent);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onResumePlay(String str) {
                    OnUIPlayListener.CC.$default$onResumePlay(this, str);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onResumePlay(String str, PlayerEvent playerEvent) {
                    OnUIPlayListener.CC.$default$onResumePlay(this, str, playerEvent);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onRetryOnError(MediaError mediaError) {
                    OnUIPlayListener.CC.$default$onRetryOnError(this, mediaError);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onRetryOnError(String str, MediaError mediaError) {
                    OnUIPlayListener.CC.$default$onRetryOnError(this, str, mediaError);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onRetryOnError(String str, MediaError mediaError, PlayerEvent playerEvent) {
                    OnUIPlayListener.CC.$default$onRetryOnError(this, str, mediaError, playerEvent);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onSeekEnd(String str, boolean z) {
                    OnUIPlayListener.CC.$default$onSeekEnd(this, str, z);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onSeekStart(String str, int i, float f) {
                    OnUIPlayListener.CC.$default$onSeekStart(this, str, i, f);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onSpeedChanged(String str, float f) {
                    OnUIPlayListener.CC.$default$onSpeedChanged(this, str, f);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
                    OnUIPlayListener.CC.$default$onVideoBitrateChanged(this, str, iResolution, i);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onVideoSizeChanged(String str, int i, int i2) {
                    OnUIPlayListener.CC.$default$onVideoSizeChanged(this, str, i, i2);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final void onRenderFirstFrame(String str, PlayerFirstFrameEvent playerFirstFrameEvent) {
                    this.a.zV();
                }
            };
            this.u1 = r1;
            C20092213cj.b.LJFF(r1);
        }
        if (this.v1 == null) {
            ?? r2 = new Runnable() { // from class: X.0XRS
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.zV();
                }
            };
            this.v1 = r2;
            ThreadUtils.LIZJ(ImSdkSlowDbOpCostLimitSettings.DEFAULT, r2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:129:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01e5  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01ea  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void FV(X.C0XPC r16) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 566
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sidebar.HomeSideBarFragmentV2.FV(X.0XPC):void");
    }

    public final void HV(boolean z) throws JSONException {
        String str;
        int i;
        String str2;
        IMFPageAbility iMFPageAbility;
        if (this.P0 && !this.I && this.N) {
            this.I = true;
            if (z) {
                C1BUW.LIZIZ.LIZLLL("page_slide_bar");
            }
            C0XRT c0xrt = this.B;
            if (c0xrt == null) {
                Intrinsics.throwUninitializedPropertyAccessException("homeSideBarAbility");
                c0xrt = null;
            }
            c0xrt.LJIILL();
            this.s = true;
            C395330FVg c395330FVgLIZIZ = C852830XQw.LIZIZ();
            if (c395330FVgLIZIZ != null) {
                c395330FVgLIZIZ.LIZJ("dispatch_sidebar_open");
            }
            if (!SideBarLoadOptV1AB.LIZIZ()) {
                MV();
            }
            C0XRT c0xrt2 = this.B;
            if (c0xrt2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("homeSideBarAbility");
                c0xrt2 = null;
            }
            if (!c0xrt2.LJIIZILJ()) {
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                long j = this.Z;
                if (j != 0 && (jElapsedRealtime - j) / 1000 < SideBarCombineRequestIntervalSettings.LIZ()) {
                    C1BQX.LIZIZ.LIZLLL("HomeSideBarFragV2", "sidebar combine request interval has not expired.");
                    C0XP9 c0xp9 = C0XP9.LIZLLL;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("interval = ");
                    sb.append(SideBarCombineRequestIntervalSettings.LIZ());
                    c0xp9.LJIIIZ(2, MapsKt__MapsJVMKt.mapOf(TuplesKt.to(PushMessageHelper.ERROR_MESSAGE, StringBuilderCache.release(sb))), false);
                } else {
                    String strLJI = C852320XOx.LJI();
                    CombineRequestScene combineRequestScene = CombineRequestScene.SIDE_BAR_OPEN;
                    C852990XRm.LIZIZ.LIZ(C0XPL.LIZ(strLJI, null, combineRequestScene.getReason(), IMCoreService.createIIMCoreServicebyMonsterPlugin(false).isImNewTitleBarEnablePlus()), combineRequestScene);
                    this.Z = jElapsedRealtime;
                }
            }
            if (this.e.length() == 0 && HomeSideBarScrollHotAreaExper.LIZ() <= 0.0f && (!HomeSideBarServiceProxy.INSTANCE.canSwipeInLeftTabFullScreen() || (iMFPageAbility = EzHomePage.INSTANCE.getIMFPageAbility()) == null || iMFPageAbility.SJ() != 0)) {
                C1BQX.LIZIZ.LIZ("HomeSideBarFragV2", "HomeSideBar disable scroll, but enterMethod is slide, not KeyEvent");
            }
            if (this.e.length() == 0) {
                str = "slide";
            } else {
                str = this.e;
            }
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.c = str;
            if (!HomeSideBarServiceProxy.INSTANCE.isSideBarPreFetchExpOpen() || !Intrinsics.areEqual(this.e, "click") || !this.f) {
                HomeSideBarDataViewModel homeSideBarDataViewModel = this.A;
                if (homeSideBarDataViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("sideBarDataViewModel");
                    homeSideBarDataViewModel = null;
                }
                HomeSideBarContainerViewModel homeSideBarContainerViewModel = this.z;
                if (homeSideBarContainerViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("sideBarViewModel");
                    homeSideBarContainerViewModel = null;
                }
                homeSideBarDataViewModel.Yk1(homeSideBarContainerViewModel.h, this.R);
            }
            C849890XFo.LIZJ.clear();
            this.x.LJIIIIZZ();
            final C0XOT c0xotLIZ = C0XOP.LIZ();
            if (c0xotLIZ != null) {
                LLLIZZ(c0xotLIZ.LIZ);
                if (c0xotLIZ.LIZJ && ((Boolean) SideBarAfterAnimShowBubbleEnableExp.LIZ.getValue()).booleanValue()) {
                    if (TextUtils.isEmpty(c0xotLIZ.LIZLLL)) {
                        str2 = "最近使用过的";
                    } else {
                        str2 = c0xotLIZ.LIZLLL;
                    }
                    BaseSideBarCellComponent baseSideBarCellComponentLIZIZ = this.x.LIZIZ(c0xotLIZ.LIZ);
                    if (baseSideBarCellComponentLIZIZ != null) {
                        baseSideBarCellComponentLIZIZ.LJJJJIZL(str2, c0xotLIZ.LIZIZ, new C0XOV() { // from class: X.0XOU
                            @Override // com.ss.android.ugc.aweme.sidebar.IHomePageBubbleListener
                            public final void onResult(int i2) {
                                if (i2 == 0) {
                                    String businessId = c0xotLIZ.LIZ;
                                    Intrinsics.checkNotNullParameter(businessId, "businessId");
                                    ThreadPoolHelper.getSerialExecutor().submit(new C0XOR(businessId));
                                    C0XOT c0xot = c0xotLIZ;
                                    SideBarMobHelper.LJI(c0xot.LIZ, c0xot.LIZIZ);
                                }
                            }
                        });
                    }
                }
            }
            C0XRT c0xrt3 = this.B;
            if (c0xrt3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("homeSideBarAbility");
                c0xrt3 = null;
            }
            c0xrt3.LLFII();
            if (this.B == null) {
                Intrinsics.throwUninitializedPropertyAccessException("homeSideBarAbility");
            }
            C395330FVg c395330FVgLIZIZ2 = C852830XQw.LIZIZ();
            if (c395330FVgLIZIZ2 != null) {
                c395330FVgLIZIZ2.LIZIZ("dispatch_sidebar_open");
            }
            IV();
            this.R = false;
            View view = getView();
            if (view != null) {
                TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0XR6
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        Window window;
                        FragmentActivity activity = this.a.getActivity();
                        FragmentActivity activity2 = this.a.getActivity();
                        HomeSideBarContainerViewModel homeSideBarContainerViewModel2 = null;
                        if (activity2 != null) {
                            window = activity2.getWindow();
                        } else {
                            window = null;
                        }
                        HomeSideBarContainerViewModel homeSideBarContainerViewModel3 = this.a.z;
                        if (homeSideBarContainerViewModel3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("sideBarViewModel");
                        } else {
                            homeSideBarContainerViewModel2 = homeSideBarContainerViewModel3;
                        }
                        C853490XTk.LIZIZ(activity, window, !homeSideBarContainerViewModel2.kl1());
                    }
                });
            }
            Context context = getContext();
            if (context != null) {
                HomeSideBarContainerViewModel homeSideBarContainerViewModel2 = this.z;
                if (homeSideBarContainerViewModel2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("sideBarViewModel");
                    homeSideBarContainerViewModel2 = null;
                }
                if (homeSideBarContainerViewModel2.kl1()) {
                    if (HomeSideBarDarkBgSetting.LIZ()) {
                        i = R.color.__res_0x7f060e1f;
                    } else {
                        i = R.color.__res_0x7f060e1d;
                    }
                } else if (HomeSideBarUiStyle.LIZ()) {
                    i = R.color.__res_0x7f060e21;
                } else {
                    i = R.color.__res_0x7f060e20;
                }
                int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, i);
                HomeSideBarContainerViewModel homeSideBarContainerViewModel3 = this.z;
                if (homeSideBarContainerViewModel3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("sideBarViewModel");
                    homeSideBarContainerViewModel3 = null;
                }
                NavigationBarUtil.setNavigationBarColor(this, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2, Boolean.valueOf(!homeSideBarContainerViewModel3.kl1()));
            }
            this.e = "";
            this.f = false;
            EventBusWrapper.post(new C0USV(true));
            ThreadUtils.LIZJ(2000L, (Runnable) this.b1.getValue());
            SideBarMobHelper.LIZIZ = 1;
            C1BQX c1bqx = C1BQX.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onSideBarOpen, hotArea:");
            sb2.append(HomeSideBarScrollHotAreaExper.LIZ());
            sb2.append(" \tenterMethod:");
            sb2.append(this.c);
            c1bqx.LIZLLL("HomeSideBarFragV2", StringBuilderCache.release(sb2));
            SideBarCellCompoCostPerfMonitor sideBarCellCompoCostPerfMonitorLIZ = C852830XQw.LIZ();
            if (sideBarCellCompoCostPerfMonitorLIZ != null) {
                sideBarCellCompoCostPerfMonitorLIZ.LIZ();
            }
            ThreadUtils.LIZJ(500L, new Runnable() { // from class: X.0XRM
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C395330FVg c395330FVgLIZIZ3 = C852830XQw.LIZIZ();
                    if (c395330FVgLIZIZ3 != null) {
                        c395330FVgLIZIZ3.LIZ();
                    }
                }
            });
            this.H1 = null;
            ((Keva) this.f12655J.getValue()).storeLong("LAST_OPEN_TIME", System.currentTimeMillis());
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageSelected(int i) throws JSONException {
        ViewGroup viewGroup;
        boolean z;
        String strLJIILIIL;
        String strCurrentShowTab;
        ITopTabAbility topTabAbility;
        String pagerNameByIndex = getScrollStateManager().getPagerNameByIndex(i);
        C1BQX c1bqx = C1BQX.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPageSelected position:");
        sb.append(i);
        sb.append(" \tpageName:");
        sb.append(pagerNameByIndex);
        sb.append(" \toriginEnterMethod:");
        sb.append(this.f12653m);
        sb.append(" \thotArea:");
        sb.append(HomeSideBarScrollHotAreaExper.LIZ());
        c1bqx.LIZLLL("HomeSideBarFragV2", StringBuilderCache.release(sb));
        boolean zAreEqual = Intrinsics.areEqual(pagerNameByIndex, "page_side_bar");
        if ((C0XT5.LIZ() || LargeFontModeService.LIZ().fontHotSwitchEnable()) && zAreEqual && this.o) {
            c1bqx.LIZLLL("HomeSideBarFragV2", "selected Repeat，do nothing");
            return;
        }
        if (zAreEqual) {
            c1bqx.LIZLLL("HomeSideBarFragV2", "onSelectedSideBar");
            this.P0 = true;
            this.I = false;
            C0XF5 homeSideBarEntranceAbility = EzHomePage.INSTANCE.getHomeSideBarEntranceAbility();
            if (homeSideBarEntranceAbility == null || (strLJIILIIL = homeSideBarEntranceAbility.LJIILIIL()) == null) {
                strLJIILIIL = "none";
            }
            this.d = strLJIILIIL;
            this.r = SystemClock.elapsedRealtime();
            C0XJZ.LIZ = 0;
            C0XJZ.LIZIZ = 0;
            C0XJZ.LIZJ = SystemClock.elapsedRealtime();
            C0XJZ.LIZLLL = 0L;
            C853200XSh c853200XSh = IMsgReachSideBarEntranceService.LIZ;
            if (c853200XSh.Y()) {
                C0XJZ.LJ = c853200XSh.LJII();
            }
            if (TextUtils.isEmpty(this.g)) {
                IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
                if (bottomTabAbility == null || (strCurrentShowTab = bottomTabAbility.currentShowTab()) == null || (Intrinsics.areEqual(strCurrentShowTab, "homepage_home") && ((topTabAbility = EzHomePage.getTopTabAbility()) == null || (strCurrentShowTab = topTabAbility.currentShowTab(true)) == null))) {
                    strCurrentShowTab = "unknown";
                }
                this.g = strCurrentShowTab;
            }
            yL();
            final boolean z2 = this.N;
            GV(new Runnable() { // from class: X.0XRR
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    this.a.HV(z2);
                }
            }, "visibleToUser");
            String str = this.f12653m;
            if (Intrinsics.areEqual(str, "none") || this.f12653m.length() == 0) {
                this.f12653m = "click";
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onPageSelected, enter home sidebar method empty:");
                sb2.append(str);
                c1bqx.LIZ("HomeSideBarFragV2", StringBuilderCache.release(sb2));
            }
            Intrinsics.checkNotNullParameter(this.f12653m, "<set-?>");
            vm(str);
            if (!Intrinsics.areEqual(this.f12653m, "click")) {
                SideBarMonitorHelper.LIZLLL(0, this.f12653m, "");
            }
            if (this.p == 0) {
                wV();
            }
        } else if (this.o) {
            this.P0 = false;
            if (!this.s) {
                c1bqx.LIZ("HomeSideBarFragV2", "onSideBarClose, but side bar is closed state.");
            } else {
                this.s = false;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("onSideBarClose, enterMethod:");
                sb3.append(this.c);
                c1bqx.LIZLLL("HomeSideBarFragV2", StringBuilderCache.release(sb3));
                View view = this.G;
                if (view != null) {
                    view.setClickable(false);
                    view.setVisibility(8);
                    view.setAlpha(0.0f);
                    getScrollStateManager().i.setValue(Boolean.FALSE);
                }
                BtmSDK.INSTANCE.onPageHide((Fragment) this, Boolean.FALSE);
                JV();
                this.x.LJI();
                C849890XFo.LIZJ.clear();
                View view2 = null;
                C0XOP.LIZ = null;
                C0XRT c0xrt = this.B;
                if (c0xrt == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("homeSideBarAbility");
                    c0xrt = null;
                }
                c0xrt.LJJIJ();
                if (this.B == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("homeSideBarAbility");
                }
                IHomeBottomTabAbility bottomTabAbility2 = EzHomePage.getBottomTabAbility();
                if (bottomTabAbility2 != null) {
                    bottomTabAbility2.Hn();
                }
                if (C2264731Dds.LIZJ()) {
                    CommonPageFragment commonPageFragmentDl1 = getScrollStateManager().dl1("page_feed");
                    if (commonPageFragmentDl1 != null) {
                        view2 = commonPageFragmentDl1.getView();
                    }
                    if ((view2 instanceof ViewGroup) && (viewGroup = (ViewGroup) view2) != null && C2264731Dds.LIZJ() && !((ArrayList) this.u).isEmpty()) {
                        if (viewGroup.getChildCount() == ((ArrayList) this.u).size()) {
                            z = true;
                        } else {
                            z = false;
                            ALog.e("AbsHomeSideBarFragment", "recoverFeedViewAccessibility FEED_PAGE views not match");
                        }
                        int childCount = viewGroup.getChildCount();
                        for (int i2 = 0; i2 < childCount; i2++) {
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i2);
                            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null) {
                                if (z) {
                                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setImportantForAccessibility(((Number) ((ArrayList) this.u).get(i2)).intValue());
                                } else {
                                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setImportantForAccessibility(0);
                                }
                            }
                        }
                        ((ArrayList) this.u).clear();
                    }
                }
                EventBusWrapper.post(new C0USV(false));
                int i3 = this.K;
                if (i3 != 0) {
                    C1241530iIu.LIZIZ.LIZ().post(new RunnableC852820XQv(this.L, i3, this));
                    this.K = 0;
                    this.L = "";
                }
                ThreadUtils.LIZ((Runnable) this.b1.getValue());
                C0XJZ.LIZIZ();
                SideBarMobHelper.LIZIZ = 1;
                this.r = 0L;
                this.g = "";
                this.l = null;
                this.q = "";
                this.k = "";
                this.h = "";
                this.j = "";
                this.L0 = false;
                DoubleColorBallAnimationView doubleColorBallAnimationView = this.H;
                if (doubleColorBallAnimationView != null && doubleColorBallAnimationView.getVisibility() == 0) {
                    DoubleColorBallAnimationView doubleColorBallAnimationView2 = this.H;
                    if (doubleColorBallAnimationView2 != null) {
                        doubleColorBallAnimationView2.stopAnimate();
                    }
                    DoubleColorBallAnimationView doubleColorBallAnimationView3 = this.H;
                    if (doubleColorBallAnimationView3 != null) {
                        doubleColorBallAnimationView3.setVisibility(8);
                    }
                }
                C0XR9 c0xr9LIZJ = C852830XQw.LIZJ();
                if (c0xr9LIZJ != null) {
                    c0xr9LIZJ.LIZ();
                }
                this.H1 = null;
            }
            if (Intrinsics.areEqual(this.n, "none")) {
                C1BQX.LIZIZ.LIZ("HomeSideBarFragV2", "close sidebar by Tetris, directly switch");
                this.n = "direct_switch";
            }
            SideBarMonitorHelper.LIZIZ(this.n);
        }
        this.f12653m = "none";
        this.n = "none";
        this.o = zAreEqual;
    }

    @Override // X.InterfaceC853080XRv
    public final void setEnterMethod(String method, boolean z) {
        Intrinsics.checkNotNullParameter(method, "method");
        this.e = method;
        this.f12653m = method;
        this.c = method;
        this.f = z;
    }

    @Override // X.InterfaceC853080XRv
    public final void yj(String businessId, List<String> tabIds) {
        C0XGF c0xgf;
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        Intrinsics.checkNotNullParameter(tabIds, "tabIds");
        BaseSideBarCellComponent baseSideBarCellComponentLIZIZ = this.x.LIZIZ(businessId);
        if (baseSideBarCellComponentLIZIZ != null && (c0xgf = this.y) != null) {
            c0xgf.LIZIZ(baseSideBarCellComponentLIZIZ, tabIds);
        }
    }

    public final ViewGroup vV(C849850XFk c849850XFk, ViewGroup viewGroup) throws Throwable {
        Context context = getContext();
        if (context == null) {
            return null;
        }
        C849830XFi c849830XFi = C849830XFi.LIZ;
        int iIntValue = ((Number) this.v.getValue()).intValue();
        HomeSideBarContainerViewModel homeSideBarContainerViewModel = this.z;
        if (homeSideBarContainerViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sideBarViewModel");
            homeSideBarContainerViewModel = null;
        }
        ViewGroup viewGroupLJIIL = c849830XFi.LJIIL(context, viewGroup, iIntValue, homeSideBarContainerViewModel.kl1(), c849850XFk, this.x, this.y);
        if (viewGroupLJIIL == null || viewGroupLJIIL.getChildCount() <= 0) {
            return null;
        }
        return viewGroupLJIIL;
    }

    public final boolean EV(String str, String str2) {
        C852740XQn c852740XQn = C852740XQn.LIZIZ;
        if (c852740XQn.isEnable() && c852740XQn.LIZJ(str, SideBarOfflineBizType.ENTRANCE) && Intrinsics.areEqual(str2, "common_lynx")) {
            SideBarMobHelper.LJIL(-1, str, "stop_loss", "lynx_load");
            C1BQX c1bqx = C1BQX.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("isOfflineComponent(): bizId = ");
            sb.append(str);
            sb.append(", businessType = ");
            sb.append(str2);
            sb.append(" is offline component !");
            c1bqx.LIZLLL("HomeSideBarFragV2", StringBuilderCache.release(sb));
            return true;
        }
        return false;
    }

    public final void GV(Runnable runnable, String str) {
        if (this.M) {
            runnable.run();
            return;
        }
        C395330FVg c395330FVgLIZIZ = C852830XQw.LIZIZ();
        if (c395330FVgLIZIZ != null) {
            c395330FVgLIZIZ.LIZJ("load_page_view_all");
        }
        C1BQX c1bqx = C1BQX.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("loadView start from:");
        sb.append(str);
        c1bqx.LIZLLL("HomeSideBarFragV2", StringBuilderCache.release(sb));
        this.M = true;
        DoubleColorBallAnimationView doubleColorBallAnimationView = this.H;
        if (doubleColorBallAnimationView != null) {
            doubleColorBallAnimationView.setVisibility(0);
        }
        DoubleColorBallAnimationView doubleColorBallAnimationView2 = this.H;
        if (doubleColorBallAnimationView2 != null) {
            doubleColorBallAnimationView2.startAnimate();
        }
        C395330FVg c395330FVgLIZIZ2 = C852830XQw.LIZIZ();
        if (c395330FVgLIZIZ2 != null) {
            c395330FVgLIZIZ2.LIZJ("thread_switch");
        }
        this.C.add(Observable.create(new AOSubscribeS86S1100000_20(this, str, 6)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS77S1200000_20(this, str, runnable, 1), new AConsumerS107S0100000_20((Function1) AFLambdaS378S0000000_20.get$arr$(BuildConfig.VERSION_CODE), 54)));
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) throws JSONException {
        ScrollableViewPager viewPager;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            C788130Up6.LIZ.getClass();
            IScrollSwitchAbility iScrollSwitchAbility = (IScrollSwitchAbility) C788130Up6.LJFF(IScrollSwitchAbility.class, activity);
            MainScrollableViewPager mainScrollableViewPager = null;
            if (iScrollSwitchAbility != null) {
                viewPager = iScrollSwitchAbility.getViewPager();
            } else {
                viewPager = null;
            }
            if (viewPager instanceof MainScrollableViewPager) {
                mainScrollableViewPager = (MainScrollableViewPager) viewPager;
            }
            this.f12658Y = mainScrollableViewPager;
            if (mainScrollableViewPager != null) {
                Object value = this.V0.getValue();
                List<InterfaceC852380XPd> list = mainScrollableViewPager.P4;
                if (list != null && !((ArrayList) list).contains(value)) {
                    ((ArrayList) mainScrollableViewPager.P4).add(value);
                }
            }
            MainScrollableViewPager mainScrollableViewPager2 = this.f12658Y;
            if (mainScrollableViewPager2 != null) {
                mainScrollableViewPager2.LIZJ(this);
            }
            if ((C0XT5.LIZ() || LargeFontModeService.LIZ().fontHotSwitchEnable()) && getScrollStateManager().isCurrentPager("page_side_bar")) {
                onPageSelected(getScrollStateManager().kl1("page_side_bar"));
            }
        }
        if (this.f12658Y == null) {
            Ensure.ensureNotReachHereWithLogType("HomeSideBar", new Throwable("mainRootViewPager is null"), "HomeSideBarFragV2_RootViewPagerNull");
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        ViewGroup frameLayout;
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        FrameLayout.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (HomeSideBarFrameSyncOpt.LIZ()) {
            frameLayout = new CheckHiddenFrameLayout(requireContext());
        } else {
            frameLayout = new FrameLayout(requireContext());
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new ViewGroup.LayoutParams(-1, -1));
        if (TiktokSkinHelper.isNightMode()) {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(requireContext(), R.color.__res_0x7f060e02);
        } else {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(requireContext(), R.color.white);
        }
        frameLayout.setBackgroundColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
        DoubleColorBallAnimationView doubleColorBallAnimationView = new DoubleColorBallAnimationView(requireContext(), null, "HomeSideBarFragmentV2");
        int iDp2px = UnitUtils.dp2px(32.0d);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(doubleColorBallAnimationView, new FrameLayout.LayoutParams(iDp2px, iDp2px));
        ViewGroup.LayoutParams layoutParams2 = doubleColorBallAnimationView.getLayoutParams();
        if ((layoutParams2 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams2) != null) {
            layoutParams.gravity = 17;
        }
        frameLayout.addView(doubleColorBallAnimationView);
        this.H = doubleColorBallAnimationView;
        doubleColorBallAnimationView.setStartAnimationAfterAttach(false);
        this.D = frameLayout;
        return frameLayout;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrolled(int i, float f, int i2) {
        if (i == 0) {
            View view = this.G;
            if (view != null) {
                view.setVisibility(0);
            }
            View view2 = this.G;
            if (view2 != null) {
                view2.setAlpha(1.0f - f);
            }
            if (f <= 0.8f) {
                float f2 = this.f12657X;
                if (f2 > 0.0f && f < f2 && this.p == 1 && !this.M) {
                    C0XRA c0xraLIZLLL = C852830XQw.LIZLLL();
                    if (c0xraLIZLLL != null) {
                        c0xraLIZLLL.LIZ("slide");
                    }
                    final boolean z = this.N;
                    GV(new Runnable() { // from class: X.0XRN
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() throws JSONException {
                            this.a.HV(z);
                        }
                    }, "pageScrolled");
                }
            }
        } else {
            View view3 = this.G;
            if (view3 != null) {
                view3.setVisibility(8);
            }
        }
        this.f12657X = f;
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x0199 A[Catch: Exception -> 0x01a9, TryCatch #0 {Exception -> 0x01a9, blocks: (B:58:0x00cd, B:60:0x00ec, B:63:0x00f5, B:65:0x00fb, B:68:0x0102, B:71:0x0109, B:73:0x010f, B:76:0x0118, B:78:0x0120, B:80:0x0126, B:83:0x012f, B:86:0x0136, B:89:0x013d, B:100:0x015b, B:103:0x0162, B:105:0x016f, B:107:0x0173, B:108:0x0177, B:111:0x0180, B:112:0x0183, B:114:0x018f, B:90:0x0141, B:93:0x014a, B:96:0x0151, B:99:0x0158, B:115:0x0199, B:118:0x01a0), top: B:122:0x00cd }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void CV(java.util.List<X.C849850XFk> r21, java.util.List<java.lang.String> r22, java.util.List<java.lang.String> r23) {
        /*
            Method dump skipped, instructions count: 463
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sidebar.HomeSideBarFragmentV2.CV(java.util.List, java.util.List, java.util.List):void");
    }
}
