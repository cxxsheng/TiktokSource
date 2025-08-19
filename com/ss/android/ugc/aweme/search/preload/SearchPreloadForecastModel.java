package com.ss.android.ugc.aweme.search.preload;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes15.dex */
public final class SearchPreloadForecastModel implements Serializable {

    @SerializedName("card_type")
    public final int cardType;

    @SerializedName("card_type_name")
    public final String cardTypeName;

    @SerializedName("only_preload_template")
    public final int onlyPreloadTemplate;

    @SerializedName("preload_count")
    public final int preloadCount;

    @SerializedName("raw_data")
    public final String rawData;

    @SerializedName("schema")
    public final String schema;

    public final int getCardType() {
        return this.cardType;
    }

    public final String getCardTypeName() {
        return this.cardTypeName;
    }

    public final int getOnlyPreloadTemplate() {
        return this.onlyPreloadTemplate;
    }

    public final int getPreloadCount() {
        return this.preloadCount;
    }

    public final String getRawData() {
        return this.rawData;
    }

    public final String getSchema() {
        return this.schema;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchPreloadForecastModel(cardTypeName=");
        sb.append(this.cardTypeName);
        sb.append(", preloadCount=");
        sb.append(this.preloadCount);
        sb.append(", schema=");
        sb.append(this.schema);
        sb.append(", rawData=");
        sb.append(this.rawData);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
