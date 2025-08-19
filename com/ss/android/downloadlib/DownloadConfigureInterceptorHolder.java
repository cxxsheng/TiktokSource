package com.ss.android.downloadlib;

import com.ss.android.download.api.config.DownloadConfigureInterceptor;

/* loaded from: classes35.dex */
public class DownloadConfigureInterceptorHolder {
    public static volatile DownloadConfigureInterceptorHolder instance;
    public DownloadConfigureInterceptor mInterceptor;

    public DownloadConfigureInterceptor getDownloadConfigureInterceptor() {
        return this.mInterceptor;
    }

    public static DownloadConfigureInterceptorHolder getInstance() {
        if (instance == null) {
            synchronized (DownloadConfigureInterceptorHolder.class) {
                if (instance == null) {
                    instance = new DownloadConfigureInterceptorHolder();
                }
            }
        }
        return instance;
    }

    public void setDownloadConfigureInterceptor(DownloadConfigureInterceptor downloadConfigureInterceptor) {
        this.mInterceptor = downloadConfigureInterceptor;
    }
}
