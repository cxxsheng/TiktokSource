package com.bytedance.android.livesdkapi.model;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes16.dex */
public final class VolumeBalanceParams {
    public boolean LIZ = true;
    public float LIZIZ = -100.0f;
    public float LIZJ = -100.0f;
    public float LIZLLL = -100.0f;
    public float LJ = -100.0f;
    public float LJFF = -100.0f;
    public boolean LJI;
    public boolean LJII;
    public boolean LJIIIIZZ;
    public boolean LJIIIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VolumeBalanceParams(enableVolumeBalance=");
        sb.append(this.LIZ);
        sb.append(", volumeTargetLuft=");
        sb.append(this.LIZIZ);
        sb.append(", pregain=");
        sb.append(this.LIZJ);
        sb.append(", thresold=");
        sb.append(this.LIZLLL);
        sb.append(", ratio=");
        sb.append(this.LJ);
        sb.append(", predelay=");
        sb.append(this.LJFF);
        sb.append(", pregainEnable=");
        sb.append(this.LJI);
        sb.append(", thresoldEnable=");
        sb.append(this.LJII);
        sb.append(", ratioEnable=");
        sb.append(this.LJIIIIZZ);
        sb.append(", predelayEnable=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void setEnableVolumeBalance(boolean z) {
        this.LIZ = z;
    }

    public final void setPredelay(float f) {
        this.LJFF = f;
    }

    public final void setPredelayEnable(boolean z) {
        this.LJIIIZ = z;
    }

    public final void setPregain(float f) {
        this.LIZJ = f;
    }

    public final void setPregainEnable(boolean z) {
        this.LJI = z;
    }

    public final void setRatio(float f) {
        this.LJ = f;
    }

    public final void setRatioEnable(boolean z) {
        this.LJIIIIZZ = z;
    }

    public final void setThresold(float f) {
        this.LIZLLL = f;
    }

    public final void setThresoldEnable(boolean z) {
        this.LJII = z;
    }

    public final void setVolumeTargetLuft(float f) {
        this.LIZIZ = f;
    }
}
