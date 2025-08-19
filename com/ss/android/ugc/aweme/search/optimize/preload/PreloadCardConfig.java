package com.ss.android.ugc.aweme.search.optimize.preload;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes15.dex */
public class PreloadCardConfig implements Serializable {

    @SerializedName("card_type")
    public final int cardType;

    @SerializedName("card_type_name")
    public final String cardTypeName;

    @SerializedName("first_screen_index_limit")
    public final int firstScreenIndexLimit;
    public String kevaSchema;

    @SerializedName("only_preload_template")
    public final int onlyPreloadTemplate;

    @SerializedName("preload_count")
    public final int preloadCount;

    @SerializedName("raw_data")
    public final String rawData;

    @SerializedName("raw_data_setting_key")
    public final String rawDataSettingKey;

    @SerializedName("schema")
    public final String schema;

    @SerializedName("use_async")
    public final boolean useAsync = true;

    public final int getCardType() {
        return this.cardType;
    }

    public final String getCardTypeName() {
        return this.cardTypeName;
    }

    public final int getFirstScreenIndexLimit() {
        return this.firstScreenIndexLimit;
    }

    public final String getKevaSchema() {
        return this.kevaSchema;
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

    public final String getRawDataSettingKey() {
        return this.rawDataSettingKey;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final boolean getUseAsync() {
        return this.useAsync;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PreloadCardConfig(cardTypeName=");
        sb.append(this.cardTypeName);
        sb.append(", preloadCount=");
        sb.append(this.preloadCount);
        sb.append(", firstScreenIndexLimit=");
        sb.append(this.firstScreenIndexLimit);
        sb.append(", schema=");
        sb.append(this.schema);
        sb.append(", rawData=");
        sb.append(this.rawData);
        sb.append(", rawDataSettingKey=");
        sb.append(this.rawDataSettingKey);
        sb.append(", cardType=");
        sb.append(this.cardType);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final void setKevaSchema(String str) {
        this.kevaSchema = str;
    }
}
