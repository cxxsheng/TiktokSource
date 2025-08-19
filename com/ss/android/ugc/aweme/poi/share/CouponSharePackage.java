package com.ss.android.ugc.aweme.poi.share;

import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.share.LinkDefaultSharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class CouponSharePackage extends LinkDefaultSharePackage {
    public static final /* synthetic */ int d = 0;
    public final PoiStruct a;
    public final String b;
    public final PoiBundle c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CouponSharePackage(SharePackage.Builder builder, PoiStruct poi, String couponId, PoiBundle poiBundle) {
        super(builder);
        Intrinsics.checkNotNullParameter(builder, "builder");
        Intrinsics.checkNotNullParameter(poi, "poi");
        Intrinsics.checkNotNullParameter(couponId, "couponId");
        Intrinsics.checkNotNullParameter(poiBundle, "poiBundle");
        this.a = poi;
        this.b = couponId;
        this.c = poiBundle;
    }
}
