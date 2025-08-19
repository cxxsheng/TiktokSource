package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharemerge;

import X.C05I4;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareMergeContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ShareMergeState extends C05I4 {
    public final ShareMergeContent content;
    public final Message msg;

    public final ShareMergeContent component1$im_chatroom_base_release() {
        return this.content;
    }

    public final Message component2$im_chatroom_base_release() {
        return this.msg;
    }

    public final ShareMergeState copy(ShareMergeContent shareMergeContent, Message message) {
        return new ShareMergeState(shareMergeContent, message);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShareMergeState)) {
            return false;
        }
        ShareMergeState shareMergeState = (ShareMergeState) obj;
        return Intrinsics.areEqual(this.content, shareMergeState.content) && Intrinsics.areEqual(this.msg, shareMergeState.msg);
    }

    public int hashCode() {
        ShareMergeContent shareMergeContent = this.content;
        int iHashCode = (shareMergeContent == null ? 0 : shareMergeContent.hashCode()) * 31;
        Message message = this.msg;
        return iHashCode + (message != null ? message.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShareMergeState(content=");
        sb.append(this.content);
        sb.append(", msg=");
        sb.append(this.msg);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ShareMergeContent getContent$im_chatroom_base_release() {
        return this.content;
    }

    public final Message getMsg$im_chatroom_base_release() {
        return this.msg;
    }

    public ShareMergeState() {
        this(null, null);
    }

    public ShareMergeState(ShareMergeContent shareMergeContent, Message message) {
        this.content = shareMergeContent;
        this.msg = message;
    }
}
