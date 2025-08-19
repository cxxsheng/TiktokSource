package com.ss.android.ad.lynx.api;

/* loaded from: classes40.dex */
public interface ILynxVideoController {
    int getVideoDuration();

    int getVideoHeight();

    int getVideoWidth();

    boolean isVideoPause();

    boolean isVideoPlaying();

    void mute();

    void pause();

    void play();

    void preload();

    void release();

    void resume();

    void seek(long j);

    void setAutoPlay(boolean z);

    void setPlayStatus(String str);

    void setSpeed(float f);

    void vocal();
}
