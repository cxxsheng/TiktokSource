package com.bytedance.ies.security.lancet.web;

import X.C0WN4;
import android.text.TextUtils;
import android.webkit.WebView;
import com.bytedance.ies.security.settings.MultiPlatformSafeSettings;
import com.bytedance.ies.security.web.safe.SecLinkProcessorStub;
import com.ss.android.ugc.aweme.bullet.experiments.HostLancetType;
import java.util.Map;
import me.ele.lancet.base.Origin;
import me.ele.lancet.base.This;

/* loaded from: classes14.dex */
public class SecLinkLancet {
    public void goBack() {
        if (C0WN4.LIZIZ((WebView) This.get(), HostLancetType.SecLinkLancet)) {
            Origin.callVoid();
            return;
        }
        if (!MultiPlatformSafeSettings.INSTANCE.enableMultiPlatform()) {
            System.nanoTime();
            boolean zGoBack = SecLinkProcessorStub.INSTANCE.goBack((WebView) This.get());
            System.nanoTime();
            if (zGoBack) {
                return;
            }
        }
        Origin.callVoid();
    }

    public boolean canGoBack() {
        if (C0WN4.LIZIZ((WebView) This.get(), HostLancetType.SecLinkLancet)) {
            return ((Boolean) Origin.call()).booleanValue();
        }
        if (!MultiPlatformSafeSettings.INSTANCE.enableMultiPlatform()) {
            System.nanoTime();
            boolean zCanGoBack = SecLinkProcessorStub.INSTANCE.canGoBack((WebView) This.get());
            System.nanoTime();
            if (((Boolean) Origin.call()).booleanValue() && zCanGoBack) {
                return true;
            }
            return false;
        }
        return ((Boolean) Origin.call()).booleanValue();
    }

    public void loadUrl(String str) {
        if (C0WN4.LIZIZ((WebView) This.get(), HostLancetType.SecLinkLancet)) {
            Origin.callVoid();
            return;
        }
        if (!MultiPlatformSafeSettings.INSTANCE.enableMultiPlatform()) {
            System.nanoTime();
            String strOnLoadUrl = SecLinkProcessorStub.INSTANCE.onLoadUrl((WebView) This.get(), str);
            System.nanoTime();
            TextUtils.isEmpty(strOnLoadUrl);
        }
        Origin.callVoid();
    }

    public void loadUrl(String str, Map<String, String> map) {
        if (C0WN4.LIZIZ((WebView) This.get(), HostLancetType.SecLinkLancet)) {
            Origin.callVoid();
            return;
        }
        if (!MultiPlatformSafeSettings.INSTANCE.enableMultiPlatform()) {
            System.nanoTime();
            String strOnLoadUrl = SecLinkProcessorStub.INSTANCE.onLoadUrl((WebView) This.get(), str);
            System.nanoTime();
            TextUtils.isEmpty(strOnLoadUrl);
        }
        Origin.callVoid();
    }

    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        if (C0WN4.LIZIZ(webView, HostLancetType.SecLinkLancet)) {
            return ((Boolean) Origin.call()).booleanValue();
        }
        if (!MultiPlatformSafeSettings.INSTANCE.enableMultiPlatform()) {
            System.nanoTime();
            boolean zShouldOverrideUrlLoading = SecLinkProcessorStub.INSTANCE.shouldOverrideUrlLoading(webView, str);
            System.nanoTime();
            if (zShouldOverrideUrlLoading) {
                return true;
            }
        }
        return ((Boolean) Origin.call()).booleanValue();
    }
}
