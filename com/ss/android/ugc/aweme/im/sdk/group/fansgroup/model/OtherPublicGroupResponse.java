package com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model;

import X.C1436405d1;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.im.group.api.model.join.OtherPublicGroup;
import java.util.List;

/* loaded from: classes31.dex */
public final class OtherPublicGroupResponse extends BaseResponse {

    @SerializedName("show_my_groups")
    public final Integer a;

    @SerializedName("group_list")
    public final List<OtherPublicGroup> b;

    @SerializedName("prompt_info")
    public final C1436405d1 c;

    @SerializedName("recommended_group_sequence")
    public final List<Long> d;

    @SerializedName("has_more")
    public final boolean e;

    @SerializedName("next_cursor")
    public final int f;

    public final C1436405d1 LJJLIIIJLJLI() {
        return this.c;
    }

    public final List<Long> LJJLIIIJLLLLLLLZ() {
        return this.d;
    }

    public final List<OtherPublicGroup> getGroupList() {
        return this.b;
    }
}
