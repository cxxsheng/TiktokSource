package com.ss.android.ugc.aweme.commercialize.service;

import android.content.Context;
import com.ss.android.ugc.aweme.commercialize.coupon.CouponFetcher;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class CouponFetcherService implements ICouponFetcherService {
    public static volatile CouponFetcherService LIZ;

    public static CouponFetcherService LIZJ() {
        if (LIZ == null) {
            synchronized (CouponFetcherService.class) {
                if (LIZ == null) {
                    LIZ = new CouponFetcherService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.ICouponFetcherService
    public final void LIZIZ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        CouponFetcher.LJIIIIZZ(aweme);
    }

    @Override // com.ss.android.ugc.aweme.commercialize.service.ICouponFetcherService
    public final void LIZ(Context context, Object obj, Function2<? super Boolean, ? super String, Unit> function2) {
        CouponFetcher.LJFF(context, obj, function2);
    }
}
