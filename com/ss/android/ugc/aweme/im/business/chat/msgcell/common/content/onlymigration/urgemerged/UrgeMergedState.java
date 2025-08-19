package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.urgemerged;

import X.C05I4;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.urge.UrgeLeaveContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class UrgeMergedState extends C05I4 {
    public final UrgeLeaveContent content;
    public final Message msg;

    public final UrgeLeaveContent component1$im_chatroom_base_release() {
        return this.content;
    }

    public final Message component2$im_chatroom_base_release() {
        return this.msg;
    }

    public final UrgeMergedState copy(UrgeLeaveContent urgeLeaveContent, Message message) {
        return new UrgeMergedState(urgeLeaveContent, message);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UrgeMergedState)) {
            return false;
        }
        UrgeMergedState urgeMergedState = (UrgeMergedState) obj;
        return Intrinsics.areEqual(this.content, urgeMergedState.content) && Intrinsics.areEqual(this.msg, urgeMergedState.msg);
    }

    public int hashCode() {
        UrgeLeaveContent urgeLeaveContent = this.content;
        int iHashCode = (urgeLeaveContent == null ? 0 : urgeLeaveContent.hashCode()) * 31;
        Message message = this.msg;
        return iHashCode + (message != null ? message.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UrgeMergedState(content=");
        sb.append(this.content);
        sb.append(", msg=");
        sb.append(this.msg);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final UrgeLeaveContent getContent$im_chatroom_base_release() {
        return this.content;
    }

    public final Message getMsg$im_chatroom_base_release() {
        return this.msg;
    }

    public UrgeMergedState() {
        this(null, null);
    }

    public UrgeMergedState(UrgeLeaveContent urgeLeaveContent, Message message) {
        this.content = urgeLeaveContent;
        this.msg = message;
    }
}
