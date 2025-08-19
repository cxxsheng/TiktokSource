package com.bytedance.common.wschannel.heartbeat.smart;

import com.bytedance.common.wschannel.heartbeat.model.IHeartBeatMeta;
import com.bytedance.common.wschannel.heartbeat.smart.state.StateType;

/* loaded from: classes49.dex */
public class SmartHeartBeatMeta implements IHeartBeatMeta<SmartHeartBeatMeta> {
    public long currentPingInterval;
    public int maxPingFailCount;
    public long maxPingInterval;
    public long minPingInterval;
    public int netStableTestCount;
    public long pingStep;
    public long pingTimeOut;
    public long plumbPingInterval;
    public StateType previousState;
    public long successStep;

    public SmartHeartBeatMeta() {
    }

    public long getCurrentPingInterval() {
        return this.currentPingInterval;
    }

    public int getMaxPingFailCount() {
        return this.maxPingFailCount;
    }

    public long getMaxPingInterval() {
        return this.maxPingInterval;
    }

    public long getMinPingInterval() {
        return this.minPingInterval;
    }

    public int getNetStableTestCount() {
        return this.netStableTestCount;
    }

    public long getPingStep() {
        return this.pingStep;
    }

    public long getPingTimeOut() {
        return this.pingTimeOut;
    }

    public long getPlumbPingInterval() {
        return this.plumbPingInterval;
    }

    public StateType getPreviousState() {
        return this.previousState;
    }

    public long getSuccessStep() {
        return this.successStep;
    }

    public static class DefaultSmartHeartBeatMeta extends SmartHeartBeatMeta {
        @Override // com.bytedance.common.wschannel.heartbeat.smart.SmartHeartBeatMeta, com.bytedance.common.wschannel.heartbeat.model.IHeartBeatMeta
        public /* bridge */ /* synthetic */ IHeartBeatMeta provideDefaultMeta() {
            return super.provideDefaultMeta();
        }

        public DefaultSmartHeartBeatMeta() {
            super(210000L, 600000L, 2, 3, 60000L, 20000L, 5000L);
        }
    }

    @Override // com.bytedance.common.wschannel.heartbeat.model.IHeartBeatMeta
    public SmartHeartBeatMeta provideDefaultMeta() {
        return new DefaultSmartHeartBeatMeta();
    }

    public void setCurrentPingInterval(long j) {
        this.currentPingInterval = j;
    }

    public void setPlumbPingInterval(long j) {
        this.plumbPingInterval = j;
    }

    public void setPreviousState(StateType stateType) {
        this.previousState = stateType;
    }

    public SmartHeartBeatMeta(long j, long j2, int i, int i2, long j3, long j4, long j5) {
        this.minPingInterval = j;
        this.maxPingInterval = j2;
        this.maxPingFailCount = i;
        this.netStableTestCount = i2;
        this.pingStep = j3;
        this.successStep = j4;
        this.pingTimeOut = j5;
        this.plumbPingInterval = j;
        this.currentPingInterval = j;
    }
}
