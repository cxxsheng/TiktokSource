package com.ss.android.ugc.aweme.degrade.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;

@ABKey("component_degrade_config_exp")
/* loaded from: classes21.dex */
public final class ComponentDegradeConfigExp {

    @Group(isDefault = true)
    public static final ComponentDegradeConfig LIZ;
    public static final Lazy LIZIZ;
    public static final Lazy LIZJ;
    public static final Lazy LIZLLL;
    public static final Lazy LJ;
    public static final Lazy LJFF;
    public static final Lazy LJI;

    public static ComponentDegradeConfig LIZ() {
        return (ComponentDegradeConfig) LIZIZ.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v29, types: [T, com.ss.android.ugc.aweme.degrade.experiment.ComponentDegradeConfig] */
    static {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = new ComponentDegradeConfig();
        }
        LIZ = (ComponentDegradeConfig) callScope.getCallResult().value;
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(537));
        LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(541));
        LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(539));
        LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(540));
        LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(538));
        LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(542));
    }
}
