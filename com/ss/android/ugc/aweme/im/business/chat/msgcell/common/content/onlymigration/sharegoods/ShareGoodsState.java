package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharegoods;

import X.C05I4;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareGoodContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ShareGoodsState extends C05I4 {
    public final ShareGoodContent content;
    public final Message msg;

    public final ShareGoodContent component1$im_chatroom_base_release() {
        return this.content;
    }

    public final Message component2$im_chatroom_base_release() {
        return this.msg;
    }

    public final ShareGoodsState copy(ShareGoodContent shareGoodContent, Message message) {
        return new ShareGoodsState(shareGoodContent, message);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShareGoodsState)) {
            return false;
        }
        ShareGoodsState shareGoodsState = (ShareGoodsState) obj;
        return Intrinsics.areEqual(this.content, shareGoodsState.content) && Intrinsics.areEqual(this.msg, shareGoodsState.msg);
    }

    public int hashCode() {
        ShareGoodContent shareGoodContent = this.content;
        int iHashCode = (shareGoodContent == null ? 0 : shareGoodContent.hashCode()) * 31;
        Message message = this.msg;
        return iHashCode + (message != null ? message.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShareGoodsState(content=");
        sb.append(this.content);
        sb.append(", msg=");
        sb.append(this.msg);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ShareGoodContent getContent$im_chatroom_base_release() {
        return this.content;
    }

    public final Message getMsg$im_chatroom_base_release() {
        return this.msg;
    }

    public ShareGoodsState() {
        this(null, null);
    }

    public ShareGoodsState(ShareGoodContent shareGoodContent, Message message) {
        this.content = shareGoodContent;
        this.msg = message;
    }
}
