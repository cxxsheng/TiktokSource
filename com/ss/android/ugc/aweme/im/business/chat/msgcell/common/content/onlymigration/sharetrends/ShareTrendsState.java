package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharetrends;

import X.C05I4;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareTrendsContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ShareTrendsState extends C05I4 {
    public final ShareTrendsContent content;
    public final Message msg;

    public final ShareTrendsContent component1$im_chatroom_base_release() {
        return this.content;
    }

    public final Message component2$im_chatroom_base_release() {
        return this.msg;
    }

    public final ShareTrendsState copy(ShareTrendsContent shareTrendsContent, Message message) {
        return new ShareTrendsState(shareTrendsContent, message);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShareTrendsState)) {
            return false;
        }
        ShareTrendsState shareTrendsState = (ShareTrendsState) obj;
        return Intrinsics.areEqual(this.content, shareTrendsState.content) && Intrinsics.areEqual(this.msg, shareTrendsState.msg);
    }

    public int hashCode() {
        ShareTrendsContent shareTrendsContent = this.content;
        int iHashCode = (shareTrendsContent == null ? 0 : shareTrendsContent.hashCode()) * 31;
        Message message = this.msg;
        return iHashCode + (message != null ? message.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShareTrendsState(content=");
        sb.append(this.content);
        sb.append(", msg=");
        sb.append(this.msg);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ShareTrendsContent getContent$im_chatroom_base_release() {
        return this.content;
    }

    public final Message getMsg$im_chatroom_base_release() {
        return this.msg;
    }

    public ShareTrendsState() {
        this(null, null);
    }

    public ShareTrendsState(ShareTrendsContent shareTrendsContent, Message message) {
        this.content = shareTrendsContent;
        this.msg = message;
    }
}
