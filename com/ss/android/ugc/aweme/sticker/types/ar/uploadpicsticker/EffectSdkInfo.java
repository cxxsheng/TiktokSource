package com.ss.android.ugc.aweme.sticker.types.ar.uploadpicsticker;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class EffectSdkInfo {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public Boolean LJ;
    public final boolean LJFF;
    public List<String> LJI;
    public List<String> LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EffectSdkInfo)) {
            return false;
        }
        EffectSdkInfo effectSdkInfo = (EffectSdkInfo) obj;
        return this.LIZ == effectSdkInfo.LIZ && this.LIZIZ == effectSdkInfo.LIZIZ && this.LIZJ == effectSdkInfo.LIZJ && this.LIZLLL == effectSdkInfo.LIZLLL && Intrinsics.areEqual(this.LJ, effectSdkInfo.LJ) && this.LJFF == effectSdkInfo.LJFF;
    }

    public final int hashCode() {
        int i = (((((((this.LIZ ? 1231 : 1237) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31;
        Boolean bool = this.LJ;
        return ((i + (bool == null ? 0 : bool.hashCode())) * 31) + (this.LJFF ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EffectSdkInfo(isUploadPic=");
        sb.append(this.LIZ);
        sb.append(", isMultiSelect=");
        sb.append(this.LIZIZ);
        sb.append(", minImageCount=");
        sb.append(this.LIZJ);
        sb.append(", maxImageCount=");
        sb.append(this.LIZLLL);
        sb.append(", isSupportGiphy=");
        sb.append(this.LJ);
        sb.append(", isUploadVideo=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> getAllAlgorithmList() {
        return this.LJII;
    }

    public final void setAllAlgorithmList(List<String> list) {
        this.LJII = list;
    }

    public EffectSdkInfo(boolean z, boolean z2, int i, int i2, boolean z3, int i3) {
        Boolean bool;
        if ((i3 & 16) != 0) {
            bool = Boolean.FALSE;
        } else {
            bool = null;
        }
        z3 = (i3 & 32) != 0 ? false : z3;
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = i;
        this.LIZLLL = i2;
        this.LJ = bool;
        this.LJFF = z3;
    }
}
