package com.ss.android.ugc.playerkit.exp.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class EngineAutoReleaseConfig {

    @SerializedName("configs")
    public final List<AutoReleaseConfig> autoReleaseConfigs;

    @SerializedName("enable")
    public final boolean enable;

    @SerializedName("threshold")
    public final int threshold;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.enable), Integer.valueOf(this.threshold), this.autoReleaseConfigs};
    }

    public final EngineAutoReleaseConfig copy(boolean z, int i, List<AutoReleaseConfig> autoReleaseConfigs) {
        Intrinsics.checkNotNullParameter(autoReleaseConfigs, "autoReleaseConfigs");
        return new EngineAutoReleaseConfig(z, i, autoReleaseConfigs);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof EngineAutoReleaseConfig) {
            return CheckNpe.checkEqual(((EngineAutoReleaseConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("EngineAutoReleaseConfig:%s,%s,%s", getObjects());
    }

    public final List<AutoReleaseConfig> getAutoReleaseConfigs() {
        return this.autoReleaseConfigs;
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final int getThreshold() {
        return this.threshold;
    }

    public final boolean isEnable() {
        return this.enable;
    }

    public EngineAutoReleaseConfig() {
        this(false, 0, CollectionsKt__CollectionsKt.emptyList());
    }

    public EngineAutoReleaseConfig(boolean z, int i, List<AutoReleaseConfig> autoReleaseConfigs) {
        Intrinsics.checkNotNullParameter(autoReleaseConfigs, "autoReleaseConfigs");
        this.enable = z;
        this.threshold = i;
        this.autoReleaseConfigs = autoReleaseConfigs;
    }
}
