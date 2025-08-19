package com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.media;

import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class MarkReadMsgIdData extends BaseResponse {
    public final List<Pair<Long, Long>> msgId;

    private Object[] getObjects() {
        return new Object[]{this.msgId};
    }

    public final MarkReadMsgIdData copy(List<Pair<Long, Long>> msgId) {
        Intrinsics.checkNotNullParameter(msgId, "msgId");
        return new MarkReadMsgIdData(msgId);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof MarkReadMsgIdData) {
            return CheckNpe.checkEqual(((MarkReadMsgIdData) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public String toString() {
        return CheckNpe.toStringFormat("MarkReadMsgIdData:%s", getObjects());
    }

    public final List<Pair<Long, Long>> getMsgId() {
        return this.msgId;
    }

    public MarkReadMsgIdData() {
        this(new ArrayList());
    }

    public MarkReadMsgIdData(List<Pair<Long, Long>> msgId) {
        Intrinsics.checkNotNullParameter(msgId, "msgId");
        this.msgId = msgId;
    }
}
