package com.tt.miniapp.util;

import android.os.Build;
import android.webkit.WebSettings;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.render.renderer.webview.TTWebViewConfig;
import com.bytedance.unisus.uniservice.base_bundle.IBaseBundleVersionInfo;
import kotlin.Lazy;

/* loaded from: classes4.dex */
public class AppbrandWebSettingsUtil {
    public static void setDomStorageEnabled(WebSettings webSettings) {
        webSettings.setDomStorageEnabled(true);
    }

    public static void enableZoomSupport(WebSettings webSettings) {
        webSettings.setSupportZoom(true);
        webSettings.setLoadWithOverviewMode(true);
        webSettings.setBuiltInZoomControls(true);
        webSettings.setUseWideViewPort(true);
    }

    public static void setSafeBrowsingEnable(WebSettings webSettings) {
        if (Build.VERSION.SDK_INT < 26 || ProcessUtils.isMainProcess()) {
            return;
        }
        Lazy lazy = TTWebViewConfig.LIZ;
        webSettings.setSafeBrowsingEnabled(((Boolean) TTWebViewConfig.LIZLLL.getValue()).booleanValue());
    }

    public static void setDefaultSetting(IBaseBundleVersionInfo iBaseBundleVersionInfo, WebSettings webSettings) {
        webSettings.setJavaScriptEnabled(true);
        webSettings.setDisplayZoomControls(false);
        webSettings.setAllowContentAccess(true);
        webSettings.setSupportZoom(false);
        webSettings.setBuiltInZoomControls(false);
        GlobalProxyLancet.com_bytedance_ies_security_lancet_web_WebViewCSRFLancet_setUserAgentString(webSettings, ToolUtils.getCustomUA(iBaseBundleVersionInfo));
        webSettings.setSavePassword(false);
        webSettings.setPluginState(WebSettings.PluginState.ON);
        webSettings.setCacheMode(-1);
        webSettings.setGeolocationEnabled(true);
        webSettings.setAllowFileAccess(true);
        webSettings.setDatabaseEnabled(true);
        webSettings.setAllowFileAccessFromFileURLs(false);
        webSettings.setAllowUniversalAccessFromFileURLs(false);
        webSettings.setDefaultTextEncodingName("utf-8");
        webSettings.setTextZoom(100);
        webSettings.setMixedContentMode(0);
    }
}
