package com.ss.android.ugc.aweme.teen.commonfeed.api.events;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class FollowSubscribeGuideEvent {
    public final String LIZ;
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof FollowSubscribeGuideEvent) {
            return CheckNpe.checkEqual(((FollowSubscribeGuideEvent) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FollowSubscribeGuideEvent:%s,%s", LIZ());
    }

    public final String getAid() {
        return this.LIZ;
    }

    public final boolean isThirdVideo() {
        return this.LIZIZ;
    }

    public FollowSubscribeGuideEvent(String aid, boolean z) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        this.LIZ = aid;
        this.LIZIZ = z;
    }
}
