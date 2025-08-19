package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.groupchains;

import X.C05I4;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class GroupBGCellState extends C05I4 {
    public final Message msg;
    public final boolean supportCreatorMsgHighLight;

    public final GroupBGCellState copy(Message message, boolean z) {
        return new GroupBGCellState(message, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GroupBGCellState)) {
            return false;
        }
        GroupBGCellState groupBGCellState = (GroupBGCellState) obj;
        return Intrinsics.areEqual(this.msg, groupBGCellState.msg) && this.supportCreatorMsgHighLight == groupBGCellState.supportCreatorMsgHighLight;
    }

    public int hashCode() {
        Message message = this.msg;
        return ((message == null ? 0 : message.hashCode()) * 31) + (this.supportCreatorMsgHighLight ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GroupBGCellState(msg=");
        sb.append(this.msg);
        sb.append(", supportCreatorMsgHighLight=");
        sb.append(this.supportCreatorMsgHighLight);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Message getMsg() {
        return this.msg;
    }

    public final boolean getSupportCreatorMsgHighLight() {
        return this.supportCreatorMsgHighLight;
    }

    public GroupBGCellState() {
        this(null, false);
    }

    public GroupBGCellState(Message message, boolean z) {
        this.msg = message;
        this.supportCreatorMsgHighLight = z;
    }
}
