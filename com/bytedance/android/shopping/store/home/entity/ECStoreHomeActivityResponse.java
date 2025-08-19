package com.bytedance.android.shopping.store.home.entity;

import X.C599760NXn;
import X.C599780NXp;
import com.bytedance.android.ec.model.api.CommerceBaseResponse;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import java.util.Map;

/* loaded from: classes7.dex */
public final class ECStoreHomeActivityResponse extends CommerceBaseResponse {

    @SerializedName("activity_dynamic_block")
    public final Blcok block;

    @SerializedName("activity_dynamic_models")
    public final ECStoreDynamicModule dynamicModule;

    @SerializedName("extra_schema")
    public final String extraSchema;

    @SerializedName("float_schema")
    public final Map<String, String> floatSchema;

    @SerializedName("marquee_bubble")
    public final List<C599780NXp> marqueeBubble;

    @SerializedName("multi_marquee_bubble")
    public final List<C599760NXn> multiMarqueeBubble;

    public final Blcok getBlock() {
        return this.block;
    }

    public final ECStoreDynamicModule getDynamicModule() {
        return this.dynamicModule;
    }

    public final String getExtraSchema() {
        return this.extraSchema;
    }

    public final Map<String, String> getFloatSchema() {
        return this.floatSchema;
    }

    public final List<C599780NXp> getMarqueeBubble() {
        return this.marqueeBubble;
    }

    public final List<C599760NXn> getMultiMarqueeBubble() {
        return this.multiMarqueeBubble;
    }
}
