package com.ss.android.ugc.aweme.local_test.event;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes50.dex */
public final class VideoToMallParamsEvent {
    public final String videoToMallParams;

    public final String getVideoToMallParams() {
        return this.videoToMallParams;
    }

    public VideoToMallParamsEvent(String videoToMallParams) {
        Intrinsics.checkNotNullParameter(videoToMallParams, "videoToMallParams");
        this.videoToMallParams = videoToMallParams;
    }
}
