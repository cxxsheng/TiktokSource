package com.ss.android.ugc.aweme.collect.component;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes52.dex */
public final class DitoLabelData implements Serializable {

    @SerializedName("shortcut_selector")
    public final List<DitoLabelGroup> labelGroups;

    public final List<DitoLabelGroup> getLabelGroups() {
        return this.labelGroups;
    }

    public DitoLabelData() {
        this(null);
    }

    public DitoLabelData(List<DitoLabelGroup> list) {
        this.labelGroups = list;
    }
}
