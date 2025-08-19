package com.ss.android.ad.lynx.api.model;

import com.bytedance.android.ad.rewarded.api.OnJsEventListener;
import com.ss.android.ad.lynx.api.ICloseListener;
import com.ss.android.ad.lynx.api.IJs2NativeListener;

/* loaded from: classes40.dex */
public class AdJs2NativeModel {
    public Object mAdObject;
    public ICloseListener mCloseListener;
    public IJs2NativeListener mJs2NativeListener;
    public OnJsEventListener mOnJsEventListener;

    public Object getAdObject() {
        return this.mAdObject;
    }

    public ICloseListener getCloseListener() {
        return this.mCloseListener;
    }

    public IJs2NativeListener getJs2NativeListener() {
        return this.mJs2NativeListener;
    }

    public OnJsEventListener getOnJsEventListener() {
        return this.mOnJsEventListener;
    }

    public static final class Builder {
        public Object mAdObject;
        public ICloseListener mCloseListener;
        public IJs2NativeListener mJs2NativeListener;
        public OnJsEventListener mOnJsEventListener;

        public AdJs2NativeModel build() {
            return new AdJs2NativeModel(this);
        }

        public Builder setAdObject(Object obj) {
            this.mAdObject = obj;
            return this;
        }

        public Builder setCloseListener(ICloseListener iCloseListener) {
            this.mCloseListener = iCloseListener;
            return this;
        }

        public Builder setJs2NativeListener(IJs2NativeListener iJs2NativeListener) {
            this.mJs2NativeListener = iJs2NativeListener;
            return this;
        }

        public Builder setOnJsEventListener(OnJsEventListener onJsEventListener) {
            this.mOnJsEventListener = onJsEventListener;
            return this;
        }
    }

    public AdJs2NativeModel(Builder builder) {
        this.mAdObject = builder.mAdObject;
        this.mJs2NativeListener = builder.mJs2NativeListener;
        this.mCloseListener = builder.mCloseListener;
        this.mOnJsEventListener = builder.mOnJsEventListener;
    }
}
