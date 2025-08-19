package com.bytedance.ies.security.lancet.web;

import X.C0WN4;
import android.text.TextUtils;
import android.webkit.WebView;
import com.bytedance.ies.security.SecurityServiceImpl;
import com.ss.android.ugc.aweme.bullet.experiments.HostLancetType;
import java.util.Map;
import me.ele.lancet.base.Origin;
import me.ele.lancet.base.This;

/* loaded from: classes14.dex */
public class WebViewLancet {
    public void loadUrl(String str) {
        if (C0WN4.LIZIZ((WebView) This.get(), HostLancetType.SecWebViewLancet)) {
            Origin.callVoid();
        } else {
            TextUtils.isEmpty(SecurityServiceImpl.LJIIIIZZ().businessLegacyMonitorProcessor().onLoadUrl((WebView) This.get(), str));
            Origin.callVoid();
        }
    }

    public void loadUrl(String str, Map<String, String> map) {
        if (C0WN4.LIZIZ((WebView) This.get(), HostLancetType.SecWebViewLancet)) {
            Origin.callVoid();
        } else {
            TextUtils.isEmpty(SecurityServiceImpl.LJIIIIZZ().businessLegacyMonitorProcessor().onLoadUrl((WebView) This.get(), str));
            Origin.callVoid();
        }
    }
}
