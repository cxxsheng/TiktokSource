package com.ss.android.ugc.aweme.collect.component;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes52.dex */
public final class DitoLabelGroup implements Serializable {

    @SerializedName("default_selected_value")
    public String defaultSelect;

    @SerializedName("selector_type")
    public final int groupType;

    @SerializedName("selectors")
    public final List<DitoLabel> items;

    public final String getDefaultSelect() {
        return this.defaultSelect;
    }

    public final int getGroupType() {
        return this.groupType;
    }

    public final List<DitoLabel> getItems() {
        return this.items;
    }

    public DitoLabelGroup() {
        this(null, 0, null);
    }

    public final void setDefaultSelect(String str) {
        this.defaultSelect = str;
    }

    public DitoLabelGroup(String str, int i, List<DitoLabel> list) {
        this.defaultSelect = str;
        this.groupType = i;
        this.items = list;
    }
}
