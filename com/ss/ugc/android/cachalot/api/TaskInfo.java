package com.ss.ugc.android.cachalot.api;

import android.os.SystemClock;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class TaskInfo {
    public final Long LIZ;
    public Long LIZIZ;
    public Long LIZJ;
    public Long LIZLLL;
    public Long LJ;
    public Trigger LJFF;
    public Boolean LJI;
    public Boolean LJII;
    public String LJIIIIZZ;
    public String LJIIIZ;
    public Integer LJIIJ;
    public final Boolean LJIIJJI;
    public Long LJIIL;
    public Integer LJIILIIL;
    public String LJIILJJIL;
    public BusinessDataItem LJIILL;

    public TaskInfo() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TaskInfo)) {
            return false;
        }
        TaskInfo taskInfo = (TaskInfo) obj;
        return Intrinsics.areEqual(this.LIZ, taskInfo.LIZ) && Intrinsics.areEqual(this.LIZIZ, taskInfo.LIZIZ) && Intrinsics.areEqual(this.LIZJ, taskInfo.LIZJ) && Intrinsics.areEqual(this.LIZLLL, taskInfo.LIZLLL) && Intrinsics.areEqual(this.LJ, taskInfo.LJ) && this.LJFF == taskInfo.LJFF && Intrinsics.areEqual(this.LJI, taskInfo.LJI) && Intrinsics.areEqual(this.LJII, taskInfo.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, taskInfo.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, taskInfo.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, taskInfo.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, taskInfo.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, taskInfo.LJIIL);
    }

    public final int hashCode() {
        Long l = this.LIZ;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Long l2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (l3 == null ? 0 : l3.hashCode())) * 31;
        Long l4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (l4 == null ? 0 : l4.hashCode())) * 31;
        Long l5 = this.LJ;
        int iHashCode5 = (iHashCode4 + (l5 == null ? 0 : l5.hashCode())) * 31;
        Trigger trigger = this.LJFF;
        int iHashCode6 = (iHashCode5 + (trigger == null ? 0 : trigger.hashCode())) * 31;
        Boolean bool = this.LJI;
        int iHashCode7 = (iHashCode6 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.LJII;
        int iHashCode8 = (iHashCode7 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJIIIZ;
        int iHashCode10 = (iHashCode9 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.LJIIJ;
        int iHashCode11 = (iHashCode10 + (num == null ? 0 : num.hashCode())) * 31;
        Boolean bool3 = this.LJIIJJI;
        int iHashCode12 = (iHashCode11 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Long l6 = this.LJIIL;
        return iHashCode12 + (l6 != null ? l6.hashCode() : 0);
    }

    public final String toString() {
        return "TaskInfo(preloadTs=" + this.LIZ + ", cacheInitTs=" + this.LIZIZ + ", taskStartTs=" + this.LIZJ + ", bindBeginTs=" + this.LIZLLL + ", bindDoneTs=" + this.LJ + ", trigger=" + this.LJFF + ", mainThread=" + this.LJI + ", reuseViewHolder=" + this.LJII + ", errorMessage=" + this.LJIIIIZZ + ", missMessage=" + this.LJIIIZ + ", cacheCount=" + this.LJIIJ + ", enablePrefetch=" + this.LJIIJJI + ", waitTime=" + this.LJIIL + ')';
    }

    public final String getCardType() {
        return this.LJIILJJIL;
    }

    public final BusinessDataItem getData() {
        return this.LJIILL;
    }

    public final Integer getPosition() {
        return this.LJIILIIL;
    }

    public final void setCardType(String str) {
        this.LJIILJJIL = str;
    }

    public final void setData(BusinessDataItem businessDataItem) {
        this.LJIILL = businessDataItem;
    }

    public final void setPosition(Integer num) {
        this.LJIILIIL = num;
    }

    public TaskInfo(int i) {
        this.LIZ = Long.valueOf(SystemClock.uptimeMillis());
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
        this.LJI = null;
        this.LJII = null;
        this.LJIIIIZZ = null;
        this.LJIIIZ = null;
        this.LJIIJ = null;
        this.LJIIJJI = null;
        this.LJIIL = null;
    }
}
