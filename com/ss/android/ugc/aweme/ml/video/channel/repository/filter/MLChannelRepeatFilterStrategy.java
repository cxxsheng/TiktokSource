package com.ss.android.ugc.aweme.ml.video.channel.repository.filter;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("ml_channel_data_repeat_filter")
/* loaded from: classes.dex */
public final class MLChannelRepeatFilterStrategy {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((MLChannelRepeatFilterStrategy$value$2) new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.ml.video.channel.repository.filter.MLChannelRepeatFilterStrategy$value$2
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v9, types: [T, java.lang.Integer] */
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Integer invoke() {
            int intValue = ABManager.getInstance().getIntValue(true, "ml_channel_data_repeat_filter", 31744, -1);
            if (intValue == -1) {
                CallScope callScope = new CallScope();
                AwemePaasTargetUtilsKt.getCurrentAppTarget();
                if (!callScope.getHasMatched()) {
                    callScope.getCallResult().value = 1;
                }
                intValue = ((Number) callScope.getCallResult().value).intValue();
            }
            return Integer.valueOf(intValue);
        }
    });

    public static int LIZ() {
        return ((Number) LIZ.getValue()).intValue();
    }
}
