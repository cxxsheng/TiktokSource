package com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.feedliveshareinvite;

import X.C05I4;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.model.FeedLiveShareContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class FeedLiveShareInviteState extends C05I4 {
    public final FeedLiveShareContent content;
    public final Message msg;

    public final FeedLiveShareContent component1$im_douyin_only_impl_release() {
        return this.content;
    }

    public final Message component2$im_douyin_only_impl_release() {
        return this.msg;
    }

    public final FeedLiveShareInviteState copy(FeedLiveShareContent feedLiveShareContent, Message message) {
        return new FeedLiveShareInviteState(feedLiveShareContent, message);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FeedLiveShareInviteState)) {
            return false;
        }
        FeedLiveShareInviteState feedLiveShareInviteState = (FeedLiveShareInviteState) obj;
        return Intrinsics.areEqual(this.content, feedLiveShareInviteState.content) && Intrinsics.areEqual(this.msg, feedLiveShareInviteState.msg);
    }

    public int hashCode() {
        FeedLiveShareContent feedLiveShareContent = this.content;
        int iHashCode = (feedLiveShareContent == null ? 0 : feedLiveShareContent.hashCode()) * 31;
        Message message = this.msg;
        return iHashCode + (message != null ? message.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedLiveShareInviteState(content=");
        sb.append(this.content);
        sb.append(", msg=");
        sb.append(this.msg);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final FeedLiveShareContent getContent$im_douyin_only_impl_release() {
        return this.content;
    }

    public final Message getMsg$im_douyin_only_impl_release() {
        return this.msg;
    }

    public FeedLiveShareInviteState() {
        this(null, null);
    }

    public FeedLiveShareInviteState(FeedLiveShareContent feedLiveShareContent, Message message) {
        this.content = feedLiveShareContent;
        this.msg = message;
    }
}
