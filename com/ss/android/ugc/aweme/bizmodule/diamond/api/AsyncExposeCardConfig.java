package com.ss.android.ugc.aweme.bizmodule.diamond.api;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes17.dex */
public final class AsyncExposeCardConfig implements Serializable {

    @SerializedName("async_enable")
    public final Boolean asyncEnable;

    @SerializedName("card_type")
    public final Integer cardType;

    public final Boolean getAsyncEnable() {
        return this.asyncEnable;
    }

    public final Integer getCardType() {
        return this.cardType;
    }
}
