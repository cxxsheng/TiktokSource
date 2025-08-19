package com.bytedance.ies.ugc.aweme.classroom.bean;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class Item implements Serializable {

    @SerializedName("aweme_item_type")
    public final int awemeItemType;

    @SerializedName("goods")
    public final Goods goods;

    @SerializedName("item_id")
    public final long itemId;

    @SerializedName("item_id_str")
    public final String itemIdStr;

    public final Item copy(long j, String str, int i, Goods goods) {
        return new Item(j, str, i, goods);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Item)) {
            return false;
        }
        Item item = (Item) obj;
        return this.itemId == item.itemId && Intrinsics.areEqual(this.itemIdStr, item.itemIdStr) && this.awemeItemType == item.awemeItemType && Intrinsics.areEqual(this.goods, item.goods);
    }

    public int hashCode() {
        long j = this.itemId;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        String str = this.itemIdStr;
        int iHashCode = (((i + (str == null ? 0 : str.hashCode())) * 31) + this.awemeItemType) * 31;
        Goods goods = this.goods;
        return iHashCode + (goods != null ? goods.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Item(itemId=");
        sb.append(this.itemId);
        sb.append(", itemIdStr=");
        sb.append(this.itemIdStr);
        sb.append(", awemeItemType=");
        sb.append(this.awemeItemType);
        sb.append(", goods=");
        sb.append(this.goods);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getAwemeItemType() {
        return this.awemeItemType;
    }

    public final Goods getGoods() {
        return this.goods;
    }

    public final long getItemId() {
        return this.itemId;
    }

    public final String getItemIdStr() {
        return this.itemIdStr;
    }

    public Item() {
        this(-1L, "", -1, null);
    }

    public Item(long j, String str, int i, Goods goods) {
        this.itemId = j;
        this.itemIdStr = str;
        this.awemeItemType = i;
        this.goods = goods;
    }
}
