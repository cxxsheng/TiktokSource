package com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.shareredpacket;

import X.C05I4;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.model.RedPacketContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class ShareRedPacketState extends C05I4 {
    public final RedPacketContent content;
    public final Message msg;

    public final RedPacketContent component1$aweme_fund_impl_release() {
        return this.content;
    }

    public final Message component2$aweme_fund_impl_release() {
        return this.msg;
    }

    public final ShareRedPacketState copy(RedPacketContent redPacketContent, Message message) {
        return new ShareRedPacketState(redPacketContent, message);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShareRedPacketState)) {
            return false;
        }
        ShareRedPacketState shareRedPacketState = (ShareRedPacketState) obj;
        return Intrinsics.areEqual(this.content, shareRedPacketState.content) && Intrinsics.areEqual(this.msg, shareRedPacketState.msg);
    }

    public int hashCode() {
        RedPacketContent redPacketContent = this.content;
        int iHashCode = (redPacketContent == null ? 0 : redPacketContent.hashCode()) * 31;
        Message message = this.msg;
        return iHashCode + (message != null ? message.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShareRedPacketState(content=");
        sb.append(this.content);
        sb.append(", msg=");
        sb.append(this.msg);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final RedPacketContent getContent$aweme_fund_impl_release() {
        return this.content;
    }

    public final Message getMsg$aweme_fund_impl_release() {
        return this.msg;
    }

    public ShareRedPacketState() {
        this(null, null);
    }

    public ShareRedPacketState(RedPacketContent redPacketContent, Message message) {
        this.content = redPacketContent;
        this.msg = message;
    }
}
