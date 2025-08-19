package com.ss.android.ugc.aweme.sticker.slideslip.config;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class AIRecommendConfig {
    public final Function0<String> LIZ;
    public final Function0<Integer> LIZIZ;
    public final Function0<Float> LIZJ;
    public final Function0<Integer> LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AIRecommendConfig) {
            return CheckNpe.checkEqual(((AIRecommendConfig) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AIRecommendConfig:%s,%s,%s,%s", LIZ());
    }

    public AIRecommendConfig() {
        this(AFLambdaS317S0000000_19.get$arr$(947), AFLambdaS317S0000000_19.get$arr$(948), AFLambdaS317S0000000_19.get$arr$(949), AFLambdaS317S0000000_19.get$arr$(950));
    }

    public AIRecommendConfig(Function0<String> categoryName, Function0<Integer> firstEffectShowCount, Function0<Float> waitingTime, Function0<Integer> maxPlaceHolderCount) {
        Intrinsics.checkNotNullParameter(categoryName, "categoryName");
        Intrinsics.checkNotNullParameter(firstEffectShowCount, "firstEffectShowCount");
        Intrinsics.checkNotNullParameter(waitingTime, "waitingTime");
        Intrinsics.checkNotNullParameter(maxPlaceHolderCount, "maxPlaceHolderCount");
        this.LIZ = categoryName;
        this.LIZIZ = firstEffectShowCount;
        this.LIZJ = waitingTime;
        this.LIZLLL = maxPlaceHolderCount;
    }
}
