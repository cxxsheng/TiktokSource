package com.bytedance.sdk.openadsdk;

/* loaded from: classes50.dex */
public class CSJAdError {
    public String fo;
    public int yv;

    public int getCode() {
        return this.yv;
    }

    public String getMsg() {
        return this.fo;
    }

    public CSJAdError(int i, String str) {
        this.yv = i;
        this.fo = str == null ? "" : str;
    }
}
