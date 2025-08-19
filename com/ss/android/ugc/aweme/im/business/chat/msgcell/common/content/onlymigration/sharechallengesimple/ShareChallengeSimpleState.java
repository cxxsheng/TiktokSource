package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.onlymigration.sharechallengesimple;

import X.C05I4;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareChallengeContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class ShareChallengeSimpleState extends C05I4 {
    public final ShareChallengeContent content;
    public final Message msg;

    public final ShareChallengeContent component1$im_chatroom_base_release() {
        return this.content;
    }

    public final Message component2$im_chatroom_base_release() {
        return this.msg;
    }

    public final ShareChallengeSimpleState copy(ShareChallengeContent shareChallengeContent, Message message) {
        return new ShareChallengeSimpleState(shareChallengeContent, message);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShareChallengeSimpleState)) {
            return false;
        }
        ShareChallengeSimpleState shareChallengeSimpleState = (ShareChallengeSimpleState) obj;
        return Intrinsics.areEqual(this.content, shareChallengeSimpleState.content) && Intrinsics.areEqual(this.msg, shareChallengeSimpleState.msg);
    }

    public int hashCode() {
        ShareChallengeContent shareChallengeContent = this.content;
        int iHashCode = (shareChallengeContent == null ? 0 : shareChallengeContent.hashCode()) * 31;
        Message message = this.msg;
        return iHashCode + (message != null ? message.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShareChallengeSimpleState(content=");
        sb.append(this.content);
        sb.append(", msg=");
        sb.append(this.msg);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ShareChallengeContent getContent$im_chatroom_base_release() {
        return this.content;
    }

    public final Message getMsg$im_chatroom_base_release() {
        return this.msg;
    }

    public ShareChallengeSimpleState() {
        this(null, null);
    }

    public ShareChallengeSimpleState(ShareChallengeContent shareChallengeContent, Message message) {
        this.content = shareChallengeContent;
        this.msg = message;
    }
}
