package com.bytedance.oscar.channel.model;

/* loaded from: classes14.dex */
public final class BindDeviceModel {
    public String udid = "";
    public String did = "";
    public String user = "";

    public final String getDid() {
        return this.did;
    }

    public final String getUdid() {
        return this.udid;
    }

    public final String getUser() {
        return this.user;
    }

    public final void setDid(String str) {
        this.did = str;
    }

    public final void setUdid(String str) {
        this.udid = str;
    }

    public final void setUser(String str) {
        this.user = str;
    }
}
