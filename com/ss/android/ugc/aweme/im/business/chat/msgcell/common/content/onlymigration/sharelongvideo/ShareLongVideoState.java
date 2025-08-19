package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharelongvideo;

import X.C05I4;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareLongVideoContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ShareLongVideoState extends C05I4 {
    public final ShareLongVideoContent content;
    public final Message msg;

    public final ShareLongVideoContent component1$im_chatroom_base_release() {
        return this.content;
    }

    public final Message component2$im_chatroom_base_release() {
        return this.msg;
    }

    public final ShareLongVideoState copy(ShareLongVideoContent shareLongVideoContent, Message message) {
        return new ShareLongVideoState(shareLongVideoContent, message);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShareLongVideoState)) {
            return false;
        }
        ShareLongVideoState shareLongVideoState = (ShareLongVideoState) obj;
        return Intrinsics.areEqual(this.content, shareLongVideoState.content) && Intrinsics.areEqual(this.msg, shareLongVideoState.msg);
    }

    public int hashCode() {
        ShareLongVideoContent shareLongVideoContent = this.content;
        int iHashCode = (shareLongVideoContent == null ? 0 : shareLongVideoContent.hashCode()) * 31;
        Message message = this.msg;
        return iHashCode + (message != null ? message.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShareLongVideoState(content=");
        sb.append(this.content);
        sb.append(", msg=");
        sb.append(this.msg);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ShareLongVideoContent getContent$im_chatroom_base_release() {
        return this.content;
    }

    public final Message getMsg$im_chatroom_base_release() {
        return this.msg;
    }

    public ShareLongVideoState() {
        this(null, null);
    }

    public ShareLongVideoState(ShareLongVideoContent shareLongVideoContent, Message message) {
        this.content = shareLongVideoContent;
        this.msg = message;
    }
}
