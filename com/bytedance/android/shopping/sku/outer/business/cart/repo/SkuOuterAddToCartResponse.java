package com.bytedance.android.shopping.sku.outer.business.cart.repo;

import com.bytedance.android.ec.model.api.CommerceBaseResponse;
import com.bytedance.android.ec.model.sku.CartNumWithBusinessLine;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class SkuOuterAddToCartResponse extends CommerceBaseResponse {

    @SerializedName("after_add_jump_url")
    public final String addCartNextSchema;

    @SerializedName("cart_id")
    public String cartId = "";

    @SerializedName("cart_num_with_business_line")
    public List<CartNumWithBusinessLine> cartNumWithBusinessLine;

    @SerializedName("count")
    public int count;
    public String logId;

    public final String getAddCartNextSchema() {
        return this.addCartNextSchema;
    }

    public final String getCartId() {
        return this.cartId;
    }

    public final List<CartNumWithBusinessLine> getCartNumWithBusinessLine() {
        return this.cartNumWithBusinessLine;
    }

    public final int getCount() {
        return this.count;
    }

    public final String getLogId() {
        return this.logId;
    }

    public final void setCartNumWithBusinessLine(List<CartNumWithBusinessLine> list) {
        this.cartNumWithBusinessLine = list;
    }

    public final void setCount(int i) {
        this.count = i;
    }

    public final void setLogId(String str) {
        this.logId = str;
    }

    public final void setCartId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.cartId = str;
    }
}
