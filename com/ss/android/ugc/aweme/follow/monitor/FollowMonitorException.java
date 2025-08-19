package com.ss.android.ugc.aweme.follow.monitor;

import X.C20218813x9;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class FollowMonitorException extends Exception {
    public final C20218813x9 feedParams;
    public final Exception origin;

    public final Object[] LIZ() {
        return new Object[]{this.origin, this.feedParams};
    }

    public final FollowMonitorException copy(Exception origin, C20218813x9 feedParams) {
        Intrinsics.checkNotNullParameter(origin, "origin");
        Intrinsics.checkNotNullParameter(feedParams, "feedParams");
        return new FollowMonitorException(origin, feedParams);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof FollowMonitorException) {
            return CheckNpe.checkEqual(((FollowMonitorException) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    @Override // java.lang.Throwable
    public String toString() {
        return CheckNpe.toStringFormat("FollowMonitorException:%s,%s", LIZ());
    }

    public final C20218813x9 getFeedParams() {
        return this.feedParams;
    }

    public final Exception getOrigin() {
        return this.origin;
    }

    public FollowMonitorException(Exception origin, C20218813x9 feedParams) {
        Intrinsics.checkNotNullParameter(origin, "origin");
        Intrinsics.checkNotNullParameter(feedParams, "feedParams");
        this.origin = origin;
        this.feedParams = feedParams;
    }
}
