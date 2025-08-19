package com.bytedance.novel.open_novel_impl.feed;

import X.AbstractC21647719h2;
import X.C0M1D;
import X.C0XNL;
import X.C1013620cNJ;
import X.C1018000cUN;
import X.C14HE;
import X.C1B2O;
import X.C1BUW;
import X.C1E7Q;
import X.C20222813xn;
import X.C565630M0g;
import X.C920003bv;
import X.InterfaceC202384140t;
import X.InterfaceC202449143g;
import X.InterfaceC2209471BSs;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.activity.ComponentActivity;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import bolts.Continuation;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.aweme.novel.api.container.INovelContainerService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.theme.ThemeHelperKt;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.kit.bridge.IEvent;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.ButtonStyle;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.novelapi.NovelPluginUtil;
import com.bytedance.ies.ugc.aweme.novelapi.container.NovelContainerService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.novel.open_novel_api.feed.INovelHomepageFragment;
import com.bytedance.novel.open_novel_api.feed.INovelTab;
import com.bytedance.novel.open_novel_impl.report.NovelTabReport;
import com.bytedance.novel.open_novel_impl.report.NovelXTabReporter;
import com.bytedance.novel.open_novel_impl.service.NovelHomepageServiceDefault;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.common.applog.NetUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.ability.IMFPageAbility;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.base.opensourcemodified.android.support.v4.widget.SwipeRefreshLayout;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.feed.widget.FeedSwipeRefreshLayout;
import com.ss.android.ugc.aweme.goldbooster.GoldBoosterDowngradeImpl;
import com.ss.android.ugc.aweme.homepage.land.router.HomePageRouteServiceImpl;
import com.ss.android.ugc.aweme.homepage.land.router.IHomePageRouteService;
import com.ss.android.ugc.aweme.homepage.land.router.IRouteListener;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.subjects.BehaviorSubject;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.Locale;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS100S0100100_49;
import kotlin.jvm.internal.ALambdaS10S0110100_49;
import kotlin.jvm.internal.ALambdaS933S0100000_49;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes46.dex */
public class NovelTabFragment extends C1B2O implements IRouteListener, InterfaceC202384140t, INovelHomepageFragment, INovelTab {
    public FrameLayout A;
    public int C;
    public long D;
    public long F;
    public Disposable G;
    public boolean H;
    public final NovelTabFragment$lifeCycle$1 I;

    /* renamed from: J, reason: collision with root package name */
    public int f8083J;
    public BulletContainerView l;

    /* renamed from: m, reason: collision with root package name */
    public View f8084m;
    public int n;
    public long o;
    public DmtStatusView r;
    public FeedSwipeRefreshLayout s;

    /* renamed from: t, reason: collision with root package name */
    public C1018000cUN f8085t;
    public FrameLayout u;
    public Disposable y;
    public NovelTabLifecycleRegistry z;
    public String p = "webview";
    public volatile VisibleState q = VisibleState.NOT_INITED;
    public String v = "";
    public int w = -1;
    public final int x = ScreenUtils.getStatusBarHeight();
    public final int B = AppContextManager.INSTANCE.getApplicationContext().getResources().getDimensionPixelSize(R.dimen.__res_0x7f070748);
    public boolean E = true;

    static {
        new Companion(0);
    }

    @Override // X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/novel/open_novel_impl/feed/NovelTabFragment";
    }

    @Override // X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "NovelTabFragment";
    }

    @Override // com.ss.android.ugc.aweme.homepage.land.router.IRouteListener
    public final void onFailed(String tabId, String url, IRouteListener.FailType type) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(type, "type");
    }

    public static final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        public Companion() {
        }
    }

    @Override // com.bytedance.novel.open_novel_api.container.INovelContainer
    public final ComponentActivity getContainerActivity() {
        return getActivity();
    }

    @Override // com.bytedance.novel.open_novel_api.feed.INovelTab
    public final LifecycleOwner getLifecycleOwner() {
        return getActivity();
    }

    @Override // com.bytedance.novel.open_novel_api.feed.INovelTab
    public final FrameLayout getRootView() {
        FrameLayout frameLayout = this.u;
        Intrinsics.checkNotNull(frameLayout);
        return frameLayout;
    }

    @Override // com.bytedance.novel.open_novel_api.feed.INovelTab
    public final Lifecycle getLifeCycle() {
        if (this.z == null && getActivity() != null) {
            FragmentActivity activity = getActivity();
            Intrinsics.checkNotNull(activity);
            this.z = new NovelTabLifecycleRegistry(activity);
        }
        return this.z;
    }

    public final void BV() {
        if (this.z == null && getActivity() != null) {
            FragmentActivity activity = getActivity();
            Intrinsics.checkNotNull(activity);
            this.z = new NovelTabLifecycleRegistry(activity);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[audioTabInvalid] ");
        sb.append(this.z);
        ALog.i("NovelTabFragment", StringBuilderCache.release(sb));
        NovelTabLifecycleRegistry novelTabLifecycleRegistry = this.z;
        if (novelTabLifecycleRegistry != null) {
            novelTabLifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_PAUSE);
        }
        GV("from_tab_change_tab");
    }

    public final void CV() {
        if (this.z == null && getActivity() != null) {
            FragmentActivity activity = getActivity();
            Intrinsics.checkNotNull(activity);
            this.z = new NovelTabLifecycleRegistry(activity);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[audioTabValid] ");
        sb.append(this.z);
        ALog.i("NovelTabFragment", StringBuilderCache.release(sb));
        NovelTabLifecycleRegistry novelTabLifecycleRegistry = this.z;
        if (novelTabLifecycleRegistry != null) {
            novelTabLifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_RESUME);
        }
    }

    public final boolean EV() {
        String strCurrentSelectTab;
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        String strCurrentShowTab = null;
        if (topTabAbility != null) {
            strCurrentSelectTab = topTabAbility.currentSelectTab(false);
            strCurrentShowTab = topTabAbility.currentShowTab();
        } else {
            strCurrentSelectTab = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[isOnHomePageNovelLiteTab] current show ");
        sb.append(strCurrentSelectTab);
        sb.append(", current select ");
        sb.append(strCurrentShowTab);
        ALog.d("NovelTabFragment", StringBuilderCache.release(sb));
        return Intrinsics.areEqual("homepage_novel_lite", strCurrentSelectTab);
    }

    public final void handlePageResume() {
        ALog.i("NovelTabFragment", "handlePageResume");
        if (this.q == VisibleState.NOT_INITED || this.q == VisibleState.INVISIBLE) {
            this.q = VisibleState.VISIBLE;
            HV("viewAppeared", new JSONObject());
            this.D = SystemClock.elapsedRealtime();
        }
    }

    @Override // X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        Disposable disposable;
        super.onDestroy();
        ALog.i("NovelTabFragment", "onDestroy");
        NovelTabLifecycleRegistry novelTabLifecycleRegistry = this.z;
        if (novelTabLifecycleRegistry != null) {
            novelTabLifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_DESTROY);
        }
        IHomePageRouteService iHomePageRouteServiceLJIIIIZZ = HomePageRouteServiceImpl.LJIIIIZZ();
        if (iHomePageRouteServiceLJIIIIZZ != null) {
            iHomePageRouteServiceLJIIIIZZ.removeRouteListener(this);
        }
        Disposable disposable2 = this.y;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.y) != null) {
            disposable.dispose();
        }
        Disposable disposable3 = this.G;
        if (disposable3 != null && !disposable3.isDisposed()) {
            disposable3.dispose();
        }
    }

    @Override // X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        ALog.i("NovelTabFragment", "fragment onPause");
        if (EV() && !GoldBoosterDowngradeImpl.LIZ().isTaskTabPageVisible()) {
            handlePageStop();
        }
        GV("from_activity_tab");
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [com.bytedance.novel.open_novel_impl.feed.NovelTabFragment$lifeCycle$1] */
    public NovelTabFragment() {
        this.n = true ^ NovelHomepageServiceDefault.LIZ().isDarkMode() ? -1 : 0;
        this.I = new IBulletLifeCycle.Base() { // from class: com.bytedance.novel.open_novel_impl.feed.NovelTabFragment$lifeCycle$1
            public long a;

            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onLoadStart(Uri uri, IBulletContainer iBulletContainer) throws JSONException {
                boolean z;
                Intrinsics.checkNotNullParameter(uri, "uri");
                this.a = SystemClock.elapsedRealtime();
                this.b.F = SystemClock.elapsedRealtime();
                NovelTabReport novelTabReport = NovelTabReport.LIZ;
                NovelTabFragment novelTabFragment = this.b;
                String str = novelTabFragment.v;
                int i = novelTabFragment.C;
                if (i > 0) {
                    z = true;
                } else {
                    z = false;
                }
                novelTabReport.getClass();
                NovelTabReport.LJ(z, "start", "", str, "novelTab", 0L, false, i);
            }

            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onLoadFail(Uri uri, Throwable e) throws JSONException {
                boolean z;
                Intrinsics.checkNotNullParameter(uri, "uri");
                Intrinsics.checkNotNullParameter(e, "e");
                NovelTabFragment novelTabFragment = this.b;
                String message = e.getMessage();
                DmtStatusView dmtStatusView = novelTabFragment.r;
                if (dmtStatusView != null) {
                    dmtStatusView.showError();
                }
                NovelTabReport novelTabReport = NovelTabReport.LIZ;
                novelTabReport.getClass();
                NovelTabReport.LIZLLL(message);
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                long j = jElapsedRealtime - this.a;
                String message2 = e.getMessage();
                NovelTabFragment novelTabFragment2 = this.b;
                String str = novelTabFragment2.v;
                int i = novelTabFragment2.C;
                if (i > 0) {
                    z = true;
                } else {
                    z = false;
                }
                novelTabReport.getClass();
                NovelTabReport.LJ(z, "fail", message2, str, "novelTab", j, false, i);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onLoadFail start:");
                sb.append(this.a);
                sb.append(",end:");
                sb.append(jElapsedRealtime);
                sb.append(",cost:");
                sb.append(j);
                ALog.i("NovelTabFragment", StringBuilderCache.release(sb));
            }

            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onLoadUriSuccess(Uri uri, IKitViewService iKitViewService) throws JSONException {
                boolean z;
                Intrinsics.checkNotNullParameter(uri, "uri");
                DmtStatusView dmtStatusView = this.b.r;
                if (dmtStatusView != null) {
                    dmtStatusView.reset();
                }
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                long j = jElapsedRealtime - this.a;
                NovelTabReport novelTabReport = NovelTabReport.LIZ;
                NovelTabFragment novelTabFragment = this.b;
                String str = novelTabFragment.v;
                int i = novelTabFragment.C;
                if (i > 0) {
                    z = true;
                } else {
                    z = false;
                }
                novelTabReport.getClass();
                NovelTabReport.LJ(z, "success", "", str, "novelTab", j, false, i);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("loadUriSuccess start:");
                sb.append(this.a);
                sb.append(",end:");
                sb.append(jElapsedRealtime);
                sb.append(",cost:");
                sb.append(j);
                ALog.i("NovelTabFragment", StringBuilderCache.release(sb));
                C1BUW.LIZIZ.LIZLLL(C1E7Q.LIZIZ.LJ("homepage_novel_lite").LIZLLL);
            }
        };
    }

    public final void handlePageStop() {
        boolean z;
        ALog.i("NovelTabFragment", "handlePageStop");
        if (this.q == VisibleState.NOT_INITED || this.q == VisibleState.VISIBLE) {
            this.q = VisibleState.INVISIBLE;
            HV("viewDisappeared", new JSONObject());
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            NovelTabReport novelTabReport = NovelTabReport.LIZ;
            if (jElapsedRealtime - this.D <= NovelHomepageServiceDefault.LIZ().getPageOutTimeThreshold()) {
                z = true;
            } else {
                z = false;
            }
            novelTabReport.getClass();
            NovelTabReport.LIZIZ("novelTab", z);
            Bundle arguments = getArguments();
            if (arguments != null) {
                arguments.putBoolean("is_always_on_current_page", false);
            }
            this.E = false;
        }
    }

    @Override // X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fragment onResume ");
        sb.append(EV());
        sb.append(" && ");
        sb.append(!GoldBoosterDowngradeImpl.LIZ().isTaskTabPageVisible());
        ALog.i("NovelTabFragment", StringBuilderCache.release(sb));
        super.onResume();
        if (EV() && !GoldBoosterDowngradeImpl.LIZ().isTaskTabPageVisible()) {
            handlePageResume();
            NovelTabLifecycleRegistry novelTabLifecycleRegistry = this.z;
            if (novelTabLifecycleRegistry != null) {
                novelTabLifecycleRegistry.handleLifecycleEvent(Lifecycle.Event.ON_RESUME);
            }
        }
    }

    @Override // X.InterfaceC202384140t
    public final void Pf(InterfaceC202449143g interfaceC202449143g) {
        FeedSwipeRefreshLayout feedSwipeRefreshLayout = this.s;
        if (feedSwipeRefreshLayout != null) {
            feedSwipeRefreshLayout.setOnSwipeChangeListener(interfaceC202449143g);
        }
    }

    public final void GV(String str) {
        long j;
        this.f8083J++;
        long j2 = this.F;
        long jElapsedRealtime = -1;
        if (j2 == 0) {
            j = -2;
        } else {
            long j3 = this.o;
            if (j3 == 0) {
                j = -1;
            } else {
                j = j2 - j3;
            }
        }
        NovelXTabReporter novelXTabReporter = NovelXTabReporter.LIZ;
        if (this.o != 0) {
            jElapsedRealtime = SystemClock.elapsedRealtime() - this.o;
        }
        int i = this.f8083J;
        novelXTabReporter.getClass();
        NovelXTabReporter.LIZLLL(i, jElapsedRealtime, str, j);
    }

    public final void FV(boolean z) {
        DmtStatusView dmtStatusView = this.r;
        if (dmtStatusView != null) {
            dmtStatusView.reset();
        }
        if (getContext() != null) {
            Context context = getContext();
            Intrinsics.checkNotNull(context);
            if (!NetworkUtils.isNetworkAvailable(context)) {
                DmtStatusView dmtStatusView2 = this.r;
                if (dmtStatusView2 != null) {
                    dmtStatusView2.showError();
                }
                NovelTabReport.LIZ.getClass();
                NovelTabReport.LIZLLL("network is unavailable");
                return;
            }
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("load novel plugin start time:");
        sb.append(jElapsedRealtime);
        ALog.i("NovelTabFragment", StringBuilderCache.release(sb));
        ALambdaS10S0110100_49 aLambdaS10S0110100_49 = new ALambdaS10S0110100_49(jElapsedRealtime, this, z, 0);
        ALambdaS100S0100100_49 aLambdaS100S0100100_49 = new ALambdaS100S0100100_49(jElapsedRealtime, this, 0);
        DmtStatusView dmtStatusView3 = this.r;
        if (dmtStatusView3 != null) {
            dmtStatusView3.showLoading();
        }
        NovelTabReport novelTabReport = NovelTabReport.LIZ;
        boolean z2 = this.E;
        novelTabReport.getClass();
        NovelTabReport.LJII("novelTab", z2);
        NovelPluginUtil.LIZ(aLambdaS10S0110100_49, aLambdaS100S0100100_49, null, "top_tab", "", "");
    }

    @Override // X.C1B2O
    public final boolean nf(boolean z) {
        String str;
        if (!isViewValid()) {
            return false;
        }
        if (getContext() != null) {
            Context context = getContext();
            Intrinsics.checkNotNull(context);
            if (!NetworkUtils.isNetworkAvailable(context)) {
                DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), "网络错误").show();
                EventBusWrapper.post(new C20222813xn());
                C1018000cUN c1018000cUN = this.f8085t;
                if (c1018000cUN != null) {
                    c1018000cUN.setRefreshing(false);
                }
                return false;
            }
        }
        FeedSwipeRefreshLayout feedSwipeRefreshLayout = this.s;
        if (feedSwipeRefreshLayout != null) {
            feedSwipeRefreshLayout.setRefreshing(true);
        }
        if (Intrinsics.areEqual(this.p, "webview")) {
            str = "h5_auto_refresh";
        } else {
            str = "lynx_auto_refresh";
        }
        HV(str, new JSONObject());
        Task.delay(500L).continueWithTask(new Continuation() { // from class: com.bytedance.novel.open_novel_impl.feed.NovelTabFragment$stopLoadingView$1
            @Override // bolts.Continuation
            public final Object then(Task task) {
                C1018000cUN c1018000cUN2;
                EventBusWrapper.post(new C20222813xn());
                C1018000cUN c1018000cUN3 = this.a.f8085t;
                if (c1018000cUN3 != null && c1018000cUN3.isRefreshing() && (c1018000cUN2 = this.a.f8085t) != null) {
                    c1018000cUN2.setRefreshing(false);
                }
                return task;
            }
        }, Task.UI_THREAD_EXECUTOR);
        return false;
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        String string;
        String lowerCase;
        String str;
        String string2;
        Uri.Builder builderAppendQueryParameter;
        String string3;
        super.onCreate(bundle);
        NovelTabReport novelTabReport = NovelTabReport.LIZ;
        Bundle arguments = getArguments();
        novelTabReport.getClass();
        if (arguments != null) {
            arguments.putLong("start_time", SystemClock.elapsedRealtime());
        }
        NovelTabReport.LIZJ("novelTab", !EV());
        Bundle arguments2 = getArguments();
        String str2 = "";
        if (arguments2 == null || (string = arguments2.getString("novel_schema")) == null) {
            string = "";
        }
        try {
            Uri uri = Uri.parse(string);
            String queryParameter = uri.getQueryParameter("novel_page_type");
            if (queryParameter != null && (string3 = StringsKt__StringsKt.trim((CharSequence) queryParameter).toString()) != null) {
                Locale locale = Locale.getDefault();
                Intrinsics.checkNotNullExpressionValue(locale, "getDefault(...)");
                lowerCase = string3.toLowerCase(locale);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            } else {
                lowerCase = null;
            }
            String queryParameter2 = uri.getQueryParameter("top_bar_color");
            int i = 0;
            if (queryParameter2 != null && queryParameter2.length() > 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append('#');
                sb.append(queryParameter2);
                this.n = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(StringBuilderCache.release(sb));
            }
            String queryParameter3 = uri.getQueryParameter("url");
            if (queryParameter3 == null) {
                queryParameter3 = "";
            }
            String string4 = Uri.parse(NetUtil.addCommonParams(URLDecoder.decode(queryParameter3, "utf-8"), false)).buildUpon().appendQueryParameter("novel_page_container_id", "top_tab").build().toString();
            Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
            Set<String> queryParameterNames = uri.getQueryParameterNames();
            if (queryParameterNames != null) {
                ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(queryParameterNames, 10));
                for (Object obj : queryParameterNames) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    String str3 = (String) obj;
                    if (Intrinsics.areEqual(str3, "url")) {
                        builderAppendQueryParameter = builderClearQuery.appendQueryParameter(str3, string4);
                    } else {
                        builderAppendQueryParameter = builderClearQuery.appendQueryParameter(str3, uri.getQueryParameter(str3));
                    }
                    arrayList.add(builderAppendQueryParameter);
                    i = i2;
                }
            }
            Uri uriBuild = builderClearQuery.build();
            if (!Intrinsics.areEqual(lowerCase, "novel_lynxview") && !Intrinsics.areEqual(lowerCase, "novel_lynx")) {
                str = "webview";
            } else {
                str = "lynxview";
            }
            this.p = str;
            if (Intrinsics.areEqual(uriBuild.getHost(), "novel_business")) {
                String string5 = uriBuild.toString();
                Intrinsics.checkNotNullExpressionValue(string5, "toString(...)");
                string2 = StringsKt__StringsJVMKt.replace$default(string5, "novel_business", this.p, false, 4, (Object) null);
            } else {
                string2 = uriBuild.toString();
                Intrinsics.checkNotNull(string2);
            }
            str2 = string2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.nov.ope17.f.nov7", "insc", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("init schema error:");
                sb2.append(thM1869exceptionOrNullimpl.getMessage());
                ALog.e("NovelTabFragment", StringBuilderCache.release(sb2));
            }
        }
        this.v = str2;
        NovelTabReport.LIZ.getClass();
        NovelTabReport.LJIIIZ("tab_novel");
        ALog.i("NovelTabFragment", "fragment onCreate");
        XTabUtil.LIZ.getClass();
        if (XTabUtil.LIZJ()) {
            XTabUtil.LIZLLL();
        }
    }

    @Override // com.ss.android.ugc.aweme.homepage.land.router.IRouteListener
    public final void onSuccess(String tabId, IRouteListener.SuccessType type) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(type, "type");
        XTabUtil.LIZ.getClass();
        if (Intrinsics.areEqual(tabId, "homepage_novel_lite")) {
            handlePageResume();
        } else {
            handlePageStop();
        }
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [com.bytedance.novel.open_novel_impl.feed.NovelTabFragment$sendEvent$event$1] */
    private final void HV(final String str, final JSONObject jSONObject) {
        final ?? r2 = new IEvent() { // from class: com.bytedance.novel.open_novel_impl.feed.NovelTabFragment$sendEvent$event$1
            @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
            public final String getName() {
                return str;
            }

            @Override // com.bytedance.ies.bullet.core.kit.bridge.IEvent
            public final Object getParams() {
                JSONObject jSONObject2 = jSONObject;
                if (jSONObject2 == null) {
                    return new JSONObject();
                }
                return jSONObject2;
            }
        };
        BulletContainerView bulletContainerView = this.l;
        if (bulletContainerView != null) {
            TimonTransmit.android_view_View_post(bulletContainerView, new Runnable() { // from class: com.bytedance.novel.open_novel_impl.feed.NovelTabFragment$sendEvent$1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    BulletContainerView bulletContainerView2 = this.a.l;
                    if (bulletContainerView2 != null) {
                        bulletContainerView2.onEvent(r2);
                    }
                }
            });
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[sendEvent] ");
        sb.append(str);
        sb.append(' ');
        sb.append(jSONObject);
        ALog.d("NovelTabFragment", StringBuilderCache.release(sb));
    }

    @Override // X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        FragmentActivity fragmentActivity;
        Drawable nightDrawable;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.A = (FrameLayout) view;
        this.o = SystemClock.elapsedRealtime();
        this.s = (FeedSwipeRefreshLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.s73);
        this.u = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.se9);
        this.r = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4q0_res_0x7f0ac754);
        FrameLayout frameLayout = this.u;
        if (frameLayout != null) {
            int paddingLeft = frameLayout.getPaddingLeft();
            int paddingTop = frameLayout.getPaddingTop();
            int paddingRight = frameLayout.getPaddingRight();
            int i = C14HE.LJIIL;
            C14HE c14he = C920003bv.LIZ;
            FragmentActivity activity = getActivity();
            c14he.getClass();
            frameLayout.setPadding(paddingLeft, paddingTop, paddingRight, C14HE.LJ(activity));
        }
        Context context = getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.content.Context");
        BulletContainerView bulletContainerView = new BulletContainerView(context, null, 0);
        this.l = bulletContainerView;
        bulletContainerView.bind("default_bid");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(bulletContainerView, new FrameLayout.LayoutParams(-1, -1));
        bulletContainerView.setPadding(bulletContainerView.getPaddingLeft(), bulletContainerView.getPaddingTop() + this.x + this.B, bulletContainerView.getPaddingRight(), bulletContainerView.getBottom());
        Context context2 = getContext();
        Intrinsics.checkNotNull(context2);
        View view2 = new View(context2);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, this.x + this.B);
        layoutParams.gravity = 48;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams);
        view2.setBackgroundColor(this.n);
        this.f8084m = view2;
        FeedSwipeRefreshLayout feedSwipeRefreshLayout = this.s;
        if (feedSwipeRefreshLayout != null) {
            this.f8085t = new C1018000cUN(feedSwipeRefreshLayout);
            feedSwipeRefreshLayout.setCanTouch(false);
        }
        FrameLayout frameLayout2 = this.u;
        if (frameLayout2 != null) {
            frameLayout2.addView(this.f8084m);
        }
        Context context3 = getContext();
        if (context3 != null) {
            if (!NovelHomepageServiceDefault.LIZ().isDarkMode()) {
                nightDrawable = ContextCompat.getDrawable(context3, R.drawable.__res_0x7f0840bf);
            } else {
                nightDrawable = ThemeHelperKt.getNightDrawable(context3, R.drawable.__res_0x7f0840bf);
            }
            int i2 = (!NovelHomepageServiceDefault.LIZ().isDarkMode() ? 1 : 0) ^ 1;
            DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(context3);
            builder.placeHolderDrawable(nightDrawable);
            builder.title(R.string.__res_0x7f11b48d);
            builder.desc(R.string.__res_0x7f11b489);
            builder.needLimitedRefreshWhenFestival();
            builder.button(ButtonStyle.BORDER, R.string.__res_0x7f11b495, new View.OnClickListener() { // from class: com.bytedance.novel.open_novel_impl.feed.NovelTabFragment$initLoadingStatusView$1$errorStatus$1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view3) throws JSONException {
                    ViewEventTracker.onViewClick(view3);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view3);
                    } else {
                        OperateMonitor.onClick(view3, NovelTabFragment$initLoadingStatusView$1$errorStatus$1.class.getName());
                        LIZ(this, view3);
                    }
                }

                public static void LIZ(NovelTabFragment$initLoadingStatusView$1$errorStatus$1 novelTabFragment$initLoadingStatusView$1$errorStatus$1, View view3) throws JSONException {
                    String simpleName;
                    novelTabFragment$initLoadingStatusView$1$errorStatus$1.a.FV(true);
                    NovelTabFragment novelTabFragment = novelTabFragment$initLoadingStatusView$1$errorStatus$1.a;
                    int i3 = novelTabFragment.C + 1;
                    novelTabFragment.C = i3;
                    NovelTabReport.LIZ.getClass();
                    NovelTabReport.LIZ(i3);
                    Bundle arguments = novelTabFragment$initLoadingStatusView$1$errorStatus$1.a.getArguments();
                    if (arguments != null) {
                        arguments.putBoolean("is_reload", true);
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(novelTabFragment$initLoadingStatusView$1$errorStatus$1.toString());
                            sb.append(',');
                            if (view3 == null) {
                                simpleName = null;
                            } else {
                                simpleName = view3.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.nov.ope17.f.NovelTabFragment$initLoadingStatusView$1$errorStatus$1", "com_bytedance_novel_open_novel_impl_feed_NovelTabFragment$initLoadingStatusView$1$errorStatus$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            DmtDefaultStatus dmtDefaultStatusBuild = builder.build();
            DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(context3);
            builderCreateDefaultBuilder.setColorMode(i2);
            builderCreateDefaultBuilder.setErrorViewStatus(dmtDefaultStatusBuild);
            builderCreateDefaultBuilder.setEmptyViewStatus(dmtDefaultStatusBuild);
            DmtStatusView dmtStatusView = this.r;
            if (dmtStatusView != null) {
                dmtStatusView.setBuilder(builderCreateDefaultBuilder);
            }
            int dimensionPixelSize = context3.getResources().getDimensionPixelSize(R.dimen.__res_0x7f07070c);
            DmtStatusView dmtStatusView2 = this.r;
            if (dmtStatusView2 != null) {
                dmtStatusView2.setUseScreenHeight(dimensionPixelSize);
            }
            if (!NovelHomepageServiceDefault.LIZ().isDarkMode()) {
                DmtStatusView dmtStatusView3 = this.r;
                if (dmtStatusView3 != null) {
                    dmtStatusView3.setBackgroundColor(-1);
                }
                DmtStatusView dmtStatusView4 = this.r;
                if (dmtStatusView4 != null) {
                    dmtStatusView4.setForceLightTheme(Boolean.TRUE);
                }
            } else {
                DmtStatusView dmtStatusView5 = this.r;
                if (dmtStatusView5 != null) {
                    dmtStatusView5.setBackgroundColor(0);
                }
                DmtStatusView dmtStatusView6 = this.r;
                if (dmtStatusView6 != null) {
                    dmtStatusView6.setForceDarkTheme(Boolean.TRUE);
                }
            }
        }
        FrameLayout frameLayout3 = this.u;
        if (frameLayout3 != null) {
            frameLayout3.addView(this.l);
        }
        FeedSwipeRefreshLayout feedSwipeRefreshLayout2 = this.s;
        if (feedSwipeRefreshLayout2 != null) {
            feedSwipeRefreshLayout2.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() { // from class: com.bytedance.novel.open_novel_impl.feed.NovelTabFragment$initListeners$1
                @Override // com.ss.android.ugc.aweme.base.opensourcemodified.android.support.v4.widget.SwipeRefreshLayout.OnRefreshListener
                public final void onRefresh() {
                    this.a.nf(false);
                }
            });
        }
        LifecycleOwner mainActivityLifecycleOwner = EzHomePage.INSTANCE.getMainActivityLifecycleOwner();
        if ((mainActivityLifecycleOwner instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) mainActivityLifecycleOwner) != null) {
            AbstractC21647719h2.w.getClass();
            C565630M0g.LIZ(fragmentActivity).Cl1(fragmentActivity, new Observer() { // from class: com.bytedance.novel.open_novel_impl.feed.NovelTabFragment$initTabChangeListeners$1
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    int iIntValue = ((Number) obj).intValue();
                    NovelTabFragment novelTabFragment = this.a;
                    int i3 = novelTabFragment.w;
                    novelTabFragment.w = iIntValue;
                    int iLIZLLL = C1E7Q.LIZIZ.LIZLLL("homepage_novel_lite");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("curHomePageTabIndex = ");
                    sb.append(iIntValue);
                    sb.append(", lastHomePageTabIndex = ");
                    sb.append(iIntValue);
                    sb.append(", homePageNovelTabIndex = ");
                    sb.append(iLIZLLL);
                    ALog.d("NovelTabFragment", StringBuilderCache.release(sb));
                    if (i3 == iLIZLLL && i3 != -1) {
                        this.a.handlePageStop();
                        this.a.BV();
                    }
                    if (iIntValue == iLIZLLL) {
                        this.a.handlePageResume();
                        this.a.CV();
                        NovelTabReport novelTabReport = NovelTabReport.LIZ;
                        Bundle arguments = this.a.getArguments();
                        IMFPageAbility.LLZ.getClass();
                        String enterFrom = IMFPageAbility.Companion.LIZIZ(i3);
                        novelTabReport.getClass();
                        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
                        if (arguments != null) {
                            arguments.putString("enter_from", enterFrom);
                        }
                    }
                }
            });
            C0M1D.LIZ(fragmentActivity).x7(new InterfaceC2209471BSs() { // from class: com.bytedance.novel.open_novel_impl.feed.NovelTabFragment$initTabChangeListeners$2
                public final void LIZ(String str, String str2, boolean z, boolean z2) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("toFragmentTag = ");
                    sb.append(str);
                    sb.append(", lastFragmentTag = ");
                    sb.append(str2);
                    ALog.d("NovelTabFragment", StringBuilderCache.release(sb));
                    if (Intrinsics.areEqual(str2, "HOME") && this.a.EV()) {
                        this.a.handlePageStop();
                        this.a.BV();
                    } else {
                        if (!Intrinsics.areEqual(str, "HOME") || !this.a.EV()) {
                            return;
                        }
                        this.a.handlePageResume();
                        this.a.CV();
                    }
                }

                @Override // X.InterfaceC2209471BSs
                public final void LJJLJLI(String str, String str2, boolean z, boolean z2, Bundle bundle2) {
                    LIZ(str, str2, z, z2);
                }
            });
            final AbstractC21647719h2 abstractC21647719h2LIZ = C565630M0g.LIZ(fragmentActivity);
            abstractC21647719h2LIZ.ul1(fragmentActivity, new Observer() { // from class: com.bytedance.novel.open_novel_impl.feed.NovelTabFragment$initTabChangeListeners$3
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    int iIntValue = ((Number) obj).intValue();
                    String pagerNameByIndex = abstractC21647719h2LIZ.getPagerNameByIndex(iIntValue);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("position = ");
                    sb.append(iIntValue);
                    sb.append(", pageName=");
                    sb.append(pagerNameByIndex);
                    ALog.d("NovelTabFragment", StringBuilderCache.release(sb));
                    if (this.EV()) {
                        if (!Intrinsics.areEqual("page_feed", pagerNameByIndex)) {
                            this.handlePageStop();
                            this.BV();
                        } else {
                            this.handlePageResume();
                            this.CV();
                        }
                    }
                }
            });
            BehaviorSubject<Boolean> behaviorSubjectLuckyCatFragmentChange = GoldBoosterDowngradeImpl.LIZ().luckyCatFragmentChange();
            final ALambdaS933S0100000_49 aLambdaS933S0100000_49 = new ALambdaS933S0100000_49(this, 134);
            this.y = behaviorSubjectLuckyCatFragmentChange.subscribe(new Consumer(aLambdaS933S0100000_49) { // from class: com.bytedance.novel.open_novel_impl.feed.NovelTabFragment$sam$io_reactivex_functions_Consumer$0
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
            IHomePageRouteService iHomePageRouteServiceLJIIIIZZ = HomePageRouteServiceImpl.LJIIIIZZ();
            if (iHomePageRouteServiceLJIIIIZZ != null) {
                iHomePageRouteServiceLJIIIIZZ.LJFF(getLifecycleOwner(), this);
            }
        } else {
            ALog.e("NovelTabFragment", "[initTabChangeListeners] activity null");
        }
        FV(false);
    }

    @Override // com.ss.android.ugc.aweme.homepage.land.router.IRouteListener
    public final void Lx(Bundle bundle, String str, String str2) {
        C1013620cNJ.LIZ(str, str2, bundle);
    }

    @Override // X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (getContext() == null) {
            super.onCreateView(inflater, viewGroup, bundle);
        }
        if (getActivity() == null) {
            super.onCreateView(inflater, viewGroup, bundle);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d1f85, viewGroup, false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "null cannot be cast to non-null type android.widget.FrameLayout");
        this.A = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        if (getContext() != null) {
            INovelContainerService iNovelContainerServiceLIZIZ = NovelContainerService.LIZIZ();
            Uri uri = Uri.parse(this.v);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
            Context context = getContext();
            Intrinsics.checkNotNull(context);
            iNovelContainerServiceLIZIZ.LIZ(uri, context, this);
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
