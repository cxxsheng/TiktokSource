package com.ss.android.ugc.aweme.local_test.event;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes50.dex */
public final class PitayaLogParamsEvent {
    public final String pitayaLogParams;

    public final String getPitayaLogParams() {
        return this.pitayaLogParams;
    }

    public PitayaLogParamsEvent(String pitayaLogParams) {
        Intrinsics.checkNotNullParameter(pitayaLogParams, "pitayaLogParams");
        this.pitayaLogParams = pitayaLogParams;
    }
}
