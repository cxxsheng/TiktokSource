package com.bytedance.android.livesdk.livecommerce.iron.ui.top.dynamic;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes7.dex */
public final class DynamicLayoutParams implements Serializable {

    @SerializedName("elements")
    public final List<DynamicElementLayoutParams> elements;

    @SerializedName("layout_height")
    public final Integer layoutHeight;

    @SerializedName("style")
    public final Integer style;

    public final List<DynamicElementLayoutParams> getElements() {
        return this.elements;
    }

    public final Integer getLayoutHeight() {
        return this.layoutHeight;
    }

    public final Integer getStyle() {
        return this.style;
    }
}
