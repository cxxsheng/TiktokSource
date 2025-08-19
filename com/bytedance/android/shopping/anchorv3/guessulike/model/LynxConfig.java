package com.bytedance.android.shopping.anchorv3.guessulike.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes53.dex */
public final class LynxConfig implements Serializable {

    @SerializedName("id")
    public final String id;

    @SerializedName("lynx_schema")
    public final String lynxSchema;

    public final String getId() {
        return this.id;
    }

    public final String getLynxSchema() {
        return this.lynxSchema;
    }
}
