package com.ss.android.ugc.aweme.comment.api.bravo.config;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes18.dex */
public final class TopAreaConfig {
    public final boolean LIZ;
    public final boolean LIZIZ;

    public TopAreaConfig() {
        this(3);
    }

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof TopAreaConfig) {
            return CheckNpe.checkEqual(((TopAreaConfig) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TopAreaConfig:%s,%s", LIZ());
    }

    public TopAreaConfig(int i) {
        this.LIZ = false;
        this.LIZIZ = false;
    }
}
