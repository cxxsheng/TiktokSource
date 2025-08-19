package com.ss.android.ugc.aweme.setting;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes47.dex */
public final class CKResourceDownloaderFastModeConfig {

    @SerializedName("enable")
    public boolean enable;

    @SerializedName("thread_pool_size")
    public int threadPoolSize = 30;

    public final boolean getEnable() {
        return this.enable;
    }

    public final int getThreadPoolSize() {
        return this.threadPoolSize;
    }

    public final void setEnable(boolean z) {
        this.enable = z;
    }

    public final void setThreadPoolSize(int i) {
        this.threadPoolSize = i;
    }
}
