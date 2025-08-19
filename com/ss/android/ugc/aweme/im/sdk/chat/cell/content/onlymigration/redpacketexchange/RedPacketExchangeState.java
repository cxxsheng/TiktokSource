package com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.redpacketexchange;

import X.C05I4;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.model.RedPacketExchangeContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class RedPacketExchangeState extends C05I4 {
    public final RedPacketExchangeContent content;
    public final Message msg;

    public final RedPacketExchangeContent component1$aweme_fund_impl_release() {
        return this.content;
    }

    public final Message component2$aweme_fund_impl_release() {
        return this.msg;
    }

    public final RedPacketExchangeState copy(RedPacketExchangeContent redPacketExchangeContent, Message message) {
        return new RedPacketExchangeState(redPacketExchangeContent, message);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RedPacketExchangeState)) {
            return false;
        }
        RedPacketExchangeState redPacketExchangeState = (RedPacketExchangeState) obj;
        return Intrinsics.areEqual(this.content, redPacketExchangeState.content) && Intrinsics.areEqual(this.msg, redPacketExchangeState.msg);
    }

    public int hashCode() {
        RedPacketExchangeContent redPacketExchangeContent = this.content;
        int iHashCode = (redPacketExchangeContent == null ? 0 : redPacketExchangeContent.hashCode()) * 31;
        Message message = this.msg;
        return iHashCode + (message != null ? message.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RedPacketExchangeState(content=");
        sb.append(this.content);
        sb.append(", msg=");
        sb.append(this.msg);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final RedPacketExchangeContent getContent$aweme_fund_impl_release() {
        return this.content;
    }

    public final Message getMsg$aweme_fund_impl_release() {
        return this.msg;
    }

    public RedPacketExchangeState() {
        this(null, null);
    }

    public RedPacketExchangeState(RedPacketExchangeContent redPacketExchangeContent, Message message) {
        this.content = redPacketExchangeContent;
        this.msg = message;
    }
}
