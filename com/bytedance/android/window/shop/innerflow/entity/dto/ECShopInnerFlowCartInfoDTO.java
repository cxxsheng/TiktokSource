package com.bytedance.android.window.shop.innerflow.entity.dto;

import X.C0CW0;
import com.bytedance.android.ec.model.api.CommerceBaseResponse;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ECShopInnerFlowCartInfoDTO extends CommerceBaseResponse {

    @SerializedName("shop_cart")
    public final C0CW0 shopCartInfoDTO;

    public final ECShopInnerFlowCartInfoDTO copy(C0CW0 c0cw0) {
        return new ECShopInnerFlowCartInfoDTO(c0cw0);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ECShopInnerFlowCartInfoDTO) && Intrinsics.areEqual(this.shopCartInfoDTO, ((ECShopInnerFlowCartInfoDTO) obj).shopCartInfoDTO);
    }

    public int hashCode() {
        C0CW0 c0cw0 = this.shopCartInfoDTO;
        if (c0cw0 == null) {
            return 0;
        }
        return c0cw0.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECShopInnerFlowCartInfoDTO(shopCartInfoDTO=");
        sb.append(this.shopCartInfoDTO);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C0CW0 getShopCartInfoDTO() {
        return this.shopCartInfoDTO;
    }

    public ECShopInnerFlowCartInfoDTO() {
        this(null);
    }

    public ECShopInnerFlowCartInfoDTO(C0CW0 c0cw0) {
        this.shopCartInfoDTO = c0cw0;
    }
}
