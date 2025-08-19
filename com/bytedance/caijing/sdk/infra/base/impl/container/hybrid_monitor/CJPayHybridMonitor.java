package com.bytedance.caijing.sdk.infra.base.impl.container.hybrid_monitor;

import android.view.View;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.bytedance.android.monitorV2.webview.IWebViewMonitorHelper;
import com.bytedance.android.monitorV2.webview.WebViewMonitorHelper;
import com.bytedance.android.monitorV2.webview.base.IWebBlankCallback;
import com.bytedance.caijing.sdk.infra.base.api.alog.ALogService;
import com.bytedance.caijing.sdk.infra.base.api.container.webMonitor.ICJPayWebViewMonitorHelper;
import com.bytedance.caijing.sdk.infra.base.core.di.CJServiceManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class CJPayHybridMonitor implements ICJPayWebViewMonitorHelper {
    public static final HashMap<Integer, Boolean> b;
    public final ALogService a = (ALogService) CJServiceManager.INSTANCE.getService(ALogService.class);

    public static final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        public Companion() {
        }
    }

    static {
        new Companion(0);
        b = new HashMap<>();
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.container.webMonitor.ICJPayWebViewMonitorHelper
    public final void goBack(WebView webView) {
        if (!LIZ(webView)) {
            return;
        }
        WebViewMonitorHelper.getInstance().goBack(webView);
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.container.webMonitor.ICJPayWebViewMonitorHelper
    public final void onAttachedToWindow(WebView webView) {
        if (!LIZ(webView)) {
            return;
        }
        WebViewMonitorHelper.getInstance().onAttachedToWindow(webView);
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.container.webMonitor.ICJPayWebViewMonitorHelper
    public final void reload(WebView webView) {
        if (!LIZ(webView)) {
            return;
        }
        WebViewMonitorHelper.getInstance().reload(webView);
    }

    public static boolean LIZ(WebView webView) {
        int iHashCode;
        if (webView != null) {
            iHashCode = webView.hashCode();
        } else {
            iHashCode = 0;
        }
        return Intrinsics.areEqual(b.get(Integer.valueOf(iHashCode)), Boolean.TRUE);
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.container.webMonitor.ICJPayWebViewMonitorHelper
    public final void destroy(WebView webView) {
        if (!LIZ(webView)) {
            return;
        }
        if (webView != null) {
            b.remove(Integer.valueOf(webView.hashCode()));
        }
        WebViewMonitorHelper.getInstance().destroy(webView);
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.container.webMonitor.ICJPayWebViewMonitorHelper
    public final void onLoadUrl(WebView webView, String str) {
        if (!LIZ(webView)) {
            return;
        }
        WebViewMonitorHelper.getInstance().onLoadUrl(webView, str);
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.container.webMonitor.ICJPayWebViewMonitorHelper
    public final void onPageFinished(WebView webView, String str) {
        if (!LIZ(webView)) {
            return;
        }
        WebViewMonitorHelper.getInstance().onPageFinished(webView, str);
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.container.webMonitor.ICJPayWebViewMonitorHelper
    public final void onPageStarted(WebView webView, String str) {
        if (!LIZ(webView)) {
            return;
        }
        WebViewMonitorHelper.getInstance().onPageStarted(webView, str);
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.container.webMonitor.ICJPayWebViewMonitorHelper
    public final void onProgressChanged(WebView webView, Integer num) {
        int iIntValue;
        if (!LIZ(webView)) {
            return;
        }
        IWebViewMonitorHelper webViewMonitorHelper = WebViewMonitorHelper.getInstance();
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        webViewMonitorHelper.onProgressChanged(webView, iIntValue);
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.container.webMonitor.ICJPayWebViewMonitorHelper
    public final void handleViewCreate(WebView webView, boolean z) {
        if (webView == null) {
            return;
        }
        b.put(Integer.valueOf(webView.hashCode()), Boolean.valueOf(z));
        if (!LIZ(webView)) {
            return;
        }
        IWebViewMonitorHelper webViewMonitorHelper = WebViewMonitorHelper.getInstance();
        IWebViewMonitorHelper.Config configBuildConfig = WebViewMonitorHelper.getInstance().buildConfig();
        configBuildConfig.setIsNeedMonitor(true);
        configBuildConfig.setWebViewObjKeys(webView);
        configBuildConfig.setBid("cjpay_webview");
        configBuildConfig.setBlankDetectCallback(new IWebBlankCallback() { // from class: com.bytedance.caijing.sdk.infra.base.impl.container.hybrid_monitor.CJPayHybridMonitor$buildConfig$1$1
            @Override // com.bytedance.android.monitorV2.webview.base.IWebBlankCallback
            public final void onDetectCost(View view, long j) {
                ALogService aLogService = this.LIZ.a;
                if (aLogService != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onDetectCost() called with: view = ");
                    sb.append(view);
                    sb.append(", costTime = ");
                    sb.append(j);
                    aLogService.i("WebActivity", StringBuilderCache.release(sb));
                }
            }

            @Override // com.bytedance.android.monitorV2.webview.base.IWebBlankCallback
            public final void onDetectResult(View view, int i) {
                String str;
                if (i != 1) {
                    if (i != 2) {
                        str = "DETECT_FAIL";
                    } else {
                        str = "NORMAL_SCREEN";
                    }
                } else {
                    str = "BLANK_SCREEN";
                }
                ALogService aLogService = this.LIZ.a;
                if (aLogService != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onDetectResult() called with: view = ");
                    sb.append(view);
                    sb.append(", blankState = ");
                    sb.append(i);
                    sb.append(", blankMsg = ");
                    sb.append(str);
                    aLogService.i("CJPayHybridMonitor", StringBuilderCache.release(sb));
                }
            }
        });
        webViewMonitorHelper.addConfig(configBuildConfig);
        WebViewMonitorHelper.getInstance().handleViewCreate(webView);
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.container.webMonitor.ICJPayWebViewMonitorHelper
    public final void handleRequestError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        if (!LIZ(webView)) {
            return;
        }
        WebViewMonitorHelper.getInstance().handleRequestError(webView, webResourceRequest, webResourceError);
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.container.webMonitor.ICJPayWebViewMonitorHelper
    public final void handleRequestHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        if (!LIZ(webView)) {
            return;
        }
        WebViewMonitorHelper.getInstance().handleRequestHttpError(webView, webResourceRequest, webResourceResponse);
    }

    @Override // com.bytedance.caijing.sdk.infra.base.api.container.webMonitor.ICJPayWebViewMonitorHelper
    public final void handleRequestError(WebView webView, Integer num, String str, String str2) {
        int iIntValue;
        if (!LIZ(webView)) {
            return;
        }
        IWebViewMonitorHelper webViewMonitorHelper = WebViewMonitorHelper.getInstance();
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        webViewMonitorHelper.handleRequestError(webView, iIntValue, str, str2);
    }
}
