package com.ss.android.ugc.aweme.im.abtest;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import java.io.Serializable;

/* loaded from: classes31.dex */
public final class GroupChatConfig implements Serializable {

    @SerializedName("group_social_add_member_max_limit")
    public final int groupSocialAddMemberMaxLimit = 30;

    @SerializedName("group_name_count_limit")
    public final int groupNameCountLimit = 20;

    @SerializedName("group_des_count_limit")
    public final int groupDesCountLimit = 50;

    @SerializedName("group_announcement_count_limit")
    public final int groupAnnouncementCountLimit = LivePhotoEditExperiments.DEFAULT;

    @SerializedName("group_welcome_count_limit")
    public final int groupWelcomeCountLimit = 20;

    @SerializedName("group_member_alias_count_limit")
    public final int groupMemberAliasCountLimit = 12;

    public final int getGroupAnnouncementCountLimit() {
        return this.groupAnnouncementCountLimit;
    }

    public final int getGroupDesCountLimit() {
        return this.groupDesCountLimit;
    }

    public final int getGroupMemberAliasCountLimit() {
        return this.groupMemberAliasCountLimit;
    }

    public final int getGroupNameCountLimit() {
        return this.groupNameCountLimit;
    }

    public final int getGroupSocialAddMemberMaxLimit() {
        return this.groupSocialAddMemberMaxLimit;
    }

    public final int getGroupWelcomeCountLimit() {
        return this.groupWelcomeCountLimit;
    }
}
