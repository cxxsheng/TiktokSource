package com.bytedance.retrofit2.client;

/* loaded from: classes21.dex */
public interface SsCall {
    void cancel();

    Response execute();

    Request getRequest();

    boolean setThrottleNetSpeed(long j);
}
