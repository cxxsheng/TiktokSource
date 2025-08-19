package com.bytedance.android.livesdk.livecommerce.iron.ui.top.dynamic;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes7.dex */
public final class DynamicLayoutDTO implements Serializable {

    @SerializedName("layout_params")
    public final List<DynamicLayoutParams> layoutParams;

    @SerializedName("layout_type")
    public final String layoutType;

    public final List<DynamicLayoutParams> getLayoutParams() {
        return this.layoutParams;
    }

    public final String getLayoutType() {
        return this.layoutType;
    }
}
