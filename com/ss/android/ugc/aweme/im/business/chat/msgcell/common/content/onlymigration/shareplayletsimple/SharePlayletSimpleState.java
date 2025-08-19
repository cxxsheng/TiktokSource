package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.shareplayletsimple;

import X.C05I4;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SharePlayletContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class SharePlayletSimpleState extends C05I4 {
    public final SharePlayletContent content;
    public final Message msg;

    public final SharePlayletContent component1$im_chatroom_base_release() {
        return this.content;
    }

    public final Message component2$im_chatroom_base_release() {
        return this.msg;
    }

    public final SharePlayletSimpleState copy(SharePlayletContent sharePlayletContent, Message message) {
        return new SharePlayletSimpleState(sharePlayletContent, message);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SharePlayletSimpleState)) {
            return false;
        }
        SharePlayletSimpleState sharePlayletSimpleState = (SharePlayletSimpleState) obj;
        return Intrinsics.areEqual(this.content, sharePlayletSimpleState.content) && Intrinsics.areEqual(this.msg, sharePlayletSimpleState.msg);
    }

    public int hashCode() {
        SharePlayletContent sharePlayletContent = this.content;
        int iHashCode = (sharePlayletContent == null ? 0 : sharePlayletContent.hashCode()) * 31;
        Message message = this.msg;
        return iHashCode + (message != null ? message.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SharePlayletSimpleState(content=");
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

    public SharePlayletSimpleState() {
        this(null, null);
    }

    public SharePlayletSimpleState(SharePlayletContent sharePlayletContent, Message message) {
        this.content = sharePlayletContent;
        this.msg = message;
    }
}
