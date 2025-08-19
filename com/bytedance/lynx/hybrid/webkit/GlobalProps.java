package com.bytedance.lynx.hybrid.webkit;

import android.webkit.JavascriptInterface;

/* loaded from: classes26.dex */
public final class GlobalProps {
    public String LIZ;

    @JavascriptInterface
    public final String getGlobalProps() {
        String str = this.LIZ;
        if (str == null) {
            return "";
        }
        return str;
    }
}
