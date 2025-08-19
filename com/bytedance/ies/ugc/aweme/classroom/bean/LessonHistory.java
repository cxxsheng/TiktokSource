package com.bytedance.ies.ugc.aweme.classroom.bean;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes14.dex */
public final class LessonHistory implements Serializable {

    @SerializedName("last_play_time")
    public final long lastPlayTime;

    @SerializedName("last_view_time")
    public final long lastViewTime;

    @SerializedName("progress")
    public final long progress;

    private Object[] getObjects() {
        return new Object[]{Long.valueOf(this.lastPlayTime), Long.valueOf(this.lastViewTime), Long.valueOf(this.progress)};
    }

    public final LessonHistory copy(long j, long j2, long j3) {
        return new LessonHistory(j, j2, j3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof LessonHistory) {
            return CheckNpe.checkEqual(((LessonHistory) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("LessonHistory:%s,%s,%s", getObjects());
    }

    public final long getLastPlayTime() {
        return this.lastPlayTime;
    }

    public final long getLastViewTime() {
        return this.lastViewTime;
    }

    public final long getProgress() {
        return this.progress;
    }

    public LessonHistory() {
        this(0L, 0L, 0L);
    }

    public LessonHistory(long j, long j2, long j3) {
        this.lastPlayTime = j;
        this.lastViewTime = j2;
        this.progress = j3;
    }
}
