package com.bytedance.ug.sdk.luckydog.api.model;

import com.bytedance.ug.sdk.luckydog.tokenunion.model.TokenUnionConfig;
import java.util.List;

/* loaded from: classes37.dex */
public class AppExtraConfig {
    public boolean enableActCommonInterceptOpt;
    public boolean enableActCommonParseOptimize;
    public boolean enableActivityStageDelayInit;
    public boolean enableAdapterTimer;
    public boolean enableAppActiveDelayReport;
    public boolean enableAutoStaticSettingsCacheSnapshot;
    public boolean enableDogSettingsDelayRequest;
    public boolean enableDynamicSettingsCacheSnapshot;
    public boolean enableFreqCheckInterceptOpt;
    public boolean enableLoadingDialogDataByPopupGet;
    public boolean enableStaticSettingsCacheSnapshot;
    public AppInfo mAppInfo;
    public boolean mAutoDownloadInMarket;
    public boolean mEnableContainer;
    public boolean mEnableCrossZoneCheck;
    public boolean mEnableDogSchemaInterceptor;
    public boolean mEnableDogSettingsListenerOptimize;
    public boolean mEnableNetWorkColour;
    public int mGeckoEnvType;
    public boolean mIsCloseDataCopy;
    public boolean mIsEnableCleanSnapshot;
    public boolean mIsEnableDiversionDelay;
    public boolean mIsEnableMemoryOptimize;
    public boolean mIsEnablePayTributeDelay;
    public boolean mIsForbidGlobalShake;
    public boolean mIsForbidLink;
    public boolean mIsForbidShakeAdapter;
    public boolean mIsForbidTabView;
    public boolean mIsForbidTask;
    public boolean mIsOverSea;
    public boolean mIsPendantInflateFromApplication;
    public boolean mIsUseDyJsonToJSON;
    public int mWSChannelFPID;
    public List<String> useBulletPrefetchPathList;
    public String mMonitorHost = "";
    public String mPpeEvn = "";
    public String mGeckoPpeEvn = "";
    public String mWSChannelKey = "";
    public long mCrossLaunchVerifyWaitTime = 1000;
    public long mCrossReportWaitDidTime = 2000;
    public TokenUnionConfig.ACT_COMMON_PARSE_TYPE actCommonParseType = TokenUnionConfig.ACT_COMMON_PARSE_TYPE.UNKNOWN;

    public static class Builder {
        public final AppExtraConfig LIZ = new AppExtraConfig();

        public AppExtraConfig build() {
            return this.LIZ;
        }

        public Builder enableContainer(boolean z) {
            this.LIZ.mEnableContainer = z;
            return this;
        }

        public Builder setAppInfo(AppInfo appInfo) {
            this.LIZ.mAppInfo = appInfo;
            return this;
        }

        public Builder setForbidGlobalShake(boolean z) {
            this.LIZ.mIsForbidGlobalShake = z;
            return this;
        }

        public Builder setGeckoPpeEvn(String str) {
            this.LIZ.mGeckoPpeEvn = str;
            return this;
        }

        public Builder setPpeEvn(String str) {
            this.LIZ.mPpeEvn = str;
            return this;
        }
    }

    public boolean enableContainer() {
        return this.mEnableContainer;
    }

    public boolean enableDogSchemaInterceptor() {
        return this.mEnableDogSchemaInterceptor;
    }

    public boolean enableDogSettingsListenerOptimize() {
        return this.mEnableDogSettingsListenerOptimize;
    }

    public TokenUnionConfig.ACT_COMMON_PARSE_TYPE getActCommonParseType() {
        return this.actCommonParseType;
    }

    public AppInfo getAppInfo() {
        return this.mAppInfo;
    }

    public long getCrossLaunchVerifyWaitTime() {
        return this.mCrossLaunchVerifyWaitTime;
    }

    public long getCrossReportWaitDidTime() {
        return this.mCrossReportWaitDidTime;
    }

    public int getGeckoEnvType() {
        return this.mGeckoEnvType;
    }

    public String getGeckoPpeEvn() {
        return this.mGeckoPpeEvn;
    }

    public String getMonitorHost() {
        return this.mMonitorHost;
    }

    public String getPpeEvn() {
        return this.mPpeEvn;
    }

    public List<String> getUseBulletPrefetchPathList() {
        return this.useBulletPrefetchPathList;
    }

    public int getWSChannelFPID() {
        return this.mWSChannelFPID;
    }

    public String getWSChannelKey() {
        return this.mWSChannelKey;
    }

    public boolean isAutoDownloadInMarket() {
        return this.mAutoDownloadInMarket;
    }

    public boolean isCloseDataCopy() {
        return this.mIsCloseDataCopy;
    }

    public boolean isEnableActCommonInterceptOpt() {
        return this.enableActCommonInterceptOpt;
    }

    public boolean isEnableActCommonParseOptimize() {
        return this.enableActCommonParseOptimize;
    }

    public boolean isEnableActivityStageDelayInit() {
        return this.enableActivityStageDelayInit;
    }

    public boolean isEnableAdapterTimer() {
        return this.enableAdapterTimer;
    }

    public boolean isEnableAppActiveDelayReport() {
        return this.enableAppActiveDelayReport;
    }

    public boolean isEnableAutoStaticSettingsCacheSnapshot() {
        return this.enableAutoStaticSettingsCacheSnapshot;
    }

    public boolean isEnableCleanSnapshot() {
        return this.mIsEnableCleanSnapshot;
    }

    public boolean isEnableCrossZoneCheck() {
        return this.mEnableCrossZoneCheck;
    }

    public boolean isEnableDiversionDelay() {
        return this.mIsEnableDiversionDelay;
    }

    public boolean isEnableDogSettingsDelayRequest() {
        return this.enableDogSettingsDelayRequest;
    }

    public boolean isEnableDynamicSettingsCacheSnapshot() {
        return this.enableDynamicSettingsCacheSnapshot;
    }

    public boolean isEnableFreqCheckInterceptOpt() {
        return this.enableFreqCheckInterceptOpt;
    }

    public boolean isEnableLoadingDialogDataByPopupGet() {
        return this.enableLoadingDialogDataByPopupGet;
    }

    public boolean isEnableMemoryOptimize() {
        return this.mIsEnableMemoryOptimize;
    }

    public boolean isEnableNetWorkColour() {
        return this.mEnableNetWorkColour;
    }

    public boolean isEnablePayTributeDelay() {
        return this.mIsEnablePayTributeDelay;
    }

    public boolean isEnableStaticSettingsCacheSnapshot() {
        return this.enableStaticSettingsCacheSnapshot;
    }

    public boolean isForbidGlobalShake() {
        return this.mIsForbidGlobalShake;
    }

    public boolean isForbidLink() {
        return this.mIsForbidLink;
    }

    public boolean isForbidShakeAdapter() {
        return this.mIsForbidShakeAdapter;
    }

    public boolean isForbidTabView() {
        return this.mIsForbidTabView;
    }

    public boolean isForbidTask() {
        return this.mIsForbidTask;
    }

    public boolean isOverSea() {
        return this.mIsOverSea;
    }

    public boolean isPendantInflateFromApplication() {
        return this.mIsPendantInflateFromApplication;
    }

    public boolean isUseDyJsonToJSON() {
        return this.mIsUseDyJsonToJSON;
    }
}
