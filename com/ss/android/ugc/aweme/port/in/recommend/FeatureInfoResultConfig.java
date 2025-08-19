package com.ss.android.ugc.aweme.port.in.recommend;

import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes45.dex */
public final class FeatureInfoResultConfig {
    public final boolean c300;
    public final boolean c3Features;
    public final boolean clip128;
    public final boolean clip128_30m;
    public final boolean contentInfo;
    public final int featureSize;
    public final boolean mergeResult;
    public final boolean metaInfo;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.c300), Boolean.valueOf(this.clip128), Boolean.valueOf(this.clip128_30m), Boolean.valueOf(this.contentInfo), Boolean.valueOf(this.metaInfo), Boolean.valueOf(this.c3Features), Boolean.valueOf(this.mergeResult), Integer.valueOf(this.featureSize)};
    }

    public final FeatureInfoResultConfig copy(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, int i) {
        return new FeatureInfoResultConfig(z, z2, z3, z4, z5, z6, z7, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof FeatureInfoResultConfig) {
            return CheckNpe.checkEqual(((FeatureInfoResultConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("FeatureInfoResultConfig:%s,%s,%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final boolean getC300() {
        return this.c300;
    }

    public final boolean getC3Features() {
        return this.c3Features;
    }

    public final boolean getClip128() {
        return this.clip128;
    }

    public final boolean getClip128_30m() {
        return this.clip128_30m;
    }

    public final boolean getContentInfo() {
        return this.contentInfo;
    }

    public final int getFeatureSize() {
        return this.featureSize;
    }

    public final boolean getMergeResult() {
        return this.mergeResult;
    }

    public final boolean getMetaInfo() {
        return this.metaInfo;
    }

    public FeatureInfoResultConfig() {
        this(false, false, false, false, false, false, false, UserPublishActiveness.INVALID_VALUE);
    }

    public FeatureInfoResultConfig(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, int i) {
        this.c300 = z;
        this.clip128 = z2;
        this.clip128_30m = z3;
        this.contentInfo = z4;
        this.metaInfo = z5;
        this.c3Features = z6;
        this.mergeResult = z7;
        this.featureSize = i;
    }
}
