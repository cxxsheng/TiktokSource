package com.ss.android.ugc.aweme.plugin.xground.player.api.function.video;

import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class CGVideoCaptureConfig {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final TokenCert LIZLLL;
    public final Integer LJ;
    public final Integer LJFF;
    public final Integer LJI;
    public final Integer LJII;
    public final Integer LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CGVideoCaptureConfig)) {
            return false;
        }
        CGVideoCaptureConfig cGVideoCaptureConfig = (CGVideoCaptureConfig) obj;
        return this.LIZ == cGVideoCaptureConfig.LIZ && this.LIZIZ == cGVideoCaptureConfig.LIZIZ && this.LIZJ == cGVideoCaptureConfig.LIZJ && Intrinsics.areEqual(this.LIZLLL, cGVideoCaptureConfig.LIZLLL) && Intrinsics.areEqual(this.LJ, cGVideoCaptureConfig.LJ) && Intrinsics.areEqual(this.LJFF, cGVideoCaptureConfig.LJFF) && Intrinsics.areEqual(this.LJI, cGVideoCaptureConfig.LJI) && Intrinsics.areEqual(this.LJII, cGVideoCaptureConfig.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, cGVideoCaptureConfig.LJIIIIZZ);
    }

    public final int hashCode() {
        int iHashCode = ((((((this.LIZ * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31) + this.LIZLLL.hashCode()) * 31;
        Integer num = this.LJ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LJFF;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.LJI;
        int iHashCode4 = (iHashCode3 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.LJII;
        int iHashCode5 = (iHashCode4 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.LJIIIIZZ;
        return iHashCode5 + (num5 != null ? num5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CGVideoCaptureConfig(cameraId=");
        sb.append(this.LIZ);
        sb.append(", width=");
        sb.append(this.LIZIZ);
        sb.append(", height=");
        sb.append(this.LIZJ);
        sb.append(", bpeaToken=");
        sb.append(this.LIZLLL);
        sb.append(", fps=");
        sb.append(this.LJ);
        sb.append(", maxBitRate=");
        sb.append(this.LJFF);
        sb.append(", minBitRate=");
        sb.append(this.LJI);
        sb.append(", codecMode=");
        sb.append(this.LJII);
        sb.append(", codecId=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final TokenCert getBpeaToken() {
        return this.LIZLLL;
    }

    public final int getCameraId() {
        return this.LIZ;
    }

    public final Integer getCodecId() {
        return this.LJIIIIZZ;
    }

    public final Integer getCodecMode() {
        return this.LJII;
    }

    public final Integer getFps() {
        return this.LJ;
    }

    public final int getHeight() {
        return this.LIZJ;
    }

    public final Integer getMaxBitRate() {
        return this.LJFF;
    }

    public final Integer getMinBitRate() {
        return this.LJI;
    }

    public final int getWidth() {
        return this.LIZIZ;
    }

    public CGVideoCaptureConfig(int i, int i2, int i3, TokenCert bpeaToken, Integer num, Integer num2, Integer num3, Integer num4, Integer num5) {
        Intrinsics.checkNotNullParameter(bpeaToken, "bpeaToken");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = bpeaToken;
        this.LJ = num;
        this.LJFF = num2;
        this.LJI = num3;
        this.LJII = num4;
        this.LJIIIIZZ = num5;
    }
}
