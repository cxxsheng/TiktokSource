package com.ss.android.ugc.aweme.recall;

import X.C1298004vn;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS298S0000000_2;

@ABKey("recall_personal_recommend")
/* loaded from: classes23.dex */
public final class RecallPersonalRecommendExperiment {

    @Group(isDefault = true, value = "默认配置")
    public static final C1298004vn LIZ = new C1298004vn(false, 48, 3, "开启个性化推荐功能", "个性为你推荐更多感兴趣的内容", "稍后再说", "一键开启");
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS298S0000000_2.get$arr$(167));

    public static C1298004vn LIZIZ() {
        return (C1298004vn) LIZIZ.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [T, java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r0v9, types: [T, java.lang.Boolean] */
    @JvmStatic
    public static final boolean LIZ() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        callScope.getCallResult().value = Boolean.TRUE;
        callScope.setHasMatched(true);
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.valueOf(LIZIZ().LIZ());
        }
        return ((Boolean) callScope.getCallResult().value).booleanValue();
    }
}
