package com.ss.ugc.android.cachalot.core.async;

import X.C2295561EmV;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class CachalotAsyncConfig<T> {
    public final C2295561EmV<T> LIZ;
    public final boolean LIZIZ;
    public final Mode LIZJ;
    public final boolean LIZLLL;
    public final float LJ;
    public final float LJFF;
    public final boolean LJI;
    public final boolean LJII;
    public final boolean LJIIIIZZ;
    public final boolean LJIIIZ;

    public CachalotAsyncConfig() {
        this(null, false, null, false, 0.0f, 0.0f, false, false, false, false, 2047);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CachalotAsyncConfig)) {
            return false;
        }
        CachalotAsyncConfig cachalotAsyncConfig = (CachalotAsyncConfig) obj;
        cachalotAsyncConfig.getClass();
        return Intrinsics.areEqual((Object) null, (Object) null) && Intrinsics.areEqual(this.LIZ, cachalotAsyncConfig.LIZ) && this.LIZIZ == cachalotAsyncConfig.LIZIZ && this.LIZJ == cachalotAsyncConfig.LIZJ && this.LIZLLL == cachalotAsyncConfig.LIZLLL && Float.compare(this.LJ, cachalotAsyncConfig.LJ) == 0 && Float.compare(this.LJFF, cachalotAsyncConfig.LJFF) == 0 && this.LJI == cachalotAsyncConfig.LJI && this.LJII == cachalotAsyncConfig.LJII && this.LJIIIIZZ == cachalotAsyncConfig.LJIIIIZZ && this.LJIIIZ == cachalotAsyncConfig.LJIIIZ;
    }

    public final int hashCode() {
        C2295561EmV<T> c2295561EmV = this.LIZ;
        return ((((((((((((((((((0 + (c2295561EmV == null ? 0 : c2295561EmV.hashCode())) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + this.LIZJ.hashCode()) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + Float.floatToIntBits(this.LJ)) * 31) + Float.floatToIntBits(this.LJFF)) * 31) + (this.LJI ? 1231 : 1237)) * 31) + (this.LJII ? 1231 : 1237)) * 31) + (this.LJIIIIZZ ? 1231 : 1237)) * 31) + (this.LJIIIZ ? 1231 : 1237);
    }

    public final String toString() {
        return "CachalotAsyncConfig(createConfig=null, bindConfig=" + this.LIZ + ", compatPrefetchInMainThread=" + this.LIZIZ + ", viewHolderCreateMode=" + this.LIZJ + ", disableLynxRVPrefetch=" + this.LIZLLL + ", preLayoutOptFactor=" + this.LJ + ", delayRecycleOnScrollOptFactor=" + this.LJFF + ", disablePreLayoutIfLowMem=" + this.LJI + ", disableDelayRecycleOnScrollIfLowMem=" + this.LJII + ", enableCachePreBindOnScroll=" + this.LJIIIIZZ + ", enableCachePreBindOnIdle=" + this.LJIIIZ + ')';
    }

    public final boolean getDisableLynxRVPrefetch() {
        return this.LIZLLL;
    }

    public final boolean getEnableCachePreBindOnIdle() {
        return this.LJIIIZ;
    }

    public final boolean getEnableCachePreBindOnScroll() {
        return this.LJIIIIZZ;
    }

    public CachalotAsyncConfig(C2295561EmV c2295561EmV, boolean z, Mode viewHolderCreateMode, boolean z2, float f, float f2, boolean z3, boolean z4, boolean z5, boolean z6, int i) {
        c2295561EmV = (i & 2) != 0 ? null : c2295561EmV;
        z = (i & 4) != 0 ? false : z;
        viewHolderCreateMode = (i & 8) != 0 ? Mode.ON_MAIN_THREAD : viewHolderCreateMode;
        z2 = (i & 16) != 0 ? false : z2;
        f = (i & 32) != 0 ? 0.0f : f;
        f2 = (i & 64) != 0 ? 0.0f : f2;
        z3 = (i & 128) != 0 ? false : z3;
        z4 = (i & 256) != 0 ? false : z4;
        z5 = (i & 512) != 0 ? false : z5;
        z6 = (i & 1024) != 0 ? false : z6;
        Intrinsics.checkNotNullParameter(viewHolderCreateMode, "viewHolderCreateMode");
        this.LIZ = c2295561EmV;
        this.LIZIZ = z;
        this.LIZJ = viewHolderCreateMode;
        this.LIZLLL = z2;
        this.LJ = f;
        this.LJFF = f2;
        this.LJI = z3;
        this.LJII = z4;
        this.LJIIIIZZ = z5;
        this.LJIIIZ = z6;
    }
}
