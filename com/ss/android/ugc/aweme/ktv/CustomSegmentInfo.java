package com.ss.android.ugc.aweme.ktv;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes10.dex */
public final class CustomSegmentInfo implements Serializable {

    @SerializedName("lyric_start_time")
    public int lyricStartTime;

    @SerializedName("shoot_duration")
    public int shootDuration;

    @SerializedName("start_time_offset")
    public int startTimeOffset;

    public final int getLyricStartTime() {
        return this.lyricStartTime;
    }

    public final int getShootDuration() {
        return this.shootDuration;
    }

    public final int getStartTimeOffset() {
        return this.startTimeOffset;
    }

    public final void setLyricStartTime(int i) {
        this.lyricStartTime = i;
    }

    public final void setShootDuration(int i) {
        this.shootDuration = i;
    }

    public final void setStartTimeOffset(int i) {
        this.startTimeOffset = i;
    }
}
