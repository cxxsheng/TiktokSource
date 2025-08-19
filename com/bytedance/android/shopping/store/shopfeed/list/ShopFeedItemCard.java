package com.bytedance.android.shopping.store.shopfeed.list;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.Map;

/* loaded from: classes7.dex */
public final class ShopFeedItemCard implements Serializable {

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public Map<String, String> extra;

    @SerializedName("item_id")
    public String itemId;

    @SerializedName("lynx_card_data")
    public String lynxCardData;

    @SerializedName("lynx_card_schema")
    public String lynxCardSchema;

    @SerializedName("native_card_data")
    public String nativeCardData;

    public final Map<String, String> getExtra() {
        return this.extra;
    }

    public final String getItemId() {
        return this.itemId;
    }

    public final String getLynxCardData() {
        return this.lynxCardData;
    }

    public final String getLynxCardSchema() {
        return this.lynxCardSchema;
    }

    public final String getNativeCardData() {
        return this.nativeCardData;
    }

    public final void setExtra(Map<String, String> map) {
        this.extra = map;
    }

    public final void setItemId(String str) {
        this.itemId = str;
    }

    public final void setLynxCardData(String str) {
        this.lynxCardData = str;
    }

    public final void setLynxCardSchema(String str) {
        this.lynxCardSchema = str;
    }

    public final void setNativeCardData(String str) {
        this.nativeCardData = str;
    }
}
