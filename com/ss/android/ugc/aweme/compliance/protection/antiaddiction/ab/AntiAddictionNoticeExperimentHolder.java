package com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ab;

import X.C1318040kIJ;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;

/* loaded from: classes22.dex */
public final class AntiAddictionNoticeExperimentHolder {
    public static final AntiAddictionNoticeExperimentHolder LIZ = new AntiAddictionNoticeExperimentHolder();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((AntiAddictionNoticeExperimentHolder$isOn$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.compliance.protection.antiaddiction.ab.AntiAddictionNoticeExperimentHolder$isOn$2
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v10, types: [T, java.lang.Boolean] */
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean zBooleanValue;
            C1318040kIJ c1318040kIJ = C1318040kIJ.LIZ;
            c1318040kIJ.getClass();
            int i = C1318040kIJ.LIZJ;
            c1318040kIJ.getClass();
            if (i == C1318040kIJ.LIZIZ) {
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope.getHasMatched()) {
                    callScope.getCallResult().value = Boolean.TRUE;
                }
                zBooleanValue = ((Boolean) callScope.getCallResult().value).booleanValue();
            } else {
                c1318040kIJ.getClass();
                c1318040kIJ.getClass();
                if (i != 0) {
                    zBooleanValue = true;
                } else {
                    zBooleanValue = false;
                }
            }
            return Boolean.valueOf(zBooleanValue);
        }
    });
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS326S0000000_28.get$arr$(132));

    public static final boolean LIZ() {
        return ((Boolean) LIZIZ.getValue()).booleanValue();
    }
}
