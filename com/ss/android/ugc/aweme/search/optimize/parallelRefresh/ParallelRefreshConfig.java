package com.ss.android.ugc.aweme.search.optimize.parallelRefresh;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes15.dex */
public final class ParallelRefreshConfig implements Serializable {

    @SerializedName("pre_check_lynx_card")
    public final boolean preCheckLynxCard;

    @SerializedName("start_position")
    public final int startPosition;

    @SerializedName("max_parallel_count")
    public final int maxParallelCount = 5;

    @SerializedName("time_out")
    public final long timeout = 100;

    public final int getMaxParallelCount() {
        return this.maxParallelCount;
    }

    public final boolean getPreCheckLynxCard() {
        return this.preCheckLynxCard;
    }

    public final int getStartPosition() {
        return this.startPosition;
    }

    public final long getTimeout() {
        return this.timeout;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ParallelRefreshConfig(maxParallelCount=");
        sb.append(this.maxParallelCount);
        sb.append(", timeout=");
        sb.append(this.timeout);
        sb.append(", preCheckLynxCard=");
        sb.append(this.preCheckLynxCard);
        sb.append(", startPosition=");
        sb.append(this.startPosition);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
