package com.ss.android.ugc.aweme.miniluna.idl.playlist;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.List;

/* loaded from: classes42.dex */
public final class GetMixCollectionResponse extends BaseResponse {

    @SerializedName("mixed_collections")
    public List<FlatMixedItemInfo> a;

    @SerializedName("next_cursor")
    public String b;

    @SerializedName("total_num")
    public int c;

    @SerializedName("has_more")
    public final boolean d;

    public final List<FlatMixedItemInfo> LJJLIIIJLJLI() {
        return this.a;
    }

    public final boolean getHasMore() {
        return this.d;
    }

    public final String getNextCursor() {
        return this.b;
    }

    public final int getTotalNum() {
        return this.c;
    }
}
