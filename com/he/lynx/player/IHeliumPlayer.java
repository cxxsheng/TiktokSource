package com.he.lynx.player;

import android.view.Surface;

/* loaded from: classes30.dex */
public interface IHeliumPlayer {

    public interface HeliumPlayerFactory {
        IHeliumPlayer create();
    }

    public interface IHeliumPlayerListener {
        void onCompletion(IHeliumPlayer iHeliumPlayer);

        boolean onError(IHeliumPlayer iHeliumPlayer, Object obj);

        void onPrepared(IHeliumPlayer iHeliumPlayer);

        void onRenderStart(IHeliumPlayer iHeliumPlayer);

        void onSeekComplete(IHeliumPlayer iHeliumPlayer);
    }

    int getCurrentPosition();

    int getDuration();

    int getVideoHeight();

    int getVideoWidth();

    boolean isPlaying();

    void pause();

    void play();

    void prepare();

    void release();

    void seekTo(int i);

    void setDataSource(String str);

    void setListener(IHeliumPlayerListener iHeliumPlayerListener);

    void setLooping(boolean z);

    void setSurface(Surface surface);

    void setVolume(float f, float f2);

    void stop();
}
