package com.bytedance.common.wschannel.heartbeat.monitor;

import com.bytedance.common.wschannel.heartbeat.smart.state.StateType;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes.dex */
public class HeartBeatHprof {
    public long currentPingInterval;
    public StateType currentStateType;

    public long getCurrentPingInterval() {
        return this.currentPingInterval;
    }

    public StateType getCurrentStateType() {
        return this.currentStateType;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HeartBeatHprof{currentStateType=");
        sb.append(this.currentStateType);
        sb.append(", currentPingInterval=");
        sb.append(this.currentPingInterval);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public HeartBeatHprof(StateType stateType, long j) {
        this.currentStateType = stateType;
        this.currentPingInterval = j;
    }
}
