package com.tt.miniapp.component.nativeview.video;

import com.tt.miniapp.component.nativeview.video.VideoEvents;

/* loaded from: classes43.dex */
public final class VideoEventsKt {
    public static final boolean isTimeInValid(VideoEvents.OnVideoLogicEvent onVideoLogicEvent) {
        if (System.currentTimeMillis() - onVideoLogicEvent.getTime() < 2000) {
            return true;
        }
        return false;
    }
}
