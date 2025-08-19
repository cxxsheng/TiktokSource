package com.bytedance.android.shopping.anchorv3.matchpurchase.repository.dto;

import com.bytedance.android.ec.model.api.CommerceBaseResponse;
import com.bytedance.android.shopping.threed.repository.dto.BuyButtonComponent;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes53.dex */
public final class MatchPurchaseDynamicResponseDTO extends CommerceBaseResponse {

    @SerializedName("buy_button_component")
    public final BuyButtonComponent component;

    public final BuyButtonComponent getComponent() {
        return this.component;
    }
}
