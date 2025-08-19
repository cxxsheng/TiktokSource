package com.ss.android.ugc.aweme.feed.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes54.dex */
public final class PlayProgressStruct implements Serializable {

    @SerializedName("last_modified_time")
    public Long lastModifiedTime = 0L;

    @SerializedName("play_progress")
    public long playProgress;

    public final Long getLastModifiedTime() {
        return this.lastModifiedTime;
    }

    public final long getPlayProgress() {
        return this.playProgress;
    }

    public final void setLastModifiedTime(Long l) {
        this.lastModifiedTime = l;
    }

    public final void setPlayProgress(long j) {
        this.playProgress = j;
    }
}
