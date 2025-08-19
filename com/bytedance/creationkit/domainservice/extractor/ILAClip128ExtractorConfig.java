package com.bytedance.creationkit.domainservice.extractor;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes32.dex */
public final class ILAClip128ExtractorConfig {
    public final boolean forceExtract;
    public final boolean needExtract;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.needExtract), Boolean.valueOf(this.forceExtract)};
    }

    public final ILAClip128ExtractorConfig copy(boolean z, boolean z2) {
        return new ILAClip128ExtractorConfig(z, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ILAClip128ExtractorConfig) {
            return CheckNpe.checkEqual(((ILAClip128ExtractorConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("ILAClip128ExtractorConfig:%s,%s", getObjects());
    }

    public final boolean getForceExtract() {
        return this.forceExtract;
    }

    public final boolean getNeedExtract() {
        return this.needExtract;
    }

    public ILAClip128ExtractorConfig() {
        this(false, true);
    }

    public ILAClip128ExtractorConfig(boolean z, boolean z2) {
        this.needExtract = z;
        this.forceExtract = z2;
    }
}
