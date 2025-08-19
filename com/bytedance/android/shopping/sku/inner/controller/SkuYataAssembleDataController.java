package com.bytedance.android.shopping.sku.inner.controller;

import com.bytedance.android.shopping.sku.common.monitor.error.SkuRunCatchExtKt;
import com.bytedance.android.shopping.sku.inner.container.SkuYataFragment;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS532S0200000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class SkuYataAssembleDataController {
    public final SkuYataFragment LIZ;

    public SkuYataAssembleDataController(SkuYataFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.LIZ = fragment;
    }

    public final void LIZ(Map<String, ? extends Object> trackCommonInfo) {
        Intrinsics.checkNotNullParameter(trackCommonInfo, "trackCommonInfo");
        SkuRunCatchExtKt.LIZ(this.LIZ.getViewModel().a.getMonitorId(), "SkuYataAssembleDataController", new ALambdaS532S0200000_7((Map) trackCommonInfo, (Map<String, ? extends Object>) this, (SkuYataAssembleDataController) 192));
    }
}
