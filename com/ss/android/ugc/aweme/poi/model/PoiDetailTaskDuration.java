package com.ss.android.ugc.aweme.poi.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class PoiDetailTaskDuration implements Serializable {

    @SerializedName("task_duration")
    public final int taskDuration;

    @SerializedName("task_level")
    public final int taskLevel;

    @SerializedName("task_name")
    public final String taskName;

    public final PoiDetailTaskDuration copy(String str, int i, int i2) {
        return new PoiDetailTaskDuration(str, i, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoiDetailTaskDuration)) {
            return false;
        }
        PoiDetailTaskDuration poiDetailTaskDuration = (PoiDetailTaskDuration) obj;
        return Intrinsics.areEqual(this.taskName, poiDetailTaskDuration.taskName) && this.taskDuration == poiDetailTaskDuration.taskDuration && this.taskLevel == poiDetailTaskDuration.taskLevel;
    }

    public int hashCode() {
        String str = this.taskName;
        return ((((str == null ? 0 : str.hashCode()) * 31) + this.taskDuration) * 31) + this.taskLevel;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiDetailTaskDuration(taskName=");
        sb.append(this.taskName);
        sb.append(", taskDuration=");
        sb.append(this.taskDuration);
        sb.append(", taskLevel=");
        sb.append(this.taskLevel);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getTaskDuration() {
        return this.taskDuration;
    }

    public final int getTaskLevel() {
        return this.taskLevel;
    }

    public final String getTaskName() {
        return this.taskName;
    }

    public PoiDetailTaskDuration() {
        this(null, 0, 0);
    }

    public PoiDetailTaskDuration(String str, int i, int i2) {
        this.taskName = str;
        this.taskDuration = i;
        this.taskLevel = i2;
    }
}
