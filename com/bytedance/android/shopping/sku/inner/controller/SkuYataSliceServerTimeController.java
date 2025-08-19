package com.bytedance.android.shopping.sku.inner.controller;

import X.C017Z;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ecom.arch.slice.render.context.SlcRenderContext;
import com.bytedance.android.shopping.sku.common.utils.SkuCommonLog;
import com.bytedance.android.shopping.sku.inner.container.SkuYataFragment;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class SkuYataSliceServerTimeController {
    public Long LIZ;

    public SkuYataSliceServerTimeController(SkuYataFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    public final void LIZ(SlcRenderContext slcRenderContext, long j) {
        Long l = this.LIZ;
        if (l != null && l.longValue() == j) {
            Lazy lazy = SkuCommonLog.LIZ;
            SkuCommonLog.LIZ("SkuYataSliceServerTimeController", AFLambdaS303S0000000_7.get$arr$(686));
            return;
        }
        this.LIZ = Long.valueOf(j);
        long j2 = 1000;
        long jCurrentTimeMillis = System.currentTimeMillis() / j2;
        int i = C017Z.LIZ;
        long jLIZJ = jCurrentTimeMillis - ECSettingKeys.getEC_SKU_PAGE_CONFIG().LIZJ();
        if (j <= jCurrentTimeMillis + ECSettingKeys.getEC_SKU_PAGE_CONFIG().LIZJ() && jLIZJ <= j) {
            if (slcRenderContext != null) {
                slcRenderContext.setServerTime(System.currentTimeMillis() / j2);
            }
            Lazy lazy2 = SkuCommonLog.LIZ;
            SkuCommonLog.LIZ("SkuYataSliceServerTimeController", AFLambdaS303S0000000_7.get$arr$(687));
            return;
        }
        if (slcRenderContext != null) {
            slcRenderContext.setServerTime(j);
        }
        Lazy lazy3 = SkuCommonLog.LIZ;
        SkuCommonLog.LIZ("SkuYataSliceServerTimeController", AFLambdaS303S0000000_7.get$arr$(688));
    }
}
