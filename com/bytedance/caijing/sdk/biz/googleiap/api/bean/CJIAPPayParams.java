package com.bytedance.caijing.sdk.biz.googleiap.api.bean;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class CJIAPPayParams {
    public CJIAPPayParams(String appId, String merchantId, String tradeNo, String productType, String productId, String sdkParams) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(merchantId, "merchantId");
        Intrinsics.checkNotNullParameter(tradeNo, "tradeNo");
        Intrinsics.checkNotNullParameter(productType, "productType");
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(sdkParams, "sdkParams");
    }
}
