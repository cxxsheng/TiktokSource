package com.ss.android.ugc.aweme.ad.feed.coupon;

import X.C2125808Ej;
import X.C931300aEX;
import X.InterfaceC928930aAi;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class CouponServiceDefaultImpl implements ICouponService {
    @Override // com.ss.android.ugc.aweme.ad.feed.coupon.ICouponService
    public final C2125808Ej LIZ(String str, String str2, String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.ad.feed.coupon.ICouponService
    public final void LIZJ(C931300aEX c931300aEX) {
    }

    @Override // com.ss.android.ugc.aweme.ad.feed.coupon.ICouponService
    public final void LIZLLL(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
    }

    @Override // com.ss.android.ugc.aweme.ad.feed.coupon.ICouponService
    public final void LIZIZ(String str, String str2, String scene, InterfaceC928930aAi<C2125808Ej> interfaceC928930aAi) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        if (interfaceC928930aAi != null) {
            interfaceC928930aAi.onFailed(new Exception("SPI Downgrade."));
        }
    }
}
