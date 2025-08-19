package com.bytedance.android.shopping.sku.inner.controller;

import X.C349520DgJ;
import android.util.LruCache;
import com.bytedance.android.shopping.sku.common.monitor.error.SkuRunCatchExtKt;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS183S1100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class SkuYataSelfSaveBizFieldsCacheController {
    public static final C349520DgJ LIZ = new LruCache<String, HashMap<String, Object>>() { // from class: X.0DgJ
    };

    public static void LIZ(String promotionId, Map map) {
        Intrinsics.checkNotNullParameter(promotionId, "promotionId");
        Intrinsics.checkNotNullParameter(map, "map");
        SkuRunCatchExtKt.LIZ(null, "SkuYataTradeModeCacheController", new ALambdaS183S1100000_7(promotionId, (String) map, (Map<String, Object>) 33));
    }
}
