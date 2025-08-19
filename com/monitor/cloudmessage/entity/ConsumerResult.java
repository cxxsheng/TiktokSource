package com.monitor.cloudmessage.entity;

import java.util.HashMap;

/* loaded from: classes3.dex */
public class ConsumerResult {
    public String mErrMsg;
    public boolean mIsSuccess;
    public HashMap<String, String> specificParams;

    public String getErrMsg() {
        return this.mErrMsg;
    }

    public HashMap<String, String> getSpecificParams() {
        return this.specificParams;
    }

    public boolean isSuccess() {
        return this.mIsSuccess;
    }

    public static ConsumerResult build(boolean z, String str, HashMap<String, String> map) {
        return new ConsumerResult(z, str, map);
    }

    public ConsumerResult(boolean z, String str, HashMap<String, String> map) {
        this.mIsSuccess = z;
        this.mErrMsg = str;
        this.specificParams = map;
    }
}
