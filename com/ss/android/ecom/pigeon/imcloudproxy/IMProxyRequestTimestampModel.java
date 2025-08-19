package com.ss.android.ecom.pigeon.imcloudproxy;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class IMProxyRequestTimestampModel {
    public int LIZ;
    public long LIZIZ;
    public long LIZJ;
    public long LIZLLL;
    public long LJ;

    public final long getClientEndTime() {
        return this.LIZJ;
    }

    public final long getClientStartTime() {
        return this.LIZIZ;
    }

    public final long getServerArrivedTime() {
        return this.LIZLLL;
    }

    public final long getServerExecutionEndTime() {
        return this.LJ;
    }

    public final String toString() {
        String str = "RequestTimestampModel{cmd=" + this.LIZ + ", clientStartTime=" + this.LIZIZ + ", clientEndTime=" + this.LIZJ + ", serverArrivedTime=" + this.LIZLLL + ", serverExecutionEndTime=" + this.LJ + '}';
        Intrinsics.checkNotNullExpressionValue(str, "toString(...)");
        return str;
    }

    public final void setClientEndTime(long j) {
        this.LIZJ = j;
    }

    public final void setClientStartTime(long j) {
        this.LIZIZ = j;
    }

    public final void setCmd(int i) {
        this.LIZ = i;
    }

    public final void setServerArrivedTime(long j) {
        this.LIZLLL = j;
    }

    public final void setServerExecutionEndTime(long j) {
        this.LJ = j;
    }
}
