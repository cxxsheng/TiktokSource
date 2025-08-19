package com.bytedance.creationkit.domainservice.model;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class ILAFeatureInfoWrapper {
    public final long duration;
    public final boolean isFromCache;
    public final boolean needILAAfterEffect;
    public final boolean needILAC1500;
    public final boolean needILAC3300;
    public final boolean needILAC3300Ext;
    public final boolean needILAClip128;
    public final boolean needILAClip12830M;
    public final boolean needILAFace;
    public final boolean needILAVidaAES;
    public final List<ILAScanResult> scanResultList;

    public final ILAFeatureInfoWrapper copy(List<ILAScanResult> list, boolean z, boolean z2, boolean z3, long j, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9) {
        return new ILAFeatureInfoWrapper(list, z, z2, z3, j, z4, z5, z6, z7, z8, z9);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ILAFeatureInfoWrapper)) {
            return false;
        }
        ILAFeatureInfoWrapper iLAFeatureInfoWrapper = (ILAFeatureInfoWrapper) obj;
        return Intrinsics.areEqual(this.scanResultList, iLAFeatureInfoWrapper.scanResultList) && this.needILAClip128 == iLAFeatureInfoWrapper.needILAClip128 && this.needILAC3300 == iLAFeatureInfoWrapper.needILAC3300 && this.isFromCache == iLAFeatureInfoWrapper.isFromCache && this.duration == iLAFeatureInfoWrapper.duration && this.needILAFace == iLAFeatureInfoWrapper.needILAFace && this.needILAClip12830M == iLAFeatureInfoWrapper.needILAClip12830M && this.needILAVidaAES == iLAFeatureInfoWrapper.needILAVidaAES && this.needILAAfterEffect == iLAFeatureInfoWrapper.needILAAfterEffect && this.needILAC3300Ext == iLAFeatureInfoWrapper.needILAC3300Ext && this.needILAC1500 == iLAFeatureInfoWrapper.needILAC1500;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        List<ILAScanResult> list = this.scanResultList;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        boolean z = this.needILAClip128;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        int i2 = (iHashCode + i) * 31;
        boolean z2 = this.needILAC3300;
        int i3 = z2;
        if (z2 != 0) {
            i3 = 1;
        }
        int i4 = (i2 + i3) * 31;
        boolean z3 = this.isFromCache;
        int i5 = z3;
        if (z3 != 0) {
            i5 = 1;
        }
        long j = this.duration;
        int i6 = (((i4 + i5) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        boolean z4 = this.needILAFace;
        int i7 = z4;
        if (z4 != 0) {
            i7 = 1;
        }
        int i8 = (i6 + i7) * 31;
        boolean z5 = this.needILAClip12830M;
        int i9 = z5;
        if (z5 != 0) {
            i9 = 1;
        }
        int i10 = (i8 + i9) * 31;
        boolean z6 = this.needILAVidaAES;
        int i11 = z6;
        if (z6 != 0) {
            i11 = 1;
        }
        int i12 = (i10 + i11) * 31;
        boolean z7 = this.needILAAfterEffect;
        int i13 = z7;
        if (z7 != 0) {
            i13 = 1;
        }
        int i14 = (i12 + i13) * 31;
        boolean z8 = this.needILAC3300Ext;
        int i15 = z8;
        if (z8 != 0) {
            i15 = 1;
        }
        return ((i14 + i15) * 31) + (this.needILAC1500 ? 1 : 0);
    }

    public String toString() {
        return "ILAFeatureInfoWrapper(scanResultList=" + this.scanResultList + ", needILAClip128=" + this.needILAClip128 + ", needILAC3300=" + this.needILAC3300 + ", isFromCache=" + this.isFromCache + ", duration=" + this.duration + ", needILAFace=" + this.needILAFace + ", needILAClip12830M=" + this.needILAClip12830M + ", needILAVidaAES=" + this.needILAVidaAES + ", needILAAfterEffect=" + this.needILAAfterEffect + ", needILAC3300Ext=" + this.needILAC3300Ext + ", needILAC1500=" + this.needILAC1500 + ')';
    }

    public final long getDuration() {
        return this.duration;
    }

    public final boolean getNeedILAAfterEffect() {
        return this.needILAAfterEffect;
    }

    public final boolean getNeedILAC1500() {
        return this.needILAC1500;
    }

    public final boolean getNeedILAC3300() {
        return this.needILAC3300;
    }

    public final boolean getNeedILAC3300Ext() {
        return this.needILAC3300Ext;
    }

    public final boolean getNeedILAClip128() {
        return this.needILAClip128;
    }

    public final boolean getNeedILAClip12830M() {
        return this.needILAClip12830M;
    }

    public final boolean getNeedILAFace() {
        return this.needILAFace;
    }

    public final boolean getNeedILAVidaAES() {
        return this.needILAVidaAES;
    }

    public final List<ILAScanResult> getScanResultList() {
        return this.scanResultList;
    }

    public final boolean isFromCache() {
        return this.isFromCache;
    }

    public ILAFeatureInfoWrapper() {
        this(null, false, false, false, 0L, false, false, false, false, false, false);
    }

    public ILAFeatureInfoWrapper(List<ILAScanResult> list, boolean z, boolean z2, boolean z3, long j, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9) {
        this.scanResultList = list;
        this.needILAClip128 = z;
        this.needILAC3300 = z2;
        this.isFromCache = z3;
        this.duration = j;
        this.needILAFace = z4;
        this.needILAClip12830M = z5;
        this.needILAVidaAES = z6;
        this.needILAAfterEffect = z7;
        this.needILAC3300Ext = z8;
        this.needILAC1500 = z9;
    }
}
