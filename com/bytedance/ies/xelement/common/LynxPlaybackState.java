package com.bytedance.ies.xelement.common;

/* loaded from: classes42.dex */
public enum LynxPlaybackState {
    PLAYBACK_STATE_START("start"),
    PLAYBACK_STATE_PLAYING("play"),
    PLAYBACK_STATE_PAUSED("pause"),
    PLAYBACK_STATE_STOPPED("stop"),
    PLAYBACK_STATE_ENDED("ended"),
    PLAYBACK_STATE_ERROR("error");

    public final String desc;

    public final String getDesc() {
        return this.desc;
    }

    LynxPlaybackState(String str) {
        this.desc = str;
    }
}
