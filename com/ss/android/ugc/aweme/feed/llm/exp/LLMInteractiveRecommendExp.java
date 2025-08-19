package com.ss.android.ugc.aweme.feed.llm.exp;

import com.bytedance.android.ec.host.api.service.IECHostService;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;

@ABKey("llm_interactive_recommend")
/* loaded from: classes18.dex */
public final class LLMInteractiveRecommendExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(385));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(384));

    public static boolean LIZ() {
        IECHostService iECHostService;
        if (((Number) LIZ.getValue()).intValue() == 0 || (iECHostService = (IECHostService) LIZIZ.getValue()) == null || !iECHostService.getRecommendStatus()) {
            return false;
        }
        return true;
    }
}
