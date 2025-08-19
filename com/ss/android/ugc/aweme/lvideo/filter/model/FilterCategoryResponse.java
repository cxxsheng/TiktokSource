package com.ss.android.ugc.aweme.lvideo.filter.model;

import X.C782502uq;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.lvideo.theater.api.model.LVTBaseResponse;
import java.util.List;

/* loaded from: classes6.dex */
public final class FilterCategoryResponse extends LVTBaseResponse {

    @SerializedName("search_type_list")
    public List<C782502uq> a;

    public final List<C782502uq> LJJLIIIJLJLI() {
        return this.a;
    }

    @Override // com.ss.android.ugc.aweme.lvideo.theater.api.model.LVTBaseResponse
    public final int getDataCount() {
        List<C782502uq> list = this.a;
        if (list != null) {
            return list.size();
        }
        return 0;
    }
}
