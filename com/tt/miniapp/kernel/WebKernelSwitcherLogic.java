package com.tt.miniapp.kernel;

import X.InterfaceC473120IaB;
import com.bytedance.bdp.app.miniapp.pkg.base.AbsPkgSource;
import com.bytedance.bdp.app.miniapp.pkg.config.AppConfig;
import com.bytedance.bdp.app.miniapp.render.renderer.webview.TTWebViewService;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.service.protocol.launch.LaunchAppService;
import com.bytedance.bdp.appbase.service.protocol.route.RouteService;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.base.route.PageRouteParams;
import com.tt.miniapp.component.nativeview.BaseAppComponent;
import com.tt.miniapp.component.nativeview.NativeComponentService;
import com.tt.miniapp.report.pagetimeline.PageTimeline;
import com.tt.miniapp.util.PageUtil;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class WebKernelSwitcherLogic {
    public final MiniAppContext appContext;
    public TTWebLoadingListener listener;
    public static final Companion Companion = new Companion();
    public static final ExperimentGroup experimentGroup = ExperimentGroup.TIP_AND_DIALOG;
    public static final Lazy<Boolean> openLoadingPageOptimize$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(551));
    public static final Lazy<Long> maxWaitingTime$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(550));
    public static final Lazy<Long> predictDecideTime$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(553));
    public static final Lazy<Integer> predictDecidePercent$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(552));
    public static final Lazy<JSONObject> config$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(549));
    public static final NativeComponentService.NativeComponent[] arrayImportantComponent = {NativeComponentService.NativeComponent.VIDEO, NativeComponentService.NativeComponent.MAP, NativeComponentService.NativeComponent.RTC_ROOM, NativeComponentService.NativeComponent.LIVE_PLAYER, NativeComponentService.NativeComponent.CAMERA, NativeComponentService.NativeComponent.LYNX_VIEW};

    public enum ExperimentGroup {
        NONE,
        TIP_AND_DIALOG,
        ONLY_DIALOG,
        TIP_AND_DIALOG_V2
    }

    public interface TTWebLoadingListener {
        void onLoadFailed(int i, String str);

        void onLoadStarted();

        void onLoadSucceed();

        void onProgressChanged(int i);
    }

    public static final class Companion {
        public final ExperimentGroup getExperimentGroup() {
            return WebKernelSwitcherLogic.experimentGroup;
        }

        public final JSONObject getConfig() {
            return WebKernelSwitcherLogic.config$delegate.getValue();
        }

        public final long getMaxWaitingTime() {
            return WebKernelSwitcherLogic.maxWaitingTime$delegate.getValue().longValue();
        }

        public final boolean getOpenLoadingPageOptimize() {
            return WebKernelSwitcherLogic.openLoadingPageOptimize$delegate.getValue().booleanValue();
        }

        public final int getPredictDecidePercent() {
            return WebKernelSwitcherLogic.predictDecidePercent$delegate.getValue().intValue();
        }

        public final long getPredictDecideTime() {
            return WebKernelSwitcherLogic.predictDecideTime$delegate.getValue().longValue();
        }

        public final boolean isVideoComponent(BaseAppComponent component) {
            Intrinsics.checkNotNullParameter(component, "component");
            return Intrinsics.areEqual(component.getComponentName(), NativeComponentService.NativeComponent.VIDEO.getComponentName());
        }

        public final boolean isImportantComponent(BaseAppComponent component) {
            Intrinsics.checkNotNullParameter(component, "component");
            for (NativeComponentService.NativeComponent nativeComponent : WebKernelSwitcherLogic.arrayImportantComponent) {
                if (Intrinsics.areEqual(nativeComponent.getComponentName(), component.getComponentName())) {
                    return true;
                }
            }
            return false;
        }

        public final boolean isContainVideoComponent(MiniAppContext appContext, int i) {
            Intrinsics.checkNotNullParameter(appContext, "appContext");
            boolean zIsContainsComponent = ((NativeComponentService) appContext.getService(NativeComponentService.class)).isContainsComponent(i, new NativeComponentService.NativeComponent[]{NativeComponentService.NativeComponent.VIDEO});
            StringBuilder sb = StringBuilderCache.get();
            sb.append("isContainVideoComponent: ");
            sb.append(zIsContainsComponent);
            BdpLogger.i("WebKernelSwitcherLogic", StringBuilderCache.release(sb));
            return zIsContainsComponent;
        }

        public final boolean isContainsImportantComponent(MiniAppContext appContext, int i) {
            Intrinsics.checkNotNullParameter(appContext, "appContext");
            boolean zIsContainsComponent = ((NativeComponentService) appContext.getService(NativeComponentService.class)).isContainsComponent(i, WebKernelSwitcherLogic.arrayImportantComponent);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("isContainsImportantComponent: ");
            sb.append(zIsContainsComponent);
            BdpLogger.i("WebKernelSwitcherLogic", StringBuilderCache.release(sb));
            return zIsContainsComponent;
        }
    }

    public final void onDestroy() {
        TTWebLoadingListener tTWebLoadingListener = this.listener;
        if (tTWebLoadingListener != null) {
            ((TTWebViewService) this.appContext.getService(TTWebViewService.class)).unregisterTTWebViewDownloadListener(tTWebLoadingListener);
        }
    }

    public WebKernelSwitcherLogic(MiniAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.appContext = appContext;
    }

    public final void registerTTWebLoadingListener(TTWebLoadingListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        TTWebLoadingListener tTWebLoadingListener = this.listener;
        if (tTWebLoadingListener != null) {
            ((TTWebViewService) this.appContext.getService(TTWebViewService.class)).unregisterTTWebViewDownloadListener(tTWebLoadingListener);
        }
        this.listener = listener;
        ((TTWebViewService) this.appContext.getService(TTWebViewService.class)).registerTTWebViewDownloadListener(listener);
    }

    public final void restartPageOrMiniApp(MiniAppContext appContext, PageRouteParams pageRouteParams) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        if (pageRouteParams == null || (str = pageRouteParams.url) == null) {
            str = "";
        }
        AppConfig appConfigCache = ((AbsPkgSource) appContext.getService(AbsPkgSource.class)).getAppConfigCache(str);
        boolean zIsTabPage = PageUtil.isTabPage(str, appConfigCache);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("restartPageOrMiniApp isTabPage: ");
        sb.append(zIsTabPage);
        BdpLogger.i("WebKernelSwitcherLogic", StringBuilderCache.release(sb));
        SwitcherReporter.INSTANCE.reportTTWebViewResult(appContext, 1, 0, "");
        PageTimeline pageTimeline = (PageTimeline) appContext.getService(PageTimeline.class);
        if (pageRouteParams != null) {
            str2 = pageRouteParams.routeId;
        } else {
            str2 = null;
        }
        pageTimeline.willRestart(str2, "ttweb");
        if (!zIsTabPage && PageUtil.isPageValidate(appConfigCache, str)) {
            ((RouteService) appContext.getService(RouteService.class)).redirectTo(str, false, new InterfaceC473120IaB() { // from class: X.0JPg
                @Override // X.InterfaceC473120IaB
                public final void onFailed(C483960Irf error) {
                    Intrinsics.checkNotNullParameter(error, "error");
                }

                @Override // X.InterfaceC473120IaB
                public final void onSucceed() {
                }
            });
        } else {
            ((LaunchAppService) appContext.getService(LaunchAppService.class)).restartAppNew(true, "ttweb");
        }
    }
}
