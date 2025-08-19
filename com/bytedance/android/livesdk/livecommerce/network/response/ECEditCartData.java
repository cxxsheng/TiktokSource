package com.bytedance.android.livesdk.livecommerce.network.response;

import com.bytedance.android.ec.model.sku.CartNumWithBusinessLine;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ECEditCartData implements Serializable {

    @SerializedName("cart_num")
    public final int cartNum;

    @SerializedName("cart_num_with_business_line")
    public final List<CartNumWithBusinessLine> cartNumWithBusinessLine;

    @SerializedName("shop_cart_item")
    public final List<ECShopCartItem> shopCartItem;

    @SerializedName("toast_msg")
    public final String toastMsg;

    public final ECEditCartData copy(List<ECShopCartItem> list, int i, List<CartNumWithBusinessLine> list2, String str) {
        return new ECEditCartData(list, i, list2, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ECEditCartData)) {
            return false;
        }
        ECEditCartData eCEditCartData = (ECEditCartData) obj;
        return Intrinsics.areEqual(this.shopCartItem, eCEditCartData.shopCartItem) && this.cartNum == eCEditCartData.cartNum && Intrinsics.areEqual(this.cartNumWithBusinessLine, eCEditCartData.cartNumWithBusinessLine) && Intrinsics.areEqual(this.toastMsg, eCEditCartData.toastMsg);
    }

    public int hashCode() {
        List<ECShopCartItem> list = this.shopCartItem;
        int iHashCode = (((list == null ? 0 : list.hashCode()) * 31) + this.cartNum) * 31;
        List<CartNumWithBusinessLine> list2 = this.cartNumWithBusinessLine;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str = this.toastMsg;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECEditCartData(shopCartItem=");
        sb.append(this.shopCartItem);
        sb.append(", cartNum=");
        sb.append(this.cartNum);
        sb.append(", cartNumWithBusinessLine=");
        sb.append(this.cartNumWithBusinessLine);
        sb.append(", toastMsg=");
        sb.append(this.toastMsg);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int getCartNum() {
        return this.cartNum;
    }

    public final List<CartNumWithBusinessLine> getCartNumWithBusinessLine() {
        return this.cartNumWithBusinessLine;
    }

    public final List<ECShopCartItem> getShopCartItem() {
        return this.shopCartItem;
    }

    public final String getToastMsg() {
        return this.toastMsg;
    }

    public ECEditCartData() {
        this(null, 0, null, null);
    }

    public ECEditCartData(List<ECShopCartItem> list, int i, List<CartNumWithBusinessLine> list2, String str) {
        this.shopCartItem = list;
        this.cartNum = i;
        this.cartNumWithBusinessLine = list2;
        this.toastMsg = str;
    }
}
