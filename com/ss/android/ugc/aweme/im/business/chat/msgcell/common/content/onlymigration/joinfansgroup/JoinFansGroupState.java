package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.joinfansgroup;

import X.C05I4;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.group.model.JoinFansGroupContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class JoinFansGroupState extends C05I4 {
    public final JoinFansGroupContent content;
    public final Message msg;

    public final JoinFansGroupContent component1$im_chatroom_base_release() {
        return this.content;
    }

    public final Message component2$im_chatroom_base_release() {
        return this.msg;
    }

    public final JoinFansGroupState copy(JoinFansGroupContent joinFansGroupContent, Message message) {
        return new JoinFansGroupState(joinFansGroupContent, message);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof JoinFansGroupState)) {
            return false;
        }
        JoinFansGroupState joinFansGroupState = (JoinFansGroupState) obj;
        return Intrinsics.areEqual(this.content, joinFansGroupState.content) && Intrinsics.areEqual(this.msg, joinFansGroupState.msg);
    }

    public int hashCode() {
        JoinFansGroupContent joinFansGroupContent = this.content;
        int iHashCode = (joinFansGroupContent == null ? 0 : joinFansGroupContent.hashCode()) * 31;
        Message message = this.msg;
        return iHashCode + (message != null ? message.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("JoinFansGroupState(content=");
        sb.append(this.content);
        sb.append(", msg=");
        sb.append(this.msg);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final JoinFansGroupContent getContent$im_chatroom_base_release() {
        return this.content;
    }

    public final Message getMsg$im_chatroom_base_release() {
        return this.msg;
    }

    public JoinFansGroupState() {
        this(null, null);
    }

    public JoinFansGroupState(JoinFansGroupContent joinFansGroupContent, Message message) {
        this.content = joinFansGroupContent;
        this.msg = message;
    }
}
