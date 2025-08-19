package com.ss.android.ugc.aweme.setting.model;

import com.ss.android.ugc.aweme.setting.SettingRetryPolicy;

/* loaded from: classes21.dex */
public class RetryPolicyItem {
    public boolean isLoadSuccess = true;
    public long lastResponseTime;
    public int retryCount;
    public SettingRetryPolicy.OnSettingRetryListener retryListener;

    public final long LIZ() {
        return this.lastResponseTime;
    }

    public final int LIZIZ() {
        return this.retryCount;
    }

    public final SettingRetryPolicy.OnSettingRetryListener LIZJ() {
        return this.retryListener;
    }

    public final boolean LIZLLL() {
        return this.isLoadSuccess;
    }

    public final void LJ(long j) {
        this.lastResponseTime = j;
    }

    public final void LJFF(boolean z) {
        this.isLoadSuccess = z;
    }

    public final void LJI(int i) {
        this.retryCount = i;
    }

    public RetryPolicyItem(long j, SettingRetryPolicy.OnSettingRetryListener onSettingRetryListener) {
        this.lastResponseTime = j;
        this.retryListener = onSettingRetryListener;
    }
}
