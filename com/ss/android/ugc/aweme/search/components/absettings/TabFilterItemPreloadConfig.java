package com.ss.android.ugc.aweme.search.components.absettings;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.ArrayList;

/* loaded from: classes20.dex */
public final class TabFilterItemPreloadConfig implements Serializable {

    @SerializedName("config")
    public ArrayList<FilterItemConfig> config;

    @SerializedName("enable")
    public boolean enable;

    public final ArrayList<FilterItemConfig> getConfig() {
        return this.config;
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final void setConfig(ArrayList<FilterItemConfig> arrayList) {
        this.config = arrayList;
    }

    public final void setEnable(boolean z) {
        this.enable = z;
    }
}
