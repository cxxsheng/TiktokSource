package com.ss.android.ugc.aweme.live.goodsshelves.bean;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes48.dex */
public final class BrandLabel implements Serializable {

    @SerializedName("label_schema")
    public String labelSchema;

    @SerializedName("label_text")
    public String labelText;

    public final String getLabelSchema() {
        return this.labelSchema;
    }

    public final String getLabelText() {
        return this.labelText;
    }

    public final void setLabelSchema(String str) {
        this.labelSchema = str;
    }

    public final void setLabelText(String str) {
        this.labelText = str;
    }
}
