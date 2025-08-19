package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.groupannouncement;

import X.C05I4;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.model.GroupAnnouncementContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class GroupAnnouncementState extends C05I4 {
    public final GroupAnnouncementContent content;
    public final Message msg;

    public final GroupAnnouncementContent component1$im_chatroom_base_release() {
        return this.content;
    }

    public final Message component2$im_chatroom_base_release() {
        return this.msg;
    }

    public final GroupAnnouncementState copy(GroupAnnouncementContent groupAnnouncementContent, Message message) {
        return new GroupAnnouncementState(groupAnnouncementContent, message);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GroupAnnouncementState)) {
            return false;
        }
        GroupAnnouncementState groupAnnouncementState = (GroupAnnouncementState) obj;
        return Intrinsics.areEqual(this.content, groupAnnouncementState.content) && Intrinsics.areEqual(this.msg, groupAnnouncementState.msg);
    }

    public int hashCode() {
        GroupAnnouncementContent groupAnnouncementContent = this.content;
        int iHashCode = (groupAnnouncementContent == null ? 0 : groupAnnouncementContent.hashCode()) * 31;
        Message message = this.msg;
        return iHashCode + (message != null ? message.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GroupAnnouncementState(content=");
        sb.append(this.content);
        sb.append(", msg=");
        sb.append(this.msg);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final GroupAnnouncementContent getContent$im_chatroom_base_release() {
        return this.content;
    }

    public final Message getMsg$im_chatroom_base_release() {
        return this.msg;
    }

    public GroupAnnouncementState() {
        this(null, null);
    }

    public GroupAnnouncementState(GroupAnnouncementContent groupAnnouncementContent, Message message) {
        this.content = groupAnnouncementContent;
        this.msg = message;
    }
}
