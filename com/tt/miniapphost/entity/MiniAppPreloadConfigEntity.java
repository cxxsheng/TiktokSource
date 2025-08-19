package com.tt.miniapphost.entity;

import com.tt.miniapphost.appbase.listener.AppConfigPreloadListener;
import com.tt.miniapphost.appbase.listener.MiniAppPreloadStateListener;

/* loaded from: classes42.dex */
public class MiniAppPreloadConfigEntity {
    public AppConfigPreloadListener mAppConfigPreloadListener;
    public boolean mCancelPreloadWhenNotWifi = true;
    public MiniAppPreloadStateListener mPreloadStateListener;

    public AppConfigPreloadListener getAppConfigPreloadListener() {
        return this.mAppConfigPreloadListener;
    }

    public MiniAppPreloadStateListener getPreloadStateListener() {
        return this.mPreloadStateListener;
    }

    public boolean isCancelPreloadWhenNotWifi() {
        return this.mCancelPreloadWhenNotWifi;
    }

    public void setAppConfigPreloadListener(AppConfigPreloadListener appConfigPreloadListener) {
        this.mAppConfigPreloadListener = appConfigPreloadListener;
    }

    public void setCancelPreloadWhenNotWifi(boolean z) {
        this.mCancelPreloadWhenNotWifi = z;
    }

    public void setPreloadStateListener(MiniAppPreloadStateListener miniAppPreloadStateListener) {
        this.mPreloadStateListener = miniAppPreloadStateListener;
    }
}
