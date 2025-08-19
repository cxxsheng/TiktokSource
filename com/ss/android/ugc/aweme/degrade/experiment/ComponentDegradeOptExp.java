package com.ss.android.ugc.aweme.degrade.experiment;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("component_degrade_opt")
/* loaded from: classes.dex */
public final class ComponentDegradeOptExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((ComponentDegradeOptExp$isEnabled$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.degrade.experiment.ComponentDegradeOptExp$isEnabled$2
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v6, types: [T, java.lang.Boolean] */
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "component_degrade_opt", 31744, false));
            }
            return (Boolean) callScope.getCallResult().value;
        }
    });
}
