package com.ss.android.ugc.aweme.socialnotice.api;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FilterDetail;

/* loaded from: classes54.dex */
public final class NoticeAwemeDetailResponse extends BaseResponse {

    @SerializedName("aweme_detail")
    public Aweme a;

    @SerializedName("filter_detail")
    public FilterDetail b;

    public final Aweme LJJLIIIJLJLI() {
        return this.a;
    }

    public final FilterDetail LJJLIIIJLLLLLLLZ() {
        return this.b;
    }
}
