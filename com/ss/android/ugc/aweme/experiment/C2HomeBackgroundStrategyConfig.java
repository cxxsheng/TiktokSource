package com.ss.android.ugc.aweme.experiment;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class C2HomeBackgroundStrategyConfig {

    @SerializedName("enable")
    public final boolean enable;

    @SerializedName("enable_back_strategy")
    public final boolean enableBackStrategy;

    @SerializedName("enable_mob")
    public final boolean enableMob;

    @SerializedName("strategy")
    public final C2HomeBackgroundStrategy strategy;

    private Object[] getObjects() {
        return new Object[]{Boolean.valueOf(this.enable), Boolean.valueOf(this.enableMob), Boolean.valueOf(this.enableBackStrategy), this.strategy};
    }

    public final C2HomeBackgroundStrategyConfig copy(boolean z, boolean z2, boolean z3, C2HomeBackgroundStrategy strategy) {
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        return new C2HomeBackgroundStrategyConfig(z, z2, z3, strategy);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2HomeBackgroundStrategyConfig) {
            return CheckNpe.checkEqual(((C2HomeBackgroundStrategyConfig) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("C2HomeBackgroundStrategyConfig:%s,%s,%s,%s", getObjects());
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final boolean getEnableBackStrategy() {
        return this.enableBackStrategy;
    }

    public final boolean getEnableMob() {
        return this.enableMob;
    }

    public final C2HomeBackgroundStrategy getStrategy() {
        return this.strategy;
    }

    public C2HomeBackgroundStrategyConfig() {
        this(false, false, false, new C2HomeBackgroundStrategy(60000L, CollectionsKt__CollectionsJVMKt.listOf("all"), CollectionsKt__CollectionsKt.emptyList(), false, false));
    }

    public C2HomeBackgroundStrategyConfig(boolean z, boolean z2, boolean z3, C2HomeBackgroundStrategy strategy) {
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        this.enable = z;
        this.enableMob = z2;
        this.enableBackStrategy = z3;
        this.strategy = strategy;
    }
}
