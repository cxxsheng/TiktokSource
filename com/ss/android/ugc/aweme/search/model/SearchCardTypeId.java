package com.ss.android.ugc.aweme.search.model;

import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes15.dex */
public final class SearchCardTypeId {

    @SerializedName("doc_type")
    public Integer LIZ;

    @SerializedName("ala_src")
    public String LIZIZ;

    @SerializedName("ala_card_type_name")
    public String LIZJ;

    @SerializedName("performance_infos")
    public JsonObject LIZLLL;

    @SerializedName("card_name")
    public String LJ;

    public final String LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final Integer LIZJ() {
        return this.LIZ;
    }

    public final JsonObject LIZLLL() {
        return this.LIZLLL;
    }

    public final String getCardName() {
        return this.LJ;
    }

    public final void setCardName(String str) {
        this.LJ = str;
    }
}
