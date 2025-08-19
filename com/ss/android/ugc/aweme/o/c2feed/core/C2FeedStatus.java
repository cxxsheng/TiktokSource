package com.ss.android.ugc.aweme.o.c2feed.core;

import kotlinx.coroutines.flow.MutableStateFlow;
import kotlinx.coroutines.flow.StateFlowKt;

/* loaded from: classes6.dex */
public final class C2FeedStatus {
    public final MutableStateFlow<Boolean> LIZ = StateFlowKt.MutableStateFlow(Boolean.TRUE);

    public final MutableStateFlow<Boolean> getFeedAtTop() {
        return this.LIZ;
    }
}
