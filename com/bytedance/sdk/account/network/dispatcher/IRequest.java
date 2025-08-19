package com.bytedance.sdk.account.network.dispatcher;

/* loaded from: classes13.dex */
public interface IRequest {

    public enum Priority {
        LOW,
        NORMAL,
        HIGH,
        IMMEDIATE
    }

    Priority getPriority();

    int getSequence();
}
