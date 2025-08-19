package com.tt.miniapp.base.route;

import X.C483960Irf;
import X.InterfaceC473120IaB;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaInfo;
import com.bytedance.bdp.app.miniapp.pkg.base.AbsPkgSource;
import com.bytedance.bdp.app.miniapp.pkg.config.AppConfig;
import com.bytedance.bdp.app.miniapp.pkg.config.AppConfigParser;
import com.bytedance.bdp.app.miniapp.pkg.config.PathConfig;
import com.bytedance.bdp.app.miniapp.pkg.plugin.PluginFileManager;
import com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.route.RouteService;
import com.ss.ttm.player.MediaPlayer;
import com.tt.miniapp.PluginManager;
import com.tt.miniapp.jsbridge.JscCoreService;
import com.tt.miniapp.page.AppbrandViewWindowRoot;
import com.tt.miniapp.report.pagetimeline.PageTimeline;
import com.tt.miniapp.report.pagetimeline.RouteType;
import com.tt.miniapp.stoploss.StopLossService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS142S1000000_11;
import kotlin.jvm.internal.ALambdaS145S1000000_11;
import kotlin.jvm.internal.ALambdaS230S1100000_11;
import kotlin.jvm.internal.ALambdaS331S0300000_11;
import kotlin.jvm.internal.ALambdaS587S0200000_11;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.ALambdaS998S0100000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class RouteServiceImpl extends RouteService {
    public final Lazy mJscService$delegate;
    public final Lazy mRouter$delegate;
    public final String needCancelNavigateToAnimation;

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    private final JscCoreService getMJscService() {
        return (JscCoreService) this.mJscService$delegate.getValue();
    }

    public final AppbrandViewWindowRoot getMRouter() {
        return (AppbrandViewWindowRoot) this.mRouter$delegate.getValue();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RouteServiceImpl(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.needCancelNavigateToAnimation = "needCancelNavigateToAnimation";
        this.mRouter$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(context, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME));
        this.mJscService$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(context, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR));
    }

    public final Chain<C483960Irf> pluginPathCheck(String str) {
        PathConfig pathConfig;
        String extend;
        String pagePath = AppConfigParser.getPagePath(str);
        AbsPkgSource absPkgSource = (AbsPkgSource) getAppContext().getService(AbsPkgSource.class);
        MiniAppFileDao miniAppFileDaoCache = absPkgSource.getMiniAppFileDaoCache();
        if (miniAppFileDaoCache == null) {
            return Chain.Companion.simple(null);
        }
        PluginManager.PluginEntry pluginEntryLJIILJJIL = miniAppFileDaoCache.metaInfo.LJIILJJIL(pagePath);
        if (pluginEntryLJIILJJIL != null) {
            return miniAppFileDaoCache.metaInfo.LJIILIIL(pluginEntryLJIILJJIL.id).map(new ALambdaS948S0100000_11(pluginEntryLJIILJJIL, MediaPlayer.MEDIA_PLAYER_OPTION_MODULE_ID)).certain(new ALambdaS998S0100000_11(pluginEntryLJIILJJIL, 49));
        }
        String pluginName = PluginFileManager.getPluginName(pagePath);
        if (pluginName != null) {
            return absPkgSource.loadPluginFileDaoAndConfig(pluginName).map(new ALambdaS142S1000000_11(pagePath, 49)).certain(new ALambdaS145S1000000_11(pluginName, 2));
        }
        AppConfig appConfigCache = absPkgSource.getAppConfigCache();
        if (appConfigCache != null && (pathConfig = appConfigCache.getPathConfig(pagePath)) != null && (extend = pathConfig.getExtend()) != null && extend.length() != 0) {
            return pluginPathCheck(extend);
        }
        return Chain.Companion.simple(null);
    }

    public final void checkRouteResult(C483960Irf c483960Irf, InterfaceC473120IaB interfaceC473120IaB) {
        if (c483960Irf != null) {
            if (interfaceC473120IaB != null) {
                interfaceC473120IaB.onFailed(c483960Irf);
            }
        } else {
            if (interfaceC473120IaB == null) {
                return;
            }
            interfaceC473120IaB.onSucceed();
        }
    }

    public final Chain<C483960Irf> handleStopLoss(String str, StopLossService.TriggerType triggerType) {
        StopLossService stopLossService = (StopLossService) getAppContext().getService(StopLossService.class);
        if (stopLossService.isStopLossByTriggerType(triggerType)) {
            BdpLogger.d("StopLossService", "route interrupt by stop loss");
            return Chain.Companion.simple(new C483960Irf(1009, "route cancel"));
        }
        return stopLossService.waitIfNeedShowStopLossPage(str, false, triggerType).map(new ALambdaS587S0200000_11(triggerType, this, 203));
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.route.RouteService
    public void navigateBack(int i, InterfaceC473120IaB callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        PageRouteParams pageRouteParamsCreate = PageRouteParams.Companion.create(RouteType.NavigateBack.INSTANCE, i);
        Chain<Throwable> chainWaitFirstRouteFinish = getMJscService().waitFirstRouteFinish();
        chainWaitFirstRouteFinish.runOnMain();
        chainWaitFirstRouteFinish.map(new ALambdaS331S0300000_11(this, callback, pageRouteParamsCreate, 155)).start();
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.route.RouteService
    public void reLaunch(String pageUrl, InterfaceC473120IaB callback) {
        MiniAppMetaInfo miniAppMetaInfo;
        Intrinsics.checkNotNullParameter(pageUrl, "pageUrl");
        Intrinsics.checkNotNullParameter(callback, "callback");
        MetaInfo metaInfo = getAppContext().getAppInfo().getMetaInfo();
        if ((metaInfo instanceof MiniAppMetaInfo) && (miniAppMetaInfo = (MiniAppMetaInfo) metaInfo) != null) {
            PageRouteParams pageRouteParamsCreate = PageRouteParams.Companion.create((RouteType) RouteType.ReLaunch.INSTANCE, pageUrl, miniAppMetaInfo, false);
            ((PageTimeline) getAppContext().getService(PageTimeline.class)).subPageRouteStart(pageRouteParamsCreate);
            Chain chainJoin = getMJscService().waitFirstRouteFinish().join(new ALambdaS230S1100000_11(this, pageUrl, 82)).join(new ALambdaS230S1100000_11(this, pageUrl, 83));
            chainJoin.runOnMain();
            chainJoin.map(new ALambdaS331S0300000_11(this, pageRouteParamsCreate, callback, 157)).start();
            return;
        }
        callback.onFailed(new C483960Irf(1011, "meta is null"));
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.route.RouteService
    public void switchTab(String pageUrl, InterfaceC473120IaB callback) {
        MiniAppMetaInfo miniAppMetaInfo;
        Intrinsics.checkNotNullParameter(pageUrl, "pageUrl");
        Intrinsics.checkNotNullParameter(callback, "callback");
        MetaInfo metaInfo = getAppContext().getAppInfo().getMetaInfo();
        if ((metaInfo instanceof MiniAppMetaInfo) && (miniAppMetaInfo = (MiniAppMetaInfo) metaInfo) != null) {
            PageRouteParams pageRouteParamsCreate = PageRouteParams.Companion.create((RouteType) RouteType.SwitchTab.INSTANCE, pageUrl, miniAppMetaInfo, false);
            ((PageTimeline) getAppContext().getService(PageTimeline.class)).subPageRouteStart(pageRouteParamsCreate);
            Chain chainJoin = getMJscService().waitFirstRouteFinish().join(new ALambdaS230S1100000_11(this, pageUrl, 86)).join(new ALambdaS230S1100000_11(this, pageUrl, 87));
            chainJoin.runOnMain();
            chainJoin.map(new ALambdaS331S0300000_11(this, pageRouteParamsCreate, callback, 159)).start();
            return;
        }
        callback.onFailed(new C483960Irf(1011, "meta is null"));
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.route.RouteService
    public void navigateTo(String pageUrl, boolean z, InterfaceC473120IaB callback) {
        MiniAppMetaInfo miniAppMetaInfo;
        Intrinsics.checkNotNullParameter(pageUrl, "pageUrl");
        Intrinsics.checkNotNullParameter(callback, "callback");
        MetaInfo metaInfo = getAppContext().getAppInfo().getMetaInfo();
        if ((metaInfo instanceof MiniAppMetaInfo) && (miniAppMetaInfo = (MiniAppMetaInfo) metaInfo) != null) {
            PageRouteParams pageRouteParamsCreate = PageRouteParams.Companion.create(RouteType.NavigateTo.INSTANCE, pageUrl, miniAppMetaInfo, z);
            ((PageTimeline) getAppContext().getService(PageTimeline.class)).subPageRouteStart(pageRouteParamsCreate);
            Chain chainJoin = getMJscService().waitFirstRouteFinish().join(new ALambdaS230S1100000_11(this, pageUrl, 80)).join(new ALambdaS230S1100000_11(this, pageUrl, 81));
            chainJoin.runOnMain();
            chainJoin.map(new ALambdaS331S0300000_11(this, pageRouteParamsCreate, callback, 156)).start();
            return;
        }
        callback.onFailed(new C483960Irf(1011, "meta is null"));
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.route.RouteService
    public void redirectTo(String pageUrl, boolean z, InterfaceC473120IaB callback) {
        MiniAppMetaInfo miniAppMetaInfo;
        Intrinsics.checkNotNullParameter(pageUrl, "pageUrl");
        Intrinsics.checkNotNullParameter(callback, "callback");
        MetaInfo metaInfo = getAppContext().getAppInfo().getMetaInfo();
        if ((metaInfo instanceof MiniAppMetaInfo) && (miniAppMetaInfo = (MiniAppMetaInfo) metaInfo) != null) {
            PageRouteParams pageRouteParamsCreate = PageRouteParams.Companion.create(RouteType.RedirectTo.INSTANCE, pageUrl, miniAppMetaInfo, z);
            ((PageTimeline) getAppContext().getService(PageTimeline.class)).subPageRouteStart(pageRouteParamsCreate);
            Chain chainJoin = getMJscService().waitFirstRouteFinish().join(new ALambdaS230S1100000_11(this, pageUrl, 84)).join(new ALambdaS230S1100000_11(this, pageUrl, 85));
            chainJoin.runOnMain();
            chainJoin.map(new ALambdaS331S0300000_11(this, pageRouteParamsCreate, callback, 158)).start();
            return;
        }
        callback.onFailed(new C483960Irf(1011, "meta is null"));
    }
}
