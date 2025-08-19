package com.ss.android.ugc.aweme.feed.quick.uimodule.ordershow.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Map;

/* loaded from: classes36.dex */
public final class FeedOrderPublishSchemaInfo implements Serializable {

    @SerializedName("card_title")
    public String cardTitle;

    @SerializedName("publish_schema_map")
    public Map<String, String> schema;

    public final String getCardTitle() {
        return this.cardTitle;
    }

    public final Map<String, String> getSchema() {
        return this.schema;
    }

    public final void setCardTitle(String str) {
        this.cardTitle = str;
    }

    public final void setSchema(Map<String, String> map) {
        this.schema = map;
    }
}
