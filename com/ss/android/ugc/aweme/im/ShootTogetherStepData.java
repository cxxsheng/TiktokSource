package com.ss.android.ugc.aweme.im;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class ShootTogetherStepData {
    public final boolean LIZ;
    public final long LIZIZ;
    public final Long LIZJ;
    public final String LIZLLL;
    public final UrlModel LJ;
    public final Pair<Integer, Integer> LJFF;

    public ShootTogetherStepData() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShootTogetherStepData)) {
            return false;
        }
        ShootTogetherStepData shootTogetherStepData = (ShootTogetherStepData) obj;
        return this.LIZ == shootTogetherStepData.LIZ && this.LIZIZ == shootTogetherStepData.LIZIZ && Intrinsics.areEqual(this.LIZJ, shootTogetherStepData.LIZJ) && Intrinsics.areEqual(this.LIZLLL, shootTogetherStepData.LIZLLL) && Intrinsics.areEqual(this.LJ, shootTogetherStepData.LJ) && Intrinsics.areEqual(this.LJFF, shootTogetherStepData.LJFF);
    }

    public final int hashCode() {
        int i = this.LIZ ? 1231 : 1237;
        long j = this.LIZIZ;
        int i2 = ((i * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        Long l = this.LIZJ;
        int iHashCode = (i2 + (l == null ? 0 : l.hashCode())) * 31;
        String str = this.LIZLLL;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        UrlModel urlModel = this.LJ;
        int iHashCode3 = (iHashCode2 + (urlModel == null ? 0 : urlModel.hashCode())) * 31;
        Pair<Integer, Integer> pair = this.LJFF;
        return iHashCode3 + (pair != null ? pair.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShootTogetherStepData(successful=");
        sb.append(this.LIZ);
        sb.append(", duration=");
        sb.append(this.LIZIZ);
        sb.append(", errorCode=");
        sb.append(this.LIZJ);
        sb.append(", errorMsg=");
        sb.append(this.LIZLLL);
        sb.append(", urlModel=");
        sb.append(this.LJ);
        sb.append(", sizePair=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final long getDuration() {
        return this.LIZIZ;
    }

    public final Long getErrorCode() {
        return this.LIZJ;
    }

    public final String getErrorMsg() {
        return this.LIZLLL;
    }

    public final boolean getSuccessful() {
        return this.LIZ;
    }

    public ShootTogetherStepData(boolean z, long j, Long l, String str, UrlModel urlModel, int i) {
        l = (i & 4) != 0 ? null : l;
        str = (i & 8) != 0 ? null : str;
        urlModel = (i & 16) != 0 ? null : urlModel;
        this.LIZ = z;
        this.LIZIZ = j;
        this.LIZJ = l;
        this.LIZLLL = str;
        this.LJ = urlModel;
        this.LJFF = null;
    }
}
