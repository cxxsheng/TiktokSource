package com.bytedance.novel.open_novel_impl.feed.base;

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
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.Observer;
import bolts.Continuation;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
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
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.novel.open_novel_api.feed.INovelHomepageFragment;
import com.bytedance.novel.open_novel_impl.feed.VisibleState;
import com.bytedance.novel.open_novel_impl.feed.XTabUtil;
import com.bytedance.novel.open_novel_impl.report.NovelTabReport;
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
import com.ss.android.ugc.aweme.lego.lazy.LazyFragmentPagerAdapter;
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
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS100S0100100_49;
import kotlin.jvm.internal.ALambdaS10S0110100_49;
import kotlin.jvm.internal.ALambdaS880S0100000_49;
import kotlin.jvm.internal.ALambdaS933S0100000_49;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes46.dex */
public abstract class NovelBaseTabFragment extends C1B2O implements IRouteListener, InterfaceC202384140t, INovelHomepageFragment, LazyFragmentPagerAdapter.Laziable {
    public final NovelBaseTabFragment$lifeCycle$1 A;
    public BulletContainerView l;
    public DmtStatusView o;
    public FeedSwipeRefreshLayout p;
    public C1018000cUN q;
    public FrameLayout r;
    public Disposable u;
    public FrameLayout v;
    public int w;
    public long x;
    public boolean y;
    public final Lazy z;

    /* renamed from: m, reason: collision with root package name */
    public String f8086m = "webview";
    public volatile VisibleState n = VisibleState.NOT_INITED;
    public String s = "";

    /* renamed from: t, reason: collision with root package name */
    public int f8087t = -1;

    static {
        new Companion(0);
    }

    public abstract String CV();

    public abstract String EV();

    public abstract boolean FV();

    @Override // X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/novel/open_novel_impl/feed/base/NovelBaseTabFragment";
    }

    @Override // X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "NovelBaseTabFragment";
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

    public final String BV() {
        return (String) this.z.getValue();
    }

    @Override // X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        ALog.i("NovelBaseTabFragment", "fragment onPause");
        if (GV() && !GoldBoosterDowngradeImpl.LIZ().isTaskTabPageVisible()) {
            handlePageStop();
        }
    }

    /* JADX WARN: Type inference failed for: r0v10, types: [com.bytedance.novel.open_novel_impl.feed.base.NovelBaseTabFragment$lifeCycle$1] */
    public NovelBaseTabFragment() throws Resources.NotFoundException {
        ScreenUtils.getStatusBarHeight();
        AppContextManager.INSTANCE.getApplicationContext().getResources().getDimensionPixelSize(R.dimen.__res_0x7f070748);
        this.y = true;
        this.z = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 100));
        this.A = new IBulletLifeCycle.Base() { // from class: com.bytedance.novel.open_novel_impl.feed.base.NovelBaseTabFragment$lifeCycle$1
            public long a;

            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onLoadStart(Uri uri, IBulletContainer iBulletContainer) throws JSONException {
                boolean z;
                Intrinsics.checkNotNullParameter(uri, "uri");
                this.a = SystemClock.elapsedRealtime();
                NovelBaseTabFragment novelBaseTabFragment = this.b;
                SystemClock.elapsedRealtime();
                novelBaseTabFragment.getClass();
                NovelTabReport novelTabReport = NovelTabReport.LIZ;
                NovelBaseTabFragment novelBaseTabFragment2 = this.b;
                String str = novelBaseTabFragment2.s;
                int i = novelBaseTabFragment2.w;
                if (i > 0) {
                    z = true;
                } else {
                    z = false;
                }
                String strBV = novelBaseTabFragment2.BV();
                novelTabReport.getClass();
                NovelTabReport.LJ(z, "start", "", str, strBV, 0L, false, i);
            }

            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onLoadFail(Uri uri, Throwable e) throws JSONException {
                boolean z;
                Intrinsics.checkNotNullParameter(uri, "uri");
                Intrinsics.checkNotNullParameter(e, "e");
                NovelBaseTabFragment novelBaseTabFragment = this.b;
                String message = e.getMessage();
                DmtStatusView dmtStatusView = novelBaseTabFragment.o;
                if (dmtStatusView != null) {
                    dmtStatusView.showError();
                }
                NovelTabReport novelTabReport = NovelTabReport.LIZ;
                novelTabReport.getClass();
                NovelTabReport.LIZLLL(message);
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                long j = jElapsedRealtime - this.a;
                String message2 = e.getMessage();
                NovelBaseTabFragment novelBaseTabFragment2 = this.b;
                String str = novelBaseTabFragment2.s;
                int i = novelBaseTabFragment2.w;
                if (i > 0) {
                    z = true;
                } else {
                    z = false;
                }
                String strBV = novelBaseTabFragment2.BV();
                novelTabReport.getClass();
                NovelTabReport.LJ(z, "fail", message2, str, strBV, j, false, i);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onLoadFail start:");
                sb.append(this.a);
                sb.append(",end:");
                sb.append(jElapsedRealtime);
                sb.append(",cost:");
                sb.append(j);
                ALog.i("NovelBaseTabFragment", StringBuilderCache.release(sb));
            }

            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
            public final void onLoadUriSuccess(Uri uri, IKitViewService iKitViewService) throws JSONException {
                boolean z;
                Intrinsics.checkNotNullParameter(uri, "uri");
                DmtStatusView dmtStatusView = this.b.o;
                if (dmtStatusView != null) {
                    dmtStatusView.reset();
                }
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                long j = jElapsedRealtime - this.a;
                NovelTabReport novelTabReport = NovelTabReport.LIZ;
                NovelBaseTabFragment novelBaseTabFragment = this.b;
                String str = novelBaseTabFragment.s;
                int i = novelBaseTabFragment.w;
                if (i > 0) {
                    z = true;
                } else {
                    z = false;
                }
                String strBV = novelBaseTabFragment.BV();
                novelTabReport.getClass();
                NovelTabReport.LJ(z, "success", "", str, strBV, j, false, i);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("loadUriSuccess start:");
                sb.append(this.a);
                sb.append(",end:");
                sb.append(jElapsedRealtime);
                sb.append(",cost:");
                sb.append(j);
                ALog.i("NovelBaseTabFragment", StringBuilderCache.release(sb));
                C1BUW.LIZIZ.LIZLLL(C1E7Q.LIZIZ.LJ(this.b.EV()).LIZLLL);
            }
        };
    }

    public final boolean GV() {
        String strCurrentShowTab;
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        String strCurrentSelectTab = null;
        if (topTabAbility != null) {
            strCurrentShowTab = topTabAbility.currentShowTab();
            strCurrentSelectTab = topTabAbility.currentSelectTab(false);
        } else {
            strCurrentShowTab = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[isOnHomePageNovelLiteTab] current show ");
        sb.append(strCurrentShowTab);
        sb.append(", current select ");
        sb.append(strCurrentSelectTab);
        ALog.d("NovelBaseTabFragment", StringBuilderCache.release(sb));
        return Intrinsics.areEqual(EV(), strCurrentSelectTab);
    }

    public final void handlePageResume() {
        ALog.i("NovelBaseTabFragment", "handlePageResume");
        if (this.n == VisibleState.NOT_INITED || this.n == VisibleState.INVISIBLE) {
            this.n = VisibleState.VISIBLE;
            IV("viewAppeared", new JSONObject());
            this.x = SystemClock.elapsedRealtime();
        }
    }

    @Override // X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        Disposable disposable;
        super.onDestroy();
        ALog.i("NovelBaseTabFragment", "onDestroy");
        IHomePageRouteService iHomePageRouteServiceLJIIIIZZ = HomePageRouteServiceImpl.LJIIIIZZ();
        if (iHomePageRouteServiceLJIIIIZZ != null) {
            iHomePageRouteServiceLJIIIIZZ.removeRouteListener(this);
        }
        Disposable disposable2 = this.u;
        if (disposable2 != null && !disposable2.isDisposed() && (disposable = this.u) != null) {
            disposable.dispose();
        }
    }

    public final void handlePageStop() {
        boolean z;
        ALog.i("NovelBaseTabFragment", "handlePageStop");
        if (this.n == VisibleState.NOT_INITED || this.n == VisibleState.VISIBLE) {
            this.n = VisibleState.INVISIBLE;
            IV("viewDisappeared", new JSONObject());
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            NovelTabReport novelTabReport = NovelTabReport.LIZ;
            if (jElapsedRealtime - this.x <= NovelHomepageServiceDefault.LIZ().getPageOutTimeThreshold()) {
                z = true;
            } else {
                z = false;
            }
            String strBV = BV();
            novelTabReport.getClass();
            NovelTabReport.LIZIZ(strBV, z);
            Bundle arguments = getArguments();
            if (arguments != null) {
                arguments.putBoolean("is_always_on_current_page", false);
            }
            this.y = false;
        }
    }

    @Override // X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fragment onResume ");
        sb.append(GV());
        sb.append(" && ");
        sb.append(!GoldBoosterDowngradeImpl.LIZ().isTaskTabPageVisible());
        ALog.i("NovelBaseTabFragment", StringBuilderCache.release(sb));
        super.onResume();
        if (GV() && !GoldBoosterDowngradeImpl.LIZ().isTaskTabPageVisible()) {
            handlePageResume();
        }
    }

    @Override // X.InterfaceC202384140t
    public final void Pf(InterfaceC202449143g interfaceC202449143g) {
        FeedSwipeRefreshLayout feedSwipeRefreshLayout = this.p;
        if (feedSwipeRefreshLayout != null) {
            feedSwipeRefreshLayout.setOnSwipeChangeListener(interfaceC202449143g);
        }
    }

    public final void HV(boolean z) {
        DmtStatusView dmtStatusView = this.o;
        if (dmtStatusView != null) {
            dmtStatusView.reset();
        }
        if (getContext() != null) {
            Context context = getContext();
            Intrinsics.checkNotNull(context);
            if (!NetworkUtils.isNetworkAvailable(context)) {
                DmtStatusView dmtStatusView2 = this.o;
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
        ALog.i("NovelBaseTabFragment", StringBuilderCache.release(sb));
        ALambdaS10S0110100_49 aLambdaS10S0110100_49 = new ALambdaS10S0110100_49(jElapsedRealtime, this, z, 1);
        ALambdaS100S0100100_49 aLambdaS100S0100100_49 = new ALambdaS100S0100100_49(jElapsedRealtime, this, 1);
        DmtStatusView dmtStatusView3 = this.o;
        if (dmtStatusView3 != null) {
            dmtStatusView3.showLoading();
        }
        NovelTabReport novelTabReport = NovelTabReport.LIZ;
        boolean z2 = this.y;
        String strBV = BV();
        novelTabReport.getClass();
        NovelTabReport.LJII(strBV, z2);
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
                C1018000cUN c1018000cUN = this.q;
                if (c1018000cUN != null) {
                    c1018000cUN.setRefreshing(false);
                }
                return false;
            }
        }
        FeedSwipeRefreshLayout feedSwipeRefreshLayout = this.p;
        if (feedSwipeRefreshLayout != null) {
            feedSwipeRefreshLayout.setRefreshing(true);
        }
        if (Intrinsics.areEqual(this.f8086m, "webview")) {
            str = "h5_auto_refresh";
        } else {
            str = "lynx_auto_refresh";
        }
        IV(str, new JSONObject());
        Task.delay(500L).continueWithTask(new Continuation() { // from class: com.bytedance.novel.open_novel_impl.feed.base.NovelBaseTabFragment$stopLoadingView$1
            @Override // bolts.Continuation
            public final Object then(Task task) {
                C1018000cUN c1018000cUN2;
                EventBusWrapper.post(new C20222813xn());
                C1018000cUN c1018000cUN3 = this.a.q;
                if (c1018000cUN3 != null && c1018000cUN3.isRefreshing() && (c1018000cUN2 = this.a.q) != null) {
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
        NovelTabReport.LIZJ(BV(), !GV());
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
            String queryParameter2 = uri.getQueryParameter("url");
            if (queryParameter2 == null) {
                queryParameter2 = "";
            }
            int i = 0;
            Uri.Builder uriBuilder = Uri.parse(NetUtil.addCommonParams(URLDecoder.decode(queryParameter2, "utf-8"), false)).buildUpon();
            Intrinsics.checkNotNull(uriBuilder);
            Intrinsics.checkNotNullParameter(uriBuilder, "uriBuilder");
            uriBuilder.appendQueryParameter("novel_page_container_id", EV());
            String string4 = uriBuilder.build().toString();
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
            this.f8086m = str;
            if (Intrinsics.areEqual(uriBuild.getHost(), "novel_business")) {
                String string5 = uriBuild.toString();
                Intrinsics.checkNotNullExpressionValue(string5, "toString(...)");
                string2 = StringsKt__StringsJVMKt.replace$default(string5, "novel_business", this.f8086m, false, 4, (Object) null);
            } else {
                string2 = uriBuild.toString();
                Intrinsics.checkNotNull(string2);
            }
            str2 = string2;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.nov.ope17.f.ba.nov5", "insc", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("init schema error:");
                sb.append(thM1869exceptionOrNullimpl.getMessage());
                ALog.e("NovelBaseTabFragment", StringBuilderCache.release(sb));
            }
        }
        this.s = str2;
        NovelTabReport.LIZ.getClass();
        NovelTabReport.LJIIIZ("tab_novel");
        ALog.i("NovelBaseTabFragment", "fragment onCreate");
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

    /* JADX WARN: Type inference failed for: r2v0, types: [com.bytedance.novel.open_novel_impl.feed.base.NovelBaseTabFragment$sendEvent$event$1] */
    public final void IV(final String str, final JSONObject jSONObject) {
        final ?? r2 = new IEvent() { // from class: com.bytedance.novel.open_novel_impl.feed.base.NovelBaseTabFragment$sendEvent$event$1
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
            TimonTransmit.android_view_View_post(bulletContainerView, new Runnable() { // from class: com.bytedance.novel.open_novel_impl.feed.base.NovelBaseTabFragment$sendEvent$1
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
        ALog.d("NovelBaseTabFragment", StringBuilderCache.release(sb));
    }

    @Override // X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        FragmentActivity fragmentActivity;
        Drawable nightDrawable;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.v = (FrameLayout) view;
        SystemClock.elapsedRealtime();
        this.p = (FeedSwipeRefreshLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.s73);
        this.r = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.se9);
        this.o = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4q0_res_0x7f0ac754);
        FrameLayout frameLayout = this.r;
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
        FeedSwipeRefreshLayout feedSwipeRefreshLayout = this.p;
        if (feedSwipeRefreshLayout != null) {
            this.q = new C1018000cUN(feedSwipeRefreshLayout);
            feedSwipeRefreshLayout.setCanTouch(false);
        }
        Context context2 = getContext();
        if (context2 != null) {
            if (FV()) {
                nightDrawable = ContextCompat.getDrawable(context2, R.drawable.__res_0x7f0840bf);
            } else {
                nightDrawable = ThemeHelperKt.getNightDrawable(context2, R.drawable.__res_0x7f0840bf);
            }
            int i2 = !FV() ? 1 : 0;
            DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(context2);
            builder.placeHolderDrawable(nightDrawable);
            builder.title(R.string.__res_0x7f11b48d);
            builder.desc(R.string.__res_0x7f11b489);
            builder.needLimitedRefreshWhenFestival();
            builder.button(ButtonStyle.BORDER, R.string.__res_0x7f11b495, new View.OnClickListener() { // from class: com.bytedance.novel.open_novel_impl.feed.base.NovelBaseTabFragment$initLoadingStatusView$1$errorStatus$1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) throws JSONException {
                    ViewEventTracker.onViewClick(view2);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view2);
                    } else {
                        OperateMonitor.onClick(view2, NovelBaseTabFragment$initLoadingStatusView$1$errorStatus$1.class.getName());
                        LIZ(this, view2);
                    }
                }

                public static void LIZ(NovelBaseTabFragment$initLoadingStatusView$1$errorStatus$1 novelBaseTabFragment$initLoadingStatusView$1$errorStatus$1, View view2) throws JSONException {
                    String simpleName;
                    novelBaseTabFragment$initLoadingStatusView$1$errorStatus$1.a.HV(true);
                    NovelBaseTabFragment novelBaseTabFragment = novelBaseTabFragment$initLoadingStatusView$1$errorStatus$1.a;
                    int i3 = novelBaseTabFragment.w + 1;
                    novelBaseTabFragment.w = i3;
                    NovelTabReport.LIZ.getClass();
                    NovelTabReport.LIZ(i3);
                    Bundle arguments = novelBaseTabFragment$initLoadingStatusView$1$errorStatus$1.a.getArguments();
                    if (arguments != null) {
                        arguments.putBoolean("is_reload", true);
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(novelBaseTabFragment$initLoadingStatusView$1$errorStatus$1.toString());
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
                        CatcherTrace.reportThrowable(e, "c.b.nov.ope17.f.ba.NovelBaseTabFragment$initLoadingStatusView$1$errorStatus$1", "com_bytedance_novel_open_novel_impl_feed_base_NovelBaseTabFragment$initLoadingStatusView$1$errorStatus$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
            DmtDefaultStatus dmtDefaultStatusBuild = builder.build();
            DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(context2);
            builderCreateDefaultBuilder.setColorMode(i2);
            builderCreateDefaultBuilder.setErrorViewStatus(dmtDefaultStatusBuild);
            builderCreateDefaultBuilder.setEmptyViewStatus(dmtDefaultStatusBuild);
            DmtStatusView dmtStatusView = this.o;
            if (dmtStatusView != null) {
                dmtStatusView.setBuilder(builderCreateDefaultBuilder);
            }
            int dimensionPixelSize = context2.getResources().getDimensionPixelSize(R.dimen.__res_0x7f07070c);
            DmtStatusView dmtStatusView2 = this.o;
            if (dmtStatusView2 != null) {
                dmtStatusView2.setUseScreenHeight(dimensionPixelSize);
            }
            if (FV()) {
                DmtStatusView dmtStatusView3 = this.o;
                if (dmtStatusView3 != null) {
                    dmtStatusView3.setBackgroundColor(-1);
                }
                DmtStatusView dmtStatusView4 = this.o;
                if (dmtStatusView4 != null) {
                    dmtStatusView4.setForceLightTheme(Boolean.TRUE);
                }
            } else {
                DmtStatusView dmtStatusView5 = this.o;
                if (dmtStatusView5 != null) {
                    dmtStatusView5.setBackgroundColor(0);
                }
                DmtStatusView dmtStatusView6 = this.o;
                if (dmtStatusView6 != null) {
                    dmtStatusView6.setForceDarkTheme(Boolean.TRUE);
                }
            }
        }
        FrameLayout frameLayout2 = this.r;
        if (frameLayout2 != null) {
            frameLayout2.addView(this.l);
        }
        FeedSwipeRefreshLayout feedSwipeRefreshLayout2 = this.p;
        if (feedSwipeRefreshLayout2 != null) {
            feedSwipeRefreshLayout2.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() { // from class: com.bytedance.novel.open_novel_impl.feed.base.NovelBaseTabFragment$initListeners$1
                @Override // com.ss.android.ugc.aweme.base.opensourcemodified.android.support.v4.widget.SwipeRefreshLayout.OnRefreshListener
                public final void onRefresh() {
                    this.a.nf(false);
                }
            });
        }
        LifecycleOwner mainActivityLifecycleOwner = EzHomePage.INSTANCE.getMainActivityLifecycleOwner();
        if ((mainActivityLifecycleOwner instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) mainActivityLifecycleOwner) != null) {
            AbstractC21647719h2.w.getClass();
            C565630M0g.LIZ(fragmentActivity).Cl1(fragmentActivity, new Observer() { // from class: com.bytedance.novel.open_novel_impl.feed.base.NovelBaseTabFragment$initTabChangeListeners$1
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    int iIntValue = ((Number) obj).intValue();
                    NovelBaseTabFragment novelBaseTabFragment = this.a;
                    int i3 = novelBaseTabFragment.f8087t;
                    novelBaseTabFragment.f8087t = iIntValue;
                    int iLIZLLL = C1E7Q.LIZIZ.LIZLLL(novelBaseTabFragment.EV());
                    if (i3 == iLIZLLL && i3 != -1) {
                        this.a.handlePageStop();
                    }
                    if (iIntValue == iLIZLLL) {
                        this.a.handlePageResume();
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
            C0M1D.LIZ(fragmentActivity).x7(new InterfaceC2209471BSs() { // from class: com.bytedance.novel.open_novel_impl.feed.base.NovelBaseTabFragment$initTabChangeListeners$2
                public final void LIZ(String str, String str2, boolean z, boolean z2) {
                    if (Intrinsics.areEqual(str2, "HOME") && this.a.GV()) {
                        this.a.handlePageStop();
                    } else {
                        if (!Intrinsics.areEqual(str, "HOME") || !this.a.GV()) {
                            return;
                        }
                        this.a.handlePageResume();
                    }
                }

                @Override // X.InterfaceC2209471BSs
                public final void LJJLJLI(String str, String str2, boolean z, boolean z2, Bundle bundle2) {
                    LIZ(str, str2, z, z2);
                }
            });
            final AbstractC21647719h2 abstractC21647719h2LIZ = C565630M0g.LIZ(fragmentActivity);
            abstractC21647719h2LIZ.ul1(fragmentActivity, new Observer() { // from class: com.bytedance.novel.open_novel_impl.feed.base.NovelBaseTabFragment$initTabChangeListeners$3
                @Override // androidx.lifecycle.Observer
                public final void onChanged(Object obj) {
                    int iIntValue = ((Number) obj).intValue();
                    String pagerNameByIndex = abstractC21647719h2LIZ.getPagerNameByIndex(iIntValue);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("position = ");
                    sb.append(iIntValue);
                    sb.append(", pageName=");
                    sb.append(pagerNameByIndex);
                    ALog.d("NovelBaseTabFragment", StringBuilderCache.release(sb));
                    if (this.GV()) {
                        if (!Intrinsics.areEqual("page_feed", pagerNameByIndex)) {
                            this.handlePageStop();
                        } else {
                            this.handlePageResume();
                        }
                    }
                }
            });
            BehaviorSubject<Boolean> behaviorSubjectLuckyCatFragmentChange = GoldBoosterDowngradeImpl.LIZ().luckyCatFragmentChange();
            final ALambdaS933S0100000_49 aLambdaS933S0100000_49 = new ALambdaS933S0100000_49(this, 135);
            this.u = behaviorSubjectLuckyCatFragmentChange.subscribe(new Consumer(aLambdaS933S0100000_49) { // from class: com.bytedance.novel.open_novel_impl.feed.base.NovelBaseTabFragment$sam$io_reactivex_functions_Consumer$0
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
                iHomePageRouteServiceLJIIIIZZ.LJFF(fragmentActivity, this);
            }
        } else {
            ALog.e("NovelBaseTabFragment", "[initTabChangeListeners] activity null");
        }
        HV(false);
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
        this.v = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
