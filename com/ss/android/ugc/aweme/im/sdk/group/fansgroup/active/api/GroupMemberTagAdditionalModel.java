package com.ss.android.ugc.aweme.im.sdk.group.fansgroup.active.api;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.tags.GroupMemberActiveTagModel;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.tags.GroupMemberClubTagModel;
import com.ss.android.ugc.aweme.im.sdk.group.fansgroup.tags.GroupMemberFansValueTagModel;
import java.util.List;

/* loaded from: classes29.dex */
public final class GroupMemberTagAdditionalModel extends BaseResponse {

    @SerializedName("active_info_list")
    public List<GroupMemberActiveTagModel> a;

    @SerializedName("live_fans_info_list")
    public List<GroupMemberClubTagModel> b;

    @SerializedName("live_fans_info_expire_interval")
    public Long c;

    @SerializedName("common_labels_list")
    public List<Object> d;

    @SerializedName("im_user_labels_list")
    public List<GroupMemberFansValueTagModel> e;

    public final List<GroupMemberActiveTagModel> LJJLIIIJLJLI() {
        return this.a;
    }

    public final List<GroupMemberFansValueTagModel> LJJLIIIJLLLLLLLZ() {
        return this.e;
    }

    public final List<GroupMemberClubTagModel> LJJLIIJ() {
        return this.b;
    }
}
