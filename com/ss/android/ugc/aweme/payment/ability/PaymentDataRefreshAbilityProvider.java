package com.ss.android.ugc.aweme.payment.ability;

import X.C1A9D;
import X.InterfaceC2236701CZl;
import kotlin.Pair;

/* loaded from: classes12.dex */
public final class PaymentDataRefreshAbilityProvider implements IPaymentCommonAbilityProvider {
    public static PaymentDataRefreshAbilityProvider LIZIZ() {
        return new PaymentDataRefreshAbilityProvider();
    }

    @Override // com.ss.android.ugc.aweme.payment.ability.IPaymentCommonAbilityProvider
    public final Pair<Class<? extends C1A9D>, C1A9D> LIZ() {
        return new Pair<>(InterfaceC2236701CZl.class, new PaymentDataRefreshAbility());
    }
}
