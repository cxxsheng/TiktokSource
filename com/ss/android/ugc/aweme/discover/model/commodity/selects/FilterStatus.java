package com.ss.android.ugc.aweme.discover.model.commodity.selects;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class FilterStatus extends SelectStatus {

    @SerializedName("sub_filters_select_status")
    public List<SubFilterStatus> subFiltersStatusList;

    public final List<SubFilterStatus> getSubFiltersStatusList() {
        return this.subFiltersStatusList;
    }

    public int hashCode() {
        String id = getId();
        if (id != null) {
            return id.hashCode();
        }
        return 0;
    }

    public final void setSubFiltersStatusList(List<SubFilterStatus> list) {
        this.subFiltersStatusList = list;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof FilterStatus) && Intrinsics.areEqual(getId(), ((SelectStatus) obj).getId())) {
            return true;
        }
        return false;
    }
}
