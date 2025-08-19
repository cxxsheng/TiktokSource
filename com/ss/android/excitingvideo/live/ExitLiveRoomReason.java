package com.ss.android.excitingvideo.live;

/* loaded from: classes40.dex */
public enum ExitLiveRoomReason {
    NORMAL_EXIT("normal_exit"),
    LIVE_END("live_end");

    public final String reasonStr;

    public final String getReasonStr() {
        return this.reasonStr;
    }

    ExitLiveRoomReason(String str) {
        this.reasonStr = str;
    }
}
