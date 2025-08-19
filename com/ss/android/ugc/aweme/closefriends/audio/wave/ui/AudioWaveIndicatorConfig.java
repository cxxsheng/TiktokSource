package com.ss.android.ugc.aweme.closefriends.audio.wave.ui;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class AudioWaveIndicatorConfig {
    public final int LIZ;
    public final int LIZIZ;
    public final List<Integer> LIZJ;
    public final List<Float> LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AudioWaveIndicatorConfig) {
            return CheckNpe.checkEqual(((AudioWaveIndicatorConfig) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AudioWaveIndicatorConfig:%s,%s,%s,%s", LIZ());
    }

    public AudioWaveIndicatorConfig(int i, int i2, List<Integer> colors, List<Float> colorPositions) {
        Intrinsics.checkNotNullParameter(colors, "colors");
        Intrinsics.checkNotNullParameter(colorPositions, "colorPositions");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = colors;
        this.LIZLLL = colorPositions;
    }
}
