package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharesticker;

import X.C05I4;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareStickerContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ShareStickerState extends C05I4 {
    public final ShareStickerContent content;
    public final Message msg;

    public final ShareStickerContent component1$im_chatroom_base_release() {
        return this.content;
    }

    public final Message component2$im_chatroom_base_release() {
        return this.msg;
    }

    public final ShareStickerState copy(ShareStickerContent shareStickerContent, Message message) {
        return new ShareStickerState(shareStickerContent, message);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShareStickerState)) {
            return false;
        }
        ShareStickerState shareStickerState = (ShareStickerState) obj;
        return Intrinsics.areEqual(this.content, shareStickerState.content) && Intrinsics.areEqual(this.msg, shareStickerState.msg);
    }

    public int hashCode() {
        ShareStickerContent shareStickerContent = this.content;
        int iHashCode = (shareStickerContent == null ? 0 : shareStickerContent.hashCode()) * 31;
        Message message = this.msg;
        return iHashCode + (message != null ? message.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShareStickerState(content=");
        sb.append(this.content);
        sb.append(", msg=");
        sb.append(this.msg);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ShareStickerContent getContent$im_chatroom_base_release() {
        return this.content;
    }

    public final Message getMsg$im_chatroom_base_release() {
        return this.msg;
    }

    public ShareStickerState() {
        this(null, null);
    }

    public ShareStickerState(ShareStickerContent shareStickerContent, Message message) {
        this.content = shareStickerContent;
        this.msg = message;
    }
}
