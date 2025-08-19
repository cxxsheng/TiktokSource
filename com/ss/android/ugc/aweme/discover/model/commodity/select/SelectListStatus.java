package com.ss.android.ugc.aweme.discover.model.commodity.select;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class SelectListStatus extends SelectItemStatus {

    @SerializedName("sub_filters_select_status")
    public List<SelectItemStatus> subSelectItemList = new ArrayList();

    public final List<SelectItemStatus> getSubSelectItemList() {
        return this.subSelectItemList;
    }

    @Override // com.ss.android.ugc.aweme.discover.model.commodity.select.SelectItemStatus
    public int hashCode() {
        String dataId = getDataId();
        if (dataId != null) {
            return dataId.hashCode();
        }
        return 0;
    }

    public final void setSubSelectItemList(List<SelectItemStatus> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.subSelectItemList = list;
    }

    @Override // com.ss.android.ugc.aweme.discover.model.commodity.select.SelectItemStatus
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SelectListStatus)) {
            return false;
        }
        SelectListStatus selectListStatus = (SelectListStatus) obj;
        if (!Intrinsics.areEqual(getDataId(), selectListStatus.getDataId()) || this.subSelectItemList.size() != selectListStatus.subSelectItemList.size()) {
            return false;
        }
        int size = this.subSelectItemList.size();
        for (int i = 0; i < size; i++) {
            if (!Intrinsics.areEqual(this.subSelectItemList.get(i), selectListStatus.subSelectItemList.get(i))) {
                return false;
            }
        }
        return true;
    }
}
