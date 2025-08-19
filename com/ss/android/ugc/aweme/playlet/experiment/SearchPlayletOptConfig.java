package com.ss.android.ugc.aweme.playlet.experiment;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes15.dex */
public final class SearchPlayletOptConfig {

    @SerializedName("continue_play")
    public final boolean LIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SearchPlayletOptConfig) {
            return CheckNpe.checkEqual(((SearchPlayletOptConfig) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SearchPlayletOptConfig:%s", LIZ());
    }

    public final boolean getNeedContinuePlay() {
        return this.LIZ;
    }

    public SearchPlayletOptConfig() {
        this(false);
    }

    public SearchPlayletOptConfig(boolean z) {
        this.LIZ = z;
    }
}
