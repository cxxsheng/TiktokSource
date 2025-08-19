package com.ss.android.ugc.aweme.mix.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import java.util.List;

/* loaded from: classes48.dex */
public final class MixListCollectionResponse extends BaseResponse {

    @SerializedName("mix_infos")
    public final List<MixStruct> a;

    @SerializedName("cursor")
    public final long b;

    @SerializedName("has_more")
    public final int c;

    @SerializedName("total")
    public final long d;

    @SerializedName("log_pb")
    public final LogPbBean e;

    public final List<MixStruct> LJJLIIIJLJLI() {
        return this.a;
    }

    public final long getCursor() {
        return this.b;
    }

    public final int getHasMore() {
        return this.c;
    }

    public final long getTotal() {
        return this.d;
    }
}
