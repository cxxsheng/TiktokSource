package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.commandshare;

import X.C05I4;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.model.CommandShareContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class CommandShareState extends C05I4 {
    public final CommandShareContent content;
    public final Message msg;

    public final CommandShareContent component1$im_chatroom_base_release() {
        return this.content;
    }

    public final Message component2$im_chatroom_base_release() {
        return this.msg;
    }

    public final CommandShareState copy(CommandShareContent commandShareContent, Message message) {
        return new CommandShareState(commandShareContent, message);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CommandShareState)) {
            return false;
        }
        CommandShareState commandShareState = (CommandShareState) obj;
        return Intrinsics.areEqual(this.content, commandShareState.content) && Intrinsics.areEqual(this.msg, commandShareState.msg);
    }

    public int hashCode() {
        CommandShareContent commandShareContent = this.content;
        int iHashCode = (commandShareContent == null ? 0 : commandShareContent.hashCode()) * 31;
        Message message = this.msg;
        return iHashCode + (message != null ? message.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommandShareState(content=");
        sb.append(this.content);
        sb.append(", msg=");
        sb.append(this.msg);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final CommandShareContent getContent$im_chatroom_base_release() {
        return this.content;
    }

    public final Message getMsg$im_chatroom_base_release() {
        return this.msg;
    }

    public CommandShareState() {
        this(null, null);
    }

    public CommandShareState(CommandShareContent commandShareContent, Message message) {
        this.content = commandShareContent;
        this.msg = message;
    }
}
