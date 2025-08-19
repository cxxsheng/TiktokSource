package com.ss.android.ugc.aweme.discover.model.pushtimecard;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes20.dex */
public final class PushTimeLynxFeedOutData implements Serializable {

    @SerializedName("layout")
    public final PushTimeLayoutData layout;

    @SerializedName("life_cycle_strategy")
    public final Integer lifeCycleStrategy;

    @SerializedName("no_show")
    public final int noShow;

    @SerializedName("raw_data")
    public final String rawData;

    @SerializedName("schema")
    public final String schema;

    @SerializedName("type")
    public final String type;

    public final PushTimeLayoutData getLayout() {
        return this.layout;
    }

    public final Integer getLifeCycleStrategy() {
        return this.lifeCycleStrategy;
    }

    public final int getNoShow() {
        return this.noShow;
    }

    public final String getRawData() {
        return this.rawData;
    }

    public final String getSchema() {
        return this.schema;
    }

    public final String getType() {
        return this.type;
    }
}
