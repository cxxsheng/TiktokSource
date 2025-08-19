package com.ss.android.ugc.aweme.abtest;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("bottom_bar_start_sec_opt_new")
/* loaded from: classes.dex */
public final class BottomBarHighlightExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((BottomBarHighlightExperiment$value$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.abtest.BottomBarHighlightExperiment$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            return Integer.valueOf(ABManager.getInstance().getIntValue(true, "bottom_bar_start_sec_opt_new", 31744, 0));
        }
    });

    public static final int LIZ() {
        return ((Number) LIZ.getValue()).intValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v9, types: [T, java.lang.Boolean] */
    static {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            boolean z = true;
            if (LIZ() != 1 && LIZ() != 2 && LIZ() != 3) {
                z = false;
            }
            callResult.value = Boolean.valueOf(z);
        }
        ((Boolean) callScope.getCallResult().value).booleanValue();
        LIZ();
        LIZ();
        LIZ();
        LIZ();
    }
}
