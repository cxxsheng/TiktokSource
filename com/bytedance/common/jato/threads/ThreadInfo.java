package com.bytedance.common.jato.threads;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes.dex */
public class ThreadInfo {
    public int lockTid;
    public long nativePeer;
    public int stm;
    public String threadName;
    public int tid;
    public int utm;

    public int getLockTid() {
        return this.lockTid;
    }

    public long getNativePeer() {
        return this.nativePeer;
    }

    public int getStm() {
        return this.stm;
    }

    public String getThreadName() {
        return this.threadName;
    }

    public int getTid() {
        return this.tid;
    }

    public int getUtm() {
        return this.utm;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ThreadInfo{tid=");
        sb.append(this.tid);
        sb.append(", lock_tid=");
        sb.append(this.lockTid);
        sb.append(", threadPeer=");
        sb.append(this.nativePeer);
        sb.append(", threadName='");
        sb.append(this.threadName);
        sb.append('\'');
        sb.append(", utm=");
        sb.append(this.utm);
        sb.append(", stm=");
        sb.append(this.stm);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
