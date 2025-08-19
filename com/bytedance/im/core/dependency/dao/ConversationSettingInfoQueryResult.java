package com.bytedance.im.core.dependency.dao;

import com.bytedance.im.core.model.ConversationSettingInfo;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class ConversationSettingInfoQueryResult {
    public final Map<String, ConversationSettingInfo> LIZ;
    public final Map<String, String> LIZIZ;
    public final List<String> LIZJ;
    public final List<ConversationSettingInfo> LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ConversationSettingInfoQueryResult) {
            return CheckNpe.checkEqual(((ConversationSettingInfoQueryResult) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ConversationSettingInfoQueryResult:%s,%s,%s,%s", LIZ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ConversationSettingInfoQueryResult(Map<String, ? extends ConversationSettingInfo> settingInfoMap, Map<String, String> fallbackMap, List<String> migratedConvIds, List<? extends ConversationSettingInfo> needMigrateList) {
        Intrinsics.checkNotNullParameter(settingInfoMap, "settingInfoMap");
        Intrinsics.checkNotNullParameter(fallbackMap, "fallbackMap");
        Intrinsics.checkNotNullParameter(migratedConvIds, "migratedConvIds");
        Intrinsics.checkNotNullParameter(needMigrateList, "needMigrateList");
        this.LIZ = settingInfoMap;
        this.LIZIZ = fallbackMap;
        this.LIZJ = migratedConvIds;
        this.LIZLLL = needMigrateList;
    }
}
