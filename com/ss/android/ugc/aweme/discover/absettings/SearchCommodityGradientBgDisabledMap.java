package com.ss.android.ugc.aweme.discover.absettings;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes17.dex */
public final class SearchCommodityGradientBgDisabledMap implements Serializable {

    @SerializedName("scenes")
    public final String[] disabledScenes;

    @SerializedName("tabs")
    public final String[] disabledTabs;

    public final String[] getDisabledScenes() {
        return this.disabledScenes;
    }

    public final String[] getDisabledTabs() {
        return this.disabledTabs;
    }

    public SearchCommodityGradientBgDisabledMap() {
        this(null, null);
    }

    public SearchCommodityGradientBgDisabledMap(String[] strArr, String[] strArr2) {
        this.disabledScenes = strArr;
        this.disabledTabs = strArr2;
    }
}
