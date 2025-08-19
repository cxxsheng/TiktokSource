package com.bytedance.sonic.canvas.video;

import X.C1792090wcu;
import android.graphics.SurfaceTexture;
import android.media.MediaMetadataRetriever;
import android.view.Surface;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sonic.base.SonicApp;
import com.bytedance.sonic.canvas.video.SonicPlayerContext;
import com.bytedance.sonic.canvas.video.SonicPlayerService;
import java.io.IOException;
import java.util.HashMap;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class SonicPlayerContext {
    public static final Companion LJ = new Companion();
    public final SonicPlayerService.SonicPlayer LIZ;
    public SurfaceTexture LIZIZ;
    public Surface LIZJ;
    public int LIZLLL;

    @JvmStatic
    public static final SonicPlayerContext createPlayerContext(SonicApp sonicApp) {
        return LJ.createPlayerContext(sonicApp);
    }

    public final native void nativeExecuteMediaCallback(int i, int i2, int i3, long j, int i4, String str);

    private final int getRotation() {
        return this.LIZLLL;
    }

    private final int getDuration() {
        return this.LIZ.getDuration();
    }

    private final int getHeight() {
        return this.LIZ.getVideoHeight();
    }

    private final int getWidth() {
        return this.LIZ.getVideoWidth();
    }

    private final void updatePreview() {
        SurfaceTexture surfaceTexture = this.LIZIZ;
        if (surfaceTexture != null) {
            surfaceTexture.updateTexImage();
        }
    }

    public final int getCurrentPosition() {
        return this.LIZ.getCurrentPosition();
    }

    private final void pause() {
        C1792090wcu.LIZIZ("SonicPlayerContext", "pause play");
        this.LIZ.pause();
    }

    private final void resume() {
        C1792090wcu.LIZIZ("SonicPlayerContext", "resume play");
        this.LIZ.play();
    }

    private final void stop() {
        C1792090wcu.LIZIZ("SonicPlayerContext", "stop play");
        this.LIZ.stop();
    }

    private final void dispose() {
        this.LIZ.release();
        Surface surface = this.LIZJ;
        if (surface != null) {
            surface.release();
        }
        SurfaceTexture surfaceTexture = this.LIZIZ;
        if (surfaceTexture != null) {
            surfaceTexture.release();
        }
        C1792090wcu.LIZIZ("SonicPlayerContext", "PlayerContext disposed");
    }

    private final void setLooping(boolean z) {
        this.LIZ.setLooping(z);
    }

    private final void setVolume(float f) {
        this.LIZ.setVolume(f, f);
    }

    public SonicPlayerContext(SonicPlayerService.SonicPlayer player) {
        Intrinsics.checkNotNullParameter(player, "player");
        this.LIZ = player;
    }

    public static final class Companion {
        @JvmStatic
        public final SonicPlayerContext createPlayerContext(SonicApp sonicApp) {
            Intrinsics.checkNotNullParameter(sonicApp, "sonicApp");
            return new SonicPlayerContext(((SonicPlayerService) sonicApp.getService(SonicPlayerService.class)).createPlayer());
        }
    }

    private final void play(int i) {
        this.LIZIZ = new SurfaceTexture(i);
        Surface surface = new Surface(this.LIZIZ);
        this.LIZJ = surface;
        SonicPlayerService.SonicPlayer sonicPlayer = this.LIZ;
        Intrinsics.checkNotNull(surface);
        sonicPlayer.setSurface(surface);
        this.LIZ.play();
        C1792090wcu.LIZIZ("SonicPlayerContext", "start play");
    }

    private final void seekTo(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("seek to ");
        sb.append(i);
        sb.append(", duration = ");
        sb.append(getDuration());
        C1792090wcu.LIZIZ("SonicPlayerContext", StringBuilderCache.release(sb));
        this.LIZ.seekTo(i);
    }

    private final void setDataSource(final String str, final long j) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("set data source: ");
        sb.append(str);
        C1792090wcu.LIZIZ("SonicPlayerContext", StringBuilderCache.release(sb));
        this.LIZ.setListener(new SonicPlayerService.SonicPlayer.SonicPlayerListener() { // from class: X.0wdM
            @Override // com.bytedance.sonic.canvas.video.SonicPlayerService.SonicPlayer.SonicPlayerListener
            public final void onCompletion(SonicPlayerService.SonicPlayer player) {
                Intrinsics.checkNotNullParameter(player, "player");
                this.LIZ.nativeExecuteMediaCallback(0, 0, 0, j, 3, "");
            }

            @Override // com.bytedance.sonic.canvas.video.SonicPlayerService.SonicPlayer.SonicPlayerListener
            public final void onRenderStart(SonicPlayerService.SonicPlayer player) {
                Intrinsics.checkNotNullParameter(player, "player");
                C1792090wcu.LIZIZ("SonicPlayerContext", "onRenderStart: Render can start");
                this.LIZ.nativeExecuteMediaCallback(player.getVideoWidth(), player.getVideoHeight(), 0, j, 1, "");
            }

            @Override // com.bytedance.sonic.canvas.video.SonicPlayerService.SonicPlayer.SonicPlayerListener
            public final void LIZ(SonicPlayerService.SonicPlayer player) {
                Intrinsics.checkNotNullParameter(player, "player");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Seeked, current position = ");
                sb2.append(this.LIZ.getCurrentPosition());
                C1792090wcu.LIZIZ("SonicPlayerContext", StringBuilderCache.release(sb2));
                this.LIZ.nativeExecuteMediaCallback(0, 0, 0, j, 4, "");
            }

            @Override // com.bytedance.sonic.canvas.video.SonicPlayerService.SonicPlayer.SonicPlayerListener
            public final void onPrepared(SonicPlayerService.SonicPlayer player) throws IOException {
                int i;
                String strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata;
                Intrinsics.checkNotNullParameter(player, "player");
                SonicPlayerContext sonicPlayerContext = this.LIZ;
                SonicPlayerContext.Companion companion = SonicPlayerContext.LJ;
                String str2 = str;
                companion.getClass();
                MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                try {
                    try {
                        mediaMetadataRetriever.setDataSource(str2, new HashMap());
                        strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata(mediaMetadataRetriever, 24);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.son4.can1.vi.SonicPlayerContext$Companion", "getVideoRotation", "java/lang/Exception", ProfileManager.VERSION);
                        C1792090wcu.LIZ("SonicPlayerContext", "getVideoRotation MediaMetaDataRetriever exception " + e);
                    }
                    if (strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata != null) {
                        i = Integer.parseInt(strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata);
                    } else {
                        i = 0;
                    }
                    mediaMetadataRetriever.release();
                    sonicPlayerContext.LIZLLL = i;
                    this.LIZ.nativeExecuteMediaCallback(player.getVideoWidth(), player.getVideoHeight(), this.LIZ.LIZLLL, j, 0, "");
                } catch (Throwable th) {
                    mediaMetadataRetriever.release();
                    throw th;
                }
            }

            @Override // com.bytedance.sonic.canvas.video.SonicPlayerService.SonicPlayer.SonicPlayerListener
            public final boolean onError(SonicPlayerService.SonicPlayer player, Error error) {
                Intrinsics.checkNotNullParameter(player, "player");
                Intrinsics.checkNotNullParameter(error, "error");
                player.setListener(null);
                player.release();
                String message = error.getMessage();
                if (message == null) {
                    message = "";
                }
                C1792090wcu.LIZ("SonicPlayerContext", message);
                this.LIZ.nativeExecuteMediaCallback(0, 0, 0, j, 2, message);
                return true;
            }
        });
        this.LIZ.setDataSource(str);
        this.LIZ.prepare();
    }
}
