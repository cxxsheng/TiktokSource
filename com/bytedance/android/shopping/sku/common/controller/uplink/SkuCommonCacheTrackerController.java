package com.bytedance.android.shopping.sku.common.controller.uplink;

import X.C0E67;
import X.C353090Dm4;
import X.C356940DsH;
import com.bytedance.android.ec.yata.YaTaInstance;
import com.bytedance.android.shopping.buynow.cache.UltimateBuyCacheHelper;
import com.bytedance.android.shopping.buynow.cache.UltimateBuyCacheQueryHelper;
import com.bytedance.android.shopping.sku.common.utils.SkuCommonLog;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS121S0110000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class SkuCommonCacheTrackerController {
    public static C356940DsH LIZ(YaTaInstance yaTaInstance, C353090Dm4 info) {
        Intrinsics.checkNotNullParameter(info, "info");
        Map<String, UltimateBuyCacheQueryHelper> map = UltimateBuyCacheHelper.LIZIZ;
        boolean zLJ = UltimateBuyCacheHelper.LJ(yaTaInstance, info.LIZ);
        Lazy lazy = SkuCommonLog.LIZ;
        SkuCommonLog.LIZ("SkuCommonCacheTrackerController", new ALambdaS121S0110000_7(zLJ, info, 9));
        if (zLJ) {
            return new C356940DsH(true, C0E67.LIZJ(false, null, null, 7));
        }
        return new C356940DsH(false, null);
    }
}
