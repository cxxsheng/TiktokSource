package com.bytedance.ies.fluent.status;

/* loaded from: classes42.dex */
public enum RefreshStatus {
    INIT,
    LOADING,
    SUCCESS,
    FAILED;

    public final boolean isRefreshing() {
        if (this == LOADING) {
            return true;
        }
        return false;
    }

    public final boolean isSuccess() {
        if (this == SUCCESS) {
            return true;
        }
        return false;
    }
}
