package com.ss.android.ugc.aweme.port.in.recommend;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class RecommendCoverTaskFinishEvent {
    public final String LIZ;

    public final String getCreateId() {
        return this.LIZ;
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RecommendCoverTaskFinishEvent:%s", this.LIZ);
    }

    public RecommendCoverTaskFinishEvent(String createId) {
        Intrinsics.checkNotNullParameter(createId, "createId");
        this.LIZ = createId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RecommendCoverTaskFinishEvent)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((RecommendCoverTaskFinishEvent) obj).LIZ}, new Object[]{this.LIZ});
    }
}
