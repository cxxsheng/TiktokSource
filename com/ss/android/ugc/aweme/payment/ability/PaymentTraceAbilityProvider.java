package com.ss.android.ugc.aweme.payment.ability;

import X.C1695330u6q;
import X.C1695420u6z;
import X.C1695520u79;
import X.C1CZL;
import X.InterfaceC8180031j;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class PaymentTraceAbilityProvider implements IPaymentAbilityProvider {
    public static PaymentTraceAbilityProvider LIZJ() {
        return new PaymentTraceAbilityProvider();
    }

    @Override // com.ss.android.ugc.aweme.payment.ability.IPaymentAbilityProvider
    public final Pair<Class<? extends C1CZL>, C1CZL> LIZ() {
        return new Pair<>(InterfaceC8180031j.class, new C1695520u79());
    }

    @Override // com.ss.android.ugc.aweme.payment.ability.IPaymentAbilityProvider
    public final boolean LIZIZ(C1695330u6q paymentData) {
        Intrinsics.checkNotNullParameter(paymentData, "paymentData");
        C1695420u6z c1695420u6z = paymentData.LJI;
        if ((c1695420u6z != null && c1695420u6z.LIZ()) || paymentData.LJII != null) {
            return true;
        }
        return false;
    }
}
