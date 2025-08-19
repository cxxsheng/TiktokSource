package com.ss.android.ugc.aweme.pad_impl.performance.experiment;

import X.AbstractC786750Ums;
import X.C04SK;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS375S0000000_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class StrategyConfig {

    @SerializedName("condition")
    public final List<String> LIZ;

    @SerializedName("anti_condition")
    public final List<String> LIZIZ;

    @SerializedName("abilities")
    public final List<C04SK> LIZJ;

    @SerializedName("interrupt_on_exit")
    public final boolean LIZLLL;

    public final Object[] LJ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, Boolean.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof StrategyConfig) {
            return CheckNpe.checkEqual(((StrategyConfig) obj).LJ(), LJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("StrategyConfig:%s,%s,%s,%s", LJ());
    }

    public final List<C04SK> LIZ() {
        return this.LIZJ;
    }

    public final List<String> LIZIZ() {
        return this.LIZIZ;
    }

    public final List<String> LIZJ() {
        return this.LIZ;
    }

    public final boolean LIZLLL() {
        return this.LIZLLL;
    }

    public final Function1<List<? extends AbstractC786750Ums>, Boolean> LJFF() {
        if (this.LIZ.isEmpty()) {
            return AFLambdaS375S0000000_18.get$arr$(31);
        }
        return new ALambdaS902S0100000_18(this, 68);
    }

    public StrategyConfig() {
        this(CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), false);
    }

    public StrategyConfig(List<String> condition, List<String> antiCondition, List<C04SK> abilities, boolean z) {
        Intrinsics.checkNotNullParameter(condition, "condition");
        Intrinsics.checkNotNullParameter(antiCondition, "antiCondition");
        Intrinsics.checkNotNullParameter(abilities, "abilities");
        this.LIZ = condition;
        this.LIZIZ = antiCondition;
        this.LIZJ = abilities;
        this.LIZLLL = z;
    }
}
