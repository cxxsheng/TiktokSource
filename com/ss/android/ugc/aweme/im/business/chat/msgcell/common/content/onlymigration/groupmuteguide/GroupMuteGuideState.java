package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.groupmuteguide;

import X.C05I4;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.group.model.GroupMuteGuideContent;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatRoomStateServiceLogic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class GroupMuteGuideState extends C05I4 {
    public final GroupMuteGuideContent content;
    public final Message message;
    public final ChatRoomStateServiceLogic roomStateServiceLogic;

    public final GroupMuteGuideState copy(GroupMuteGuideContent groupMuteGuideContent, Message message, ChatRoomStateServiceLogic chatRoomStateServiceLogic) {
        return new GroupMuteGuideState(groupMuteGuideContent, message, chatRoomStateServiceLogic);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GroupMuteGuideState)) {
            return false;
        }
        GroupMuteGuideState groupMuteGuideState = (GroupMuteGuideState) obj;
        return Intrinsics.areEqual(this.content, groupMuteGuideState.content) && Intrinsics.areEqual(this.message, groupMuteGuideState.message) && Intrinsics.areEqual(this.roomStateServiceLogic, groupMuteGuideState.roomStateServiceLogic);
    }

    public int hashCode() {
        GroupMuteGuideContent groupMuteGuideContent = this.content;
        int iHashCode = (groupMuteGuideContent == null ? 0 : groupMuteGuideContent.hashCode()) * 31;
        Message message = this.message;
        int iHashCode2 = (iHashCode + (message == null ? 0 : message.hashCode())) * 31;
        ChatRoomStateServiceLogic chatRoomStateServiceLogic = this.roomStateServiceLogic;
        return iHashCode2 + (chatRoomStateServiceLogic != null ? chatRoomStateServiceLogic.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GroupMuteGuideState(content=");
        sb.append(this.content);
        sb.append(", message=");
        sb.append(this.message);
        sb.append(", roomStateServiceLogic=");
        sb.append(this.roomStateServiceLogic);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final GroupMuteGuideContent getContent() {
        return this.content;
    }

    public final Message getMessage() {
        return this.message;
    }

    public final ChatRoomStateServiceLogic getRoomStateServiceLogic() {
        return this.roomStateServiceLogic;
    }

    public GroupMuteGuideState() {
        this(null, null, null);
    }

    public GroupMuteGuideState(GroupMuteGuideContent groupMuteGuideContent, Message message, ChatRoomStateServiceLogic chatRoomStateServiceLogic) {
        this.content = groupMuteGuideContent;
        this.message = message;
        this.roomStateServiceLogic = chatRoomStateServiceLogic;
    }
}
