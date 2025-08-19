package com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.media;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class PostGetMsgReadBody {
    public final long conversation_short_id;
    public final List<Long> msg_ids;

    private Object[] getObjects() {
        return new Object[]{this.msg_ids, Long.valueOf(this.conversation_short_id)};
    }

    public final PostGetMsgReadBody copy(List<Long> msg_ids, long j) {
        Intrinsics.checkNotNullParameter(msg_ids, "msg_ids");
        return new PostGetMsgReadBody(msg_ids, j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof PostGetMsgReadBody) {
            return CheckNpe.checkEqual(((PostGetMsgReadBody) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("PostGetMsgReadBody:%s,%s", getObjects());
    }

    public final long getConversation_short_id() {
        return this.conversation_short_id;
    }

    public final List<Long> getMsg_ids() {
        return this.msg_ids;
    }

    public PostGetMsgReadBody(List<Long> msg_ids, long j) {
        Intrinsics.checkNotNullParameter(msg_ids, "msg_ids");
        this.msg_ids = msg_ids;
        this.conversation_short_id = j;
    }
}
