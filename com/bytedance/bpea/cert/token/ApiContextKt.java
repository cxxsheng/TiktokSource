package com.bytedance.bpea.cert.token;

/* loaded from: classes21.dex */
public final class ApiContextKt {
    public static final boolean isOutOfDate(ApiContext apiContext) {
        if (System.currentTimeMillis() > apiContext.getEndTime()) {
            return true;
        }
        return false;
    }
}
