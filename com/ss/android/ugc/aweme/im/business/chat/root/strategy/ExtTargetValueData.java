package com.ss.android.ugc.aweme.im.business.chat.root.strategy;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes37.dex */
public final class ExtTargetValueData implements Serializable {

    @SerializedName("key")
    public final String key;

    @SerializedName("predicate")
    public final String predicate;

    @SerializedName("predicate_value")
    public final String predicateValue;

    @SerializedName("predicate_values")
    public final List<String> predicateValues;

    @SerializedName("type")
    public final String type;

    @SerializedName("values")
    public final List<ExtTargetValueData> values;

    public final String getKey() {
        return this.key;
    }

    public final String getPredicate() {
        return this.predicate;
    }

    public final String getPredicateValue() {
        return this.predicateValue;
    }

    public final List<String> getPredicateValues() {
        return this.predicateValues;
    }

    public final String getType() {
        return this.type;
    }

    public final List<ExtTargetValueData> getValues() {
        return this.values;
    }
}
