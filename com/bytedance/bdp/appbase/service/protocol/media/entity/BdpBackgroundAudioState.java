package com.bytedance.bdp.appbase.service.protocol.media.entity;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes30.dex */
public final class BdpBackgroundAudioState {
    public boolean LIZ;
    public int LIZIZ;
    public int LIZJ;
    public long LIZLLL;
    public int LJ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL), Integer.valueOf(this.LJ)};
    }

    public final BdpBackgroundAudioState copy(boolean z, int i, int i2, long j, int i3) {
        return new BdpBackgroundAudioState(z, i, i2, j, i3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof BdpBackgroundAudioState) {
            return CheckNpe.checkEqual(((BdpBackgroundAudioState) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("BdpBackgroundAudioState:%s,%s,%s,%s,%s", LIZ());
    }

    public final long getBuffered() {
        return this.LIZLLL;
    }

    public final int getCurrentTime() {
        return this.LIZIZ;
    }

    public final int getDuration() {
        return this.LIZJ;
    }

    public final boolean getPaused() {
        return this.LIZ;
    }

    public final int getVolume() {
        return this.LJ;
    }

    public BdpBackgroundAudioState() {
        this(false, 0, 0, 0L, 0);
    }

    public final void setBuffered(long j) {
        this.LIZLLL = j;
    }

    public final void setCurrentTime(int i) {
        this.LIZIZ = i;
    }

    public final void setDuration(int i) {
        this.LIZJ = i;
    }

    public final void setPaused(boolean z) {
        this.LIZ = z;
    }

    public final void setVolume(int i) {
        this.LJ = i;
    }

    public BdpBackgroundAudioState(boolean z, int i, int i2, long j, int i3) {
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = j;
        this.LJ = i3;
    }
}
