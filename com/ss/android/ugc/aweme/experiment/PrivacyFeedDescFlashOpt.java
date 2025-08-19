package com.ss.android.ugc.aweme.experiment;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.ClientExpManager;
import com.bytedance.keva.Keva;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.AFLambdaS342S0000000_44;

/* loaded from: classes40.dex */
public final class PrivacyFeedDescFlashOpt {
    public static boolean LIZ;
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(772));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS342S0000000_44.get$arr$(445));

    /* JADX WARN: Type inference failed for: r0v5, types: [T, java.lang.Integer] */
    @JvmStatic
    public static final void LIZ() {
        int intValue;
        int i = ((Keva) LIZIZ.getValue()).getInt("key_privacy_feed_desc_flash_opt", -1);
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        CallResult callResult = callScope.getCallResult();
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        return;
                    } else {
                        intValue = ABManager.getInstance().getIntValue(true, "dy_privacy_feed_desc_flash_4", ClientExpManager.dy_privacy_feed_desc_flash_4());
                    }
                } else {
                    intValue = ABManager.getInstance().getIntValue(true, "dy_privacy_feed_desc_flash_3", ClientExpManager.dy_privacy_feed_desc_flash_3());
                }
            } else {
                intValue = ABManager.getInstance().getIntValue(true, "dy_privacy_feed_desc_flash_2", ClientExpManager.dy_privacy_feed_desc_flash_2());
            }
        } else {
            intValue = ABManager.getInstance().getIntValue(true, "dy_privacy_feed_desc_flash_1", ClientExpManager.dy_privacy_feed_desc_flash_1());
        }
        callResult.value = Integer.valueOf(intValue);
        callScope.setHasMatched(true);
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult();
        } else {
            callScope.getCallResult();
        }
    }
}
