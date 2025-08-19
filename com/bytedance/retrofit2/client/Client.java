package com.bytedance.retrofit2.client;

/* loaded from: classes21.dex */
public interface Client {

    public interface Provider {
        Client get();
    }

    SsCall newSsCall(Request request);
}
