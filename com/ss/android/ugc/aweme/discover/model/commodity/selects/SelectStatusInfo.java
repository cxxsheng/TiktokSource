package com.ss.android.ugc.aweme.discover.model.commodity.selects;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes20.dex */
public class SelectStatusInfo implements Serializable {
    public transient boolean a;
    public transient boolean b;

    @SerializedName("filters_select_status")
    public List<FilterStatus> filterStatusList;

    @SerializedName("sorts_select_status")
    public SortStatus sortStatus;

    public final List<FilterStatus> getFilterStatusList() {
        return this.filterStatusList;
    }

    public final boolean getFiltersBound() {
        return this.b;
    }

    public final SortStatus getSortStatus() {
        return this.sortStatus;
    }

    public final boolean getSortsBound() {
        return this.a;
    }

    public final void setFilterStatusList(List<FilterStatus> list) {
        this.filterStatusList = list;
    }

    public final void setFiltersBound(boolean z) {
        this.b = z;
    }

    public final void setSortStatus(SortStatus sortStatus) {
        this.sortStatus = sortStatus;
    }

    public final void setSortsBound(boolean z) {
        this.a = z;
    }
}
