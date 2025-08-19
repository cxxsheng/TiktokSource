package com.bytedance.android.window.shop.innerflow.entity.dto;

import X.C264110AGo;
import com.bytedance.android.ec.model.api.CommerceBaseResponse;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ECShopInnerFlowDTO extends CommerceBaseResponse {

    @SerializedName("cart_product_num")
    public final String cartProductNumber;

    @SerializedName("cursor")
    public final long cursor;

    @SerializedName("has_more")
    public final boolean hasMore;

    @SerializedName("mix_full_cards")
    public final List<C264110AGo> mixCards;

    @SerializedName("shop_cart_url")
    public final String shopCartUrl;

    public final ECShopInnerFlowDTO copy(boolean z, long j, List<C264110AGo> list, String str, String str2) {
        return new ECShopInnerFlowDTO(z, j, list, str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ECShopInnerFlowDTO)) {
            return false;
        }
        ECShopInnerFlowDTO eCShopInnerFlowDTO = (ECShopInnerFlowDTO) obj;
        return this.hasMore == eCShopInnerFlowDTO.hasMore && this.cursor == eCShopInnerFlowDTO.cursor && Intrinsics.areEqual(this.mixCards, eCShopInnerFlowDTO.mixCards) && Intrinsics.areEqual(this.shopCartUrl, eCShopInnerFlowDTO.shopCartUrl) && Intrinsics.areEqual(this.cartProductNumber, eCShopInnerFlowDTO.cartProductNumber);
    }

    public int hashCode() {
        int i = this.hasMore ? 1231 : 1237;
        long j = this.cursor;
        int i2 = ((i * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        List<C264110AGo> list = this.mixCards;
        int iHashCode = (i2 + (list == null ? 0 : list.hashCode())) * 31;
        String str = this.shopCartUrl;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.cartProductNumber;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECShopInnerFlowDTO(hasMore=");
        sb.append(this.hasMore);
        sb.append(", cursor=");
        sb.append(this.cursor);
        sb.append(", mixCards=");
        sb.append(this.mixCards);
        sb.append(", shopCartUrl=");
        sb.append(this.shopCartUrl);
        sb.append(", cartProductNumber=");
        sb.append(this.cartProductNumber);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getCartProductNumber() {
        return this.cartProductNumber;
    }

    public final long getCursor() {
        return this.cursor;
    }

    public final boolean getHasMore() {
        return this.hasMore;
    }

    public final List<C264110AGo> getMixCards() {
        return this.mixCards;
    }

    public final String getShopCartUrl() {
        return this.shopCartUrl;
    }

    public ECShopInnerFlowDTO() {
        this(false, 0L, null, null, null);
    }

    public ECShopInnerFlowDTO(boolean z, long j, List<C264110AGo> list, String str, String str2) {
        this.hasMore = z;
        this.cursor = j;
        this.mixCards = list;
        this.shopCartUrl = str;
        this.cartProductNumber = str2;
    }
}
