package com.ss.android.ugc.aweme.feed.cache;

import com.bytedance.ies.ugc.aweme.commercialize.splash.util.IRealSplashListener;

/* loaded from: classes45.dex */
public final class RealSplashListenerProxy implements IRealSplashListener {
    public static volatile RealSplashListenerProxy LIZ;

    public static RealSplashListenerProxy LIZ() {
        if (LIZ == null) {
            synchronized (RealSplashListenerProxy.class) {
                if (LIZ == null) {
                    LIZ = new RealSplashListenerProxy();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.ies.ugc.aweme.commercialize.splash.util.IRealSplashListener
    public final void onStatusChange(int i) {
        DLiteFeedCacheStateManager.LIZ.onStatusChange(i);
    }
}
