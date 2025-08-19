package com.ss.android.ugc.aweme.infini.music;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes10.dex */
public final class InfiniMusicPlayInfo {
    public final long LIZ;
    public final long LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public int LJ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Integer.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof InfiniMusicPlayInfo) {
            return CheckNpe.checkEqual(((InfiniMusicPlayInfo) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("InfiniMusicPlayInfo:%s,%s,%s,%s,%s", LIZ());
    }

    public final int getDelay() {
        return this.LJ;
    }

    public final void setDelay(int i) {
        this.LJ = i;
    }

    public InfiniMusicPlayInfo(long j, long j2, boolean z, boolean z2, int i) {
        this.LIZ = j;
        this.LIZIZ = j2;
        this.LIZJ = z;
        this.LIZLLL = z2;
        this.LJ = i;
    }

    public static InfiniMusicPlayInfo copy$default(InfiniMusicPlayInfo infiniMusicPlayInfo, long j, long j2, boolean z, boolean z2, int i, int i2, Object obj) {
        int i3 = i;
        boolean z3 = z;
        long j3 = j2;
        boolean z4 = z2;
        long j4 = j;
        if ((i2 & 1) != 0) {
            j4 = infiniMusicPlayInfo.LIZ;
        }
        if ((i2 & 2) != 0) {
            j3 = infiniMusicPlayInfo.LIZIZ;
        }
        if ((i2 & 4) != 0) {
            z3 = infiniMusicPlayInfo.LIZJ;
        }
        if ((i2 & 8) != 0) {
            z4 = infiniMusicPlayInfo.LIZLLL;
        }
        if ((i2 & 16) != 0) {
            i3 = infiniMusicPlayInfo.LJ;
        }
        infiniMusicPlayInfo.getClass();
        return new InfiniMusicPlayInfo(j4, j3, z3, z4, i3);
    }
}
