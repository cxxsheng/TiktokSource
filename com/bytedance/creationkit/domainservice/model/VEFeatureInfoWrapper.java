package com.bytedance.creationkit.domainservice.model;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class VEFeatureInfoWrapper {
    public final long extractFeatureDuration;
    public final int extractFrameCount;
    public final long extractFrameDuration;
    public final FeatureInfo featureInfo;
    public final boolean isFromCache;
    public final boolean needC3Extract;
    public final boolean needExtract;

    public final VEFeatureInfoWrapper copy(FeatureInfo featureInfo, boolean z, boolean z2, boolean z3, int i, long j, long j2) {
        return new VEFeatureInfoWrapper(featureInfo, z, z2, z3, i, j, j2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VEFeatureInfoWrapper)) {
            return false;
        }
        VEFeatureInfoWrapper vEFeatureInfoWrapper = (VEFeatureInfoWrapper) obj;
        return Intrinsics.areEqual(this.featureInfo, vEFeatureInfoWrapper.featureInfo) && this.needExtract == vEFeatureInfoWrapper.needExtract && this.needC3Extract == vEFeatureInfoWrapper.needC3Extract && this.isFromCache == vEFeatureInfoWrapper.isFromCache && this.extractFrameCount == vEFeatureInfoWrapper.extractFrameCount && this.extractFrameDuration == vEFeatureInfoWrapper.extractFrameDuration && this.extractFeatureDuration == vEFeatureInfoWrapper.extractFeatureDuration;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        FeatureInfo featureInfo = this.featureInfo;
        int iHashCode = (featureInfo == null ? 0 : featureInfo.hashCode()) * 31;
        boolean z = this.needExtract;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        int i2 = (iHashCode + i) * 31;
        boolean z2 = this.needC3Extract;
        int i3 = z2;
        if (z2 != 0) {
            i3 = 1;
        }
        int i4 = (((((i2 + i3) * 31) + (this.isFromCache ? 1 : 0)) * 31) + this.extractFrameCount) * 31;
        long j = this.extractFrameDuration;
        int i5 = (i4 + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.extractFeatureDuration;
        return i5 + ((int) (j2 ^ (j2 >>> 32)));
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VEFeatureInfoWrapper(featureInfo=");
        sb.append(this.featureInfo);
        sb.append(", needExtract=");
        sb.append(this.needExtract);
        sb.append(", needC3Extract=");
        sb.append(this.needC3Extract);
        sb.append(", isFromCache=");
        sb.append(this.isFromCache);
        sb.append(", extractFrameCount=");
        sb.append(this.extractFrameCount);
        sb.append(", extractFrameDuration=");
        sb.append(this.extractFrameDuration);
        sb.append(", extractFeatureDuration=");
        sb.append(this.extractFeatureDuration);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final long getExtractFeatureDuration() {
        return this.extractFeatureDuration;
    }

    public final int getExtractFrameCount() {
        return this.extractFrameCount;
    }

    public final long getExtractFrameDuration() {
        return this.extractFrameDuration;
    }

    public final FeatureInfo getFeatureInfo() {
        return this.featureInfo;
    }

    public final boolean getNeedC3Extract() {
        return this.needC3Extract;
    }

    public final boolean getNeedExtract() {
        return this.needExtract;
    }

    public final boolean isFromCache() {
        return this.isFromCache;
    }

    public VEFeatureInfoWrapper() {
        this(null, false, false, false, 0, 0L, 0L);
    }

    public VEFeatureInfoWrapper(FeatureInfo featureInfo, boolean z, boolean z2, boolean z3, int i, long j, long j2) {
        this.featureInfo = featureInfo;
        this.needExtract = z;
        this.needC3Extract = z2;
        this.isFromCache = z3;
        this.extractFrameCount = i;
        this.extractFrameDuration = j;
        this.extractFeatureDuration = j2;
    }
}
