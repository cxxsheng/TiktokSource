package com.tt.miniapp.report.usability;

import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.render.renderer.base.BaseRenderView;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.WebViewManager;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import com.tt.miniapp.page.AppbrandSinglePage;
import com.tt.miniapp.report.usability.model.DiagnoseType;
import com.tt.miniapp.report.usability.model.UsabilityReportSettings;
import com.tt.miniapp.settings.data.MiniAppSettingsHelper;
import com.tt.miniapp.view.webcore.BaseWebView;
import com.tt.miniapp.view.webcore.NativeNestWebView;
import com.tt.miniapp.view.webcore.NativeNestWebViewLoadBase;
import com.tt.miniapp.view.webcore.NestWebView;
import com.tt.miniapphost.util.JsonBuilder;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class UsabilityReportService extends ContextService<BdpAppContext> {
    public final UsabilityReportSettings setting;

    public final long getMinPageStayDuration() {
        return this.setting.getMinStayDuration();
    }

    public final boolean isEnabled() {
        return this.setting.isEnable();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UsabilityReportService(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.setting = new UsabilityReportSettings(MiniAppSettingsHelper.getSettings("bdp_stability_config"));
    }

    public final void collectAndReportMessages(AppbrandSinglePage appbrandSinglePage, DiagnoseType type, String st) {
        BaseWebView webView;
        NestWebView nestWebView;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(st, "st");
        if (appbrandSinglePage == null || !isEnabled()) {
            return;
        }
        BaseRenderView renderView = appbrandSinglePage.getRenderView();
        if (!(renderView instanceof NativeNestWebView)) {
            return;
        }
        NativeNestWebViewLoadBase nativeNestWebViewLoadBase = (NativeNestWebViewLoadBase) renderView;
        int webViewId = nativeNestWebViewLoadBase.getWebViewId();
        JsonBuilder jsonBuilder = new JsonBuilder();
        jsonBuilder.put("type", type.toString());
        jsonBuilder.put("routeId", nativeNestWebViewLoadBase.getRouteId());
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jsonBuilder.build());
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "JsonBuilder().put(\"type\"…uteId).build().toString()");
        ((JsRuntimeService) getAppContext().getService(JsRuntimeService.class)).sendMsgToJsCore("onFrontCollectPoint", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        WebViewManager.IRender render = ((WebViewManager) getAppContext().getService(WebViewManager.class)).getRender(webViewId);
        if (render != null) {
            webView = render.getWebView();
        } else {
            webView = null;
        }
        if ((webView instanceof NestWebView) && (nestWebView = (NestWebView) webView) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ttJSBridge.subscribeHandler('");
            sb.append("onFrontCollectPoint");
            sb.append("',");
            sb.append(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            sb.append(')');
            nestWebView.forceEvaluateJavascript(StringBuilderCache.release(sb), true, null);
        }
    }
}
