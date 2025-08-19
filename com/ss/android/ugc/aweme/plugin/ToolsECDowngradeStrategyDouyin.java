package com.ss.android.ugc.aweme.plugin;

import X.C1787380wVJ;
import com.ss.android.ugc.aweme.services.external.plugin.IToolsECDowngradeStrategyDouyin;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class ToolsECDowngradeStrategyDouyin implements IToolsECDowngradeStrategyDouyin {
    public Boolean LIZ;
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 286));

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v9, types: [T, java.lang.Boolean] */
    @Override // com.ss.android.ugc.aweme.services.external.plugin.IToolsECDowngradeStrategyDouyin
    public final boolean isEcNeedDowngradeImmediately() {
        boolean z = false;
        if (!C1787380wVJ.LIZJ) {
            return false;
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            ECDowngradeStrategy eCDowngradeStrategy = (ECDowngradeStrategy) this.LIZIZ.getValue();
            if (eCDowngradeStrategy != null && eCDowngradeStrategy.isNeedDowngrade()) {
                z = true;
            }
            callResult.value = Boolean.valueOf(z);
        }
        return ((Boolean) callScope.getCallResult().value).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [T, java.lang.Boolean] */
    @Override // com.ss.android.ugc.aweme.services.external.plugin.IToolsECDowngradeStrategyDouyin
    public final boolean isEcNeedDowngrade() {
        Boolean bool = this.LIZ;
        if (bool == null) {
            boolean z = false;
            if (!C1787380wVJ.LIZJ) {
                return false;
            }
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                CallResult callResult = callScope.getCallResult();
                ECDowngradeStrategy eCDowngradeStrategy = (ECDowngradeStrategy) this.LIZIZ.getValue();
                if (eCDowngradeStrategy != null && eCDowngradeStrategy.isNeedDowngrade()) {
                    z = true;
                }
                callResult.value = Boolean.valueOf(z);
            }
            return ((Boolean) callScope.getCallResult().value).booleanValue();
        }
        Intrinsics.checkNotNull(bool, "null cannot be cast to non-null type kotlin.Boolean");
        return bool.booleanValue();
    }
}
