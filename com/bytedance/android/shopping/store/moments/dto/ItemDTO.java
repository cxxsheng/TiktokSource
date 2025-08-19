package com.bytedance.android.shopping.store.moments.dto;

import X.C0NJG;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.Deprecated;

@Deprecated(message = "混排建议使用商城的结构")
/* loaded from: classes7.dex */
public final class ItemDTO implements Serializable {
    public static final C0NJG Companion = new Object() { // from class: X.0NJG
    };

    @SerializedName("item_data")
    public String itemData;

    @SerializedName("item_id")
    public String itemId;

    @SerializedName("item_type")
    public int itemType = -1;

    @SerializedName("span_size")
    public Integer spanSize;

    public final String getItemData() {
        return this.itemData;
    }

    public final String getItemId() {
        return this.itemId;
    }

    public final int getItemType() {
        return this.itemType;
    }

    public final Integer getSpanSize() {
        return this.spanSize;
    }

    public final void setItemData(String str) {
        this.itemData = str;
    }

    public final void setItemId(String str) {
        this.itemId = str;
    }

    public final void setItemType(int i) {
        this.itemType = i;
    }

    public final void setSpanSize(Integer num) {
        this.spanSize = num;
    }
}
