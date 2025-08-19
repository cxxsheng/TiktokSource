package com.bytedance.bdlocation.traceroute;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.bdlocation.network.ICustomNetworkApi;

/* loaded from: classes41.dex */
public class BDTraceRouterConfig {
    public String mBaseUrl = "";
    public Context mContext;
    public boolean mDebug;
    public ICustomNetworkApi mNetworkApi;
    public boolean mPrivacyConfirmed;
    public boolean mUseBoe;

    public String getBaseUrl() {
        return this.mBaseUrl;
    }

    public Context getContext() {
        return this.mContext;
    }

    public ICustomNetworkApi getNetworkApi() {
        return this.mNetworkApi;
    }

    public boolean isDebug() {
        return this.mDebug;
    }

    public boolean isPrivacyConfirmed() {
        return this.mPrivacyConfirmed;
    }

    public boolean useBoe() {
        return this.mUseBoe;
    }

    public static class Builder {
        public String mBaseUrl = "";
        public Context mContext;
        public boolean mDebug;
        public ICustomNetworkApi mNetworkApi;
        public boolean mPrivacyConfirmed;
        public boolean mUseBoe;

        public BDTraceRouterConfig build() {
            BDTraceRouterConfig bDTraceRouterConfig = new BDTraceRouterConfig();
            bDTraceRouterConfig.setDebug(this.mDebug);
            bDTraceRouterConfig.setBaseUrl(this.mBaseUrl);
            bDTraceRouterConfig.setPrivacyConfirmed(this.mPrivacyConfirmed);
            bDTraceRouterConfig.setUseBoe(this.mUseBoe);
            bDTraceRouterConfig.setContext(this.mContext);
            bDTraceRouterConfig.setNetworkApi(this.mNetworkApi);
            return bDTraceRouterConfig;
        }

        public Builder setBaseUrl(String str) {
            this.mBaseUrl = str;
            return this;
        }

        public Builder setDebug(boolean z) {
            this.mDebug = z;
            return this;
        }

        public Builder setNetworkApi(ICustomNetworkApi iCustomNetworkApi) {
            this.mNetworkApi = iCustomNetworkApi;
            return this;
        }

        public Builder setPrivacyConfirmed(boolean z) {
            this.mPrivacyConfirmed = z;
            return this;
        }

        public Builder useBoe(boolean z) {
            this.mUseBoe = z;
            return this;
        }

        public Builder(Context context) {
            if (context != null) {
                this.mContext = context;
                return;
            }
            throw new RuntimeException("context must not be null");
        }
    }

    public void setContext(Context context) {
        this.mContext = context;
    }

    public void setDebug(boolean z) {
        this.mDebug = z;
    }

    public void setNetworkApi(ICustomNetworkApi iCustomNetworkApi) {
        this.mNetworkApi = iCustomNetworkApi;
    }

    public void setPrivacyConfirmed(boolean z) {
        this.mPrivacyConfirmed = z;
    }

    public void setUseBoe(boolean z) {
        this.mUseBoe = z;
    }

    public void setBaseUrl(String str) {
        if (!TextUtils.isEmpty(str) && !str.contains("https") && !isDebug()) {
            throw new IllegalArgumentException("need fix host is https");
        }
        this.mBaseUrl = str;
    }
}
