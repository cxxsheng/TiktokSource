package com.tt.miniapp.secure;

import com.bytedance.bdp.appbase.network.BdpNetResponse;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class HttpSecureControlResult {
    public HttpAutoUpgradeResult httpAutoUpgradeResult;
    public String httpUrl;
    public String sceneType;
    public boolean shouldAsyncUpgradeMonitor;
    public boolean shouldAutoUpgrade;
    public boolean shouldIntercept;

    public static final class Builder {
        public HttpAutoUpgradeResult autoUpgradeResult;
        public final String httpUrl;
        public final String sceneType;
        public boolean shouldAsyncMonitor;
        public boolean shouldAutoUpgrade;
        public boolean shouldIntercept;

        public final HttpAutoUpgradeResult getAutoUpgradeResult() {
            return this.autoUpgradeResult;
        }

        public final String getHttpUrl() {
            return this.httpUrl;
        }

        public final String getSceneType() {
            return this.sceneType;
        }

        public final boolean shouldAsyncMonitor() {
            return this.shouldAsyncMonitor;
        }

        public final boolean shouldAutoUpgrade() {
            return this.shouldAutoUpgrade;
        }

        public final boolean shouldIntercept() {
            return this.shouldIntercept;
        }

        public final HttpSecureControlResult build() {
            return new HttpSecureControlResult(this);
        }

        public final Builder setAutoUpgradeResult(HttpAutoUpgradeResult httpAutoUpgradeResult) {
            this.autoUpgradeResult = httpAutoUpgradeResult;
            return this;
        }

        public final Builder setShouldAsyncMonitor(boolean z) {
            this.shouldAsyncMonitor = z;
            return this;
        }

        public final Builder setShouldAutoUpgrade(boolean z) {
            this.shouldAutoUpgrade = z;
            return this;
        }

        public final Builder setShouldIntercept(boolean z) {
            this.shouldIntercept = z;
            return this;
        }

        public Builder(String str, String sceneType) {
            Intrinsics.checkNotNullParameter(sceneType, "sceneType");
            this.httpUrl = str;
            this.sceneType = sceneType;
        }
    }

    public final HttpAutoUpgradeResult getAutoUpgradeResult() {
        return this.httpAutoUpgradeResult;
    }

    public final String getHttpUrl() {
        return this.httpUrl;
    }

    public final String getSceneType() {
        return this.sceneType;
    }

    public final boolean shouldAsyncUpgradeMonitor() {
        return this.shouldAsyncUpgradeMonitor;
    }

    public final boolean shouldAutoUpgrade() {
        return this.shouldAutoUpgrade;
    }

    public final boolean shouldIntercept() {
        return this.shouldIntercept;
    }

    public final BdpNetResponse getAutoUpgradeResponse() {
        HttpAutoUpgradeResult httpAutoUpgradeResult = this.httpAutoUpgradeResult;
        if (httpAutoUpgradeResult != null) {
            return httpAutoUpgradeResult.getNetResponse();
        }
        return null;
    }

    public final String getAutoUpgradedUrl() {
        HttpAutoUpgradeResult httpAutoUpgradeResult = this.httpAutoUpgradeResult;
        if (httpAutoUpgradeResult != null) {
            return httpAutoUpgradeResult.getHttpsUrl();
        }
        return null;
    }

    public final boolean needAutoUpgradeHttps() {
        HttpAutoUpgradeResult httpAutoUpgradeResult;
        if (!this.shouldAutoUpgrade || (httpAutoUpgradeResult = this.httpAutoUpgradeResult) == null || !httpAutoUpgradeResult.isSuccess()) {
            return false;
        }
        return true;
    }

    public HttpSecureControlResult(Builder builder) {
        this.httpUrl = builder.getHttpUrl();
        this.sceneType = builder.getSceneType();
        this.shouldIntercept = builder.shouldIntercept();
        this.shouldAutoUpgrade = builder.shouldAutoUpgrade();
        this.shouldAsyncUpgradeMonitor = builder.shouldAsyncMonitor();
        this.httpAutoUpgradeResult = builder.getAutoUpgradeResult();
    }
}
