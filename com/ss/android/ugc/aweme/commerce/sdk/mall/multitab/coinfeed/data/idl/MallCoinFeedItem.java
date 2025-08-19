package com.ss.android.ugc.aweme.commerce.sdk.mall.multitab.coinfeed.data.idl;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Map;

/* loaded from: classes54.dex */
public final class MallCoinFeedItem implements Serializable {

    @SerializedName("aweme_item")
    public String awemeItem;

    @SerializedName("id")
    public String id;

    @SerializedName("impression_data")
    public Map<String, String> impressionData;

    @SerializedName("source")
    public Double source;

    @SerializedName("type")
    public Double type;

    public final String getAwemeItem() {
        return this.awemeItem;
    }

    public final String getId() {
        return this.id;
    }

    public final Map<String, String> getImpressionData() {
        return this.impressionData;
    }

    public final Double getSource() {
        return this.source;
    }

    public final Double getType() {
        return this.type;
    }

    public final void setAwemeItem(String str) {
        this.awemeItem = str;
    }

    public final void setId(String str) {
        this.id = str;
    }

    public final void setImpressionData(Map<String, String> map) {
        this.impressionData = map;
    }

    public final void setSource(Double d) {
        this.source = d;
    }

    public final void setType(Double d) {
        this.type = d;
    }
}
