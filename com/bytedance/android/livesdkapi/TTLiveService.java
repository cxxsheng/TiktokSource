package com.bytedance.android.livesdkapi;

import X.C1GJY;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdkapi.service.ILiveService;

/* loaded from: classes47.dex */
public class TTLiveService {
    public static volatile C1GJY sLiveSDKProxy;

    public static ILiveService getLiveService() {
        if (sLiveSDKProxy == null) {
            return null;
        }
        sLiveSDKProxy.getClass();
        return TTLiveSDKContext.getLiveService();
    }

    public static void setSDKContext(C1GJY c1gjy) {
        sLiveSDKProxy = c1gjy;
    }

    public static <T> T getService(Class<T> cls) {
        if (sLiveSDKProxy == null) {
            return null;
        }
        sLiveSDKProxy.getClass();
        return (T) TTLiveSDKContext.getService(cls);
    }
}
