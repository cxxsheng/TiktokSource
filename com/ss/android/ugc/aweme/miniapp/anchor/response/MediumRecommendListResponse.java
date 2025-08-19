package com.ss.android.ugc.aweme.miniapp.anchor.response;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.miniapp.anchor.response.model.MediumInfo;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes22.dex */
public final class MediumRecommendListResponse extends ListResponse<MediumInfo> {

    @SerializedName("anchor_list")
    public final List<MediumInfo> a;

    @SerializedName("total")
    public int b;

    @SerializedName("offset")
    public int c;

    @SerializedName("limit")
    public int d;

    @Override // com.ss.android.ugc.aweme.miniapp.anchor.response.ListResponse
    public final int getCursor() {
        return this.c;
    }

    @Override // com.ss.android.ugc.aweme.miniapp.anchor.response.ListResponse
    public final List<MediumInfo> LJJLIIIJLJLI() {
        List<MediumInfo> list = this.a;
        if (list == null) {
            return new ArrayList();
        }
        return list;
    }

    @Override // com.ss.android.ugc.aweme.miniapp.anchor.response.ListResponse
    public final boolean isHasMore() {
        List arrayList = this.a;
        if (arrayList == null) {
            arrayList = new ArrayList();
        }
        if (arrayList.size() < this.b) {
            return true;
        }
        return false;
    }
}
