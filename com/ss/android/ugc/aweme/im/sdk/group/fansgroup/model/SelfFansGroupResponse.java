package com.ss.android.ugc.aweme.im.sdk.group.fansgroup.model;

import X.C1437305dA;
import X.C1833130xh6;
import X.C1IQW;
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
    public final C1IQW g;

    @SerializedName("max_group_create_count")
    public final Integer h;

    @SerializedName("banner")
    public final C1437305dA i;

    @SerializedName("can_create_interest_group")
    public final Boolean j;

    @SerializedName("has_creator_fans_group_permission")
    public boolean k;

    @SerializedName("can_show_fans_group_level_intro")
    public boolean l;

    public final C1833130xh6 LJJLIIIJLJLI() {
        return this.b;
    }

    public final C1437305dA LJJLIIIJLLLLLLLZ() {
        return this.i;
    }

    public final boolean LJJLIIJ() {
        return this.k;
    }

    public final Integer LJJLJ() {
        return this.e;
    }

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
