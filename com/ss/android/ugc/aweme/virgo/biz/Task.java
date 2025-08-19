package com.ss.android.ugc.aweme.virgo.biz;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class Task implements Serializable {
    public final long delay;
    public final String key;
    public final Map<String, Object> params;
    public final String scheduled;

    public final Task copy(String str, String str2, long j, Map<String, ? extends Object> map) {
        return new Task(str, str2, j, map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Task)) {
            return false;
        }
        Task task = (Task) obj;
        return Intrinsics.areEqual(this.key, task.key) && Intrinsics.areEqual(this.scheduled, task.scheduled) && this.delay == task.delay && Intrinsics.areEqual(this.params, task.params);
    }

    public int hashCode() {
        String str = this.key;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.scheduled;
        int iHashCode2 = str2 == null ? 0 : str2.hashCode();
        long j = this.delay;
        int i = (((iHashCode + iHashCode2) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        Map<String, Object> map = this.params;
        return i + (map != null ? map.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Task(key=");
        sb.append(this.key);
        sb.append(", scheduled=");
        sb.append(this.scheduled);
        sb.append(", delay=");
        sb.append(this.delay);
        sb.append(", params=");
        sb.append(this.params);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final long getDelay() {
        return this.delay;
    }

    public final String getKey() {
        return this.key;
    }

    public final Map<String, Object> getParams() {
        return this.params;
    }

    public final String getScheduled() {
        return this.scheduled;
    }

    public Task() {
        this(null, null, 0L, null);
    }

    public Task(String str, String str2, long j, Map<String, ? extends Object> map) {
        this.key = str;
        this.scheduled = str2;
        this.delay = j;
        this.params = map;
    }
}
