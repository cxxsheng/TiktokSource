package com.bytedance.lynx.hybrid.base;

import X.InterfaceC1563770qge;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.bytedance.lynx.hybrid.param.RuntimeInfo;

/* loaded from: classes26.dex */
public class BaseInfoConfig extends RuntimeInfo {
    public final String appId;
    public final String appVersion;
    public final String did;
    public final boolean isDebug;
    public final String region;

    public String applyAppendCommonParamsUrl(String str) {
        return str;
    }

    public boolean applyCommonShouldOverrideUrl(WebView webView, String str) {
        return false;
    }

    public String applyGlobalLoadUrl(String str) {
        return str;
    }

    public void applyGlobalSettings(WebSettings webSettings, WebView webView) {
    }

    public InterfaceC1563770qge getWebViewNavigationServiceProtocol() {
        return null;
    }

    public final String getAppId() {
        return this.appId;
    }

    public final String getAppVersion() {
        return this.appVersion;
    }

    public final String getDid() {
        return this.did;
    }

    public final String getRegion() {
        return this.region;
    }

    public final boolean isDebug() {
        return this.isDebug;
    }

    public BaseInfoConfig(String str, String str2, String str3, String str4, boolean z) {
        this.region = str;
        this.appId = str2;
        this.appVersion = str3;
        this.did = str4;
        this.isDebug = z;
    }
}
