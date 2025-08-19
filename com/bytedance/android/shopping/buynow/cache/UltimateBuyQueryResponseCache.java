package com.bytedance.android.shopping.buynow.cache;

import X.C345970Daa;
import X.C350280DhX;
import X.C350400Dhj;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.sku.UltimateBuyCacheConfig;
import com.bytedance.android.shopping.buynow.tracker.BuyNowLog;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS75S0210000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class UltimateBuyQueryResponseCache {
    public static final UltimateBuyCacheConfig LIZ = ECSettingKeys.getULTIMATE_BUY_CACHE_CONFIG();
    public static final C345970Daa<C350400Dhj, C350280DhX> LIZIZ;

    static {
        LIZIZ = new C345970Daa<>(r0.getCacheCount());
    }

    public static C350280DhX LIZ(C350400Dhj key) {
        boolean z;
        Intrinsics.checkNotNullParameter(key, "key");
        C350280DhX actual = LIZIZ.getActual(key);
        if (actual != null) {
            z = true;
        } else {
            z = false;
        }
        Lazy lazy = BuyNowLog.LIZ;
        BuyNowLog.LIZIZ("UltimateBuyQueryResponseCache", new ALambdaS75S0210000_7(z, actual, key, 0));
        if (!z) {
            return null;
        }
        return actual;
    }
}
