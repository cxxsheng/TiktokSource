package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharepicture;

import X.C05I4;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SharePictureContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class SharePictureState extends C05I4 {
    public final SharePictureContent content;
    public final Message msg;

    public final SharePictureContent component1$im_chatroom_base_release() {
        return this.content;
    }

    public final Message component2$im_chatroom_base_release() {
        return this.msg;
    }

    public final SharePictureState copy(SharePictureContent sharePictureContent, Message message) {
        return new SharePictureState(sharePictureContent, message);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SharePictureState)) {
            return false;
        }
        SharePictureState sharePictureState = (SharePictureState) obj;
        return Intrinsics.areEqual(this.content, sharePictureState.content) && Intrinsics.areEqual(this.msg, sharePictureState.msg);
    }

    public int hashCode() {
        SharePictureContent sharePictureContent = this.content;
        int iHashCode = (sharePictureContent == null ? 0 : sharePictureContent.hashCode()) * 31;
        Message message = this.msg;
        return iHashCode + (message != null ? message.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SharePictureState(content=");
        sb.append(this.content);
        sb.append(", msg=");
        sb.append(this.msg);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final SharePictureContent getContent$im_chatroom_base_release() {
        return this.content;
    }

    public final Message getMsg$im_chatroom_base_release() {
        return this.msg;
    }

    public SharePictureState() {
        this(null, null);
    }

    public SharePictureState(SharePictureContent sharePictureContent, Message message) {
        this.content = sharePictureContent;
        this.msg = message;
    }
}
