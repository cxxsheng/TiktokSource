package com.ss.android.ugc.aweme.payment.service;

import com.ss.android.ugc.aweme.live.Live;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.payment.inject.IPaymentInjectNetworkService;

/* loaded from: classes37.dex */
public final class PaymentInjectNetworkService implements IPaymentInjectNetworkService {
    public static volatile PaymentInjectNetworkService LIZ;

    public static PaymentInjectNetworkService LIZ() {
        if (LIZ == null) {
            synchronized (PaymentInjectNetworkService.class) {
                if (LIZ == null) {
                    LIZ = new PaymentInjectNetworkService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.payment.inject.IPaymentInjectNetworkService
    public final String getDomain() {
        LiveOuterService.LLLLLLIL().LLL().getClass();
        return Live.getLiveDomain();
    }
}
