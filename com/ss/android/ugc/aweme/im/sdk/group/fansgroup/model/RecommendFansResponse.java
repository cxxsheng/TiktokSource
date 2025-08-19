package com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.List;

/* loaded from: classes54.dex */
public final class RecommendFansResponse extends BaseResponse {

    @SerializedName("fans_list")
    public List<RecommendFans> a;

    @SerializedName("invite_num_left")
    public Integer b = 0;

    @SerializedName("invite_group_id")
    public Long c;

    @SerializedName("is_backup")
    public boolean d;

    @SerializedName("has_more")
    public boolean e;

    @SerializedName("next_cursor")
    public int f;

    public final List<RecommendFans> LJJLIIIJLJLI() {
        return this.a;
    }

    public final Integer LJJLIIIJLLLLLLLZ() {
        return this.b;
    }

    public final boolean LJJLIIJ() {
        return this.d;
    }

    public final boolean getHasMore() {
        return this.e;
    }

    public final int getNextCursor() {
        return this.f;
    }
}
