package com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.redpacketfacetoface;

import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.baseredpacketnewstyle.BaseRedPacketNewStyleState;
import com.ss.android.ugc.aweme.im.sdk.chat.model.RedPacketFaceToFaceContent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class RedPacketFaceToFaceState extends BaseRedPacketNewStyleState {
    public final RedPacketFaceToFaceContent content;
    public final Message msg;

    public final RedPacketFaceToFaceState copy(RedPacketFaceToFaceContent redPacketFaceToFaceContent, Message message) {
        return new RedPacketFaceToFaceState(redPacketFaceToFaceContent, message);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RedPacketFaceToFaceState)) {
            return false;
        }
        RedPacketFaceToFaceState redPacketFaceToFaceState = (RedPacketFaceToFaceState) obj;
        return Intrinsics.areEqual(this.content, redPacketFaceToFaceState.content) && Intrinsics.areEqual(this.msg, redPacketFaceToFaceState.msg);
    }

    public int hashCode() {
        RedPacketFaceToFaceContent redPacketFaceToFaceContent = this.content;
        int iHashCode = (redPacketFaceToFaceContent == null ? 0 : redPacketFaceToFaceContent.hashCode()) * 31;
        Message message = this.msg;
        return iHashCode + (message != null ? message.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RedPacketFaceToFaceState(content=");
        sb.append(this.content);
        sb.append(", msg=");
        sb.append(this.msg);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.baseredpacketnewstyle.BaseRedPacketNewStyleState
    public RedPacketFaceToFaceContent getContent() {
        return this.content;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.cell.content.onlymigration.baseredpacketnewstyle.BaseRedPacketNewStyleState
    public Message getMsg() {
        return this.msg;
    }

    public RedPacketFaceToFaceState() {
        this(null, null);
    }

    public RedPacketFaceToFaceState(RedPacketFaceToFaceContent redPacketFaceToFaceContent, Message message) {
        super(redPacketFaceToFaceContent, message);
        this.content = redPacketFaceToFaceContent;
        this.msg = message;
    }
}
