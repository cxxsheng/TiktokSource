package com.bytedance.minigame.merge.appbase.service.protocol.storage.entity;

/* loaded from: classes30.dex */
public class BaseStorageResult {
    public int errorType;
    public String extraInfo;
    public boolean success;

    public int getErrorType() {
        return this.errorType;
    }

    public String getExtraInfo() {
        return this.extraInfo;
    }

    public boolean isSuccess() {
        return this.success;
    }

    public BaseStorageResult(boolean z) {
        this.success = z;
    }

    public BaseStorageResult(int i, String str) {
        this.errorType = i;
        this.extraInfo = str;
    }
}
