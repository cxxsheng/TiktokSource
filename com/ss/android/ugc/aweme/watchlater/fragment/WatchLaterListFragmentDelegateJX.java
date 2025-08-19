package com.ss.android.ugc.aweme.watchlater.fragment;

import X.AbstractC21647719h2;
import X.AbstractC564900Lyv;
import X.C0XNL;
import X.C1456505gG;
import X.C1457005gL;
import X.C1499105n8;
import X.C564870Lys;
import X.C565040Lz9;
import X.C565090LzE;
import X.C565170LzM;
import X.C565630M0g;
import X.C788130Up6;
import X.C851160XKl;
import X.InterfaceC1853410yDo;
import X.InterfaceC565180LzN;
import X.InterfaceC829820Wa9;
import Y.ACListenerS50S0100000_13;
import Y.AObjectS70S0200000_13;
import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.dialog.alert.DuxAlertDialogBuilder;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.dux.vacant.DuxVacantView;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.base.ui.CommonPageFragment;
import com.ss.android.ugc.aweme.base.ui.ScrollableViewPager;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.jingxuan.core.api.IWatchLaterServiceJX;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.main.base.IScrollSwitchAbility;
import com.ss.android.ugc.aweme.o.c2feed.core.C2Feed;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FragmentBundleDataDelegateKt;
import com.ss.android.ugc.aweme.watchlater.experiment.WatchLaterSidebarRefresh;
import com.ss.android.ugc.aweme.watchlater.fragment.BasePanelFragment;
import com.ss.android.ugc.aweme.watchlater.fragment.WatchLaterListFragment;
import com.ss.android.ugc.aweme.watchlater.network.model.request.FilterType;
import com.ss.android.ugc.aweme.watchlater.vm.dataflow.WatchLaterDataFlow;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS415S0000000_2;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.ALambdaS939S0100000_2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes6.dex */
public final class WatchLaterListFragmentDelegateJX extends CommonPageFragment implements ViewPager.OnPageChangeListener, InterfaceC1853410yDo {
    public View f;
    public View g;
    public AbstractC21647719h2 h;
    public DuxTextView j;
    public boolean k;
    public long l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f13701m;
    public boolean n;
    public C851160XKl o;
    public boolean s;
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 728));
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 727));
    public final Lazy e = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 729));
    public int p = -1;
    public final HashSet<String> q = new HashSet<>();
    public final HashSet<String> r = new HashSet<>();

    @Override // com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/watchlater/fragment/WatchLaterListFragmentDelegateJX";
    }

    @Override // com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "WatchLaterListFragmentDelegateJX";
    }

    @Override // X.InterfaceC1853410yDo
    public final String getTetrisPageName() {
        return "sider_bar_jx";
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        mobStayTime();
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        mobStayTime();
    }

    public final C564870Lys getShareVM() {
        return (C564870Lys) this.c.getValue();
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        if (EventBusWrapper.isRegistered(this)) {
            EventBusWrapper.unregister(this);
        }
    }

    public final C2Feed uV() {
        BasePanelFragment basePanelFragment;
        Fragment fragmentVV = vV();
        if (!(fragmentVV instanceof BasePanelFragment) || (basePanelFragment = (BasePanelFragment) fragmentVV) == null) {
            return null;
        }
        return basePanelFragment.d;
    }

    public final Fragment vV() {
        return getChildFragmentManager().findFragmentByTag("inner_watch_later");
    }

    public final C1499105n8 wV() {
        return (C1499105n8) this.e.getValue();
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        ViewGroup viewGroup;
        super.onDestroyView();
        View view = this.f;
        if (view != null) {
            View view2 = this.g;
            if ((view2 instanceof ViewGroup) && (viewGroup = (ViewGroup) view2) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view);
            }
        }
    }

    public final void logShow() {
        Integer numValueOf;
        List<Aweme> listBl1;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "watch_later_list");
        eventMapBuilderNewBuilder.appendParam("item_num", this.p);
        eventMapBuilderNewBuilder.appendParam("ancestor_enter_method", "navigation_watch_later");
        eventMapBuilderNewBuilder.appendParam("is_already", 0);
        WatchLaterDataFlow watchLaterDataFlow = getShareVM().a;
        if (watchLaterDataFlow != null && (listBl1 = watchLaterDataFlow.bl1()) != null) {
            numValueOf = Integer.valueOf(listBl1.size());
        } else {
            numValueOf = null;
        }
        eventMapBuilderNewBuilder.appendParam("single_item_num", numValueOf);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_watch_later_list", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.watchlater.fragment.WatchLaterListFragmentDelegateJX", "com.ss.android.ugc.aweme.watchlater.fragment.WatchLaterListFragmentDelegateJX", "logShow", "()V", "0");
    }

    public final void mobStayTime() {
        if (this.l <= 0) {
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.l;
        if (jElapsedRealtime >= 0) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "watch_later_list");
            eventMapBuilderNewBuilder.appendParam("duration", jElapsedRealtime);
            eventMapBuilderNewBuilder.appendParam("ancestor_enter_method", "navigation_watch_later");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("stay_time", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.watchlater.fragment.WatchLaterListFragmentDelegateJX", "com.ss.android.ugc.aweme.watchlater.fragment.WatchLaterListFragmentDelegateJX", "mobStayTime", "()V", "0");
        }
        this.l = 0L;
    }

    @Override // X.InterfaceC1853410yDo
    public final Fragment getFragmentByName(String pageName) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        return null;
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrollStateChanged(int i) {
        if (i == 1) {
            this.n = true;
        }
    }

    @Subscribe
    public final void onClearEvent(C1456505gG event) {
        WatchLaterListFragment watchLaterListFragment;
        Intrinsics.checkNotNullParameter(event, "event");
        Fragment fragmentVV = vV();
        if (fragmentVV != null && (fragmentVV instanceof WatchLaterListFragment) && (watchLaterListFragment = (WatchLaterListFragment) fragmentVV) != null) {
            watchLaterListFragment.onClearEvent(event);
        }
    }

    @Subscribe
    public final void onTotalListNumReturn(C565090LzE event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.p < 0) {
            this.p = event.LIZ;
            logShow();
        } else {
            this.p = event.LIZ;
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageSelected(int i) {
        String strCurrentShowTab;
        if (i == 0 && this.n && !this.k) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
            if (topTabAbility != null) {
                strCurrentShowTab = topTabAbility.currentShowTab();
            } else {
                strCurrentShowTab = null;
            }
            eventMapBuilderNewBuilder.appendParam("enter_from", strCurrentShowTab);
            eventMapBuilderNewBuilder.appendParam("enter_method", "slide");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("navigation_watch_later_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.watchlater.fragment.WatchLaterListFragmentDelegateJX", "com.ss.android.ugc.aweme.watchlater.fragment.WatchLaterListFragmentDelegateJX", "onPageSelected", "(I)V", "0");
        }
        this.n = false;
    }

    public final void xV(boolean z) {
        Object objCreateFailure;
        if (WatchLaterSidebarRefresh.LIZ()) {
            try {
                objCreateFailure = Boolean.valueOf(getChildFragmentManager().executePendingTransactions());
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.wat1.fra.WatchLaterListFragmentDelegateJX", "realReload", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Result.m1869exceptionOrNullimpl(objCreateFailure);
        }
        Fragment fragmentVV = vV();
        if (fragmentVV != null) {
            Bundle bundle = new Bundle();
            FragmentBundleDataDelegateKt.put(bundle, "enter_from", "watch_later_list");
            FragmentBundleDataDelegateKt.put(bundle, "ancestor_enter_method", "navigation_watch_later");
            if (z) {
                FragmentBundleDataDelegateKt.put(bundle, "jx_refresh_when_create", Boolean.TRUE);
            }
            FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
            Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
            fragmentTransactionBeginTransaction.remove(fragmentVV);
            fragmentTransactionBeginTransaction.add(R.id.yax, WatchLaterListFragment.class, bundle, "inner_watch_later");
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
        this.s = false;
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        getShareVM().a = C565040Lz9.LIZ(getActivity(), null, FilterType.ITEM_UN_FINISH.getValue(), 0, 20);
        C565630M0g c565630M0g = AbstractC21647719h2.w;
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        c565630M0g.getClass();
        this.h = C565630M0g.LIZ(fragmentActivityRequireActivity);
        C1499105n8 c1499105n8 = (C1499105n8) this.d.getValue();
        c1499105n8.getClass();
        c1499105n8.r = "navigation_watch_later";
        if (!EventBusWrapper.isRegistered(this)) {
            EventBusWrapper.register(this);
        }
        wV().q.observe(this, new C1457005gL(new ALambdaS897S0100000_13(this, 670)), false);
        wV().s.observe(this, new C1457005gL(new ALambdaS897S0100000_13(this, 671)), false);
        this.o = new C851160XKl(this.h);
        C851160XKl c851160XKl = this.o;
        if (c851160XKl != null) {
            C788130Up6 c788130Up6 = C788130Up6.LIZ;
            FragmentActivity fragmentActivityRequireActivity2 = requireActivity();
            Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity2, "requireActivity(...)");
            c788130Up6.getClass();
            C788130Up6.LIZ(InterfaceC829820Wa9.class, c851160XKl, fragmentActivityRequireActivity2);
        }
        EzHomePage ezHomePage = EzHomePage.INSTANCE;
        FragmentActivity fragmentActivityRequireActivity3 = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity3, "requireActivity(...)");
        ezHomePage.setHomeSideBarLifecycleOwner(fragmentActivityRequireActivity3);
    }

    @Subscribe
    public final void onAddWatchLaterEvent(C565170LzM event) {
        List<Aweme> listEmptyList;
        Aweme awemeConsumeCurrentAweme;
        BasePanelFragment basePanelFragment;
        boolean z;
        WatchLaterDataFlow watchLaterDataFlow;
        AbstractC564900Lyv<T, K>.b bVar;
        SmartRefreshLayout smartRefreshLayout;
        NextLiveData<K> nextLiveData;
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(event, "event");
        Fragment fragmentVV = vV();
        if (fragmentVV != null && (fragmentVV instanceof WatchLaterListFragment)) {
            if (event.LIZJ && (str2 = event.LIZ) != null && !CollectionsKt___CollectionsKt.contains(this.q, str2)) {
                this.p++;
                String str3 = event.LIZ;
                if (str3 != null) {
                    this.q.add(str3);
                    this.r.remove(str3);
                }
            }
            if (event.LJFF && (str = event.LIZ) != null && !CollectionsKt___CollectionsKt.contains(this.r, str)) {
                int i = this.p;
                if (i > 0) {
                    this.p = i - 1;
                }
                String str4 = event.LIZ;
                if (str4 != null) {
                    this.r.add(str4);
                    this.q.remove(str4);
                }
            }
            AObjectS70S0200000_13 aObjectS70S0200000_13 = new AObjectS70S0200000_13(event, this, 11);
            WatchLaterDataFlow watchLaterDataFlow2 = getShareVM().a;
            if (watchLaterDataFlow2 != null && (nextLiveData = watchLaterDataFlow2.b) != 0) {
                nextLiveData.observeForever(aObjectS70S0200000_13, false);
            }
            ArrayList arrayList = new ArrayList();
            WatchLaterDataFlow watchLaterDataFlow3 = getShareVM().a;
            if (watchLaterDataFlow3 == null || (listEmptyList = watchLaterDataFlow3.bl1()) == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            arrayList.addAll(listEmptyList);
            IWatchLaterServiceJX iWatchLaterServiceJX = (IWatchLaterServiceJX) ServiceManager.get().getService(IWatchLaterServiceJX.class);
            if (iWatchLaterServiceJX != null) {
                awemeConsumeCurrentAweme = iWatchLaterServiceJX.consumeCurrentAweme();
            } else {
                awemeConsumeCurrentAweme = null;
            }
            if (event.LIZJ && awemeConsumeCurrentAweme != null && Intrinsics.areEqual(awemeConsumeCurrentAweme.getAid(), event.LIZ)) {
                arrayList.add(0, awemeConsumeCurrentAweme);
                ((IWatchLaterServiceJX) ServiceManager.get().getService(IWatchLaterServiceJX.class)).cacheCurrentAweme(null);
                C2Feed c2FeedUV = uV();
                if (c2FeedUV != null && (smartRefreshLayout = c2FeedUV.f) != null) {
                    smartRefreshLayout.setVisibility(0);
                }
                if (WatchLaterSidebarRefresh.LIZ() && (watchLaterDataFlow = getShareVM().a) != null && (bVar = watchLaterDataFlow.p) != null) {
                    z = bVar.LIZ.n;
                } else {
                    z = false;
                }
                WatchLaterDataFlow watchLaterDataFlow4 = getShareVM().a;
                if (watchLaterDataFlow4 != null) {
                    watchLaterDataFlow4.gl1(arrayList, z, false);
                    return;
                }
                return;
            }
            if (event.LJ || event.LIZLLL || !(fragmentVV instanceof BasePanelFragment) || (basePanelFragment = (BasePanelFragment) fragmentVV) == null) {
                return;
            }
            basePanelFragment.jC();
        }
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        MutableLiveData<Boolean> mutableLiveData;
        List<Aweme> listBl1;
        Integer value;
        DmtStatusView dmtStatusViewLJIIJJI;
        List<Aweme> listBl12;
        List<Aweme> listBl13;
        Integer value2;
        DmtStatusView dmtStatusViewLJIIJJI2;
        WatchLaterListFragment watchLaterListFragment;
        MutableLiveData<Boolean> mutableLiveData2;
        ViewGroup viewGroup;
        CommonPageFragment commonPageFragmentDl1;
        super.setUserVisibleHint(z);
        if (z) {
            if (!this.f13701m) {
                getChildFragmentManager().registerFragmentLifecycleCallbacks(new FragmentManager.FragmentLifecycleCallbacks() { // from class: X.0Lxx
                    @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
                    public final void onFragmentCreated(FragmentManager fm, Fragment f, Bundle bundle) {
                        Intrinsics.checkNotNullParameter(fm, "fm");
                        Intrinsics.checkNotNullParameter(f, "f");
                        if (f instanceof WatchLaterListFragment) {
                            BasePanelFragment basePanelFragment = (BasePanelFragment) f;
                            Bundle arguments = basePanelFragment.getArguments();
                            if (arguments != null && arguments.getBoolean("jx_refresh_when_create")) {
                                Bundle arguments2 = basePanelFragment.getArguments();
                                if (arguments2 != null) {
                                    arguments2.remove("jx_refresh_when_create");
                                }
                                basePanelFragment.jC();
                            }
                            EventBusWrapper.unregister(f);
                        }
                    }

                    @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
                    public final void onFragmentViewCreated(FragmentManager fm, Fragment f, View v, Bundle bundle) {
                        RecyclerView recyclerView;
                        DmtStatusView dmtStatusViewLJIIJJI3;
                        DmtStatusView.Builder builderNewBuilder;
                        DmtStatusView dmtStatusViewLJIIJJI4;
                        Intrinsics.checkNotNullParameter(fm, "fm");
                        Intrinsics.checkNotNullParameter(f, "f");
                        Intrinsics.checkNotNullParameter(v, "v");
                        if (f instanceof WatchLaterListFragment) {
                            BasePanelFragment basePanelFragment = (BasePanelFragment) f;
                            C2Feed c2Feed = basePanelFragment.d;
                            if (c2Feed != null && (dmtStatusViewLJIIJJI3 = c2Feed.LJIIJJI()) != null && (builderNewBuilder = dmtStatusViewLJIIJJI3.newBuilder()) != null) {
                                Context contextRequireActivity = this.a.requireActivity();
                                if (contextRequireActivity == null) {
                                    contextRequireActivity = AppContextManager.INSTANCE.getApplicationContext();
                                }
                                DuxVacantView duxVacantView = new DuxVacantView(contextRequireActivity, null, null, 14);
                                TextView titleView = duxVacantView.getTitleView();
                                titleView.setText("暂无内容");
                                titleView.setPadding(0, 0, 0, 0);
                                titleView.setTextSize(1, 17.0f);
                                ViewGroup.LayoutParams layoutParams = titleView.getLayoutParams();
                                if (layoutParams != null) {
                                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                                    marginLayoutParams.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(titleView, marginLayoutParams);
                                    TextView descView = duxVacantView.getDescView();
                                    descView.setText("抖音和精选添加「稍后再看」的内容\n都可以展示哦～");
                                    descView.setPadding(0, 0, 0, 0);
                                    descView.setGravity(1);
                                    descView.setTextSize(1, 14.0f);
                                    ViewGroup.LayoutParams layoutParams2 = descView.getLayoutParams();
                                    if (layoutParams2 != null) {
                                        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                                        marginLayoutParams2.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(descView, marginLayoutParams2);
                                        ViewExtensionsKt.makeGone(duxVacantView.getBtnView());
                                        ViewExtensionsKt.makeGone(duxVacantView.getSolutionEntranceView());
                                        duxVacantView.disableAutoFitImageSize();
                                        duxVacantView.setStatusImageSize(DuxVacantView.StatusImageSize.STANDARD);
                                        duxVacantView.setStatusImage(ContextCompat.getDrawable(duxVacantView.getRootView().getContext(), R.drawable.__res_0x7f083473));
                                        duxVacantView.setAlignment(DuxVacantView.Alignment.CENTER);
                                        builderNewBuilder.setEmptyView(duxVacantView);
                                        C2Feed c2Feed2 = basePanelFragment.d;
                                        if (c2Feed2 != null && (dmtStatusViewLJIIJJI4 = c2Feed2.LJIIJJI()) != null) {
                                            dmtStatusViewLJIIJJI4.setBuilder(builderNewBuilder);
                                        }
                                    } else {
                                        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                                    }
                                } else {
                                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                                }
                            }
                            C2Feed c2Feed3 = basePanelFragment.d;
                            if (c2Feed3 != null && (recyclerView = c2Feed3.getRecyclerView()) != null) {
                                recyclerView.setItemAnimator(null);
                            }
                        }
                    }
                }, false);
                FragmentTransaction fragmentTransactionBeginTransaction = getChildFragmentManager().beginTransaction();
                Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
                Bundle bundle = new Bundle();
                FragmentBundleDataDelegateKt.put(bundle, "enter_from", "watch_later_list");
                FragmentBundleDataDelegateKt.put(bundle, "ancestor_enter_method", "navigation_watch_later");
                fragmentTransactionBeginTransaction.add(R.id.yax, WatchLaterListFragment.class, bundle, "inner_watch_later");
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                IWatchLaterServiceJX iWatchLaterServiceJX = (IWatchLaterServiceJX) ServiceManager.get().getService(IWatchLaterServiceJX.class);
                if (iWatchLaterServiceJX != null) {
                    iWatchLaterServiceJX.markSideBarEntered();
                }
                this.f13701m = true;
            } else {
                boolean zLIZ = WatchLaterSidebarRefresh.LIZ();
                if (WatchLaterSidebarRefresh.LIZ() && (this.s || zLIZ)) {
                    xV(zLIZ);
                }
            }
            View view = null;
            if (this.f == null && getContext() != null) {
                View view2 = new View(getContext());
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, new FrameLayout.LayoutParams(-1, -1));
                view2.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(view2.getContext(), R.color.__res_0x7f060261));
                view2.setTag("home_sidebar");
                this.f = view2;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS50S0100000_13(this, 246));
                View view3 = this.f;
                if (view3 != null) {
                    view3.setVisibility(8);
                }
                View view4 = this.f;
                if (view4 != null) {
                    view4.setAlpha(0.0f);
                }
                AbstractC21647719h2 abstractC21647719h2 = this.h;
                if (abstractC21647719h2 != null && (commonPageFragmentDl1 = abstractC21647719h2.dl1("page_feed")) != null) {
                    view = commonPageFragmentDl1.getView();
                }
                this.g = view;
                if ((view instanceof ViewGroup) && (viewGroup = (ViewGroup) view) != null) {
                    viewGroup.addView(this.f);
                }
            }
            View view5 = this.f;
            if (view5 != null) {
                view5.setClickable(true);
                view5.setVisibility(0);
                view5.setAlpha(1.0f);
                AbstractC21647719h2 abstractC21647719h22 = this.h;
                if (abstractC21647719h22 != null && (mutableLiveData2 = abstractC21647719h22.i) != null) {
                    mutableLiveData2.setValue(Boolean.TRUE);
                }
            }
            if (this.p >= 0) {
                logShow();
            }
            this.l = SystemClock.elapsedRealtime();
            wV().i.setValue(Boolean.TRUE);
            Fragment fragmentVV = vV();
            if ((fragmentVV instanceof WatchLaterListFragment) && (watchLaterListFragment = (WatchLaterListFragment) fragmentVV) != null) {
                watchLaterListFragment.XV();
            }
            C851160XKl c851160XKl = this.o;
            if (c851160XKl != null) {
                Iterator it = ((ArrayList) c851160XKl.b).iterator();
                while (it.hasNext()) {
                    ((InterfaceC565180LzN) it.next()).onOpen();
                }
            }
            WatchLaterDataFlow watchLaterDataFlow = getShareVM().a;
            if (watchLaterDataFlow != null && (listBl13 = watchLaterDataFlow.bl1()) != null && listBl13.isEmpty() && (value2 = wV().s.getValue()) != null && value2.intValue() > 0) {
                DuxTextView duxTextView = this.j;
                if (duxTextView != null) {
                    ViewExtensionsKt.LJIIIIZZ(duxTextView);
                }
                C2Feed c2FeedUV = uV();
                if (c2FeedUV != null && (dmtStatusViewLJIIJJI2 = c2FeedUV.LJIIJJI()) != null) {
                    dmtStatusViewLJIIJJI2.showError3();
                }
            } else {
                WatchLaterDataFlow watchLaterDataFlow2 = getShareVM().a;
                if (watchLaterDataFlow2 != null && (listBl12 = watchLaterDataFlow2.bl1()) != null && !listBl12.isEmpty()) {
                    DuxTextView duxTextView2 = this.j;
                    if (duxTextView2 != null) {
                        ViewExtensionsKt.LJIIIIZZ(duxTextView2);
                    }
                } else {
                    WatchLaterDataFlow watchLaterDataFlow3 = getShareVM().a;
                    if (watchLaterDataFlow3 != null && (listBl1 = watchLaterDataFlow3.bl1()) != null && listBl1.isEmpty() && ((value = wV().s.getValue()) == null || value.intValue() <= 0)) {
                        DuxTextView duxTextView3 = this.j;
                        if (duxTextView3 != null) {
                            ViewExtensionsKt.makeGone(duxTextView3);
                        }
                        C2Feed c2FeedUV2 = uV();
                        if (c2FeedUV2 != null && (dmtStatusViewLJIIJJI = c2FeedUV2.LJIIJJI()) != null) {
                            dmtStatusViewLJIIJJI.showEmpty();
                        }
                    }
                }
            }
            if (!AccountProxyService.userService().isLogin()) {
                C565630M0g c565630M0g = AbstractC21647719h2.w;
                FragmentActivity fragmentActivityRequireActivity = requireActivity();
                Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
                c565630M0g.getClass();
                C565630M0g.LIZ(fragmentActivityRequireActivity).Ol1("WatchLaterListFragmentDelegateJX#setUserHintVisible", true);
            }
        } else if (this.k) {
            View view6 = this.f;
            if (view6 != null) {
                view6.setClickable(false);
                view6.setVisibility(8);
                view6.setAlpha(0.0f);
                AbstractC21647719h2 abstractC21647719h23 = this.h;
                if (abstractC21647719h23 != null && (mutableLiveData = abstractC21647719h23.i) != null) {
                    mutableLiveData.setValue(Boolean.FALSE);
                }
            }
            mobStayTime();
            C851160XKl c851160XKl2 = this.o;
            if (c851160XKl2 != null) {
                Iterator it2 = ((ArrayList) c851160XKl2.b).iterator();
                while (it2.hasNext()) {
                    ((InterfaceC565180LzN) it2.next()).onClose();
                }
            }
            if (!AccountProxyService.userService().isLogin()) {
                C565630M0g c565630M0g2 = AbstractC21647719h2.w;
                FragmentActivity fragmentActivityRequireActivity2 = requireActivity();
                Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity2, "requireActivity(...)");
                c565630M0g2.getClass();
                C565630M0g.LIZ(fragmentActivityRequireActivity2).Ol1("WatchLaterListFragmentDelegateJX#setUserHintLastVisible", false);
            }
        }
        this.k = z;
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        ScrollableViewPager viewPager;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        C788130Up6 c788130Up6 = C788130Up6.LIZ;
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        c788130Up6.getClass();
        IScrollSwitchAbility iScrollSwitchAbility = (IScrollSwitchAbility) C788130Up6.LJFF(IScrollSwitchAbility.class, fragmentActivityRequireActivity);
        if (iScrollSwitchAbility != null && (viewPager = iScrollSwitchAbility.getViewPager()) != null) {
            viewPager.LIZJ(this);
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
    public final void onPageScrolled(int i, float f, int i2) {
        if (i == 0) {
            View view = this.f;
            if (view != null) {
                view.setVisibility(0);
            }
            View view2 = this.f;
            if (view2 != null) {
                view2.setAlpha(1.0f - f);
                return;
            }
            return;
        }
        View view3 = this.f;
        if (view3 == null) {
            return;
        }
        view3.setVisibility(8);
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d12cd, viewGroup, false);
        DuxTextView duxTextView = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._4_n_res_0x7f0acaec);
        this.j = duxTextView;
        if (duxTextView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.watchlater.fragment.WatchLaterListFragmentDelegateJX.onCreateView.1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, AnonymousClass1.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(AnonymousClass1 anonymousClass1, View view) {
                    String simpleName;
                    anonymousClass1.getClass();
                    Context contextRequireContext = WatchLaterListFragmentDelegateJX.this.requireContext();
                    Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                    DuxAlertDialogBuilder duxAlertDialogBuilder = new DuxAlertDialogBuilder(contextRequireContext);
                    duxAlertDialogBuilder.message("确认将全部视频从“稍后再看”移除？");
                    duxAlertDialogBuilder.negativeButton("取消", AFLambdaS415S0000000_2.get$arr$(50));
                    duxAlertDialogBuilder.positiveButton("确认", new ALambdaS939S0100000_2(WatchLaterListFragmentDelegateJX.this, 86));
                    duxAlertDialogBuilder.show();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(anonymousClass1.toString());
                            sb.append(',');
                            if (view == null) {
                                simpleName = null;
                            } else {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.wat1.fra.WatchLaterListFragmentDelegateJX$onCreateView$1", "com_ss_android_ugc_aweme_watchlater_fragment_WatchLaterListFragmentDelegateJX$onCreateView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        ((C1499105n8) this.d.getValue()).g.observe(this, new C1457005gL(new ALambdaS897S0100000_13(this, 672)));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._1fi_res_0x7f0ab29e);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new LinearLayout.LayoutParams(-1, UIUtils.getStatusBarHeight(getContext())));
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
