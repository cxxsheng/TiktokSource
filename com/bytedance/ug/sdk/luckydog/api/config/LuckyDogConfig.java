package com.bytedance.ug.sdk.luckydog.api.config;

import X.AnonymousClass1517;
import X.InterfaceC1153250g0W;
import X.InterfaceC1160300gBt;
import X.InterfaceC1161840gEN;
import com.bytedance.ug.sdk.luckydog.api.depend.ILuckyABTestKeyConfigure;
import com.bytedance.ug.sdk.luckydog.api.depend.ILuckyDogAccountConfig;
import com.bytedance.ug.sdk.luckydog.api.depend.ILuckyDogActionExecutorConfig;
import com.bytedance.ug.sdk.luckydog.api.depend.ILuckyDogAdapterCatConfig;
import com.bytedance.ug.sdk.luckydog.api.depend.ILuckyDogAppConfig;
import com.bytedance.ug.sdk.luckydog.api.depend.ILuckyDogClipboardConfig;
import com.bytedance.ug.sdk.luckydog.api.depend.ILuckyDogContainerConfig;
import com.bytedance.ug.sdk.luckydog.api.depend.ILuckyDogDialogConfig;
import com.bytedance.ug.sdk.luckydog.api.depend.ILuckyDogEventConfig;
import com.bytedance.ug.sdk.luckydog.api.depend.ILuckyDogNetworkConfig;
import com.bytedance.ug.sdk.luckydog.api.depend.ILuckyDogPendantConfig;
import com.bytedance.ug.sdk.luckydog.api.depend.ILuckyDogSecConfig;
import com.bytedance.ug.sdk.luckydog.api.depend.ILuckyDogShakeConfig;
import com.bytedance.ug.sdk.luckydog.api.depend.ILuckyDogShakeSensorConfig;
import com.bytedance.ug.sdk.luckydog.api.depend.ILuckyDogTagHeaderConfig;
import com.bytedance.ug.sdk.luckydog.api.depend.container.ILuckyADConfig;
import com.bytedance.ug.sdk.luckydog.api.depend.container.ILuckyAuthConfig;
import com.bytedance.ug.sdk.luckydog.api.depend.container.ILuckyCatAppDownloadConfig;
import com.bytedance.ug.sdk.luckydog.api.depend.container.ILuckyDogAppendSchemaParamsConfig;
import com.bytedance.ug.sdk.luckydog.api.depend.container.ILuckyDogLynxInjectDataConfig;
import com.bytedance.ug.sdk.luckydog.api.depend.container.ILuckyDogPrecisionFuseConfig;
import com.bytedance.ug.sdk.luckydog.api.depend.container.ILuckyPermissionConfig;
import com.bytedance.ug.sdk.luckydog.api.depend.container.ILuckyQrScanConfig;
import com.bytedance.ug.sdk.luckydog.api.depend.container.ILuckyShareConfig;
import com.bytedance.ug.sdk.luckydog.api.depend.container.ILuckyUIConfig;
import com.bytedance.ug.sdk.luckydog.debug.api.ILuckyDogDebugConfig;

/* loaded from: classes19.dex */
public class LuckyDogConfig {
    public ILuckyDogAppConfig LIZ;
    public ILuckyDogAccountConfig LIZIZ;
    public ILuckyDogEventConfig LIZJ;
    public ILuckyDogDialogConfig LIZLLL;
    public ILuckyDogNetworkConfig LJ;
    public ILuckyDogClipboardConfig LJFF;
    public ILuckyDogShakeSensorConfig LJI;
    public ILuckyDogShakeConfig LJII;
    public ILuckyDogAdapterCatConfig LJIIIIZZ;
    public ILuckyDogTagHeaderConfig LJIIIZ;
    public ILuckyABTestKeyConfigure LJIIJ;
    public ILuckyDogPendantConfig LJIIJJI;
    public AnonymousClass1517 LJIIL;
    public ILuckyDogActionExecutorConfig LJIILIIL;
    public InterfaceC1160300gBt LJIILJJIL;
    public InterfaceC1153250g0W LJIILL;
    public ILuckyDogDebugConfig LJIILLIIL;
    public ILuckyDogPrecisionFuseConfig LJIIZILJ;
    public InterfaceC1161840gEN LJIJ;
    public ILuckyADConfig LJIJI;
    public ILuckyAuthConfig LJIJJ;
    public ILuckyPermissionConfig LJIJJLI;
    public ILuckyShareConfig LJIL;
    public ILuckyUIConfig LJJ;
    public ILuckyDogContainerConfig LJJI;
    public ILuckyCatAppDownloadConfig LJJIFFI;
    public ILuckyDogLynxInjectDataConfig LJJII;
    public ILuckyQrScanConfig LJJIII;
    public boolean LJJIIJ;
    public boolean LJJIIJZLJL;

    public ILuckyDogSecConfig getILuckyDogSecConfig() {
        return null;
    }

    public ILuckyDogAppendSchemaParamsConfig getLuckyDogAppendSchemaParamsConfig() {
        return null;
    }

    public static class Builder {
        public final LuckyDogConfig LIZ = new LuckyDogConfig();

        public LuckyDogConfig build() {
            return this.LIZ;
        }

        public Builder setADConfig(ILuckyADConfig iLuckyADConfig) {
            this.LIZ.LJIJI = iLuckyADConfig;
            return this;
        }

        public Builder setAccountConfig(ILuckyDogAccountConfig iLuckyDogAccountConfig) {
            this.LIZ.LIZIZ = iLuckyDogAccountConfig;
            return this;
        }

        public Builder setActionExecutorConfig(ILuckyDogActionExecutorConfig iLuckyDogActionExecutorConfig) {
            this.LIZ.LJIILIIL = iLuckyDogActionExecutorConfig;
            return this;
        }

        public Builder setAdapterCatConfig(ILuckyDogAdapterCatConfig iLuckyDogAdapterCatConfig) {
            this.LIZ.LJIIIIZZ = iLuckyDogAdapterCatConfig;
            return this;
        }

        public Builder setAppConfig(ILuckyDogAppConfig iLuckyDogAppConfig) {
            this.LIZ.LIZ = iLuckyDogAppConfig;
            return this;
        }

        public Builder setAuthConfig(ILuckyAuthConfig iLuckyAuthConfig) {
            this.LIZ.LJIJJ = iLuckyAuthConfig;
            return this;
        }

        public Builder setClipboardConfig(ILuckyDogClipboardConfig iLuckyDogClipboardConfig) {
            this.LIZ.LJFF = iLuckyDogClipboardConfig;
            return this;
        }

        public Builder setContainerConfig(ILuckyDogContainerConfig iLuckyDogContainerConfig) {
            this.LIZ.LJJI = iLuckyDogContainerConfig;
            return this;
        }

        public Builder setDebug(boolean z) {
            this.LIZ.LJJIIJ = z;
            return this;
        }

        public Builder setDebugConfig(ILuckyDogDebugConfig iLuckyDogDebugConfig) {
            this.LIZ.LJIILLIIL = iLuckyDogDebugConfig;
            return this;
        }

        public Builder setDialogConfig(ILuckyDogDialogConfig iLuckyDogDialogConfig) {
            this.LIZ.LIZLLL = iLuckyDogDialogConfig;
            return this;
        }

        public Builder setDownloadConfigure(ILuckyCatAppDownloadConfig iLuckyCatAppDownloadConfig) {
            this.LIZ.LJJIFFI = iLuckyCatAppDownloadConfig;
            return this;
        }

        public Builder setEventConfig(ILuckyDogEventConfig iLuckyDogEventConfig) {
            this.LIZ.LIZJ = iLuckyDogEventConfig;
            return this;
        }

        public Builder setLuckyABTestKeyConfigure(ILuckyABTestKeyConfigure iLuckyABTestKeyConfigure) {
            this.LIZ.LJIIJ = iLuckyABTestKeyConfigure;
            return this;
        }

        public Builder setLuckyCatLynxInjectDataConfig(ILuckyDogLynxInjectDataConfig iLuckyDogLynxInjectDataConfig) {
            this.LIZ.LJJII = iLuckyDogLynxInjectDataConfig;
            return this;
        }

        public Builder setLuckyQrScanConfig(ILuckyQrScanConfig iLuckyQrScanConfig) {
            this.LIZ.LJJIII = iLuckyQrScanConfig;
            return this;
        }

        public Builder setNetworkConfig(ILuckyDogNetworkConfig iLuckyDogNetworkConfig) {
            this.LIZ.LJ = iLuckyDogNetworkConfig;
            return this;
        }

        public Builder setPermissionConfig(ILuckyPermissionConfig iLuckyPermissionConfig) {
            this.LIZ.LJIJJLI = iLuckyPermissionConfig;
            return this;
        }

        public Builder setShakeConfig(ILuckyDogShakeConfig iLuckyDogShakeConfig) {
            this.LIZ.LJII = iLuckyDogShakeConfig;
            return this;
        }

        public Builder setShakeSensorConfig(ILuckyDogShakeSensorConfig iLuckyDogShakeSensorConfig) {
            this.LIZ.LJI = iLuckyDogShakeSensorConfig;
            return this;
        }

        public Builder setShareConfig(ILuckyShareConfig iLuckyShareConfig) {
            this.LIZ.LJIL = iLuckyShareConfig;
            return this;
        }

        public Builder setTagHeaderConfig(ILuckyDogTagHeaderConfig iLuckyDogTagHeaderConfig) {
            this.LIZ.LJIIIZ = iLuckyDogTagHeaderConfig;
            return this;
        }

        public Builder setUIConfig(ILuckyUIConfig iLuckyUIConfig) {
            this.LIZ.LJJ = iLuckyUIConfig;
            return this;
        }
    }

    public ILuckyADConfig getADConfig() {
        return this.LJIJI;
    }

    public ILuckyDogAccountConfig getAccountConfig() {
        return this.LIZIZ;
    }

    public ILuckyDogActionExecutorConfig getActionExecutorConfig() {
        return this.LJIILIIL;
    }

    public ILuckyDogAdapterCatConfig getAdapterCatConfig() {
        return this.LJIIIIZZ;
    }

    public ILuckyDogAppConfig getAppConfig() {
        return this.LIZ;
    }

    public ILuckyAuthConfig getAuthConfig() {
        return this.LJIJJ;
    }

    public ILuckyDogClipboardConfig getClipboardConfig() {
        return this.LJFF;
    }

    public ILuckyDogContainerConfig getContainerConfig() {
        return this.LJJI;
    }

    public ILuckyDogDebugConfig getDebugConfig() {
        return this.LJIILLIIL;
    }

    public ILuckyDogDialogConfig getDialogConfig() {
        return this.LIZLLL;
    }

    public ILuckyDogEventConfig getEventConfig() {
        return this.LIZJ;
    }

    public ILuckyABTestKeyConfigure getLuckyABTestKeyConfigure() {
        return this.LJIIJ;
    }

    public ILuckyCatAppDownloadConfig getLuckyCatAppDownloadConfig() {
        return this.LJJIFFI;
    }

    public ILuckyDogLynxInjectDataConfig getLuckyDogLynxInjectDataConfig() {
        return this.LJJII;
    }

    public ILuckyQrScanConfig getLuckyQrScanConfig() {
        return this.LJJIII;
    }

    public ILuckyDogNetworkConfig getNetworkConfig() {
        return this.LJ;
    }

    public ILuckyDogPendantConfig getPendantConfig() {
        return this.LJIIJJI;
    }

    public ILuckyPermissionConfig getPermissionConfig() {
        return this.LJIJJLI;
    }

    public ILuckyDogPrecisionFuseConfig getPrecisionFuseConfig() {
        return this.LJIIZILJ;
    }

    public ILuckyDogShakeConfig getShakeConfig() {
        return this.LJII;
    }

    public ILuckyDogShakeSensorConfig getShakeSensorConfig() {
        return this.LJI;
    }

    public ILuckyShareConfig getShareConfig() {
        return this.LJIL;
    }

    public ILuckyDogTagHeaderConfig getTagHeaderConfig() {
        return this.LJIIIZ;
    }

    public ILuckyUIConfig getUIConfig() {
        return this.LJJ;
    }

    public boolean isBoe() {
        return this.LJJIIJZLJL;
    }

    public boolean isDebug() {
        return this.LJJIIJ;
    }
}
