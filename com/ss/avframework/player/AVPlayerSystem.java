package com.ss.avframework.player;

import android.content.Context;
import android.media.MediaPlayer;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.avframework.player.IAVPlayer;
import java.io.IOException;

/* loaded from: classes8.dex */
public class AVPlayerSystem extends AVPlayerBase {
    public MediaPlayer mMediaPlayer = new MediaPlayer();

    @Override // com.ss.avframework.player.AVPlayerBase, com.ss.avframework.player.IAVPlayer
    public void prepare() {
        super.prepare();
    }

    @Override // com.ss.avframework.player.AVPlayerBase, com.ss.avframework.player.IAVPlayer
    public void prepareAsync() {
        super.prepareAsync();
    }

    @Override // com.ss.avframework.player.AVPlayerBase, com.ss.avframework.player.IAVPlayer
    public IAVPlayer.MetaData getMetaData() {
        return super.getMetaData();
    }

    @Override // com.ss.avframework.player.AVPlayerBase, com.ss.avframework.player.IAVPlayer
    public boolean isPlaying() {
        MediaPlayer mediaPlayer = this.mMediaPlayer;
        if (mediaPlayer != null) {
            return mediaPlayer.isPlaying();
        }
        return false;
    }

    @Override // com.ss.avframework.player.AVPlayerBase, com.ss.avframework.player.IAVPlayer
    public void pause() throws IllegalStateException {
        GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_MediaPlayerLancet_pause(this.mMediaPlayer);
        super.pause();
    }

    @Override // com.ss.avframework.player.AVPlayerBase, com.ss.avframework.player.IAVPlayer
    public void release() {
        this.mMediaPlayer.release();
        super.release();
        this.mMediaPlayer = null;
    }

    @Override // com.ss.avframework.player.AVPlayerBase, com.ss.avframework.player.IAVPlayer
    public void start() throws IllegalStateException {
        GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_MediaPlayerLancet_start(this.mMediaPlayer);
        this.mMediaPlayer.setLooping(this.mLoop);
        super.start();
    }

    @Override // com.ss.avframework.player.AVPlayerBase, com.ss.avframework.player.IAVPlayer
    public void stop() throws IllegalStateException {
        GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_MediaPlayerLancet_stop(this.mMediaPlayer);
        super.stop();
    }

    @Override // com.ss.avframework.player.AVPlayerBase, com.ss.avframework.player.IAVPlayer
    public void seekTo(long j) throws IllegalStateException {
        this.mMediaPlayer.seekTo((int) j);
        super.seekTo(j);
    }

    @Override // com.ss.avframework.player.AVPlayerBase, com.ss.avframework.player.IAVPlayer
    public void setLoop(boolean z) {
        super.setLoop(z);
        MediaPlayer mediaPlayer = this.mMediaPlayer;
        if (mediaPlayer != null) {
            mediaPlayer.setLooping(z);
        }
    }

    @Override // com.ss.avframework.player.AVPlayerBase, com.ss.avframework.player.IAVPlayer
    public void setDataSource(Context context, String str) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        try {
            this.mMediaPlayer.setDataSource(str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.av.pl.AVPlayerSystem", "sedso", "java/lang/Exception", ProfileManager.VERSION);
            onError(this, -1, e);
        }
        this.mMediaPlayer.setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: com.ss.avframework.player.AVPlayerSystem.1
            @Override // android.media.MediaPlayer.OnErrorListener
            public boolean onError(MediaPlayer mediaPlayer, int i, int i2) {
                AVPlayerSystem aVPlayerSystem = AVPlayerSystem.this;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Error:");
                sb.append(i2);
                aVPlayerSystem.onError(null, i, new Exception(StringBuilderCache.release(sb)));
                return false;
            }
        });
        this.mMediaPlayer.setOnPreparedListener(new MediaPlayer.OnPreparedListener() { // from class: com.ss.avframework.player.AVPlayerSystem.2
            @Override // android.media.MediaPlayer.OnPreparedListener
            public void onPrepared(MediaPlayer mediaPlayer) {
                AVPlayerSystem.this.onPrepared(null, 0);
            }
        });
        this.mMediaPlayer.setOnInfoListener(new MediaPlayer.OnInfoListener() { // from class: com.ss.avframework.player.AVPlayerSystem.3
            @Override // android.media.MediaPlayer.OnInfoListener
            public boolean onInfo(MediaPlayer mediaPlayer, int i, int i2) {
                if (i != 3) {
                    if (i == 805) {
                        AVPlayerSystem.this.onPause(null, i);
                        return false;
                    }
                    return false;
                }
                AVPlayerSystem.this.onStarted(null, i);
                return false;
            }
        });
        this.mMediaPlayer.setOnBufferingUpdateListener(new MediaPlayer.OnBufferingUpdateListener() { // from class: com.ss.avframework.player.AVPlayerSystem.4
            @Override // android.media.MediaPlayer.OnBufferingUpdateListener
            public void onBufferingUpdate(MediaPlayer mediaPlayer, int i) {
            }
        });
        this.mMediaPlayer.setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: com.ss.avframework.player.AVPlayerSystem.5
            @Override // android.media.MediaPlayer.OnCompletionListener
            public void onCompletion(MediaPlayer mediaPlayer) {
                AVPlayerSystem.this.onCompletion(null);
            }
        });
        super.setDataSource(context, str);
    }
}
