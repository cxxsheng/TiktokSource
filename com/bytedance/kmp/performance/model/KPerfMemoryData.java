package com.bytedance.kmp.performance.model;

import X.C960120az1;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes17.dex */
public final class KPerfMemoryData {
    public static final Companion Companion = new Companion();
    public String LIZ;
    public final int LIZIZ;
    public final double LIZJ;
    public final double LIZLLL;
    public final double LJ;
    public final long LJFF;
    public final long LJI;
    public final long LJII;
    public final long LJIIIIZZ;
    public final long LJIIIZ;
    public final long LJIIJ;
    public final long LJIIJJI;
    public final long LJIIL;
    public final long LJIILIIL;
    public final long LJIILJJIL;
    public final long LJIILL;
    public final long LJIILLIIL;
    public final long LJIIZILJ;
    public final long LJIJ;
    public final long LJIJI;
    public final long LJIJJ;
    public final long LJIJJLI;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), Double.valueOf(this.LIZJ), Double.valueOf(this.LIZLLL), Double.valueOf(this.LJ), Long.valueOf(this.LJFF), Long.valueOf(this.LJI), Long.valueOf(this.LJII), Long.valueOf(this.LJIIIIZZ), Long.valueOf(this.LJIIIZ), Long.valueOf(this.LJIIJ), Long.valueOf(this.LJIIJJI), Long.valueOf(this.LJIIL), Long.valueOf(this.LJIILIIL), Long.valueOf(this.LJIILJJIL), Long.valueOf(this.LJIILL), Long.valueOf(this.LJIILLIIL), Long.valueOf(this.LJIIZILJ), Long.valueOf(this.LJIJ), Long.valueOf(this.LJIJI), Long.valueOf(this.LJIJJ), Long.valueOf(this.LJIJJLI)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof KPerfMemoryData) {
            return CheckNpe.checkEqual(((KPerfMemoryData) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("KPerfMemoryData:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    /* loaded from: classes54.dex */
    public static final class Companion {
        public final KSerializer<KPerfMemoryData> serializer() {
            return C960120az1.LIZ;
        }
    }

    public KPerfMemoryData(int i, String str, int i2, double d, double d2, double d3, long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, long j11, long j12, long j13, long j14, long j15, long j16, long j17) {
        if (65534 != (i & 65534)) {
            PluginExceptionsKt.throwMissingFieldException(i, 65534, C960120az1.LIZIZ);
        }
        this.LIZ = (i & 1) == 0 ? "" : str;
        this.LIZIZ = i2;
        this.LIZJ = d;
        this.LIZLLL = d2;
        this.LJ = d3;
        this.LJFF = j;
        this.LJI = j2;
        this.LJII = j3;
        this.LJIIIIZZ = j4;
        this.LJIIIZ = j5;
        this.LJIIJ = j6;
        this.LJIIJJI = j7;
        this.LJIIL = j8;
        this.LJIILIIL = j9;
        this.LJIILJJIL = j10;
        this.LJIILL = j11;
        if ((65536 & i) == 0) {
            this.LJIILLIIL = 0L;
        } else {
            this.LJIILLIIL = j12;
        }
        if ((131072 & i) == 0) {
            this.LJIIZILJ = 0L;
        } else {
            this.LJIIZILJ = j13;
        }
        if ((262144 & i) == 0) {
            this.LJIJ = 0L;
        } else {
            this.LJIJ = j14;
        }
        if ((524288 & i) == 0) {
            this.LJIJI = 0L;
        } else {
            this.LJIJI = j15;
        }
        if ((1048576 & i) == 0) {
            this.LJIJJ = 0L;
        } else {
            this.LJIJJ = j16;
        }
        if ((i & 2097152) == 0) {
            this.LJIJJLI = 0L;
        } else {
            this.LJIJJLI = j17;
        }
    }
}
