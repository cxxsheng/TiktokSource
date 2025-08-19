package com.ss.android.ugc.playerkit.model;

import android.graphics.Bitmap;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import java.util.Objects;

/* loaded from: classes30.dex */
public final class EffectInfo {
    public final int LIZ;
    public final int LIZIZ;
    public final List<Float> LIZJ;
    public final List<Bitmap> LIZLLL;
    public final boolean LJ;
    public final int LJFF;

    public EffectInfo() {
        throw null;
    }

    public final int hashCode() {
        return Objects.hash(Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), this.LIZJ, this.LIZLLL, Boolean.valueOf(this.LJ), Integer.valueOf(this.LJFF));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EffectInfo{action=");
        sb.append(this.LIZ);
        sb.append(", effectType=");
        sb.append(this.LIZIZ);
        sb.append(", effectValue=");
        sb.append(this.LIZJ);
        sb.append(", lutBitmap=");
        sb.append(this.LIZLLL);
        sb.append(", isUseEffect=");
        sb.append(this.LJ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || EffectInfo.class != obj.getClass()) {
            return false;
        }
        EffectInfo effectInfo = (EffectInfo) obj;
        if (this.LIZ == effectInfo.LIZ && this.LIZIZ == effectInfo.LIZIZ && this.LJ == effectInfo.LJ && this.LJFF == effectInfo.LJFF && Objects.equals(this.LIZJ, effectInfo.LIZJ) && Objects.equals(this.LIZLLL, effectInfo.LIZLLL)) {
            return true;
        }
        return false;
    }

    public EffectInfo(int i, List<Bitmap> list, List<Float> list2, boolean z) {
        this.LIZIZ = 1;
        this.LJFF = -1;
        this.LIZ = i;
        this.LIZLLL = list;
        this.LIZJ = list2;
        this.LJ = z;
    }
}
