package com.ss.android.ugc.aweme.discover.lynx.abtest;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.search.model.SearchDynamicPatch;
import java.io.Serializable;

/* loaded from: classes20.dex */
public final class ItemPreloadExtraConfig implements Serializable {

    @SerializedName("dynamic_patch")
    public SearchDynamicPatch dynamicPatch;

    @SerializedName("number")
    public int number;

    public final SearchDynamicPatch getDynamicPatch() {
        return this.dynamicPatch;
    }

    public final int getNumber() {
        return this.number;
    }

    public final void setDynamicPatch(SearchDynamicPatch searchDynamicPatch) {
        this.dynamicPatch = searchDynamicPatch;
    }

    public final void setNumber(int i) {
        this.number = i;
    }
}
