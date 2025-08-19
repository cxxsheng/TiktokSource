package com.ss.android.ugc.aweme.lego.experiment;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes21.dex */
public final class ThreadDynamicConfig {
    public static final Companion Companion = new Companion();

    @SerializedName("threads")
    public List<String> threads;

    public static final class Companion {
    }

    public final List<String> getThreads() {
        return this.threads;
    }

    public final void setThreads(List<String> list) {
        this.threads = list;
    }
}
