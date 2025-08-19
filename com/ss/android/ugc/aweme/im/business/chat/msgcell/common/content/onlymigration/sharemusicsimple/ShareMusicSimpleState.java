package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharemusicsimple;

import X.C05I4;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareMusicContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ShareMusicSimpleState extends C05I4 {
    public final ShareMusicContent content;
    public final Message msg;

    public final ShareMusicContent component1$im_chatroom_base_release() {
        return this.content;
    }

    public final Message component2$im_chatroom_base_release() {
        return this.msg;
    }

    public final ShareMusicSimpleState copy(ShareMusicContent shareMusicContent, Message message) {
        return new ShareMusicSimpleState(shareMusicContent, message);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShareMusicSimpleState)) {
            return false;
        }
        ShareMusicSimpleState shareMusicSimpleState = (ShareMusicSimpleState) obj;
        return Intrinsics.areEqual(this.content, shareMusicSimpleState.content) && Intrinsics.areEqual(this.msg, shareMusicSimpleState.msg);
    }

    public int hashCode() {
        ShareMusicContent shareMusicContent = this.content;
        int iHashCode = (shareMusicContent == null ? 0 : shareMusicContent.hashCode()) * 31;
        Message message = this.msg;
        return iHashCode + (message != null ? message.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShareMusicSimpleState(content=");
        sb.append(this.content);
        sb.append(", msg=");
        sb.append(this.msg);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ShareMusicContent getContent$im_chatroom_base_release() {
        return this.content;
    }

    public final Message getMsg$im_chatroom_base_release() {
        return this.msg;
    }

    public ShareMusicSimpleState() {
        this(null, null);
    }

    public ShareMusicSimpleState(ShareMusicContent shareMusicContent, Message message) {
        this.content = shareMusicContent;
        this.msg = message;
    }
}
