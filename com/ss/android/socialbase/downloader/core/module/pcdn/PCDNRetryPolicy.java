package com.ss.android.socialbase.downloader.core.module.pcdn;

/* loaded from: classes35.dex */
public class PCDNRetryPolicy {
    public int mCurrentRetryCount;
    public int mMaxRetryCount;

    public boolean isRetry() {
        if (this.mCurrentRetryCount > 0) {
            return true;
        }
        return false;
    }

    public PCDNRetryPolicy(int i) {
        this.mMaxRetryCount = i;
    }

    public boolean canRetry(boolean z) {
        int i = this.mCurrentRetryCount;
        if (i >= this.mMaxRetryCount) {
            return false;
        }
        if (z) {
            this.mCurrentRetryCount = i + 1;
        }
        return true;
    }
}
