package com.ss.android.ugc.aweme.payment.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;

@ABKey("other_payment_ent_bill_card_experiment")
/* loaded from: classes28.dex */
public final class OtherPaymentEntBillCardExperiment {
    public static final String[] LIZ = {"homepage_hot", "homepage_follow", "homepage_playlet_stream"};
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(632));

    public static boolean LIZ() {
        if (LIZIZ() == 1 || LIZIZ() == 2) {
            return true;
        }
        return false;
    }

    public static int LIZIZ() {
        return ((Number) LIZIZ.getValue()).intValue();
    }
}
