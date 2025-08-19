package com.ss.android.ugc.aweme.payment.ability;

import X.C1695330u6q;
import X.C1695420u6z;
import X.C1CZK;
import X.C1CZL;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class PaymentGrowthAdUnlockAbilityProvider implements IPaymentAbilityProvider {
    public static PaymentGrowthAdUnlockAbilityProvider LIZJ() {
        return new PaymentGrowthAdUnlockAbilityProvider();
    }

    @Override // com.ss.android.ugc.aweme.payment.ability.IPaymentAbilityProvider
    public final Pair<Class<? extends C1CZL>, C1CZL> LIZ() {
        return new Pair<>(C1CZK.class, new PaymentGrowthAdUnlockAbility());
    }

    @Override // com.ss.android.ugc.aweme.payment.ability.IPaymentAbilityProvider
    public final boolean LIZIZ(C1695330u6q paymentData) {
        C1695420u6z c1695420u6z;
        Intrinsics.checkNotNullParameter(paymentData, "paymentData");
        C1695420u6z c1695420u6z2 = paymentData.LJI;
        if (c1695420u6z2 != null && c1695420u6z2.LIZ() && (c1695420u6z = paymentData.LJI) != null) {
            if (c1695420u6z.LJIJ == 1 || c1695420u6z.LJIJ == 3) {
                return true;
            }
            return false;
        }
        return false;
    }
}
