package com.bytedance.im.core.model;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class CmdNotCompleteInfo {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final String LIZLLL;
    public final Long LJ;
    public final Long LJFF;
    public final Long LJI;
    public final Long LJII;
    public final String LJIIIIZZ;
    public final CheckCmdReceivedCompleteInfo LJIIIZ;
    public final CheckCmdReceivedCompleteInfo LJIIJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CmdNotCompleteInfo)) {
            return false;
        }
        CmdNotCompleteInfo cmdNotCompleteInfo = (CmdNotCompleteInfo) obj;
        return this.LIZ == cmdNotCompleteInfo.LIZ && this.LIZIZ == cmdNotCompleteInfo.LIZIZ && this.LIZJ == cmdNotCompleteInfo.LIZJ && Intrinsics.areEqual(this.LIZLLL, cmdNotCompleteInfo.LIZLLL) && Intrinsics.areEqual(this.LJ, cmdNotCompleteInfo.LJ) && Intrinsics.areEqual(this.LJFF, cmdNotCompleteInfo.LJFF) && Intrinsics.areEqual(this.LJI, cmdNotCompleteInfo.LJI) && Intrinsics.areEqual(this.LJII, cmdNotCompleteInfo.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, cmdNotCompleteInfo.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, cmdNotCompleteInfo.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, cmdNotCompleteInfo.LJIIJ);
    }

    public final int hashCode() {
        int i = (((((this.LIZ ? 1231 : 1237) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + (this.LIZJ ? 1231 : 1237)) * 31;
        String str = this.LIZLLL;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        Long l = this.LJ;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.LJFF;
        int iHashCode3 = (iHashCode2 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.LJI;
        int iHashCode4 = (iHashCode3 + (l3 == null ? 0 : l3.hashCode())) * 31;
        Long l4 = this.LJII;
        int iHashCode5 = (iHashCode4 + (l4 == null ? 0 : l4.hashCode())) * 31;
        String str2 = this.LJIIIIZZ;
        int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        CheckCmdReceivedCompleteInfo checkCmdReceivedCompleteInfo = this.LJIIIZ;
        int iHashCode7 = (iHashCode6 + (checkCmdReceivedCompleteInfo == null ? 0 : checkCmdReceivedCompleteInfo.hashCode())) * 31;
        CheckCmdReceivedCompleteInfo checkCmdReceivedCompleteInfo2 = this.LJIIJ;
        return iHashCode7 + (checkCmdReceivedCompleteInfo2 != null ? checkCmdReceivedCompleteInfo2.hashCode() : 0);
    }

    public final String toString() {
        return "CmdNotCompleteInfo(isFromPull=" + this.LIZ + ", isCompleteBefore=" + this.LIZIZ + ", isCompleteAfter=" + this.LIZJ + ", cmdListInfo=" + this.LIZLLL + ", nextCmdIndex=" + this.LJ + ", localCmdIndex=" + this.LJFF + ", requestCmdIndex=" + this.LJI + ", pushedCmdIndex=" + this.LJII + ", logId=" + this.LJIIIIZZ + ", completeInfoBefore=" + this.LJIIIZ + ", completeInfoAfter=" + this.LJIIJ + ')';
    }

    public CmdNotCompleteInfo(boolean z, boolean z2, boolean z3, String str, Long l, Long l2, Long l3, Long l4, String str2, CheckCmdReceivedCompleteInfo checkCmdReceivedCompleteInfo, CheckCmdReceivedCompleteInfo checkCmdReceivedCompleteInfo2) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = str;
        this.LJ = l;
        this.LJFF = l2;
        this.LJI = l3;
        this.LJII = l4;
        this.LJIIIIZZ = str2;
        this.LJIIIZ = checkCmdReceivedCompleteInfo;
        this.LJIIJ = checkCmdReceivedCompleteInfo2;
    }
}
