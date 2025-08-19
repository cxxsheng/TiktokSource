package com.bytedance.sonic.canvas.video;

import X.C1792090wcu;
import android.media.MediaPlayer;
import android.view.Surface;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sonic.canvas.video.SonicPlayerService;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class SonicPlayerImpl implements SonicPlayerService.SonicPlayer, MediaPlayer.OnPreparedListener, MediaPlayer.OnCompletionListener, MediaPlayer.OnErrorListener, MediaPlayer.OnSeekCompleteListener, MediaPlayer.OnInfoListener {
    public final MediaPlayer a = new MediaPlayer();
    public SonicPlayerService.SonicPlayer.SonicPlayerListener b;

    @Override // com.bytedance.sonic.canvas.video.SonicPlayerService.SonicPlayer
    public final int getCurrentPosition() {
        return this.a.getCurrentPosition();
    }

    @Override // com.bytedance.sonic.canvas.video.SonicPlayerService.SonicPlayer
    public final int getDuration() {
        return this.a.getDuration();
    }

    @Override // com.bytedance.sonic.canvas.video.SonicPlayerService.SonicPlayer
    public final int getVideoHeight() {
        return this.a.getVideoHeight();
    }

    @Override // com.bytedance.sonic.canvas.video.SonicPlayerService.SonicPlayer
    public final int getVideoWidth() {
        return this.a.getVideoWidth();
    }

    @Override // com.bytedance.sonic.canvas.video.SonicPlayerService.SonicPlayer
    public final boolean isPlaying() {
        return this.a.isPlaying();
    }

    @Override // com.bytedance.sonic.canvas.video.SonicPlayerService.SonicPlayer
    public final void pause() throws IllegalStateException {
        GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_MediaPlayerLancet_pause(this.a);
    }

    @Override // com.bytedance.sonic.canvas.video.SonicPlayerService.SonicPlayer
    public final void play() throws IllegalStateException {
        GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_MediaPlayerLancet_start(this.a);
    }

    @Override // com.bytedance.sonic.canvas.video.SonicPlayerService.SonicPlayer
    public final void prepare() throws IllegalStateException {
        this.a.prepareAsync();
    }

    @Override // com.bytedance.sonic.canvas.video.SonicPlayerService.SonicPlayer
    public final void release() {
        this.a.release();
    }

    @Override // com.bytedance.sonic.canvas.video.SonicPlayerService.SonicPlayer
    public final void stop() throws IllegalStateException {
        GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_MediaPlayerLancet_stop(this.a);
    }

    @Override // android.media.MediaPlayer.OnCompletionListener
    public final void onCompletion(MediaPlayer mediaPlayer) {
        SonicPlayerService.SonicPlayer.SonicPlayerListener sonicPlayerListener = this.b;
        if (sonicPlayerListener != null) {
            sonicPlayerListener.onCompletion(this);
        }
    }

    @Override // android.media.MediaPlayer.OnSeekCompleteListener
    public final void onSeekComplete(MediaPlayer mediaPlayer) {
        SonicPlayerService.SonicPlayer.SonicPlayerListener sonicPlayerListener = this.b;
        if (sonicPlayerListener != null) {
            sonicPlayerListener.LIZ(this);
        }
    }

    @Override // com.bytedance.sonic.canvas.video.SonicPlayerService.SonicPlayer
    public final void seekTo(int i) throws IllegalStateException {
        this.a.seekTo(i);
    }

    @Override // com.bytedance.sonic.canvas.video.SonicPlayerService.SonicPlayer
    public final void setLooping(boolean z) {
        this.a.setLooping(z);
    }

    @Override // android.media.MediaPlayer.OnPreparedListener
    public final void onPrepared(MediaPlayer mediaPlayer) {
        C1792090wcu.LIZIZ("SonicPlayerImpl", "Onprepared");
        SonicPlayerService.SonicPlayer.SonicPlayerListener sonicPlayerListener = this.b;
        if (sonicPlayerListener != null) {
            sonicPlayerListener.onPrepared(this);
        }
    }

    @Override // com.bytedance.sonic.canvas.video.SonicPlayerService.SonicPlayer
    public final void setSurface(Surface surface) {
        Intrinsics.checkNotNullParameter(surface, "surface");
        this.a.setSurface(surface);
    }

    @Override // com.bytedance.sonic.canvas.video.SonicPlayerService.SonicPlayer
    public final void setListener(SonicPlayerService.SonicPlayer.SonicPlayerListener sonicPlayerListener) {
        if (sonicPlayerListener != null) {
            this.a.setOnPreparedListener(this);
            this.a.setOnCompletionListener(this);
            this.a.setOnErrorListener(this);
            this.a.setOnInfoListener(this);
            this.a.setOnSeekCompleteListener(this);
        }
        this.b = sonicPlayerListener;
    }

    @Override // com.bytedance.sonic.canvas.video.SonicPlayerService.SonicPlayer
    public final void setDataSource(String url) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        Intrinsics.checkNotNullParameter(url, "url");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setDataSource: set data url = ");
        sb.append(url);
        C1792090wcu.LIZIZ("SonicPlayerImpl", StringBuilderCache.release(sb));
        this.a.setDataSource(url);
    }

    @Override // com.bytedance.sonic.canvas.video.SonicPlayerService.SonicPlayer
    public final void setVolume(float f, float f2) {
        this.a.setVolume(f, f2);
    }

    @Override // android.media.MediaPlayer.OnInfoListener
    public final boolean onInfo(MediaPlayer mediaPlayer, int i, int i2) {
        if (i == 3) {
            SonicPlayerService.SonicPlayer.SonicPlayerListener sonicPlayerListener = this.b;
            if (sonicPlayerListener != null) {
                sonicPlayerListener.onRenderStart(this);
                return true;
            }
            return true;
        }
        return false;
    }

    @Override // android.media.MediaPlayer.OnErrorListener
    public final boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OnError what: ");
        sb.append(i);
        sb.append(", extra: ");
        sb.append(i2);
        C1792090wcu.LIZIZ("SonicPlayerImpl", StringBuilderCache.release(sb));
        SonicPlayerService.SonicPlayer.SonicPlayerListener sonicPlayerListener = this.b;
        if (sonicPlayerListener != null) {
            return sonicPlayerListener.onError(this, new Error("Invalid uri, please make sure the file exists or has access rights."));
        }
        return false;
    }
}
