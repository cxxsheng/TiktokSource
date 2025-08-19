package com.bytedance.frameworks.baselib.network.dispatcher;

/* loaded from: classes36.dex */
public interface IRequest {

    public enum Priority {
        LOWEST,
        LOW,
        NORMAL,
        HIGH,
        IMMEDIATE
    }

    Priority getPriority();

    int getSequence();
}
