package com.ss.android.ugc.aweme.ml.video.channel.pad.base.network.response;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes45.dex */
public final class PadMLRecommendUserResponse extends BaseResponse {

    @SerializedName("author_list")
    public final List<User> a;

    @SerializedName("offset")
    public final long b;

    public final long getOffset() {
        return this.b;
    }

    public final List<User> getUserList() {
        return this.a;
    }

    public PadMLRecommendUserResponse() {
        this(new ArrayList(), 0L);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public PadMLRecommendUserResponse(List<? extends User> list, long j) {
        this.a = list;
        this.b = j;
    }
}
