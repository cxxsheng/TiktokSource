package com.ss.android.ugc.aweme.music.model;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes44.dex */
public final class CutMusicParams {
    public final int imagesMusicCutDuration;
    public final boolean isApplyWholeMusic;
    public final boolean isImageEditMode;
    public final boolean isLoopSwitchOn;
    public final boolean isManualControlLoopEnable;
    public final boolean isSupportApplyWholeMusic;
    public final int startTime;

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.startTime), Boolean.valueOf(this.isLoopSwitchOn), Boolean.valueOf(this.isManualControlLoopEnable), Boolean.valueOf(this.isSupportApplyWholeMusic), Boolean.valueOf(this.isImageEditMode), Integer.valueOf(this.imagesMusicCutDuration), Boolean.valueOf(this.isApplyWholeMusic)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CutMusicParams) {
            return CheckNpe.checkEqual(((CutMusicParams) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CutMusicParams:%s,%s,%s,%s,%s,%s,%s", LIZIZ());
    }

    public final int LIZJ() {
        return this.startTime;
    }

    public final boolean LIZLLL() {
        return this.isApplyWholeMusic;
    }

    public final boolean LJ() {
        return this.isImageEditMode;
    }

    public final boolean LJFF() {
        return this.isLoopSwitchOn;
    }

    public final boolean LJI() {
        return this.isManualControlLoopEnable;
    }

    public final boolean LJII() {
        return this.isSupportApplyWholeMusic;
    }

    public static CutMusicParams LIZ(CutMusicParams cutMusicParams, boolean z) {
        return new CutMusicParams(cutMusicParams.startTime, cutMusicParams.isLoopSwitchOn, z, cutMusicParams.isSupportApplyWholeMusic, cutMusicParams.isImageEditMode, cutMusicParams.imagesMusicCutDuration, cutMusicParams.isApplyWholeMusic);
    }

    public CutMusicParams(int i, boolean z, boolean z2, boolean z3, boolean z4, int i2, boolean z5) {
        this.startTime = i;
        this.isLoopSwitchOn = z;
        this.isManualControlLoopEnable = z2;
        this.isSupportApplyWholeMusic = z3;
        this.isImageEditMode = z4;
        this.imagesMusicCutDuration = i2;
        this.isApplyWholeMusic = z5;
    }

    public /* synthetic */ CutMusicParams(int i, boolean z, boolean z2, boolean z3, boolean z4, int i2, int i3) {
        this(i, (i3 & 2) != 0 ? false : z, (i3 & 4) != 0 ? false : z2, (i3 & 8) != 0 ? false : z3, (i3 & 16) != 0 ? false : z4, (i3 & 32) != 0 ? 0 : i2, false);
    }
}
