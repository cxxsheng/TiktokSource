package com.bytedance.lynx.webview.bean;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes41.dex */
public enum LoadType {
    SYSTEMWEBVIEW("SystemWebView"),
    TTWEBVIEW("TTWebView");

    public String mTypeName;

    public String getName() {
        return this.mTypeName;
    }

    public static LoadType getLoadTypeByValue(String str) {
        if (str.equals("SystemWebView")) {
            return SYSTEMWEBVIEW;
        }
        if (str.equals("TTWebView")) {
            return TTWEBVIEW;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Incorrect load type ");
        sb.append(str);
        throw new RuntimeException(StringBuilderCache.release(sb));
    }

    LoadType(String str) {
        this.mTypeName = str;
    }
}
