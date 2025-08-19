package com.ss.android.ugc.aweme.search.components.absettings;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes20.dex */
public final class FilterItemConfig implements Serializable {

    @SerializedName("component_id")
    public String componentId;

    @SerializedName("count")
    public int count;

    public final String getComponentId() {
        return this.componentId;
    }

    public final int getCount() {
        return this.count;
    }

    public final void setComponentId(String str) {
        this.componentId = str;
    }

    public final void setCount(int i) {
        this.count = i;
    }
}
