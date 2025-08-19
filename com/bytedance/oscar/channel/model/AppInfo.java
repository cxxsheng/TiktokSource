package com.bytedance.oscar.channel.model;

/* loaded from: classes14.dex */
public final class AppInfo {
    public String appID;
    public String appName;
    public String bundleIdentifier;
    public String currentChannel;
    public String platformName;
    public String versionName;

    public final String getAppID() {
        return this.appID;
    }

    public final String getAppName() {
        return this.appName;
    }

    public final String getBundleIdentifier() {
        return this.bundleIdentifier;
    }

    public final String getCurrentChannel() {
        return this.currentChannel;
    }

    public final String getPlatformName() {
        return this.platformName;
    }

    public final String getVersionName() {
        return this.versionName;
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

    public final void setCurrentChannel(String str) {
        this.currentChannel = str;
    }

    public final void setPlatformName(String str) {
        this.platformName = str;
    }

    public final void setVersionName(String str) {
        this.versionName = str;
    }
}
