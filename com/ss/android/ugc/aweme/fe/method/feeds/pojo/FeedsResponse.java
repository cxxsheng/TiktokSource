package com.ss.android.ugc.aweme.fe.method.feeds.pojo;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes20.dex */
public final class FeedsResponse extends BaseResponse {

    @SerializedName("aweme_list")
    public List<Aweme> a = new ArrayList();

    @SerializedName("has_more")
    public boolean b;

    public final boolean getHasMore() {
        return this.b;
    }

    public final List<Aweme> getList() {
        return this.a;
    }

    public final void setHasMore(boolean z) {
        this.b = z;
    }

    public final void setList(List<Aweme> list) {
        this.a = list;
    }
}
