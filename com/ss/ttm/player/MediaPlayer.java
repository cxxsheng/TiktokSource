package com.ss.ttm.player;

import X.C0IM5;
import X.C0IMC;
import X.C779030UaQ;
import android.content.Context;
import android.graphics.Bitmap;
import android.media.ImageReader;
import android.media.MediaFormat;
import android.media.MediaPlayer;
import android.net.Uri;
import android.os.Handler;
import android.view.Surface;
import android.view.SurfaceHolder;
import java.io.FileDescriptor;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes4.dex */
public interface MediaPlayer {
    public static final int MEDIA_PLAYER_OPTION_ABR_STREAM_INFO = 147;
    public static final int MEDIA_PLAYER_OPTION_APPID = 512;
    public static final int MEDIA_PLAYER_OPTION_CODECPOOL_RESPONSE = 1331;
    public static final int MEDIA_PLAYER_OPTION_ENABLE_EXPIRED_LICENSE = 514;
    public static final int MEDIA_PLAYER_OPTION_HTTP_LOAD_PER_PERCENT = 18;
    public static final int MEDIA_PLAYER_OPTION_HTTP_RECONNECT = 7;
    public static final int MEDIA_PLAYER_OPTION_HTTP_TIMEOUT = 9;
    public static final int MEDIA_PLAYER_OPTION_LICENSE_DIR = 510;
    public static final int MEDIA_PLAYER_OPTION_LICENSE_FILENAME = 511;
    public static final int MEDIA_PLAYER_OPTION_MODULE_ID = 513;
    public static final int MEDIA_PLAYER_OPTION_RTC_ENABLE_RTC_UNINIT_LOCK_FREE = 882;
    public static final int MEDIA_PLAYER_OPTION_USE_TARGET_WINDOW = 42001;
    public static final int[] MEDIA_PLAYER_SUPPORT_SAMPLERATES = C0IM5.LIZ;
    public static final int MEDIA_PLAYER_TEST_SURFACE_CHANGED_VALUE = 2;

    /* loaded from: classes48.dex */
    public interface OnBufferingUpdateListener {
        void onBufferingUpdate(MediaPlayer mediaPlayer, int i);
    }

    /* loaded from: classes48.dex */
    public interface OnCompletionListener {
        void onCompletion(MediaPlayer mediaPlayer);
    }

    /* loaded from: classes48.dex */
    public interface OnErrorListener {
        boolean onError(MediaPlayer mediaPlayer, int i, int i2);
    }

    /* loaded from: classes48.dex */
    public interface OnExternInfoListener {

        /* renamed from: com.ss.ttm.player.MediaPlayer$OnExternInfoListener$-CC, reason: invalid class name */
        /* loaded from: classes3.dex */
        public final /* synthetic */ class CC {
            public static void $default$onExternInfo2(OnExternInfoListener onExternInfoListener, MediaPlayer mediaPlayer, int i, int i2, String str) {
            }
        }

        void onExternInfo(MediaPlayer mediaPlayer, int i, String str);

        void onExternInfo2(MediaPlayer mediaPlayer, int i, int i2, String str);
    }

    /* loaded from: classes48.dex */
    public interface OnInfoListener {
        boolean onInfo(MediaPlayer mediaPlayer, int i, int i2);
    }

    /* loaded from: classes48.dex */
    public interface OnLogListener {
        void onLogInfo(MediaPlayer mediaPlayer, String str);
    }

    /* loaded from: classes48.dex */
    public interface OnPreparedListener {
        void onPrepared(MediaPlayer mediaPlayer);
    }

    public interface OnScreenshotListener {
        void onTakeScreenShotCompletion(Bitmap bitmap);
    }

    /* loaded from: classes48.dex */
    public interface OnSeekCompleteListener {
        void onSeekComplete(MediaPlayer mediaPlayer);
    }

    /* loaded from: classes48.dex */
    public interface OnVideoSizeChangedListener {
        void onVideoSizeChanged(MediaPlayer mediaPlayer, int i, int i2);
    }

    /* loaded from: classes48.dex */
    public interface onSARChangedListener {
        void onSARChanged(MediaPlayer mediaPlayer, int i, int i2);
    }

    void deselectTrack(int i);

    int getCurrentPosition();

    String getDataSource();

    int getDuration();

    float getFloatOption(int i, float f);

    int getIntOption(int i, int i2);

    long getLongOption(int i, long j);

    int getPlayerType();

    int getSelectedTrack(int i);

    String getStringOption(int i);

    TrackInfo[] getTrackInfo();

    int getVideoHeight();

    int getVideoType();

    int getVideoWidth();

    boolean isLooping();

    boolean isMute();

    boolean isOSPlayer();

    boolean isPlaying();

    void mouseEvent(int i, int i2, int i3);

    void pause();

    void preDemux();

    void prepare();

    void prepareAsync();

    void prevClose();

    void release();

    void releaseAsync();

    void reset();

    void rotateCamera(float f, float f2);

    void seekTo(int i);

    void selectTrack(int i);

    void setCacheFile(String str, int i);

    void setDataSource(Context context, Uri uri);

    void setDataSource(Context context, Uri uri, Map<String, String> map);

    void setDataSource(IMediaDataSource iMediaDataSource);

    void setDataSource(FileDescriptor fileDescriptor, long j, long j2);

    void setDataSource(String str);

    void setDisplay(SurfaceHolder surfaceHolder);

    int setFloatOption(int i, float f);

    void setFloatOptionArray(int[] iArr, float[] fArr);

    void setIntOption(int i, int i2);

    void setIntOptionArray(int[] iArr, int[] iArr2);

    void setIsMute(boolean z);

    long setLongOption(int i, long j);

    void setLongOptionArray(int[] iArr, long[] jArr);

    void setLooping(boolean z);

    void setMediaTransport(MediaTransport mediaTransport);

    void setOnBufferingUpdateListener(OnBufferingUpdateListener onBufferingUpdateListener);

    void setOnCompletionListener(OnCompletionListener onCompletionListener);

    void setOnErrorListener(OnErrorListener onErrorListener);

    void setOnExternInfoListener(OnExternInfoListener onExternInfoListener);

    void setOnImageAvailableListener(ImageReader.OnImageAvailableListener onImageAvailableListener, Handler handler);

    void setOnInfoListener(OnInfoListener onInfoListener);

    void setOnLogListener(OnLogListener onLogListener);

    void setOnPreparedListener(OnPreparedListener onPreparedListener);

    void setOnSARChangedListener(onSARChangedListener onsarchangedlistener);

    void setOnSeekCompleteListener(OnSeekCompleteListener onSeekCompleteListener);

    void setOnVideoSizeChangedListener(OnVideoSizeChangedListener onVideoSizeChangedListener);

    void setPanoVideoControlModel(int i);

    void setPlaybackParams(PlaybackParams playbackParams);

    void setScreenOnWhilePlaying(boolean z);

    void setStringOption(int i, String str);

    void setStringOptionArray(int[] iArr, String[] strArr);

    void setSurface(Surface surface);

    void setSurfaceTimeOut(Surface surface, int i);

    void setTraitObject(int i, TraitObject traitObject);

    void setVolume(float f, float f2);

    void setWakeMode(Context context, int i);

    void setWindowClient(C0IMC c0imc);

    void start();

    void stop();

    void switchStream(int i, int i2);

    void takeScreenshot(OnScreenshotListener onScreenshotListener);

    /* loaded from: classes48.dex */
    public static class TrackInfo {
        public C779030UaQ mFormat;
        public String mLanguage;
        public int mStreamType;

        public C779030UaQ getFormat() {
            return this.mFormat;
        }

        public String getLanguage() {
            return this.mLanguage;
        }

        public int getTrackType() {
            return this.mStreamType;
        }

        public TrackInfo(MediaPlayer.TrackInfo trackInfo) {
            this.mStreamType = trackInfo.getTrackType();
            this.mLanguage = trackInfo.getLanguage();
            int i = this.mStreamType;
            C779030UaQ c779030UaQ = null;
            if (i == 2) {
                MediaFormat format = trackInfo.getFormat();
                if (format != null) {
                    int integer = format.getInteger("track-id");
                    int integer2 = format.getInteger("sample-rate");
                    int integer3 = format.getInteger("channel-count");
                    c779030UaQ = new C779030UaQ();
                    c779030UaQ.LIZ(integer, "track-id");
                    c779030UaQ.LIZ(integer2, "sample-rate");
                    c779030UaQ.LIZ(integer3, "channel-count");
                }
                this.mFormat = c779030UaQ;
                return;
            }
            if (i == 1) {
                MediaFormat format2 = trackInfo.getFormat();
                if (format2 != null) {
                    int integer4 = format2.getInteger("track-id");
                    int integer5 = format2.getInteger("width");
                    int integer6 = format2.getInteger("height");
                    int integer7 = format2.getInteger("bitrate");
                    c779030UaQ = new C779030UaQ();
                    c779030UaQ.LIZ(integer4, "track-id");
                    c779030UaQ.LIZ(integer5, "width");
                    c779030UaQ.LIZ(integer6, "height");
                    c779030UaQ.LIZ(integer7, "bitrate");
                }
                this.mFormat = c779030UaQ;
                return;
            }
            if (i != 4) {
                return;
            }
            MediaFormat format3 = trackInfo.getFormat();
            if (format3 != null) {
                int integer8 = format3.getInteger("track-id");
                String string = format3.getString("language");
                c779030UaQ = new C779030UaQ();
                c779030UaQ.LIZ(integer8, "track-id");
                ((HashMap) c779030UaQ.LIZ).put("language", string);
            }
            this.mFormat = c779030UaQ;
        }

        public TrackInfo(int i, C779030UaQ c779030UaQ) {
            this.mFormat = c779030UaQ;
            if (i == 1) {
                this.mStreamType = 2;
            } else if (i == 0) {
                this.mStreamType = 1;
            } else if (i == 2) {
                this.mStreamType = 4;
            }
            this.mLanguage = "zh-cn";
        }
    }

    /* renamed from: com.ss.ttm.player.MediaPlayer$-CC, reason: invalid class name */
    /* loaded from: classes50.dex */
    public final /* synthetic */ class CC {
        public static void $default$preDemux(MediaPlayer mediaPlayer) {
        }

        public static void $default$setFloatOptionArray(MediaPlayer mediaPlayer, int[] iArr, float[] fArr) {
        }

        public static void $default$setIntOptionArray(MediaPlayer mediaPlayer, int[] iArr, int[] iArr2) {
        }

        public static void $default$setLongOptionArray(MediaPlayer mediaPlayer, int[] iArr, long[] jArr) {
        }

        public static void $default$setOnImageAvailableListener(MediaPlayer mediaPlayer, ImageReader.OnImageAvailableListener onImageAvailableListener, Handler handler) {
        }

        public static void $default$setStringOptionArray(MediaPlayer mediaPlayer, int[] iArr, String[] strArr) {
        }

        public static void $default$setSurfaceTimeOut(MediaPlayer mediaPlayer, Surface surface, int i) {
        }

        public static void $default$setTraitObject(MediaPlayer mediaPlayer, int i, TraitObject traitObject) {
        }

        public static void $default$setWindowClient(MediaPlayer mediaPlayer, C0IMC c0imc) {
            throw new RuntimeException("Not implements");
        }
    }
}
