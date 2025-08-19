package com.lynx.tasm.provider;

import com.lynx.tasm.base.TraceEvent;
import com.lynx.tasm.component.DynamicComponentFetcher;

/* loaded from: classes26.dex */
public class LynxExternalResourceFetcherWrapper {
    public DynamicComponentFetcher mDynamicComponentFetcher;
    public LynxResourceServiceProvider mLynxServiceProvider;

    public interface LoadedHandler {
        void onLoaded(byte[] bArr, Throwable th);
    }

    public LynxExternalResourceFetcherWrapper(DynamicComponentFetcher dynamicComponentFetcher) {
        this.mDynamicComponentFetcher = dynamicComponentFetcher;
    }

    public boolean fetchResourceWithDynamicComponentFetcher(String str, final LoadedHandler loadedHandler) {
        if (this.mDynamicComponentFetcher != null) {
            TraceEvent.beginSection("Using DynamicComponentFetcher");
            this.mDynamicComponentFetcher.loadDynamicComponent(str, new DynamicComponentFetcher.LoadedHandler() { // from class: com.lynx.tasm.provider.LynxExternalResourceFetcherWrapper.1
                @Override // com.lynx.tasm.component.DynamicComponentFetcher.LoadedHandler
                public void onComponentLoaded(byte[] bArr, Throwable th) {
                    loadedHandler.onLoaded(bArr, th);
                }
            });
            TraceEvent.endSection("Using DynamicComponentFetcher");
            return true;
        }
        return false;
    }
}
