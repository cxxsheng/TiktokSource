package com.ss.ugc.aweme;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class GroupInfo extends ImSocialBaseData {

    @SerializedName("conversation_id")
    public String conversationId;

    @SerializedName("group_avatar")
    public String groupAvatar;

    @SerializedName("group_member_count")
    public int groupMemberCount;

    @SerializedName("group_name")
    public String groupName;

    public final GroupInfo copy(String str, String str2, String str3, int i) {
        return new GroupInfo(str, str2, str3, i);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GroupInfo)) {
            return false;
        }
        GroupInfo groupInfo = (GroupInfo) obj;
        return Intrinsics.areEqual(this.conversationId, groupInfo.conversationId) && Intrinsics.areEqual(this.groupAvatar, groupInfo.groupAvatar) && Intrinsics.areEqual(this.groupName, groupInfo.groupName) && this.groupMemberCount == groupInfo.groupMemberCount;
    }

    public int hashCode() {
        String str = this.conversationId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.groupAvatar;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.groupName;
        return ((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.groupMemberCount;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GroupInfo(conversationId=");
        sb.append(this.conversationId);
        sb.append(", groupAvatar=");
        sb.append(this.groupAvatar);
        sb.append(", groupName=");
        sb.append(this.groupName);
        sb.append(", groupMemberCount=");
        sb.append(this.groupMemberCount);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getConversationId() {
        return this.conversationId;
    }

    public final String getGroupAvatar() {
        return this.groupAvatar;
    }

    public final int getGroupMemberCount() {
        return this.groupMemberCount;
    }

    public final String getGroupName() {
        return this.groupName;
    }

    public GroupInfo() {
        this(null, null, null, 0);
    }

    public final void setConversationId(String str) {
        this.conversationId = str;
    }

    public final void setGroupAvatar(String str) {
        this.groupAvatar = str;
    }

    public final void setGroupMemberCount(int i) {
        this.groupMemberCount = i;
    }

    public final void setGroupName(String str) {
        this.groupName = str;
    }

    public GroupInfo(String str, String str2, String str3, int i) {
        this.conversationId = str;
        this.groupAvatar = str2;
        this.groupName = str3;
        this.groupMemberCount = i;
    }
}
