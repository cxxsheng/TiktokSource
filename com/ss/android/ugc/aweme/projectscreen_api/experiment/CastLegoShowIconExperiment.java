package com.ss.android.ugc.aweme.projectscreen_api.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;

@ABKey("cast_lego_show_icon")
/* loaded from: classes45.dex */
public final class CastLegoShowIconExperiment {
    public static final CastLegoShowIconExperiment LIZ = new CastLegoShowIconExperiment();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(842));

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [T, java.lang.Boolean] */
    @JvmStatic
    public static final boolean getDistance() {
        LIZ.getClass();
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.TRUE;
        }
        return ((Boolean) callScope.getCallResult().value).booleanValue();
    }
}
