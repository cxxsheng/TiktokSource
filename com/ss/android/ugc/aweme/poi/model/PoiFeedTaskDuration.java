package com.ss.android.ugc.aweme.poi.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class PoiFeedTaskDuration implements Serializable {

    @SerializedName("task_duration")
    public final int taskDuration;

    @SerializedName("task_name")
    public final String taskName;

    public final PoiFeedTaskDuration copy(String str, int i) {
        return new PoiFeedTaskDuration(str, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoiFeedTaskDuration)) {
            return false;
        }
        PoiFeedTaskDuration poiFeedTaskDuration = (PoiFeedTaskDuration) obj;
        return Intrinsics.areEqual(this.taskName, poiFeedTaskDuration.taskName) && this.taskDuration == poiFeedTaskDuration.taskDuration;
    }

    public int hashCode() {
        String str = this.taskName;
        return ((str == null ? 0 : str.hashCode()) * 31) + this.taskDuration;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiFeedTaskDuration(taskName=");
        sb.append(this.taskName);
        sb.append(", taskDuration=");
        sb.append(this.taskDuration);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getTaskDuration() {
        return this.taskDuration;
    }

    public final String getTaskName() {
        return this.taskName;
    }

    public PoiFeedTaskDuration() {
        this(null, 0);
    }

    public PoiFeedTaskDuration(String str, int i) {
        this.taskName = str;
        this.taskDuration = i;
    }
}
