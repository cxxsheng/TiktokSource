package com.bytedance.android.shopping.orderlist.common.controller;

import X.C337620D5h;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ecom.arch.slice.render.context.SlcDisplayMetrics;
import com.bytedance.android.shopping.orderlist.common.utils.OrderCommonLog;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;

/* loaded from: classes53.dex */
public final class OrderCommonPageConfig {
    public static final /* synthetic */ int LIZ = 0;

    public static SlcDisplayMetrics LIZ() {
        boolean z;
        float fFloatValue;
        Float currentFontScale;
        ECAppInfoService eCAppInfoService = ECAppInfoService.INSTANCE;
        float f = 1.0f;
        if (C337620D5h.LIZLLL(1.0f, eCAppInfoService.getCurrentFontScale()) >= 1.15f) {
            z = true;
        } else {
            z = false;
        }
        Lazy lazy = OrderCommonLog.LIZ;
        OrderCommonLog.LIZJ("OrderCommonPageConfig", AFLambdaS303S0000000_7.get$arr$(459));
        SlcDisplayMetrics.Companion companion = SlcDisplayMetrics.Companion;
        if (z && (currentFontScale = eCAppInfoService.getCurrentFontScale()) != null) {
            fFloatValue = currentFontScale.floatValue();
        } else {
            fFloatValue = 1.0f;
            if (z) {
            }
            return companion.getSlcDisplayMetricsOnWidthAndScale(375.0f, f, fFloatValue);
        }
        if (C337620D5h.LJ(eCAppInfoService.getCurrentFontScale()) > 1.15f) {
            f = 1.15f;
        }
        return companion.getSlcDisplayMetricsOnWidthAndScale(375.0f, f, fFloatValue);
    }
}
