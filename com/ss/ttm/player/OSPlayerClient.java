package com.ss.ttm.player;

import X.C0IMC;
import android.content.Context;
import android.media.MediaPlayer;
import android.net.Uri;
import android.view.Surface;
import android.view.SurfaceHolder;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.ttm.player.MediaPlayer;
import java.io.FileDescriptor;
import java.io.IOException;
import java.util.Map;

/* loaded from: classes48.dex */
public class OSPlayerClient extends MediaPlayerClient {
    public boolean mIsUsedNewWindowClient;
    public MediaPlayer.OnBufferingUpdateListener mOnBufferingUpdateListener;
    public MediaPlayer.OnCompletionListener mOnCompletionListener;
    public MediaPlayer.OnErrorListener mOnErrorListener;
    public MediaPlayer.OnInfoListener mOnInfoListener;
    public MediaPlayer.OnPreparedListener mOnPreparedListener;
    public MediaPlayer.OnSeekCompleteListener mOnSeekCompleteListener;
    public MediaPlayer.OnVideoSizeChangedListener mOnVideoSizeChangedListener;
    public android.media.MediaPlayer mPlayer;
    public MediaPlayer mWrapper;

    @Override // com.ss.ttm.player.MediaPlayerClient
    public int getType() {
        return 0;
    }

    @Override // com.ss.ttm.player.MediaPlayerClient
    public void preDemux() {
    }

    @Override // com.ss.ttm.player.MediaPlayerClient
    public void prevClose() {
    }

    @Override // com.ss.ttm.player.MediaPlayerClient
    public void selectTrack(int i) {
    }

    @Override // com.ss.ttm.player.MediaPlayerClient
    public void setABRStrategy(ABRStrategy aBRStrategy) {
    }

    @Override // com.ss.ttm.player.MediaPlayerClient
    public void setAIBarrageInfo(MaskInfo maskInfo) {
    }

    @Override // com.ss.ttm.player.MediaPlayerClient
    public void setDataSource(IMediaDataSource iMediaDataSource) {
    }

    @Override // com.ss.ttm.player.MediaPlayerClient
    public void setFrameMetadataListener(FrameMetadataListener frameMetadataListener) {
    }

    @Override // com.ss.ttm.player.MediaPlayerClient
    public void setLoadControl(LoadControl loadControl) {
    }

    @Override // com.ss.ttm.player.MediaPlayerClient
    public void setMaskInfo(MaskInfo maskInfo) {
    }

    @Override // com.ss.ttm.player.MediaPlayerClient
    public void setMediaTransport(MediaTransport mediaTransport) {
    }

    @Override // com.ss.ttm.player.MediaPlayerClient
    public void setOnExternInfoListener(MediaPlayer.OnExternInfoListener onExternInfoListener) {
    }

    @Override // com.ss.ttm.player.MediaPlayerClient
    public void setOnSARChangedListener(MediaPlayer.onSARChangedListener onsarchangedlistener) {
    }

    @Override // com.ss.ttm.player.MediaPlayerClient
    public void setSubInfo(SubInfo subInfo) {
    }

    @Override // com.ss.ttm.player.MediaPlayerClient
    public void switchStream(int i, int i2) {
    }

    @Override // com.ss.ttm.player.MediaPlayerClient
    public void takeScreenshot(MediaPlayer.OnScreenshotListener onScreenshotListener) {
    }

    private void _doSetVideoScalingMode() {
        if (this.mIsUsedNewWindowClient) {
            this.mPlayer.setVideoScalingMode(2);
        }
    }

    @Override // com.ss.ttm.player.MediaPlayerClient
    public void releaseAsync() {
        ThreadMethodProxy.start(new TransmitThread(new Runnable() { // from class: X.1Gta
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.release();
            }
        }));
    }

    @Override // com.ss.ttm.player.MediaPlayerClient
    public int getCurrentPosition() {
        android.media.MediaPlayer mediaPlayer = this.mPlayer;
        if (mediaPlayer != null) {
            try {
                return mediaPlayer.getCurrentPosition();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.ttm2.pl.OSPlayerClient", "gcupos", "java/lang/Exception", ProfileManager.VERSION);
            } catch (Throwable unused) {
                return 0;
            }
        }
        return 0;
    }

    @Override // com.ss.ttm.player.MediaPlayerClient
    public int getDuration() {
        android.media.MediaPlayer mediaPlayer = this.mPlayer;
        if (mediaPlayer != null) {
            try {
                return mediaPlayer.getDuration();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.ttm2.pl.OSPlayerClient", "gdu", "java/lang/Exception", ProfileManager.VERSION);
            } catch (Throwable unused) {
                return 0;
            }
        }
        return 0;
    }

    @Override // com.ss.ttm.player.MediaPlayerClient
    public int getVideoHeight() {
        android.media.MediaPlayer mediaPlayer = this.mPlayer;
        if (mediaPlayer != null) {
            try {
                return mediaPlayer.getVideoHeight();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.ttm2.pl.OSPlayerClient", "gvihe", "java/lang/Exception", ProfileManager.VERSION);
            } catch (Throwable unused) {
                return 0;
            }
        }
        return 0;
    }

    @Override // com.ss.ttm.player.MediaPlayerClient
    public int getVideoWidth() {
        android.media.MediaPlayer mediaPlayer = this.mPlayer;
        if (mediaPlayer != null) {
            try {
                return mediaPlayer.getVideoWidth();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.ttm2.pl.OSPlayerClient", "gviwid1", "java/lang/Exception", ProfileManager.VERSION);
            } catch (Throwable unused) {
                return 0;
            }
        }
        return 0;
    }

    @Override // com.ss.ttm.player.MediaPlayerClient
    public boolean isLooping() {
        android.media.MediaPlayer mediaPlayer = this.mPlayer;
        if (mediaPlayer != null) {
            try {
                return mediaPlayer.isLooping();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.ttm2.pl.OSPlayerClient", "isloo4", "java/lang/Exception", ProfileManager.VERSION);
            } catch (Throwable unused) {
                return false;
            }
        }
        return false;
    }

    @Override // com.ss.ttm.player.MediaPlayerClient
    public boolean isPlaying() {
        android.media.MediaPlayer mediaPlayer = this.mPlayer;
        if (mediaPlayer != null) {
            try {
                return mediaPlayer.isPlaying();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.ttm2.pl.OSPlayerClient", "ispla2", "java/lang/Exception", ProfileManager.VERSION);
            } catch (Throwable unused) {
                return false;
            }
        }
        return false;
    }

    @Override // com.ss.ttm.player.MediaPlayerClient
    public void pause() {
        android.media.MediaPlayer mediaPlayer = this.mPlayer;
        if (mediaPlayer != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_MediaPlayerLancet_pause(mediaPlayer);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.ttm2.pl.OSPlayerClient", "pau", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    @Override // com.ss.ttm.player.MediaPlayerClient
    public void prepareAsync() throws IllegalStateException {
        android.media.MediaPlayer mediaPlayer = this.mPlayer;
        if (mediaPlayer != null) {
            try {
                mediaPlayer.prepareAsync();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.ttm2.pl.OSPlayerClient", "pre2as", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    @Override // com.ss.ttm.player.MediaPlayerClient
    public void release() {
        android.media.MediaPlayer mediaPlayer = this.mPlayer;
        if (mediaPlayer != null) {
            try {
                mediaPlayer.release();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.ttm2.pl.OSPlayerClient", "rel", "java/lang/Exception", ProfileManager.VERSION);
            } catch (Throwable th) {
                this.mPlayer = null;
                throw th;
            }
            this.mPlayer = null;
        }
    }

    @Override // com.ss.ttm.player.MediaPlayerClient
    public void reset() {
        android.media.MediaPlayer mediaPlayer = this.mPlayer;
        if (mediaPlayer != null) {
            try {
                mediaPlayer.reset();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.ttm2.pl.OSPlayerClient", "res6", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    @Override // com.ss.ttm.player.MediaPlayerClient
    public void start() {
        android.media.MediaPlayer mediaPlayer = this.mPlayer;
        if (mediaPlayer != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_MediaPlayerLancet_start(mediaPlayer);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.ttm2.pl.OSPlayerClient", "st", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    @Override // com.ss.ttm.player.MediaPlayerClient
    public void stop() {
        android.media.MediaPlayer mediaPlayer = this.mPlayer;
        if (mediaPlayer != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_MediaPlayerLancet_stop(mediaPlayer);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.ttm2.pl.OSPlayerClient", "sto", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    @Override // com.ss.ttm.player.MediaPlayerClient
    public MediaPlayer.TrackInfo[] getTrackInfo() throws IllegalStateException {
        android.media.MediaPlayer mediaPlayer = this.mPlayer;
        if (mediaPlayer != null) {
            try {
                MediaPlayer.TrackInfo[] trackInfo = mediaPlayer.getTrackInfo();
                if (trackInfo != null) {
                    for (MediaPlayer.TrackInfo trackInfo2 : trackInfo) {
                        new MediaPlayer.TrackInfo(trackInfo2);
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.ttm2.pl.OSPlayerClient", "getTrackInfo", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return null;
    }

    @Override // com.ss.ttm.player.MediaPlayerClient
    public void prepare() throws IllegalStateException, IOException {
        android.media.MediaPlayer mediaPlayer = this.mPlayer;
        if (mediaPlayer != null) {
            try {
                mediaPlayer.prepare();
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.s.ttm2.pl.OSPlayerClient", "pre2", "java/io/IOException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            } catch (IllegalStateException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.ttm2.pl.OSPlayerClient", "pre2", "java/lang/IllegalStateException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            }
        }
    }

    @Override // com.ss.ttm.player.MediaPlayerClient
    public void setSurface(Surface surface) {
        this.mPlayer.setSurface(surface);
    }

    @Override // com.ss.ttm.player.MediaPlayerClient
    public void setOnVideoSizeChangedListener(final MediaPlayer.OnVideoSizeChangedListener onVideoSizeChangedListener) {
        android.media.MediaPlayer mediaPlayer = this.mPlayer;
        if (mediaPlayer != null) {
            final MediaPlayer mediaPlayer2 = this.mWrapper;
            mediaPlayer.setOnVideoSizeChangedListener(new MediaPlayer.OnVideoSizeChangedListener(onVideoSizeChangedListener, mediaPlayer2) { // from class: X.1GtZ
                public final MediaPlayer.OnVideoSizeChangedListener a;
                public final com.ss.ttm.player.MediaPlayer b;

                {
                    this.a = onVideoSizeChangedListener;
                    this.b = mediaPlayer2;
                }

                @Override // android.media.MediaPlayer.OnVideoSizeChangedListener
                public final void onVideoSizeChanged(android.media.MediaPlayer mediaPlayer3, int i, int i2) {
                    this.a.onVideoSizeChanged(this.b, i, i2);
                }
            });
        }
    }

    @Override // com.ss.ttm.player.MediaPlayerClient
    public void setWindowClient(C0IMC c0imc) {
        this.mIsUsedNewWindowClient = true;
        _doSetVideoScalingMode();
        if (c0imc == null) {
            return;
        }
        c0imc.getClass();
        throw null;
    }

    @Override // com.ss.ttm.player.MediaPlayerClient
    public void deselectTrack(int i) throws IllegalStateException {
        android.media.MediaPlayer mediaPlayer = this.mPlayer;
        if (mediaPlayer != null) {
            try {
                mediaPlayer.deselectTrack(i);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.ttm2.pl.OSPlayerClient", "deselectTrack", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    @Override // com.ss.ttm.player.MediaPlayerClient
    public int getSelectedTrack(int i) {
        android.media.MediaPlayer mediaPlayer = this.mPlayer;
        if (mediaPlayer != null) {
            try {
                return mediaPlayer.getSelectedTrack(i);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.ttm2.pl.OSPlayerClient", "getSelectedTrack", "java/lang/Exception", ProfileManager.VERSION);
                return 0;
            } catch (Throwable unused) {
                return 0;
            }
        }
        return -1;
    }

    @Override // com.ss.ttm.player.MediaPlayerClient
    public void seekTo(int i) throws IllegalStateException {
        android.media.MediaPlayer mediaPlayer = this.mPlayer;
        if (mediaPlayer != null) {
            try {
                mediaPlayer.seekTo(i);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.ttm2.pl.OSPlayerClient", "seet", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    @Override // com.ss.ttm.player.MediaPlayerClient
    public void setDisplay(SurfaceHolder surfaceHolder) {
        android.media.MediaPlayer mediaPlayer = this.mPlayer;
        if (mediaPlayer == null) {
            return;
        }
        try {
            mediaPlayer.setDisplay(surfaceHolder);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.ttm2.pl.OSPlayerClient", "sedis1", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.ttm.player.MediaPlayerClient
    public void setLooping(boolean z) {
        android.media.MediaPlayer mediaPlayer = this.mPlayer;
        if (mediaPlayer != null) {
            try {
                mediaPlayer.setLooping(z);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.ttm2.pl.OSPlayerClient", "setLooping", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    @Override // com.ss.ttm.player.MediaPlayerClient
    public void setOnBufferingUpdateListener(final MediaPlayer.OnBufferingUpdateListener onBufferingUpdateListener) {
        this.mOnBufferingUpdateListener = onBufferingUpdateListener;
        android.media.MediaPlayer mediaPlayer = this.mPlayer;
        if (mediaPlayer != null) {
            final MediaPlayer mediaPlayer2 = this.mWrapper;
            mediaPlayer.setOnBufferingUpdateListener(new MediaPlayer.OnBufferingUpdateListener(onBufferingUpdateListener, mediaPlayer2) { // from class: X.1GtT
                public final MediaPlayer.OnBufferingUpdateListener a;
                public final com.ss.ttm.player.MediaPlayer b;

                {
                    this.b = mediaPlayer2;
                    this.a = onBufferingUpdateListener;
                }

                @Override // android.media.MediaPlayer.OnBufferingUpdateListener
                public final void onBufferingUpdate(android.media.MediaPlayer mediaPlayer3, int i) {
                    this.a.onBufferingUpdate(this.b, i);
                }
            });
        }
    }

    @Override // com.ss.ttm.player.MediaPlayerClient
    public void setOnCompletionListener(final MediaPlayer.OnCompletionListener onCompletionListener) {
        this.mOnCompletionListener = onCompletionListener;
        android.media.MediaPlayer mediaPlayer = this.mPlayer;
        if (mediaPlayer != null) {
            final MediaPlayer mediaPlayer2 = this.mWrapper;
            mediaPlayer.setOnCompletionListener(new MediaPlayer.OnCompletionListener(onCompletionListener, mediaPlayer2) { // from class: X.1GtU
                public final MediaPlayer.OnCompletionListener a;
                public final com.ss.ttm.player.MediaPlayer b;

                @Override // android.media.MediaPlayer.OnCompletionListener
                public final void onCompletion(android.media.MediaPlayer mediaPlayer3) {
                    this.a.onCompletion(this.b);
                }

                {
                    this.b = mediaPlayer2;
                    this.a = onCompletionListener;
                }
            });
        }
    }

    @Override // com.ss.ttm.player.MediaPlayerClient
    public void setOnErrorListener(final MediaPlayer.OnErrorListener onErrorListener) {
        this.mOnErrorListener = onErrorListener;
        android.media.MediaPlayer mediaPlayer = this.mPlayer;
        if (mediaPlayer != null) {
            final MediaPlayer mediaPlayer2 = this.mWrapper;
            mediaPlayer.setOnErrorListener(new MediaPlayer.OnErrorListener(onErrorListener, mediaPlayer2) { // from class: X.1GtV
                public final MediaPlayer.OnErrorListener a;
                public final com.ss.ttm.player.MediaPlayer b;

                {
                    this.b = mediaPlayer2;
                    this.a = onErrorListener;
                }

                @Override // android.media.MediaPlayer.OnErrorListener
                public final boolean onError(android.media.MediaPlayer mediaPlayer3, int i, int i2) {
                    return this.a.onError(this.b, i, i2);
                }
            });
        }
    }

    @Override // com.ss.ttm.player.MediaPlayerClient
    public void setOnInfoListener(final MediaPlayer.OnInfoListener onInfoListener) {
        this.mOnInfoListener = onInfoListener;
        android.media.MediaPlayer mediaPlayer = this.mPlayer;
        if (mediaPlayer != null) {
            final MediaPlayer mediaPlayer2 = this.mWrapper;
            mediaPlayer.setOnInfoListener(new MediaPlayer.OnInfoListener(onInfoListener, mediaPlayer2) { // from class: X.1GtW
                public final MediaPlayer.OnInfoListener a;
                public final com.ss.ttm.player.MediaPlayer b;

                {
                    this.b = mediaPlayer2;
                    this.a = onInfoListener;
                }

                @Override // android.media.MediaPlayer.OnInfoListener
                public final boolean onInfo(android.media.MediaPlayer mediaPlayer3, int i, int i2) {
                    return this.a.onInfo(this.b, i, i2);
                }
            });
        }
    }

    @Override // com.ss.ttm.player.MediaPlayerClient
    public void setOnPreparedListener(final MediaPlayer.OnPreparedListener onPreparedListener) {
        this.mOnPreparedListener = onPreparedListener;
        android.media.MediaPlayer mediaPlayer = this.mPlayer;
        if (mediaPlayer != null) {
            final MediaPlayer mediaPlayer2 = this.mWrapper;
            mediaPlayer.setOnPreparedListener(new MediaPlayer.OnPreparedListener(onPreparedListener, mediaPlayer2) { // from class: X.1GtX
                public final MediaPlayer.OnPreparedListener a;
                public final com.ss.ttm.player.MediaPlayer b;

                @Override // android.media.MediaPlayer.OnPreparedListener
                public final void onPrepared(android.media.MediaPlayer mediaPlayer3) {
                    this.a.onPrepared(this.b);
                }

                {
                    this.a = onPreparedListener;
                    this.b = mediaPlayer2;
                }
            });
        }
    }

    @Override // com.ss.ttm.player.MediaPlayerClient
    public void setOnSeekCompleteListener(final MediaPlayer.OnSeekCompleteListener onSeekCompleteListener) {
        this.mOnSeekCompleteListener = onSeekCompleteListener;
        android.media.MediaPlayer mediaPlayer = this.mPlayer;
        if (mediaPlayer != null) {
            final MediaPlayer mediaPlayer2 = this.mWrapper;
            mediaPlayer.setOnSeekCompleteListener(new MediaPlayer.OnSeekCompleteListener(onSeekCompleteListener, mediaPlayer2) { // from class: X.1GtY
                public final MediaPlayer.OnSeekCompleteListener a;
                public final com.ss.ttm.player.MediaPlayer b;

                @Override // android.media.MediaPlayer.OnSeekCompleteListener
                public final void onSeekComplete(android.media.MediaPlayer mediaPlayer3) {
                    this.a.onSeekComplete(this.b);
                }

                {
                    this.a = onSeekCompleteListener;
                    this.b = mediaPlayer2;
                }
            });
        }
    }

    @Override // com.ss.ttm.player.MediaPlayerClient
    public void setScreenOnWhilePlaying(boolean z) {
        android.media.MediaPlayer mediaPlayer = this.mPlayer;
        if (mediaPlayer != null) {
            try {
                mediaPlayer.setScreenOnWhilePlaying(z);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.ttm2.pl.OSPlayerClient", "setScreenOnWhilePlaying", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    @Override // com.ss.ttm.player.MediaPlayerClient
    public void setDataSource(String str) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        this.mPlayer.setDataSource(str);
        _doSetVideoScalingMode();
    }

    @Override // com.ss.ttm.player.MediaPlayerClient
    public void setPlaybackParams(PlaybackParams playbackParams) {
        android.media.PlaybackParams playbackParams2 = new android.media.PlaybackParams();
        float speed = playbackParams.getSpeed();
        if (speed > 0.0f) {
            playbackParams2.setSpeed(speed);
        }
        int audioFallbackMode = playbackParams.getAudioFallbackMode();
        if (audioFallbackMode >= 0) {
            playbackParams2.setAudioFallbackMode(audioFallbackMode);
        }
        float pitch = playbackParams.getPitch();
        if (pitch > 0.0f) {
            playbackParams2.setPitch(pitch);
        }
        android.media.MediaPlayer mediaPlayer = this.mPlayer;
        if (mediaPlayer != null) {
            try {
                mediaPlayer.setPlaybackParams(playbackParams2);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.ttm2.pl.OSPlayerClient", "sepla11p", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    @Override // com.ss.ttm.player.MediaPlayerClient
    public void setSurfaceTimeOut(Surface surface, int i) {
        setSurface(surface);
    }

    @Override // com.ss.ttm.player.MediaPlayerClient
    public void setWakeMode(Context context, int i) {
        this.mPlayer.setWakeMode(context, i);
    }

    @Override // com.ss.ttm.player.MediaPlayerClient
    public void setDataSource(Context context, Uri uri) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        this.mPlayer.setDataSource(context, uri);
        _doSetVideoScalingMode();
    }

    public static final synchronized OSPlayerClient create(MediaPlayer mediaPlayer, Context context) {
        OSPlayerClient oSPlayerClient;
        oSPlayerClient = new OSPlayerClient();
        oSPlayerClient.mPlayer = new android.media.MediaPlayer();
        oSPlayerClient.mWrapper = mediaPlayer;
        return oSPlayerClient;
    }

    @Override // com.ss.ttm.player.MediaPlayerClient
    public void setVolume(float f, float f2) {
        android.media.MediaPlayer mediaPlayer = this.mPlayer;
        if (mediaPlayer != null) {
            try {
                mediaPlayer.setVolume(f, f2);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.ttm2.pl.OSPlayerClient", "sevo", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    @Override // com.ss.ttm.player.MediaPlayerClient
    public void seekTo(int i, int i2) throws IllegalStateException {
        android.media.MediaPlayer mediaPlayer = this.mPlayer;
        if (mediaPlayer != null) {
            try {
                mediaPlayer.seekTo(i);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.ttm2.pl.OSPlayerClient", "seet", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    @Override // com.ss.ttm.player.MediaPlayerClient
    public void setDataSource(Context context, Uri uri, Map<String, String> map) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        this.mPlayer.setDataSource(context, uri, map);
        _doSetVideoScalingMode();
    }

    @Override // com.ss.ttm.player.MediaPlayerClient
    public void setDataSource(FileDescriptor fileDescriptor, long j, long j2) throws IllegalStateException, IOException, IllegalArgumentException {
        this.mPlayer.setDataSource(fileDescriptor, j, j2);
        _doSetVideoScalingMode();
    }
}
