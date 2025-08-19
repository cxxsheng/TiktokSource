package com.ss.android.ugc.aweme.sidebar.entrance;

import X.AbstractC21647719h2;
import X.C0XF5;
import X.C0XHP;
import X.C0XHT;
import X.C0XJZ;
import X.C0XPC;
import X.C0XSZ;
import X.C0XTA;
import X.C0XUX;
import X.C0XUZ;
import X.C1021060cZJ;
import X.C1791600wc7;
import X.C1BN0;
import X.C1BQX;
import X.C1BTA;
import X.C1D5G;
import X.C20092213cj;
import X.C788130Up6;
import X.C849520XEd;
import X.C849850XFk;
import X.C852230XOo;
import X.C852300XOv;
import X.C852410XPg;
import X.C852460XPl;
import X.C852470XPm;
import X.C852540XPt;
import X.C852550XPu;
import X.C852560XPv;
import X.C853210XSi;
import X.C853280XSp;
import X.C868120Xup;
import X.InterfaceC1234520i7b;
import X.InterfaceC1790660wab;
import X.InterfaceC565180LzN;
import X.InterfaceC829820Wa9;
import X.InterfaceC852270XOs;
import X.InterfaceC852400XPf;
import X.InterfaceC852450XPk;
import X.InterfaceC852530XPs;
import X.InterfaceC853710XUg;
import X.RunnableC851230XKs;
import X.RunnableC852480XPn;
import Y.ACallableS407S0100000_20;
import Y.AConsumerS107S0100000_20;
import Y.AOSubscribeS769S0100000_20;
import Y.AObjectS158S0100000_20;
import Y.AObjectS76S0200000_20;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.ArrayMap;
import android.view.View;
import androidx.collection.RenamedArrayMap;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewModelProviders;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.im.infra.utils.IMExtKt;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.ui.CommonPageFragment;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.HomeSideBarEntranceBadgeBlackListExp;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.homepage.config.HomePageLeftEntranceList;
import com.ss.android.ugc.aweme.homepage.log.PLog;
import com.ss.android.ugc.aweme.homepage.tab.defaultimpl.HomePageDiffAbilityDefaultImpl;
import com.ss.android.ugc.aweme.homepage.touch.IMsgReachSideBarEntranceService;
import com.ss.android.ugc.aweme.log.ab.HpHomeLogPerformanceOptExp;
import com.ss.android.ugc.aweme.pad_api.multi_screen.multi_screen.IPadMultiScreenDelegate;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.sidebar.HomeSideBarServiceProxy;
import com.ss.android.ugc.aweme.sidebar.IHomePageBubbleListener;
import com.ss.android.ugc.aweme.sidebar.ISideBarComponentConfigExtension;
import com.ss.android.ugc.aweme.sidebar.LiteComponentManager;
import com.ss.android.ugc.aweme.sidebar.SideBarMobHelper;
import com.ss.android.ugc.aweme.sidebar.component.BaseSideBarEntranceComponent;
import com.ss.android.ugc.aweme.sidebar.component.HomeSideBarEntryComponent;
import com.ss.android.ugc.aweme.sidebar.entrance.HomeSideBarContainerViewModel;
import com.ss.android.ugc.aweme.sidebar.entrance.HomeSideBarEntranceLogicManager;
import com.ss.android.ugc.aweme.sidebar.mob.SideBarMonitorHelper;
import com.ss.android.ugc.aweme.sidebar.setting.HomeSideBarEntryConfig;
import com.ss.android.ugc.aweme.sidebar.setting.SideBarComponentRegistryOpt;
import com.ss.android.ugc.aweme.sidebar.setting.SideBarFirstFrameTaskDelay;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS21S1400000_20;
import kotlin.jvm.internal.ALambdaS243S0300000_20;
import kotlin.jvm.internal.ALambdaS71S1000000_20;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes14.dex */
public final class HomeSideBarEntranceLogicManager implements C0XF5, InterfaceC853710XUg, ByteXGenericLifecycleObserver {
    public boolean A;
    public final Object B;
    public final CompositeDisposable C;
    public volatile boolean D;
    public final List<Runnable> E;
    public final Fragment a;
    public final Lazy b;
    public InterfaceC829820Wa9 c;
    public final Map<String, InterfaceC852400XPf> d;
    public RunnableC852480XPn e;
    public boolean f;
    public C868120Xup g;
    public boolean h;
    public final Lazy i;
    public final C0XSZ j;
    public final Lazy k;
    public final C0XHT l;

    /* renamed from: m, reason: collision with root package name */
    public volatile boolean f12687m;
    public boolean n;
    public boolean o;
    public boolean p;
    public int q;
    public Pair<String, String> r;
    public HomeSideBarContainerViewModel s;

    /* renamed from: t, reason: collision with root package name */
    public final Map<String, Boolean> f12688t;
    public final Map<String, Boolean> u;
    public final Map<String, Boolean> v;
    public final Map<String, Boolean> w;
    public C853210XSi x;
    public final Lazy y;
    public volatile boolean z;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        } else if (event == Lifecycle.Event.ON_PAUSE) {
            onPause();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @Override // X.C0XOK
    public final C853210XSi LIZ() {
        return this.x;
    }

    public final InterfaceC852400XPf LJIL() {
        return (InterfaceC852400XPf) ((LinkedHashMap) this.d).get("homepage_home");
    }

    public final AbstractC21647719h2 LJJ() {
        return (AbstractC21647719h2) this.b.getValue();
    }

    @Override // X.InterfaceC852400XPf
    public final int getBadgeCount() {
        InterfaceC852400XPf interfaceC852400XPfLJIJJLI = LJIJJLI();
        if (interfaceC852400XPfLJIJJLI != null) {
            return interfaceC852400XPfLJIJJLI.getBadgeCount();
        }
        return 0;
    }

    @Override // X.InterfaceC852400XPf
    public final View getBubbleAnchorView() {
        InterfaceC852400XPf interfaceC852400XPfLJIL = LJIL();
        if (interfaceC852400XPfLJIL != null) {
            return interfaceC852400XPfLJIL.getBubbleAnchorView();
        }
        return null;
    }

    @Override // X.InterfaceC852400XPf
    public final int getShowingBadgeType() {
        InterfaceC852400XPf interfaceC852400XPfLJIJJLI = LJIJJLI();
        if (interfaceC852400XPfLJIJJLI != null) {
            return interfaceC852400XPfLJIJJLI.getShowingBadgeType();
        }
        return -1;
    }

    @Override // X.InterfaceC852400XPf
    public final View getShowingBadgeView() {
        InterfaceC852400XPf interfaceC852400XPfLJIL = LJIL();
        if (interfaceC852400XPfLJIL != null) {
            return interfaceC852400XPfLJIL.getShowingBadgeView();
        }
        return null;
    }

    @Override // X.InterfaceC852400XPf
    public final boolean hasAnyDotTipShowing() {
        InterfaceC852400XPf interfaceC852400XPfLJIJJLI = LJIJJLI();
        if (interfaceC852400XPfLJIJJLI != null) {
            return interfaceC852400XPfLJIJJLI.hasAnyDotTipShowing();
        }
        return false;
    }

    @Override // X.InterfaceC852400XPf
    public final boolean hasCaptionShowing() {
        InterfaceC852400XPf interfaceC852400XPfLJIL = LJIL();
        if (interfaceC852400XPfLJIL != null) {
            return interfaceC852400XPfLJIL.hasCaptionShowing();
        }
        return false;
    }

    @Override // X.InterfaceC852400XPf
    public final boolean hasEntryAnimShowing() {
        InterfaceC852400XPf interfaceC852400XPfLJIL = LJIL();
        if (interfaceC852400XPfLJIL != null) {
            return interfaceC852400XPfLJIL.hasEntryAnimShowing();
        }
        return false;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onPause() {
        if (this.z && LJJIIJ()) {
            LJIIJJI();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        if (this.z && LJJIIJ()) {
            LJIJ();
        }
    }

    @Override // X.C0XOK
    public final void LJIIIIZZ() {
        RunnableC851230XKs task = RunnableC851230XKs.a;
        Intrinsics.checkNotNullParameter(task, "task");
        if (this.D) {
            LJJIJIL(task);
        } else {
            ThreadUtils.LIZIZ(new Runnable(this) { // from class: X.0XPj
                public CallbackRunnable _d_p;
                public final /* synthetic */ HomeSideBarEntranceLogicManager a;
                public final /* synthetic */ Runnable b;

                @Override // java.lang.Runnable
                public final void run() {
                    if (this.a.D) {
                        this.a.LJJIJIL(this.b);
                        return;
                    }
                    ((ArrayList) this.a.E).add(this.b);
                }

                {
                    RunnableC851230XKs runnableC851230XKs = RunnableC851230XKs.a;
                    this.a = this;
                    this.b = runnableC851230XKs;
                }
            });
        }
    }

    @Override // X.C0XOK
    public final String LJIIL() {
        HomeSideBarContainerViewModel homeSideBarContainerViewModel;
        int showingBadgeType = getShowingBadgeType();
        if (showingBadgeType != 1) {
            if (showingBadgeType != 2 || (homeSideBarContainerViewModel = this.s) == null) {
                return null;
            }
            return homeSideBarContainerViewModel.KY0(null);
        }
        HomeSideBarContainerViewModel homeSideBarContainerViewModel2 = this.s;
        if (homeSideBarContainerViewModel2 == null) {
            return null;
        }
        return homeSideBarContainerViewModel2.oH0(null);
    }

    @Override // X.InterfaceC852400XPf
    public final void dismissShowingBubble() {
        try {
            C1D5G mPFHomeTabBubbleAbility = EzHomePage.getMPFHomeTabBubbleAbility();
            if (mPFHomeTabBubbleAbility != null) {
                mPFHomeTabBubbleAbility.Bh1(HomePageLeftEntranceList.HOMEPAGE_LEFT_SIDEBAR.getId());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.si.ent.hom5", "dissho5bub", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        EzHomePage.INSTANCE.clearSideBarEntranceLifecycleOwner(this.a);
        C868120Xup c868120Xup = this.g;
        if (c868120Xup != null) {
            C20092213cj.b.LJI(c868120Xup);
        }
        this.g = null;
        RunnableC852480XPn runnableC852480XPn = this.e;
        if (runnableC852480XPn != null) {
            ThreadUtils.LIZ(runnableC852480XPn);
        }
        this.e = null;
    }

    public final void LJIIZILJ() {
        if (this.f) {
            return;
        }
        this.f = true;
        C868120Xup c868120Xup = this.g;
        if (c868120Xup != null) {
            C20092213cj.b.LJI(c868120Xup);
        }
        this.g = null;
        RunnableC852480XPn runnableC852480XPn = this.e;
        if (runnableC852480XPn != null) {
            ThreadUtils.LIZ(runnableC852480XPn);
        }
        this.e = null;
        ThreadUtils.LIZJ(((Number) SideBarFirstFrameTaskDelay.LIZ.getValue()).longValue(), new Runnable() { // from class: X.0XPi
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                HomeSideBarEntranceLogicManager homeSideBarEntranceLogicManager = this.a;
                if (!homeSideBarEntranceLogicManager.D && (!((ArrayList) homeSideBarEntranceLogicManager.E).isEmpty())) {
                    C1BQX c1bqx = C1BQX.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("consumeFirstFrameRenderTasks, size:");
                    sb.append(((ArrayList) homeSideBarEntranceLogicManager.E).size());
                    c1bqx.LIZLLL("HomeSideBarEntranceLogicManager", StringBuilderCache.release(sb));
                    Iterator it = ((ArrayList) homeSideBarEntranceLogicManager.E).iterator();
                    while (it.hasNext()) {
                        homeSideBarEntranceLogicManager.LJJIJIL((Runnable) it.next());
                    }
                    ((ArrayList) homeSideBarEntranceLogicManager.E).clear();
                }
                homeSideBarEntranceLogicManager.D = true;
            }
        });
    }

    public final InterfaceC852400XPf LJIJJLI() {
        if (this.d.isEmpty()) {
            return null;
        }
        InterfaceC852400XPf interfaceC852400XPf = (InterfaceC852400XPf) ((LinkedHashMap) this.d).get("homepage_home");
        if (interfaceC852400XPf == null) {
            Map.Entry entryLIZJ = IMExtKt.LIZJ(this.d);
            if (entryLIZJ == null) {
                return null;
            }
            return (InterfaceC852400XPf) entryLIZJ.getValue();
        }
        return interfaceC852400XPf;
    }

    public final boolean LJJIIJ() {
        String strCurrentShowTab;
        AbstractC21647719h2 abstractC21647719h2LJJ = LJJ();
        if (abstractC21647719h2LJJ == null || !abstractC21647719h2LJJ.isCurrentPager("page_feed")) {
            return false;
        }
        IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
        if (bottomTabAbility != null) {
            strCurrentShowTab = bottomTabAbility.currentShowTab();
        } else {
            strCurrentShowTab = null;
        }
        if (!Intrinsics.areEqual(strCurrentShowTab, C852470XPm.LIZIZ.LIZ())) {
            return false;
        }
        return true;
    }

    @Override // X.C0XOK
    public final String LJIILIIL() {
        if (Intrinsics.areEqual(LJIILL(this.r), "ug_coin")) {
            return "gold_coin";
        }
        if (getShowingBadgeType() == 2) {
            return "badage_number";
        }
        if (getShowingBadgeType() == 1) {
            return "yellow_dot";
        }
        if (Intrinsics.areEqual(LJIILL(this.r), "")) {
            return LiveAudienceAvatarConfig.DEFAULT;
        }
        if (!TextUtils.isEmpty(LJIILL(this.r)) && Intrinsics.areEqual(this.r.getSecond(), "sidebar_lottie")) {
            return "homepage_sidebar";
        }
        if (LJIILL(this.r).length() > 0) {
            return LJIILL(this.r);
        }
        return "unknown";
    }

    public final void LJJIJIIJI() {
        synchronized (this.B) {
            C1BQX.LIZIZ.LIZLLL("HomeSideBarEntranceLogicManager", "releaseComponents");
            if (!TextUtils.isEmpty(LJIILL(this.r))) {
                LJJIJIIJIL(0, LJIILL(this.r));
            }
            LJIIIZ();
            LIZJ();
            this.z = false;
        }
        HomeSideBarContainerViewModel homeSideBarContainerViewModel = this.s;
        if (homeSideBarContainerViewModel != null && homeSideBarContainerViewModel.DI0(null) > 0) {
            ((LinkedHashMap) homeSideBarContainerViewModel.d).clear();
            homeSideBarContainerViewModel.nl1(2, Boolean.TRUE, "", null, null, null, null, null);
        }
        HomeSideBarContainerViewModel homeSideBarContainerViewModel2 = this.s;
        if (homeSideBarContainerViewModel2 != null) {
            homeSideBarContainerViewModel2.Zk1(null);
        }
        ((ArrayList) this.E).clear();
    }

    /* JADX WARN: Type inference failed for: r0v25, types: [X.0Xup] */
    /* JADX WARN: Type inference failed for: r2v3, types: [X.0XPn, java.lang.Runnable] */
    public final void LJJIII() {
        boolean zIsCurrentDarkMode;
        int iKl1;
        if (!this.a.isDetached() && this.f12687m) {
            C1BQX.LIZIZ.LIZLLL("HomeSideBarEntranceLogicManager", "initSideBarEntry");
            EventBusWrapper.register(this);
            FragmentActivity activity = this.a.getActivity();
            if (activity != null) {
                C1BTA.LIZIZ.LJJ(activity, new AObjectS158S0100000_20(this, NitaOptAB.OPEN_ALL));
            }
            C788130Up6 c788130Up6 = C788130Up6.LIZ;
            Fragment fragment = this.a;
            c788130Up6.getClass();
            C788130Up6.LIZ(C0XF5.class, this, fragment);
            EzHomePage ezHomePage = EzHomePage.INSTANCE;
            ezHomePage.setSideBarEntranceLifecycleOwner(this.a);
            ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
            if (topTabAbility != null) {
                zIsCurrentDarkMode = topTabAbility.isCurrentDarkMode(false);
            } else {
                zIsCurrentDarkMode = true;
            }
            this.p = zIsCurrentDarkMode;
            AbstractC21647719h2 abstractC21647719h2LJJ = LJJ();
            if (abstractC21647719h2LJJ != null) {
                iKl1 = abstractC21647719h2LJJ.kl1("page_feed");
            } else {
                iKl1 = -1;
            }
            this.q = iKl1;
            FragmentActivity activity2 = this.a.getActivity();
            if (activity2 != null) {
                HomeSideBarContainerViewModel homeSideBarContainerViewModel = (HomeSideBarContainerViewModel) ViewModelProviders.of(activity2).get(HomeSideBarContainerViewModel.class);
                homeSideBarContainerViewModel.r.observe(this.a, new AObjectS158S0100000_20(this, 128));
                homeSideBarContainerViewModel.b.observe(this.a, new AObjectS76S0200000_20(this, homeSideBarContainerViewModel, 9));
                this.s = homeSideBarContainerViewModel;
                InterfaceC852450XPk homeTopLeftPzAbility = ezHomePage.getHomeTopLeftPzAbility();
                if (homeTopLeftPzAbility != null) {
                    homeTopLeftPzAbility.QT(this.j);
                }
                InterfaceC829820Wa9 interfaceC829820Wa9 = this.c;
                if (interfaceC829820Wa9 != null) {
                    interfaceC829820Wa9.LLD((C852460XPl) this.k.getValue());
                }
            }
            C1BN0 mPFTabChangeAbility = EzHomePage.getMPFTabChangeAbility(null);
            if (mPFTabChangeAbility != null) {
                mPFTabChangeAbility.yV(new InterfaceC1234520i7b() { // from class: X.0XOk
                    @Override // X.InterfaceC1234520i7b
                    public final void LJLLLLLL(String tabId, C14ED otherTabChangeInfo) {
                        Intrinsics.checkNotNullParameter(tabId, "tabId");
                        Intrinsics.checkNotNullParameter(otherTabChangeInfo, "otherTabChangeInfo");
                        if (!this.a.f12687m || Intrinsics.areEqual(otherTabChangeInfo.LIZJ, tabId)) {
                            return;
                        }
                        C852470XPm c852470XPm = C852470XPm.LIZIZ;
                        if (Intrinsics.areEqual(tabId, c852470XPm.LIZ())) {
                            LJIJ();
                        } else {
                            if (!Intrinsics.areEqual(otherTabChangeInfo.LIZJ, c852470XPm.LIZ())) {
                                return;
                            }
                            LJIIJJI();
                        }
                    }
                }, "root");
            }
            AbstractC21647719h2 abstractC21647719h2LJJ2 = LJJ();
            if (abstractC21647719h2LJJ2 != null) {
                abstractC21647719h2LJJ2.ul1(this.a, new AObjectS158S0100000_20(this, 129));
            }
            InterfaceC829820Wa9 interfaceC829820Wa92 = this.c;
            if (interfaceC829820Wa92 != null) {
                interfaceC829820Wa92.LJLJJLL((InterfaceC565180LzN) this.i.getValue());
            }
            if (!this.A) {
                this.A = true;
                this.C.add(Observable.create(new AOSubscribeS769S0100000_20(this, 17)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS107S0100000_20(this, 76)));
            }
            if (this.g == null) {
                this.g = new OnUIPlayListener() { // from class: X.0Xup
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
                        this.a.LJIIZILJ();
                    }
                };
            }
            C868120Xup c868120Xup = this.g;
            if (c868120Xup != null) {
                C20092213cj.b.LJFF(c868120Xup);
            }
            if (this.e == null) {
                ?? r2 = new Runnable() { // from class: X.0XPn
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.LJIIZILJ();
                    }
                };
                this.e = r2;
                ThreadUtils.LIZJ(ImSdkSlowDbOpCostLimitSettings.DEFAULT, r2);
                return;
            }
            return;
        }
        C1BQX c1bqx = C1BQX.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initSideBarEntry false, by frag detached:");
        sb.append(this.a.isDetached());
        sb.append(" or viewNotInvalid:");
        sb.append(true ^ this.f12687m);
        c1bqx.LIZ("HomeSideBarEntranceLogicManager", StringBuilderCache.release(sb));
    }

    @Override // X.C0XOK
    public final void LJ(long j) {
        C0XJZ.LJFF = j;
    }

    public static String LJIILL(Pair pair) {
        return (String) pair.getFirst();
    }

    @Override // X.InterfaceC852400XPf
    public final void consumeCaption(int i) {
        InterfaceC852400XPf interfaceC852400XPfLJIL = LJIL();
        if (interfaceC852400XPfLJIL != null) {
            interfaceC852400XPfLJIL.consumeCaption(i);
        }
    }

    @Override // X.InterfaceC852400XPf
    public final boolean isPendantShow(String businessId) {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        return Intrinsics.areEqual(LJIILL(this.r), businessId);
    }

    @Override // X.InterfaceC852400XPf
    public final boolean removePendantView(String businessId) {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        return LJJIJIIJIL(1, businessId);
    }

    @Override // X.C0XOK
    public final boolean LIZIZ(String tabId) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        if (Intrinsics.areEqual(tabId, C852470XPm.LIZIZ.LIZ())) {
            return true;
        }
        return this.d.containsKey(tabId);
    }

    @Override // X.C0XOK
    public final boolean LJIIJ(String tabId) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        if (Intrinsics.areEqual(tabId, C852470XPm.LIZIZ.LIZ())) {
            return true;
        }
        HomeSideBarContainerViewModel homeSideBarContainerViewModel = this.s;
        if (homeSideBarContainerViewModel != null && homeSideBarContainerViewModel.ll1(tabId)) {
            return true;
        }
        return false;
    }

    public final void LJJIJIL(Runnable runnable) {
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this.a), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new HomeSideBarEntranceLogicManager$runTask$1(runnable, null), 2, null);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void testShowEntryBubble(C852540XPt event) {
        Intrinsics.checkNotNullParameter(event, "event");
        C1BQX c1bqx = C1BQX.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("testShowEntryBubble:");
        sb.append(event);
        c1bqx.LIZLLL("HomeSideBarEntranceLogicManager", StringBuilderCache.release(sb));
        throw null;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void testShowEntryDotEvent(C852550XPu event) {
        Intrinsics.checkNotNullParameter(event, "event");
        C1BQX c1bqx = C1BQX.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("testShowEntryDotEvent:");
        sb.append(event);
        c1bqx.LIZLLL("HomeSideBarEntranceLogicManager", StringBuilderCache.release(sb));
        throw null;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void testShowEntryNumDotEvent(C852560XPv event) {
        Intrinsics.checkNotNullParameter(event, "event");
        C1BQX c1bqx = C1BQX.LIZIZ;
        StringBuilderCache.get().append("testShowEntryNumDotEvent:");
        throw null;
    }

    public static Map LJJIFFI(C852410XPg c852410XPg) {
        if (IMsgReachSideBarEntranceService.LIZ.Y() && Intrinsics.areEqual(c852410XPg.LIZJ, "notification_module")) {
            C853280XSp c853280XSp = c852410XPg.LIZLLL;
            if (c853280XSp == null) {
                return null;
            }
            return c853280XSp.LIZ();
        }
        C853280XSp c853280XSp2 = c852410XPg.LIZLLL;
        if (c853280XSp2 == null) {
            return null;
        }
        return c853280XSp2.LIZ;
    }

    public final void LJIJ(Function2<? super String, ? super InterfaceC852400XPf, Unit> function2) {
        for (Map.Entry entry : ((LinkedHashMap) this.d).entrySet()) {
            function2.invoke(entry.getKey(), entry.getValue());
        }
    }

    public final boolean LJJII(ArrayMap<String, BaseSideBarEntranceComponent> arrayMap) {
        if (this.z) {
            return false;
        }
        synchronized (this.B) {
            if (this.z) {
                return false;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_activities_ActivitiesArrayMapLancet_putAll((ArrayMap) this.l.d, (ArrayMap) arrayMap);
            LIZ("homepage_sidebar", new HomeSideBarEntryComponent(new C849520XEd(this.a, "homepage_sidebar", "", new LinkedHashMap())));
            this.z = true;
            Set<String> setKeySet = this.l.d.keySet();
            Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
            List loadedIds = CollectionsKt___CollectionsKt.toList(setKeySet);
            Intrinsics.checkNotNullParameter(loadedIds, "loadedIds");
            Task.callInBackground(new ACallableS407S0100000_20(loadedIds, 34));
            C1BQX c1bqx = C1BQX.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("initEntranceManager loaded business ids:");
            sb.append(loadedIds);
            c1bqx.LIZLLL("HomeSideBarEntranceLogicManager", StringBuilderCache.release(sb));
            return true;
        }
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.0XSZ] */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.0XHT] */
    public HomeSideBarEntranceLogicManager(CommonPageFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = fragment;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.b = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS851S0100000_20(this, 785));
        this.d = new LinkedHashMap();
        this.i = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS851S0100000_20(this, 783));
        this.j = new InterfaceC1790660wab() { // from class: X.0XSZ
            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC1790660wab
            public final void LIZ(InterfaceC853130XSa event) {
                Object obj;
                String str;
                Object obj2;
                InterfaceC1790950wb4 interfaceC1790950wb4Pa0;
                Integer num;
                String str2;
                Object obj3;
                String str3;
                InterfaceC1790950wb4 interfaceC1790950wb4Pa02;
                String str4;
                Intrinsics.checkNotNullParameter(event, "event");
                String str5 = "";
                Object obj4 = null;
                if (Intrinsics.areEqual(event.getName(), C853170XSe.LIZ) && (event.getParams() instanceof InterfaceC1790950wb4)) {
                    InterfaceC1790950wb4 params = event.getParams();
                    if ((params instanceof InterfaceC1790950wb4) && params != null) {
                        HomeSideBarEntranceLogicManager homeSideBarEntranceLogicManager = this.LIZ;
                        if (Intrinsics.areEqual(params.state(), "show")) {
                            Map<Object, Object> extra = params.getExtra();
                            if (extra != null) {
                                obj3 = extra.get("business_id");
                            } else {
                                obj3 = null;
                            }
                            if (!(obj3 instanceof String) || (str3 = (String) obj3) == null) {
                                str3 = "";
                            }
                            Map<Object, Object> extra2 = params.getExtra();
                            if (extra2 != null) {
                                obj4 = extra2.get("badge_type");
                            }
                            if ((obj4 instanceof String) && (str4 = (String) obj4) != null) {
                                str5 = str4;
                            }
                            InterfaceC852450XPk homeTopLeftPzAbility = EzHomePage.INSTANCE.getHomeTopLeftPzAbility();
                            if (homeTopLeftPzAbility != null && (interfaceC1790950wb4Pa02 = homeTopLeftPzAbility.Pa0(str3, str5)) != null) {
                                C1BUJ c1buj = C1BUJ.LIZIZ;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("remove Badge by PzEvent. businessId:");
                                sb.append(str3);
                                sb.append("  cid:");
                                sb.append(interfaceC1790950wb4Pa02.id());
                                sb.append(" type:");
                                sb.append(str5);
                                c1buj.LIZLLL("HomeSideBarEntranceLogicManager", StringBuilderCache.release(sb));
                                if (Intrinsics.areEqual(interfaceC1790950wb4Pa02.state(), "show") && Intrinsics.areEqual(params, interfaceC1790950wb4Pa02)) {
                                    if (Intrinsics.areEqual(str5, "RedDot")) {
                                        homeSideBarEntranceLogicManager.hideDotTips(str3, 2);
                                        return;
                                    } else {
                                        if (!Intrinsics.areEqual(str5, "NumberDot")) {
                                            return;
                                        }
                                        homeSideBarEntranceLogicManager.updateNumberDotTips(str3, 0, null, null, 2, null, null);
                                        return;
                                    }
                                }
                                return;
                            }
                            return;
                        }
                        return;
                    }
                    return;
                }
                if (!Intrinsics.areEqual(event.getName(), C853140XSb.LIZ) || !(event.getParams() instanceof InterfaceC1790950wb4)) {
                    return;
                }
                InterfaceC1790950wb4 params2 = event.getParams();
                if (!(params2 instanceof InterfaceC1790950wb4) || params2 == null) {
                    return;
                }
                HomeSideBarEntranceLogicManager homeSideBarEntranceLogicManager2 = this.LIZ;
                if (!Intrinsics.areEqual(params2.state(), "show")) {
                    return;
                }
                Map<Object, Object> extra3 = params2.getExtra();
                if (extra3 != null) {
                    obj = extra3.get("business_id");
                } else {
                    obj = null;
                }
                if (!(obj instanceof String) || (str = (String) obj) == null) {
                    str = "";
                }
                Map<Object, Object> extra4 = params2.getExtra();
                if (extra4 != null) {
                    obj2 = extra4.get("badge_type");
                } else {
                    obj2 = null;
                }
                if ((obj2 instanceof String) && (str2 = (String) obj2) != null) {
                    str5 = str2;
                }
                InterfaceC852450XPk homeTopLeftPzAbility2 = EzHomePage.INSTANCE.getHomeTopLeftPzAbility();
                if (homeTopLeftPzAbility2 == null || (interfaceC1790950wb4Pa0 = homeTopLeftPzAbility2.Pa0(str, str5)) == null || !Intrinsics.areEqual(interfaceC1790950wb4Pa0.state(), "show") || !Intrinsics.areEqual(params2, interfaceC1790950wb4Pa0) || !Intrinsics.areEqual(str5, "NumberDot")) {
                    return;
                }
                HomeSideBarContainerViewModel homeSideBarContainerViewModel = homeSideBarEntranceLogicManager2.s;
                boolean z = false;
                if (homeSideBarContainerViewModel != null && (num = (Integer) ((LinkedHashMap) homeSideBarContainerViewModel.d).get(str)) != null && num.intValue() != 0) {
                    homeSideBarContainerViewModel.d.put(str, 0);
                    homeSideBarContainerViewModel.l.remove(str);
                    C853210XSi c853210XSiLIZ = IMsgReachSideBarEntranceService.LIZ.LIZ();
                    if (c853210XSiLIZ != null && c853210XSiLIZ.LIZ) {
                        obj4 = c853210XSiLIZ.LJ;
                    }
                    HomeSideBarContainerViewModel.rl1(homeSideBarContainerViewModel, str, true, null, 2, true, 3, obj4, null, 128);
                    z = true;
                }
                C1BUJ c1buj2 = C1BUJ.LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("downgrade Badge by PzEvent. businessId:");
                sb2.append(str);
                sb2.append("  cid:");
                sb2.append(interfaceC1790950wb4Pa0.id());
                sb2.append(" type:");
                sb2.append(str5);
                sb2.append(" downgradeResult:");
                sb2.append(z);
                c1buj2.LIZLLL("HomeSideBarEntranceLogicManager", StringBuilderCache.release(sb2));
            }
        };
        this.k = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS851S0100000_20(this, 784));
        this.l = new LiteComponentManager<BaseSideBarEntranceComponent>() { // from class: X.0XHT
        };
        this.q = -1;
        this.r = new Pair<>("", "");
        this.f12688t = new LinkedHashMap();
        this.u = new LinkedHashMap();
        this.v = new LinkedHashMap();
        this.w = new LinkedHashMap();
        this.y = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS851S0100000_20(this, 782));
        this.B = new Object();
        this.C = new CompositeDisposable();
        this.E = new ArrayList();
    }

    @Override // X.C0XOK
    public final void LJI(String businessId) {
        Object objCreateFailure;
        InterfaceC852530XPs interfaceC852530XPs;
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        C1BQX.LIZIZ.LIZLLL("HomeSideBarEntranceLogicManager", "Remove Entrance Component:" + businessId);
        try {
            objCreateFailure = null;
            if (!Intrinsics.areEqual(businessId, "homepage_sidebar")) {
                LifecycleOwner lifecycleOwnerLIZIZ = LIZIZ("homepage_sidebar");
                if ((lifecycleOwnerLIZIZ instanceof InterfaceC852530XPs) && (interfaceC852530XPs = (InterfaceC852530XPs) lifecycleOwnerLIZIZ) != null) {
                    interfaceC852530XPs.LIZ(businessId);
                }
            }
            BaseSideBarEntranceComponent baseSideBarEntranceComponentLIZIZ = LIZIZ(businessId);
            if (baseSideBarEntranceComponentLIZIZ != null) {
                LJJIJ(baseSideBarEntranceComponentLIZIZ);
                LIZLLL(businessId);
                objCreateFailure = Unit.INSTANCE;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.si.ent.hom5", "rementcom2", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            C1BQX.LIZIZ.LIZIZ("HomeSideBarEntranceLogicManager", "HomeSideBar#removeEntranceComponent(" + businessId + ')', thM1869exceptionOrNullimpl);
            EnsureManager.ensureNotReachHere(thM1869exceptionOrNullimpl, "HomeSideBar#releaseComponent(" + businessId + ')');
        }
    }

    public final ArrayMap<String, BaseSideBarEntranceComponent> LJIILJJIL(C0XPC c0xpc) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        ArrayMap<String, BaseSideBarEntranceComponent> arrayMap = new ArrayMap<>();
        List<C849850XFk> listLJI = c0xpc.LJI();
        if (listLJI != null) {
            for (C849850XFk c849850XFk : listLJI) {
                List<C0XHP> listLIZJ = c849850XFk.LIZJ();
                if (listLIZJ != null) {
                    for (C0XHP c0xhp : listLIZJ) {
                        RenamedArrayMap<String, Class<? extends BaseSideBarEntranceComponent>> renamedArrayMap = C852230XOo.LIZ;
                        String strLIZJ = c0xhp.LIZJ();
                        String str = "";
                        if (strLIZJ == null) {
                            strLIZJ = "";
                        }
                        Class<? extends BaseSideBarEntranceComponent> clsLIZ = C852230XOo.LIZ.get(strLIZJ);
                        if (SideBarComponentRegistryOpt.LIZ() && clsLIZ == null) {
                            ISideBarComponentConfigExtension iSideBarComponentConfigExtension = (ISideBarComponentConfigExtension) ServiceManager.get().getService(ISideBarComponentConfigExtension.class, strLIZJ);
                            clsLIZ = iSideBarComponentConfigExtension != null ? iSideBarComponentConfigExtension.LIZ() : null;
                        }
                        if (clsLIZ != null) {
                            Fragment fragment = this.a;
                            String strLIZIZ = c0xhp.LIZIZ();
                            if (strLIZIZ == null) {
                                strLIZIZ = "";
                            }
                            String strLJIIIZ = c849850XFk.LJIIIZ();
                            if (strLJIIIZ == null) {
                                strLJIIIZ = "";
                            }
                            Map<String, Object> mapLIZ = c0xhp.LIZ();
                            if (mapLIZ == null) {
                                mapLIZ = new LinkedHashMap<>();
                            }
                            try {
                                BaseSideBarEntranceComponent baseSideBarEntranceComponentNewInstance = clsLIZ.getConstructor(C849520XEd.class).newInstance(new C849520XEd(fragment, strLIZIZ, strLJIIIZ, mapLIZ));
                                if (baseSideBarEntranceComponentNewInstance.LIZIZ()) {
                                    String strLIZIZ2 = c0xhp.LIZIZ();
                                    if (strLIZIZ2 != null) {
                                        str = strLIZIZ2;
                                    }
                                    arrayMap.put(str, baseSideBarEntranceComponentNewInstance);
                                } else {
                                    C1BQX c1bqx = C1BQX.LIZIZ;
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("initModuleComponent, can't load target biz:");
                                    sb.append(c0xhp.LIZIZ());
                                    sb.append(" by env.");
                                    c1bqx.LJIIIIZZ("HomeSideBarEntranceLogicManager", StringBuilderCache.release(sb));
                                }
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.si.ent.hom5", "bucom26", "java/lang/Exception", ProfileManager.VERSION);
                                C1BQX c1bqx2 = C1BQX.LIZIZ;
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("initComponents() e: ");
                                sb2.append(e);
                                c1bqx2.LIZ("HomeSideBarEntranceLogicManager", StringBuilderCache.release(sb2));
                            }
                        }
                    }
                }
            }
        }
        return arrayMap;
    }

    public final void LJJIJ(BaseSideBarEntranceComponent baseSideBarEntranceComponent) {
        Object objCreateFailure;
        String str = baseSideBarEntranceComponent.a.LIZIZ;
        try {
            C1BQX c1bqx = C1BQX.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("releaseComponent:");
            sb.append(str);
            c1bqx.LIZLLL("HomeSideBarEntranceLogicManager", StringBuilderCache.release(sb));
            removePendantView(str);
            hideDotTips(str, 1);
            updateNumberDotTips(str, 0, null, null, null, null, null);
            hideCaption("", str);
            baseSideBarEntranceComponent.LJIIIZ();
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.si.ent.hom5", "relcom2", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            C1BQX c1bqx2 = C1BQX.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("HomeSideBar#releaseComponent(");
            sb2.append(str);
            sb2.append(')');
            c1bqx2.LIZIZ("HomeSideBarEntranceLogicManager", StringBuilderCache.release(sb2), thM1869exceptionOrNullimpl);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("HomeSideBar#releaseComponent(");
            sb3.append(str);
            sb3.append(')');
            EnsureManager.ensureNotReachHere(thM1869exceptionOrNullimpl, StringBuilderCache.release(sb3));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x015d  */
    @Override // X.InterfaceC853710XUg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(java.lang.String r8) {
        /*
            Method dump skipped, instructions count: 399
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sidebar.entrance.HomeSideBarEntranceLogicManager.LIZJ(java.lang.String):void");
    }

    @Override // X.InterfaceC852400XPf
    public final void hideCaption(String str, String businessId) {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        InterfaceC852400XPf interfaceC852400XPfLJIL = LJIL();
        if (interfaceC852400XPfLJIL != null) {
            interfaceC852400XPfLJIL.hideCaption("", businessId);
        }
    }

    @Override // X.InterfaceC852400XPf
    public final void showEntryAnim(C0XTA config, InterfaceC852270XOs interfaceC852270XOs) {
        Intrinsics.checkNotNullParameter(config, "config");
        HomeSideBarServiceProxy.INSTANCE.businessInHomeSideBar(config.LIZ, new ALambdaS243S0300000_20(interfaceC852270XOs, config, this, 25));
    }

    @Override // X.InterfaceC853710XUg
    public final void LIZLLL(View view, final String from) throws JSONException {
        final boolean z;
        Intrinsics.checkNotNullParameter(from, "from");
        if (((LinkedHashMap) this.d).get(from) == null) {
            C1BQX.LIZIZ.LIZ("HomeSideBarEntranceLogicManager", "onEntranceClick call before register");
            return;
        }
        HomePageDiffAbilityDefaultImpl.LJJIJIIJIL().LJJIJIIJI();
        final boolean zAreEqual = Intrinsics.areEqual(from, "homepage_home");
        FragmentActivity activity = this.a.getActivity();
        IPadMultiScreenDelegate iPadMultiScreenDelegate = IPadMultiScreenDelegate.INSTANCE;
        if (iPadMultiScreenDelegate.isMultiSplitScreenOpen(activity)) {
            if (activity != null) {
                final WeakReference weakReference = new WeakReference(view);
                if (view == null) {
                    z = true;
                } else {
                    z = false;
                }
                iPadMultiScreenDelegate.LIZJ(activity, true, "click_sidebar", new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.sidebar.entrance.HomeSideBarEntranceLogicManager$scheduleEntranceClick$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Unit invoke() throws JSONException {
                        View view2 = weakReference.get();
                        boolean z2 = z;
                        HomeSideBarEntranceLogicManager homeSideBarEntranceLogicManager = this;
                        String str = from;
                        boolean z3 = zAreEqual;
                        View view3 = view2;
                        if (z2 || view3 != null) {
                            homeSideBarEntranceLogicManager.LJJIIJZLJL(view3, str, z3);
                        }
                        return Unit.INSTANCE;
                    }
                });
                return;
            }
            return;
        }
        LJJIIJZLJL(view, from, zAreEqual);
    }

    public final HomeSideBarEntranceLogicManager LJJIIZI(String from, InterfaceC852400XPf viewHandler) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(viewHandler, "viewHandler");
        if (((LinkedHashMap) this.d).get(from) != null && !Intrinsics.areEqual(((LinkedHashMap) this.d).get(from), viewHandler)) {
            C1BQX c1bqx = C1BQX.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("register, from: ");
            sb.append(from);
            sb.append(", replace handler. origin is ");
            sb.append(((LinkedHashMap) this.d).get(from));
            sb.append(", new is ");
            sb.append(viewHandler);
            c1bqx.LJIIIIZZ("HomeSideBarEntranceLogicManager", StringBuilderCache.release(sb));
        }
        this.d.put(from, viewHandler);
        C1BQX c1bqx2 = C1BQX.LIZIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("register, from: ");
        sb2.append(from);
        c1bqx2.LIZLLL("HomeSideBarEntranceLogicManager", StringBuilderCache.release(sb2));
        return this;
    }

    public final boolean LJJIJIIJIL(int i, String str) {
        if (Intrinsics.areEqual(LJIILL(this.r), str)) {
            C1BQX c1bqx = C1BQX.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("removePendant, id: ");
            sb.append(str);
            sb.append(", cause:");
            sb.append(i);
            c1bqx.LIZLLL("HomeSideBarEntranceLogicManager", StringBuilderCache.release(sb));
            String strLJIILL = LJIILL(this.r);
            this.r = new Pair<>("", "");
            ALambdaS71S1000000_20 aLambdaS71S1000000_20 = new ALambdaS71S1000000_20(str, 12);
            Object obj = ((LinkedHashMap) this.d).get("homepage_home");
            if (obj != null) {
                aLambdaS71S1000000_20.invoke(obj);
            }
            BaseSideBarEntranceComponent baseSideBarEntranceComponentLIZIZ = LIZIZ(strLJIILL);
            if (baseSideBarEntranceComponentLIZIZ != null) {
                baseSideBarEntranceComponentLIZIZ.LJIILLIIL(i);
            }
            HomeSideBarContainerViewModel homeSideBarContainerViewModel = this.s;
            if (homeSideBarContainerViewModel != null) {
                homeSideBarContainerViewModel.nl1(0, null, "", null, null, null, null, null);
                return true;
            }
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC852400XPf
    public final void hideDotTips(String businessId, int i) {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        C1BQX c1bqx = C1BQX.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hideDot, businessId:");
        sb.append(businessId);
        c1bqx.LIZLLL("HomeSideBarEntranceLogicManager", StringBuilderCache.release(sb));
        Object obj = ((LinkedHashMap) this.f12688t).get(businessId);
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(obj, bool)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("cache hideRedPointOrBadge task. businessId:");
            sb2.append(businessId);
            sb2.append(" type:RedDot");
            c1bqx.LJIIIIZZ("Dot", StringBuilderCache.release(sb2));
            this.v.put(businessId, bool);
            return;
        }
        HomeSideBarContainerViewModel homeSideBarContainerViewModel = this.s;
        if (homeSideBarContainerViewModel == null) {
            return;
        }
        HomeSideBarContainerViewModel.rl1(homeSideBarContainerViewModel, businessId, false, null, null, false, Integer.valueOf(i), null, null, 220);
    }

    @Override // X.InterfaceC853710XUg
    public final void LJIIIZ(String from, InterfaceC852400XPf viewHandler) {
        Intrinsics.checkNotNullParameter(from, "from");
        Intrinsics.checkNotNullParameter(viewHandler, "viewHandler");
        if (!Intrinsics.areEqual(((LinkedHashMap) this.d).get(from), viewHandler)) {
            C1BQX c1bqx = C1BQX.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(from);
            sb.append(" call onEntranceDestroy, but handler not in list.call handler=");
            sb.append(viewHandler);
            sb.append(", current handlers = ");
            sb.append(this.d);
            c1bqx.LIZLLL("HomeSideBarEntranceLogicManager", StringBuilderCache.release(sb));
            return;
        }
        this.d.remove(from);
        if (!this.d.isEmpty()) {
            C1BQX c1bqx2 = C1BQX.LIZIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(from);
            sb2.append(" call onEntranceDestroy, remaining entrance:");
            sb2.append(this.d);
            c1bqx2.LIZLLL("HomeSideBarEntranceLogicManager", StringBuilderCache.release(sb2));
            return;
        }
        C1BQX.LIZIZ.LIZLLL("HomeSideBarEntranceLogicManager", "onEntranceDestroy, all entrance destroyed");
        this.o = true;
        this.C.dispose();
        this.A = false;
        this.f12687m = false;
        LJJIJIIJI();
        C788130Up6.LIZ.getClass();
        C788130Up6.LJIIIIZZ(C0XF5.class, this);
        EzHomePage ezHomePage = EzHomePage.INSTANCE;
        ezHomePage.clearSideBarEntranceLifecycleOwner(this.a);
        EventBusWrapper.unregister(this);
        InterfaceC829820Wa9 interfaceC829820Wa9 = this.c;
        if (interfaceC829820Wa9 != null) {
            interfaceC829820Wa9.LJJJJZ((InterfaceC565180LzN) this.i.getValue());
        }
        HomeSideBarServiceProxy.INSTANCE.removeSideBarAbilityEnableListener((C852300XOv) this.y.getValue());
        InterfaceC852450XPk homeTopLeftPzAbility = ezHomePage.getHomeTopLeftPzAbility();
        if (homeTopLeftPzAbility != null) {
            homeTopLeftPzAbility.Zd(this.j);
        }
    }

    public static void LJJIJLIJ(String str, InterfaceC852400XPf interfaceC852400XPf, String str2) {
        if (HomeSideBarEntranceBadgeBlackListExp.LIZ(str)) {
            C1BQX c1bqx = C1BQX.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("showDot, from:");
            sb.append(str);
            sb.append(", businessId:");
            sb.append(str2);
            sb.append(", disable by blacklist");
            c1bqx.LIZLLL("HomeSideBarEntranceLogicManager", StringBuilderCache.release(sb));
            return;
        }
        if (interfaceC852400XPf != null) {
            interfaceC852400XPf.showDotTips(str2, null, null, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x0155 A[PHI: r8
      0x0155: PHI (r8v5 X.0XRv) = (r8v4 X.0XRv), (r8v7 X.0XRv) binds: [B:46:0x0125, B:59:0x0153] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0180  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIIJZLJL(android.view.View r11, java.lang.String r12, boolean r13) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 392
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.sidebar.entrance.HomeSideBarEntranceLogicManager.LJJIIJZLJL(android.view.View, java.lang.String, boolean):void");
    }

    @Override // X.InterfaceC852400XPf
    public final void showCaption(String componentId, C0XUZ sideBarCaptionConfig, C0XUX c0xux, C853280XSp c853280XSp) {
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        Intrinsics.checkNotNullParameter(sideBarCaptionConfig, "sideBarCaptionConfig");
        HomeSideBarServiceProxy.INSTANCE.businessInHomeSideBar(sideBarCaptionConfig.LIZ, new ALambdaS21S1400000_20(componentId, sideBarCaptionConfig, c0xux, this, c853280XSp, 0));
    }

    public static void LJJIJL(String str, InterfaceC852400XPf interfaceC852400XPf, String str2, int i) {
        if (HomeSideBarEntranceBadgeBlackListExp.LIZ(str)) {
            C1BQX c1bqx = C1BQX.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("showCount, from:");
            sb.append(str);
            sb.append(", businessId:");
            sb.append(str2);
            sb.append(", disable by blacklist");
            c1bqx.LIZLLL("HomeSideBarEntranceLogicManager", StringBuilderCache.release(sb));
            return;
        }
        if (interfaceC852400XPf != null) {
            interfaceC852400XPf.updateNumberDotTips(str2, i, null, null, null, null, null);
        }
    }

    @Override // X.InterfaceC852400XPf
    public final void showBubble(final String businessId, final String text, final IHomePageBubbleListener iHomePageBubbleListener, final C853280XSp c853280XSp) {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        Intrinsics.checkNotNullParameter(text, "text");
        if (((Boolean) HomeSideBarEntryConfig.LIZLLL.getValue()).booleanValue()) {
            if (iHomePageBubbleListener != null) {
                iHomePageBubbleListener.onResult(2);
                return;
            }
            return;
        }
        if (businessId.length() == 0) {
            C1BQX c1bqx = C1BQX.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("showBubble(), id: ");
            sb.append(businessId);
            sb.append(" , result:3");
            c1bqx.LJIIIIZZ("HomeSideBarEntranceLogicManager", StringBuilderCache.release(sb));
            if (iHomePageBubbleListener == null) {
                return;
            }
            iHomePageBubbleListener.onResult(3);
            return;
        }
        HomeSideBarContainerViewModel homeSideBarContainerViewModel = this.s;
        if (homeSideBarContainerViewModel == null) {
            return;
        }
        homeSideBarContainerViewModel.il1(businessId, new Function1<Boolean, Unit>() { // from class: com.ss.android.ugc.aweme.sidebar.entrance.HomeSideBarEntranceLogicManager$showBubbleView$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                if (!bool.booleanValue()) {
                    C1BQX c1bqx2 = C1BQX.LIZIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("showBubble(), id: ");
                    sb2.append(businessId);
                    sb2.append(" , result:6");
                    c1bqx2.LJIIIIZZ("HomeSideBarEntranceLogicManager", StringBuilderCache.release(sb2));
                    IHomePageBubbleListener iHomePageBubbleListener2 = iHomePageBubbleListener;
                    if (iHomePageBubbleListener2 != null) {
                        iHomePageBubbleListener2.onResult(6);
                    }
                } else {
                    InterfaceC852400XPf interfaceC852400XPfLJIL = this.LJIL();
                    if (interfaceC852400XPfLJIL != null) {
                        interfaceC852400XPfLJIL.showBubble(businessId, text, iHomePageBubbleListener, c853280XSp);
                    }
                }
                return Unit.INSTANCE;
            }
        });
    }

    @Override // X.InterfaceC852400XPf
    public final void showDotTips(String businessId, C853280XSp c853280XSp, C1021060cZJ c1021060cZJ, Function1<? super Integer, Unit> function1) throws JSONException {
        Boolean boolValueOf;
        boolean z;
        String strCurrentShowTab;
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        C1BQX c1bqx = C1BQX.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showDot, businessId:");
        sb.append(businessId);
        sb.append(", disable:");
        Lazy lazy = HomeSideBarEntryConfig.LIZIZ;
        sb.append(((Boolean) lazy.getValue()).booleanValue());
        sb.append(", isOpen: ");
        InterfaceC829820Wa9 interfaceC829820Wa9 = this.c;
        if (interfaceC829820Wa9 != null) {
            boolValueOf = Boolean.valueOf(interfaceC829820Wa9.LJIILIIL());
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        sb.append(", drop:");
        sb.append(this.h);
        c1bqx.LIZLLL("HomeSideBarEntranceLogicManager", StringBuilderCache.release(sb));
        if (businessId.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            if (function1 != null) {
                function1.invoke(2);
                return;
            }
            return;
        }
        if (((Boolean) lazy.getValue()).booleanValue()) {
            SideBarMonitorHelper.LJI(1, 1, businessId, "tips_disable", "");
            if (function1 != null) {
                function1.invoke(2);
                return;
            }
            return;
        }
        InterfaceC829820Wa9 interfaceC829820Wa92 = this.c;
        if (interfaceC829820Wa92 != null && interfaceC829820Wa92.LJIILIIL()) {
            IHomeBottomTabAbility bottomTabAbility = EzHomePage.getBottomTabAbility();
            if (bottomTabAbility == null || (strCurrentShowTab = bottomTabAbility.currentShowTab()) == null) {
                strCurrentShowTab = "";
            }
            if (!HomeSideBarEntranceBadgeBlackListExp.LIZ(strCurrentShowTab)) {
                SideBarMonitorHelper.LJI(1, 1, businessId, "sidebar_open", "");
                if (function1 != null) {
                    function1.invoke(2);
                    return;
                }
                return;
            }
        }
        if (this.h) {
            SideBarMonitorHelper.LJI(1, 1, businessId, "before_closed", "");
            if (function1 != null) {
                function1.invoke(2);
                return;
            }
            return;
        }
        this.f12688t.put(businessId, Boolean.TRUE);
        InterfaceC852450XPk homeTopLeftPzAbility = EzHomePage.INSTANCE.getHomeTopLeftPzAbility();
        if (homeTopLeftPzAbility != null) {
            homeTopLeftPzAbility.DZ(businessId, "RedDot", new ALambdaS21S1400000_20(this, (HomeSideBarEntranceLogicManager) businessId, (String) function1, (Function1<? super Integer, Unit>) c853280XSp, (C853280XSp) c1021060cZJ, (C1021060cZJ) 1));
        }
    }

    @Override // X.InterfaceC852400XPf
    public final boolean showPendantView(final String businessId, final View newPendantView, final String pendantType, final String realBusinessId) {
        InterfaceC852400XPf interfaceC852400XPfLJIL;
        int iIntValue;
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        Intrinsics.checkNotNullParameter(newPendantView, "newPendantView");
        Intrinsics.checkNotNullParameter(pendantType, "pendantType");
        Intrinsics.checkNotNullParameter(realBusinessId, "realBusinessId");
        C1BQX c1bqx = C1BQX.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showPendant, id: ");
        sb.append(businessId);
        sb.append("  realBizId:");
        sb.append(realBusinessId);
        sb.append(", disable:");
        Lazy lazy = HomeSideBarEntryConfig.LJ;
        sb.append(((Boolean) lazy.getValue()).booleanValue());
        c1bqx.LIZLLL("HomeSideBarEntranceLogicManager", StringBuilderCache.release(sb));
        if (((LinkedHashMap) this.d).get("homepage_home") == null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("showPendantView, homeHandler is has not init, viewhandlers:");
            sb2.append(this.d);
            c1bqx.LIZLLL("HomeSideBarEntranceLogicManager", StringBuilderCache.release(sb2));
            return false;
        }
        if (((Boolean) lazy.getValue()).booleanValue()) {
            SideBarMobHelper.LJIJJ(1, 9, businessId, realBusinessId);
            return false;
        }
        InterfaceC852400XPf interfaceC852400XPfLJIL2 = LJIL();
        if ((interfaceC852400XPfLJIL2 != null && interfaceC852400XPfLJIL2.hasCaptionShowing()) || ((interfaceC852400XPfLJIL = LJIL()) != null && interfaceC852400XPfLJIL.hasEntryAnimShowing())) {
            SideBarMobHelper.LJIJJ(1, 6, businessId, realBusinessId);
            return false;
        }
        if (Intrinsics.areEqual(LJIILL(this.r), businessId)) {
            return false;
        }
        RenamedArrayMap<String, Class<? extends BaseSideBarEntranceComponent>> renamedArrayMap = C852230XOo.LIZ;
        RenamedArrayMap<String, Integer> renamedArrayMap2 = C852230XOo.LIZJ;
        Integer num = renamedArrayMap2.get(businessId);
        int iIntValue2 = UserPublishActiveness.INVALID_VALUE;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = UserPublishActiveness.INVALID_VALUE;
        }
        String businessId2 = LJIILL(this.r);
        Intrinsics.checkNotNullParameter(businessId2, "businessId");
        Integer num2 = renamedArrayMap2.get(businessId2);
        if (num2 != null) {
            iIntValue2 = num2.intValue();
        }
        if (iIntValue < iIntValue2) {
            newPendantView.setImportantForAccessibility(4);
            String strLJIILL = LJIILL(this.r);
            this.r = new Pair<>(businessId, pendantType);
            Function1<InterfaceC852400XPf, Unit> function1 = new Function1<InterfaceC852400XPf, Unit>() { // from class: com.ss.android.ugc.aweme.sidebar.entrance.HomeSideBarEntranceLogicManager.showPendantView.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC852400XPf interfaceC852400XPf) {
                    InterfaceC852400XPf ability = interfaceC852400XPf;
                    Intrinsics.checkNotNullParameter(ability, "ability");
                    ability.showPendantView(businessId, newPendantView, pendantType, realBusinessId);
                    return Unit.INSTANCE;
                }
            };
            Object obj = ((LinkedHashMap) this.d).get("homepage_home");
            if (obj != null) {
                function1.invoke(obj);
            }
            BaseSideBarEntranceComponent baseSideBarEntranceComponentLIZIZ = LIZIZ(strLJIILL);
            if (baseSideBarEntranceComponentLIZIZ != null) {
                baseSideBarEntranceComponentLIZIZ.LJIILLIIL(2);
            }
            HomeSideBarContainerViewModel homeSideBarContainerViewModel = this.s;
            if (homeSideBarContainerViewModel != null) {
                homeSideBarContainerViewModel.nl1(0, null, "", null, null, null, null, null);
            }
            String entranceStatus = LJIILIIL();
            Intrinsics.checkNotNullParameter(entranceStatus, "entranceStatus");
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("entrance_status", entranceStatus);
            eventMapBuilderNewBuilder.appendParam("biz_id", realBusinessId);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("navigation_entrance_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.sidebar.SideBarMobHelper", "com.ss.android.ugc.aweme.sidebar.SideBarMobHelper", "mobEntrancePendantShow", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
            if (!Intrinsics.areEqual(businessId, "homepage_sidebar")) {
                SideBarMobHelper.LIZJ = -3L;
            } else {
                SideBarMobHelper.LIZJ = SystemClock.elapsedRealtime();
            }
            SideBarMobHelper.LJIJJ(0, 0, businessId, realBusinessId);
            return true;
        }
        SideBarMobHelper.LJIJJ(1, 4, businessId, realBusinessId);
        return false;
    }

    @Override // X.InterfaceC852400XPf
    public final void updateNumberDotTips(final String businessId, final int i, final Function1<? super Boolean, Unit> function1, final C853280XSp c853280XSp, Integer num, final C1021060cZJ c1021060cZJ, final Function1<? super Integer, Unit> function12) throws JSONException {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        Lazy lazy = HomeSideBarEntryConfig.LIZJ;
        int iIntValue = 1;
        if (((Boolean) lazy.getValue()).booleanValue()) {
            SideBarMonitorHelper.LJI(1, 2, businessId, "tips_disable", "");
            if (function1 != null) {
                function1.invoke(Boolean.FALSE);
            }
            if (function12 != null) {
                function12.invoke(2);
                return;
            }
            return;
        }
        if (i <= 0) {
            C1BQX c1bqx = C1BQX.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateNumberDotTips, hide number, businessId:");
            sb.append(businessId);
            c1bqx.LIZLLL("HomeSideBarEntranceLogicManager", StringBuilderCache.release(sb));
            Object obj = ((LinkedHashMap) this.u).get(businessId);
            Boolean bool = Boolean.TRUE;
            if (Intrinsics.areEqual(obj, bool)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("cache hideRedPointOrBadge task. businessId:");
                sb2.append(businessId);
                sb2.append(" type:RedDot");
                c1bqx.LJIIIIZZ("Dot", StringBuilderCache.release(sb2));
                this.w.put(businessId, bool);
            } else {
                HomeSideBarContainerViewModel homeSideBarContainerViewModel = this.s;
                if (homeSideBarContainerViewModel != null) {
                    if (num != null) {
                        iIntValue = num.intValue();
                    }
                    homeSideBarContainerViewModel.sl1(businessId, 0, null, Integer.valueOf(iIntValue), null, null);
                }
            }
            if (function1 != null) {
                function1.invoke(bool);
            }
            if (function12 != null) {
                function12.invoke(2);
                return;
            }
            return;
        }
        C1BQX c1bqx2 = C1BQX.LIZIZ;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("updateNumberDotTips, businessId:");
        sb3.append(businessId);
        sb3.append(", count:");
        sb3.append(i);
        sb3.append(", numDotDisable:");
        sb3.append(((Boolean) lazy.getValue()).booleanValue());
        c1bqx2.LIZLLL("HomeSideBarEntranceLogicManager", StringBuilderCache.release(sb3));
        this.u.put(businessId, Boolean.TRUE);
        InterfaceC852450XPk homeTopLeftPzAbility = EzHomePage.INSTANCE.getHomeTopLeftPzAbility();
        if (homeTopLeftPzAbility != null) {
            homeTopLeftPzAbility.DZ(businessId, "NumberDot", new Function1<C1791600wc7, Unit>() { // from class: com.ss.android.ugc.aweme.sidebar.entrance.HomeSideBarEntranceLogicManager.updateNumberDotTips.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(C1791600wc7 c1791600wc7) throws JSONException {
                    C1791600wc7 verifyResult = c1791600wc7;
                    Intrinsics.checkNotNullParameter(verifyResult, "verifyResult");
                    Map<String, Boolean> map = HomeSideBarEntranceLogicManager.this.u;
                    String str = businessId;
                    Boolean bool2 = Boolean.FALSE;
                    map.put(str, bool2);
                    String str2 = null;
                    if (Intrinsics.areEqual(((LinkedHashMap) HomeSideBarEntranceLogicManager.this.w).get(businessId), Boolean.TRUE)) {
                        SideBarMonitorHelper.LJI(1, 2, businessId, "hide_before_verify_return", "");
                        C1BQX c1bqx3 = C1BQX.LIZIZ;
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("hide before show. type:NumberDot businessId:");
                        sb4.append(businessId);
                        c1bqx3.LJIIIIZZ("Dot", StringBuilderCache.release(sb4));
                        HomeSideBarEntranceLogicManager.this.w.remove(businessId);
                        HomeSideBarContainerViewModel homeSideBarContainerViewModel2 = HomeSideBarEntranceLogicManager.this.s;
                        if (homeSideBarContainerViewModel2 != null) {
                            homeSideBarContainerViewModel2.sl1(businessId, 0, null, null, null, null);
                        }
                        Function1<Boolean, Unit> function13 = function1;
                        if (function13 != null) {
                            function13.invoke(bool2);
                        }
                        Function1<Integer, Unit> function14 = function12;
                        if (function14 != null) {
                            function14.invoke(2);
                        }
                    } else {
                        if (verifyResult.LJ()) {
                            if (verifyResult.LIZ()) {
                                HomeSideBarContainerViewModel homeSideBarContainerViewModel3 = HomeSideBarEntranceLogicManager.this.s;
                                if (homeSideBarContainerViewModel3 != null) {
                                    HomeSideBarContainerViewModel.rl1(homeSideBarContainerViewModel3, businessId, true, c853280XSp, 2, false, null, c1021060cZJ, function12, 48);
                                } else {
                                    String str3 = businessId;
                                    C1021060cZJ c1021060cZJ2 = c1021060cZJ;
                                    Function1<Integer, Unit> function15 = function12;
                                    C1BQX c1bqx4 = C1BQX.LIZIZ;
                                    StringBuilder sb5 = StringBuilderCache.get();
                                    sb5.append("verifyBadge sideBarViewModel is null, businessId:");
                                    sb5.append(str3);
                                    sb5.append(", componentId:");
                                    if (c1021060cZJ2 != null) {
                                        str2 = c1021060cZJ2.LIZ;
                                    }
                                    sb5.append(str2);
                                    c1bqx4.LJIIIIZZ("Dot", StringBuilderCache.release(sb5));
                                    if (function15 != null) {
                                        function15.invoke(2);
                                    }
                                }
                            } else {
                                HomeSideBarContainerViewModel homeSideBarContainerViewModel4 = HomeSideBarEntranceLogicManager.this.s;
                                if (homeSideBarContainerViewModel4 != null) {
                                    homeSideBarContainerViewModel4.sl1(businessId, i, c853280XSp, 4, c1021060cZJ, function12);
                                } else {
                                    String str4 = businessId;
                                    C1021060cZJ c1021060cZJ3 = c1021060cZJ;
                                    Function1<Integer, Unit> function16 = function12;
                                    C1BQX c1bqx5 = C1BQX.LIZIZ;
                                    StringBuilder sb6 = StringBuilderCache.get();
                                    sb6.append("verifyBadge sideBarViewModel is null, businessId:");
                                    sb6.append(str4);
                                    sb6.append(", componentId:");
                                    if (c1021060cZJ3 != null) {
                                        str2 = c1021060cZJ3.LIZ;
                                    }
                                    sb6.append(str2);
                                    c1bqx5.LJIIIIZZ("Dot", StringBuilderCache.release(sb6));
                                    if (function16 != null) {
                                        function16.invoke(2);
                                    }
                                }
                            }
                            C1BQX c1bqx6 = C1BQX.LIZIZ;
                            String str5 = "verifyBadge pass, updateNumberDotTips success. downgrade " + verifyResult.LIZ();
                            if (!HpHomeLogPerformanceOptExp.LIZ()) {
                                c1bqx6.getClass();
                                PLog.LJFF("Dot", str5);
                            }
                        } else {
                            SideBarMonitorHelper.LJI(1, 2, businessId, "verify_not_pass", "");
                            C1BQX.LIZIZ.LIZLLL("Dot", "verifyBadge not pass, updateNumberDotTips failed");
                            Function1<Integer, Unit> function17 = function12;
                            if (function17 != null) {
                                function17.invoke(2);
                            }
                        }
                        Function1<Boolean, Unit> function18 = function1;
                        if (function18 != null) {
                            function18.invoke(Boolean.valueOf(verifyResult.LJ()));
                        }
                    }
                    return Unit.INSTANCE;
                }
            });
        }
    }
}
