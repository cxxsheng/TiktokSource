package com.ss.android.ugc.aweme.im.sdk.workbench.detail.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes38.dex */
public final class MissionCardButtonBody implements Serializable {

    @SerializedName("color")
    public Integer color;

    @SerializedName("schema")
    public String schema;

    @SerializedName("text")
    public String text;

    public final Integer getColor() {
        return this.color;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final String getText() {
        return this.text;
    }

    public final void setColor(Integer num) {
        this.color = num;
    }

    public final void setSchema(String str) {
        this.schema = str;
    }

    public final void setText(String str) {
        this.text = str;
    }
}
