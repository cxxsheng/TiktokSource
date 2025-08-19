package com.ixigua.downloader.pojo;

import X.C19848912ea;
import X.C19849012eb;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.Serializable;

/* loaded from: classes35.dex */
public class Task implements Serializable, Comparable<Task> {
    public static final long serialVersionUID = -8164149980876153200L;
    public final int autoRetryTimes = 3;
    public final boolean isOnlyWifi;
    public final boolean isSupportMultiThread;
    public final boolean isSupportProgressUpdate;
    public final String path;
    public final int priority;
    public final long progressUpdateInterval;
    public final String url;

    public int hashCode() {
        return this.path.hashCode();
    }

    public String getMetaPath() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.path);
        sb.append(".meta");
        return StringBuilderCache.release(sb);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Task{path='");
        sb.append(this.path);
        sb.append('\'');
        sb.append(", url='");
        sb.append(this.url);
        sb.append('\'');
        sb.append(", isOnlyWifi=");
        sb.append(this.isOnlyWifi);
        sb.append(", isSupportMultiThread=");
        sb.append(this.isSupportMultiThread);
        sb.append(", priority=");
        sb.append(this.priority);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    @Override // java.lang.Comparable
    public int compareTo(Task task) {
        return task.priority - this.priority;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass()) {
            return this.path.equals(((Task) obj).path);
        }
        return false;
    }

    public Task(C19848912ea c19848912ea, C19849012eb c19849012eb) {
        this.path = c19848912ea.LIZ;
        this.url = c19848912ea.LIZIZ;
        this.isOnlyWifi = c19848912ea.LIZJ;
        this.isSupportMultiThread = c19848912ea.LIZLLL;
        this.priority = c19848912ea.LJ;
        this.isSupportProgressUpdate = c19848912ea.LJFF;
        this.progressUpdateInterval = c19848912ea.LJI;
    }
}
