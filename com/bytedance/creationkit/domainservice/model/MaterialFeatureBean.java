package com.bytedance.creationkit.domainservice.model;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class MaterialFeatureBean {
    public final Asset asset;
    public final ILAFeatureInfoWrapper ilaFeatureInfoWrapper;
    public final long totalDuration;
    public final VEFeatureInfoWrapper veFeatureInfoWrapper;

    private Object[] getObjects() {
        return new Object[]{this.asset, this.veFeatureInfoWrapper, this.ilaFeatureInfoWrapper, Long.valueOf(this.totalDuration)};
    }

    public final MaterialFeatureBean copy(Asset asset, VEFeatureInfoWrapper veFeatureInfoWrapper, ILAFeatureInfoWrapper ilaFeatureInfoWrapper, long j) {
        Intrinsics.checkNotNullParameter(asset, "asset");
        Intrinsics.checkNotNullParameter(veFeatureInfoWrapper, "veFeatureInfoWrapper");
        Intrinsics.checkNotNullParameter(ilaFeatureInfoWrapper, "ilaFeatureInfoWrapper");
        return new MaterialFeatureBean(asset, veFeatureInfoWrapper, ilaFeatureInfoWrapper, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof MaterialFeatureBean) {
            return CheckNpe.checkEqual(((MaterialFeatureBean) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("MaterialFeatureBean:%s,%s,%s,%s", getObjects());
    }

    public final Asset getAsset() {
        return this.asset;
    }

    public final ILAFeatureInfoWrapper getIlaFeatureInfoWrapper() {
        return this.ilaFeatureInfoWrapper;
    }

    public final long getTotalDuration() {
        return this.totalDuration;
    }

    public final VEFeatureInfoWrapper getVeFeatureInfoWrapper() {
        return this.veFeatureInfoWrapper;
    }

    public MaterialFeatureBean(Asset asset, VEFeatureInfoWrapper veFeatureInfoWrapper, ILAFeatureInfoWrapper ilaFeatureInfoWrapper, long j) {
        Intrinsics.checkNotNullParameter(asset, "asset");
        Intrinsics.checkNotNullParameter(veFeatureInfoWrapper, "veFeatureInfoWrapper");
        Intrinsics.checkNotNullParameter(ilaFeatureInfoWrapper, "ilaFeatureInfoWrapper");
        this.asset = asset;
        this.veFeatureInfoWrapper = veFeatureInfoWrapper;
        this.ilaFeatureInfoWrapper = ilaFeatureInfoWrapper;
        this.totalDuration = j;
    }
}
