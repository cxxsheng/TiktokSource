package com.ss.android.ugc.aweme.commerce.sdk.mall.ab;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class MallDeliveryConfig {

    @SerializedName("mall_delivery_enable_channels")
    public JsonObject mallDeliveryEnableChannels;

    @SerializedName("mall_delivery_enable_native")
    public Integer mallDeliveryEnableNative;

    @SerializedName("mall_delivery_enable_types")
    public ArrayList<String> mallDeliveryEnableTypes;

    public final MallDeliveryConfig copy(Integer num, ArrayList<String> mallDeliveryEnableTypes, JsonObject jsonObject) {
        Intrinsics.checkNotNullParameter(mallDeliveryEnableTypes, "mallDeliveryEnableTypes");
        return new MallDeliveryConfig(num, mallDeliveryEnableTypes, jsonObject);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MallDeliveryConfig)) {
            return false;
        }
        MallDeliveryConfig mallDeliveryConfig = (MallDeliveryConfig) obj;
        return Intrinsics.areEqual(this.mallDeliveryEnableNative, mallDeliveryConfig.mallDeliveryEnableNative) && Intrinsics.areEqual(this.mallDeliveryEnableTypes, mallDeliveryConfig.mallDeliveryEnableTypes) && Intrinsics.areEqual(this.mallDeliveryEnableChannels, mallDeliveryConfig.mallDeliveryEnableChannels);
    }

    public int hashCode() {
        Integer num = this.mallDeliveryEnableNative;
        int iHashCode = (((num == null ? 0 : num.hashCode()) * 31) + this.mallDeliveryEnableTypes.hashCode()) * 31;
        JsonObject jsonObject = this.mallDeliveryEnableChannels;
        return iHashCode + (jsonObject != null ? jsonObject.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MallDeliveryConfig(mallDeliveryEnableNative=");
        sb.append(this.mallDeliveryEnableNative);
        sb.append(", mallDeliveryEnableTypes=");
        sb.append(this.mallDeliveryEnableTypes);
        sb.append(", mallDeliveryEnableChannels=");
        sb.append(this.mallDeliveryEnableChannels);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final JsonObject getMallDeliveryEnableChannels() {
        return this.mallDeliveryEnableChannels;
    }

    public final Integer getMallDeliveryEnableNative() {
        return this.mallDeliveryEnableNative;
    }

    public final ArrayList<String> getMallDeliveryEnableTypes() {
        return this.mallDeliveryEnableTypes;
    }

    public MallDeliveryConfig() {
        this(0, new ArrayList(), null);
    }

    public final void setMallDeliveryEnableChannels(JsonObject jsonObject) {
        this.mallDeliveryEnableChannels = jsonObject;
    }

    public final void setMallDeliveryEnableNative(Integer num) {
        this.mallDeliveryEnableNative = num;
    }

    public final void setMallDeliveryEnableTypes(ArrayList<String> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<set-?>");
        this.mallDeliveryEnableTypes = arrayList;
    }

    public MallDeliveryConfig(Integer num, ArrayList<String> mallDeliveryEnableTypes, JsonObject jsonObject) {
        Intrinsics.checkNotNullParameter(mallDeliveryEnableTypes, "mallDeliveryEnableTypes");
        this.mallDeliveryEnableNative = num;
        this.mallDeliveryEnableTypes = mallDeliveryEnableTypes;
        this.mallDeliveryEnableChannels = jsonObject;
    }
}
