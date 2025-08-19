package com.ss.android.ugc.aweme.miniapp.anchor.response;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.miniapp.anchor.response.model.MediumInfo;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes22.dex */
public final class MediumSearchListResponse extends ListResponse<MediumInfo> {

    @SerializedName("search_list")
    public final List<MediumInfo> a;

    @SerializedName("offset")
    public int b;

    @SerializedName("has_more")
    public boolean c;

    @SerializedName("limit")
    public int d;

    @Override // com.ss.android.ugc.aweme.miniapp.anchor.response.ListResponse
    public final int getCursor() {
        return this.b;
    }

    @Override // com.ss.android.ugc.aweme.miniapp.anchor.response.ListResponse
    public final boolean isHasMore() {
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
}
