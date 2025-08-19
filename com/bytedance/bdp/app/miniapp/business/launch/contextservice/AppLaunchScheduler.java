package com.bytedance.bdp.app.miniapp.business.launch.contextservice;

import X.C0IXY;
import X.C477680IhX;
import com.bytedance.bdp.app.miniapp.annie.BdpAnnieContainerService;
import com.bytedance.bdp.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.bytedance.bdp.app.miniapp.business.block.contextservice.BlockPageManager;
import com.bytedance.bdp.app.miniapp.business.regulus.RegulusManager;
import com.bytedance.bdp.app.miniapp.pkg.app.BdpAnnieConfig;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaInfo;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppPkgInfo;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppSources;
import com.bytedance.bdp.app.miniapp.pkg.base.AbsPkgSource;
import com.bytedance.bdp.app.miniapp.pkg.config.AppConfig;
import com.bytedance.bdp.app.miniapp.pkg.config.AppConfigParser;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo;
import com.bytedance.bdp.appbase.base.log.BdpAppContextLogger;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.appbase.core.AppInfo;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.errorcode.ErrorCode;
import com.bytedance.bdp.appbase.errorcode.ErrorCodeEvent;
import com.bytedance.bdp.appbase.meta.impl.meta.RequestResultInfo;
import com.bytedance.bdp.appbase.meta.impl.pkg.RequestType;
import com.bytedance.bdp.appbase.service.protocol.file.FileService;
import com.bytedance.bdp.appbase.service.protocol.launch.LaunchTaskOptService;
import com.bytedance.bdp.appbase.service.protocol.skeleton.SkeletonService;
import com.bytedance.bdp.bdpbase.event.PreloadEntryType;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.unisus.uniservice.base_bundle.BaseBundleModel;
import com.bytedance.unisus.uniservice.base_bundle.UnisusBaseBundleModel;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.component.nativeview.AdContainerService;
import com.tt.miniapp.container.LaunchData;
import com.tt.miniapp.debug.remote.RemoteDebugManager;
import com.tt.miniapp.event.InnerEventHelper;
import com.tt.miniapp.event.external.search.SearchEventHelper;
import com.tt.miniapp.guide.RevisitGuideService;
import com.tt.miniapp.jsbridge.JsRuntimeCache;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import com.tt.miniapp.jsbridge.JscCoreService;
import com.tt.miniapp.jsbridge.TMARuntime;
import com.tt.miniapp.page.MiniAppViewService;
import com.tt.miniapp.preload.PreloadInfoRecorder;
import com.tt.miniapp.process.bridge.InnerHostProcessBridge;
import com.tt.miniapp.signature.SignatureContextService;
import com.tt.miniapp.view.webcore.WebPageCache;
import com.tt.miniapphost.util.TimeMeter;
import java.util.HashSet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.AFLambdaS424S0000000_11;
import kotlin.jvm.internal.AFLambdaS473S0000000_11;
import kotlin.jvm.internal.ALambdaS180S1200000_11;
import kotlin.jvm.internal.ALambdaS230S1100000_11;
import kotlin.jvm.internal.ALambdaS331S0300000_11;
import kotlin.jvm.internal.ALambdaS536S0200000_11;
import kotlin.jvm.internal.ALambdaS587S0200000_11;
import kotlin.jvm.internal.ALambdaS632S0200000_11;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class AppLaunchScheduler {
    public final MiniAppContext LIZ;
    public final Lazy LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public String LJFF;
    public final Lazy LJI;

    public final LaunchScheduler LIZIZ() {
        return (LaunchScheduler) this.LIZJ.getValue();
    }

    public final LaunchTaskOptService LIZJ() {
        return (LaunchTaskOptService) this.LJI.getValue();
    }

    public final LoadStateManager LIZLLL() {
        return (LoadStateManager) this.LIZLLL.getValue();
    }

    public final String LJ() {
        return (String) this.LIZIZ.getValue();
    }

    public final void LJIIIZ() {
        ((JsRuntimeService) this.LIZ.getService(JsRuntimeService.class)).loadJsRuntime().map(AFLambdaS424S0000000_11.get$arr$(22)).certain(AFLambdaS473S0000000_11.get$arr$(2)).start();
    }

    public final void LJIIJ() {
        TimeMeter timeMeterNewAndStart = TimeMeter.newAndStart();
        LIZLLL().setLoadState("cp_js_loading");
        ((JscCoreService) this.LIZ.getService(JscCoreService.class)).loadStartAppServiceTask().certain(new ALambdaS632S0200000_11(this, timeMeterNewAndStart, 0)).start();
    }

    public final void LJIIJJI() {
        AppInfo appInfo = this.LIZ.getAppInfo();
        if (appInfo != null) {
            LIZJ().delayTask("addToRecentApps", new ALambdaS842S0100000_11(appInfo, 31));
        }
        LIZJ().delayTask("requestSuffixMeta", new ALambdaS842S0100000_11(this, 45));
        MetaInfo metaInfo = this.LIZ.getAppInfo().getMetaInfo();
        if (metaInfo != null && metaInfo.isAdSite) {
            LIZIZ().showNotSupportView(new ErrorCodeEvent(ErrorCode.META.INVALID_JS_SDK, "", null, null));
        }
    }

    public AppLaunchScheduler(MiniAppContext mApp) {
        Intrinsics.checkNotNullParameter(mApp, "mApp");
        this.LIZ = mApp;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 39));
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS842S0100000_11(this, 36));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS842S0100000_11(this, 38));
        this.LJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS842S0100000_11(this, 47));
        this.LJFF = "";
        this.LJI = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS842S0100000_11(this, 37));
    }

    public final boolean LJIIIIZZ(MiniAppFileDao miniAppFileDao) {
        boolean zExists;
        SchemaInfo schemeInfo = this.LIZ.getAppInfo().getSchemeInfo();
        if (schemeInfo == null) {
            return false;
        }
        String startPage = schemeInfo.getStartPage();
        if (startPage == null) {
            startPage = "";
        }
        MiniAppPkgInfo[] pkgInfoDependByPageUrl = miniAppFileDao.getPkgInfoDependByPageUrl(startPage);
        if (pkgInfoDependByPageUrl.length == 0) {
            return false;
        }
        boolean zExists2 = miniAppFileDao.getPkgFile(pkgInfoDependByPageUrl[0]).exists();
        if (pkgInfoDependByPageUrl.length > 1) {
            zExists2 = miniAppFileDao.getPkgFile(pkgInfoDependByPageUrl[0]).exists();
            zExists = miniAppFileDao.getPkgFile(pkgInfoDependByPageUrl[1]).exists();
        } else {
            zExists = true;
        }
        if (!zExists2 || !zExists) {
            return false;
        }
        return true;
    }

    public final void LIZ(SchemaInfo schemaInfo) {
        AppConfig appConfig;
        boolean z = false;
        if (LJ() != null) {
            LIZIZ().updateStartLaunchStatus(false);
            return;
        }
        MiniAppFileDao fileDao = MiniAppSources.getFileDao(MiniAppSources.getFileDaoCacheId(schemaInfo));
        if (fileDao == null || !fileDao.metaInfo.isLatestMeta()) {
            fileDao = null;
        }
        boolean zIsShowLoading = ((MiniAppStatusService) this.LIZ.getService(MiniAppStatusService.class)).getMiniAppLaunchConfig().isShowLoading();
        BaseBundleModel baseBundle = ((JsRuntimeService) this.LIZ.getService(JsRuntimeService.class)).getBaseBundle();
        if (fileDao != null && baseBundle != null) {
            SkeletonService skeletonService = (SkeletonService) this.LIZ.getService(SkeletonService.class);
            int skeletonStrategy = skeletonService.getSkeletonStrategy();
            if ((skeletonStrategy == 3 || skeletonStrategy == 4) && skeletonService.enableSkeleton(schemaInfo) && (appConfig = fileDao.getAppConfig()) != null) {
                if (appConfig.LIZLLL().contains(LJII(schemaInfo, appConfig).LIZIZ) && WebPageCache.existPreloadTTWeb(fileDao, baseBundle) && LJIIIIZZ(fileDao)) {
                    zIsShowLoading = false;
                }
            }
            TMARuntime.JsRuntimeType jSRuntimeType = JsRuntimeCache.getJSRuntimeType(fileDao);
            if (WebPageCache.existPreloadTTWeb(fileDao, baseBundle) && JsRuntimeCache.existReady(jSRuntimeType) && LJIIIIZZ(fileDao)) {
                this.LIZ.getLog().i("AbsLaunchScheduler", "跳过loading");
            } else {
                z = zIsShowLoading;
            }
            if (DebugUtil.DEBUG) {
                BdpAppContextLogger log = this.LIZ.getLog();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("checkShowLoadingView hasRenderViewReady=");
                sb.append(WebPageCache.existPreloadTTWeb(fileDao, baseBundle));
                sb.append(" hasJscReady=");
                sb.append(JsRuntimeCache.existReady(jSRuntimeType));
                sb.append(" isLoadedPkg=");
                sb.append(LJIIIIZZ(fileDao));
                log.i("AbsLaunchScheduler", StringBuilderCache.release(sb));
            }
            zIsShowLoading = z;
        }
        ((SkeletonService) this.LIZ.getService(SkeletonService.class)).setShowLoading(zIsShowLoading);
        LIZIZ().updateStartLaunchStatus(zIsShowLoading);
    }

    public final void LJIILIIL(MiniAppFileDao miniAppFileDao) {
        boolean z;
        AppInfo appInfo = this.LIZ.getAppInfo();
        Intrinsics.checkNotNullExpressionValue(appInfo, "mApp.appInfo");
        MiniAppMetaInfo miniAppMetaInfo = miniAppFileDao.metaInfo;
        if (miniAppMetaInfo.source.LIZ == RequestResultInfo.GET_FROM_CACHE) {
            z = true;
        } else {
            z = false;
        }
        LIZLLL().isLocalMeta = z;
        appInfo.setMetaInfo(miniAppMetaInfo);
        BdpAppContextLogger log = this.LIZ.getLog();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#updateRequestMetaSuccess metaType=");
        sb.append(miniAppMetaInfo.type);
        sb.append(" isLocalMeta=");
        sb.append(z);
        log.i("AbsLaunchScheduler", StringBuilderCache.release(sb));
        InnerHostProcessBridge.updateJumpList(appInfo.getAppId(), this.LIZ.getUniqueId(), false, false, miniAppMetaInfo.isSpecial);
        LIZIZ().requestAppInfoSuccess(appInfo);
        miniAppFileDao.markLaunchVersionCode();
        miniAppFileDao.LIZ().map(new ALambdaS948S0100000_11(this, 86)).start();
        LIZJ().delayTask("updateSettingsWithMeta", new ALambdaS842S0100000_11(this, 46));
        ((AdContainerService) this.LIZ.getService(AdContainerService.class)).createSplashAdview().showSplashAdIfNeed();
    }

    public final C0IXY LJII(SchemaInfo schemaInfo, AppConfig appConfig) {
        String startPage = schemaInfo.getStartPage();
        C0IXY c0ixyLIZJ = AppConfigParser.LIZJ(appConfig, startPage);
        BdpAppContextLogger log = this.LIZ.getLog();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#initStartPage page=");
        sb.append(startPage);
        sb.append(" url=");
        sb.append(c0ixyLIZJ.LIZIZ);
        log.i("AbsLaunchScheduler", StringBuilderCache.release(sb));
        ((LaunchScheduler) this.LIZ.getService(LaunchScheduler.class)).setStartPageVerifyResult(c0ixyLIZJ);
        return c0ixyLIZJ;
    }

    public final void LJIIL(SchemaInfo schemaInfo, LaunchData launchData) {
        Intrinsics.checkNotNullParameter(schemaInfo, "schemaInfo");
        Intrinsics.checkNotNullParameter(launchData, "launchData");
        BdpAppContextLogger log = this.LIZ.getLog();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#restartOnNewIntent schema=");
        sb.append(schemaInfo);
        log.i("AbsLaunchScheduler", StringBuilderCache.release(sb));
        SearchEventHelper.init(this.LIZ.getAppInfo().getLaunchFrom(), this.LIZ.getAppInfo().getSchemeInfo());
        SearchEventHelper.onRelaunched(this.LIZ);
        ((JscCoreService) this.LIZ.getService(JscCoreService.class)).sendHotAppLaunchTask().start();
        ((MiniAppViewService) this.LIZ.getService(MiniAppViewService.class)).getAnchorView().update();
        AbsPkgSource absPkgSource = (AbsPkgSource) this.LIZ.getService(AbsPkgSource.class);
        String startPage = schemaInfo.getStartPage();
        if (startPage == null) {
            startPage = "";
        }
        Chain<AppConfig> chainLoadAppConfig = absPkgSource.loadAppConfig(startPage);
        chainLoadAppConfig.runOnMain();
        chainLoadAppConfig.map(new ALambdaS331S0300000_11(this, launchData, schemaInfo, 5)).start();
        PreloadInfoRecorder.updatePreloadRecord(this.LIZ, System.currentTimeMillis());
        if (DebugUtil.DEBUG) {
            this.LIZ.getLog().i("AbsLaunchScheduler", "reportMpOpenOnWarmStart");
        }
        InnerEventHelper.mpOpen(this.LIZ, false);
        ((RevisitGuideService) this.LIZ.getService(RevisitGuideService.class)).recordUseMiniApp(false);
        ((SignatureContextService) this.LIZ.getService(SignatureContextService.class)).validateSchemaSign();
    }

    public final void LJFF(SchemaInfo schemaInfo, String routeId) {
        Intrinsics.checkNotNullParameter(schemaInfo, "schemaInfo");
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        this.LJFF = routeId;
        BdpAppContextLogger log = this.LIZ.getLog();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#handleStartAnnieLaunch routeId=");
        sb.append(routeId);
        log.i("AbsLaunchScheduler", StringBuilderCache.release(sb));
        ((JsRuntimeService) this.LIZ.getService(JsRuntimeService.class)).initJsRuntime(null);
        LIZ(schemaInfo);
        LIZLLL().setLoadState("meta_requesting");
        MiniAppFileDao fileDao = MiniAppSources.getFileDao(MiniAppSources.getFileDaoCacheId(schemaInfo));
        if (fileDao != null && fileDao.metaInfo.isLatestMeta()) {
            LIZLLL().setPkgSourceState(RequestType.preload);
        }
        this.LIZ.getLog().i("AbsLaunchScheduler", "#requestAnnieMiniAppMeta (1. start)");
        Chain<MiniAppFileDao> chainLoadMiniAppFileDao = ((AbsPkgSource) this.LIZ.getService(AbsPkgSource.class)).loadMiniAppFileDao();
        chainLoadMiniAppFileDao.trace("got miniapp file dao");
        Chain<N> map = chainLoadMiniAppFileDao.map(new ALambdaS948S0100000_11(this, 80));
        map.postOnOWN();
        map.trace("TTRequestPreConnect.preConnect");
        Chain map2 = map.map(new ALambdaS948S0100000_11(this, 81));
        map2.trace("asyncUpdateAnnieMiniAppMetaAndPkg");
        Chain map3 = map2.map(new ALambdaS948S0100000_11(this, 82));
        final ALambdaS948S0100000_11 aLambdaS948S0100000_11 = new ALambdaS948S0100000_11(this, 83);
        map3.catchJava(Throwable.class, new ICnCall() { // from class: X.0Ho2
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final Object call(Object param, Flow flow) {
                Function2 function2 = aLambdaS948S0100000_11;
                Intrinsics.checkNotNullExpressionValue(flow, "flow");
                Intrinsics.checkNotNullExpressionValue(param, "param");
                return function2.invoke(flow, param);
            }
        }).start();
        ((RemoteDebugManager) this.LIZ.getService(RemoteDebugManager.class)).openIfNeed(new ALambdaS536S0200000_11(this, schemaInfo, 16));
        LIZJ().delayTask("easterPageLocalCacheVerify", new ALambdaS842S0100000_11(this, 33));
        LIZJ().delayTask("replayTestServerTask", new ALambdaS842S0100000_11(this, 41));
        ((FileService) this.LIZ.getService(FileService.class)).cleanTempDirAsync(5000L);
    }

    public final void LJI(SchemaInfo schemaInfo, String routeId) {
        UnisusBaseBundleModel baseBundleModel;
        Intrinsics.checkNotNullParameter(schemaInfo, "schemaInfo");
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        this.LJFF = routeId;
        BdpAppContextLogger log = this.LIZ.getLog();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#handleStartLaunch routeId=");
        sb.append(routeId);
        sb.append(" plugin=");
        sb.append(LJ());
        log.i("AbsLaunchScheduler", StringBuilderCache.release(sb));
        ((JsRuntimeService) this.LIZ.getService(JsRuntimeService.class)).initJsRuntime(null);
        BaseBundleModel baseBundle = ((JsRuntimeService) this.LIZ.getService(JsRuntimeService.class)).getBaseBundle();
        if (baseBundle != null) {
            baseBundleModel = baseBundle.getBaseBundleModel();
        } else {
            baseBundleModel = null;
        }
        Lazy lazy = BdpAnnieConfig.LIZ;
        String appId = schemaInfo.getAppId();
        Intrinsics.checkNotNullParameter(appId, "appId");
        boolean zContains = ((HashSet) BdpAnnieConfig.LJIIIIZZ.getValue()).contains(appId);
        boolean z = DebugUtil.DEBUG;
        if (z) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("hasLynxPages: ");
            sb2.append(appId);
            sb2.append(' ');
            sb2.append(zContains);
            BdpLogger.i("BdpAnnieConfig", StringBuilderCache.release(sb2));
        }
        if (zContains) {
            ((BdpAnnieContainerService) BdpManager.getInst().getService(BdpAnnieContainerService.class)).preloadLynxRuntime(schemaInfo.getAppId(), "launch", baseBundleModel, null, PreloadEntryType.Launch.INSTANCE);
        }
        String str = "";
        if (!schemaInfo.isAnnieApp()) {
            TMARuntime.JsRuntimeType jSRuntimeType = JsRuntimeCache.getJSRuntimeType(schemaInfo);
            if (!JsRuntimeCache.existAvailable(jSRuntimeType)) {
                this.LIZ.getLog().i("AbsLaunchScheduler", "loadJsRuntime (async create)");
                JsRuntimeCache.preloadIdleJsc("", jSRuntimeType, PreloadEntryType.Launch.INSTANCE);
            } else {
                this.LIZ.getLog().i("AbsLaunchScheduler", "loadJsRuntime (use cache)");
            }
            LIZIZ().markTaskDone("load_js_runtime");
        }
        LIZ(schemaInfo);
        LIZLLL().setLoadState("meta_requesting");
        MiniAppFileDao fileDao = MiniAppSources.getFileDao(MiniAppSources.getFileDaoCacheId(schemaInfo));
        if (fileDao != null && fileDao.metaInfo.isLatestMeta()) {
            LIZLLL().setPkgSourceState(RequestType.preload);
        }
        String startPage = schemaInfo.getStartPage();
        if (startPage != null) {
            str = startPage;
        }
        this.LIZ.getLog().i("AbsLaunchScheduler", "#requestMiniAppMetaPkg (1. start)");
        Chain<MiniAppFileDao> chainLoadMiniAppFileDao = ((AbsPkgSource) this.LIZ.getService(AbsPkgSource.class)).loadMiniAppFileDao();
        chainLoadMiniAppFileDao.trace("got miniapp file dao");
        Chain<N> map = chainLoadMiniAppFileDao.map(new ALambdaS180S1200000_11(this, schemaInfo, str, 3));
        BdpTask.Builder builder = new BdpTask.Builder();
        builder.priority(BdpTask.Priority.V_HIGH);
        builder.onOWN();
        map.postOnTask(builder);
        map.trace("TTRequestPreConnect.preConnect");
        Chain map2 = map.map(new ALambdaS587S0200000_11(this, schemaInfo, 28));
        map2.trace("asyncUpdateMiniAppMetaAndPkg");
        Chain map3 = map2.map(new ALambdaS180S1200000_11(this, schemaInfo, str, 4));
        map3.trace("pre loadMiniAppFileDaoAndConfig");
        Chain map4 = map3.join(new ALambdaS230S1100000_11(this, str, 4)).map(new ALambdaS948S0100000_11(this, 84));
        final ALambdaS948S0100000_11 aLambdaS948S0100000_11 = new ALambdaS948S0100000_11(this, 85);
        map4.catchJava(Throwable.class, new ICnCall() { // from class: X.0Ho3
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final Object call(Object param, Flow flow) {
                Function2 function2 = aLambdaS948S0100000_11;
                Intrinsics.checkNotNullExpressionValue(flow, "flow");
                Intrinsics.checkNotNullExpressionValue(param, "param");
                return function2.invoke(flow, param);
            }
        }).start();
        if (z || ((RemoteDebugManager) this.LIZ.getService(RemoteDebugManager.class)).getMIsRemoteDebug()) {
            BdpPool.executeQuickly(AFLambdaS307S0000000_11.get$arr$(52));
        }
        ((RemoteDebugManager) this.LIZ.getService(RemoteDebugManager.class)).openIfNeed(new ALambdaS536S0200000_11(this, schemaInfo, 17));
        C477680IhX c477680IhX = RegulusManager.LIZ;
        RegulusManager.LJ(this.LIZ, false);
        ((BlockPageManager) this.LIZ.getService(BlockPageManager.class)).handleColdLaunch();
        LIZJ().delayTask("easterPageLocalCacheVerify", new ALambdaS842S0100000_11(this, 33));
        LIZJ().delayTask("replayTestServerTask", new ALambdaS842S0100000_11(this, 41));
        ((FileService) this.LIZ.getService(FileService.class)).cleanTempDirAsync(5000L);
    }
}
