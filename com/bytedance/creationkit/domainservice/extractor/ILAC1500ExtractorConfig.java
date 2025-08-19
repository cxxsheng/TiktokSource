package com.bytedance.creationkit.domainservice.extractor;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes32.dex */
public final class ILAC1500ExtractorConfig {
    public final boolean forceExtract;
    public final boolean needExtract;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.needExtract), Boolean.valueOf(this.forceExtract)};
    }

    public final ILAC1500ExtractorConfig copy(boolean z, boolean z2) {
        return new ILAC1500ExtractorConfig(z, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ILAC1500ExtractorConfig) {
            return CheckNpe.checkEqual(((ILAC1500ExtractorConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("ILAC1500ExtractorConfig:%s,%s", getObjects());
    }

    public final boolean getForceExtract() {
        return this.forceExtract;
    }

    public final boolean getNeedExtract() {
        return this.needExtract;
    }

    public ILAC1500ExtractorConfig() {
        this(false, true);
    }

    public ILAC1500ExtractorConfig(boolean z, boolean z2) {
        this.needExtract = z;
        this.forceExtract = z2;
    }
}
