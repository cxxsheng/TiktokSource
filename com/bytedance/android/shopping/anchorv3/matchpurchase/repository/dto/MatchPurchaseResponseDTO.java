package com.bytedance.android.shopping.anchorv3.matchpurchase.repository.dto;

import com.bytedance.android.ec.model.api.CommerceBaseResponse;
import com.bytedance.android.shopping.anchorv3.matchpurchase.model.MatchPurchasePageComponentDTO;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes53.dex */
public final class MatchPurchaseResponseDTO extends CommerceBaseResponse {

    @SerializedName("data")
    public final List<MatchPurchasePageComponentDTO> data;

    public final List<MatchPurchasePageComponentDTO> getData() {
        return this.data;
    }
}
