package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharefanscoupon;

import X.C05I4;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareFansCouponContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ShareFansCouponState extends C05I4 {
    public final ShareFansCouponContent content;
    public final Message msg;

    public final ShareFansCouponContent component1$im_chatroom_base_release() {
        return this.content;
    }

    public final Message component2$im_chatroom_base_release() {
        return this.msg;
    }

    public final ShareFansCouponState copy(ShareFansCouponContent shareFansCouponContent, Message message) {
        return new ShareFansCouponState(shareFansCouponContent, message);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShareFansCouponState)) {
            return false;
        }
        ShareFansCouponState shareFansCouponState = (ShareFansCouponState) obj;
        return Intrinsics.areEqual(this.content, shareFansCouponState.content) && Intrinsics.areEqual(this.msg, shareFansCouponState.msg);
    }

    public int hashCode() {
        ShareFansCouponContent shareFansCouponContent = this.content;
        int iHashCode = (shareFansCouponContent == null ? 0 : shareFansCouponContent.hashCode()) * 31;
        Message message = this.msg;
        return iHashCode + (message != null ? message.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShareFansCouponState(content=");
        sb.append(this.content);
        sb.append(", msg=");
        sb.append(this.msg);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ShareFansCouponContent getContent$im_chatroom_base_release() {
        return this.content;
    }

    public final Message getMsg$im_chatroom_base_release() {
        return this.msg;
    }

    public ShareFansCouponState() {
        this(null, null);
    }

    public ShareFansCouponState(ShareFansCouponContent shareFansCouponContent, Message message) {
        this.content = shareFansCouponContent;
        this.msg = message;
    }
}
