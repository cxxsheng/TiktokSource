package com.ss.android.ugc.aweme.im.sdk.group.fansgroup.active.api;

import X.C1730370v1M;
import X.C375570EhE;
import X.C397260Fb7;
import X.C398860Fdh;
import X.C398930Fdo;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.tags.GroupMemberActiveTagModel;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.tags.GroupMemberClubTagModel;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.tags.GroupMemberFansValueTagModel;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.tags.GroupMemberLiveSubscriptionModel;
import java.util.List;

/* loaded from: classes29.dex */
public final class GroupMemberTagPageModel extends BaseResponse {

    @SerializedName("active_info_list")
    public List<GroupMemberActiveTagModel> a;

    @SerializedName("live_fans_info_list")
    public List<GroupMemberClubTagModel> b;

    @SerializedName("common_labels_list")
    public List<Object> c;

    @SerializedName("im_user_labels_list")
    public List<GroupMemberFansValueTagModel> d;

    @SerializedName("next_cursor")
    public Long e;

    @SerializedName("has_more")
    public Integer f;

    @SerializedName("active_tag_conf")
    public List<C398860Fdh> g;

    @SerializedName("inactive_threshold_conf")
    public List<C397260Fb7> h;

    @SerializedName("fans_icon_config")
    public List<C398930Fdo> i;

    @SerializedName("fans_icon_config_new")
    public List<C1730370v1M> j;

    @SerializedName("purchased_fans_icon_config")
    public List<C1730370v1M> k;

    @SerializedName("live_fans_info_expire_interval")
    public Long l;

    /* renamed from: m, reason: collision with root package name */
    @SerializedName("webcast_subscribe_info_list")
    public List<GroupMemberLiveSubscriptionModel> f10713m;

    @SerializedName("user_enter_group_info")
    public List<C375570EhE> n;

    public final List<GroupMemberActiveTagModel> LJJLIIIJLJLI() {
        return this.a;
    }

    public final List<C398860Fdh> LJJLIIIJLLLLLLLZ() {
        return this.g;
    }

    public final List<C398930Fdo> LJJLIIJ() {
        return this.i;
    }

    public final List<C1730370v1M> LJJLJ() {
        return this.j;
    }

    public final List<GroupMemberFansValueTagModel> LJJLJLI() {
        return this.d;
    }

    public final List<C397260Fb7> LJJLL() {
        return this.h;
    }

    public final Long LJJZ() {
        return this.l;
    }

    public final List<GroupMemberClubTagModel> LJJZZI() {
        return this.b;
    }

    public final List<GroupMemberLiveSubscriptionModel> LJJZZIII() {
        return this.f10713m;
    }

    public final List<C1730370v1M> LJLI() {
        return this.k;
    }

    public final List<C375570EhE> LJLIIL() {
        return this.n;
    }

    public final Integer getHasMore() {
        return this.f;
    }

    public final Long getNextCursor() {
        return this.e;
    }
}
