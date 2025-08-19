package com.bytedance.ies.xelement.defaultimpl.player.engine.api.player;

import X.C2200621Axl;

/* loaded from: classes42.dex */
public enum PlaybackState {
    PLAYBACK_STATE_START,
    PLAYBACK_STATE_PLAYING,
    PLAYBACK_STATE_PAUSED,
    PLAYBACK_STATE_STOPPED,
    PLAYBACK_STATE_ERROR;

    public final boolean isPlayingState() {
        int i = C2200621Axl.LIZ[ordinal()];
        if (i == 1 || i == 2) {
            return true;
        }
        return false;
    }
}
