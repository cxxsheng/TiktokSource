package com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.mob;

import com.bytedance.locallife.aweme.groupon.api.NearbyHalfType;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes17.dex */
public final class NearbySubPageMobHelperKt {
    public static final NearbyHalfType getSubPageType(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "aweme://poi/detail", false, 2, (Object) null)) {
            return NearbyHalfType.POI_HALF;
        }
        if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "aweme://poi/goodsdetail", false, 2, (Object) null)) {
            return NearbyHalfType.GOODS_HALF;
        }
        if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "aweme://search", false, 2, (Object) null)) {
            return NearbyHalfType.SEARCH_HALF;
        }
        return NearbyHalfType.OTHER;
    }
}
