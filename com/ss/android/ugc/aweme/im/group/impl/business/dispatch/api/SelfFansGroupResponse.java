package com.ss.android.ugc.aweme.im.group.impl.business.dispatch.api;

import X.C1437405dB;
import X.C1833130xh6;
import X.C1IQV;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import java.util.List;

/* loaded from: classes31.dex */
public final class SelfFansGroupResponse extends BaseResponse {

    @SerializedName("group_list")
    public List<SelfFansGroup> a;

    @SerializedName("group_create_info")
    public final C1833130xh6 b;

    @SerializedName("next_cursor")
    public final Long c;

    @SerializedName("has_more")
    public final Boolean d;

    @SerializedName("show_count_limit")
    public final Integer e;

    @SerializedName("has_fans_group")
    public final Boolean f;

    @SerializedName("introduce")
    public final C1IQV g;

    @SerializedName("max_group_create_count")
    public final Integer h;

    @SerializedName("banner")
    public final C1437405dB i;

    @SerializedName("can_create_interest_group")
    public final Boolean j;

    @SerializedName("has_creator_fans_group_permission")
    public boolean k;

    @SerializedName("can_show_fans_group_level_intro")
    public boolean l;

    public final List<SelfFansGroup> getGroupList() {
        return this.a;
    }

    public final Boolean getHasMore() {
        return this.d;
    }

    public final Long getNextCursor() {
        return this.c;
    }
}
