package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.shareplaylet;

import X.C05I4;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SharePlayletContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class SharePlayletState extends C05I4 {
    public final SharePlayletContent content;
    public final Message msg;

    public final SharePlayletContent component1$im_chatroom_base_release() {
        return this.content;
    }

    public final Message component2$im_chatroom_base_release() {
        return this.msg;
    }

    public final SharePlayletState copy(SharePlayletContent sharePlayletContent, Message message) {
        return new SharePlayletState(sharePlayletContent, message);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SharePlayletState)) {
            return false;
        }
        SharePlayletState sharePlayletState = (SharePlayletState) obj;
        return Intrinsics.areEqual(this.content, sharePlayletState.content) && Intrinsics.areEqual(this.msg, sharePlayletState.msg);
    }

    public int hashCode() {
        SharePlayletContent sharePlayletContent = this.content;
        int iHashCode = (sharePlayletContent == null ? 0 : sharePlayletContent.hashCode()) * 31;
        Message message = this.msg;
        return iHashCode + (message != null ? message.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SharePlayletState(content=");
        sb.append(this.content);
        sb.append(", msg=");
        sb.append(this.msg);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final SharePlayletContent getContent$im_chatroom_base_release() {
        return this.content;
    }

    public final Message getMsg$im_chatroom_base_release() {
        return this.msg;
    }

    public SharePlayletState() {
        this(null, null);
    }

    public SharePlayletState(SharePlayletContent sharePlayletContent, Message message) {
        this.content = sharePlayletContent;
        this.msg = message;
    }
}
