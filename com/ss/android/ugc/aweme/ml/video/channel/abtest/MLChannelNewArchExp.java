package com.ss.android.ugc.aweme.ml.video.channel.abtest;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.pad_api.profile.IPadUIService;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("ml_channel_new_c2_arch")
/* loaded from: classes.dex */
public final class MLChannelNewArchExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((MLChannelNewArchExp$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.ml.video.channel.abtest.MLChannelNewArchExp$enable$2
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v10, types: [T, java.lang.Boolean] */
        /* JADX WARN: Type inference failed for: r0v15, types: [T, java.lang.Boolean] */
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            Lazy lazy = MLChannelNewArchExp.LIZIZ;
            boolean zBooleanValue = true;
            if (((Number) lazy.getValue()).intValue() == Integer.MIN_VALUE) {
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                callScope.getCallResult().value = Boolean.valueOf(IPadUIService.LIZ.getInstance().isPad());
                callScope.setHasMatched(true);
                if (!callScope.getHasMatched()) {
                    callScope.getCallResult().value = Boolean.FALSE;
                }
                zBooleanValue = ((Boolean) callScope.getCallResult().value).booleanValue();
            } else if (((Number) lazy.getValue()).intValue() != 1) {
                zBooleanValue = false;
            }
            return Boolean.valueOf(zBooleanValue);
        }
    });
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((MLChannelNewArchExp$value$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.ml.video.channel.abtest.MLChannelNewArchExp$value$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            return Integer.valueOf(ABManager.getInstance().getIntValue(true, "ml_channel_new_c2_arch", 31744, Integer.MIN_VALUE));
        }
    });

    public static boolean LIZ() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }
}
