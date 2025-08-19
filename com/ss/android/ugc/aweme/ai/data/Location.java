package com.ss.android.ugc.aweme.ai.data;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes15.dex */
public final class Location {

    @SerializedName("card_id")
    public String cardId;

    @SerializedName("layer_id")
    public String layerId;

    @SerializedName("section_id")
    public String sectionId;

    public final String getCardId() {
        return this.cardId;
    }

    public final String getLayerId() {
        return this.layerId;
    }

    public final String getSectionId() {
        return this.sectionId;
    }

    public final void setCardId(String str) {
        this.cardId = str;
    }

    public final void setLayerId(String str) {
        this.layerId = str;
    }

    public final void setSectionId(String str) {
        this.sectionId = str;
    }
}
