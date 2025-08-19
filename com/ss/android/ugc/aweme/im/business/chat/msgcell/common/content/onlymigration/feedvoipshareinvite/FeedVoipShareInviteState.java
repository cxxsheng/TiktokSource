package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.feedvoipshareinvite;

import X.C05I4;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.live.model.FeedVoipShareContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class FeedVoipShareInviteState extends C05I4 {
    public final FeedVoipShareContent content;
    public final Message msg;

    public final FeedVoipShareInviteState copy(FeedVoipShareContent feedVoipShareContent, Message message) {
        return new FeedVoipShareInviteState(feedVoipShareContent, message);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FeedVoipShareInviteState)) {
            return false;
        }
        FeedVoipShareInviteState feedVoipShareInviteState = (FeedVoipShareInviteState) obj;
        return Intrinsics.areEqual(this.content, feedVoipShareInviteState.content) && Intrinsics.areEqual(this.msg, feedVoipShareInviteState.msg);
    }

    public int hashCode() {
        FeedVoipShareContent feedVoipShareContent = this.content;
        int iHashCode = (feedVoipShareContent == null ? 0 : feedVoipShareContent.hashCode()) * 31;
        Message message = this.msg;
        return iHashCode + (message != null ? message.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedVoipShareInviteState(content=");
        sb.append(this.content);
        sb.append(", msg=");
        sb.append(this.msg);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final FeedVoipShareContent getContent() {
        return this.content;
    }

    public final Message getMsg() {
        return this.msg;
    }

    public FeedVoipShareInviteState() {
        this(null, null);
    }

    public FeedVoipShareInviteState(FeedVoipShareContent feedVoipShareContent, Message message) {
        this.content = feedVoipShareContent;
        this.msg = message;
    }
}
