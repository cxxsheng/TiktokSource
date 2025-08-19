package com.ss.bytertc.engine.type;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.bytertc.engine.InternalRTCStats;

/* loaded from: classes50.dex */
public class RTCRoomStats {
    public double cpuAppUsage;
    public double cpuTotalUsage;
    public int rtt;
    public int rxAudioKBitRate;
    public long rxBytes;
    public int rxCellularKBitrate;
    public int rxJitter;
    public int rxKBitRate;
    public double rxLostrate;
    public int rxScreenKBitRate;
    public int rxVideoKBitRate;
    public int totalDuration;
    public int txAudioKBitRate;
    public long txBytes;
    public int txCellularKBitrate;
    public int txJitter;
    public int txKBitRate;
    public double txLostrate;
    public int txScreenKBitRate;
    public int txVideoKBitRate;
    public int users;

    public RTCRoomStats() {
    }

    public void reset() {
        this.totalDuration = 0;
        this.txBytes = 0L;
        this.rxBytes = 0L;
        this.txKBitRate = 0;
        this.rxKBitRate = 0;
        this.txAudioKBitRate = 0;
        this.rxAudioKBitRate = 0;
        this.txVideoKBitRate = 0;
        this.rxVideoKBitRate = 0;
        this.txScreenKBitRate = 0;
        this.rxScreenKBitRate = 0;
        this.users = 0;
        this.cpuTotalUsage = 0.0d;
        this.cpuAppUsage = 0.0d;
        this.txJitter = 0;
        this.rxJitter = 0;
        this.txLostrate = 0.0d;
        this.rxLostrate = 0.0d;
        this.rtt = 0;
        this.txCellularKBitrate = 0;
        this.rxCellularKBitrate = 0;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RtcStats{totalDuration=");
        sb.append(this.totalDuration);
        sb.append(", txBytes=");
        sb.append(this.txBytes);
        sb.append(", rxBytes=");
        sb.append(this.rxBytes);
        sb.append(", txKBitRate=");
        sb.append(this.txKBitRate);
        sb.append(", rxKBitRate=");
        sb.append(this.rxKBitRate);
        sb.append(", txAudioKBitRate=");
        sb.append(this.txAudioKBitRate);
        sb.append(", rxAudioKBitRate=");
        sb.append(this.rxAudioKBitRate);
        sb.append(", txVideoKBitRate=");
        sb.append(this.txVideoKBitRate);
        sb.append(", rxVideoKBitRate=");
        sb.append(this.rxVideoKBitRate);
        sb.append(", txScreenKBitRate=");
        sb.append(this.txScreenKBitRate);
        sb.append(", rxScreenKBitRate=");
        sb.append(this.rxScreenKBitRate);
        sb.append(", users=");
        sb.append(this.users);
        sb.append(", cpuTotalUsage=");
        sb.append(this.cpuTotalUsage);
        sb.append(", cpuAppUsage=");
        sb.append(this.cpuAppUsage);
        sb.append(", txLostrate=");
        sb.append(this.txLostrate);
        sb.append(", rxLostrate=");
        sb.append(this.rxLostrate);
        sb.append(", rtt=");
        sb.append(this.rtt);
        sb.append(", txJitter=");
        sb.append(this.txJitter);
        sb.append(", rxJitter=");
        sb.append(this.rxJitter);
        sb.append(", txCellularKBitRate=");
        sb.append(this.txCellularKBitrate);
        sb.append(", rxCellularKBitRate=");
        sb.append(this.rxCellularKBitrate);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public RTCRoomStats(InternalRTCStats internalRTCStats) {
        this.totalDuration = internalRTCStats.totalDuration;
        this.txBytes = internalRTCStats.txBytes;
        this.rxBytes = internalRTCStats.rxBytes;
        this.txKBitRate = internalRTCStats.txKBitRate;
        this.rxKBitRate = internalRTCStats.rxKBitRate;
        this.txAudioKBitRate = internalRTCStats.txAudioKBitRate;
        this.rxAudioKBitRate = internalRTCStats.rxAudioKBitRate;
        this.txVideoKBitRate = internalRTCStats.txVideoKBitRate;
        this.rxVideoKBitRate = internalRTCStats.rxVideoKBitRate;
        this.txScreenKBitRate = internalRTCStats.txScreenKBitRate;
        this.rxScreenKBitRate = internalRTCStats.rxScreenKBitRate;
        this.users = internalRTCStats.users;
        this.cpuTotalUsage = internalRTCStats.cpuTotalUsage;
        this.cpuAppUsage = internalRTCStats.cpuAppUsage;
        this.txLostrate = internalRTCStats.txLostrate;
        this.rxLostrate = internalRTCStats.rxLostrate;
        this.rtt = internalRTCStats.rtt;
        this.txJitter = internalRTCStats.txJitter;
        this.rxJitter = internalRTCStats.rxJitter;
        this.txCellularKBitrate = internalRTCStats.txCellularKBitrate;
        this.rxCellularKBitrate = internalRTCStats.rxCellularKBitrate;
    }
}
