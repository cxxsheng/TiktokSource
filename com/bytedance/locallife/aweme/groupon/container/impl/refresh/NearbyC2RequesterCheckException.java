package com.bytedance.locallife.aweme.groupon.container.impl.refresh;

import java.util.concurrent.CancellationException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NearbyC2RequesterCheckException extends CancellationException {
    public final String interruptionReason;
    public final NearbyC2PrefetchType prefetchType;

    public final String getInterruptionReason() {
        return this.interruptionReason;
    }

    public final NearbyC2PrefetchType getPrefetchType() {
        return this.prefetchType;
    }

    public NearbyC2RequesterCheckException(NearbyC2PrefetchType nearbyC2PrefetchType, String interruptionReason) {
        Intrinsics.checkNotNullParameter(interruptionReason, "interruptionReason");
        this.prefetchType = nearbyC2PrefetchType;
        this.interruptionReason = interruptionReason;
    }
}
