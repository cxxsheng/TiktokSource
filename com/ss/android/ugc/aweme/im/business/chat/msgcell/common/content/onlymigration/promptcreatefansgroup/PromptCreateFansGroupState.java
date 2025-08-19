package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.promptcreatefansgroup;

import X.C05I4;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.sayhello.PromptCreateFansGroupContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class PromptCreateFansGroupState extends C05I4 {
    public final PromptCreateFansGroupContent content;
    public final Message msg;

    public final PromptCreateFansGroupContent component1$im_chatroom_base_release() {
        return this.content;
    }

    public final Message component2$im_chatroom_base_release() {
        return this.msg;
    }

    public final PromptCreateFansGroupState copy(PromptCreateFansGroupContent promptCreateFansGroupContent, Message message) {
        return new PromptCreateFansGroupState(promptCreateFansGroupContent, message);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PromptCreateFansGroupState)) {
            return false;
        }
        PromptCreateFansGroupState promptCreateFansGroupState = (PromptCreateFansGroupState) obj;
        return Intrinsics.areEqual(this.content, promptCreateFansGroupState.content) && Intrinsics.areEqual(this.msg, promptCreateFansGroupState.msg);
    }

    public int hashCode() {
        PromptCreateFansGroupContent promptCreateFansGroupContent = this.content;
        int iHashCode = (promptCreateFansGroupContent == null ? 0 : promptCreateFansGroupContent.hashCode()) * 31;
        Message message = this.msg;
        return iHashCode + (message != null ? message.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PromptCreateFansGroupState(content=");
        sb.append(this.content);
        sb.append(", msg=");
        sb.append(this.msg);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final PromptCreateFansGroupContent getContent$im_chatroom_base_release() {
        return this.content;
    }

    public final Message getMsg$im_chatroom_base_release() {
        return this.msg;
    }

    public PromptCreateFansGroupState() {
        this(null, null);
    }

    public PromptCreateFansGroupState(PromptCreateFansGroupContent promptCreateFansGroupContent, Message message) {
        this.content = promptCreateFansGroupContent;
        this.msg = message;
    }
}
