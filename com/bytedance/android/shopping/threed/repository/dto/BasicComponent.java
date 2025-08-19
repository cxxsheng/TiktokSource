package com.bytedance.android.shopping.threed.repository.dto;

import com.bytedance.android.ec.model.api.CommerceBaseResponse;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class BasicComponent extends CommerceBaseResponse {

    @SerializedName("product_id")
    public final String productId;

    @SerializedName("promotion_id")
    public final String promotionId;

    @SerializedName("promotion_source")
    public final String promotionSource;

    @SerializedName("shop_id")
    public final String shopId;

    public final BasicComponent copy(String str, String str2, String str3, String str4) {
        return new BasicComponent(str, str2, str3, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BasicComponent)) {
            return false;
        }
        BasicComponent basicComponent = (BasicComponent) obj;
        return Intrinsics.areEqual(this.promotionSource, basicComponent.promotionSource) && Intrinsics.areEqual(this.shopId, basicComponent.shopId) && Intrinsics.areEqual(this.productId, basicComponent.productId) && Intrinsics.areEqual(this.promotionId, basicComponent.promotionId);
    }

    public int hashCode() {
        String str = this.promotionSource;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.shopId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.productId;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.promotionId;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BasicComponent(promotionSource=");
        sb.append(this.promotionSource);
        sb.append(", shopId=");
        sb.append(this.shopId);
        sb.append(", productId=");
        sb.append(this.productId);
        sb.append(", promotionId=");
        sb.append(this.promotionId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getProductId() {
        return this.productId;
    }

    public final String getPromotionId() {
        return this.promotionId;
    }

    public final String getPromotionSource() {
        return this.promotionSource;
    }

    public final String getShopId() {
        return this.shopId;
    }

    public BasicComponent() {
        this(null, null, null, null);
    }

    public BasicComponent(String str, String str2, String str3, String str4) {
        this.promotionSource = str;
        this.shopId = str2;
        this.productId = str3;
        this.promotionId = str4;
    }
}
