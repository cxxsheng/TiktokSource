package com.ss.android.ugc.aweme.shortvideo.edit;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class CompileProbeConfig {
    public final String bitrateRange;
    public final int bitrateStrategy;
    public final long endPointMs;
    public final boolean forceReEncodeWhenOptBitrate;
    public final int probeType;
    public final long startPointMs;
    public final boolean useHDResolution;

    private Object[] getObjects() {
        return new Object[]{Long.valueOf(this.startPointMs), Long.valueOf(this.endPointMs), Boolean.valueOf(this.forceReEncodeWhenOptBitrate), Boolean.valueOf(this.useHDResolution), Integer.valueOf(this.probeType), Integer.valueOf(this.bitrateStrategy), this.bitrateRange};
    }

    public final CompileProbeConfig copy(long j, long j2, boolean z, boolean z2, int i, int i2, String bitrateRange) {
        Intrinsics.checkNotNullParameter(bitrateRange, "bitrateRange");
        return new CompileProbeConfig(j, j2, z, z2, i, i2, bitrateRange);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CompileProbeConfig) {
            return CheckNpe.checkEqual(((CompileProbeConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("CompileProbeConfig:%s,%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final String getBitrateRange() {
        return this.bitrateRange;
    }

    public final int getBitrateStrategy() {
        return this.bitrateStrategy;
    }

    public final long getEndPointMs() {
        return this.endPointMs;
    }

    public final boolean getForceReEncodeWhenOptBitrate() {
        return this.forceReEncodeWhenOptBitrate;
    }

    public final int getProbeType() {
        return this.probeType;
    }

    public final long getStartPointMs() {
        return this.startPointMs;
    }

    public final boolean getUseHDResolution() {
        return this.useHDResolution;
    }

    public CompileProbeConfig(long j, long j2, boolean z, boolean z2, int i, int i2, String bitrateRange) {
        Intrinsics.checkNotNullParameter(bitrateRange, "bitrateRange");
        this.startPointMs = j;
        this.endPointMs = j2;
        this.forceReEncodeWhenOptBitrate = z;
        this.useHDResolution = z2;
        this.probeType = i;
        this.bitrateStrategy = i2;
        this.bitrateRange = bitrateRange;
    }
}
