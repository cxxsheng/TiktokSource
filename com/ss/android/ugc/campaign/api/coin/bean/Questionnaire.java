package com.ss.android.ugc.campaign.api.coin.bean;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class Questionnaire {

    @SerializedName("bubble")
    public final CoinPendantConfBubble bubble;

    @SerializedName("fe_data")
    public final String feData;

    @SerializedName("key")
    public final String key;

    @SerializedName("log_extra")
    public Map<String, ? extends Object> logExtra;

    @SerializedName("qtn_display_config")
    public final QtnDisplayConfig qtnDisplayConfig;

    @SerializedName("schema")
    public final String schema;

    public final Questionnaire copy(String str, CoinPendantConfBubble coinPendantConfBubble, String str2, String str3, QtnDisplayConfig qtnDisplayConfig, Map<String, ? extends Object> map) {
        return new Questionnaire(str, coinPendantConfBubble, str2, str3, qtnDisplayConfig, map);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Questionnaire)) {
            return false;
        }
        Questionnaire questionnaire = (Questionnaire) obj;
        return Intrinsics.areEqual(this.key, questionnaire.key) && Intrinsics.areEqual(this.bubble, questionnaire.bubble) && Intrinsics.areEqual(this.schema, questionnaire.schema) && Intrinsics.areEqual(this.feData, questionnaire.feData) && Intrinsics.areEqual(this.qtnDisplayConfig, questionnaire.qtnDisplayConfig) && Intrinsics.areEqual(this.logExtra, questionnaire.logExtra);
    }

    public int hashCode() {
        String str = this.key;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        CoinPendantConfBubble coinPendantConfBubble = this.bubble;
        int iHashCode2 = (iHashCode + (coinPendantConfBubble == null ? 0 : coinPendantConfBubble.hashCode())) * 31;
        String str2 = this.schema;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.feData;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        QtnDisplayConfig qtnDisplayConfig = this.qtnDisplayConfig;
        int iHashCode5 = (iHashCode4 + (qtnDisplayConfig == null ? 0 : qtnDisplayConfig.hashCode())) * 31;
        Map<String, ? extends Object> map = this.logExtra;
        return iHashCode5 + (map != null ? map.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Questionnaire(key=");
        sb.append(this.key);
        sb.append(", bubble=");
        sb.append(this.bubble);
        sb.append(", schema=");
        sb.append(this.schema);
        sb.append(", feData=");
        sb.append(this.feData);
        sb.append(", qtnDisplayConfig=");
        sb.append(this.qtnDisplayConfig);
        sb.append(", logExtra=");
        sb.append(this.logExtra);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final CoinPendantConfBubble getBubble() {
        return this.bubble;
    }

    public final String getFeData() {
        return this.feData;
    }

    public final String getKey() {
        return this.key;
    }

    public final Map<String, Object> getLogExtra() {
        return this.logExtra;
    }

    public final QtnDisplayConfig getQtnDisplayConfig() {
        return this.qtnDisplayConfig;
    }

    public final String getSchema() {
        return this.schema;
    }

    public Questionnaire() {
        this(null, null, null, null, null, null);
    }

    public final void setLogExtra(Map<String, ? extends Object> map) {
        this.logExtra = map;
    }

    public Questionnaire(String str, CoinPendantConfBubble coinPendantConfBubble, String str2, String str3, QtnDisplayConfig qtnDisplayConfig, Map<String, ? extends Object> map) {
        this.key = str;
        this.bubble = coinPendantConfBubble;
        this.schema = str2;
        this.feData = str3;
        this.qtnDisplayConfig = qtnDisplayConfig;
        this.logExtra = map;
    }
}
