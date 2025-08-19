package com.bytedance.creationkit.domainservice.extractor;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes32.dex */
public final class ILAC3300ExtExtractorConfig {
    public final boolean forceExtract;
    public final boolean needExtract;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.needExtract), Boolean.valueOf(this.forceExtract)};
    }

    public final ILAC3300ExtExtractorConfig copy(boolean z, boolean z2) {
        return new ILAC3300ExtExtractorConfig(z, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ILAC3300ExtExtractorConfig) {
            return CheckNpe.checkEqual(((ILAC3300ExtExtractorConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("ILAC3300ExtExtractorConfig:%s,%s", getObjects());
    }

    public final boolean getForceExtract() {
        return this.forceExtract;
    }

    public final boolean getNeedExtract() {
        return this.needExtract;
    }

    public ILAC3300ExtExtractorConfig() {
        this(false, true);
    }

    public ILAC3300ExtExtractorConfig(boolean z, boolean z2) {
        this.needExtract = z;
        this.forceExtract = z2;
    }
}
