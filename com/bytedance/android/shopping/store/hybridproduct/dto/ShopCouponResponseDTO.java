package com.bytedance.android.shopping.store.hybridproduct.dto;

import X.C2132408Gx;
import com.bytedance.android.ec.model.api.CommerceBaseResponse;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class ShopCouponResponseDTO extends CommerceBaseResponse {

    @SerializedName("coupon_resp_item_list")
    public final List<C2132408Gx> couponItemList;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final Map<String, String> extra;

    public final ShopCouponResponseDTO copy(List<C2132408Gx> list, Map<String, String> map) {
        return new ShopCouponResponseDTO(list, map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShopCouponResponseDTO)) {
            return false;
        }
        ShopCouponResponseDTO shopCouponResponseDTO = (ShopCouponResponseDTO) obj;
        return Intrinsics.areEqual(this.couponItemList, shopCouponResponseDTO.couponItemList) && Intrinsics.areEqual(this.extra, shopCouponResponseDTO.extra);
    }

    public int hashCode() {
        List<C2132408Gx> list = this.couponItemList;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Map<String, String> map = this.extra;
        return iHashCode + (map != null ? map.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShopCouponResponseDTO(couponItemList=");
        sb.append(this.couponItemList);
        sb.append(", extra=");
        sb.append(this.extra);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C2132408Gx> getCouponItemList() {
        return this.couponItemList;
    }

    public final Map<String, String> getExtra() {
        return this.extra;
    }

    public ShopCouponResponseDTO() {
        this(null, null);
    }

    public ShopCouponResponseDTO(List<C2132408Gx> list, Map<String, String> map) {
        this.couponItemList = list;
        this.extra = map;
    }
}
