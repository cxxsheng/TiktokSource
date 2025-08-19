package com.ss.android.ugc.aweme.ml.video.channel.abtest;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("homepage_mediumvideo_refresh_opt")
/* loaded from: classes.dex */
public final class MLChannelContinueRefreshOpt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((MLChannelContinueRefreshOpt$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.ml.video.channel.abtest.MLChannelContinueRefreshOpt$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean z = true;
            if (((Number) MLChannelContinueRefreshOpt.LIZIZ.getValue()).intValue() != 1 || MLChannelNewArchExp.LIZ()) {
                z = false;
            }
            return Boolean.valueOf(z);
        }
    });
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((MLChannelContinueRefreshOpt$value$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.ml.video.channel.abtest.MLChannelContinueRefreshOpt$value$2
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v8, types: [T, java.lang.Integer] */
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            int intValue = ABManager.getInstance().getIntValue(true, "homepage_mediumvideo_refresh_opt", 31744, -1);
            Lazy lazy = MLChannelContinueRefreshOpt.LIZ;
            if (intValue == -1) {
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope.getHasMatched()) {
                    callScope.getCallResult().value = 0;
                }
                intValue = ((Number) callScope.getCallResult().value).intValue();
            }
            return Integer.valueOf(intValue);
        }
    });

    public static boolean LIZ() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }
}
