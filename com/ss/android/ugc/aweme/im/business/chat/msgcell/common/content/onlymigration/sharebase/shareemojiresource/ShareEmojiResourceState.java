package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.shareemojiresource;

import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.ShareBaseCellState;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareEmojiResourceContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ShareEmojiResourceState extends ShareBaseCellState {
    public final ShareEmojiResourceContent content;
    public final Message msg;

    public final ShareEmojiResourceState copy(Message message, ShareEmojiResourceContent shareEmojiResourceContent) {
        return new ShareEmojiResourceState(message, shareEmojiResourceContent);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShareEmojiResourceState)) {
            return false;
        }
        ShareEmojiResourceState shareEmojiResourceState = (ShareEmojiResourceState) obj;
        return Intrinsics.areEqual(this.msg, shareEmojiResourceState.msg) && Intrinsics.areEqual(this.content, shareEmojiResourceState.content);
    }

    public int hashCode() {
        Message message = this.msg;
        int iHashCode = (message == null ? 0 : message.hashCode()) * 31;
        ShareEmojiResourceContent shareEmojiResourceContent = this.content;
        return iHashCode + (shareEmojiResourceContent != null ? shareEmojiResourceContent.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShareEmojiResourceState(msg=");
        sb.append(this.msg);
        sb.append(", content=");
        sb.append(this.content);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ShareEmojiResourceContent getContent() {
        return this.content;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharebase.ShareBaseCellState
    public Message getMsg() {
        return this.msg;
    }

    public ShareEmojiResourceState() {
        this(null, null);
    }

    public ShareEmojiResourceState(Message message, ShareEmojiResourceContent shareEmojiResourceContent) {
        super(message);
        this.msg = message;
        this.content = shareEmojiResourceContent;
    }
}
