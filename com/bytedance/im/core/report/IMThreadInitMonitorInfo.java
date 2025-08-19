package com.bytedance.im.core.report;

import com.bytedance.im.core.model.IMError;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class IMThreadInitMonitorInfo {
    public boolean LIZ;
    public int LIZIZ;
    public long LIZJ;
    public int LIZLLL;
    public int LJ;
    public long LJFF;
    public long LJI;
    public long LJII;
    public long LJIIIIZZ;
    public long LJIIIZ;
    public boolean LJIIJ;
    public boolean LJIIJJI;
    public boolean LJIIL;
    public boolean LJIILIIL;
    public long LJIILJJIL;
    public IMError LJIILL;
    public String LJIILLIIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof IMThreadInitMonitorInfo)) {
            return false;
        }
        IMThreadInitMonitorInfo iMThreadInitMonitorInfo = (IMThreadInitMonitorInfo) obj;
        return this.LIZ == iMThreadInitMonitorInfo.LIZ && this.LIZIZ == iMThreadInitMonitorInfo.LIZIZ && this.LIZJ == iMThreadInitMonitorInfo.LIZJ && this.LIZLLL == iMThreadInitMonitorInfo.LIZLLL && this.LJ == iMThreadInitMonitorInfo.LJ && this.LJFF == iMThreadInitMonitorInfo.LJFF && this.LJI == iMThreadInitMonitorInfo.LJI && this.LJII == iMThreadInitMonitorInfo.LJII && this.LJIIIIZZ == iMThreadInitMonitorInfo.LJIIIIZZ && this.LJIIIZ == iMThreadInitMonitorInfo.LJIIIZ && this.LJIIJ == iMThreadInitMonitorInfo.LJIIJ && this.LJIIJJI == iMThreadInitMonitorInfo.LJIIJJI && this.LJIIL == iMThreadInitMonitorInfo.LJIIL && this.LJIILIIL == iMThreadInitMonitorInfo.LJIILIIL && this.LJIILJJIL == iMThreadInitMonitorInfo.LJIILJJIL && Intrinsics.areEqual(this.LJIILL, iMThreadInitMonitorInfo.LJIILL) && Intrinsics.areEqual(this.LJIILLIIL, iMThreadInitMonitorInfo.LJIILLIIL);
    }

    public final int hashCode() {
        int i = (((this.LIZ ? 1231 : 1237) * 31) + this.LIZIZ) * 31;
        long j = this.LIZJ;
        int i2 = (((((i + ((int) (j ^ (j >>> 32)))) * 31) + this.LIZLLL) * 31) + this.LJ) * 31;
        long j2 = this.LJFF;
        int i3 = (i2 + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.LJI;
        int i4 = (i3 + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        long j4 = this.LJII;
        int i5 = (i4 + ((int) (j4 ^ (j4 >>> 32)))) * 31;
        long j5 = this.LJIIIIZZ;
        int i6 = (i5 + ((int) (j5 ^ (j5 >>> 32)))) * 31;
        long j6 = this.LJIIIZ;
        int i7 = (((((((i6 + ((int) (j6 ^ (j6 >>> 32)))) * 31) + (this.LJIIJ ? 1231 : 1237)) * 31) + (this.LJIIJJI ? 1231 : 1237)) * 31) + (this.LJIIL ? 1231 : 1237)) * 31;
        int i8 = this.LJIILIIL ? 1231 : 1237;
        long j7 = this.LJIILJJIL;
        int i9 = (((i7 + i8) * 31) + ((int) (j7 ^ (j7 >>> 32)))) * 31;
        IMError iMError = this.LJIILL;
        return ((i9 + (iMError == null ? 0 : iMError.hashCode())) * 31) + this.LJIILLIIL.hashCode();
    }

    public final String toString() {
        return "IMThreadInitMonitorInfo(isSuccess=" + this.LIZ + ", pageCount=" + this.LIZIZ + ", totalCostTime=" + this.LIZJ + ", threadCount=" + this.LIZLLL + ", totalMsgCount=" + this.LJ + ", startUpTime=" + this.LJFF + ", requestStartTime=" + this.LJI + ", responseCostTime=" + this.LJII + ", saveMsgListCostTime=" + this.LJIIIIZZ + ", saveThreadListCostTime=" + this.LJIIIZ + ", isResponseNull=" + this.LJIIJ + ", isBodyNull=" + this.LJIIJJI + ", isMessageByInitNull=" + this.LJIIL + ", isCutOff=" + this.LJIILIIL + ", currentCostTime=" + this.LJIILJJIL + ", error=" + this.LJIILL + ", errorDesc=" + this.LJIILLIIL + ')';
    }

    public IMThreadInitMonitorInfo() {
        this(false, 0, 0L, 0, 0, 0L, 0L, 0L, 0L, 0L, false, false, false, false, 0L, null, "");
    }

    public IMThreadInitMonitorInfo(boolean z, int i, long j, int i2, int i3, long j2, long j3, long j4, long j5, long j6, boolean z2, boolean z3, boolean z4, boolean z5, long j7, IMError iMError, String errorDesc) {
        Intrinsics.checkNotNullParameter(errorDesc, "errorDesc");
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = j;
        this.LIZLLL = i2;
        this.LJ = i3;
        this.LJFF = j2;
        this.LJI = j3;
        this.LJII = j4;
        this.LJIIIIZZ = j5;
        this.LJIIIZ = j6;
        this.LJIIJ = z2;
        this.LJIIJJI = z3;
        this.LJIIL = z4;
        this.LJIILIIL = z5;
        this.LJIILJJIL = j7;
        this.LJIILL = iMError;
        this.LJIILLIIL = errorDesc;
    }
}
