package com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.newshoottogether;

import X.C05I4;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.model.NewShootTogetherContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class NewShootTogetherState extends C05I4 {
    public final NewShootTogetherContent content;
    public final Message msg;

    public final NewShootTogetherContent component1$im_douyin_only_impl_release() {
        return this.content;
    }

    public final Message component2$im_douyin_only_impl_release() {
        return this.msg;
    }

    public final NewShootTogetherState copy(NewShootTogetherContent newShootTogetherContent, Message message) {
        return new NewShootTogetherState(newShootTogetherContent, message);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof NewShootTogetherState)) {
            return false;
        }
        NewShootTogetherState newShootTogetherState = (NewShootTogetherState) obj;
        return Intrinsics.areEqual(this.content, newShootTogetherState.content) && Intrinsics.areEqual(this.msg, newShootTogetherState.msg);
    }

    public int hashCode() {
        NewShootTogetherContent newShootTogetherContent = this.content;
        int iHashCode = (newShootTogetherContent == null ? 0 : newShootTogetherContent.hashCode()) * 31;
        Message message = this.msg;
        return iHashCode + (message != null ? message.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NewShootTogetherState(content=");
        sb.append(this.content);
        sb.append(", msg=");
        sb.append(this.msg);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final NewShootTogetherContent getContent$im_douyin_only_impl_release() {
        return this.content;
    }

    public final Message getMsg$im_douyin_only_impl_release() {
        return this.msg;
    }

    public NewShootTogetherState() {
        this(null, null);
    }

    public NewShootTogetherState(NewShootTogetherContent newShootTogetherContent, Message message) {
        this.content = newShootTogetherContent;
        this.msg = message;
    }
}
