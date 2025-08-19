package com.ss.android.ugc.aweme.payment.ability;

import X.C1695330u6q;
import X.C1695420u6z;
import X.C1CZL;
import X.C1CZP;
import X.C2236601CZb;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class PaymentAuthenticationAbilityProvider implements IPaymentAbilityProvider {
    public static PaymentAuthenticationAbilityProvider LIZJ() {
        return new PaymentAuthenticationAbilityProvider();
    }

    @Override // com.ss.android.ugc.aweme.payment.ability.IPaymentAbilityProvider
    public final Pair<Class<? extends C1CZL>, C1CZL> LIZ() {
        return new Pair<>(C1CZP.class, new C2236601CZb());
    }

    @Override // com.ss.android.ugc.aweme.payment.ability.IPaymentAbilityProvider
    public final boolean LIZIZ(C1695330u6q paymentData) {
        C1695420u6z c1695420u6z;
        Intrinsics.checkNotNullParameter(paymentData, "paymentData");
        C1695420u6z c1695420u6z2 = paymentData.LJI;
        if (c1695420u6z2 != null && c1695420u6z2.LIZ() && (c1695420u6z = paymentData.LJI) != null && c1695420u6z.LJIJ == 1) {
            return true;
        }
        return false;
    }
}
