package com.bytedance.common.wschannel.heartbeat.normal;

import com.bytedance.common.wschannel.heartbeat.model.IHeartBeatMeta;

/* loaded from: classes49.dex */
public class NormalHeartBeatMeta implements IHeartBeatMeta<NormalHeartBeatMeta> {
    public long pingInterval;
    public long timeout;

    public NormalHeartBeatMeta() {
    }

    public long getPingInterval() {
        return this.pingInterval;
    }

    public long getTimeout() {
        return this.timeout;
    }

    public static class DefaultNormalHeartBeatMeta extends NormalHeartBeatMeta {
        public DefaultNormalHeartBeatMeta() {
            super(-1L, 5000L);
        }

        @Override // com.bytedance.common.wschannel.heartbeat.normal.NormalHeartBeatMeta, com.bytedance.common.wschannel.heartbeat.model.IHeartBeatMeta
        public /* bridge */ /* synthetic */ IHeartBeatMeta provideDefaultMeta() {
            return super.provideDefaultMeta();
        }
    }

    @Override // com.bytedance.common.wschannel.heartbeat.model.IHeartBeatMeta
    public NormalHeartBeatMeta provideDefaultMeta() {
        return new DefaultNormalHeartBeatMeta();
    }

    public void setPingInterval(long j) {
        this.pingInterval = j;
    }

    public NormalHeartBeatMeta(long j, long j2) {
        this.pingInterval = j;
        this.timeout = j2;
    }
}
