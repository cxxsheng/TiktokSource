package com.ss.avframework.player;

import android.content.Context;
import android.view.Surface;
import android.view.SurfaceHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.avframework.player.IAVPlayer;
import com.ss.avframework.utils.AVLog;

/* loaded from: classes8.dex */
public class AVPlayerBase implements IAVPlayer, IAVPlayer.EventListener, IAVPlayer.ErrorListener {
    public static final String TAG = AVPlayerBase.class.getName();
    public IAVPlayer.ErrorListener mErrorListener;
    public IAVPlayer.EventListener mListener;
    public boolean mLoop;
    public IAVPlayer.MetaData mMetaData = new IAVPlayer.MetaData();

    public long getCurrentPlaybackTimeMs() {
        return 0L;
    }

    @Override // com.ss.avframework.player.IAVPlayer
    public float getVolume() {
        return 0.0f;
    }

    @Override // com.ss.avframework.player.IAVPlayer
    public boolean isPlaying() {
        return false;
    }

    public boolean isSystemMediaPlayer() {
        return false;
    }

    public boolean isTTPlayer() {
        return false;
    }

    @Override // com.ss.avframework.player.IAVPlayer
    public void pause() {
    }

    @Override // com.ss.avframework.player.IAVPlayer
    public void prepare() {
    }

    @Override // com.ss.avframework.player.IAVPlayer
    public void prepareAsync() {
    }

    @Override // com.ss.avframework.player.IAVPlayer
    public void release() {
    }

    @Override // com.ss.avframework.player.IAVPlayer
    public void seekTo(long j) {
    }

    @Override // com.ss.avframework.player.IAVPlayer
    public void setConnectTimeoutMs(long j) {
    }

    @Override // com.ss.avframework.player.IAVPlayer
    public void setDataSource(Context context, String str) {
    }

    @Override // com.ss.avframework.player.IAVPlayer
    public void setDisplay(Surface surface) {
    }

    @Override // com.ss.avframework.player.IAVPlayer
    public void setDisplay(SurfaceHolder surfaceHolder) {
    }

    public boolean setExternalNativeAudioRender(long j) {
        return false;
    }

    @Override // com.ss.avframework.player.IAVPlayer
    public void setMixerEnable(boolean z) {
    }

    public int setOption(Object obj, Object obj2) {
        return -1;
    }

    @Override // com.ss.avframework.player.IAVPlayer
    public void setReconnectCounts(int i) {
    }

    @Override // com.ss.avframework.player.IAVPlayer
    public void setReconnectDelayMaxMs(long j) {
    }

    @Override // com.ss.avframework.player.IAVPlayer
    public void setVolume(float f) {
    }

    @Override // com.ss.avframework.player.IAVPlayer
    public void start() {
    }

    @Override // com.ss.avframework.player.IAVPlayer
    public void stop() {
    }

    @Override // com.ss.avframework.player.IAVPlayer
    public IAVPlayer.MetaData getMetaData() {
        return this.mMetaData;
    }

    @Override // com.ss.avframework.player.IAVPlayer
    public boolean isLoop() {
        return this.mLoop;
    }

    @Override // com.ss.avframework.player.IAVPlayer
    public void setErrorListener(IAVPlayer.ErrorListener errorListener) {
        this.mErrorListener = errorListener;
    }

    @Override // com.ss.avframework.player.IAVPlayer
    public void setEventListener(IAVPlayer.EventListener eventListener) {
        this.mListener = eventListener;
    }

    @Override // com.ss.avframework.player.IAVPlayer
    public void setLoop(boolean z) {
        this.mLoop = z;
    }

    public void onCompletion(IAVPlayer iAVPlayer) {
        IAVPlayer.EventListener eventListener = this.mListener;
        if (eventListener != null) {
            eventListener.onCompletion(this);
        }
        String str = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCompletion this ");
        sb.append(iAVPlayer);
        AVLog.iod(str, StringBuilderCache.release(sb));
    }

    @Override // com.ss.avframework.player.IAVPlayer.EventListener
    public void onPause(IAVPlayer iAVPlayer, int i) {
        IAVPlayer.EventListener eventListener = this.mListener;
        if (eventListener != null) {
            eventListener.onPause(this, i);
        }
    }

    public void onPrepared(IAVPlayer iAVPlayer, int i) {
        IAVPlayer.EventListener eventListener = this.mListener;
        if (eventListener != null) {
            eventListener.onPrepared(this, i);
        }
    }

    @Override // com.ss.avframework.player.IAVPlayer.EventListener
    public void onProgress(IAVPlayer iAVPlayer, long j) {
        IAVPlayer.EventListener eventListener = this.mListener;
        if (eventListener != null) {
            eventListener.onProgress(this, j);
        }
    }

    @Override // com.ss.avframework.player.IAVPlayer.EventListener
    public void onStarted(IAVPlayer iAVPlayer, int i) {
        IAVPlayer.EventListener eventListener = this.mListener;
        if (eventListener != null) {
            eventListener.onStarted(this, i);
        }
    }

    @Override // com.ss.avframework.player.IAVPlayer.EventListener
    public void onStop(IAVPlayer iAVPlayer, int i) {
        IAVPlayer.EventListener eventListener = this.mListener;
        if (eventListener != null) {
            eventListener.onStop(this, i);
        }
    }

    @Override // com.ss.avframework.player.IAVPlayer.EventListener
    public void onSeeked(IAVPlayer iAVPlayer, long j, boolean z) {
        IAVPlayer.EventListener eventListener = this.mListener;
        if (eventListener != null) {
            eventListener.onSeeked(this, j, z);
        }
    }

    public void onError(IAVPlayer iAVPlayer, int i, Exception exc) {
        IAVPlayer.ErrorListener errorListener = this.mErrorListener;
        if (errorListener != null) {
            errorListener.onError(iAVPlayer, i, exc);
        }
        String str = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onError this ");
        sb.append(iAVPlayer);
        AVLog.ioe(str, StringBuilderCache.release(sb), exc);
    }
}
