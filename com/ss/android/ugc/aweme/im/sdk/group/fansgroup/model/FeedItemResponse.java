package com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;

/* loaded from: classes.dex */
public final class FeedItemResponse extends BaseResponse {

    @SerializedName("aweme_list")
    public List<? extends Aweme> a;

    public final List<Aweme> getItems() {
        return this.a;
    }
}
