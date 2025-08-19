package com.bytedance.android.livesdk.strategy;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.HashMap;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class AdStrategyFeatures {
    public final HashMap<String, Object> LIZ;

    public final HashMap<String, Object> getData() {
        return this.LIZ;
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AdStrategyFeatures:%s", this.LIZ);
    }

    public AdStrategyFeatures() {
        this(new HashMap());
    }

    public final boolean isAd() {
        Boolean bool;
        Object obj = this.LIZ.get("live_is_ad");
        if ((obj instanceof Boolean) && (bool = (Boolean) obj) != null) {
            return bool.booleanValue();
        }
        return false;
    }

    public AdStrategyFeatures(HashMap<String, Object> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZ = data;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AdStrategyFeatures)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((AdStrategyFeatures) obj).LIZ}, new Object[]{this.LIZ});
    }
}
