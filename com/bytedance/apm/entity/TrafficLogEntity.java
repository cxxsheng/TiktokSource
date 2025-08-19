package com.bytedance.apm.entity;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes3.dex */
public class TrafficLogEntity {
    public int front;
    public int netType;
    public int send;
    public long sid;
    public long time;
    public long value;

    public int getFront() {
        return this.front;
    }

    public int getNetType() {
        return this.netType;
    }

    public int getSend() {
        return this.send;
    }

    public long getSid() {
        return this.sid;
    }

    public long getTime() {
        return this.time;
    }

    public long getValue() {
        return this.value;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TrafficLogEntity{value=");
        sb.append(this.value);
        sb.append(", netType=");
        sb.append(this.netType);
        sb.append(", send=");
        sb.append(this.send);
        sb.append(", front=");
        sb.append(this.front);
        sb.append(", time=");
        sb.append(this.time);
        sb.append(", sid=");
        sb.append(this.sid);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public TrafficLogEntity(long j, int i, int i2, int i3, long j2) {
        this.value = j;
        this.netType = i2;
        this.send = i3;
        this.front = i;
        this.time = j2;
    }

    public TrafficLogEntity(long j, int i, int i2, int i3, long j2, long j3) {
        this.value = j;
        this.netType = i2;
        this.send = i3;
        this.front = i;
        this.time = j2;
        this.sid = j3;
    }
}
