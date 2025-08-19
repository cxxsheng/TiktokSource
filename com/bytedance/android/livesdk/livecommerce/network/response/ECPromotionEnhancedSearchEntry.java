package com.bytedance.android.livesdk.livecommerce.network.response;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes7.dex */
public final class ECPromotionEnhancedSearchEntry implements Serializable {

    @SerializedName("hint")
    public final ECPromotionSearchHint hint;

    @SerializedName("schema")
    public final String schema;

    public final ECPromotionSearchHint getHint() {
        return this.hint;
    }

    public final String getSchema() {
        return this.schema;
    }
}
