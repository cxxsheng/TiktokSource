package com.bytedance.bdp.serviceapi.hostimpl.pay.model;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes35.dex */
public final class WxMpPayParamEntity {
    public String appId;
    public int miniProgramType;
    public String originArgs;
    public String path;
    public String userName;

    public final String getAppId() {
        return this.appId;
    }

    public final int getMiniProgramType() {
        return this.miniProgramType;
    }

    public final String getOriginArgs() {
        return this.originArgs;
    }

    public final String getPath() {
        return this.path;
    }

    public final String getUserName() {
        return this.userName;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{userName: ");
        sb.append(this.userName);
        sb.append(",path: ");
        sb.append(this.path);
        sb.append(",miniProgramType: ");
        sb.append(this.miniProgramType);
        sb.append(",originArgs:");
        sb.append(this.originArgs);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public final void setAppId(String str) {
        this.appId = str;
    }

    public final void setMiniProgramType(int i) {
        this.miniProgramType = i;
    }

    public final void setOriginArgs(String str) {
        this.originArgs = str;
    }

    public final void setPath(String str) {
        this.path = str;
    }

    public final void setUserName(String str) {
        this.userName = str;
    }
}
