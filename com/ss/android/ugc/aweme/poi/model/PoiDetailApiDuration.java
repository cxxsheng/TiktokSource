package com.ss.android.ugc.aweme.poi.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class PoiDetailApiDuration implements Serializable {

    @SerializedName("tasks_duration")
    public final List<PoiDetailTaskDuration> tasksDuration;

    @SerializedName("total_duration")
    public final int totalDuration;

    public final PoiDetailApiDuration copy(int i, List<PoiDetailTaskDuration> list) {
        return new PoiDetailApiDuration(i, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoiDetailApiDuration)) {
            return false;
        }
        PoiDetailApiDuration poiDetailApiDuration = (PoiDetailApiDuration) obj;
        return this.totalDuration == poiDetailApiDuration.totalDuration && Intrinsics.areEqual(this.tasksDuration, poiDetailApiDuration.tasksDuration);
    }

    public int hashCode() {
        int i = this.totalDuration * 31;
        List<PoiDetailTaskDuration> list = this.tasksDuration;
        return i + (list == null ? 0 : list.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiDetailApiDuration(totalDuration=");
        sb.append(this.totalDuration);
        sb.append(", tasksDuration=");
        sb.append(this.tasksDuration);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<PoiDetailTaskDuration> getTasksDuration() {
        return this.tasksDuration;
    }

    public final int getTotalDuration() {
        return this.totalDuration;
    }

    public PoiDetailApiDuration() {
        this(0, null);
    }

    public PoiDetailApiDuration(int i, List<PoiDetailTaskDuration> list) {
        this.totalDuration = i;
        this.tasksDuration = list;
    }
}
