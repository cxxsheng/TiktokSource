package com.tt.miniapphost.process.data;

/* loaded from: classes4.dex */
public class CallerProcess {
    public final int mCallerProcessCallbackId;
    public final String mCallerProcessIdentify;

    public int getCallerProcessCallbackId() {
        return this.mCallerProcessCallbackId;
    }

    public String getCallerProcessIdentify() {
        return this.mCallerProcessIdentify;
    }

    public CallerProcess(String str, int i) {
        this.mCallerProcessIdentify = str;
        this.mCallerProcessCallbackId = i;
    }
}
