package com.bytedance.kmp.performance;

import X.C958550awU;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.internal.PluginExceptionsKt;

@Serializable
/* loaded from: classes17.dex */
public final class DropFrameMobData {
    public static final Companion Companion = new Companion();
    public final String LIZ;
    public final String LIZIZ;
    public final long LIZJ;
    public final boolean LIZLLL;
    public final int LJ;
    public final long LJFF;
    public final int LJI;
    public final long LJII;
    public final int LJIIIIZZ;
    public final long LJIIIZ;
    public final int LJIIJ;
    public final long LJIIJJI;
    public final int LJIIL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Long.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Long.valueOf(this.LJFF), Integer.valueOf(this.LJI), Long.valueOf(this.LJII), Integer.valueOf(this.LJIIIIZZ), Long.valueOf(this.LJIIIZ), Integer.valueOf(this.LJIIJ), Long.valueOf(this.LJIIJJI), Integer.valueOf(this.LJIIL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof DropFrameMobData) {
            return CheckNpe.checkEqual(((DropFrameMobData) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DropFrameMobData:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public static final class Companion {
        public final KSerializer<DropFrameMobData> serializer() {
            return C958550awU.LIZ;
        }
    }

    public DropFrameMobData(int i, String str, String str2, long j, boolean z, int i2, long j2, int i3, long j3, int i4, long j4, int i5, long j5, int i6) {
        if (15 != (i & 15)) {
            PluginExceptionsKt.throwMissingFieldException(i, 15, C958550awU.LIZIZ);
        }
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = j;
        this.LIZLLL = z;
        if ((i & 16) == 0) {
            this.LJ = 0;
        } else {
            this.LJ = i2;
        }
        if ((i & 32) == 0) {
            this.LJFF = 0L;
        } else {
            this.LJFF = j2;
        }
        if ((i & 64) == 0) {
            this.LJI = 0;
        } else {
            this.LJI = i3;
        }
        if ((i & 128) == 0) {
            this.LJII = 0L;
        } else {
            this.LJII = j3;
        }
        if ((i & 256) == 0) {
            this.LJIIIIZZ = 0;
        } else {
            this.LJIIIIZZ = i4;
        }
        if ((i & 512) == 0) {
            this.LJIIIZ = 0L;
        } else {
            this.LJIIIZ = j4;
        }
        if ((i & 1024) == 0) {
            this.LJIIJ = 0;
        } else {
            this.LJIIJ = i5;
        }
        this.LJIIJJI = (i & 2048) != 0 ? j5 : 0L;
        if ((i & 4096) == 0) {
            this.LJIIL = 0;
        } else {
            this.LJIIL = i6;
        }
    }
}
