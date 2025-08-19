package com.ss.android.ugc.aweme.im.sdk.relations.core.active.model;

import X.C1848820y6P;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.List;

/* loaded from: classes23.dex */
public final class RecomFoldGroupsResponse extends BaseResponse {

    @SerializedName("fold_group_list")
    public final List<C1848820y6P> a;

    @SerializedName("dont_pull_in_next_bootstrap")
    public final Boolean b;

    @SerializedName("top_image_url")
    public final String c;

    public final String LJJLIIIJLJLI() {
        return this.c;
    }

    public final Boolean LJJLIIIJLLLLLLLZ() {
        return this.b;
    }

    public final List<C1848820y6P> LJJLIIJ() {
        return this.a;
    }
}
