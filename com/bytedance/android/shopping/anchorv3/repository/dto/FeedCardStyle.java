package com.bytedance.android.shopping.anchorv3.repository.dto;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes53.dex */
public final class FeedCardStyle implements Serializable {

    @SerializedName("card_spacing")
    public Integer cardSpacing;

    public final Integer getCardSpacing() {
        return this.cardSpacing;
    }

    public final void setCardSpacing(Integer num) {
        this.cardSpacing = num;
    }
}
