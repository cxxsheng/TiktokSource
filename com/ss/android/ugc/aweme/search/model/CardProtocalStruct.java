package com.ss.android.ugc.aweme.search.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes20.dex */
public final class CardProtocalStruct implements Serializable {

    @SerializedName("render_extra")
    public CardRenderExtra renderExtra;

    @SerializedName("render_type")
    public String renderType;

    public final CardRenderExtra getRenderExtra() {
        return this.renderExtra;
    }

    public final String getRenderType() {
        return this.renderType;
    }

    public final void setRenderExtra(CardRenderExtra cardRenderExtra) {
        this.renderExtra = cardRenderExtra;
    }

    public final void setRenderType(String str) {
        this.renderType = str;
    }
}
