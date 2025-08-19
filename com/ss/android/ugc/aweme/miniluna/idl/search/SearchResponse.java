package com.ss.android.ugc.aweme.miniluna.idl.search;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.miniluna.idl.base.LunaBaseResponse;
import java.util.List;

/* loaded from: classes13.dex */
public final class SearchResponse extends LunaBaseResponse {

    @SerializedName("result_groups")
    public List<NetSearchResultGroup> a;

    public final List<NetSearchResultGroup> LJJLIIIJLJLI() {
        return this.a;
    }

    public SearchResponse(List<NetSearchResultGroup> list) {
        this.a = list;
    }
}
