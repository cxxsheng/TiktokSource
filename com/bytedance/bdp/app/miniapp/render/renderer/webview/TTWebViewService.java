package com.bytedance.bdp.app.miniapp.render.renderer.webview;

import X.C0IVJ;
import X.C0IXI;
import X.C472820IZh;
import X.C472830IZi;
import X.C472840IZj;
import X.C483300Iqb;
import android.app.Application;
import android.os.SystemClock;
import com.bytedance.bdp.app.miniapp.core.MiniAppTTWebLoadStateManager;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaInfo;
import com.bytedance.bdp.app.miniapp.pkg.config.AppConfig;
import com.bytedance.bdp.app.miniapp.pkg.config.AppConfigParser;
import com.bytedance.bdp.app.miniapp.pkg.config.PathConfig;
import com.bytedance.bdp.app.miniapp.pkg.config.TabBar;
import com.bytedance.bdp.app.miniapp.pkg.config.Window;
import com.bytedance.bdp.app.miniapp.pkg.plugin.PluginFileManager;
import com.bytedance.bdp.app.miniapp.render.renderer.base.BaseRenderView;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.ipc.BdpIpcService;
import com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.AbsentValue;
import com.bytedance.bdp.appbase.chain.Accumulate;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.debug.remote.RemoteDebugManager;
import com.tt.miniapp.event.InnerEventHelper;
import com.tt.miniapp.kernel.WebKernelSwitcherLogic;
import com.tt.miniapp.process.bdpipc.host.TTWebViewIpcProvider;
import com.tt.miniapp.report.pagetimeline.PageTimeline;
import com.tt.miniapp.util.PageUtil;
import com.tt.miniapp.util.ProcessUtils;
import com.tt.miniapp.view.webcore.NativeNestWebViewLoadBase;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.ALambdaS145S1000000_11;
import kotlin.jvm.internal.ALambdaS48S1400000_11;
import kotlin.jvm.internal.ALambdaS587S0200000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class TTWebViewService extends ContextService<BdpAppContext> {
    public static volatile boolean c;
    public static volatile boolean ttWebViewDownloadFinish;
    public static volatile boolean ttWebViewReady;
    public boolean a;
    public C472830IZi asyncInstallContext;
    public volatile long b;
    public volatile boolean hasSucceeded;
    public final ArrayList<WebKernelSwitcherLogic.TTWebLoadingListener> listeners;
    public volatile int pullSettingsDuration;
    public int totalTryTimes;
    public static final C472820IZh Companion = new C472820IZh();
    public static volatile boolean needPullSettings = true;
    public static int preDownloadTimes = 1;
    public static final AbsentValue<Throwable> preloadTTWebViewTaskResult = new AbsentValue<>();
    public static final Lazy<Boolean> hitShowUserTipsAB$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(161));

    public final boolean getEnableRecreateWebView() {
        return this.a;
    }

    public final long getLastSyncHotReloadTimeStamp() {
        return this.b;
    }

    public final boolean hasExecuteHotReload() {
        return C483300Iqb.b.hasExecuteHotReload();
    }

    public final boolean hasHotReloadSucceed() {
        if (!this.hasSucceeded && !ttWebViewDownloadFinish && !ttWebViewReady) {
            return false;
        }
        return true;
    }

    public final void setEnableRecreateWebView(boolean z) {
        this.a = z;
    }

    public final void setLastSyncHotReloadTimeStamp(long j) {
        this.b = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TTWebViewService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.pullSettingsDuration = -1;
        this.a = true;
        this.b = -1L;
        this.listeners = new ArrayList<>();
    }

    public final void unregisterTTWebViewDownloadListener(WebKernelSwitcherLogic.TTWebLoadingListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        synchronized (this.listeners) {
            this.listeners.remove(listener);
        }
    }

    public final void registerTTWebViewDownloadListener(WebKernelSwitcherLogic.TTWebLoadingListener lis) {
        Intrinsics.checkNotNullParameter(lis, "lis");
        synchronized (this.listeners) {
            C472830IZi c472830IZi = this.asyncInstallContext;
            if (c472830IZi != null) {
                int i = c472830IZi.LJIIL;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("registerTTWebViewDownloadListener state: ");
                sb.append(i);
                BdpLogger.i("TTWebViewService", StringBuilderCache.release(sb));
                lis.onLoadStarted();
                if (i != 3) {
                    if (i < 0) {
                        C472820IZh c472820IZh = Companion;
                        Integer numValueOf = Integer.valueOf(i);
                        c472820IZh.getClass();
                        lis.onLoadFailed(i, C472820IZh.LIZLLL(numValueOf));
                    }
                } else {
                    lis.onLoadSucceed();
                }
                this.listeners.add(lis);
                return;
            }
            BdpLogger.e("TTWebViewService", " error asyncInstallContext is null");
        }
    }

    public final boolean needShowTips(BaseRenderView baseRenderView) {
        NativeNestWebViewLoadBase nativeNestWebViewLoadBase;
        boolean z;
        if (baseRenderView instanceof NativeNestWebViewLoadBase) {
            nativeNestWebViewLoadBase = (NativeNestWebViewLoadBase) baseRenderView;
        } else {
            nativeNestWebViewLoadBase = null;
        }
        if (nativeNestWebViewLoadBase != null && !nativeNestWebViewLoadBase.isTTWebView()) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            if (DebugUtil.DEBUG) {
                BdpLogger.i("TTWebViewService", "do not show, is ttwebview");
            }
            return false;
        }
        if (ProcessUtils.isMainProcess() && !TTWebViewConfig.LIZ()) {
            BdpLogger.i("TTWebViewService", "do not show, is main process");
            return false;
        }
        C472830IZi c472830IZi = this.asyncInstallContext;
        if (c472830IZi == null) {
            BdpLogger.e("TTWebViewService", "do not show, not async install context");
            return false;
        }
        if (c472830IZi.LJIIL < 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("do not show, install context failed state: ");
            sb.append(c472830IZi.LJIIL);
            BdpLogger.i("TTWebViewService", StringBuilderCache.release(sb));
            return false;
        }
        if (c472830IZi.LIZJ.LJIIIZ != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("do not show, install context escapeReason: ");
            sb2.append(c472830IZi.LIZJ.LJIIIZ);
            BdpLogger.i("TTWebViewService", StringBuilderCache.release(sb2));
            return false;
        }
        BdpLogger.i("TTWebViewService", "show User Tips");
        return true;
    }

    public static int LIZ(AppConfig appConfig, String str) {
        if (PageUtil.isTabPage(str, appConfig)) {
            Iterator<T> it = appConfig.getTabBar().getTabs().iterator();
            int iMax = 0;
            while (it.hasNext()) {
                iMax = Math.max(iMax, LIZJ(appConfig, ((TabBar.TabContent) it.next()).pagePath));
            }
            return iMax;
        }
        return LIZJ(appConfig, str);
    }

    public final void reportHotReloadEscapeIfNeeded(String pageUrl, String type) {
        Intrinsics.checkNotNullParameter(pageUrl, "pageUrl");
        Intrinsics.checkNotNullParameter(type, "type");
        if (!c) {
            c = true;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("report hot reload escape: ");
            sb.append(type);
            BdpLogger.i("TTWebViewService", StringBuilderCache.release(sb));
            InnerEventHelper.mpHotReloadEscape(getAppContext(), pageUrl, type, null);
        }
    }

    public static int LIZJ(AppConfig appConfig, String str) {
        String strLIZ;
        Window window;
        PathConfig pathConfig = appConfig.getPathConfig(AppConfigParser.getPagePath(str));
        if (pathConfig != null && (window = pathConfig.getWindow()) != null) {
            strLIZ = window.LIZ();
        } else {
            strLIZ = null;
        }
        if ((strLIZ != null && strLIZ.length() != 0) || (strLIZ = appConfig.getGlobalWindow().LIZ()) != null) {
            int iHashCode = strLIZ.hashCode();
            if (iHashCode != 3387192) {
                if (iHashCode != 97618667) {
                    if (iHashCode == 761243362 && strLIZ.equals("fallback")) {
                        return 1;
                    }
                } else if (strLIZ.equals("force")) {
                    return 2;
                }
            } else {
                strLIZ.equals("none");
            }
        }
        return 0;
    }

    public final void checkNewWebViewAndShowTips(String str, C472830IZi c472830IZi) {
        C483300Iqb.b.executeHotReload();
        C472820IZh c472820IZh = Companion;
        Application applicationContext = getAppContext().getApplicationContext();
        c472820IZh.getClass();
        if (!C472820IZh.LIZ(applicationContext)) {
            synchronized (this.listeners) {
                c472830IZi.LJIIL = -9;
                Iterator<WebKernelSwitcherLogic.TTWebLoadingListener> it = this.listeners.iterator();
                while (it.hasNext()) {
                    it.next().onLoadFailed(-9, "sys_after_hot_reload");
                }
            }
            reportHotReloadEscapeIfNeeded(str, "sys_after_hot_reload");
            return;
        }
        synchronized (this.listeners) {
            c472830IZi.LJIIL = 3;
            Iterator<WebKernelSwitcherLogic.TTWebLoadingListener> it2 = this.listeners.iterator();
            while (it2.hasNext()) {
                it2.next().onLoadSucceed();
            }
        }
    }

    public final int getDependence(AppConfig appConfig, String pageUrl) {
        MiniAppMetaInfo miniAppMetaInfo;
        Intrinsics.checkNotNullParameter(appConfig, "appConfig");
        Intrinsics.checkNotNullParameter(pageUrl, "pageUrl");
        MetaInfo metaInfo = getAppContext().getAppInfo().getMetaInfo();
        if ((metaInfo instanceof MiniAppMetaInfo) && (miniAppMetaInfo = (MiniAppMetaInfo) metaInfo) != null) {
            int iLIZ = LIZ(appConfig, pageUrl);
            if (((Boolean) TTWebViewConfig.LJIIJJI.getValue()).booleanValue()) {
                Companion.getClass();
                Set setLIZIZ = C472820IZh.LIZIZ(miniAppMetaInfo, appConfig, pageUrl);
                if (setLIZIZ != null) {
                    if (TTWebViewConfig.LJ(setLIZIZ) != null) {
                        return Math.max(iLIZ, 2);
                    }
                    if (!(!setLIZIZ.isEmpty())) {
                        return iLIZ;
                    }
                    return Math.max(iLIZ, 1);
                }
                return iLIZ;
            }
            return iLIZ;
        }
        return 0;
    }

    public final Chain<C0IXI> executeDownloadTTWebViewAsync(C472840IZj c472840IZj, String str, String str2, C472830IZi c472830IZi) {
        c472840IZj.LIZIZ = false;
        LIZIZ(c472840IZj, str, str2, c472830IZi).start();
        return Chain.Companion.simple(new C0IXI(4, "async download", 0L));
    }

    public final Chain<C0IXI> LIZIZ(final C472840IZj c472840IZj, final String str, final String str2, C472830IZi c472830IZi) {
        C472830IZi c472830IZi2 = this.asyncInstallContext;
        Long lValueOf = null;
        if (!c472840IZj.LIZIZ && c472830IZi2 != null) {
            Object[] objArr = new Object[1];
            StringBuilder sb = StringBuilderCache.get();
            sb.append("hot_reload, already has async install, state: ");
            sb.append(c472830IZi2.LJIIL);
            sb.append(" predicted: ");
            if (c472830IZi != null) {
                lValueOf = Long.valueOf(c472830IZi.LJIIJ);
            }
            sb.append(lValueOf);
            objArr[0] = StringBuilderCache.release(sb);
            BdpLogger.i("TTWebViewService", objArr);
            if (c472830IZi != null && c472830IZi2.LJIIJ < 0) {
                long j = c472830IZi.LJIIJ;
                if (j > 0) {
                    c472830IZi2.LJIIJ = j;
                    c472830IZi2.LJIIJJI = c472830IZi.LJIIJJI;
                }
            }
            return Chain.Companion.simple(new C0IXI(5, String.valueOf(c472830IZi2.LJIIL), 0L));
        }
        final TTWebViewIpcProvider tTWebViewIpcProvider = (TTWebViewIpcProvider) ((BdpIpcService) BdpManager.getInst().getService(BdpIpcService.class)).getMainBdpIPC().create(TTWebViewIpcProvider.class);
        Chain<Object> chainCreate = Chain.Companion.create();
        BdpTask.Builder builder = new BdpTask.Builder();
        builder.onCPU();
        builder.priority(BdpTask.Priority.V_HIGH);
        chainCreate.postOnTask(builder);
        return chainCreate.map(new ALambdaS48S1400000_11(c472830IZi, this, c472840IZj, str, tTWebViewIpcProvider, 2)).foldJoin(null, new Function3<Flow, MiniAppTTWebLoadStateManager.State, Accumulate<MiniAppTTWebLoadStateManager.State>, Chain<C0IXI>>() { // from class: com.bytedance.bdp.app.miniapp.render.renderer.webview.TTWebViewService$executeDownloadTTWebView$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(3);
            }

            public static final Chain<C0IXI> LIZ(C472840IZj c472840IZj2, Accumulate<MiniAppTTWebLoadStateManager.State> accumulate, TTWebViewIpcProvider tTWebViewIpcProvider2) {
                long j2;
                Chain<Object> chainCreate2 = Chain.Companion.create();
                if (c472840IZj2.LIZIZ) {
                    j2 = 100;
                } else {
                    j2 = 500;
                }
                chainCreate2.postOnCPU(j2);
                return chainCreate2.map(new ALambdaS587S0200000_11((Accumulate) accumulate, (Accumulate<MiniAppTTWebLoadStateManager.State>) tTWebViewIpcProvider2, (TTWebViewIpcProvider) 58));
            }

            /* JADX WARN: Removed duplicated region for block: B:71:0x01f8  */
            @Override // kotlin.jvm.functions.Function3
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public /* bridge */ /* synthetic */ com.bytedance.bdp.appbase.chain.Chain<X.C0IXI> invoke(com.bytedance.bdp.appbase.chain.Flow r16, com.bytedance.bdp.app.miniapp.core.MiniAppTTWebLoadStateManager.State r17, com.bytedance.bdp.appbase.chain.Accumulate<com.bytedance.bdp.app.miniapp.core.MiniAppTTWebLoadStateManager.State> r18) {
                /*
                    Method dump skipped, instructions count: 908
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.bdp.app.miniapp.render.renderer.webview.TTWebViewService$executeDownloadTTWebView$2.invoke(java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
            }
        }).certain(new ALambdaS145S1000000_11(str2, 0));
    }

    public final Chain<C0IXI> hotReloadIfNecessary(boolean z, AppConfig appConfig, String pageUrl, String curRouteID) {
        String str;
        String lastDeleteReason;
        boolean z2;
        MiniAppMetaInfo miniAppMetaInfo;
        int i;
        int i2;
        boolean z3;
        int i3;
        int i4;
        int i5;
        Intrinsics.checkNotNullParameter(appConfig, "appConfig");
        Intrinsics.checkNotNullParameter(pageUrl, "pageUrl");
        Intrinsics.checkNotNullParameter(curRouteID, "curRouteID");
        C483300Iqb c483300Iqb = C483300Iqb.b;
        if (c483300Iqb.isTTWebView()) {
            str = "already_ttwebview";
        } else if (this.hasSucceeded) {
            BdpLogger.i("TTWebViewService", "hot_reload, is already install succeed", pageUrl);
            str = "has_hot_reload";
        } else if (!((Boolean) TTWebViewConfig.LIZIZ.getValue()).booleanValue()) {
            BdpLogger.i("TTWebViewService", "hot_reload, disable by settings", pageUrl);
            str = "setting_disable";
            reportHotReloadEscapeIfNeeded(pageUrl, "setting_disable");
        } else if (!c483300Iqb.isTTWebSdkInit()) {
            BdpLogger.i("TTWebViewService", "hot_reload, TTWebSdk is not init", pageUrl);
            str = "ttwebsdk_has_not_init";
            reportHotReloadEscapeIfNeeded(pageUrl, "ttwebsdk_has_not_init");
        } else if (!c483300Iqb.isTTWebSdkSharedPrefEnable()) {
            BdpLogger.i("TTWebViewService", "hot_reload, not support for TTWebSdk SP", pageUrl);
            str = "ttwebsdk_sp_disable";
            reportHotReloadEscapeIfNeeded(pageUrl, "ttwebsdk_sp_disable");
        } else if (PluginFileManager.LJI(pageUrl) && !((Boolean) TTWebViewConfig.LIZJ.getValue()).booleanValue()) {
            BdpLogger.i("TTWebViewService", "hot_reload, not support for plugin page", pageUrl);
            str = "disable_plugin";
            reportHotReloadEscapeIfNeeded(pageUrl, "disable_plugin");
        } else if (!needPullSettings && !c483300Iqb.isFeatureSupport(4)) {
            BdpLogger.i("TTWebViewService", "hot_reload, disable by TTWebSdk settings", pageUrl);
            str = "disable_hot_reload";
            reportHotReloadEscapeIfNeeded(pageUrl, "disable_hot_reload");
        } else {
            str = null;
        }
        if (c483300Iqb.isTTWebView()) {
            lastDeleteReason = "";
        } else {
            lastDeleteReason = c483300Iqb.getLastDeleteReason();
        }
        PageTimeline pageTimeline = (PageTimeline) getAppContext().getService(PageTimeline.class);
        if (this.totalTryTimes == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        pageTimeline.hotReloadStartEvent(curRouteID, z2, lastDeleteReason, str);
        if (!Intrinsics.areEqual(str, "already_ttwebview") && !Intrinsics.areEqual(str, "has_hot_reload")) {
            String pagePath = AppConfigParser.getPagePath(pageUrl);
            MetaInfo metaInfo = getAppContext().getAppInfo().getMetaInfo();
            if (!(metaInfo instanceof MiniAppMetaInfo) || (miniAppMetaInfo = (MiniAppMetaInfo) metaInfo) == null) {
                return null;
            }
            C472840IZj c472840IZj = new C472840IZj();
            int iLIZ = LIZ(appConfig, pagePath);
            c472840IZj.LIZLLL = iLIZ;
            c472840IZj.LJ = TTWebViewConfig.LIZJ(iLIZ);
            int i6 = c472840IZj.LIZLLL;
            if (i6 == 1 || i6 != 2) {
                i = TTWebViewConfig.LIZIZ().LIZ;
            } else {
                i = ((C0IVJ) TTWebViewConfig.LJIILIIL.getValue()).LIZ;
            }
            c472840IZj.LIZ = i;
            int i7 = c472840IZj.LIZLLL;
            if (i7 == 1 || i7 != 2) {
                i2 = TTWebViewConfig.LIZIZ().LIZIZ;
            } else {
                i2 = ((C0IVJ) TTWebViewConfig.LJIILIIL.getValue()).LIZIZ;
            }
            c472840IZj.LJFF = i2;
            if (c472840IZj.LIZLLL != 0) {
                c472840IZj.LJIIIIZZ = true;
            }
            if (((Boolean) TTWebViewConfig.LJFF.getValue()).booleanValue() && c472840IZj.LIZLLL == 1) {
                c472840IZj.LIZIZ = false;
            }
            if (((Boolean) TTWebViewConfig.LJIIJJI.getValue()).booleanValue()) {
                Companion.getClass();
                Set<String> setLIZIZ = C472820IZh.LIZIZ(miniAppMetaInfo, appConfig, pagePath);
                if (setLIZIZ != null) {
                    c472840IZj.LJI = setLIZIZ;
                    if (!setLIZIZ.isEmpty()) {
                        c472840IZj.LJIIIIZZ = true;
                        c472840IZj.LJII = TTWebViewConfig.LJ(setLIZIZ);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(pagePath);
                        sb.append(" keyComponent; ");
                        sb.append(c472840IZj.LJII);
                        BdpLogger.i("TTWebViewService", StringBuilderCache.release(sb));
                        if (c472840IZj.LJII == null) {
                            c472840IZj.LIZIZ = false;
                            i3 = 1;
                        } else {
                            c472840IZj.LIZIZ = true;
                            i3 = 2;
                        }
                        c472840IZj.LJ = TTWebViewConfig.LIZJ(i3);
                        if (i3 != 1) {
                            i4 = ((C0IVJ) TTWebViewConfig.LJIILIIL.getValue()).LIZ;
                        } else {
                            i4 = TTWebViewConfig.LIZIZ().LIZ;
                        }
                        c472840IZj.LIZ = i4;
                        if (i3 != 1) {
                            i5 = ((C0IVJ) TTWebViewConfig.LJIILIIL.getValue()).LIZIZ;
                        } else {
                            i5 = TTWebViewConfig.LIZIZ().LIZIZ;
                        }
                        c472840IZj.LJFF = i5;
                    }
                }
            }
            if (((RemoteDebugManager) getAppContext().getService(RemoteDebugManager.class)).getMIsRemoteDebug()) {
                c472840IZj.LJFF = 4;
                c472840IZj.LIZIZ = true;
            }
            c472840IZj.LJIIJ = z;
            c472840IZj.LJIIIZ = str;
            if (this.totalTryTimes == 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            c472840IZj.LJIIL = z3;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("hot_reload, path: ");
            sb2.append(pagePath);
            sb2.append(" config: ");
            sb2.append(c472840IZj);
            BdpLogger.i("TTWebViewService", StringBuilderCache.release(sb2));
            if (c472840IZj.LIZIZ) {
                if (c472840IZj.LJIIIZ != null || ((ProcessUtils.isMainProcess() && !TTWebViewConfig.LIZ()) || (c472840IZj.LIZLLL == 0 && ((Boolean) TTWebViewConfig.LJI.getValue()).booleanValue()))) {
                    c472840IZj.LIZIZ = false;
                }
                long jElapsedRealtime = SystemClock.elapsedRealtime() - this.b;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("hot_reload, lastSyncHotReload:");
                sb3.append(this.b);
                sb3.append(",current: ");
                sb3.append(SystemClock.elapsedRealtime());
                sb3.append(" , duration: ");
                sb3.append(jElapsedRealtime);
                BdpLogger.i("TTWebViewService", StringBuilderCache.release(sb3));
                if (this.b > 0 && jElapsedRealtime < 5000) {
                    BdpLogger.i("TTWebViewService", "hot_reload, too near sync hot reload");
                    c472840IZj.LIZIZ = false;
                }
            }
            if (c472840IZj.LIZIZ) {
                if (this.totalTryTimes >= c472840IZj.LJ) {
                    BdpLogger.i("TTWebViewService", "hot_reload, arrive max try times: " + this.totalTryTimes + "  max:" + c472840IZj.LJ);
                    PageTimeline pageTimeline2 = (PageTimeline) getAppContext().getService(PageTimeline.class);
                    StringBuilder sb4 = new StringBuilder("try times limit, totalTimes: ");
                    sb4.append(this.totalTryTimes);
                    pageTimeline2.hotReloadResultEvent(curRouteID, "early_finish", sb4.toString(), c472840IZj, 0L, 0, false, 0, 0);
                    return Chain.Companion.simple(new C0IXI(-4, "try times limit", 0L));
                }
                return LIZIZ(c472840IZj, pagePath, curRouteID, null);
            }
            return executeDownloadTTWebViewAsync(c472840IZj, pagePath, curRouteID, null);
        }
        ((PageTimeline) getAppContext().getService(PageTimeline.class)).hotReloadResultEvent(curRouteID, "early_finish", str, null, 0L, 0, false, 0, 0);
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("hot_reload, download succeed ");
        sb5.append(pageUrl);
        sb5.append("  ");
        sb5.append(str);
        BdpLogger.i("TTWebViewService", StringBuilderCache.release(sb5));
        return null;
    }
}
