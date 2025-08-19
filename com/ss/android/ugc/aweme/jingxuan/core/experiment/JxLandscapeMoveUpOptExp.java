package com.ss.android.ugc.aweme.jingxuan.core.experiment;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("jx_landscape_move_up_opt")
/* loaded from: classes.dex */
public final class JxLandscapeMoveUpOptExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((JxLandscapeMoveUpOptExp$value$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.jingxuan.core.experiment.JxLandscapeMoveUpOptExp$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            return Integer.valueOf(ABManager.getInstance().getIntValue(true, "jx_landscape_move_up_opt", 31744, 0));
        }
    });
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((JxLandscapeMoveUpOptExp$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.jingxuan.core.experiment.JxLandscapeMoveUpOptExp$enable$2
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Removed duplicated region for block: B:11:0x003a  */
        /* JADX WARN: Type inference failed for: r0v13, types: [T, java.lang.Boolean] */
        @Override // kotlin.jvm.functions.Function0
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public /* bridge */ /* synthetic */ java.lang.Boolean invoke() {
            /*
                r3 = this;
                com.ss.aweme.paas.CallScope r2 = new com.ss.aweme.paas.CallScope
                r2.<init>()
                com.ss.aweme.paas.AwemePaasTargetUtilsKt.getCurrentAppTarget()
                boolean r0 = r2.getHasMatched()
                if (r0 != 0) goto L16
                com.ss.aweme.paas.CallResult r1 = r2.getCallResult()
                java.lang.Boolean r0 = java.lang.Boolean.FALSE
                r1.value = r0
            L16:
                com.ss.aweme.paas.CallResult r0 = r2.getCallResult()
                T r0 = r0.value
                java.lang.Boolean r0 = (java.lang.Boolean) r0
                boolean r0 = r0.booleanValue()
                if (r0 == 0) goto L3a
                kotlin.Lazy r0 = com.ss.android.ugc.aweme.jingxuan.core.experiment.JxLandscapeMoveUpOptExp.LIZ
                kotlin.Lazy r0 = com.ss.android.ugc.aweme.jingxuan.core.experiment.JxLandscapeMoveUpOptExp.LIZ
                java.lang.Object r0 = r0.getValue()
                java.lang.Number r0 = (java.lang.Number) r0
                int r1 = r0.intValue()
                r0 = 1
                if (r1 != r0) goto L3a
            L35:
                java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
                return r0
            L3a:
                r0 = 0
                goto L35
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.jingxuan.core.experiment.JxLandscapeMoveUpOptExp$enable$2.invoke():java.lang.Object");
        }
    });
}
