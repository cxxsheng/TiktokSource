package com.bytedance.android.shopping.store.home.entity;

import com.bytedance.android.ec.store.repository.vo.ECTagListDTO;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes7.dex */
public final class ShopTags implements Serializable {

    @SerializedName("long_term_indicators")
    public ECTagListDTO longTermIndicators;

    @SerializedName("short_term_indicators")
    public ECTagListDTO shortTermIndicators;

    public final ECTagListDTO getLongTermIndicators() {
        return this.longTermIndicators;
    }

    public final ECTagListDTO getShortTermIndicators() {
        return this.shortTermIndicators;
    }

    public final void setLongTermIndicators(ECTagListDTO eCTagListDTO) {
        this.longTermIndicators = eCTagListDTO;
    }

    public final void setShortTermIndicators(ECTagListDTO eCTagListDTO) {
        this.shortTermIndicators = eCTagListDTO;
    }
}
