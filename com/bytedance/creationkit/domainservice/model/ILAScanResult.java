package com.bytedance.creationkit.domainservice.model;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class ILAScanResult {
    public final ILAAfterEffect afterEffect;
    public final List<ILAC3300> c1500;
    public final List<ILAC3300> c3300;
    public final List<ILAC3300> c3300Ext;
    public final ILAClip128 clip128;
    public final ILAClip12830M clip12830M;
    public final List<ILAFace> face;
    public final String ilaId;
    public final long timestamp;
    public final ILAVidaAES vidaAES;

    public final ILAScanResult copy(String ilaId, long j, ILAClip128 iLAClip128, List<ILAC3300> list, List<ILAFace> list2, ILAClip12830M iLAClip12830M, ILAVidaAES iLAVidaAES, ILAAfterEffect iLAAfterEffect, List<ILAC3300> list3, List<ILAC3300> list4) {
        Intrinsics.checkNotNullParameter(ilaId, "ilaId");
        return new ILAScanResult(ilaId, j, iLAClip128, list, list2, iLAClip12830M, iLAVidaAES, iLAAfterEffect, list3, list4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ILAScanResult)) {
            return false;
        }
        ILAScanResult iLAScanResult = (ILAScanResult) obj;
        return Intrinsics.areEqual(this.ilaId, iLAScanResult.ilaId) && this.timestamp == iLAScanResult.timestamp && Intrinsics.areEqual(this.clip128, iLAScanResult.clip128) && Intrinsics.areEqual(this.c3300, iLAScanResult.c3300) && Intrinsics.areEqual(this.face, iLAScanResult.face) && Intrinsics.areEqual(this.clip12830M, iLAScanResult.clip12830M) && Intrinsics.areEqual(this.vidaAES, iLAScanResult.vidaAES) && Intrinsics.areEqual(this.afterEffect, iLAScanResult.afterEffect) && Intrinsics.areEqual(this.c3300Ext, iLAScanResult.c3300Ext) && Intrinsics.areEqual(this.c1500, iLAScanResult.c1500);
    }

    public int hashCode() {
        int iHashCode = this.ilaId.hashCode() * 31;
        long j = this.timestamp;
        int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        ILAClip128 iLAClip128 = this.clip128;
        int iHashCode2 = (i + (iLAClip128 == null ? 0 : iLAClip128.hashCode())) * 31;
        List<ILAC3300> list = this.c3300;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        List<ILAFace> list2 = this.face;
        int iHashCode4 = (iHashCode3 + (list2 == null ? 0 : list2.hashCode())) * 31;
        ILAClip12830M iLAClip12830M = this.clip12830M;
        int iHashCode5 = (iHashCode4 + (iLAClip12830M == null ? 0 : iLAClip12830M.hashCode())) * 31;
        ILAVidaAES iLAVidaAES = this.vidaAES;
        int iHashCode6 = (iHashCode5 + (iLAVidaAES == null ? 0 : iLAVidaAES.hashCode())) * 31;
        ILAAfterEffect iLAAfterEffect = this.afterEffect;
        int iHashCode7 = (iHashCode6 + (iLAAfterEffect == null ? 0 : iLAAfterEffect.hashCode())) * 31;
        List<ILAC3300> list3 = this.c3300Ext;
        int iHashCode8 = (iHashCode7 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<ILAC3300> list4 = this.c1500;
        return iHashCode8 + (list4 != null ? list4.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ILAScanResult(ilaId=");
        sb.append(this.ilaId);
        sb.append(", timestamp=");
        sb.append(this.timestamp);
        sb.append(", clip128=");
        sb.append(this.clip128);
        sb.append(", c3300=");
        sb.append(this.c3300);
        sb.append(", face=");
        sb.append(this.face);
        sb.append(", clip12830M=");
        sb.append(this.clip12830M);
        sb.append(", vidaAES=");
        sb.append(this.vidaAES);
        sb.append(", afterEffect=");
        sb.append(this.afterEffect);
        sb.append(", c3300Ext=");
        sb.append(this.c3300Ext);
        sb.append(", c1500=");
        sb.append(this.c1500);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ILAAfterEffect getAfterEffect() {
        return this.afterEffect;
    }

    public final List<ILAC3300> getC1500() {
        return this.c1500;
    }

    public final List<ILAC3300> getC3300() {
        return this.c3300;
    }

    public final List<ILAC3300> getC3300Ext() {
        return this.c3300Ext;
    }

    public final ILAClip128 getClip128() {
        return this.clip128;
    }

    public final ILAClip12830M getClip12830M() {
        return this.clip12830M;
    }

    public final List<ILAFace> getFace() {
        return this.face;
    }

    public final String getIlaId() {
        return this.ilaId;
    }

    public final long getTimestamp() {
        return this.timestamp;
    }

    public final ILAVidaAES getVidaAES() {
        return this.vidaAES;
    }

    public ILAScanResult() {
        this("", 0L, null, null, null, null, null, null, null, null);
    }

    public ILAScanResult(String ilaId, long j, ILAClip128 iLAClip128, List<ILAC3300> list, List<ILAFace> list2, ILAClip12830M iLAClip12830M, ILAVidaAES iLAVidaAES, ILAAfterEffect iLAAfterEffect, List<ILAC3300> list3, List<ILAC3300> list4) {
        Intrinsics.checkNotNullParameter(ilaId, "ilaId");
        this.ilaId = ilaId;
        this.timestamp = j;
        this.clip128 = iLAClip128;
        this.c3300 = list;
        this.face = list2;
        this.clip12830M = iLAClip12830M;
        this.vidaAES = iLAVidaAES;
        this.afterEffect = iLAAfterEffect;
        this.c3300Ext = list3;
        this.c1500 = list4;
    }
}
