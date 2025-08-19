package com.bytedance.unisus.uniservice.trace;

/* loaded from: classes4.dex */
public abstract class UnisusTraceService {
    private final native void initTraceNative();

    public abstract Object getTraceContext();

    public abstract void onTaskBegin(String str, Object obj);

    public abstract void onTaskEnd();

    public UnisusTraceService() {
        initTraceNative();
    }
}
