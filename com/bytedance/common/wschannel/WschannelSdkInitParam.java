package com.bytedance.common.wschannel;

import android.app.Application;
import com.bytedance.common.wschannel.app.OnBindWsChannelServiceListener;
import com.bytedance.common.wschannel.app.OnMessageReceiveListener;

/* loaded from: classes44.dex */
public class WschannelSdkInitParam {
    public Application application;
    public final OnBindWsChannelServiceListener bindWsChannelServiceListener;
    public boolean calculateAppState;
    public boolean delayStartPushProcess;
    public boolean isEnableOfflineDetect;
    public OnMessageReceiveListener listener;
    public ConfigProvider<Boolean> optLogic;

    public Application getApplication() {
        return this.application;
    }

    public OnMessageReceiveListener getListener() {
        return this.listener;
    }

    public ConfigProvider<Boolean> getOptLogic() {
        return this.optLogic;
    }

    public boolean isCalculateAppState() {
        return this.calculateAppState;
    }

    public boolean isDelayStartPushProcess() {
        return this.delayStartPushProcess;
    }

    public boolean isEnableOfflineDetect() {
        return this.isEnableOfflineDetect;
    }

    public static class Builder {
        public Application application;
        public OnBindWsChannelServiceListener bindWsChannelServiceListener;
        public boolean calculateAppState = true;
        public boolean delayStartPushProcess;
        public boolean isEnableOfflineDetect;
        public OnMessageReceiveListener messageReceiveListener;

        public WschannelSdkInitParam build() {
            return new WschannelSdkInitParam(this.application, this.messageReceiveListener, this.delayStartPushProcess, this.calculateAppState, this.isEnableOfflineDetect, this.bindWsChannelServiceListener);
        }

        public Builder application(Application application) {
            this.application = application;
            return this;
        }

        public Builder bindWsChannelServiceListener(OnBindWsChannelServiceListener onBindWsChannelServiceListener) {
            this.bindWsChannelServiceListener = onBindWsChannelServiceListener;
            return this;
        }

        public Builder calculateAppState(boolean z) {
            this.calculateAppState = z;
            return this;
        }

        public Builder delayStartPushProcess(boolean z) {
            this.delayStartPushProcess = z;
            return this;
        }

        public Builder enableOfflineDetect(boolean z) {
            this.isEnableOfflineDetect = z;
            return this;
        }

        public Builder messageReceiveListener(OnMessageReceiveListener onMessageReceiveListener) {
            this.messageReceiveListener = onMessageReceiveListener;
            return this;
        }
    }

    public void setOnMessageReceiveListener(OnMessageReceiveListener onMessageReceiveListener) {
        this.listener = onMessageReceiveListener;
    }

    public void setOptLogic(ConfigProvider<Boolean> configProvider) {
        this.optLogic = configProvider;
    }

    public WschannelSdkInitParam(Application application, OnMessageReceiveListener onMessageReceiveListener, boolean z, boolean z2, boolean z3, OnBindWsChannelServiceListener onBindWsChannelServiceListener) {
        this.application = application;
        this.listener = onMessageReceiveListener;
        this.delayStartPushProcess = z;
        this.calculateAppState = z2;
        this.isEnableOfflineDetect = z3;
        this.bindWsChannelServiceListener = onBindWsChannelServiceListener;
    }
}
