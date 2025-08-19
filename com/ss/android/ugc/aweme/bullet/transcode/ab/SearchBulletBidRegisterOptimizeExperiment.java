package com.ss.android.ugc.aweme.bullet.transcode.ab;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("search_bullet_bid_register_optimize")
/* loaded from: classes.dex */
public final class SearchBulletBidRegisterOptimizeExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((SearchBulletBidRegisterOptimizeExperiment$isEnabled$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.bullet.transcode.ab.SearchBulletBidRegisterOptimizeExperiment$isEnabled$2
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v15, types: [T, java.lang.Boolean] */
        /* JADX WARN: Type inference failed for: r0v7, types: [T, java.lang.Boolean] */
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean zBooleanValue;
            boolean z = true;
            int intValue = ABManager.getInstance().getIntValue(true, "search_bullet_bid_register_optimize", 31744, -1);
            Lazy lazy = SearchBulletBidRegisterOptimizeExperiment.LIZ;
            if (intValue == -1) {
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope.getHasMatched()) {
                    callScope.getCallResult().value = Boolean.FALSE;
                }
                zBooleanValue = ((Boolean) callScope.getCallResult().value).booleanValue();
            } else {
                CallScope callScope2 = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope2.getHasMatched()) {
                    CallResult callResult = callScope2.getCallResult();
                    if (intValue != 1) {
                        z = false;
                    }
                    callResult.value = Boolean.valueOf(z);
                }
                zBooleanValue = ((Boolean) callScope2.getCallResult().value).booleanValue();
            }
            return Boolean.valueOf(zBooleanValue);
        }
    });
}
