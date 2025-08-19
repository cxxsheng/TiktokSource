package com.bytedance.creationkit.domainservice.extractor;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes32.dex */
public final class ILAClip12830MExtractorConfig {
    public final boolean forceExtract;
    public final boolean needExtract;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.needExtract), Boolean.valueOf(this.forceExtract)};
    }

    public final ILAClip12830MExtractorConfig copy(boolean z, boolean z2) {
        return new ILAClip12830MExtractorConfig(z, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ILAClip12830MExtractorConfig) {
            return CheckNpe.checkEqual(((ILAClip12830MExtractorConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("ILAClip12830MExtractorConfig:%s,%s", getObjects());
    }

    public final boolean getForceExtract() {
        return this.forceExtract;
    }

    public final boolean getNeedExtract() {
        return this.needExtract;
    }

    public ILAClip12830MExtractorConfig() {
        this(false, true);
    }

    public ILAClip12830MExtractorConfig(boolean z, boolean z2) {
        this.needExtract = z;
        this.forceExtract = z2;
    }
}
