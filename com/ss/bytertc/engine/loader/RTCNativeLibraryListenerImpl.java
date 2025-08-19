package com.ss.bytertc.engine.loader;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.bytertc.engine.utils.LogUtil;

/* loaded from: classes49.dex */
public class RTCNativeLibraryListenerImpl implements RTCNativeLibraryLoaderListener {
    @Override // com.ss.bytertc.engine.loader.RTCNativeLibraryLoaderListener
    public void onLoadAlready(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLoadAlready : ");
        sb.append(str);
        LogUtil.i("RtcNativeLibraryLoaderListener", StringBuilderCache.release(sb));
    }

    @Override // com.ss.bytertc.engine.loader.RTCNativeLibraryLoaderListener
    public void onLoadError(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLoadError : ");
        sb.append(str);
        LogUtil.i("RtcNativeLibraryLoaderListener", StringBuilderCache.release(sb));
    }

    @Override // com.ss.bytertc.engine.loader.RTCNativeLibraryLoaderListener
    public void onLoadSuccess(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLoadSuccess : ");
        sb.append(str);
        LogUtil.i("RtcNativeLibraryLoaderListener", StringBuilderCache.release(sb));
    }
}
