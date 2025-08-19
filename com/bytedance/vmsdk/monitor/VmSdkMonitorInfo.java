package com.bytedance.vmsdk.monitor;

import android.content.Context;

/* loaded from: classes21.dex */
public class VmSdkMonitorInfo {
    public String appVersion;
    public String channel;
    public Context context;
    public String deviceId;
    public String hostAid;
    public boolean oversea;
    public String updateVersionCode;

    public String getAppVersion() {
        return this.appVersion;
    }

    public String getChannel() {
        return this.channel;
    }

    public Context getContext() {
        return this.context;
    }

    public String getDeviceId() {
        return this.deviceId;
    }

    public String getHostAid() {
        return this.hostAid;
    }

    public String getUpdateVersionCode() {
        return this.updateVersionCode;
    }

    public boolean isOversea() {
        return this.oversea;
    }

    public VmSdkMonitorInfo(String str, String str2, String str3, String str4, String str5) {
        this.deviceId = str;
        this.channel = str2;
        this.hostAid = str3;
        this.appVersion = str4;
        this.updateVersionCode = str5;
    }

    public VmSdkMonitorInfo(String str, String str2, String str3, String str4, String str5, Context context, boolean z) {
        this.deviceId = str;
        this.channel = str2;
        this.hostAid = str3;
        this.appVersion = str4;
        this.updateVersionCode = str5;
        this.context = context;
        this.oversea = z;
    }
}
