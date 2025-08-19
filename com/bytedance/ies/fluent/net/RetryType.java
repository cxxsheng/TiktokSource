package com.bytedance.ies.fluent.net;

/* loaded from: classes42.dex */
public enum RetryType {
    ANY,
    REFRESH,
    PREPEND,
    APPEND;

    public final boolean supportAppend() {
        if (this != ANY && this != APPEND) {
            return false;
        }
        return true;
    }

    public final boolean supportPrepend() {
        if (this != ANY && this != PREPEND) {
            return false;
        }
        return true;
    }

    public final boolean supportRefresh() {
        if (this != ANY && this != REFRESH) {
            return false;
        }
        return true;
    }
}
