package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharewebactivitygood;

import X.C05I4;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareWebContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ShareWebActivityGoodState extends C05I4 {
    public final ShareWebContent content;
    public final Message msg;

    public final ShareWebContent component1$im_chatroom_base_release() {
        return this.content;
    }

    public final Message component2$im_chatroom_base_release() {
        return this.msg;
    }

    public final ShareWebActivityGoodState copy(ShareWebContent shareWebContent, Message message) {
        return new ShareWebActivityGoodState(shareWebContent, message);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShareWebActivityGoodState)) {
            return false;
        }
        ShareWebActivityGoodState shareWebActivityGoodState = (ShareWebActivityGoodState) obj;
        return Intrinsics.areEqual(this.content, shareWebActivityGoodState.content) && Intrinsics.areEqual(this.msg, shareWebActivityGoodState.msg);
    }

    public int hashCode() {
        ShareWebContent shareWebContent = this.content;
        int iHashCode = (shareWebContent == null ? 0 : shareWebContent.hashCode()) * 31;
        Message message = this.msg;
        return iHashCode + (message != null ? message.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShareWebActivityGoodState(content=");
        sb.append(this.content);
        sb.append(", msg=");
        sb.append(this.msg);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ShareWebContent getContent$im_chatroom_base_release() {
        return this.content;
    }

    public final Message getMsg$im_chatroom_base_release() {
        return this.msg;
    }

    public ShareWebActivityGoodState() {
        this(null, null);
    }

    public ShareWebActivityGoodState(ShareWebContent shareWebContent, Message message) {
        this.content = shareWebContent;
        this.msg = message;
    }
}
