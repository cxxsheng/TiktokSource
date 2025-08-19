package com.ss.android.ugc.aweme.teen.commonfeed.api.events;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class SubscribeGuideEvent {
    public final String LIZ;

    public final String getAid() {
        return this.LIZ;
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SubscribeGuideEvent:%s", this.LIZ);
    }

    public SubscribeGuideEvent(String aid) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        this.LIZ = aid;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SubscribeGuideEvent)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((SubscribeGuideEvent) obj).LIZ}, new Object[]{this.LIZ});
    }
}
