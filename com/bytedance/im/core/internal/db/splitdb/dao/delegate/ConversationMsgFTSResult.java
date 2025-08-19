package com.bytedance.im.core.internal.db.splitdb.dao.delegate;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class ConversationMsgFTSResult {
    public final int LIZ;
    public final String LIZIZ;
    public final long LIZJ;
    public final long LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, Long.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ConversationMsgFTSResult) {
            return CheckNpe.checkEqual(((ConversationMsgFTSResult) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ConversationMsgFTSResult:%s,%s,%s,%s", LIZ());
    }

    public ConversationMsgFTSResult(int i, String conversationId, long j, long j2) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        this.LIZ = i;
        this.LIZIZ = conversationId;
        this.LIZJ = j;
        this.LIZLLL = j2;
    }
}
