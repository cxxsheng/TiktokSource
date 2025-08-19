package com.ss.android.ugc.aweme.experiment;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Arrays;

/* loaded from: classes.dex */
public class ThreadSuspendingExperiment$ThreadSuspendingParam {

    @SerializedName("enable")
    public boolean enable;

    @SerializedName("enable_crash")
    public boolean enableCrash;

    @SerializedName("ignored_thread_list")
    public String[] ignoredThreadList;

    @SerializedName("interval_check_duration")
    public long intervalCheckDuration = 2000;

    @SerializedName("task_max_duration")
    public long taskMaxDuration = 180000;

    @SerializedName("suspend_duration")
    public long suspendDuration = 500;

    @SerializedName("ratio")
    public float ratio = 1.0f;

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ThreadSuspendingParam{intervalCheckDuration=");
        sb.append(this.intervalCheckDuration);
        sb.append(", taskMaxDuration=");
        sb.append(this.taskMaxDuration);
        sb.append(", suspendDuration=");
        sb.append(this.suspendDuration);
        sb.append(", ratio=");
        sb.append(this.ratio);
        sb.append(", enableCrash=");
        sb.append(this.enableCrash);
        sb.append(", ignoredThreadList=");
        sb.append(Arrays.toString(this.ignoredThreadList));
        sb.append(", enable=");
        sb.append(this.enable);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
