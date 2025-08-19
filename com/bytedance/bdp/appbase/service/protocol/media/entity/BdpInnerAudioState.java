package com.bytedance.bdp.appbase.service.protocol.media.entity;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes30.dex */
public final class BdpInnerAudioState {
    public boolean LIZ;
    public long LIZIZ;
    public long LIZJ;
    public long LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL)};
    }

    public final BdpInnerAudioState copy(boolean z, long j, long j2, long j3) {
        return new BdpInnerAudioState(z, j, j2, j3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof BdpInnerAudioState) {
            return CheckNpe.checkEqual(((BdpInnerAudioState) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("BdpInnerAudioState:%s,%s,%s,%s", LIZ());
    }

    public final long getBuffered() {
        return this.LIZLLL;
    }

    public final long getCurrentTime() {
        return this.LIZIZ;
    }

    public final long getDuration() {
        return this.LIZJ;
    }

    public final boolean getPaused() {
        return this.LIZ;
    }

    public BdpInnerAudioState() {
        this(false, 0L, 0L, 0L);
    }

    public final void setBuffered(long j) {
        this.LIZLLL = j;
    }

    public final void setCurrentTime(long j) {
        this.LIZIZ = j;
    }

    public final void setDuration(long j) {
        this.LIZJ = j;
    }

    public final void setPaused(boolean z) {
        this.LIZ = z;
    }

    public BdpInnerAudioState(boolean z, long j, long j2, long j3) {
        this.LIZ = z;
        this.LIZIZ = j;
        this.LIZJ = j2;
        this.LIZLLL = j3;
    }
}
