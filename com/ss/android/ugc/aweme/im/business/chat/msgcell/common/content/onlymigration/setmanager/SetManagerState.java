package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.setmanager;

import X.C05I4;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.setmanager.SetManagerContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class SetManagerState extends C05I4 {
    public final SetManagerContent content;
    public final Message msg;

    public final SetManagerContent component1$im_chatroom_base_release() {
        return this.content;
    }

    public final Message component2$im_chatroom_base_release() {
        return this.msg;
    }

    public final SetManagerState copy(SetManagerContent setManagerContent, Message message) {
        return new SetManagerState(setManagerContent, message);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SetManagerState)) {
            return false;
        }
        SetManagerState setManagerState = (SetManagerState) obj;
        return Intrinsics.areEqual(this.content, setManagerState.content) && Intrinsics.areEqual(this.msg, setManagerState.msg);
    }

    public int hashCode() {
        SetManagerContent setManagerContent = this.content;
        int iHashCode = (setManagerContent == null ? 0 : setManagerContent.hashCode()) * 31;
        Message message = this.msg;
        return iHashCode + (message != null ? message.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SetManagerState(content=");
        sb.append(this.content);
        sb.append(", msg=");
        sb.append(this.msg);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final SetManagerContent getContent$im_chatroom_base_release() {
        return this.content;
    }

    public final Message getMsg$im_chatroom_base_release() {
        return this.msg;
    }

    public SetManagerState() {
        this(null, null);
    }

    public SetManagerState(SetManagerContent setManagerContent, Message message) {
        this.content = setManagerContent;
        this.msg = message;
    }
}
