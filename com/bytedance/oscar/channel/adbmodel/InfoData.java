package com.bytedance.oscar.channel.adbmodel;

import com.bytedance.oscar.channel.model.AppInfo;

/* loaded from: classes14.dex */
public final class InfoData {
    public AppInfo appInfo = new AppInfo();
    public DeviceInfo deviceInfo = new DeviceInfo();
    public SessionInfo sessionInfo = new SessionInfo();

    public final AppInfo getAppInfo() {
        return this.appInfo;
    }

    public final DeviceInfo getDeviceInfo() {
        return this.deviceInfo;
    }

    public final SessionInfo getSessionInfo() {
        return this.sessionInfo;
    }

    public final void setAppInfo(AppInfo appInfo) {
        this.appInfo = appInfo;
    }

    public final void setDeviceInfo(DeviceInfo deviceInfo) {
        this.deviceInfo = deviceInfo;
    }

    public final void setSessionInfo(SessionInfo sessionInfo) {
        this.sessionInfo = sessionInfo;
    }
}
