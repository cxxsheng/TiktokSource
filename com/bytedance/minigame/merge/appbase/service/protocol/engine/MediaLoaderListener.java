package com.bytedance.minigame.merge.appbase.service.protocol.engine;

/* loaded from: classes4.dex */
public interface MediaLoaderListener {

    public interface Responder {
        void onResponse(boolean z);
    }

    void onRequest(boolean z, boolean z2, Responder responder);
}
