package com.ss.android.ugc.aweme.poi.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class PoiFeedApiDuration implements Serializable {

    @SerializedName("scene_type")
    public final String taskSceneTask;

    @SerializedName("tasks_duration")
    public final List<PoiFeedTaskDuration> tasksDuration;

    @SerializedName("total_duration")
    public final int totalDuration;

    public final PoiFeedApiDuration copy(int i, List<PoiFeedTaskDuration> list, String str) {
        return new PoiFeedApiDuration(i, list, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoiFeedApiDuration)) {
            return false;
        }
        PoiFeedApiDuration poiFeedApiDuration = (PoiFeedApiDuration) obj;
        return this.totalDuration == poiFeedApiDuration.totalDuration && Intrinsics.areEqual(this.tasksDuration, poiFeedApiDuration.tasksDuration) && Intrinsics.areEqual(this.taskSceneTask, poiFeedApiDuration.taskSceneTask);
    }

    public int hashCode() {
        int i = this.totalDuration * 31;
        List<PoiFeedTaskDuration> list = this.tasksDuration;
        int iHashCode = (i + (list == null ? 0 : list.hashCode())) * 31;
        String str = this.taskSceneTask;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiFeedApiDuration(totalDuration=");
        sb.append(this.totalDuration);
        sb.append(", tasksDuration=");
        sb.append(this.tasksDuration);
        sb.append(", taskSceneTask=");
        sb.append(this.taskSceneTask);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getTaskSceneTask() {
        return this.taskSceneTask;
    }

    public final List<PoiFeedTaskDuration> getTasksDuration() {
        return this.tasksDuration;
    }

    public final int getTotalDuration() {
        return this.totalDuration;
    }

    public PoiFeedApiDuration() {
        this(0, null, null);
    }

    public PoiFeedApiDuration(int i, List<PoiFeedTaskDuration> list, String str) {
        this.totalDuration = i;
        this.tasksDuration = list;
        this.taskSceneTask = str;
    }
}
