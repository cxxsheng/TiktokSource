package com.bytedance.avframework.live;

import X.C625650OZc;
import X.C625660OZd;
import android.content.Context;

/* loaded from: classes8.dex */
public class VeLivePusherConfiguration {
    public C625650OZc mAudioCaptureCfg;
    public Context mContext;
    public int mReconnectCount;
    public int mReconnectIntervalSecond;
    public String mSdkParams;
    public C625660OZd mVideoCaptureCfg;

    private native VeLivePusher nativeBuild();

    private native void nativeSetSdkParams(String str);

    public C625650OZc getAudioCaptureConfig() {
        return null;
    }

    public C625660OZd getVideoCaptureConfig() {
        return null;
    }

    public VeLivePusherConfiguration setAudioCaptureConfig(C625650OZc c625650OZc) {
        return this;
    }

    public VeLivePusherConfiguration setVideoCaptureConfig(C625660OZd c625660OZd) {
        return this;
    }

    public Context getContext() {
        return this.mContext;
    }

    public String getExtraParams() {
        return this.mSdkParams;
    }

    public int getReconnectCount() {
        return this.mReconnectIntervalSecond;
    }

    public int getReconnectIntervalSeconds() {
        return this.mReconnectIntervalSecond;
    }

    public VeLivePusher build() {
        return nativeBuild();
    }

    public VeLivePusherConfiguration setReconnectCount(int i) {
        this.mReconnectIntervalSecond = i;
        return this;
    }

    public VeLivePusherConfiguration setReconnectIntervalSeconds(int i) {
        this.mReconnectIntervalSecond = i;
        return this;
    }

    public VeLivePusherConfiguration setExtraParameters(String str) {
        nativeSetSdkParams(str);
        this.mSdkParams = str;
        return this;
    }

    public VeLivePusherConfiguration setContext(Context context) {
        Context applicationContext;
        if (context != null) {
            applicationContext = context.getApplicationContext();
        } else {
            applicationContext = null;
        }
        this.mContext = applicationContext;
        return this;
    }
}
