package com.bytedance.novel.open_novel_impl.feed;

import X.AbstractC21647719h2;
import X.C0M1D;
import X.C0XNL;
import X.C1018000cUN;
import X.C1B2O;
import X.C1E7Q;
import X.C20222813xn;
import X.C565630M0g;
import X.InterfaceC202384140t;
import X.InterfaceC202449143g;
import X.InterfaceC2209471BSs;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Observer;
import androidx.viewpager2.widget.ViewPager2;
import bolts.Continuation;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.theme.ThemeHelperKt;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.dmt.ui.widget.ButtonStyle;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.novel.open_novel_api.feed.INovelHomepageFragment;
import com.bytedance.novel.open_novel_impl.feed.BaseBulletFragment;
import com.bytedance.novel.open_novel_impl.feed.xtab.XTabFragment;
import com.bytedance.novel.open_novel_impl.feed.xtab.adapter.XTabFragmentAdapter;
import com.bytedance.novel.open_novel_impl.feed.xtab.data.XTabConfig;
import com.bytedance.novel.open_novel_impl.feed.xtab.tab.TabItemView;
import com.bytedance.novel.open_novel_impl.report.NovelTabReport;
import com.bytedance.novel.open_novel_impl.setting.NovelHomepageConfigSettings;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.IMFPageAbility;
import com.ss.android.ugc.aweme.base.opensourcemodified.android.support.v4.widget.SwipeRefreshLayout;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.feed.widget.FeedSwipeRefreshLayout;
import com.ss.android.ugc.aweme.goldbooster.GoldBoosterDowngradeImpl;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.subjects.BehaviorSubject;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.AFLambdaS347S0000000_49;
import kotlin.jvm.internal.ALambdaS933S0100000_49;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public abstract class BaseTabFragment extends C1B2O implements InterfaceC202384140t, INovelHomepageFragment {
    public static final Companion w = new Companion(0);
    public static final Lazy<String> x = LazyKt__LazyJVMKt.lazy(AFLambdaS347S0000000_49.get$arr$(58));

    /* renamed from: m, reason: collision with root package name */
    public View f8080m;
    public DmtStatusView o;
    public FeedSwipeRefreshLayout p;
    public C1018000cUN q;
    public Disposable s;
    public View u;
    public final String l = "homepage_novel_lite";
    public final Lazy n = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(124));
    public final int r = ScreenUtils.getStatusBarHeight();

    /* renamed from: t, reason: collision with root package name */
    public int f8081t = -1;
    public final int v = AppContextManager.INSTANCE.getApplicationContext().getResources().getDimensionPixelSize(R.dimen.__res_0x7f070748);

    public abstract void EV();

    public abstract void FV();

    public static final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        public Companion() {
        }
    }

    public final boolean BV() {
        if (this.f8081t == C1E7Q.LIZIZ.LIZLLL(this.l)) {
            return true;
        }
        return false;
    }

    public final void CV() {
        Task.delay(500L).continueWithTask(new Continuation() { // from class: com.bytedance.novel.open_novel_impl.feed.BaseTabFragment$onRefreshComplete$1
            @Override // bolts.Continuation
            public final Object then(Task task) {
                C1018000cUN c1018000cUN;
                EventBusWrapper.post(new C20222813xn());
                FeedSwipeRefreshLayout feedSwipeRefreshLayout = this.a.p;
                if (feedSwipeRefreshLayout != null) {
                    feedSwipeRefreshLayout.setRefreshing(false);
                }
                C1018000cUN c1018000cUN2 = this.a.q;
                if (c1018000cUN2 != null && c1018000cUN2.isRefreshing() && (c1018000cUN = this.a.q) != null) {
                    c1018000cUN.setRefreshing(false);
                }
                return task;
            }
        }, Task.UI_THREAD_EXECUTOR);
    }

    @Override // X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        Disposable disposable = this.s;
        if (disposable != null && !disposable.isDisposed()) {
            disposable.dispose();
        }
        this.s = null;
    }

    public void initView() {
        FragmentActivity fragmentActivity;
        FeedSwipeRefreshLayout feedSwipeRefreshLayout = this.p;
        if (feedSwipeRefreshLayout != null) {
            feedSwipeRefreshLayout.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() { // from class: com.bytedance.novel.open_novel_impl.feed.BaseTabFragment.initView.1
                @Override // com.ss.android.ugc.aweme.base.opensourcemodified.android.support.v4.widget.SwipeRefreshLayout.OnRefreshListener
                public final void onRefresh() {
                    NovelBulletFragment novelBulletFragmentLLLLIL;
                    XTabFragment xTabFragment = (XTabFragment) BaseTabFragment.this;
                    ViewPager2 viewPager2 = xTabFragment.A;
                    if (viewPager2 != null) {
                        int currentItem = viewPager2.getCurrentItem();
                        XTabFragmentAdapter xTabFragmentAdapter = xTabFragment.D;
                        if (xTabFragmentAdapter != null && (novelBulletFragmentLLLLIL = xTabFragmentAdapter.LLLLIL(currentItem)) != null) {
                            BaseBulletFragment.Companion companion = BaseBulletFragment.k;
                            novelBulletFragmentLLLLIL.vV("h5_auto_refresh", null);
                        }
                    }
                    xTabFragment.CV();
                }
            });
        }
        FeedSwipeRefreshLayout feedSwipeRefreshLayout2 = this.p;
        if (feedSwipeRefreshLayout2 != null) {
            this.q = new C1018000cUN(feedSwipeRefreshLayout2);
        }
        Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
        if ((currentActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) currentActivity) != null) {
            AbstractC21647719h2.w.getClass();
            C565630M0g.LIZ(fragmentActivity).Cl1(fragmentActivity, new Observer() { // from class: com.bytedance.novel.open_novel_impl.feed.BaseTabFragment$initTabChangeListeners$1
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    NovelBulletFragment novelBulletFragmentLLLLIL;
                    int iIntValue = ((Number) obj).intValue();
                    BaseTabFragment baseTabFragment = this.a;
                    int i = baseTabFragment.f8081t;
                    baseTabFragment.f8081t = iIntValue;
                    int iLIZLLL = C1E7Q.LIZIZ.LIZLLL(baseTabFragment.l);
                    BaseTabFragment.w.getClass();
                    String value = BaseTabFragment.x.getValue();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("curHomePageTabIndex = ");
                    sb.append(iIntValue);
                    sb.append(", lastHomePageTabIndex = ");
                    sb.append(iIntValue);
                    sb.append(", homePageMoneyLiteTabIndex = ");
                    sb.append(iLIZLLL);
                    ALog.d(value, StringBuilderCache.release(sb));
                    if (i == iLIZLLL && i != -1) {
                        this.a.EV();
                    }
                    if (iIntValue == iLIZLLL) {
                        this.a.FV();
                        XTabFragment xTabFragment = (XTabFragment) this.a;
                        XTabConfig xTabConfig = xTabFragment.G;
                        if (xTabConfig != null) {
                            int size = xTabConfig.LIZIZ().size();
                            for (int i2 = 0; i2 < size; i2++) {
                                XTabFragmentAdapter xTabFragmentAdapter = xTabFragment.D;
                                if (xTabFragmentAdapter != null && (novelBulletFragmentLLLLIL = xTabFragmentAdapter.LLLLIL(i2)) != null) {
                                    NovelTabReport novelTabReport = NovelTabReport.LIZ;
                                    Bundle arguments = novelBulletFragmentLLLLIL.getArguments();
                                    IMFPageAbility.LLZ.getClass();
                                    String enterFrom = IMFPageAbility.Companion.LIZIZ(i);
                                    novelTabReport.getClass();
                                    Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
                                    if (arguments != null) {
                                        arguments.putString("enter_from", enterFrom);
                                    }
                                }
                            }
                        }
                    }
                }
            });
            C0M1D.LIZ(fragmentActivity).x7(new InterfaceC2209471BSs() { // from class: com.bytedance.novel.open_novel_impl.feed.BaseTabFragment$initTabChangeListeners$2
                public final void LIZ(String str, String str2, boolean z, boolean z2) {
                    BaseTabFragment.w.getClass();
                    String value = BaseTabFragment.x.getValue();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("toFragmentTag = ");
                    sb.append(str);
                    sb.append(", lastFragmentTag = ");
                    sb.append(str2);
                    ALog.d(value, StringBuilderCache.release(sb));
                    if (Intrinsics.areEqual(str2, "HOME") && this.a.BV()) {
                        this.a.EV();
                    } else {
                        if (!Intrinsics.areEqual(str, "HOME") || !this.a.BV()) {
                            return;
                        }
                        this.a.FV();
                    }
                }

                @Override // X.InterfaceC2209471BSs
                public final void LJJLJLI(String str, String str2, boolean z, boolean z2, Bundle bundle) {
                    LIZ(str, str2, z, z2);
                }
            });
            final AbstractC21647719h2 abstractC21647719h2LIZ = C565630M0g.LIZ(fragmentActivity);
            abstractC21647719h2LIZ.ul1(fragmentActivity, new Observer() { // from class: com.bytedance.novel.open_novel_impl.feed.BaseTabFragment$initTabChangeListeners$3
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    int iIntValue = ((Number) obj).intValue();
                    String pagerNameByIndex = abstractC21647719h2LIZ.getPagerNameByIndex(iIntValue);
                    BaseTabFragment.w.getClass();
                    String value = BaseTabFragment.x.getValue();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("position = ");
                    sb.append(iIntValue);
                    sb.append(", pageName=");
                    sb.append(pagerNameByIndex);
                    ALog.d(value, StringBuilderCache.release(sb));
                    if (this.BV()) {
                        if (!Intrinsics.areEqual("page_feed", pagerNameByIndex)) {
                            this.EV();
                        } else {
                            this.FV();
                        }
                    }
                }
            });
            BehaviorSubject<Boolean> behaviorSubjectLuckyCatFragmentChange = GoldBoosterDowngradeImpl.LIZ().luckyCatFragmentChange();
            final ALambdaS933S0100000_49 aLambdaS933S0100000_49 = new ALambdaS933S0100000_49(this, 133);
            this.s = behaviorSubjectLuckyCatFragmentChange.subscribe(new Consumer(aLambdaS933S0100000_49) { // from class: com.bytedance.novel.open_novel_impl.feed.BaseTabFragment$sam$io_reactivex_functions_Consumer$0
                public final /* synthetic */ Function1 a;

                {
                    Intrinsics.checkNotNullParameter(aLambdaS933S0100000_49, "function");
                    this.a = aLambdaS933S0100000_49;
                }

                @Override // io.reactivex.functions.Consumer
                public final /* synthetic */ void accept(Object obj) {
                    this.a.invoke(obj);
                }
            });
        }
    }

    @Override // X.InterfaceC202384140t
    public final void Pf(InterfaceC202449143g interfaceC202449143g) {
        FeedSwipeRefreshLayout feedSwipeRefreshLayout = this.p;
        if (feedSwipeRefreshLayout != null) {
            feedSwipeRefreshLayout.setOnSwipeChangeListener(interfaceC202449143g);
        }
    }

    @Override // X.C1B2O
    public final boolean nf(boolean z) {
        BulletContainerView bulletContainerView;
        NovelBulletFragment novelBulletFragmentLLLLIL;
        if (z) {
            XTabFragment xTabFragment = (XTabFragment) this;
            ViewPager2 viewPager2 = xTabFragment.A;
            if (viewPager2 != null) {
                int currentItem = viewPager2.getCurrentItem();
                XTabFragmentAdapter xTabFragmentAdapter = xTabFragment.D;
                if (xTabFragmentAdapter != null && (novelBulletFragmentLLLLIL = xTabFragmentAdapter.LLLLIL(currentItem)) != null) {
                    BaseBulletFragment.Companion companion = BaseBulletFragment.k;
                    novelBulletFragmentLLLLIL.vV("h5_auto_refresh", null);
                }
            }
            xTabFragment.CV();
        } else {
            XTabFragment xTabFragment2 = (XTabFragment) this;
            ViewPager2 viewPager22 = xTabFragment2.A;
            if (viewPager22 != null) {
                int currentItem2 = viewPager22.getCurrentItem();
                XTabFragmentAdapter xTabFragmentAdapter2 = xTabFragment2.D;
                if (xTabFragmentAdapter2 != null) {
                    NovelBulletFragment novelBulletFragmentLLLLIL2 = xTabFragmentAdapter2.LLLLIL(currentItem2);
                    if (novelBulletFragmentLLLLIL2.getSchema().length() > 0 && (bulletContainerView = novelBulletFragmentLLLLIL2.c) != null) {
                        bulletContainerView.reLoadUri();
                    }
                }
            }
            xTabFragment2.CV();
        }
        FeedSwipeRefreshLayout feedSwipeRefreshLayout = this.p;
        if (feedSwipeRefreshLayout != null) {
            feedSwipeRefreshLayout.setRefreshing(true);
        }
        return false;
    }

    @Override // X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        Context context = getContext();
        if (context != null) {
            Drawable lightDrawable = ThemeHelperKt.getLightDrawable(context, R.drawable.__res_0x7f0840bf);
            DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(context);
            builder.placeHolderDrawable(lightDrawable);
            builder.title(R.string.__res_0x7f11b48d);
            builder.desc(R.string.__res_0x7f11b489);
            builder.needLimitedRefreshWhenFestival();
            builder.button(ButtonStyle.BORDER, R.string.__res_0x7f11b495, new View.OnClickListener() { // from class: com.bytedance.novel.open_novel_impl.feed.BaseTabFragment$initLoadingStatusView$1$errorStatus$1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    ViewEventTracker.onViewClick(view2);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view2);
                    } else {
                        OperateMonitor.onClick(view2, BaseTabFragment$initLoadingStatusView$1$errorStatus$1.class.getName());
                        LIZ(this, view2);
                    }
                }

                public static void LIZ(BaseTabFragment$initLoadingStatusView$1$errorStatus$1 baseTabFragment$initLoadingStatusView$1$errorStatus$1, View view2) {
                    String simpleName;
                    baseTabFragment$initLoadingStatusView$1$errorStatus$1.a.getClass();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(baseTabFragment$initLoadingStatusView$1$errorStatus$1.toString());
                            sb.append(',');
                            if (view2 == null) {
                                simpleName = null;
                            } else {
                                simpleName = view2.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.nov.ope17.f.BaseTabFragment$initLoadingStatusView$1$errorStatus$1", "com_bytedance_novel_open_novel_impl_feed_BaseTabFragment$initLoadingStatusView$1$errorStatus$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            DmtDefaultStatus dmtDefaultStatusBuild = builder.build();
            DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(context);
            builderCreateDefaultBuilder.setColorMode(0);
            builderCreateDefaultBuilder.setErrorViewStatus(dmtDefaultStatusBuild);
            builderCreateDefaultBuilder.setEmptyViewStatus(dmtDefaultStatusBuild);
            DmtStatusView dmtStatusView = this.o;
            if (dmtStatusView != null) {
                dmtStatusView.setBuilder(builderCreateDefaultBuilder);
            }
            int dimensionPixelSize = context.getResources().getDimensionPixelSize(R.dimen.__res_0x7f07070c);
            DmtStatusView dmtStatusView2 = this.o;
            if (dmtStatusView2 != null) {
                dmtStatusView2.setUseScreenHeight(dimensionPixelSize);
            }
            DmtStatusView dmtStatusView3 = this.o;
            if (dmtStatusView3 != null) {
                dmtStatusView3.setBackgroundColor(-1);
            }
            DmtStatusView dmtStatusView4 = this.o;
            if (dmtStatusView4 != null) {
                dmtStatusView4.setForceLightTheme(Boolean.TRUE);
            }
        }
        initView();
    }

    @Override // X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        FrameLayout frameLayout;
        XTabConfig xTabConfigLJ;
        ViewPager2 viewPager2;
        TabItemView tabItemView;
        LinearLayout linearLayout;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        XTabFragment xTabFragment = (XTabFragment) this;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(xTabFragment.getContext()), R.layout.__res_0x7f0d2782, viewGroup, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.widget.FrameLayout");
        xTabFragment.B = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        try {
            NovelHomepageConfigSettings.LIZ.getClass();
            xTabConfigLJ = NovelHomepageConfigSettings.LIZ().LJ();
            xTabFragment.G = xTabConfigLJ;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.nov.ope17.f.xt.xta8", "gcon2v", "java/lang/Throwable", ProfileManager.VERSION);
            XTabFragment.N.getClass();
            String value = XTabFragment.f8088O.getValue();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[getContentView] ");
            sb.append(th.getMessage());
            ALog.e(value, StringBuilderCache.release(sb));
        }
        if (xTabConfigLJ != null) {
            Intrinsics.checkNotNull(xTabConfigLJ);
            xTabFragment.D = new XTabFragmentAdapter(xTabConfigLJ, xTabFragment);
            FrameLayout frameLayout2 = xTabFragment.B;
            if (frameLayout2 != null) {
                viewPager2 = (ViewPager2) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout2, R.id._5es_res_0x7f0acbba);
            } else {
                viewPager2 = null;
            }
            xTabFragment.A = viewPager2;
            FrameLayout frameLayout3 = xTabFragment.B;
            if (frameLayout3 != null) {
                tabItemView = (TabItemView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout3, R.id._5et_res_0x7f0acbbb);
            } else {
                tabItemView = null;
            }
            xTabFragment.z = tabItemView;
            FrameLayout frameLayout4 = xTabFragment.B;
            if (frameLayout4 != null) {
                linearLayout = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout4, R.id._5eq_res_0x7f0acbb8);
            } else {
                linearLayout = null;
            }
            xTabFragment.C = linearLayout;
            frameLayout = xTabFragment.B;
        } else {
            frameLayout = null;
        }
        this.u = frameLayout;
        if (frameLayout == null) {
            return null;
        }
        Intrinsics.checkNotNull(frameLayout);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id._4q0_res_0x7f0ac754);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.o = (DmtStatusView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View rootView = this.u;
        Intrinsics.checkNotNull(rootView);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.s73);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.p = (FeedSwipeRefreshLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View view = this.u;
        Intrinsics.checkNotNull(view);
        return view;
    }
}
