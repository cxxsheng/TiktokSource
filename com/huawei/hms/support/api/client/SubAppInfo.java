package com.huawei.hms.support.api.client;

/* loaded from: classes3.dex */
public class SubAppInfo {
    public String a;

    public String getSubAppID() {
        return this.a;
    }

    public void setSubAppInfoID(String str) {
        this.a = str;
    }

    public SubAppInfo(String str) {
        this.a = str;
    }

    public SubAppInfo(SubAppInfo subAppInfo) {
        if (subAppInfo != null) {
            this.a = subAppInfo.getSubAppID();
        }
    }
}
