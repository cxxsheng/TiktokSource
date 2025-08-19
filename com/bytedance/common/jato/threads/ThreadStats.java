package com.bytedance.common.jato.threads;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes13.dex */
public class ThreadStats {
    public int isDaemon;
    public int stime;
    public int threadId;
    public int threadStatus;
    public int tid;
    public int utime;

    public int getIsDaemon() {
        return this.isDaemon;
    }

    public int getStime() {
        return this.stime;
    }

    public int getThreadId() {
        return this.threadId;
    }

    public int getThreadStatus() {
        return this.threadStatus;
    }

    public int getTid() {
        return this.tid;
    }

    public int getUtime() {
        return this.utime;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ThreadStats{threadId=");
        sb.append(this.threadId);
        sb.append(", threadStatus=");
        sb.append(this.threadStatus);
        sb.append(", tid=");
        sb.append(this.tid);
        sb.append(", utime=");
        sb.append(this.utime);
        sb.append(", stime=");
        sb.append(this.stime);
        sb.append(", isDaemon=");
        sb.append(this.isDaemon);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public ThreadStats(int i, int i2, int i3, int i4, int i5, int i6) {
        this.threadId = i;
        this.threadStatus = i2;
        this.tid = i3;
        this.utime = i4;
        this.stime = i5;
        this.isDaemon = i6;
    }
}
