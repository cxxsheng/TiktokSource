package com.bytedance.creationkit.domainservice.extractor;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class VEExtractorConfig {
    public final boolean asyncExtractFeature;
    public final Pair<Integer, Integer> frameSizeLimit;
    public final boolean getVideoFrameOnlyKeyFrame;
    public final boolean needC3Extract;
    public final boolean needExtract;
    public final int videoFrameCount;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.needExtract), Integer.valueOf(this.videoFrameCount), this.frameSizeLimit, Boolean.valueOf(this.needC3Extract), Boolean.valueOf(this.getVideoFrameOnlyKeyFrame), Boolean.valueOf(this.asyncExtractFeature)};
    }

    public final VEExtractorConfig copy(boolean z, int i, Pair<Integer, Integer> frameSizeLimit, boolean z2, boolean z3, boolean z4) {
        Intrinsics.checkNotNullParameter(frameSizeLimit, "frameSizeLimit");
        return new VEExtractorConfig(z, i, frameSizeLimit, z2, z3, z4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof VEExtractorConfig) {
            return CheckNpe.checkEqual(((VEExtractorConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("VEExtractorConfig:%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final boolean getAsyncExtractFeature() {
        return this.asyncExtractFeature;
    }

    public final Pair<Integer, Integer> getFrameSizeLimit() {
        return this.frameSizeLimit;
    }

    public final boolean getGetVideoFrameOnlyKeyFrame() {
        return this.getVideoFrameOnlyKeyFrame;
    }

    public final boolean getNeedC3Extract() {
        return this.needC3Extract;
    }

    public final boolean getNeedExtract() {
        return this.needExtract;
    }

    public final int getVideoFrameCount() {
        return this.videoFrameCount;
    }

    public VEExtractorConfig() {
        this(true, 50, TuplesKt.to(540, 960), false, false, false);
    }

    public VEExtractorConfig(boolean z, int i, Pair<Integer, Integer> frameSizeLimit, boolean z2, boolean z3, boolean z4) {
        Intrinsics.checkNotNullParameter(frameSizeLimit, "frameSizeLimit");
        this.needExtract = z;
        this.videoFrameCount = i;
        this.frameSizeLimit = frameSizeLimit;
        this.needC3Extract = z2;
        this.getVideoFrameOnlyKeyFrame = z3;
        this.asyncExtractFeature = z4;
    }
}
