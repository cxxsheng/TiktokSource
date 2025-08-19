package com.ss.android.ugc.aweme.jingxuan.core.experiment;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("jx_landscape_move_up_percent_android")
/* loaded from: classes.dex */
public final class JxLandscapeMoveUpExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((JxLandscapeMoveUpExp$value$2) new Function0<Float>() { // from class: com.ss.android.ugc.aweme.jingxuan.core.experiment.JxLandscapeMoveUpExp$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Float invoke() {
            return Float.valueOf(ABManager.getInstance().getFloatValue(true, "jx_landscape_move_up_percent_android", 31744, 3.28f));
        }
    });
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((JxLandscapeMoveUpExp$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.jingxuan.core.experiment.JxLandscapeMoveUpExp$enable$2
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v11, types: [T, java.lang.Boolean] */
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                callScope.getCallResult().value = Boolean.FALSE;
            }
            boolean zBooleanValue = ((Boolean) callScope.getCallResult().value).booleanValue();
            boolean z = false;
            if (zBooleanValue && ((Number) JxLandscapeMoveUpExp.LIZ.getValue()).floatValue() != 3.28f) {
                z = true;
            }
            return Boolean.valueOf(z);
        }
    });
}
