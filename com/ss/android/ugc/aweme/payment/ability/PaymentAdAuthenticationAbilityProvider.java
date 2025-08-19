package com.ss.android.ugc.aweme.payment.ability;

import X.C1695330u6q;
import X.C1695420u6z;
import X.C1CZL;
import X.C1CZP;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class PaymentAdAuthenticationAbilityProvider implements IPaymentAbilityProvider {
    public static PaymentAdAuthenticationAbilityProvider LIZJ() {
        return new PaymentAdAuthenticationAbilityProvider();
    }

    @Override // com.ss.android.ugc.aweme.payment.ability.IPaymentAbilityProvider
    public final Pair<Class<? extends C1CZL>, C1CZL> LIZ() {
        return new Pair<>(C1CZP.class, new PaymentAdAuthenticationAbility());
    }

    @Override // com.ss.android.ugc.aweme.payment.ability.IPaymentAbilityProvider
    public final boolean LIZIZ(C1695330u6q paymentData) {
        Intrinsics.checkNotNullParameter(paymentData, "paymentData");
        C1695420u6z c1695420u6z = paymentData.LJI;
        if (c1695420u6z != null && c1695420u6z.LIZ()) {
            C1695420u6z c1695420u6z2 = paymentData.LJI;
            if (c1695420u6z2 == null) {
                return true;
            }
            if (c1695420u6z2.LJIJ != 1 && c1695420u6z2.LJIJ != 3) {
                return true;
            }
        }
        return false;
    }
}
