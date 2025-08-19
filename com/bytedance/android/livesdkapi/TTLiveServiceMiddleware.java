package com.bytedance.android.livesdkapi;

import com.bytedance.android.livesdkapi.service.IMiddlewareLiveService;

/* loaded from: classes39.dex */
public class TTLiveServiceMiddleware {
    public static volatile ITTLiveSDKProxyMiddleWare LIZ;

    public static IMiddlewareLiveService getLiveService() {
        if (LIZ == null) {
            return null;
        }
        return LIZ.getMiddlewareLiveService();
    }

    public static void setSDKContext(ITTLiveSDKProxyMiddleWare iTTLiveSDKProxyMiddleWare) {
        LIZ = iTTLiveSDKProxyMiddleWare;
    }
}
