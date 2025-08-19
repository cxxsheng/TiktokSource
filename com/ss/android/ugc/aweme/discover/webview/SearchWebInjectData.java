package com.ss.android.ugc.aweme.discover.webview;

import android.webkit.JavascriptInterface;

/* loaded from: classes15.dex */
public final class SearchWebInjectData {
    public String LIZ = "{}";
    public String LIZIZ = "{}";

    @JavascriptInterface
    public final String getExtraData() {
        return this.LIZIZ;
    }

    @JavascriptInterface
    public final String getRawData() {
        return this.LIZ;
    }
}
