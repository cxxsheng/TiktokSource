package com.ss.android.ugc.aweme.shortvideo.infini;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class MusicInfo implements Serializable {

    @SerializedName("endTime")
    public Integer endTime;

    @SerializedName("startTime")
    public Integer startTime;

    public final MusicInfo copy(Integer num, Integer num2) {
        return new MusicInfo(num, num2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MusicInfo)) {
            return false;
        }
        MusicInfo musicInfo = (MusicInfo) obj;
        return Intrinsics.areEqual(this.startTime, musicInfo.startTime) && Intrinsics.areEqual(this.endTime, musicInfo.endTime);
    }

    public int hashCode() {
        Integer num = this.startTime;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.endTime;
        return iHashCode + (num2 != null ? num2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MusicInfo(startTime=");
        sb.append(this.startTime);
        sb.append(", endTime=");
        sb.append(this.endTime);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer getEndTime() {
        return this.endTime;
    }

    public final Integer getStartTime() {
        return this.startTime;
    }

    public MusicInfo() {
        this(null, null);
    }

    public final void setEndTime(Integer num) {
        this.endTime = num;
    }

    public final void setStartTime(Integer num) {
        this.startTime = num;
    }

    public MusicInfo(Integer num, Integer num2) {
        this.startTime = num;
        this.endTime = num2;
    }
}
