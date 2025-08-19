package com.bytedance.sdk.bridge;

import android.content.Context;
import com.bytedance.sdk.bridge.api.BridgeMonitorInterceptor;

/* loaded from: classes26.dex */
public class BridgeConfig {
    public Context application;
    public String authHost;
    public BridgeMonitorInterceptor bridgeMonitorInterceptor;
    public Boolean ignoreNameSpace;
    public Boolean isCompatiblePreLoadWebview;
    public Boolean isDebug;
    public Boolean jsCallSuccessCostEnable;
    public boolean safeGetUrl;
    public String schema;

    public Context getApplication() {
        return this.application;
    }

    public String getAuthHost() {
        return this.authHost;
    }

    public BridgeMonitorInterceptor getBridgeMonitorInterceptor() {
        return this.bridgeMonitorInterceptor;
    }

    public String getSchema() {
        return this.schema;
    }

    public boolean safeGetUrl() {
        return this.safeGetUrl;
    }

    public Boolean isCompatiblePreLoadWebview() {
        boolean zBooleanValue;
        Boolean bool = this.isCompatiblePreLoadWebview;
        if (bool == null) {
            zBooleanValue = false;
        } else {
            zBooleanValue = bool.booleanValue();
        }
        return Boolean.valueOf(zBooleanValue);
    }

    public Boolean isDebug() {
        boolean zBooleanValue;
        Boolean bool = this.isDebug;
        if (bool == null) {
            zBooleanValue = false;
        } else {
            zBooleanValue = bool.booleanValue();
        }
        return Boolean.valueOf(zBooleanValue);
    }

    public Boolean isIgnoreNameSpace() {
        boolean zBooleanValue;
        Boolean bool = this.ignoreNameSpace;
        if (bool == null) {
            zBooleanValue = false;
        } else {
            zBooleanValue = bool.booleanValue();
        }
        return Boolean.valueOf(zBooleanValue);
    }

    public Boolean jsCallSuccessCostEnable() {
        boolean zBooleanValue;
        Boolean bool = this.jsCallSuccessCostEnable;
        if (bool == null) {
            zBooleanValue = false;
        } else {
            zBooleanValue = bool.booleanValue();
        }
        return Boolean.valueOf(zBooleanValue);
    }

    public static class Builder {
        public Context application;
        public BridgeMonitorInterceptor bridgeMonitorInterceptor;
        public Boolean isCompatiblePreLoadWebview;
        public Boolean isDebug;
        public Boolean jsCallSuccessCostEnable;
        public boolean safeGetUrl;
        public String schema;
        public Boolean ignoreNameSpace = Boolean.TRUE;
        public String authHost = "https://ib.snssdk.com";

        public BridgeConfig build() {
            return new BridgeConfig(this.isDebug, this.schema, this.ignoreNameSpace, this.jsCallSuccessCostEnable, this.isCompatiblePreLoadWebview, this.bridgeMonitorInterceptor, this.safeGetUrl, this.authHost, this.application);
        }

        public Builder bridgeMonitorInterceptor(BridgeMonitorInterceptor bridgeMonitorInterceptor) {
            this.bridgeMonitorInterceptor = bridgeMonitorInterceptor;
            return this;
        }

        public Builder isCompatiblePreLoadWebview(Boolean bool) {
            this.isCompatiblePreLoadWebview = bool;
            return this;
        }

        public Builder isDebug(Boolean bool) {
            this.isDebug = bool;
            return this;
        }

        public Builder jsCallSuccessCostEnable(Boolean bool) {
            this.jsCallSuccessCostEnable = bool;
            return this;
        }

        public Builder safeGetUrl(boolean z) {
            this.safeGetUrl = z;
            return this;
        }

        public Builder setApplication(Context context) {
            this.application = context;
            return this;
        }

        public Builder setAuthConfigHost(String str) {
            this.authHost = str;
            return this;
        }

        public Builder setIgnoreNameSpace(Boolean bool) {
            this.ignoreNameSpace = bool;
            return this;
        }

        public Builder setSchema(String str) {
            this.schema = str;
            return this;
        }
    }

    public BridgeConfig(Boolean bool, String str, Boolean bool2, Boolean bool3, Boolean bool4, BridgeMonitorInterceptor bridgeMonitorInterceptor, boolean z, String str2, Context context) {
        this.isDebug = bool;
        this.schema = str;
        this.ignoreNameSpace = bool2;
        this.jsCallSuccessCostEnable = bool3;
        this.isCompatiblePreLoadWebview = bool4;
        this.bridgeMonitorInterceptor = bridgeMonitorInterceptor;
        this.application = context;
        this.authHost = str2;
        this.safeGetUrl = z;
    }
}
