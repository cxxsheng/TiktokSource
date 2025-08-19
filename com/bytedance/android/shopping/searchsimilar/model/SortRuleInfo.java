package com.bytedance.android.shopping.searchsimilar.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes53.dex */
public final class SortRuleInfo implements Serializable {

    @SerializedName("name")
    public final String name;

    @SerializedName("type")
    public final Integer sortType;

    @SerializedName("sub_sort_type")
    public final List<Integer> subSortType;

    public final String getName() {
        return this.name;
    }

    public final Integer getSortType() {
        return this.sortType;
    }

    public final List<Integer> getSubSortType() {
        return this.subSortType;
    }
}
