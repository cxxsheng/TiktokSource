package com.bytedance.frameworks.baselib.network.http.util;

/* loaded from: classes35.dex */
public class TaskInfo {
    public volatile boolean mCanceled;

    public void setCanceled() {
        this.mCanceled = true;
    }

    public boolean isCanceled() {
        return this.mCanceled;
    }
}
