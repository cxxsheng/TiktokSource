package com.ss.android.ugc.aweme.search.common.absettings;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes17.dex */
public final class ECSearchPreloadResourceItem implements Serializable {

    @SerializedName("max_age")
    public final Integer maxAge = 150;

    @SerializedName("schema")
    public final List<String> schema;

    public final Integer getMaxAge() {
        return this.maxAge;
    }

    public final List<String> getSchema() {
        return this.schema;
    }
}
