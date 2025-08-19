package com.ss.android.ugc.aweme.performance.brightness;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class StrategyConfig {

    @SerializedName("enhance_same")
    public final boolean enhanceSame;

    @SerializedName("is_toast_enhance")
    public final boolean isToastEnhance;

    @SerializedName("light_sensor_sampling")
    public final int lightSensorSampling;

    @SerializedName("rules")
    public final List<StrategyRule> rules;

    private Object[] getObjects() {
        return new Object[]{this.rules, Boolean.valueOf(this.enhanceSame), Integer.valueOf(this.lightSensorSampling), Boolean.valueOf(this.isToastEnhance)};
    }

    public final StrategyConfig copy(List<StrategyRule> rules, boolean z, int i, boolean z2) {
        Intrinsics.checkNotNullParameter(rules, "rules");
        return new StrategyConfig(rules, z, i, z2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof StrategyConfig) {
            return CheckNpe.checkEqual(((StrategyConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("StrategyConfig:%s,%s,%s,%s", getObjects());
    }

    public final boolean getEnhanceSame() {
        return this.enhanceSame;
    }

    public final int getLightSensorSampling() {
        return this.lightSensorSampling;
    }

    public final List<StrategyRule> getRules() {
        return this.rules;
    }

    public final boolean isToastEnhance() {
        return this.isToastEnhance;
    }

    public StrategyConfig(List<StrategyRule> rules, boolean z, int i, boolean z2) {
        Intrinsics.checkNotNullParameter(rules, "rules");
        this.rules = rules;
        this.enhanceSame = z;
        this.lightSensorSampling = i;
        this.isToastEnhance = z2;
    }
}
