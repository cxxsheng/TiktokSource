package com.bytedance.bdp.serviceapi.defaults.ui.model;

import android.view.View;

/* loaded from: classes4.dex */
public class BdpCustomLaunchViewConfig {
    public LaunchLoadingListener mAppLaunchLoadingListener;
    public View mAppLaunchLoadingView;
    public LaunchLoadingListener mGameLaunchLoadingListener;
    public View mGameLaunchLoadingView;

    /* loaded from: classes23.dex */
    public interface ILaunchLoadingController {
        void tryFinishAppAndRemoveTask();
    }

    public interface LaunchLoadingListener {
        void onLoadingEnd();

        void onLoadingFail(String str);

        void onLoadingStart(ILaunchLoadingController iLaunchLoadingController);
    }

    public static class Builder {
        public LaunchLoadingListener appLaunchLoadingListener;
        public View appLaunchLoadingView;
        public LaunchLoadingListener gameLaunchLoadingListener;
        public View gameLaunchLoadingView;

        public LaunchLoadingListener getAppLaunchLoadingListener() {
            return this.appLaunchLoadingListener;
        }

        public View getAppLaunchLoadingView() {
            return this.appLaunchLoadingView;
        }

        public LaunchLoadingListener getGameLaunchLoadingListener() {
            return this.gameLaunchLoadingListener;
        }

        public View getGameLaunchLoadingView() {
            return this.gameLaunchLoadingView;
        }

        public BdpCustomLaunchViewConfig build() {
            return new BdpCustomLaunchViewConfig(this);
        }

        public Builder setAppLaunchLoadingListener(LaunchLoadingListener launchLoadingListener) {
            this.appLaunchLoadingListener = launchLoadingListener;
            return this;
        }

        public Builder setAppLaunchLoadingView(View view) {
            this.appLaunchLoadingView = view;
            return this;
        }

        public Builder setGameLaunchLoadingListener(LaunchLoadingListener launchLoadingListener) {
            this.gameLaunchLoadingListener = launchLoadingListener;
            return this;
        }

        public Builder setGameLaunchLoadingView(View view) {
            this.gameLaunchLoadingView = view;
            return this;
        }
    }

    public View getAppLaunchLoadingView() {
        return this.mAppLaunchLoadingView;
    }

    public View getGameLaunchLoadingView() {
        return this.mGameLaunchLoadingView;
    }

    public LaunchLoadingListener getLaunchLoadingListener() {
        return this.mAppLaunchLoadingListener;
    }

    public BdpCustomLaunchViewConfig(Builder builder) {
        this.mAppLaunchLoadingView = builder.getAppLaunchLoadingView();
        this.mGameLaunchLoadingView = builder.getGameLaunchLoadingView();
        this.mAppLaunchLoadingListener = builder.getAppLaunchLoadingListener();
        this.mGameLaunchLoadingListener = builder.getGameLaunchLoadingListener();
    }
}
