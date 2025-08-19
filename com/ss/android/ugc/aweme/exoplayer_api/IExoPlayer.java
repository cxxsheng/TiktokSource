package com.ss.android.ugc.aweme.exoplayer_api;

import android.view.Surface;

/* loaded from: classes46.dex */
public interface IExoPlayer {

    public interface PlayerListener {
        void onCompletion();

        void onError(String str);

        void onFirstFrame();

        void onPrepared();
    }

    int getVideoHeight();

    int getVideoWidth();

    void pause();

    void prepareAsync();

    void release();

    void reset();

    void setDataSource(String str);

    void setLooping(boolean z);

    void setScreenOnWhilePlaying(boolean z);

    void setSurface(Surface surface);

    void start();

    void stop();
}
