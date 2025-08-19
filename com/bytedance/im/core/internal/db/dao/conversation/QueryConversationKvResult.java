package com.bytedance.im.core.internal.db.dao.conversation;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class QueryConversationKvResult {
    public final Map<String, Map<String, String>> LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("QueryConversationKvResult:%s", this.LIZ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public QueryConversationKvResult(Map<String, ? extends Map<String, String>> kvMap) {
        Intrinsics.checkNotNullParameter(kvMap, "kvMap");
        this.LIZ = kvMap;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof QueryConversationKvResult)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((QueryConversationKvResult) obj).LIZ}, new Object[]{this.LIZ});
    }
}
