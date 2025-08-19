package com.taobao.accs;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.taobao.accs.utl.ALog;
import com.taobao.accs.utl.i;
import java.io.Serializable;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes3.dex */
public class AccsClientConfig implements Serializable {
    public static final String[] DEFAULT_CENTER_HOSTS = {"umengacs.m.taobao.com"};
    public static final String[] DEFAULT_CHANNEL_HOSTS = {"umengjmacs.m.taobao.com"};
    public static Map<String, AccsClientConfig> mReleaseConfigs = new ConcurrentHashMap(1);
    public boolean mAccsHeartbeatEnable;
    public String mAppKey;
    public String mAppSecret;
    public String mChannelHost;
    public int mChannelPubKey;
    public boolean mDisableChannel;
    public boolean mForePingEnable;
    public String mInappHost;
    public int mInappPubKey;
    public boolean mKeepalive;
    public int mPingTimeout;
    public boolean mPullUpEnable;
    public boolean mQuickReconnect;
    public String mStoreId;
    public String mTag;

    public String getAppKey() {
        return this.mAppKey;
    }

    public String getAppSecret() {
        return this.mAppSecret;
    }

    public String getChannelHost() {
        return this.mChannelHost;
    }

    public int getChannelPubKey() {
        return this.mChannelPubKey;
    }

    public boolean getDisableChannel() {
        return this.mDisableChannel;
    }

    public String getInappHost() {
        return this.mInappHost;
    }

    public int getInappPubKey() {
        return this.mInappPubKey;
    }

    public int getPingTimeout() {
        return this.mPingTimeout;
    }

    public String getStoreId() {
        return this.mStoreId;
    }

    public String getTag() {
        return this.mTag;
    }

    public boolean isAccsHeartbeatEnable() {
        return this.mAccsHeartbeatEnable;
    }

    public boolean isKeepalive() {
        return this.mKeepalive;
    }

    public boolean isPullUpEnable() {
        return this.mPullUpEnable;
    }

    public boolean isQuickReconnect() {
        return this.mQuickReconnect;
    }

    public static class Builder {
        public boolean mAccsHeartbeatEnable;
        public boolean mDisableChannel;
        public boolean mForePingEnable;
        public int mPingTimeout;
        public boolean mPullUpEnable;
        public boolean mQuickReconnect;
        public String mAppKey = "";
        public String mTag = "";
        public String mAppSecret = "";
        public String mInappHost = "";
        public String mChannelHost = "";
        public String mStoreId = "";
        public int mInappPubKey = -1;
        public int mChannelPubKey = -1;
        public boolean mKeepalive = true;

        public AccsClientConfig build() throws AccsException {
            if (!TextUtils.isEmpty(this.mAppKey)) {
                AccsClientConfig accsClientConfig = new AccsClientConfig();
                accsClientConfig.mAppKey = this.mAppKey;
                accsClientConfig.mAppSecret = this.mAppSecret;
                accsClientConfig.mKeepalive = this.mKeepalive;
                accsClientConfig.mInappPubKey = this.mInappPubKey;
                accsClientConfig.mChannelPubKey = this.mChannelPubKey;
                String str = this.mInappHost;
                accsClientConfig.mInappHost = str;
                accsClientConfig.mChannelHost = this.mChannelHost;
                accsClientConfig.mTag = this.mTag;
                accsClientConfig.mStoreId = this.mStoreId;
                accsClientConfig.mDisableChannel = this.mDisableChannel;
                accsClientConfig.mQuickReconnect = this.mQuickReconnect;
                accsClientConfig.mAccsHeartbeatEnable = this.mAccsHeartbeatEnable;
                accsClientConfig.mPullUpEnable = this.mPullUpEnable;
                accsClientConfig.mForePingEnable = this.mForePingEnable;
                accsClientConfig.mPingTimeout = this.mPingTimeout;
                if (TextUtils.isEmpty(str)) {
                    accsClientConfig.mInappHost = AccsClientConfig.DEFAULT_CENTER_HOSTS[0];
                }
                if (TextUtils.isEmpty(accsClientConfig.mChannelHost)) {
                    accsClientConfig.mChannelHost = AccsClientConfig.DEFAULT_CHANNEL_HOSTS[0];
                }
                if (TextUtils.isEmpty(accsClientConfig.mTag)) {
                    accsClientConfig.mTag = "default";
                }
                Map<String, AccsClientConfig> map = AccsClientConfig.mReleaseConfigs;
                ALog.d("AccsClientConfig", "build", "config", accsClientConfig);
                AccsClientConfig accsClientConfig2 = map.get(accsClientConfig.getTag());
                if (accsClientConfig2 != null) {
                    ALog.w("AccsClientConfig", "build conver", "old config", accsClientConfig2);
                }
                map.put(accsClientConfig.getTag(), accsClientConfig);
                return accsClientConfig;
            }
            throw new AccsException("appkey null");
        }

        public Builder setAccsHeartbeatEnable(boolean z) {
            this.mAccsHeartbeatEnable = z;
            return this;
        }

        public Builder setAppKey(String str) {
            this.mAppKey = str;
            return this;
        }

        public Builder setAppSecret(String str) {
            this.mAppSecret = str;
            return this;
        }

        public Builder setChannelHost(String str) {
            this.mChannelHost = str;
            return this;
        }

        public Builder setChannelPubKey(int i) {
            this.mChannelPubKey = i;
            return this;
        }

        public Builder setDisableChannel(boolean z) {
            this.mDisableChannel = z;
            return this;
        }

        public Builder setForePingEnable(boolean z) {
            this.mForePingEnable = z;
            return this;
        }

        public Builder setInappHost(String str) {
            this.mInappHost = str;
            return this;
        }

        public Builder setInappPubKey(int i) {
            this.mInappPubKey = i;
            return this;
        }

        public Builder setKeepAlive(boolean z) {
            this.mKeepalive = z;
            return this;
        }

        public Builder setPingTimeout(int i) {
            this.mPingTimeout = i;
            return this;
        }

        public Builder setPullUpEnable(boolean z) {
            this.mPullUpEnable = z;
            return this;
        }

        public Builder setQuickReconnect(boolean z) {
            this.mQuickReconnect = z;
            return this;
        }

        public Builder setStoreId(String str) {
            this.mStoreId = str;
            return this;
        }

        public Builder setTag(String str) {
            this.mTag = str;
            return this;
        }
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AccsClientConfig{mAppKey='");
        sb.append(this.mAppKey);
        sb.append('\'');
        sb.append(", mAppSecret='");
        sb.append(this.mAppSecret);
        sb.append('\'');
        sb.append(", mInappHost='");
        sb.append(this.mInappHost);
        sb.append('\'');
        sb.append(", mChannelHost='");
        sb.append(this.mChannelHost);
        sb.append('\'');
        sb.append(", mStoreId='");
        sb.append(this.mStoreId);
        sb.append('\'');
        sb.append(", mInappPubKey=");
        sb.append(this.mInappPubKey);
        sb.append(", mChannelPubKey=");
        sb.append(this.mChannelPubKey);
        sb.append(", mKeepalive=");
        sb.append(this.mKeepalive);
        sb.append(", mTag='");
        sb.append(this.mTag);
        sb.append('\'');
        sb.append(", mDisableChannel=");
        sb.append(this.mDisableChannel);
        sb.append(", mQuickReconnect=");
        sb.append(this.mQuickReconnect);
        sb.append(", mAccsHeartbeatEnable=");
        sb.append(this.mAccsHeartbeatEnable);
        sb.append(", mPullUpEnable=");
        sb.append(this.mPullUpEnable);
        sb.append(", mForePingEnable=");
        sb.append(this.mForePingEnable);
        sb.append(", mPingTimeout=");
        sb.append(this.mPingTimeout);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public static AccsClientConfig getConfigByTag(String str) {
        AccsClientConfig accsClientConfig = mReleaseConfigs.get(str);
        if (accsClientConfig == null) {
            ALog.e("AccsClientConfig", "getConfigByTag return null", "configTag", str);
        }
        return accsClientConfig;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AccsClientConfig)) {
            return false;
        }
        AccsClientConfig accsClientConfig = (AccsClientConfig) obj;
        if (this.mInappPubKey == accsClientConfig.mInappPubKey && this.mChannelPubKey == accsClientConfig.mChannelPubKey && this.mKeepalive == accsClientConfig.mKeepalive && this.mDisableChannel == accsClientConfig.mDisableChannel && this.mQuickReconnect == accsClientConfig.mQuickReconnect && this.mAccsHeartbeatEnable == accsClientConfig.mAccsHeartbeatEnable && this.mPullUpEnable == accsClientConfig.mPullUpEnable && this.mForePingEnable == accsClientConfig.mForePingEnable && this.mPingTimeout == accsClientConfig.mPingTimeout && i.a(this.mAppKey, accsClientConfig.mAppKey) && i.a(this.mAppSecret, accsClientConfig.mAppSecret) && i.a(this.mInappHost, accsClientConfig.mInappHost) && i.a(this.mChannelHost, accsClientConfig.mChannelHost) && i.a(this.mStoreId, accsClientConfig.mStoreId) && i.a(this.mTag, accsClientConfig.mTag)) {
            return true;
        }
        return false;
    }
}
