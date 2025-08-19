package com.bytedance.caijing.sdk.biz.googleiap.api.bean;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class CJIAPQueryProductsParams {
    public final List<String> LIZ;

    public CJIAPQueryProductsParams(List<String> productIds, String productType) {
        Intrinsics.checkNotNullParameter(productIds, "productIds");
        Intrinsics.checkNotNullParameter(productType, "productType");
        this.LIZ = productIds;
    }
}
