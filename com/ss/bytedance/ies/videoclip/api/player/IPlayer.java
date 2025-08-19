package com.ss.bytedance.ies.videoclip.api.player;

import com.ss.bytedance.ies.videoclip.base.CMTime;
import com.ss.bytedance.ies.videoclip.base.CMTimeRange;

/* loaded from: classes8.dex */
public interface IPlayer {

    public interface PlayerListener {
        void onPositionChanged(CMTime cMTime);

        void onStatusChanged(PlayerStatus playerStatus);
    }

    public enum PlayerStatus {
        IDLE,
        READY,
        PLAYING,
        STOPPED,
        PAUSED,
        FINISHED,
        ERROR,
        REPLAY
    }

    PlayerStatus currentStatus();

    CMTime duration();

    boolean isPlaying();

    void pause();

    void play();

    CMTime position();

    void release();

    void release(Runnable runnable);

    void seekToTime(CMTime cMTime, Callback callback);

    void setLoop(boolean z);

    void setPlayRange(CMTimeRange cMTimeRange);

    void setPlayerListener(PlayerListener playerListener);

    void setVolume(float f);

    void stop();

    void updateAudioClipsProperties();

    void updateAudioVolumeProperties();

    int videoHeight();

    int videoWidth();

    void waitForRelease(long j);
}
