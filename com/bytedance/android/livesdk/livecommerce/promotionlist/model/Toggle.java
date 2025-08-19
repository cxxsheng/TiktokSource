package com.bytedance.android.livesdk.livecommerce.promotionlist.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes47.dex */
public final class Toggle implements Serializable {

    @SerializedName("elements")
    public final List<ToggleElement> elements;

    @SerializedName("toggle_type")
    public final int toggleType;

    public final List<ToggleElement> getElements() {
        return this.elements;
    }

    public final int getToggleType() {
        return this.toggleType;
    }
}
