package com.ss.videoarch.strategy.network;

import com.ss.videoarch.strategy.network.LSSDKConfig;
import java.util.concurrent.ThreadPoolExecutor;

/* loaded from: classes3.dex */
public class LSNetworkManager {
    public static volatile LSNetworkManager sInstance;
    public LSSDKConfig mConfig;
    public ThreadPoolExecutor mCustomThreadPool;
    public HttpApi mHttpApi;
    public LSSettingsApi mSettingsApi;
    public final ThreadPoolApi mThreadPoolApi = new ThreadPoolApi();

    public ThreadPoolExecutor customThreadPool() {
        return this.mCustomThreadPool;
    }

    public HttpApi httpApi() {
        return this.mHttpApi;
    }

    public LSSettingsApi settingsApi() {
        return this.mSettingsApi;
    }

    public ThreadPoolApi threadApi() {
        return this.mThreadPoolApi;
    }

    public LSNetworkManager() {
        init(new LSSDKConfig.Builder().build());
    }

    public static LSNetworkManager inst() {
        if (sInstance == null) {
            synchronized (LSNetworkManager.class) {
                if (sInstance == null) {
                    sInstance = new LSNetworkManager();
                }
            }
        }
        return sInstance;
    }

    public void init(LSSDKConfig lSSDKConfig) {
        if (lSSDKConfig == null) {
            return;
        }
        this.mConfig = lSSDKConfig;
        HttpApi httpApi = new HttpApi(lSSDKConfig);
        this.mHttpApi = httpApi;
        this.mSettingsApi = new LSSettingsApi(this.mThreadPoolApi, httpApi);
        this.mCustomThreadPool = lSSDKConfig.mCustomThreadPool;
        VeLSNetworkManagerImpl.getInstance().init(lSSDKConfig);
    }
}
