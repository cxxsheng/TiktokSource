package com.ss.android.ugc.aweme.activitytab.data;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public class TimeRes implements Serializable {

    @SerializedName("end_time")
    public long endTime;

    @SerializedName("id")
    public String id = "";
    public boolean isValid = true;

    @SerializedName("start_time")
    public long startTime;

    public final long getEndTime() {
        return this.endTime;
    }

    public final String getId() {
        return this.id;
    }

    public final long getStartTime() {
        return this.startTime;
    }

    public final boolean isValid() {
        return this.isValid;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TimeRes(startTime=");
        sb.append(this.startTime);
        sb.append(", endTime=");
        sb.append(this.endTime);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void setEndTime(long j) {
        this.endTime = j;
    }

    public final void setStartTime(long j) {
        this.startTime = j;
    }

    public final void setValid(boolean z) {
        this.isValid = z;
    }

    public final void setId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.id = str;
    }

    public final boolean contains(long j) {
        long j2 = this.startTime;
        if (j > this.endTime || j2 > j) {
            return false;
        }
        return true;
    }

    public final boolean hasCoincidenceWithMe(TimeRes another) {
        Intrinsics.checkNotNullParameter(another, "another");
        if (Intrinsics.areEqual(another, this)) {
            return false;
        }
        if (!contains(another.startTime) && !another.contains(this.startTime)) {
            return false;
        }
        return true;
    }
}
