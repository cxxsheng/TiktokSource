package com.bytedance.oscar.channel.adbmodel;

/* loaded from: classes14.dex */
public final class SessionInfo {
    public boolean isLogin = true;
    public String uid = "";

    public final String getUid() {
        return this.uid;
    }

    public final boolean isLogin() {
        return this.isLogin;
    }

    public final void setLogin(boolean z) {
        this.isLogin = z;
    }

    public final void setUid(String str) {
        this.uid = str;
    }
}
