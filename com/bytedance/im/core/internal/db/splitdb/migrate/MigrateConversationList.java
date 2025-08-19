package com.bytedance.im.core.internal.db.splitdb.migrate;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class MigrateConversationList {
    public final List<String> LIZ;
    public final long LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof MigrateConversationList) {
            return CheckNpe.checkEqual(((MigrateConversationList) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MigrateConversationList:%s,%s", LIZ());
    }

    public MigrateConversationList(List<String> conversationIds, long j) {
        Intrinsics.checkNotNullParameter(conversationIds, "conversationIds");
        this.LIZ = conversationIds;
        this.LIZIZ = j;
    }
}
