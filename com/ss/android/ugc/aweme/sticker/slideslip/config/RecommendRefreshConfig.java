package com.ss.android.ugc.aweme.sticker.slideslip.config;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class RecommendRefreshConfig {
    public final Function0<String> LIZ;
    public final Function0<Integer> LIZIZ;
    public final Function0<Float> LIZJ;
    public final Function0<Integer> LIZLLL;
    public final Function0<Float> LJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof RecommendRefreshConfig) {
            return CheckNpe.checkEqual(((RecommendRefreshConfig) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RecommendRefreshConfig:%s,%s,%s,%s,%s", LIZ());
    }

    public RecommendRefreshConfig() {
        this(AFLambdaS317S0000000_19.get$arr$(951), AFLambdaS317S0000000_19.get$arr$(952), AFLambdaS317S0000000_19.get$arr$(953), AFLambdaS317S0000000_19.get$arr$(954), AFLambdaS316S0000000_18.get$arr$(488));
    }

    public RecommendRefreshConfig(Function0<String> categoryName, Function0<Integer> firstEffectShowCount, Function0<Float> globalWaitingTime, Function0<Integer> maxPlaceHolderCount, Function0<Float> waitingForImageUrl) {
        Intrinsics.checkNotNullParameter(categoryName, "categoryName");
        Intrinsics.checkNotNullParameter(firstEffectShowCount, "firstEffectShowCount");
        Intrinsics.checkNotNullParameter(globalWaitingTime, "globalWaitingTime");
        Intrinsics.checkNotNullParameter(maxPlaceHolderCount, "maxPlaceHolderCount");
        Intrinsics.checkNotNullParameter(waitingForImageUrl, "waitingForImageUrl");
        this.LIZ = categoryName;
        this.LIZIZ = firstEffectShowCount;
        this.LIZJ = globalWaitingTime;
        this.LIZLLL = maxPlaceHolderCount;
        this.LJ = waitingForImageUrl;
    }
}
