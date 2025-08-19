package com.ss.android.ugc.aweme.payment.ability;

import X.C1695330u6q;
import X.C1CZE;
import X.C1CZL;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class PaymentBlockAbilityProvider implements IPaymentAbilityProvider {
    public static PaymentBlockAbilityProvider LIZJ() {
        return new PaymentBlockAbilityProvider();
    }

    @Override // com.ss.android.ugc.aweme.payment.ability.IPaymentAbilityProvider
    public final boolean LIZIZ(C1695330u6q paymentData) {
        Intrinsics.checkNotNullParameter(paymentData, "paymentData");
        return true;
    }

    @Override // com.ss.android.ugc.aweme.payment.ability.IPaymentAbilityProvider
    public final Pair<Class<? extends C1CZL>, C1CZL> LIZ() {
        return new Pair<>(C1CZE.class, new PaymentBlockAbility());
    }
}
