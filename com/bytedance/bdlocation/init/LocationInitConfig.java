package com.bytedance.bdlocation.init;

import android.app.Application;
import android.content.Context;
import com.bytedance.bdlocation.callback.BDRestrictedMode;
import com.bytedance.bdlocation.callback.IDYHostInfoProvider;
import com.bytedance.bdlocation.callback.ILocationInfoExtra;
import com.bytedance.bdlocation.callback.IPermissionChecker;
import com.bytedance.bdlocation.event.IEventManager;
import com.bytedance.bdlocation.log.Logger;
import com.bytedance.bdlocation.log.Printer;
import com.bytedance.bdlocation.network.ICustomNetworkApi;
import com.bytedance.bdlocation.utils.background.BackgroundProvider;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Locale;
import java.util.Map;

/* loaded from: classes41.dex */
public class LocationInitConfig {
    public boolean isPrivacyConfirmed;
    public long mAppBootTime;
    public BackgroundProvider mBackgroundProvider;
    public Map<String, Object> mBpeaCerts;
    public Context mContext;
    public IDYHostInfoProvider mDYHostInfoProvider;
    public boolean mDebug;
    public boolean mEnableBackgroundLocation;
    public boolean mEnableHARCollect;
    public IEventManager mEventManager;
    public ILocationInfoExtra mILocationInfoExtra;
    public Locale mLocale;
    public ICustomNetworkApi mNetworkApi;
    public IPermissionChecker mPermissionChecker;
    public boolean mPollingUpload;
    public Printer mPrinter;
    public BDRestrictedMode mRestrictedMode;
    public String mWorldView;
    public String mDid = "";
    public String mAppId = "";
    public String mChannel = "";
    public String mAppVersion = "";
    public String mUpdateVersionCode = "";
    public String mPackageName = "";
    public String mBaseUrl = "";
    public int mLocateType = 3;
    public boolean mEnableSelfStartService = true;

    public static class Builder {
        public long mAppBootTime;
        public BackgroundProvider mBackgroundProvider;
        public Map<String, Object> mBpeaCerts;
        public Context mContext;
        public IDYHostInfoProvider mDYHostInfoProvider;
        public boolean mDebug;
        public boolean mEnableBackgroundLocation;
        public boolean mEnableHARService;
        public IEventManager mEventManager;
        public ILocationInfoExtra mILocationInfoExtra;
        public boolean mIsPrivacyConfirmed;
        public Locale mLocale;
        public ICustomNetworkApi mNetworkApi;
        public IPermissionChecker mPermissionChecker;
        public boolean mPollingUpload;
        public Printer mPrinter;
        public BDRestrictedMode mRestrictedMode;
        public String mWorldView;
        public String mBaseUrl = "";
        public String mDid = "";
        public String mAppId = "";
        public String mChannel = "";
        public String mAppVersion = "";
        public String mUpdateVersionCode = "";
        public String mPackageName = "";
        public int mLocateType = 3;
        public boolean mEnableSelfStartService = true;

        public int getLocateType() {
            return this.mLocateType;
        }

        public LocationInitConfig build() {
            LocationInitConfig locationInitConfig = new LocationInitConfig();
            locationInitConfig.setBaseUrl(this.mBaseUrl);
            locationInitConfig.setRestrictedMode(this.mRestrictedMode);
            locationInitConfig.setCustomNetworkApi(this.mNetworkApi);
            locationInitConfig.setDid(this.mDid);
            locationInitConfig.setAppId(this.mAppId);
            locationInitConfig.setChannel(this.mChannel);
            locationInitConfig.setAppVersion(this.mAppVersion);
            locationInitConfig.setUpdateVersionCode(this.mUpdateVersionCode);
            locationInitConfig.setPackageName(this.mPackageName);
            locationInitConfig.setContext(this.mContext);
            locationInitConfig.setPrivacyConfirmed(this.mIsPrivacyConfirmed);
            locationInitConfig.setDebug(this.mDebug);
            locationInitConfig.setBpeaCerts(this.mBpeaCerts);
            locationInitConfig.setWorldView(this.mWorldView);
            locationInitConfig.setLocale(this.mLocale);
            locationInitConfig.setALogPrinter(this.mPrinter);
            locationInitConfig.setPollingUpload(this.mPollingUpload);
            locationInitConfig.setBackgroundProvider(this.mBackgroundProvider);
            locationInitConfig.setEventManager(this.mEventManager);
            locationInitConfig.setLocateType(this.mLocateType);
            locationInitConfig.setEnableHARCollect(this.mEnableHARService);
            locationInitConfig.setAppBootTime(this.mAppBootTime);
            locationInitConfig.setILocationInfoExtra(this.mILocationInfoExtra);
            locationInitConfig.setDYHostInfoProvider(this.mDYHostInfoProvider);
            locationInitConfig.setPermissionChecker(this.mPermissionChecker);
            locationInitConfig.setEnableBackgroundLocation(this.mEnableBackgroundLocation);
            locationInitConfig.setEnableSelfStartService(this.mEnableSelfStartService);
            return locationInitConfig;
        }

        public Builder isPrivacyConfirmed(boolean z) {
            this.mIsPrivacyConfirmed = z;
            return this;
        }

        public Builder setALogPrinter(Printer printer) {
            this.mPrinter = printer;
            return this;
        }

        public Builder setAppId(String str) {
            this.mAppId = str;
            return this;
        }

        public Builder setAppVersion(String str) {
            this.mAppVersion = str;
            return this;
        }

        public Builder setBackgroundProvider(BackgroundProvider backgroundProvider) {
            this.mBackgroundProvider = backgroundProvider;
            return this;
        }

        public Builder setBaseUrl(String str) {
            this.mBaseUrl = str;
            return this;
        }

        public Builder setBpeaCerts(Map<String, Object> map) {
            this.mBpeaCerts = map;
            return this;
        }

        public Builder setChannel(String str) {
            this.mChannel = str;
            return this;
        }

        public Builder setCustomNetworkApi(ICustomNetworkApi iCustomNetworkApi) {
            this.mNetworkApi = iCustomNetworkApi;
            return this;
        }

        public Builder setDYHostInfoProvider(IDYHostInfoProvider iDYHostInfoProvider) {
            this.mDYHostInfoProvider = iDYHostInfoProvider;
            return this;
        }

        public Builder setDebug(boolean z) {
            this.mDebug = z;
            return this;
        }

        public Builder setDid(String str) {
            this.mDid = str;
            return this;
        }

        public Builder setEnableBackgroundLocation(boolean z) {
            this.mEnableBackgroundLocation = z;
            return this;
        }

        public Builder setEnableHARCollect(boolean z) {
            this.mEnableHARService = z;
            return this;
        }

        public Builder setEnableSelfStartService(boolean z) {
            this.mEnableSelfStartService = z;
            return this;
        }

        public Builder setEventManager(IEventManager iEventManager) {
            this.mEventManager = iEventManager;
            return this;
        }

        public Builder setILocationInfoExtra(ILocationInfoExtra iLocationInfoExtra) {
            this.mILocationInfoExtra = iLocationInfoExtra;
            return this;
        }

        public Builder setLocal(Locale locale) {
            this.mLocale = locale;
            return this;
        }

        public Builder setLocateType(int i) {
            this.mLocateType = i;
            return this;
        }

        public Builder setPackageName(String str) {
            this.mPackageName = str;
            return this;
        }

        public Builder setPermissionChecker(IPermissionChecker iPermissionChecker) {
            this.mPermissionChecker = iPermissionChecker;
            return this;
        }

        public Builder setPollingUpload(boolean z) {
            this.mPollingUpload = z;
            return this;
        }

        public Builder setRestrictedMode(BDRestrictedMode bDRestrictedMode) {
            this.mRestrictedMode = bDRestrictedMode;
            return this;
        }

        public Builder setUpdateVersionCode(String str) {
            this.mUpdateVersionCode = str;
            return this;
        }

        public Builder setWorldView(String str) {
            this.mWorldView = str;
            return this;
        }

        public Builder setAppBootTime(long j) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("appBootTime:");
            sb.append(j);
            Logger.i(StringBuilderCache.release(sb));
            this.mAppBootTime = j;
            return this;
        }

        public Builder(Application application) {
            if (application != null) {
                Context applicationContext = application.getApplicationContext();
                this.mContext = applicationContext != null ? applicationContext : application;
                return;
            }
            throw new RuntimeException("context must not be null");
        }
    }

    public boolean enableBackgroundLocation() {
        return this.mEnableBackgroundLocation;
    }

    public boolean enableSelfStartService() {
        return this.mEnableSelfStartService;
    }

    public Printer getALogPrinter() {
        return this.mPrinter;
    }

    public long getAppBootTime() {
        return this.mAppBootTime;
    }

    public String getAppId() {
        return this.mAppId;
    }

    public String getAppVersion() {
        return this.mAppVersion;
    }

    public BackgroundProvider getBackgroundProvider() {
        return this.mBackgroundProvider;
    }

    public String getBaseUrl() {
        return this.mBaseUrl;
    }

    public Map<String, Object> getBpeaCerts() {
        return this.mBpeaCerts;
    }

    public String getChannel() {
        return this.mChannel;
    }

    public Context getContext() {
        return this.mContext;
    }

    public ICustomNetworkApi getCustomNetworkApi() {
        return this.mNetworkApi;
    }

    public IDYHostInfoProvider getDYHostInfoProvider() {
        return this.mDYHostInfoProvider;
    }

    public boolean getDebug() {
        return this.mDebug;
    }

    public String getDid() {
        return this.mDid;
    }

    public IEventManager getEventManager() {
        return this.mEventManager;
    }

    public ILocationInfoExtra getILocationInfoExtra() {
        return this.mILocationInfoExtra;
    }

    public Locale getLocale() {
        return this.mLocale;
    }

    public int getLocateType() {
        return this.mLocateType;
    }

    public String getPackageName() {
        return this.mPackageName;
    }

    public IPermissionChecker getPermissionChecker() {
        return this.mPermissionChecker;
    }

    public BDRestrictedMode getRestrictedMode() {
        return this.mRestrictedMode;
    }

    public String getUpdateVersionCode() {
        return this.mUpdateVersionCode;
    }

    public String getWorldView() {
        return this.mWorldView;
    }

    public boolean isEnableHARCollect() {
        return this.mEnableHARCollect;
    }

    public boolean isPollingUpload() {
        return this.mPollingUpload;
    }

    public boolean isPrivacyConfirmed() {
        return this.isPrivacyConfirmed;
    }

    public void setALogPrinter(Printer printer) {
        this.mPrinter = printer;
    }

    public void setAppBootTime(long j) {
        this.mAppBootTime = j;
    }

    public void setAppId(String str) {
        this.mAppId = str;
    }

    public void setAppVersion(String str) {
        this.mAppVersion = str;
    }

    public void setBackgroundProvider(BackgroundProvider backgroundProvider) {
        this.mBackgroundProvider = backgroundProvider;
    }

    public void setBaseUrl(String str) {
        this.mBaseUrl = str;
    }

    public void setBpeaCerts(Map<String, Object> map) {
        this.mBpeaCerts = map;
    }

    public void setChannel(String str) {
        this.mChannel = str;
    }

    public void setContext(Context context) {
        this.mContext = context;
    }

    public void setCustomNetworkApi(ICustomNetworkApi iCustomNetworkApi) {
        this.mNetworkApi = iCustomNetworkApi;
    }

    public void setDYHostInfoProvider(IDYHostInfoProvider iDYHostInfoProvider) {
        this.mDYHostInfoProvider = iDYHostInfoProvider;
    }

    public void setDebug(boolean z) {
        this.mDebug = z;
    }

    public void setDid(String str) {
        this.mDid = str;
    }

    public void setEnableBackgroundLocation(boolean z) {
        this.mEnableBackgroundLocation = z;
    }

    public void setEnableHARCollect(boolean z) {
        this.mEnableHARCollect = z;
    }

    public void setEnableSelfStartService(boolean z) {
        this.mEnableSelfStartService = z;
    }

    public void setEventManager(IEventManager iEventManager) {
        this.mEventManager = iEventManager;
    }

    public void setILocationInfoExtra(ILocationInfoExtra iLocationInfoExtra) {
        this.mILocationInfoExtra = iLocationInfoExtra;
    }

    public void setLocale(Locale locale) {
        this.mLocale = locale;
    }

    public void setLocateType(int i) {
        this.mLocateType = i;
    }

    public void setPackageName(String str) {
        this.mPackageName = str;
    }

    public void setPermissionChecker(IPermissionChecker iPermissionChecker) {
        this.mPermissionChecker = iPermissionChecker;
    }

    public void setPollingUpload(boolean z) {
        this.mPollingUpload = z;
    }

    public void setPrivacyConfirmed(boolean z) {
        this.isPrivacyConfirmed = z;
    }

    public void setRestrictedMode(BDRestrictedMode bDRestrictedMode) {
        this.mRestrictedMode = bDRestrictedMode;
    }

    public void setUpdateVersionCode(String str) {
        this.mUpdateVersionCode = str;
    }

    public void setWorldView(String str) {
        this.mWorldView = str;
    }
}
