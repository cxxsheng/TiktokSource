package com.ss.ugc.live.sdk.message.wrsc;

import java.util.Set;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class WRDSConfig {
    public final int heartbeatKeyCountLimit;
    public final Set<String> heartbeatKeyWhiteList;

    public final int getHeartbeatKeyCountLimit() {
        return this.heartbeatKeyCountLimit;
    }

    public final Set<String> getHeartbeatKeyWhiteList() {
        return this.heartbeatKeyWhiteList;
    }

    public WRDSConfig() {
        this(20, SetsKt__SetsKt.emptySet());
    }

    public WRDSConfig(int i, Set<String> heartbeatKeyWhiteList) {
        Intrinsics.checkNotNullParameter(heartbeatKeyWhiteList, "heartbeatKeyWhiteList");
        this.heartbeatKeyCountLimit = i;
        this.heartbeatKeyWhiteList = heartbeatKeyWhiteList;
    }
}
