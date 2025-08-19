package com.bytedance.android.livesdk.livecommerce.network.response;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class ECShopCartItem implements Serializable {

    @SerializedName("cart_list")
    public final List<ECCartItem> cartItemList;

    public final ECShopCartItem copy(List<ECCartItem> list) {
        return new ECShopCartItem(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ECShopCartItem) && Intrinsics.areEqual(this.cartItemList, ((ECShopCartItem) obj).cartItemList);
    }

    public int hashCode() {
        List<ECCartItem> list = this.cartItemList;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECShopCartItem(cartItemList=");
        sb.append(this.cartItemList);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<ECCartItem> getCartItemList() {
        return this.cartItemList;
    }

    public ECShopCartItem() {
        this(null);
    }

    public ECShopCartItem(List<ECCartItem> list) {
        this.cartItemList = list;
    }
}
