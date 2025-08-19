package com.ss.android.ugc.aweme.payment.repurchase.model;

import X.AnonymousClass0994;
import com.ss.android.ugc.aweme.payment.request.ApplyCouponScene;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

/* loaded from: classes45.dex */
public final class RePurchaseRequest {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(797));

    public static RePurchaseAPI LIZJ() {
        Object value = LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (RePurchaseAPI) value;
    }

    public static Flow LIZLLL(int i, String str) {
        return FlowKt.m3542catch(FlowKt.flow(new RePurchaseRequest$getRepurchaseBuyPanel$2(str, i, null)), new RePurchaseRequest$getRepurchaseBuyPanel$3(null));
    }

    public static Flow LIZ(String str, int i, String str2, String str3) {
        return FlowKt.m3542catch(FlowKt.flow(new RePurchaseRequest$applyCoupon$2(str, i, str2, str3, null)), new RePurchaseRequest$applyCoupon$3(null));
    }

    public static Flow LIZIZ(String str, int i, String str2, String str3, ApplyCouponScene applyCouponScene) {
        return FlowKt.m3542catch(FlowKt.flow(new RePurchaseRequest$applyPopCoupons$2(str, i, str2, str3, applyCouponScene, null)), new RePurchaseRequest$applyPopCoupons$3(null));
    }

    public static Flow LJ(List list, AnonymousClass0994 anonymousClass0994, List list2, String str, String str2, Integer num) {
        return FlowKt.m3542catch(FlowKt.flow(new RePurchaseRequest$orderBuyPanel$2(list, anonymousClass0994, list2, true, null, str, str2, num, null)), new RePurchaseRequest$orderBuyPanel$3(null));
    }
}
