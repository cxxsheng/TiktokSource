package com.ss.android.ugc.aweme.ai.model;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes20.dex */
public final class AiProductSearchModel implements Serializable {

    @SerializedName("main_pic_url")
    public String mainPicUrl;

    @SerializedName("pre_search_id")
    public String preSearchId;

    @SerializedName("product_id")
    public String productId;

    @SerializedName("query")
    public String query;

    @SerializedName("schema")
    public String schema;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    public final String getMainPicUrl() {
        return this.mainPicUrl;
    }

    public final String getPreSearchId() {
        return this.preSearchId;
    }

    public final String getProductId() {
        return this.productId;
    }

    public final String getQuery() {
        return this.query;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final String getTitle() {
        return this.title;
    }

    public final void setMainPicUrl(String str) {
        this.mainPicUrl = str;
    }

    public final void setPreSearchId(String str) {
        this.preSearchId = str;
    }

    public final void setProductId(String str) {
        this.productId = str;
    }

    public final void setQuery(String str) {
        this.query = str;
    }

    public final void setSchema(String str) {
        this.schema = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }
}
