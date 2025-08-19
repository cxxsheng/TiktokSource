package com.bytedance.oscar.channel.model;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes14.dex */
public final class UploadGestures {
    public AppInfo appInfo;
    public DeviceInfo deviceInfo;
    public Extra extra;
    public Logs logs;
    public SessionInfo sessionInfo;

    @SerializedName("tos_network_url")
    public String tosNetworkUrl;
    public String screenRecordURL = "";

    @SerializedName("mock_url")
    public String mockUrl = "";

    @SerializedName("tos_gesture_url")
    public String tosGestureUrl = "";
    public List<OptionModel> operations = new ArrayList();

    public static final class AppInfo {
        public int productId;
        public String platformName = "";
        public String versionName = "";
        public String bundleVersion = "";
        public String appName = "";
        public String appID = "";
        public String bundleIdentifier = "";
        public String currentChannel = "";
        public String appDisplayName = "";

        public final String getAppDisplayName() {
            return this.appDisplayName;
        }

        public final String getAppID() {
            return this.appID;
        }

        public final String getAppName() {
            return this.appName;
        }

        public final String getBundleIdentifier() {
            return this.bundleIdentifier;
        }

        public final String getBundleVersion() {
            return this.bundleVersion;
        }

        public final String getCurrentChannel() {
            return this.currentChannel;
        }

        public final String getPlatformName() {
            return this.platformName;
        }

        public final int getProductId() {
            return this.productId;
        }

        public final String getVersionName() {
            return this.versionName;
        }

        public final void setAppDisplayName(String str) {
            this.appDisplayName = str;
        }

        public final void setAppID(String str) {
            this.appID = str;
        }

        public final void setAppName(String str) {
            this.appName = str;
        }

        public final void setBundleIdentifier(String str) {
            this.bundleIdentifier = str;
        }

        public final void setBundleVersion(String str) {
            this.bundleVersion = str;
        }

        public final void setCurrentChannel(String str) {
            this.currentChannel = str;
        }

        public final void setPlatformName(String str) {
            this.platformName = str;
        }

        public final void setProductId(int i) {
            this.productId = i;
        }

        public final void setVersionName(String str) {
            this.versionName = str;
        }
    }

    public static final class DeviceInfo {
        public String platformName = "";
        public String platformString = "";
        public String did = "";

        @SerializedName("OSVersion")
        public String oSVersion = "";
        public String platform = "";
        public String udid = "";
        public String resolutionString = "";
        public String isIPhoneXSeries = "";

        public final String getDid() {
            return this.did;
        }

        public final String getOSVersion() {
            return this.oSVersion;
        }

        public final String getPlatform() {
            return this.platform;
        }

        public final String getPlatformName() {
            return this.platformName;
        }

        public final String getPlatformString() {
            return this.platformString;
        }

        public final String getResolutionString() {
            return this.resolutionString;
        }

        public final String getUdid() {
            return this.udid;
        }

        public final String isIPhoneXSeries() {
            return this.isIPhoneXSeries;
        }

        public final void setDid(String str) {
            this.did = str;
        }

        public final void setIPhoneXSeries(String str) {
            this.isIPhoneXSeries = str;
        }

        public final void setOSVersion(String str) {
            this.oSVersion = str;
        }

        public final void setPlatform(String str) {
            this.platform = str;
        }

        public final void setPlatformName(String str) {
            this.platformName = str;
        }

        public final void setPlatformString(String str) {
            this.platformString = str;
        }

        public final void setResolutionString(String str) {
            this.resolutionString = str;
        }

        public final void setUdid(String str) {
            this.udid = str;
        }
    }

    public static final class Extra {
        public int timeDelay;

        public final int getTimeDelay() {
            return this.timeDelay;
        }

        public final void setTimeDelay(int i) {
            this.timeDelay = i;
        }
    }

    public static final class Logs {
        public String alog = "";
        public String sdklog = "";

        public final String getAlog() {
            return this.alog;
        }

        public final String getSdklog() {
            return this.sdklog;
        }

        public final void setAlog(String str) {
            this.alog = str;
        }

        public final void setSdklog(String str) {
            this.sdklog = str;
        }
    }

    public static final class SessionInfo {
        public String sessionId = "";

        public final String getSessionId() {
            return this.sessionId;
        }

        public final void setSessionId(String str) {
            this.sessionId = str;
        }
    }

    public final AppInfo getAppInfo() {
        return this.appInfo;
    }

    public final DeviceInfo getDeviceInfo() {
        return this.deviceInfo;
    }

    public final Extra getExtra() {
        return this.extra;
    }

    public final Logs getLogs() {
        return this.logs;
    }

    public final String getMockUrl() {
        return this.mockUrl;
    }

    public final List<OptionModel> getOperations() {
        return this.operations;
    }

    public final String getScreenRecordURL() {
        return this.screenRecordURL;
    }

    public final SessionInfo getSessionInfo() {
        return this.sessionInfo;
    }

    public final String getTosGestureUrl() {
        return this.tosGestureUrl;
    }

    public final String getTosNetworkUrl() {
        return this.tosNetworkUrl;
    }

    public final void setAppInfo(AppInfo appInfo) {
        this.appInfo = appInfo;
    }

    public final void setDeviceInfo(DeviceInfo deviceInfo) {
        this.deviceInfo = deviceInfo;
    }

    public final void setExtra(Extra extra) {
        this.extra = extra;
    }

    public final void setLogs(Logs logs) {
        this.logs = logs;
    }

    public final void setMockUrl(String str) {
        this.mockUrl = str;
    }

    public final void setOperations(List<OptionModel> list) {
        this.operations = list;
    }

    public final void setScreenRecordURL(String str) {
        this.screenRecordURL = str;
    }

    public final void setSessionInfo(SessionInfo sessionInfo) {
        this.sessionInfo = sessionInfo;
    }

    public final void setTosGestureUrl(String str) {
        this.tosGestureUrl = str;
    }

    public final void setTosNetworkUrl(String str) {
        this.tosNetworkUrl = str;
    }
}
