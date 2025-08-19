package com.ss.android.vesdk;

/* loaded from: classes9.dex */
public class VEEffectFilterTime {
    public long LIZ;
    public long LIZIZ;
    public long LIZJ;
    public long LIZLLL;
    public long LJ;
    public long LJFF;
    public long LJI;
    public long LJII;
    public long LJIIIIZZ;
    public long LJIIIZ;
    public long LJIIJ;

    public final void LIZ() {
        long j = this.LIZ;
        long j2 = this.LIZIZ - j;
        this.LJI = j2;
        long j3 = j + j2;
        long j4 = this.LIZJ - j3;
        long j5 = 0;
        if (j4 <= 0) {
            j4 = 0;
        }
        this.LJII = j4;
        long j6 = j3 + j4;
        long j7 = this.LIZLLL - j6;
        if (j7 <= 0) {
            j7 = 0;
        }
        this.LJIIIIZZ = j7;
        long j8 = j6 + j7;
        long j9 = this.LJ - j8;
        if (j9 > 0) {
            j5 = j9;
        }
        this.LJIIIZ = j5;
        this.LJIIJ = this.LJFF - (j8 + j5);
    }
}
