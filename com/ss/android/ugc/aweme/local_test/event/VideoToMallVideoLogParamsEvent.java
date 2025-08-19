package com.ss.android.ugc.aweme.local_test.event;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes50.dex */
public final class VideoToMallVideoLogParamsEvent {
    public final String videoLogParams;

    public final String getVideoLogParams() {
        return this.videoLogParams;
    }

    public VideoToMallVideoLogParamsEvent(String videoLogParams) {
        Intrinsics.checkNotNullParameter(videoLogParams, "videoLogParams");
        this.videoLogParams = videoLogParams;
    }
}
