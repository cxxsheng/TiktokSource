package com.bytedance.android.shopping.sku.common.data;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class Sku implements Serializable {

    @SerializedName("can_select")
    public final boolean canSelect;

    @SerializedName("sku_status")
    public final String skuStatus;

    public final boolean getCanSelect() {
        return this.canSelect;
    }

    public final String getSkuStatus() {
        return this.skuStatus;
    }

    public Sku() {
        this(true, "0");
    }

    public Sku(boolean z, String skuStatus) {
        Intrinsics.checkNotNullParameter(skuStatus, "skuStatus");
        this.canSelect = z;
        this.skuStatus = skuStatus;
    }
}
