package com.tt.miniapphost.entity;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes4.dex */
public class AppRunningEntity {
    public String appId;
    public String appName;
    public boolean isGame;
    public boolean isSpecial;
    public String preAppId;
    public String uniqueId;

    public String getAppId() {
        return this.appId;
    }

    public String getAppName() {
        return this.appName;
    }

    public String getPreAppId() {
        return this.preAppId;
    }

    public String getUniqueId() {
        return this.uniqueId;
    }

    public boolean isGame() {
        return this.isGame;
    }

    public boolean isSpecial() {
        return this.isSpecial;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{appId: ");
        sb.append(this.appId);
        sb.append(", uniqueId: ");
        sb.append(this.uniqueId);
        sb.append(", appName: ");
        sb.append(this.appName);
        sb.append(", isGame: ");
        sb.append(this.isGame);
        sb.append(", isSpecial: ");
        sb.append(this.isSpecial);
        sb.append(", preAppId: ");
        sb.append(this.preAppId);
        sb.append("}");
        return StringBuilderCache.release(sb);
    }

    public void setAppId(String str) {
        this.appId = str;
    }

    public void setAppName(String str) {
        this.appName = str;
    }

    public void setGame(boolean z) {
        this.isGame = z;
    }

    public void setPreAppId(String str) {
        this.preAppId = str;
    }

    public void setSpecial(boolean z) {
        this.isSpecial = z;
    }

    public void setUniqueId(String str) {
        this.uniqueId = str;
    }
}
