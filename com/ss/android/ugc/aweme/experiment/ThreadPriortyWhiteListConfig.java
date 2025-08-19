package com.ss.android.ugc.aweme.experiment;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes48.dex */
public final class ThreadPriortyWhiteListConfig {

    @SerializedName("enable")
    public boolean enable;

    @SerializedName("thread_priorty_white_list")
    public String[] threadPriortyWhiteList = {"hwuiTask", "RenderThread", "Signal Catcher"};

    public final boolean getEnable() {
        return this.enable;
    }

    public final String[] getThreadPriortyWhiteList() {
        return this.threadPriortyWhiteList;
    }

    public final void setEnable(boolean z) {
        this.enable = z;
    }

    public final void setThreadPriortyWhiteList(String[] strArr) {
        this.threadPriortyWhiteList = strArr;
    }
}
