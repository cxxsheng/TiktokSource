package com.lynx.tasm.component;

/* loaded from: classes26.dex */
public interface DynamicComponentFetcher {

    public interface LoadedHandler {
        void onComponentLoaded(byte[] bArr, Throwable th);
    }

    void loadDynamicComponent(String str, LoadedHandler loadedHandler);
}
