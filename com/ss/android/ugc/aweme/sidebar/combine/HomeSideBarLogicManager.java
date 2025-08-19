package com.ss.android.ugc.aweme.sidebar.combine;

import X.AbstractC21647719h2;
import X.C0K7Y;
import X.C0USV;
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
import X.C0XPU;
import X.C0XR3;
import X.C0XR7;
import X.C0XR8;
import X.C0XR9;
import X.C0XRA;
import X.C0XRQ;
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
import X.C852630XQc;
import X.C852650XQe;
import X.C852740XQn;
import X.C852830XQw;
import X.C852940XRh;
import X.C852950XRi;
import X.C852960XRj;
import X.C852970XRk;
import X.C852990XRm;
import X.C853050XRs;
import X.C853060XRt;
import X.C853320XSt;
import X.C853480XTj;
import X.C868110Xuo;
import X.InterfaceC1234520i7b;
import X.InterfaceC2208891BQm;
import X.InterfaceC829820Wa9;
import X.InterfaceC852610XQa;
import X.RunnableC852810XQu;
import Y.ACListenerS57S0100000_20;
import Y.AConsumerS107S0100000_20;
import Y.AOSubscribeS86S1100000_20;
import Y.AObjectS158S0100000_20;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.view.accessibility.AccessibilityEvent;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.dux.drawable.DoubleColorBallAnimationView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.nita.Nita;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.ability.IMFPageAbility;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.base.ui.CommonPageFragment;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.homepage.api.CombineRequestScene;
import com.ss.android.ugc.aweme.homepage.operation.business.SideBarOfflineBizType;
import com.ss.android.ugc.aweme.im.sdk.providedservices.IMCoreService;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.sidebar.HomeSideBarDataViewModel;
import com.ss.android.ugc.aweme.sidebar.HomeSideBarServiceProxy;
import com.ss.android.ugc.aweme.sidebar.SideBarConst$ModuleUiType;
import com.ss.android.ugc.aweme.sidebar.SideBarMobHelper;
import com.ss.android.ugc.aweme.sidebar.SideBarNestedScrollView;
import com.ss.android.ugc.aweme.sidebar.api.SideBarDataExecutor;
import com.ss.android.ugc.aweme.sidebar.combine.HomeSideBarLogicManager;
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
import com.ss.android.ugc.aweme.utils.NavigationBarColorCaller;
import com.ss.android.ugc.aweme.utils.StatusBarColorCaller;
import com.ss.android.ugc.aweme.views.CheckHiddenFrameLayout;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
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
import kotlin.jvm.internal.ALambdaS102S1200000_20;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes14.dex */
public final class HomeSideBarLogicManager implements C0XPU {
    public final C0XR7 A;
    public boolean B;
    public final Lazy C;
    public final Lazy D;
    public final Lazy E;
    public C868110Xuo F;
    public C0XRQ G;
    public boolean H;
    public String H0;
    public C0XR3 I;

    /* renamed from: J, reason: collision with root package name */
    public C0XOW f12662J;
    public int K;
    public boolean L;
    public String L0;
    public boolean M;
    public boolean N;

    /* renamed from: O, reason: collision with root package name */
    public final Map<String, ViewGroup> f12663O;
    public ViewGroup P;
    public boolean P0;
    public String Q;
    public String R;
    public String S;
    public String T;
    public boolean U;
    public String V;
    public int V0;
    public String W;

    /* renamed from: X, reason: collision with root package name */
    public String f12664X;

    /* renamed from: Y, reason: collision with root package name */
    public String f12665Y;
    public String Z;
    public final CommonPageFragment a;
    public final C0XG6 b;
    public boolean b1;
    public C0XGF c;
    public HomeSideBarContainerViewModel d;
    public HomeSideBarDataViewModel e;
    public C0XRT f;
    public final CompositeDisposable g;
    public String g1;
    public LinearLayout h;
    public ConstraintLayout i;
    public View j;
    public DoubleColorBallAnimationView k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public int f12666m;
    public String n;
    public boolean o;
    public boolean p;
    public long p1;
    public boolean q;
    public volatile boolean r;
    public final Object s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f12667t;
    public SideBarNestedScrollView u;
    public boolean u1;
    public ViewGroup v;
    public AbstractC21647719h2 v1;
    public boolean w;
    public boolean x;
    public final List<Integer> x1;
    public AObjectS158S0100000_20 y;
    public final Lazy y1;
    public long z;

    @Override // X.InterfaceC853080XRv
    public final SideBarNestedScrollView A2() {
        return this.u;
    }

    @Override // X.InterfaceC853080XRv
    public final boolean A6() {
        return this.B;
    }

    @Override // X.C0XS0
    public final String LJI() {
        return this.W;
    }

    @Override // X.C0XS0
    public final String LJIIL() {
        return this.f12664X;
    }

    @Override // X.C0XS0
    public final boolean LJIILIIL() {
        return this.u1;
    }

    @Override // X.C0XS0
    public final long LJIILL() {
        return this.p1;
    }

    @Override // X.C0XS0
    public final String getEnterFrom() {
        return this.V;
    }

    @Override // X.C0XS0
    public final String getEnterMethod() {
        return this.R;
    }

    @Override // X.C0XS0
    public final int LIZ() {
        return LJIIJ();
    }

    @Override // X.InterfaceC853080XRv
    public final int pi() {
        return LJIIJ();
    }

    public final int LJIIJ() {
        return ((Number) this.y1.getValue()).intValue();
    }

    @Override // X.C0XS0
    public final String LJIILJJIL() {
        String str = this.f12665Y;
        if (str.length() == 0) {
            return this.S;
        }
        return str;
    }

    @Override // X.InterfaceC853080XRv
    public final Bitmap Yw() {
        ViewGroup viewGroup = this.P;
        if (viewGroup != null) {
            return C347330Dcm.LIZ(viewGroup);
        }
        return null;
    }

    @Override // X.InterfaceC853080XRv
    public final int Z3() {
        ViewGroup viewGroup = this.P;
        if (viewGroup != null) {
            return viewGroup.getWidth();
        }
        return 0;
    }

    public final AbstractC21647719h2 getScrollStateManager() {
        AbstractC21647719h2 abstractC21647719h2 = this.v1;
        if (abstractC21647719h2 != null) {
            return abstractC21647719h2;
        }
        Intrinsics.throwUninitializedPropertyAccessException("scrollStateManager");
        return null;
    }

    public final void LIZLLL() {
        C0XRZ c0xrz;
        if (!this.w) {
            this.b.LJIIL();
        }
        LifecycleOwner lifecycleOwnerLIZIZ = this.b.LIZIZ("more_function_page");
        if ((lifecycleOwnerLIZIZ instanceof C0XRZ) && (c0xrz = (C0XRZ) lifecycleOwnerLIZIZ) != null) {
            c0xrz.LJIIL();
        }
    }

    public final void LJJIII() {
        if (this.w) {
            BaseSideBarCellComponent baseSideBarCellComponentLIZIZ = this.b.LIZIZ("more_function_page");
            if (baseSideBarCellComponentLIZIZ != null) {
                baseSideBarCellComponentLIZIZ.LJIIJJI();
            }
        } else {
            this.b.LJIIJJI();
        }
        this.x = false;
    }

    @Override // X.InterfaceC853080XRv
    public final void Y1() {
        C1BQX.LIZIZ.LIZLLL("HomeSideBarLogicManager", "preFetch call");
        SideBarDataExecutor.LIZ(new Runnable() { // from class: X.0XR0
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                HomeSideBarContainerViewModel homeSideBarContainerViewModel = this.a.d;
                HomeSideBarContainerViewModel homeSideBarContainerViewModel2 = null;
                if (homeSideBarContainerViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("sideBarViewModel");
                    homeSideBarContainerViewModel = null;
                }
                C0XPC c0xpcBl1 = homeSideBarContainerViewModel.bl1();
                if (c0xpcBl1 != null) {
                    this.a.LJIIZILJ(c0xpcBl1);
                }
                HomeSideBarLogicManager homeSideBarLogicManager = this.a;
                if (homeSideBarLogicManager.K < 5) {
                    HomeSideBarDataViewModel homeSideBarDataViewModel = homeSideBarLogicManager.e;
                    if (homeSideBarDataViewModel == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("sideBarDataViewModel");
                        homeSideBarDataViewModel = null;
                    }
                    HomeSideBarContainerViewModel homeSideBarContainerViewModel3 = this.a.d;
                    if (homeSideBarContainerViewModel3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("sideBarViewModel");
                    } else {
                        homeSideBarContainerViewModel2 = homeSideBarContainerViewModel3;
                    }
                    homeSideBarDataViewModel.Yk1(homeSideBarContainerViewModel2.h, this.a.f12667t);
                    this.a.f12667t = false;
                    return;
                }
                C0XOO.LIZ();
            }
        });
    }

    public final void LJIIIZ() {
        FragmentActivity activity = this.a.getActivity();
        if (activity != null) {
            this.A.LIZ(activity);
        }
        HomeSideBarContainerViewModel homeSideBarContainerViewModel = this.d;
        if (homeSideBarContainerViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sideBarViewModel");
            homeSideBarContainerViewModel = null;
        }
        C0XPC c0xpcBl1 = homeSideBarContainerViewModel.bl1();
        if (c0xpcBl1 != null) {
            LJIIZILJ(c0xpcBl1);
        }
    }

    @Override // X.InterfaceC853080XRv
    public final ViewGroup x3() {
        KeyEvent.Callback callbackInflate;
        ViewStub viewStub;
        if (this.v == null) {
            ViewGroup viewGroup = this.P;
            ViewGroup viewGroup2 = null;
            if (viewGroup != null && (viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.rkb)) != null) {
                callbackInflate = viewStub.inflate();
            } else {
                callbackInflate = null;
            }
            if (callbackInflate instanceof ViewGroup) {
                viewGroup2 = (ViewGroup) callbackInflate;
            }
            this.v = viewGroup2;
        }
        return this.v;
    }

    @Override // X.InterfaceC853080XRv
    public final void yL() {
        String str;
        String str2 = this.V;
        if (this.T.length() == 0) {
            str = "slide";
        } else {
            str = this.T;
        }
        String str3 = this.f12665Y;
        if (str3.length() == 0) {
            str3 = this.S;
        }
        SideBarMobHelper.LJIIIIZZ(str2, str, str3, this.W, this.Z);
    }

    public final void LJ() {
        C1BN0 mPFTabChangeAbility;
        C0XGF c0xgf = this.c;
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
        this.c = null;
        this.b.LJII();
        LinearLayout linearLayout = this.h;
        if (linearLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(linearLayout);
        }
        ConstraintLayout constraintLayout = this.i;
        if (constraintLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(constraintLayout);
        }
        this.p = false;
        ((LinkedHashMap) C849890XFo.LIZ).clear();
        ((LinkedHashMap) C849890XFo.LIZIZ).clear();
        C849890XFo.LIZJ.clear();
    }

    public final void LJJII() {
        if (this.L && this.N) {
            if (SideBarLoadOptV1AB.LIZIZ()) {
                LJJIIJZLJL();
            }
            C395330FVg c395330FVgLIZIZ = C852830XQw.LIZIZ();
            if (c395330FVgLIZIZ != null) {
                c395330FVgLIZIZ.LIZJ("dispatch_component_show");
            }
            this.x = true;
            if (this.w) {
                BaseSideBarCellComponent baseSideBarCellComponentLIZIZ = this.b.LIZIZ("more_function_page");
                if (baseSideBarCellComponentLIZIZ != null) {
                    baseSideBarCellComponentLIZIZ.LJIJ();
                }
            } else {
                this.b.LJIJ();
            }
            C395330FVg c395330FVgLIZIZ2 = C852830XQw.LIZIZ();
            if (c395330FVgLIZIZ2 != null) {
                c395330FVgLIZIZ2.LIZIZ("dispatch_component_show");
            }
            ThreadUtils.runOnUiThread((Runnable) this.C.getValue());
        }
    }

    /* JADX WARN: Type inference failed for: r0v21, types: [X.0XR3] */
    public final void LJIIIIZZ() {
        FragmentActivity activity;
        FragmentActivity activity2;
        if (this.H) {
            return;
        }
        C1BQX c1bqx = C1BQX.LIZIZ;
        c1bqx.LIZLLL("HomeSideBarLogicManager", "doOnRenderFirstFrame call");
        this.H = true;
        C868110Xuo c868110Xuo = this.F;
        if (c868110Xuo != null) {
            C20092213cj.b.LJI(c868110Xuo);
        }
        this.F = null;
        C0XRQ c0xrq = this.G;
        if (c0xrq != null) {
            ThreadUtils.LIZ(c0xrq);
        }
        this.G = null;
        if (SideBarLoadOptV1AB.LIZ() || SideBarLoadOptV1AB.LIZLLL()) {
            ThreadUtils.LIZJ(((Number) SideBarFirstFrameTaskDelay.LIZ.getValue()).longValue() - 1000, new Runnable() { // from class: X.0XRB
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ExecutorService backgroundExecutor = ThreadPoolHelper.getBackgroundExecutor();
                    final HomeSideBarLogicManager homeSideBarLogicManager = this.a;
                    backgroundExecutor.submit(new Runnable() { // from class: X.0XQo
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            HomeSideBarLogicManager homeSideBarLogicManager2 = homeSideBarLogicManager;
                            if (!homeSideBarLogicManager2.u1 && !homeSideBarLogicManager2.a.isDestroyed() && homeSideBarLogicManager.a.getActivity() != null) {
                                FragmentActivity activity3 = homeSideBarLogicManager.a.getActivity();
                                if (activity3 != null && activity3.isFinishing()) {
                                    return;
                                }
                                FragmentActivity activity4 = homeSideBarLogicManager.a.getActivity();
                                if (activity4 != null && activity4.isDestroyed()) {
                                    return;
                                }
                                if (SideBarLoadOptV1AB.LIZLLL()) {
                                    if (System.currentTimeMillis() - ((Keva) homeSideBarLogicManager.l.getValue()).getLong("LAST_OPEN_TIME", 0L) > ((Number) SideBarPreloadThresholdAB.LIZ.getValue()).intValue() * 86400000) {
                                        return;
                                    }
                                    homeSideBarLogicManager.LJIIIZ();
                                    return;
                                }
                                if (!SideBarLoadOptV1AB.LIZ()) {
                                    return;
                                }
                                homeSideBarLogicManager.LJIIIZ();
                            }
                        }
                    });
                }
            });
        }
        if (this.K >= 5 || this.a.isDestroyed() || this.a.getActivity() == null || (((activity = this.a.getActivity()) != null && activity.isFinishing()) || ((activity2 = this.a.getActivity()) != null && activity2.isDestroyed()))) {
            c1bqx.LIZLLL("HomeSideBarLogicManager", "fragment or activity destroyed, not registerMemoryClean");
            return;
        }
        if (this.I == null) {
            this.I = new InterfaceC2208891BQm() { // from class: X.0XR3
                @Override // X.InterfaceC2208891BQm
                public final void LIZ() {
                }

                @Override // X.InterfaceC2208891BQm
                public final void LIZIZ(final Function1<? super Boolean, Unit> recycleResult) {
                    Intrinsics.checkNotNullParameter(recycleResult, "recycleResult");
                    C1BQX.LIZIZ.LIZLLL("HomeSideBarLogicManager", "onSideBarRecycle call");
                    final HomeSideBarLogicManager homeSideBarLogicManager = this.LIZ;
                    ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0XQz
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            HomeSideBarLogicManager homeSideBarLogicManager2 = homeSideBarLogicManager;
                            if (!homeSideBarLogicManager2.u1 && homeSideBarLogicManager2.K < 5) {
                                homeSideBarLogicManager2.LJJIIJ("SideBarRecycle");
                                recycleResult.invoke(Boolean.TRUE);
                                return;
                            }
                            C1BQX c1bqx2 = C1BQX.LIZIZ;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("onSideBarRecycle not run. sideBarOpening: ");
                            sb.append(homeSideBarLogicManager.u1);
                            sb.append(", state: ");
                            sb.append(homeSideBarLogicManager.K);
                            c1bqx2.LIZLLL("HomeSideBarLogicManager", StringBuilderCache.release(sb));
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
        iHomePageRecyclePitayaAbility.dn0(this.I);
    }

    public final void LJJIIJZLJL() {
        String strLIZIZ;
        final View viewLJJ;
        List<C849850XFk> listLJI;
        C849850XFk c849850XFk;
        List<C0XHP> listLIZJ;
        C0XHP c0xhp;
        Context context;
        final View view;
        ViewGroup viewGroup;
        if (this.j == null && (context = this.a.getContext()) != null) {
            View view2 = new View(context);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, new FrameLayout.LayoutParams(-1, -1));
            view2.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(view2.getContext(), R.color.__res_0x7f060261));
            view2.setTag("home_sidebar");
            view2.setImportantForAccessibility(1);
            view2.setContentDescription(view2.getContext().getString(R.string.__res_0x7f113959));
            this.j = view2;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS57S0100000_20(this, 164));
            View view3 = this.j;
            if (view3 != null) {
                view3.setVisibility(8);
            }
            View view4 = this.j;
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
                viewGroup.addView(this.j);
            }
            View view5 = this.j;
            if (view5 != null) {
                ViewCompat.setAccessibilityDelegate(view5, new AccessibilityDelegateCompat() { // from class: X.0XQt
                    @Override // androidx.core.view.AccessibilityDelegateCompat
                    public final boolean dispatchPopulateAccessibilityEvent(View host, AccessibilityEvent event) {
                        ViewGroup viewGroup2;
                        int id;
                        Intrinsics.checkNotNullParameter(host, "host");
                        Intrinsics.checkNotNullParameter(event, "event");
                        if (event.getEventType() == 32768 && this.a.j != null) {
                            Integer numValueOf = Integer.valueOf(host.getId());
                            View view6 = this.a.j;
                            Integer numValueOf2 = null;
                            if (view6 != null) {
                                numValueOf2 = Integer.valueOf(view6.getId());
                            }
                            if (Intrinsics.areEqual(numValueOf, numValueOf2)) {
                                View view7 = view;
                                if ((view7 instanceof ViewGroup) && (viewGroup2 = (ViewGroup) view7) != null) {
                                    HomeSideBarLogicManager homeSideBarLogicManager = this.a;
                                    View view8 = homeSideBarLogicManager.j;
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
                                                ((ArrayList) homeSideBarLogicManager.x1).add(Integer.valueOf(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getImportantForAccessibility()));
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
        View view6 = this.j;
        if (view6 != null) {
            view6.setClickable(true);
            view6.setVisibility(0);
            view6.setAlpha(1.0f);
            getScrollStateManager().i.setValue(Boolean.TRUE);
            if (C2264731Dds.LIZJ()) {
                HomeSideBarContainerViewModel homeSideBarContainerViewModel = this.d;
                if (homeSideBarContainerViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("sideBarViewModel");
                    homeSideBarContainerViewModel = null;
                }
                C0XPC c0xpcBl1 = homeSideBarContainerViewModel.bl1();
                if (c0xpcBl1 == null || (listLJI = c0xpcBl1.LJI()) == null || (c849850XFk = (C849850XFk) CollectionsKt___CollectionsKt.first((List) listLJI)) == null || (listLIZJ = c849850XFk.LIZJ()) == null || (c0xhp = (C0XHP) CollectionsKt___CollectionsKt.first((List) listLIZJ)) == null || (strLIZIZ = c0xhp.LIZIZ()) == null) {
                    strLIZIZ = "";
                }
                BaseSideBarCellComponent baseSideBarCellComponentLIZIZ = this.b.LIZIZ(strLIZIZ);
                if (baseSideBarCellComponentLIZIZ != null && (viewLJJ = BaseSideBarCellComponent.LJJ(baseSideBarCellComponentLIZIZ)) != null) {
                    TimonTransmit.android_view_View_postDelayed(viewLJJ, new Runnable() { // from class: X.0XRH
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
    }

    @Override // X.InterfaceC853080XRv
    public final void GJ(String enterStatus) {
        Intrinsics.checkNotNullParameter(enterStatus, "enterStatus");
        this.f12665Y = enterStatus;
    }

    @Override // X.InterfaceC853080XRv
    public final void Gw(String componentId) {
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        this.f12664X = componentId;
    }

    @Override // X.InterfaceC853080XRv
    public final void mP(String businessId) {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        this.W = businessId;
    }

    @Override // X.InterfaceC853080XRv
    public final void setEnterFrom(String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.V = enterFrom;
    }

    @Override // X.InterfaceC853080XRv
    public final void setQuitMethod(String method) {
        Intrinsics.checkNotNullParameter(method, "method");
        this.L0 = method;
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
        this.Z = businessId;
    }

    @Override // X.C0XPU
    public final void W71(String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        this.H0 = "none";
        this.L0 = "none";
    }

    @Override // X.C0XPU
    public final void jz0(String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        View view = this.j;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    @Override // X.InterfaceC853080XRv
    public final void vm(String str) {
        String str2 = this.V;
        String str3 = this.H0;
        String str4 = this.f12665Y;
        if (str4.length() == 0) {
            str4 = this.S;
        }
        if (str == null) {
            str = this.H0;
        }
        SideBarMobHelper.LJIIIZ(str2, str3, str4, str, this.W);
    }

    public final void LJJIIZI(C0XPC c0xpc) {
        this.b.LJIILIIL();
        LJIL(c0xpc);
        LJJII();
        this.o = true;
        HomeSideBarDataViewModel homeSideBarDataViewModel = this.e;
        HomeSideBarContainerViewModel homeSideBarContainerViewModel = null;
        if (homeSideBarDataViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sideBarDataViewModel");
            homeSideBarDataViewModel = null;
        }
        HomeSideBarContainerViewModel homeSideBarContainerViewModel2 = this.d;
        if (homeSideBarContainerViewModel2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sideBarViewModel");
        } else {
            homeSideBarContainerViewModel = homeSideBarContainerViewModel2;
        }
        homeSideBarDataViewModel.Yk1(homeSideBarContainerViewModel.h, true);
    }

    @Override // X.C0XPU
    public final void onPause(String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        if (Intrinsics.areEqual(this.Q, from) && this.N) {
            this.N = false;
            if (C0XJZ.LIZJ > 0) {
                C0XJZ.LIZLLL = SystemClock.elapsedRealtime() - C0XJZ.LIZJ;
                C0XJZ.LIZJ = SystemClock.elapsedRealtime();
            }
            if (this.L) {
                LJJIII();
            }
            C0XR9 c0xr9LIZJ = C852830XQw.LIZJ();
            if (c0xr9LIZJ != null) {
                c0xr9LIZJ.LIZ();
            }
        }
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
            this.f12662J = event;
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void testShowCellBubbleEvent(C852940XRh event) {
        Intrinsics.checkNotNullParameter(event, "event");
        C1BQX c1bqx = C1BQX.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("testShowCellBubbleEvent event:");
        sb.append(event);
        c1bqx.LIZLLL("HomeSideBarLogicManager", StringBuilderCache.release(sb));
        if (this.f == null) {
            Intrinsics.throwUninitializedPropertyAccessException("homeSideBarAbility");
        }
        throw null;
    }

    public final void LIZJ(String str) {
        String str2;
        if (Intrinsics.areEqual(str, "homepage_profile")) {
            str2 = "right_sidebar";
        } else {
            str2 = "left_sidebar";
        }
        if (Intrinsics.areEqual(str2, this.Q)) {
            return;
        }
        if (this.P != null && ((LinkedHashMap) this.f12663O).get(str2) != null) {
            ViewGroup viewGroup = this.P;
            if (viewGroup != null) {
                ViewExtensionsKt.LJIIIZ(viewGroup);
                ViewGroup viewGroup2 = (ViewGroup) ((LinkedHashMap) this.f12663O).get(str2);
                if (viewGroup2 != null) {
                    viewGroup2.addView(viewGroup);
                }
                this.Q = str2;
            }
            ((LinkedHashMap) this.f12663O).get(str2);
            return;
        }
        C1BQX c1bqx = C1BQX.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("changeViewPosition, sidebarContentRootView=");
        sb.append(this.P);
        sb.append(", rootViewMap[from]=");
        sb.append(((LinkedHashMap) this.f12663O).get(str2));
        c1bqx.LIZ("HomeSideBarLogicManager", StringBuilderCache.release(sb));
    }

    @Override // X.C0XPU
    public final void Tl0(String from) {
        View view;
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(from, "from");
        if (this.K >= 5) {
            return;
        }
        View view2 = this.j;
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
        LJ();
        this.q = false;
        this.I = null;
        C0XRW iHomePageRecyclePitayaAbility = EzHomePage.getIHomePageRecyclePitayaAbility();
        if (iHomePageRecyclePitayaAbility != null) {
            iHomePageRecyclePitayaAbility.dn0(null);
        }
        this.K = 5;
    }

    @Override // X.C0XPU
    public final void onResume(String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        if (Intrinsics.areEqual(this.Q, from) && !this.N) {
            this.N = true;
            if (C0XJZ.LIZJ > 0) {
                C0XJZ.LIZJ = SystemClock.elapsedRealtime();
            }
            LJJII();
            C0XOW c0xow = this.f12662J;
            this.f12662J = null;
            if (c0xow != null) {
                SideBarMobHelper.LJFF(System.currentTimeMillis() - c0xow.LJI, c0xow.LIZ, c0xow.LIZJ, c0xow.LIZLLL, c0xow.LJ, c0xow.LJFF);
            }
        }
    }

    @Subscribe(sticky = true, threadMode = ThreadMode.MAIN)
    public final void onSideBarWillHotSwitchEvent(C0XP3 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        int i = event.LIZ;
        if (i == 2 || (i == 1 && !this.u1)) {
            C1BQX c1bqx = C1BQX.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("hot switch now type = ");
            sb.append(event.LIZ);
            sb.append(", isSideBarOpen = ");
            sb.append(this.u1);
            c1bqx.LIZLLL("HomeSideBarLogicManager", StringBuilderCache.release(sb));
            int i2 = event.LIZ;
            C1241530iIu.LIZIZ.LIZ().post(new RunnableC852810XQu(event.LIZIZ, i2, this));
        } else {
            String str = event.LIZIZ;
            this.f12666m = i;
            this.n = str;
            C1BQX.LIZIZ.LIZLLL("HomeSideBarLogicManager", "wait for hot switch");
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
        c1bqx.LIZLLL("HomeSideBarLogicManager", StringBuilderCache.release(sb));
        C0XRT c0xrt = null;
        if (event.LIZ) {
            C0XRT c0xrt2 = this.f;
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
        C0XRT c0xrt3 = this.f;
        if (c0xrt3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("homeSideBarAbility");
        } else {
            c0xrt = c0xrt3;
        }
        c0xrt.LJLL(true);
    }

    @Override // X.C0XPU
    public final void uz(String from) {
        String strCurrentShowTab;
        Intrinsics.checkNotNullParameter(from, "from");
        C1BQX c1bqx = C1BQX.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onViewCreated ");
        sb.append(from);
        c1bqx.LIZLLL("HomeSideBarLogicManager", StringBuilderCache.release(sb));
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility != null) {
            strCurrentShowTab = bottomTabAbility.currentShowTab();
        } else {
            strCurrentShowTab = null;
        }
        LIZJ(strCurrentShowTab);
        if (this.K >= 2) {
            return;
        }
        C1BN0 mPFTabChangeAbility = EzHomePage.getMPFTabChangeAbility(null);
        if (mPFTabChangeAbility != null) {
            mPFTabChangeAbility.yV(new InterfaceC1234520i7b() { // from class: X.0XRJ
                @Override // X.InterfaceC1234520i7b
                public final void LJLLLLLL(String tabId, C14ED otherTabChangeInfo) {
                    Intrinsics.checkNotNullParameter(tabId, "tabId");
                    Intrinsics.checkNotNullParameter(otherTabChangeInfo, "otherTabChangeInfo");
                    this.a.LIZJ(tabId);
                }
            }, "root");
        }
        this.K = 2;
    }

    public HomeSideBarLogicManager(CommonPageFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = fragment;
        this.b = new C0XG6();
        this.g = new CompositeDisposable();
        this.l = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(603));
        this.n = "";
        this.s = new Object();
        this.f12667t = true;
        this.A = new C0XR7();
        this.C = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS851S0100000_20(this, 730));
        this.D = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 732));
        this.E = LazyKt__LazyJVMKt.lazy(new ALambdaS851S0100000_20(this, 731));
        this.f12663O = new LinkedHashMap();
        this.Q = "";
        this.R = "";
        this.S = "none";
        this.T = "";
        this.V = "";
        this.W = "";
        this.f12664X = "";
        this.f12665Y = "";
        this.H0 = "none";
        this.L0 = "none";
        this.g1 = "";
        this.x1 = new ArrayList();
        this.y1 = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(602));
    }

    public final boolean LJIIZILJ(C0XPC c0xpc) {
        C849850XFk c849850XFk;
        Object next;
        if (this.r) {
            return false;
        }
        C395330FVg c395330FVgLIZIZ = C852830XQw.LIZIZ();
        if (c395330FVgLIZIZ != null) {
            c395330FVgLIZIZ.LIZJ("init_components");
        }
        synchronized (this.s) {
            if (this.r) {
                return false;
            }
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            LJIJ(c0xpc.LJI(), arrayList, arrayList2);
            LJIJ(c0xpc.LIZ(), arrayList, arrayList2);
            HomeSideBarContainerViewModel homeSideBarContainerViewModel = this.d;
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
                HomeSideBarContainerViewModel homeSideBarContainerViewModel3 = this.d;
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
            HomeSideBarContainerViewModel homeSideBarContainerViewModel4 = this.d;
            if (homeSideBarContainerViewModel4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sideBarViewModel");
                homeSideBarContainerViewModel4 = null;
            }
            SideBarMobHelper.LJIJJLI(homeSideBarContainerViewModel4.j, strLIZIZ, arrayList, arrayList2);
            this.r = true;
            C1BQX c1bqx = C1BQX.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("initComponentsManager, loadedIds:");
            HomeSideBarContainerViewModel homeSideBarContainerViewModel5 = this.d;
            if (homeSideBarContainerViewModel5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sideBarViewModel");
                homeSideBarContainerViewModel5 = null;
            }
            sb.append(homeSideBarContainerViewModel5.fl1());
            sb.append(", dynamicBizId:");
            HomeSideBarContainerViewModel homeSideBarContainerViewModel6 = this.d;
            if (homeSideBarContainerViewModel6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("sideBarViewModel");
            } else {
                homeSideBarContainerViewModel2 = homeSideBarContainerViewModel6;
            }
            sb.append(homeSideBarContainerViewModel2.h);
            sb.append(", unloadBizIds:");
            sb.append(arrayList2);
            c1bqx.LIZLLL("HomeSideBarLogicManager", StringBuilderCache.release(sb));
            C395330FVg c395330FVgLIZIZ2 = C852830XQw.LIZIZ();
            if (c395330FVgLIZIZ2 != null) {
                c395330FVgLIZIZ2.LIZIZ("init_components");
            }
            return true;
        }
    }

    public final void LJJIIJ(String str) {
        Integer numValueOf;
        synchronized (this.s) {
            C1BQX c1bqx = C1BQX.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("releaseComponents, from: ");
            sb.append(str);
            c1bqx.LIZLLL("HomeSideBarLogicManager", StringBuilderCache.release(sb));
            if (this.L && this.N) {
                this.b.LJIILJJIL();
            }
            C0XHA.g = "";
            C0XRT c0xrt = this.f;
            C0XRT c0xrt2 = null;
            if (c0xrt == null) {
                Intrinsics.throwUninitializedPropertyAccessException("homeSideBarAbility");
                c0xrt = null;
            }
            c0xrt.LJJLIIIIJ("component_release");
            LJ();
            this.b.LJIIIZ();
            this.b.LIZJ();
            HomeSideBarContainerViewModel homeSideBarContainerViewModel = this.d;
            if (homeSideBarContainerViewModel != null) {
                homeSideBarContainerViewModel.h.clear();
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("sideBarViewModel not init, fragment:");
                sb2.append(this.a.hashCode());
                sb2.append(", activity:");
                FragmentActivity activity = this.a.getActivity();
                if (activity != null) {
                    numValueOf = Integer.valueOf(activity.hashCode());
                } else {
                    numValueOf = null;
                }
                sb2.append(numValueOf);
                c1bqx.LIZ("HomeSideBarLogicManager", StringBuilderCache.release(sb2));
            }
            C0XRT c0xrt3 = this.f;
            if (c0xrt3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("homeSideBarAbility");
            } else {
                c0xrt2 = c0xrt3;
            }
            c0xrt2.LJJLIIIJLLLLLLLZ();
            this.r = false;
            this.o = false;
            this.w = false;
            this.f12667t = true;
        }
    }

    @Override // X.C0XPU
    public final void LJJL(String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        if (this.K >= 6) {
            return;
        }
        C868110Xuo c868110Xuo = this.F;
        if (c868110Xuo != null) {
            C20092213cj.b.LJI(c868110Xuo);
        }
        C0XRT c0xrt = null;
        this.F = null;
        C0XRQ c0xrq = this.G;
        if (c0xrq != null) {
            ThreadUtils.LIZ(c0xrq);
        }
        this.G = null;
        this.f12666m = 0;
        this.n = "";
        EzHomePage.INSTANCE.clearHomeSideBarLifecycleOwner(this.a);
        this.g.dispose();
        this.b.LJIIIZ();
        this.b.LIZJ();
        HomeSideBarServiceProxy homeSideBarServiceProxy = HomeSideBarServiceProxy.INSTANCE;
        C0XRT c0xrt2 = this.f;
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
            interfaceC852610XQaLIZLLL.LIZLLL((C852630XQc) this.D.getValue());
        }
        C852740XQn c852740XQn = C852740XQn.LIZIZ;
        if (c852740XQn.isEnable()) {
            c852740XQn.LIZ((C852650XQe) this.E.getValue());
        }
        ((LinkedHashMap) C852830XQw.LIZIZ).clear();
        this.K = 6;
        C0XJ6 c0xj6 = C0XJ6.LIZ;
        C0XJ6.LJFF();
    }

    @Override // X.InterfaceC853080XRv
    public final void LLLIZZ(final String businessId) {
        int i;
        C0XHH c0xhh;
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        if (businessId.length() == 0) {
            return;
        }
        this.B = true;
        C1BQX c1bqx = C1BQX.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("scrollToBizView, current state:");
        sb.append(this.b.a);
        sb.append(" bizId:");
        sb.append(businessId);
        sb.append(", current in sidebar:");
        sb.append(this.P0);
        c1bqx.LIZLLL("HomeSideBarLogicManager", StringBuilderCache.release(sb));
        LifecycleOwner lifecycleOwner = (BaseSideBarCellComponent) this.b.LIZIZ(businessId);
        int i2 = this.b.a;
        if (i2 >= 2) {
            if (i2 < 5 && (lifecycleOwner instanceof C0XHH) && (c0xhh = (C0XHH) lifecycleOwner) != null) {
                c0xhh.LJI();
            }
        } else {
            C0XHA.g = businessId;
        }
        if (this.P0 && this.V0 == 0 && (i = this.b.a) >= 2 && i < 5) {
            this.g1 = "";
            ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0XQr
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C0XRZ c0xrz;
                    final HomeSideBarLogicManager homeSideBarLogicManager = this.a;
                    String str = businessId;
                    BaseSideBarCellComponent baseSideBarCellComponentLIZIZ = homeSideBarLogicManager.b.LIZIZ(str);
                    if (baseSideBarCellComponentLIZIZ == null) {
                        LifecycleOwner lifecycleOwnerLIZIZ = homeSideBarLogicManager.b.LIZIZ("more_function_page");
                        if ((lifecycleOwnerLIZIZ instanceof C0XRZ) && (c0xrz = (C0XRZ) lifecycleOwnerLIZIZ) != null) {
                            c0xrz.LLLIZZ(str);
                        }
                    } else {
                        View viewLJJ = BaseSideBarCellComponent.LJJ(baseSideBarCellComponentLIZIZ);
                        if (viewLJJ != null) {
                            SideBarNestedScrollView sideBarNestedScrollView = homeSideBarLogicManager.u;
                            if (sideBarNestedScrollView != null) {
                                sideBarNestedScrollView.LJFF(viewLJJ);
                            }
                        } else {
                            C1BQX c1bqx2 = C1BQX.LIZIZ;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("scrollToBizImmediately business_id:");
                            sb2.append(str);
                            sb2.append(", not found view");
                            c1bqx2.LIZLLL("HomeSideBarLogicManager", StringBuilderCache.release(sb2));
                        }
                    }
                    ThreadUtils.LIZJ(300L, new Runnable() { // from class: X.0XRF
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            HomeSideBarLogicManager homeSideBarLogicManager2 = homeSideBarLogicManager;
                            homeSideBarLogicManager2.B = false;
                            C0XRT c0xrt = homeSideBarLogicManager2.f;
                            if (c0xrt == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("homeSideBarAbility");
                                c0xrt = null;
                            }
                            c0xrt.LJJIJIL();
                        }
                    });
                }
            });
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("scrollToBizView, current state:");
        sb2.append(this.b.a);
        sb2.append(" bizId:");
        sb2.append(businessId);
        sb2.append(", current in sidebar:");
        sb2.append(this.P0);
        c1bqx.LIZLLL("HomeSideBarLogicManager", StringBuilderCache.release(sb2));
        this.g1 = businessId;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0068  */
    @Override // X.C0XPU
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void gM0(java.lang.String r8) throws org.json.JSONException {
        /*
            r7 = this;
            java.lang.String r0 = "from"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            r3 = 1
            r7.L = r3
            r4 = 0
            r7.M = r4
            com.ss.android.ugc.aweme.ability.EzHomePage r0 = com.ss.android.ugc.aweme.ability.EzHomePage.INSTANCE
            X.0XF5 r0 = r0.getHomeSideBarEntranceAbility()
            java.lang.String r2 = "none"
            if (r0 == 0) goto L1b
            java.lang.String r0 = r0.LJIILIIL()
            if (r0 != 0) goto L1c
        L1b:
            r0 = r2
        L1c:
            r7.S = r0
            long r0 = android.os.SystemClock.elapsedRealtime()
            r7.p1 = r0
            X.C0XJZ.LIZ = r4
            X.C0XJZ.LIZIZ = r4
            long r0 = android.os.SystemClock.elapsedRealtime()
            X.C0XJZ.LIZJ = r0
            r0 = 0
            X.C0XJZ.LIZLLL = r0
            X.0XSh r1 = com.ss.android.ugc.aweme.homepage.touch.IMsgReachSideBarEntranceService.LIZ
            boolean r0 = r1.Y()
            if (r0 == 0) goto L40
            java.util.Map r0 = r1.LJII()
            X.C0XJZ.LJ = r0
        L40:
            java.lang.String r0 = r7.V
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L6c
            com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility r0 = com.ss.android.ugc.aweme.ability.EzHomePage.getBottomTabAbility()
            if (r0 == 0) goto L68
            java.lang.String r1 = r0.currentShowTab()
            if (r1 == 0) goto L68
            java.lang.String r0 = "homepage_home"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto Lc2
            com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility r0 = com.ss.android.ugc.aweme.ability.EzHomePage.getTopTabAbility()
            if (r0 == 0) goto L68
            java.lang.String r1 = r0.currentShowTab(r3)
            if (r1 != 0) goto L6a
        L68:
            java.lang.String r1 = "unknown"
        L6a:
            r7.V = r1
        L6c:
            r7.yL()
            boolean r0 = r7.p
            X.0XRP r1 = new X.0XRP
            r1.<init>()
            java.lang.String r0 = "visibleToUser"
            r7.LJJ(r1, r0)
            java.lang.String r6 = r7.H0
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r2)
            java.lang.String r5 = "click"
            if (r0 != 0) goto L8d
            java.lang.String r0 = r7.H0
            int r0 = r0.length()
            if (r0 != 0) goto La6
        L8d:
            r7.H0 = r5
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "onPageSelected, enter home sidebar method empty:"
            r1.append(r0)
            r1.append(r6)
            java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.1BQX r1 = X.C1BQX.LIZIZ
            java.lang.String r0 = "HomeSideBarLogicManager"
            r1.LIZ(r0, r2)
        La6:
            r7.vm(r6)
            java.lang.String r0 = r7.H0
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r5)
            if (r0 != 0) goto Lb8
            java.lang.String r1 = r7.H0
            java.lang.String r0 = ""
            com.ss.android.ugc.aweme.sidebar.mob.SideBarMonitorHelper.LIZLLL(r4, r1, r0)
        Lb8:
            int r0 = r7.V0
            if (r0 != 0) goto Lbf
            r7.LIZLLL()
        Lbf:
            r7.P0 = r3
            return
        Lc2:
            java.lang.String r0 = "homepage_profile"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L6a
            java.lang.String r1 = "personal_homepage"
            goto L6a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sidebar.combine.HomeSideBarLogicManager.gM0(java.lang.String):void");
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [X.0Xuo, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.0XRQ, java.lang.Runnable] */
    @Override // X.C0XPU
    public final void LLJJJ(String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        C1BQX c1bqx = C1BQX.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("oncreate ");
        sb.append(from);
        c1bqx.LIZLLL("HomeSideBarLogicManager", StringBuilderCache.release(sb));
        if (this.K >= 1) {
            return;
        }
        FragmentActivity activity = this.a.getActivity();
        if (activity != null) {
            AbstractC21647719h2.w.getClass();
            AbstractC21647719h2 abstractC21647719h2LIZ = C565630M0g.LIZ(activity);
            Intrinsics.checkNotNullParameter(abstractC21647719h2LIZ, "<set-?>");
            this.v1 = abstractC21647719h2LIZ;
            Integer numValueOf = null;
            if (C0XT5.LIZ()) {
                InterfaceC829820Wa9 homeSideBarAbility = EzHomePage.INSTANCE.getHomeSideBarAbility();
                Intrinsics.checkNotNull(homeSideBarAbility, "null cannot be cast to non-null type com.ss.android.ugc.aweme.ability.ISideBarAbilityExt");
                this.f = (C0XRT) homeSideBarAbility;
                C853060XRt c853060XRt = new C853060XRt(this.a, this, this.b);
                C0XRT c0xrt = this.f;
                if (c0xrt == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("homeSideBarAbility");
                    c0xrt = null;
                }
                c0xrt.LJLIIIL(c853060XRt, this);
            } else {
                C853050XRs c853050XRs = new C853050XRs(this.a, this, this.b);
                this.f = c853050XRs;
                C788130Up6 c788130Up6 = C788130Up6.LIZ;
                CommonPageFragment commonPageFragment = this.a;
                c788130Up6.getClass();
                C788130Up6.LIZ(InterfaceC829820Wa9.class, c853050XRs, commonPageFragment);
                EzHomePage.INSTANCE.setHomeSideBarLifecycleOwner(this.a);
            }
            HomeSideBarServiceProxy homeSideBarServiceProxy = HomeSideBarServiceProxy.INSTANCE;
            C0XRT c0xrt2 = this.f;
            if (c0xrt2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("homeSideBarAbility");
                c0xrt2 = null;
            }
            homeSideBarServiceProxy.notifySideBarAbilityEnable(true, c0xrt2);
            this.e = (HomeSideBarDataViewModel) ViewModelProviders.of(activity).get(HomeSideBarDataViewModel.class);
            HomeSideBarContainerViewModel homeSideBarContainerViewModel = (HomeSideBarContainerViewModel) ViewModelProviders.of(activity).get(HomeSideBarContainerViewModel.class);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("sideBarViewModel create, fragment:");
            sb2.append(this.a.hashCode());
            sb2.append(", activity:");
            FragmentActivity activity2 = this.a.getActivity();
            if (activity2 != null) {
                numValueOf = Integer.valueOf(activity2.hashCode());
            }
            sb2.append(numValueOf);
            c1bqx.LIZLLL("HomeSideBarLogicManager", StringBuilderCache.release(sb2));
            homeSideBarContainerViewModel.r.observe(this.a, new AObjectS158S0100000_20(this, 109));
            homeSideBarContainerViewModel.s.observe(this.a, new AObjectS158S0100000_20(this, 110));
            this.d = homeSideBarContainerViewModel;
            EventBusWrapper.register(this);
            InterfaceC852610XQa interfaceC852610XQaLIZLLL = C853320XSt.LIZIZ.LIZLLL("homepage");
            if (interfaceC852610XQaLIZLLL != null) {
                interfaceC852610XQaLIZLLL.LJ(this.a, (C852630XQc) this.D.getValue());
            }
            C852740XQn c852740XQn = C852740XQn.LIZIZ;
            if (c852740XQn.isEnable()) {
                c852740XQn.LIZIZ((C852650XQe) this.E.getValue());
            }
        }
        if (SideBarLoadOptV1AB.LIZ() || SideBarLoadOptV1AB.LIZLLL()) {
            Nita.INSTANCE.addNitaView(new C2207311BKk());
        }
        if (this.F == null) {
            ?? r1 = new OnUIPlayListener() { // from class: X.0Xuo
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
                    this.a.LJIIIIZZ();
                }
            };
            this.F = r1;
            C20092213cj.b.LJFF(r1);
        }
        if (this.G == null) {
            ?? r2 = new Runnable() { // from class: X.0XRQ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJIIIIZZ();
                }
            };
            this.G = r2;
            ThreadUtils.LIZJ(ImSdkSlowDbOpCostLimitSettings.DEFAULT, r2);
        }
        this.K = 1;
    }

    @Override // X.C0XPU
    public final void cS(String from) throws JSONException {
        View view;
        ViewGroup viewGroup;
        boolean z;
        Intrinsics.checkNotNullParameter(from, "from");
        this.L = false;
        if (!this.u1) {
            C1BQX.LIZIZ.LIZ("HomeSideBarLogicManager", "onSideBarClose, but side bar is closed state.");
        } else {
            this.u1 = false;
            C1BQX c1bqx = C1BQX.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onSideBarClose, enterMethod:");
            sb.append(this.R);
            c1bqx.LIZLLL("HomeSideBarLogicManager", StringBuilderCache.release(sb));
            View view2 = this.j;
            if (view2 != null) {
                view2.setClickable(false);
                view2.setVisibility(8);
                view2.setAlpha(0.0f);
                getScrollStateManager().i.setValue(Boolean.FALSE);
            }
            LJJIII();
            this.b.LJI();
            C849890XFo.LIZJ.clear();
            C0XOP.LIZ = null;
            C0XRT c0xrt = this.f;
            if (c0xrt == null) {
                Intrinsics.throwUninitializedPropertyAccessException("homeSideBarAbility");
                c0xrt = null;
            }
            c0xrt.LJJIJ();
            if (this.f == null) {
                Intrinsics.throwUninitializedPropertyAccessException("homeSideBarAbility");
            }
            IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
            if (bottomTabAbility != null) {
                bottomTabAbility.Hn();
            }
            if (C2264731Dds.LIZJ()) {
                CommonPageFragment commonPageFragmentDl1 = getScrollStateManager().dl1("page_feed");
                if (commonPageFragmentDl1 != null) {
                    view = commonPageFragmentDl1.getView();
                } else {
                    view = null;
                }
                if ((view instanceof ViewGroup) && (viewGroup = (ViewGroup) view) != null && C2264731Dds.LIZJ() && !((ArrayList) this.x1).isEmpty()) {
                    if (viewGroup.getChildCount() == ((ArrayList) this.x1).size()) {
                        z = true;
                    } else {
                        z = false;
                        ALog.e("HomeSideBarLogicManager", "recoverFeedViewAccessibility FEED_PAGE views not match");
                    }
                    int childCount = viewGroup.getChildCount();
                    for (int i = 0; i < childCount; i++) {
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i);
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null) {
                            if (z) {
                                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setImportantForAccessibility(((Number) ((ArrayList) this.x1).get(i)).intValue());
                            } else {
                                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setImportantForAccessibility(0);
                            }
                        }
                    }
                    ((ArrayList) this.x1).clear();
                }
            }
            EventBusWrapper.post(new C0USV(false));
            int i2 = this.f12666m;
            if (i2 != 0) {
                C1241530iIu.LIZIZ.LIZ().post(new RunnableC852810XQu(this.n, i2, this));
                this.f12666m = 0;
                this.n = "";
            }
            ThreadUtils.LIZ((Runnable) this.C.getValue());
            C0XJZ.LIZIZ();
            SideBarMobHelper.LIZIZ = 1;
            this.p1 = 0L;
            this.V = "";
            this.Z = null;
            this.g1 = "";
            this.f12665Y = "";
            this.W = "";
            this.f12664X = "";
            this.B = false;
            DoubleColorBallAnimationView doubleColorBallAnimationView = this.k;
            if (doubleColorBallAnimationView != null && doubleColorBallAnimationView.getVisibility() == 0) {
                DoubleColorBallAnimationView doubleColorBallAnimationView2 = this.k;
                if (doubleColorBallAnimationView2 != null) {
                    doubleColorBallAnimationView2.stopAnimate();
                }
                DoubleColorBallAnimationView doubleColorBallAnimationView3 = this.k;
                if (doubleColorBallAnimationView3 != null) {
                    doubleColorBallAnimationView3.setVisibility(8);
                }
            }
            C0XR9 c0xr9LIZJ = C852830XQw.LIZJ();
            if (c0xr9LIZJ != null) {
                c0xr9LIZJ.LIZ();
            }
            this.f12662J = null;
        }
        if (Intrinsics.areEqual(this.L0, "none")) {
            C1BQX.LIZIZ.LIZ("HomeSideBarLogicManager", "close sidebar by Tetris, directly switch");
            this.L0 = "direct_switch";
        }
        SideBarMonitorHelper.LIZIZ(this.L0);
        this.P0 = false;
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0159  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIL(X.C0XPC r16) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 686
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sidebar.combine.HomeSideBarLogicManager.LJIL(X.0XPC):void");
    }

    public final void LJJIFFI(boolean z) throws JSONException {
        String str;
        int i;
        String str2;
        IMFPageAbility iMFPageAbility;
        if (this.L && !this.M && this.p) {
            this.M = true;
            if (z) {
                C1BUW.LIZIZ.LIZLLL("page_slide_bar");
            }
            C0XRT c0xrt = this.f;
            if (c0xrt == null) {
                Intrinsics.throwUninitializedPropertyAccessException("homeSideBarAbility");
                c0xrt = null;
            }
            c0xrt.LJIILL();
            this.u1 = true;
            C395330FVg c395330FVgLIZIZ = C852830XQw.LIZIZ();
            if (c395330FVgLIZIZ != null) {
                c395330FVgLIZIZ.LIZJ("dispatch_sidebar_open");
            }
            if (!SideBarLoadOptV1AB.LIZIZ()) {
                LJJIIJZLJL();
            }
            C0XRT c0xrt2 = this.f;
            if (c0xrt2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("homeSideBarAbility");
                c0xrt2 = null;
            }
            if (!c0xrt2.LJIIZILJ()) {
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                long j = this.z;
                if (j != 0 && (jElapsedRealtime - j) / 1000 < SideBarCombineRequestIntervalSettings.LIZ()) {
                    C1BQX.LIZIZ.LIZLLL("HomeSideBarLogicManager", "sidebar combine request interval has not expired.");
                    C0XP9 c0xp9 = C0XP9.LIZLLL;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("interval = ");
                    sb.append(SideBarCombineRequestIntervalSettings.LIZ());
                    c0xp9.LJIIIZ(2, MapsKt__MapsJVMKt.mapOf(TuplesKt.to(PushMessageHelper.ERROR_MESSAGE, StringBuilderCache.release(sb))), false);
                } else {
                    String strLJI = C852320XOx.LJI();
                    CombineRequestScene combineRequestScene = CombineRequestScene.SIDE_BAR_OPEN;
                    C852990XRm.LIZIZ.LIZ(C0XPL.LIZ(strLJI, null, combineRequestScene.getReason(), IMCoreService.createIIMCoreServicebyMonsterPlugin(false).isImNewTitleBarEnablePlus()), combineRequestScene);
                    this.z = jElapsedRealtime;
                }
            }
            if (this.T.length() == 0 && HomeSideBarScrollHotAreaExper.LIZ() <= 0.0f && (!HomeSideBarServiceProxy.INSTANCE.canSwipeInLeftTabFullScreen() || (iMFPageAbility = EzHomePage.INSTANCE.getIMFPageAbility()) == null || iMFPageAbility.SJ() != 0)) {
                C1BQX.LIZIZ.LIZ("HomeSideBarLogicManager", "HomeSideBar disable scroll, but enterMethod is slide, not KeyEvent");
            }
            if (this.T.length() == 0) {
                str = "slide";
            } else {
                str = this.T;
            }
            this.R = str;
            if (!HomeSideBarServiceProxy.INSTANCE.isSideBarPreFetchExpOpen() || !Intrinsics.areEqual(this.T, "click") || !this.U) {
                HomeSideBarDataViewModel homeSideBarDataViewModel = this.e;
                if (homeSideBarDataViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("sideBarDataViewModel");
                    homeSideBarDataViewModel = null;
                }
                HomeSideBarContainerViewModel homeSideBarContainerViewModel = this.d;
                if (homeSideBarContainerViewModel == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("sideBarViewModel");
                    homeSideBarContainerViewModel = null;
                }
                homeSideBarDataViewModel.Yk1(homeSideBarContainerViewModel.h, this.f12667t);
            }
            C849890XFo.LIZJ.clear();
            this.b.LJIIIIZZ();
            final C0XOT c0xotLIZ = C0XOP.LIZ();
            if (c0xotLIZ != null) {
                LLLIZZ(c0xotLIZ.LIZ);
                if (c0xotLIZ.LIZJ && ((Boolean) SideBarAfterAnimShowBubbleEnableExp.LIZ.getValue()).booleanValue()) {
                    if (TextUtils.isEmpty(c0xotLIZ.LIZLLL)) {
                        str2 = "最近使用过的";
                    } else {
                        str2 = c0xotLIZ.LIZLLL;
                    }
                    BaseSideBarCellComponent baseSideBarCellComponentLIZIZ = this.b.LIZIZ(c0xotLIZ.LIZ);
                    if (baseSideBarCellComponentLIZIZ != null) {
                        baseSideBarCellComponentLIZIZ.LJJJJIZL(str2, c0xotLIZ.LIZIZ, new C0XOV() { // from class: X.0XOS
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
            C0XRT c0xrt3 = this.f;
            if (c0xrt3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("homeSideBarAbility");
                c0xrt3 = null;
            }
            c0xrt3.LLFII();
            if (this.f == null) {
                Intrinsics.throwUninitializedPropertyAccessException("homeSideBarAbility");
            }
            C395330FVg c395330FVgLIZIZ2 = C852830XQw.LIZIZ();
            if (c395330FVgLIZIZ2 != null) {
                c395330FVgLIZIZ2.LIZIZ("dispatch_sidebar_open");
            }
            LJJII();
            this.f12667t = false;
            ViewGroup viewGroup = this.P;
            if (viewGroup != null) {
                TimonTransmit.android_view_View_post(viewGroup, new Runnable() { // from class: X.0XR5
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        FragmentActivity activity = this.a.a.getActivity();
                        HomeSideBarContainerViewModel homeSideBarContainerViewModel2 = this.a.d;
                        if (homeSideBarContainerViewModel2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("sideBarViewModel");
                            homeSideBarContainerViewModel2 = null;
                        }
                        C853480XTj.LIZJ(activity, !homeSideBarContainerViewModel2.kl1(), StatusBarColorCaller.HOME_SIDE_BAR_OPEN);
                    }
                });
            }
            Context context = this.a.getContext();
            if (context != null) {
                HomeSideBarContainerViewModel homeSideBarContainerViewModel2 = this.d;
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
                FragmentActivity activity = this.a.getActivity();
                int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, i);
                NavigationBarColorCaller navigationBarColorCaller = NavigationBarColorCaller.HOME_SIDE_BAR_OPEN;
                HomeSideBarContainerViewModel homeSideBarContainerViewModel3 = this.d;
                if (homeSideBarContainerViewModel3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("sideBarViewModel");
                    homeSideBarContainerViewModel3 = null;
                }
                C853480XTj.LIZ(activity, iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2, navigationBarColorCaller, true, Boolean.valueOf(!homeSideBarContainerViewModel3.kl1()));
            }
            this.T = "";
            this.U = false;
            EventBusWrapper.post(new C0USV(true));
            ThreadUtils.LIZJ(2000L, (Runnable) this.C.getValue());
            SideBarMobHelper.LIZIZ = 1;
            C1BQX c1bqx = C1BQX.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onSideBarOpen, hotArea:");
            sb2.append(HomeSideBarScrollHotAreaExper.LIZ());
            sb2.append(" \tenterMethod:");
            sb2.append(this.R);
            c1bqx.LIZLLL("HomeSideBarLogicManager", StringBuilderCache.release(sb2));
            SideBarCellCompoCostPerfMonitor sideBarCellCompoCostPerfMonitorLIZ = C852830XQw.LIZ();
            if (sideBarCellCompoCostPerfMonitorLIZ != null) {
                sideBarCellCompoCostPerfMonitorLIZ.LIZ();
            }
            ThreadUtils.LIZJ(500L, new Runnable() { // from class: X.0XRL
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C395330FVg c395330FVgLIZIZ3 = C852830XQw.LIZIZ();
                    if (c395330FVgLIZIZ3 != null) {
                        c395330FVgLIZIZ3.LIZ();
                    }
                }
            });
            this.f12662J = null;
            ((Keva) this.l.getValue()).storeLong("LAST_OPEN_TIME", System.currentTimeMillis());
        }
    }

    @Override // X.InterfaceC853080XRv
    public final void setEnterMethod(String method, boolean z) {
        Intrinsics.checkNotNullParameter(method, "method");
        this.T = method;
        this.H0 = method;
        this.R = method;
        this.U = z;
    }

    @Override // X.InterfaceC853080XRv
    public final void yj(String businessId, List<String> tabIds) {
        C0XGF c0xgf;
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        Intrinsics.checkNotNullParameter(tabIds, "tabIds");
        BaseSideBarCellComponent baseSideBarCellComponentLIZIZ = this.b.LIZIZ(businessId);
        if (baseSideBarCellComponentLIZIZ != null && (c0xgf = this.c) != null) {
            c0xgf.LIZIZ(baseSideBarCellComponentLIZIZ, tabIds);
        }
    }

    public final ViewGroup LIZIZ(C849850XFk c849850XFk, ViewGroup viewGroup) throws Throwable {
        Context context = this.a.getContext();
        if (context == null) {
            return null;
        }
        C849830XFi c849830XFi = C849830XFi.LIZ;
        int iLJIIJ = LJIIJ();
        HomeSideBarContainerViewModel homeSideBarContainerViewModel = this.d;
        if (homeSideBarContainerViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("sideBarViewModel");
            homeSideBarContainerViewModel = null;
        }
        ViewGroup viewGroupLJIIL = c849830XFi.LJIIL(context, viewGroup, iLJIIJ, homeSideBarContainerViewModel.kl1(), c849850XFk, this.b, this.c);
        if (viewGroupLJIIL == null || viewGroupLJIIL.getChildCount() <= 0) {
            return null;
        }
        return viewGroupLJIIL;
    }

    @Override // X.C0XPU
    public final void NX(float f, String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        View view = this.j;
        if (view != null) {
            view.setVisibility(0);
        }
        View view2 = this.j;
        if (view2 != null) {
            view2.setAlpha(f);
        }
        if (f >= 0.2f && this.V0 == 1 && !this.o) {
            C0XRA c0xraLIZLLL = C852830XQw.LIZLLL();
            if (c0xraLIZLLL != null) {
                c0xraLIZLLL.LIZ("slide");
            }
            final boolean z = this.p;
            LJJ(new Runnable() { // from class: X.0XRO
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    this.a.LJJIFFI(z);
                }
            }, "pageScrolled");
        }
    }

    @Override // X.C0XPU
    public final void Ql0(int i, String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        if (this.V0 == i && this.b1) {
            return;
        }
        this.b1 = true;
        this.V0 = i;
        if (i == 1) {
            this.H0 = "slide";
            this.L0 = "slide";
        } else {
            if (i != 0) {
                return;
            }
            if (this.P0) {
                LIZLLL();
            }
            LLLIZZ(this.g1);
        }
    }

    public final boolean LJIJJLI(String str, String str2) {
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
            c1bqx.LIZLLL("HomeSideBarLogicManager", StringBuilderCache.release(sb));
            return true;
        }
        return false;
    }

    public final void LJJ(Runnable runnable, String str) {
        if (this.o) {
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
        c1bqx.LIZLLL("HomeSideBarLogicManager", StringBuilderCache.release(sb));
        this.o = true;
        DoubleColorBallAnimationView doubleColorBallAnimationView = this.k;
        if (doubleColorBallAnimationView != null) {
            doubleColorBallAnimationView.setVisibility(0);
        }
        DoubleColorBallAnimationView doubleColorBallAnimationView2 = this.k;
        if (doubleColorBallAnimationView2 != null) {
            doubleColorBallAnimationView2.startAnimate();
        }
        C395330FVg c395330FVgLIZIZ2 = C852830XQw.LIZIZ();
        if (c395330FVgLIZIZ2 != null) {
            c395330FVgLIZIZ2.LIZJ("thread_switch");
        }
        this.g.add(Observable.create(new AOSubscribeS86S1100000_20(this, str, 1)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS107S0100000_20((Function1) new ALambdaS102S1200000_20(this, str, runnable, 8), 59), new AConsumerS107S0100000_20((Function1) AFLambdaS378S0000000_20.get$arr$(191), 59)));
    }

    @Override // X.C0XPU
    public final View fO0(String from, LayoutInflater inflater) {
        ViewGroup frameLayout;
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        ViewGroup frameLayout2;
        FrameLayout.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        C1BQX c1bqx = C1BQX.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCreateView ");
        sb.append(from);
        c1bqx.LIZLLL("HomeSideBarLogicManager", StringBuilderCache.release(sb));
        if (HomeSideBarFrameSyncOpt.LIZ()) {
            frameLayout = new CheckHiddenFrameLayout(this.a.requireContext());
        } else {
            frameLayout = new FrameLayout(this.a.requireContext());
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, new ViewGroup.LayoutParams(-1, -1));
        if (TiktokSkinHelper.isNightMode()) {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(frameLayout.getContext(), R.color.__res_0x7f060e02);
        } else {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(frameLayout.getContext(), R.color.white);
        }
        frameLayout.setBackgroundColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
        this.f12663O.put(from, frameLayout);
        if (this.P == null) {
            if (HomeSideBarFrameSyncOpt.LIZ()) {
                frameLayout2 = new CheckHiddenFrameLayout(this.a.requireContext());
            } else {
                frameLayout2 = new FrameLayout(this.a.requireContext());
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout2, new ViewGroup.LayoutParams(-1, -1));
            this.P = frameLayout2;
            DoubleColorBallAnimationView doubleColorBallAnimationView = new DoubleColorBallAnimationView(this.a.requireContext(), null, "HomeSideBarFragmentV2");
            int iDp2px = UnitUtils.dp2px(32.0d);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(doubleColorBallAnimationView, new FrameLayout.LayoutParams(iDp2px, iDp2px));
            ViewGroup.LayoutParams layoutParams2 = doubleColorBallAnimationView.getLayoutParams();
            if ((layoutParams2 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams2) != null) {
                layoutParams.gravity = 17;
            }
            frameLayout2.addView(doubleColorBallAnimationView);
            this.k = doubleColorBallAnimationView;
            doubleColorBallAnimationView.setStartAnimationAfterAttach(false);
        }
        return frameLayout;
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x019e A[Catch: Exception -> 0x01ae, TryCatch #0 {Exception -> 0x01ae, blocks: (B:58:0x00d2, B:60:0x00f1, B:63:0x00fa, B:65:0x0100, B:68:0x0107, B:71:0x010e, B:73:0x0114, B:76:0x011d, B:78:0x0125, B:80:0x012b, B:83:0x0134, B:86:0x013b, B:89:0x0142, B:100:0x0160, B:103:0x0167, B:105:0x0174, B:107:0x0178, B:108:0x017c, B:111:0x0185, B:112:0x0188, B:114:0x0194, B:90:0x0146, B:93:0x014f, B:96:0x0156, B:99:0x015d, B:115:0x019e, B:118:0x01a5), top: B:122:0x00d2 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIJ(java.util.List<X.C849850XFk> r22, java.util.List<java.lang.String> r23, java.util.List<java.lang.String> r24) {
        /*
            Method dump skipped, instructions count: 468
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sidebar.combine.HomeSideBarLogicManager.LJIJ(java.util.List, java.util.List, java.util.List):void");
    }
}
