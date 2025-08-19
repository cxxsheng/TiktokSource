package com.ss.android.ugc.aweme.payment.feedrefresh.preload.request;

import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* loaded from: classes45.dex */
public final class EntBillPreloadRequest {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(794));

    public static Flow LIZIZ(String str, Integer num, int i) {
        boolean z;
        Integer num2 = num;
        String str2 = str;
        if ((i & 1) != 0) {
            str2 = null;
        }
        if ((i & 2) != 0) {
            z = true;
        } else {
            z = false;
        }
        if ((i & 8) != 0) {
            num2 = null;
        }
        return FlowKt.m3542catch(FlowKt.flow(new EntBillPreloadRequest$getVipBuyPanel$2(str2, z, false, num2, null)), new EntBillPreloadRequest$getVipBuyPanel$3(null));
    }

    public static Flow LIZ(String str, int i, String str2, int i2, int i3, String str3) {
        return FlowKt.m3542catch(FlowKt.flow(new EntBillPreloadRequest$getBuyPanel$2(str, i, true, false, null, false, true, false, null, str2, i2, i3, str3, null)), new EntBillPreloadRequest$getBuyPanel$3(null));
    }
}
