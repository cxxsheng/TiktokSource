package com.ss.android.ugc.aweme.ml.video.channel.experiment;

import X.C1687280ttr;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;

@ABKey("ml_video_card_resource_location_config")
/* loaded from: classes28.dex */
public final class CardSectionLocationExp {

    @Group(isDefault = true, value = "线上对照")
    public static final C1687280ttr LIZ;
    public static final Lazy LIZIZ;

    public static C1687280ttr LIZ() {
        return (C1687280ttr) LIZIZ.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v9, types: [T, X.0ttr] */
    static {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = new C1687280ttr();
        }
        LIZ = (C1687280ttr) callScope.getCallResult().value;
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(519));
    }
}
