package com.bytedance.ies.bullet.service.webkit;

import android.webkit.JavascriptInterface;

/* loaded from: classes26.dex */
public final class InjectData {
    public volatile String LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public InjectData() {
        this(null, 7);
    }

    @JavascriptInterface
    public final String getGlobalProps() {
        String str = this.LIZ;
        if (str == null) {
            return "{}";
        }
        return str;
    }

    @JavascriptInterface
    public final String getInitialProps() {
        String str = this.LIZIZ;
        if (str == null) {
            return "{}";
        }
        return str;
    }

    @JavascriptInterface
    public final String getInjectInitData() {
        String str = this.LIZJ;
        if (str == null) {
            return "{}";
        }
        return str;
    }

    public /* synthetic */ InjectData(String str, int i) {
        this((i & 1) != 0 ? null : str, null, null);
    }

    public InjectData(String str, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
    }
}
