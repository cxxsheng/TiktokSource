package com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.redpacketnewstylespring;

import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.baseredpacketnewstyle.BaseRedPacketNewStyleState;
import com.ss.android.ugc.aweme.im.sdk.chat.model.RedPacketGroupV2Content;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class RedPacketNewStyleSpringState extends BaseRedPacketNewStyleState {
    public final RedPacketGroupV2Content content;
    public final Message msg;

    public final RedPacketNewStyleSpringState copy(RedPacketGroupV2Content redPacketGroupV2Content, Message message) {
        return new RedPacketNewStyleSpringState(redPacketGroupV2Content, message);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RedPacketNewStyleSpringState)) {
            return false;
        }
        RedPacketNewStyleSpringState redPacketNewStyleSpringState = (RedPacketNewStyleSpringState) obj;
        return Intrinsics.areEqual(this.content, redPacketNewStyleSpringState.content) && Intrinsics.areEqual(this.msg, redPacketNewStyleSpringState.msg);
    }

    public int hashCode() {
        RedPacketGroupV2Content redPacketGroupV2Content = this.content;
        int iHashCode = (redPacketGroupV2Content == null ? 0 : redPacketGroupV2Content.hashCode()) * 31;
        Message message = this.msg;
        return iHashCode + (message != null ? message.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RedPacketNewStyleSpringState(content=");
        sb.append(this.content);
        sb.append(", msg=");
        sb.append(this.msg);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.baseredpacketnewstyle.BaseRedPacketNewStyleState
    public RedPacketGroupV2Content getContent() {
        return this.content;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.baseredpacketnewstyle.BaseRedPacketNewStyleState
    public Message getMsg() {
        return this.msg;
    }

    public RedPacketNewStyleSpringState() {
        this(null, null);
    }

    public RedPacketNewStyleSpringState(RedPacketGroupV2Content redPacketGroupV2Content, Message message) {
        super(redPacketGroupV2Content, message);
        this.content = redPacketGroupV2Content;
        this.msg = message;
    }
}
