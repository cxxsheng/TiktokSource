package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.chatwallpapercard;

import X.C05I4;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ChatWallpaperCardContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ChatWallpaperCardState extends C05I4 {
    public final ChatWallpaperCardContent content;
    public final Message msg;

    public final ChatWallpaperCardContent component1$im_chatroom_base_release() {
        return this.content;
    }

    public final Message component2$im_chatroom_base_release() {
        return this.msg;
    }

    public final ChatWallpaperCardState copy(ChatWallpaperCardContent chatWallpaperCardContent, Message message) {
        return new ChatWallpaperCardState(chatWallpaperCardContent, message);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ChatWallpaperCardState)) {
            return false;
        }
        ChatWallpaperCardState chatWallpaperCardState = (ChatWallpaperCardState) obj;
        return Intrinsics.areEqual(this.content, chatWallpaperCardState.content) && Intrinsics.areEqual(this.msg, chatWallpaperCardState.msg);
    }

    public int hashCode() {
        ChatWallpaperCardContent chatWallpaperCardContent = this.content;
        int iHashCode = (chatWallpaperCardContent == null ? 0 : chatWallpaperCardContent.hashCode()) * 31;
        Message message = this.msg;
        return iHashCode + (message != null ? message.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChatWallpaperCardState(content=");
        sb.append(this.content);
        sb.append(", msg=");
        sb.append(this.msg);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ChatWallpaperCardContent getContent$im_chatroom_base_release() {
        return this.content;
    }

    public final Message getMsg$im_chatroom_base_release() {
        return this.msg;
    }

    public ChatWallpaperCardState() {
        this(null, null);
    }

    public ChatWallpaperCardState(ChatWallpaperCardContent chatWallpaperCardContent, Message message) {
        this.content = chatWallpaperCardContent;
        this.msg = message;
    }
}
