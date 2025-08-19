package com.ss.android.ugc.aweme.homepage.cta.entrance;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("top_left_place_holder")
/* loaded from: classes.dex */
public final class TopLeftPlaceHolderExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((TopLeftPlaceHolderExp$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.homepage.cta.entrance.TopLeftPlaceHolderExp$enable$2
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v6, types: [T, java.lang.Boolean] */
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                CallResult callResult = callScope.getCallResult();
                boolean z = true;
                if (!ABManager.getInstance().getBooleanValue(true, "top_left_place_holder", 31744, true)) {
                    z = false;
                }
                callResult.value = Boolean.valueOf(z);
            }
            return (Boolean) callScope.getCallResult().value;
        }
    });
}
