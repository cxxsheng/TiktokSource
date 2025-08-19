package com.ss.android.ugc.aweme.search.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes20.dex */
public final class CardRenderExtra implements Serializable {

    @SerializedName("card_type_name")
    public String cardTypeName;

    @SerializedName("height")
    public int height;

    @SerializedName("schema")
    public String schema;

    @SerializedName("type")
    public String type;

    public final String getCardTypeName() {
        return this.cardTypeName;
    }

    public final int getHeight() {
        return this.height;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final String getType() {
        return this.type;
    }

    public final void setCardTypeName(String str) {
        this.cardTypeName = str;
    }

    public final void setHeight(int i) {
        this.height = i;
    }

    public final void setSchema(String str) {
        this.schema = str;
    }

    public final void setType(String str) {
        this.type = str;
    }
}
