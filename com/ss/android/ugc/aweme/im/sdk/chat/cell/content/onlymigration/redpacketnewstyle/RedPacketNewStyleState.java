package com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.redpacketnewstyle;

import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.baseredpacketnewstyle.BaseRedPacketNewStyleState;
import com.ss.android.ugc.aweme.im.sdk.chat.model.RedPacketContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class RedPacketNewStyleState extends BaseRedPacketNewStyleState {
    public final RedPacketContent content;
    public final Message msg;

    public final RedPacketNewStyleState copy(RedPacketContent redPacketContent, Message message) {
        return new RedPacketNewStyleState(redPacketContent, message);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RedPacketNewStyleState)) {
            return false;
        }
        RedPacketNewStyleState redPacketNewStyleState = (RedPacketNewStyleState) obj;
        return Intrinsics.areEqual(this.content, redPacketNewStyleState.content) && Intrinsics.areEqual(this.msg, redPacketNewStyleState.msg);
    }

    public int hashCode() {
        RedPacketContent redPacketContent = this.content;
        int iHashCode = (redPacketContent == null ? 0 : redPacketContent.hashCode()) * 31;
        Message message = this.msg;
        return iHashCode + (message != null ? message.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RedPacketNewStyleState(content=");
        sb.append(this.content);
        sb.append(", msg=");
        sb.append(this.msg);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.baseredpacketnewstyle.BaseRedPacketNewStyleState
    public RedPacketContent getContent() {
        return this.content;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.baseredpacketnewstyle.BaseRedPacketNewStyleState
    public Message getMsg() {
        return this.msg;
    }

    public RedPacketNewStyleState() {
        this(null, null);
    }

    public RedPacketNewStyleState(RedPacketContent redPacketContent, Message message) {
        super(redPacketContent, message);
        this.content = redPacketContent;
        this.msg = message;
    }
}
