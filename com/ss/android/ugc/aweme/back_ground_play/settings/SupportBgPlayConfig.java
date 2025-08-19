package com.ss.android.ugc.aweme.back_ground_play.settings;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("support_background_play")
/* loaded from: classes.dex */
public final class SupportBgPlayConfig {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((SupportBgPlayConfig$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.back_ground_play.settings.SupportBgPlayConfig$enable$2
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v6, types: [T, java.lang.Boolean] */
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                CallResult callResult = callScope.getCallResult();
                boolean z = true;
                if (ABManager.getInstance().getIntValue(true, "support_background_play", 31744, 0) != 1) {
                    z = false;
                }
                callResult.value = Boolean.valueOf(z);
            }
            return (Boolean) callScope.getCallResult().value;
        }
    });
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((SupportBgPlayConfig$value$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.back_ground_play.settings.SupportBgPlayConfig$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            return Integer.valueOf(ABManager.getInstance().getIntValue(true, "support_background_play", 31744, 0));
        }
    });
}
