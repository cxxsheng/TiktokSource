package com.ss.android.ugc.aweme.live.vs;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class VSPreviewProgress implements Serializable {

    @SerializedName("highlight_key")
    public String highLightKey;

    @SerializedName("progress_time")
    public long progressTime;

    public final VSPreviewProgress copy(long j, String str) {
        return new VSPreviewProgress(j, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VSPreviewProgress)) {
            return false;
        }
        VSPreviewProgress vSPreviewProgress = (VSPreviewProgress) obj;
        return this.progressTime == vSPreviewProgress.progressTime && Intrinsics.areEqual(this.highLightKey, vSPreviewProgress.highLightKey);
    }

    public int hashCode() {
        long j = this.progressTime;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        String str = this.highLightKey;
        return i + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VSPreviewProgress(progressTime=");
        sb.append(this.progressTime);
        sb.append(", highLightKey=");
        sb.append(this.highLightKey);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getHighLightKey() {
        return this.highLightKey;
    }

    public final long getProgressTime() {
        return this.progressTime;
    }

    public VSPreviewProgress() {
        this(0L, null);
    }

    public final void setHighLightKey(String str) {
        this.highLightKey = str;
    }

    public final void setProgressTime(long j) {
        this.progressTime = j;
    }

    public VSPreviewProgress(long j, String str) {
        this.progressTime = j;
        this.highLightKey = str;
    }
}
