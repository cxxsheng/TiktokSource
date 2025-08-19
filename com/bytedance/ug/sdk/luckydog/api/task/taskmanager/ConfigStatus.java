package com.bytedance.ug.sdk.luckydog.api.task.taskmanager;

/* loaded from: classes13.dex */
public enum ConfigStatus {
    NotReady(-1, "not ready"),
    ReadyAndOpen(1, "ready and open"),
    ReadyButClose(0, "ready but close");

    public final String desc;
    public final int status;

    public final String getDesc() {
        return this.desc;
    }

    public final int getStatus() {
        return this.status;
    }

    ConfigStatus(int i, String str) {
        this.status = i;
        this.desc = str;
    }
}
