package com.bytedance.android.livesdk.livecommerce.iron.ui.top.dynamic;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes7.dex */
public final class DynamicElementLayoutParams implements Serializable {

    @SerializedName("name")
    public final String name;

    @SerializedName("styles")
    public final ConstraintLayoutParams styles;

    public final String getName() {
        return this.name;
    }

    public final ConstraintLayoutParams getStyles() {
        return this.styles;
    }
}
