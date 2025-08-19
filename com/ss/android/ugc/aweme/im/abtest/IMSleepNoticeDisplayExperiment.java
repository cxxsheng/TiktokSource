package com.ss.android.ugc.aweme.im.abtest;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("im_sleep_notice_display")
/* loaded from: classes.dex */
public final class IMSleepNoticeDisplayExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((IMSleepNoticeDisplayExperiment$OPEN$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.im.abtest.IMSleepNoticeDisplayExperiment$OPEN$2
        /* JADX WARN: Multi-variable type inference failed */
        /* JADX WARN: Type inference failed for: r0v6, types: [T, java.lang.Boolean] */
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                CallResult callResult = callScope.getCallResult();
                boolean z = true;
                int intValue = ABManager.getInstance().getIntValue(true, "im_sleep_notice_display", 31744, 1);
                Lazy lazy = IMSleepNoticeDisplayExperiment.LIZ;
                if (intValue == 0) {
                    z = false;
                }
                callResult.value = Boolean.valueOf(z);
            }
            return (Boolean) callScope.getCallResult().value;
        }
    });
}
