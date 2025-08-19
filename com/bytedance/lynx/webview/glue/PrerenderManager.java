package com.bytedance.lynx.webview.glue;

import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;

/* loaded from: classes41.dex */
public interface PrerenderManager {

    public interface Client {
        WebResourceResponse shouldInterceptRequest(WebResourceRequest webResourceRequest);
    }

    void clearQueuedPrefetchToMemory();

    void destroy();

    void prefetchToMemory(String str, int i);

    void removePrefetchToMemory(String str);

    void setClient(Client client);

    void setClient(Object obj);
}
