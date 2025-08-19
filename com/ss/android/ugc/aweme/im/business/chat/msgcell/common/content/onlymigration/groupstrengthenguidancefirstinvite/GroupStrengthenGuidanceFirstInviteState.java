package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.groupstrengthenguidancefirstinvite;

import X.C05I4;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.model.GroupNoticeContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class GroupStrengthenGuidanceFirstInviteState extends C05I4 {
    public final GroupNoticeContent content;
    public final Message msg;

    public final GroupNoticeContent component1$im_chatroom_base_release() {
        return this.content;
    }

    public final Message component2$im_chatroom_base_release() {
        return this.msg;
    }

    public final GroupStrengthenGuidanceFirstInviteState copy(GroupNoticeContent groupNoticeContent, Message message) {
        return new GroupStrengthenGuidanceFirstInviteState(groupNoticeContent, message);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GroupStrengthenGuidanceFirstInviteState)) {
            return false;
        }
        GroupStrengthenGuidanceFirstInviteState groupStrengthenGuidanceFirstInviteState = (GroupStrengthenGuidanceFirstInviteState) obj;
        return Intrinsics.areEqual(this.content, groupStrengthenGuidanceFirstInviteState.content) && Intrinsics.areEqual(this.msg, groupStrengthenGuidanceFirstInviteState.msg);
    }

    public int hashCode() {
        GroupNoticeContent groupNoticeContent = this.content;
        int iHashCode = (groupNoticeContent == null ? 0 : groupNoticeContent.hashCode()) * 31;
        Message message = this.msg;
        return iHashCode + (message != null ? message.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GroupStrengthenGuidanceFirstInviteState(content=");
        sb.append(this.content);
        sb.append(", msg=");
        sb.append(this.msg);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final GroupNoticeContent getContent$im_chatroom_base_release() {
        return this.content;
    }

    public final Message getMsg$im_chatroom_base_release() {
        return this.msg;
    }

    public GroupStrengthenGuidanceFirstInviteState() {
        this(null, null);
    }

    public GroupStrengthenGuidanceFirstInviteState(GroupNoticeContent groupNoticeContent, Message message) {
        this.content = groupNoticeContent;
        this.msg = message;
    }
}
