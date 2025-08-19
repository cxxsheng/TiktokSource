package com.bytedance.gamecp.cloudgame_impl.track;

/* loaded from: classes8.dex */
public enum RtcRemoteVideoState {
    REMOTE_VIDEO_STATE_STOPPED(0),
    REMOTE_VIDEO_STATE_STARTING(1),
    REMOTE_VIDEO_STATE_DECODING(2),
    REMOTE_VIDEO_STATE_FROZEN(3),
    REMOTE_VIDEO_STATE_FAILED(4);

    public int code;

    RtcRemoteVideoState(int i) {
        this.code = i;
    }
}
