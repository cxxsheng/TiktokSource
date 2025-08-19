package com.ss.android.ugc.aweme.payment.autounlock.model;

import X.AnonymousClass0999;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* loaded from: classes45.dex */
public final class IAPAutoUnlockRequest {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(789));

    public static Flow LIZ(AnonymousClass0999 anonymousClass0999, String str) {
        return FlowKt.m3542catch(FlowKt.flow(new IAPAutoUnlockRequest$orderBuy$2(anonymousClass0999, str, null)), new IAPAutoUnlockRequest$orderBuy$3(null));
    }

    public static Flow LIZIZ(int i, int i2, String str) {
        return FlowKt.m3542catch(FlowKt.flow(new IAPAutoUnlockRequest$orderBuyPanel$2(str, i, i2, null)), new IAPAutoUnlockRequest$orderBuyPanel$3(null));
    }
}
