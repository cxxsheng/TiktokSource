package com.ss.android.ugc.aweme.discover.lynx;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.search.model.SearchDynamicPatch;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes20.dex */
public final class DataResponse implements Serializable {

    @SerializedName("async_strategy")
    public int asyncStrategy = 3;

    @SerializedName("data")
    public List<? extends SearchDynamicPatch> data;

    public final int getAsyncStrategy() {
        return this.asyncStrategy;
    }

    public final List<SearchDynamicPatch> getData() {
        return this.data;
    }

    public final void setAsyncStrategy(int i) {
        this.asyncStrategy = i;
    }

    public final void setData(List<? extends SearchDynamicPatch> list) {
        this.data = list;
    }
}
