package com.ss.android.ugc.aweme.discover.lynx.abtest;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.search.model.SearchDynamicPatch;
import java.io.Serializable;
import java.util.ArrayList;

/* loaded from: classes20.dex */
public final class ItemPreloadConfig implements Serializable {

    @SerializedName("async_strategy")
    public int asyncStrategy = 3;

    @SerializedName("dynamic_patch")
    public SearchDynamicPatch dynamicPatch;

    @SerializedName("extra_card_config")
    public ArrayList<ItemPreloadExtraConfig> extraCardConfig;

    @SerializedName("number")
    public int number;

    public final int getAsyncStrategy() {
        return this.asyncStrategy;
    }

    public final SearchDynamicPatch getDynamicPatch() {
        return this.dynamicPatch;
    }

    public final ArrayList<ItemPreloadExtraConfig> getExtraCardConfig() {
        return this.extraCardConfig;
    }

    public final int getNumber() {
        return this.number;
    }

    public final void setAsyncStrategy(int i) {
        this.asyncStrategy = i;
    }

    public final void setDynamicPatch(SearchDynamicPatch searchDynamicPatch) {
        this.dynamicPatch = searchDynamicPatch;
    }

    public final void setExtraCardConfig(ArrayList<ItemPreloadExtraConfig> arrayList) {
        this.extraCardConfig = arrayList;
    }

    public final void setNumber(int i) {
        this.number = i;
    }
}
