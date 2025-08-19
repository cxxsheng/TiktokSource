package com.bytedance.android.shopping.sku.common.data;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class GlobalVO implements Serializable {

    @SerializedName("sku_info_map")
    public final Map<String, Sku> skuInfoMap;

    public final Map<String, Sku> getSkuInfoMap() {
        return this.skuInfoMap;
    }

    public GlobalVO() {
        this(MapsKt__MapsKt.emptyMap());
    }

    public GlobalVO(Map<String, Sku> skuInfoMap) {
        Intrinsics.checkNotNullParameter(skuInfoMap, "skuInfoMap");
        this.skuInfoMap = skuInfoMap;
    }
}
