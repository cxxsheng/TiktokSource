package com.bytedance.android.shopping.store.slicecard.dto;

import X.C0NO3;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class SliceConfig implements Serializable {
    public static final C0NO3 Companion = new C0NO3();

    @SerializedName("slice_configs")
    public Map<String, ShopSliceItemConfig> configs = MapsKt__MapsKt.emptyMap();

    public final Map<String, ShopSliceItemConfig> getConfigs() {
        return this.configs;
    }

    public final void setConfigs(Map<String, ShopSliceItemConfig> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.configs = map;
    }
}
