package com.tt.miniapp.component.nativeview;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.WebViewManager;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.component.nativeview.NativeComponentService;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import com.tt.miniapp.page.AppbrandSinglePage;
import com.tt.miniapp.view.webcore.AbsoluteLayout;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class BaseAppComponent extends BaseNativeComponent<WebViewManager.IRender, AbsoluteLayout, AppbrandSinglePage> {
    public final MiniAppContext miniAppContext;
    public NativeComponentService.RenderType renderType;

    @Override // com.tt.miniapp.component.nativeview.BaseNativeComponent
    public BdpAppContext getBdpAppContext() {
        return this.miniAppContext;
    }

    public final MiniAppContext getMiniAppContext() {
        return this.miniAppContext;
    }

    public final NativeComponentService.RenderType getRenderType() {
        return this.renderType;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // com.tt.miniapp.component.nativeview.BaseNativeComponent
    public AppbrandSinglePage getPage() {
        WebViewManager.IRender webViewRuntime = getWebViewRuntime();
        if (webViewRuntime != null) {
            return webViewRuntime.getPage();
        }
        return null;
    }

    public final void setRenderType(NativeComponentService.RenderType renderType) {
        this.renderType = renderType;
    }

    public BaseAppComponent(MiniAppContext miniAppContext) {
        Intrinsics.checkNotNullParameter(miniAppContext, "miniAppContext");
        this.miniAppContext = miniAppContext;
    }

    public final void publicNativeViewRenderToWebView(NativeViewRenderParams params) {
        Intrinsics.checkNotNullParameter(params, "params");
        publishEventToWebView("onNativeViewRender", params.toJsonString());
    }

    public final void reattach(WebViewManager.IRender hostWebView) {
        Intrinsics.checkNotNullParameter(hostWebView, "hostWebView");
        setWebViewRuntime(hostWebView);
    }

    @Override // com.tt.miniapp.component.nativeview.BaseNativeComponent
    public void attach(WebViewManager.IRender hostWebView) {
        Intrinsics.checkNotNullParameter(hostWebView, "hostWebView");
        if (getWebViewRuntime() == null) {
            setWebViewRuntime(hostWebView);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("already attached to webId:");
        WebViewManager.IRender webViewRuntime = getWebViewRuntime();
        Intrinsics.checkNotNull(webViewRuntime);
        sb.append(webViewRuntime.getWebViewId());
        sb.append(", can't reattach to webId:");
        sb.append(hostWebView.getWebViewId());
        DebugUtil.logOrThrow("BaseNativeComponent", StringBuilderCache.release(sb));
    }

    @Override // com.tt.miniapp.component.nativeview.BaseNativeComponent
    public void publishEventToJsc(String event, String args) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(args, "args");
        ((JsRuntimeService) this.miniAppContext.getService(JsRuntimeService.class)).sendMsgToJsCore(event, args, getWebViewId());
    }

    public final void publishEventToJscAndWebView(String event, String args) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(args, "args");
        ((JsRuntimeService) this.miniAppContext.getService(JsRuntimeService.class)).sendMsgToJsCore(event, args, getWebViewId());
        ((WebViewManager) this.miniAppContext.getService(WebViewManager.class)).publish(getWebViewId(), event, args);
    }

    @Override // com.tt.miniapp.component.nativeview.BaseNativeComponent
    public void publishEventToWebView(String event, String args) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(args, "args");
        if (DebugUtil.DEBUG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("event: ");
            sb.append(event);
            sb.append(" args: ");
            sb.append(args);
            BdpLogger.i("BaseNativeComponent", StringBuilderCache.release(sb));
        }
        ((WebViewManager) this.miniAppContext.getService(WebViewManager.class)).publish(getWebViewId(), event, args);
    }
}
