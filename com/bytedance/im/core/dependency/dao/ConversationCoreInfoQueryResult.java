package com.bytedance.im.core.dependency.dao;

import com.bytedance.im.core.model.ConversationCoreInfo;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class ConversationCoreInfoQueryResult {
    public final Map<String, ConversationCoreInfo> LIZ;
    public final Map<String, String> LIZIZ;
    public final List<String> LIZJ;
    public final List<ConversationCoreInfo> LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ConversationCoreInfoQueryResult) {
            return CheckNpe.checkEqual(((ConversationCoreInfoQueryResult) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ConversationCoreInfoQueryResult:%s,%s,%s,%s", LIZ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ConversationCoreInfoQueryResult(Map<String, ? extends ConversationCoreInfo> coreInfoMap, Map<String, String> fallbackMap, List<String> migratedConvIds, List<? extends ConversationCoreInfo> needMigrated) {
        Intrinsics.checkNotNullParameter(coreInfoMap, "coreInfoMap");
        Intrinsics.checkNotNullParameter(fallbackMap, "fallbackMap");
        Intrinsics.checkNotNullParameter(migratedConvIds, "migratedConvIds");
        Intrinsics.checkNotNullParameter(needMigrated, "needMigrated");
        this.LIZ = coreInfoMap;
        this.LIZIZ = fallbackMap;
        this.LIZJ = migratedConvIds;
        this.LIZLLL = needMigrated;
    }
}
