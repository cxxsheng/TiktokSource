package com.bytedance.creationkit.domainservice.extractor;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes32.dex */
public final class ILAAfterEffectExtractorConfig {
    public final boolean forceExtract;
    public final boolean needExtract;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.needExtract), Boolean.valueOf(this.forceExtract)};
    }

    public final ILAAfterEffectExtractorConfig copy(boolean z, boolean z2) {
        return new ILAAfterEffectExtractorConfig(z, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ILAAfterEffectExtractorConfig) {
            return CheckNpe.checkEqual(((ILAAfterEffectExtractorConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("ILAAfterEffectExtractorConfig:%s,%s", getObjects());
    }

    public final boolean getForceExtract() {
        return this.forceExtract;
    }

    public final boolean getNeedExtract() {
        return this.needExtract;
    }

    public ILAAfterEffectExtractorConfig() {
        this(false, true);
    }

    public ILAAfterEffectExtractorConfig(boolean z, boolean z2) {
        this.needExtract = z;
        this.forceExtract = z2;
    }
}
