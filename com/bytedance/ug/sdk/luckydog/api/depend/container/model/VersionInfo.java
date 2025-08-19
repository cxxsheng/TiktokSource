package com.bytedance.ug.sdk.luckydog.api.depend.container.model;

/* loaded from: classes.dex */
public class VersionInfo {
    public long LIZ;
    public long LIZJ;
    public String LIZIZ = "";
    public String LIZLLL = "";
    public String LJ = "";

    public long getHostSDKVersionCode() {
        return this.LIZ;
    }

    public String getHostSDKVersionName() {
        return this.LIZIZ;
    }

    public String getLynxVersionName() {
        return this.LJ;
    }

    public long getPluginSDKVersionCode() {
        return this.LIZJ;
    }

    public String getPluginSDKVersionName() {
        return this.LIZLLL;
    }

    public void setHostSDKVersionCode(long j) {
        this.LIZ = j;
    }

    public void setHostSDKVersionName(String str) {
        this.LIZIZ = str;
    }

    public void setLynxVersionName(String str) {
        this.LJ = str;
    }

    public void setPluginSDKVersionCode(long j) {
        this.LIZJ = j;
    }

    public void setPluginSDKVersionName(String str) {
        this.LIZLLL = str;
    }
}
