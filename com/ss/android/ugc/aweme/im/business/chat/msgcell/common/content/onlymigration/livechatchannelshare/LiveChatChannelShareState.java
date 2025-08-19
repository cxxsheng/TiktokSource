package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.livechatchannelshare;

import X.C05I4;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.model.LiveChannelShareContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class LiveChatChannelShareState extends C05I4 {
    public final LiveChannelShareContent content;
    public final Message msg;

    public final LiveChannelShareContent component1$im_chatroom_base_release() {
        return this.content;
    }

    public final Message component2$im_chatroom_base_release() {
        return this.msg;
    }

    public final LiveChatChannelShareState copy(LiveChannelShareContent liveChannelShareContent, Message message) {
        return new LiveChatChannelShareState(liveChannelShareContent, message);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LiveChatChannelShareState)) {
            return false;
        }
        LiveChatChannelShareState liveChatChannelShareState = (LiveChatChannelShareState) obj;
        return Intrinsics.areEqual(this.content, liveChatChannelShareState.content) && Intrinsics.areEqual(this.msg, liveChatChannelShareState.msg);
    }

    public int hashCode() {
        LiveChannelShareContent liveChannelShareContent = this.content;
        int iHashCode = (liveChannelShareContent == null ? 0 : liveChannelShareContent.hashCode()) * 31;
        Message message = this.msg;
        return iHashCode + (message != null ? message.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveChatChannelShareState(content=");
        sb.append(this.content);
        sb.append(", msg=");
        sb.append(this.msg);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final LiveChannelShareContent getContent$im_chatroom_base_release() {
        return this.content;
    }

    public final Message getMsg$im_chatroom_base_release() {
        return this.msg;
    }

    public LiveChatChannelShareState() {
        this(null, null);
    }

    public LiveChatChannelShareState(LiveChannelShareContent liveChannelShareContent, Message message) {
        this.content = liveChannelShareContent;
        this.msg = message;
    }
}
