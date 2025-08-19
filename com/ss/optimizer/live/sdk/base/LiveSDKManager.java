package com.ss.optimizer.live.sdk.base;

import X.C0H1G;
import X.C0H1J;
import X.C435880GwJ;
import com.ss.optimizer.live.sdk.base.LiveSDKConfig;
import java.util.concurrent.ThreadPoolExecutor;

/* loaded from: classes3.dex */
public class LiveSDKManager {
    public static volatile LiveSDKManager sInstance;
    public LiveSDKConfig mConfig;
    public ThreadPoolExecutor mCustomThreadPool;
    public boolean mEnableTfoPreconnect;
    public C0H1J mHttpApi;
    public C0H1G mSettingsApi;
    public final C435880GwJ mThreadPoolApi = new C435880GwJ();

    public ThreadPoolExecutor customThreadPool() {
        return this.mCustomThreadPool;
    }

    public boolean enableTfoPreconnect() {
        return this.mEnableTfoPreconnect;
    }

    public C0H1J httpApi() {
        return this.mHttpApi;
    }

    public C0H1G settingsApi() {
        return this.mSettingsApi;
    }

    public C435880GwJ threadApi() {
        return this.mThreadPoolApi;
    }

    public LiveSDKManager() {
        init(new LiveSDKConfig.Builder().build());
    }

    public static LiveSDKManager inst() {
        if (sInstance == null) {
            synchronized (LiveSDKManager.class) {
                if (sInstance == null) {
                    sInstance = new LiveSDKManager();
                }
            }
        }
        return sInstance;
    }

    public void init(LiveSDKConfig liveSDKConfig) {
        if (liveSDKConfig == null) {
            return;
        }
        this.mConfig = liveSDKConfig;
        C0H1J c0h1j = new C0H1J(liveSDKConfig);
        this.mHttpApi = c0h1j;
        this.mSettingsApi = new C0H1G(this.mThreadPoolApi, c0h1j, liveSDKConfig.mRequestRetryInterval, liveSDKConfig.mRequestRetryMaxTimes);
        this.mCustomThreadPool = liveSDKConfig.mCustomThreadPool;
        this.mEnableTfoPreconnect = liveSDKConfig.mEnableTfoPreconnect;
    }
}
