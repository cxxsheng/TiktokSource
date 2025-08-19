package com.bytedance.oscar.channel.adbmodel;

/* loaded from: classes14.dex */
public final class DeviceInfo {
    public String udid = "";
    public String resolutionString = "";
    public String did = "";

    public final String getDid() {
        return this.did;
    }

    public final String getResolutionString() {
        return this.resolutionString;
    }

    public final String getUdid() {
        return this.udid;
    }

    public final void setDid(String str) {
        this.did = str;
    }

    public final void setResolutionString(String str) {
        this.resolutionString = str;
    }

    public final void setUdid(String str) {
        this.udid = str;
    }
}
