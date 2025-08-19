package com.ss.bytertc.engine;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes50.dex */
public class InternalRTCStats {
    public double cpuAppUsage;
    public double cpuTotalUsage;
    public int rtt;
    public int rxAudioKBitRate;
    public int rxBytes;
    public int rxCellularKBitrate;
    public int rxJitter;
    public int rxKBitRate;
    public double rxLostrate;
    public int rxScreenKBitRate;
    public int rxVideoKBitRate;
    public int totalDuration;
    public int txAudioKBitRate;
    public int txBytes;
    public int txCellularKBitrate;
    public int txJitter;
    public int txKBitRate;
    public double txLostrate;
    public int txScreenKBitRate;
    public int txVideoKBitRate;
    public int users;

    public InternalRTCStats() {
    }

    public void reset() {
        this.totalDuration = 0;
        this.txBytes = 0;
        this.rxBytes = 0;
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
        this.rxLostrate = 0.0d;
        this.txLostrate = 0.0d;
        this.rtt = 0;
        this.txJitter = 0;
        this.rxJitter = 0;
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
        sb.append(", txCellularKBitrate=");
        sb.append(this.txCellularKBitrate);
        sb.append(", rxCellularKBitrate=");
        sb.append(this.rxCellularKBitrate);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public static InternalRTCStats create(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, double d, double d2, double d3, double d4, int i13, int i14, int i15, int i16, int i17) {
        return new InternalRTCStats(i, i2, i3, i4, i5, i6, i7, i8, i9, i10, i11, i12, d, d2, d3, d4, i13, i14, i15, i16, i17);
    }

    public InternalRTCStats(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, double d, double d2, double d3, double d4, int i13, int i14, int i15, int i16, int i17) {
        this.totalDuration = i;
        this.txBytes = i2;
        this.rxBytes = i3;
        this.txKBitRate = i4;
        this.rxKBitRate = i5;
        this.txAudioKBitRate = i6;
        this.rxAudioKBitRate = i7;
        this.txVideoKBitRate = i8;
        this.rxVideoKBitRate = i9;
        this.txScreenKBitRate = i10;
        this.rxScreenKBitRate = i11;
        this.users = i12;
        this.cpuTotalUsage = d;
        this.cpuAppUsage = d2;
        this.rxLostrate = d4;
        this.txLostrate = d3;
        this.rtt = i13;
        this.txJitter = i14;
        this.rxJitter = i15;
        this.txCellularKBitrate = i16;
        this.rxCellularKBitrate = i17;
    }
}
