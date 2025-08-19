package com.bytedance.android.shopping.sku.common.controller;

import X.C348940DfN;
import X.C349530DgK;
import android.util.LruCache;
import com.bytedance.android.shopping.sku.common.monitor.error.SkuRunCatchExtKt;
import kotlin.jvm.internal.ALambdaS12S1010000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class SkuCommonBigPicCacheController {
    public static final C349530DgK LIZ = new LruCache<String, C348940DfN>() { // from class: X.0DgK
    };

    public static C348940DfN LIZ(String productId) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        return LIZ.get(productId);
    }

    public static void LIZIZ(String productId, boolean z) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        SkuRunCatchExtKt.LIZ(null, "SkuCommonBigPicCacheController", new ALambdaS12S1010000_7(productId, z, 1));
    }
}
