package com.ss.android.ugc.aweme.sticker.slideslip;

import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class ApplyEffectConfig {
    public final String LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final boolean LIZLLL;
    public final long LJ;
    public final int LJFF;
    public final boolean LJI;
    public Bundle LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ApplyEffectConfig)) {
            return false;
        }
        ApplyEffectConfig applyEffectConfig = (ApplyEffectConfig) obj;
        return Intrinsics.areEqual(this.LIZ, applyEffectConfig.LIZ) && Intrinsics.areEqual(this.LIZIZ, applyEffectConfig.LIZIZ) && this.LIZJ == applyEffectConfig.LIZJ && this.LIZLLL == applyEffectConfig.LIZLLL && this.LJ == applyEffectConfig.LJ && this.LJFF == applyEffectConfig.LJFF && this.LJI == applyEffectConfig.LJI && Intrinsics.areEqual(this.LJII, applyEffectConfig.LJII);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ) * 31;
        int i = this.LIZLLL ? 1231 : 1237;
        long j = this.LJ;
        int i2 = (((((((iHashCode + i) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + this.LJFF) * 31) + (this.LJI ? 1231 : 1237)) * 31;
        Bundle bundle = this.LJII;
        return i2 + (bundle == null ? 0 : bundle.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ApplyEffectConfig(tabType=");
        sb.append(this.LIZ);
        sb.append(", clickMethod=");
        sb.append(this.LIZIZ);
        sb.append(", position=");
        sb.append(this.LIZJ);
        sb.append(", applyWhileSliding=");
        sb.append(this.LIZLLL);
        sb.append(", scrollDuration=");
        sb.append(this.LJ);
        sb.append(", continuousApplyCount=");
        sb.append(this.LJFF);
        sb.append(", retryApply=");
        sb.append(this.LJI);
        sb.append(", assembleBundle=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getContinuousApplyCount() {
        return this.LJFF;
    }

    public final int getPosition() {
        return this.LIZJ;
    }

    public final long getScrollDuration() {
        return this.LJ;
    }

    public final String getTabType() {
        return this.LIZ;
    }

    public final void setAssembleBundle(Bundle bundle) {
        this.LJII = bundle;
    }

    public ApplyEffectConfig(String tabType, String clickMethod, int i, boolean z, long j, int i2, boolean z2, int i3) {
        z2 = (i3 & 64) != 0 ? false : z2;
        Intrinsics.checkNotNullParameter(tabType, "tabType");
        Intrinsics.checkNotNullParameter(clickMethod, "clickMethod");
        this.LIZ = tabType;
        this.LIZIZ = clickMethod;
        this.LIZJ = i;
        this.LIZLLL = z;
        this.LJ = j;
        this.LJFF = i2;
        this.LJI = z2;
        this.LJII = null;
    }
}
