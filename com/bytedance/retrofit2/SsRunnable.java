package com.bytedance.retrofit2;

/* loaded from: classes36.dex */
public interface SsRunnable extends Runnable {
    int getRequestDelayTime();

    RetrofitMetrics getRetrofitMetrics();

    boolean isStreaming();

    int priority();
}
