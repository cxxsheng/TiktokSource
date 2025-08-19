package com.ss.android.ugc.aweme.payment.service;

import X.C1695330u6q;
import X.C1695390u6w;
import X.C1695530u7A;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.payment.api.IPaymentDataUtilService;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class PaymentDataUtilService implements IPaymentDataUtilService {
    public static volatile PaymentDataUtilService LIZ;

    public static PaymentDataUtilService LJ() {
        if (LIZ == null) {
            synchronized (PaymentDataUtilService.class) {
                if (LIZ == null) {
                    LIZ = new PaymentDataUtilService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentDataUtilService
    public final Pair<Long, Long> LIZ(Aweme aweme) {
        return C1695390u6w.LIZJ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentDataUtilService
    public final C1695330u6q LIZLLL(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        return C1695390u6w.LIZIZ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentDataUtilService
    public final void LIZIZ(Aweme aweme, C1695330u6q newPaymentData) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(newPaymentData, "newPaymentData");
        C1695390u6w.LJ(aweme, newPaymentData);
    }

    @Override // com.ss.android.ugc.aweme.payment.api.IPaymentDataUtilService
    public final void LIZJ(Aweme aweme, int i, C1695530u7A c1695530u7A, long j, boolean z) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        C1695390u6w.LJFF(aweme, i, c1695530u7A, j, z);
    }
}
