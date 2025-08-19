package com.ss.bytertc.engine;

import com.ss.bytertc.engine.data.PlayerError;
import com.ss.bytertc.engine.data.PlayerEvent;
import com.ss.bytertc.engine.data.PlayerState;

/* loaded from: classes49.dex */
public interface IMediaPlayerEventHandler {
    void onMediaPlayerEvent(int i, PlayerEvent playerEvent, String str);

    void onMediaPlayerPlayingProgress(int i, long j);

    void onMediaPlayerStateChanged(int i, PlayerState playerState, PlayerError playerError);
}
