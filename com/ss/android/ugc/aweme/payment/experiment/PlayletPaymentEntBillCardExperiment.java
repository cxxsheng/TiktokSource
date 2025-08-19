package com.ss.android.ugc.aweme.payment.experiment;

import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;

@ABKey("playlet_payment_ent_bill_card_experiment")
/* loaded from: classes28.dex */
public final class PlayletPaymentEntBillCardExperiment {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(650));

    public static boolean LIZJ() {
        if (LIZLLL() == 1 || LIZLLL() == 4) {
            return true;
        }
        return false;
    }

    public static int LIZLLL() {
        return ((Number) LIZ.getValue()).intValue();
    }

    public static boolean LIZ() {
        if (LIZLLL() == 1 || LIZLLL() == 2 || LIZLLL() == 4) {
            return true;
        }
        return false;
    }

    public static boolean LIZIZ() {
        if (LIZLLL() != 3 && LIZLLL() != 4) {
            return false;
        }
        return true;
    }
}
