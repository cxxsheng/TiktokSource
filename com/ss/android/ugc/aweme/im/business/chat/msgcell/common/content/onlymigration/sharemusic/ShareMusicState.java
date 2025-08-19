package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharemusic;

import X.C05I4;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareMusicContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ShareMusicState extends C05I4 {
    public final ShareMusicContent content;
    public final Message msg;

    public final ShareMusicContent component1$im_chatroom_base_release() {
        return this.content;
    }

    public final Message component2$im_chatroom_base_release() {
        return this.msg;
    }

    public final ShareMusicState copy(ShareMusicContent shareMusicContent, Message message) {
        return new ShareMusicState(shareMusicContent, message);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShareMusicState)) {
            return false;
        }
        ShareMusicState shareMusicState = (ShareMusicState) obj;
        return Intrinsics.areEqual(this.content, shareMusicState.content) && Intrinsics.areEqual(this.msg, shareMusicState.msg);
    }

    public int hashCode() {
        ShareMusicContent shareMusicContent = this.content;
        int iHashCode = (shareMusicContent == null ? 0 : shareMusicContent.hashCode()) * 31;
        Message message = this.msg;
        return iHashCode + (message != null ? message.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShareMusicState(content=");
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

    public ShareMusicState() {
        this(null, null);
    }

    public ShareMusicState(ShareMusicContent shareMusicContent, Message message) {
        this.content = shareMusicContent;
        this.msg = message;
    }
}
