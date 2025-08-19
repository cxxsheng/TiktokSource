package com.lynx.canvas.player;

import android.content.Context;
import android.os.Looper;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.lynx.canvas.KryptonApp;
import com.lynx.canvas.KryptonVideoPlayer;
import com.lynx.canvas.SurfaceTextureWrapper;
import com.lynx.canvas.player.PlayerContext;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;

/* loaded from: classes30.dex */
public class PlayerContext implements KryptonVideoPlayer.Listener {
    public KryptonVideoPlayer LIZ;
    public long LIZIZ;
    public final KryptonApp LIZJ;
    public final Context LJFF;
    public Looper LJI;
    public Map<String, String> LJII;
    public volatile boolean LJ = false;
    public double LIZLLL = 0.0d;

    public static native void nativeNotifyPlayerState(long j, int i, int[] iArr, String str);

    public double getCurrentTime() {
        KryptonVideoPlayer kryptonVideoPlayer = this.LIZ;
        if (kryptonVideoPlayer == null) {
            return 0.0d;
        }
        return kryptonVideoPlayer.getCurrentTime();
    }

    public boolean getLoop() {
        KryptonVideoPlayer kryptonVideoPlayer = this.LIZ;
        if (kryptonVideoPlayer == null) {
            return false;
        }
        return kryptonVideoPlayer.getLooping();
    }

    public void pause() {
        KryptonVideoPlayer kryptonVideoPlayer = this.LIZ;
        if (kryptonVideoPlayer != null && kryptonVideoPlayer.isPlaying()) {
            this.LIZ.pause();
        }
    }

    public void play() {
        KryptonVideoPlayer kryptonVideoPlayer = this.LIZ;
        if (kryptonVideoPlayer == null) {
            return;
        }
        kryptonVideoPlayer.play();
    }

    public void release() {
        KryptonVideoPlayer kryptonVideoPlayer = this.LIZ;
        if (kryptonVideoPlayer != null) {
            kryptonVideoPlayer.setListener(null);
            this.LIZ.release();
            this.LIZ = null;
        }
        this.LIZIZ = 0L;
    }

    @Override // com.lynx.canvas.KryptonVideoPlayer.Listener
    public final void onCompletion(KryptonVideoPlayer kryptonVideoPlayer) {
        LIZ(1, null);
    }

    @Override // com.lynx.canvas.KryptonVideoPlayer.Listener
    public final void onPaused(KryptonVideoPlayer kryptonVideoPlayer) {
        LIZ(6, null);
    }

    @Override // com.lynx.canvas.KryptonVideoPlayer.Listener
    public final void onRenderStart(KryptonVideoPlayer kryptonVideoPlayer) {
        LIZ(3, null);
    }

    @Override // com.lynx.canvas.KryptonVideoPlayer.Listener
    public final void onSeekComplete(KryptonVideoPlayer kryptonVideoPlayer) {
        LIZ(4, null);
    }

    @Override // com.lynx.canvas.KryptonVideoPlayer.Listener
    public final void onStartPlay(KryptonVideoPlayer kryptonVideoPlayer) {
        LIZ(5, null);
    }

    @Override // com.lynx.canvas.KryptonVideoPlayer.Listener
    public final void onPrepared(KryptonVideoPlayer kryptonVideoPlayer) {
        this.LJ = true;
        LIZ(0, null);
    }

    public void setLoop(boolean z) {
        KryptonVideoPlayer kryptonVideoPlayer = this.LIZ;
        if (kryptonVideoPlayer == null) {
            return;
        }
        kryptonVideoPlayer.setLooping(z);
    }

    public void setVolume(double d) {
        KryptonVideoPlayer kryptonVideoPlayer = this.LIZ;
        if (kryptonVideoPlayer == null) {
            return;
        }
        kryptonVideoPlayer.setVolume(d);
    }

    public void setupSurface(SurfaceTextureWrapper surfaceTextureWrapper) {
        this.LIZ.setSurface(surfaceTextureWrapper.getSurface());
    }

    public void setCurrentTime(double d) {
        if (this.LIZ != null && this.LJ) {
            this.LIZ.setCurrentTime(d);
        } else {
            this.LIZLLL = d;
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(12:4|(3:6|(1:8)(1:21)|9)(1:22)|10|(2:12|(8:19|18|46|23|(2:27|(2:29|32))|33|(1:35)(2:41|(1:43))|36)(1:16))(1:20)|17|18|46|23|(3:25|27|(0))|33|(0)(0)|36) */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x008a, code lost:
    
        r3 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x008b, code lost:
    
        r1 = com.bytedance.memoryx.StringBuilderCache.get();
        r1.append("checkTTEngineHardwareDecodeDisabled error ");
        r1.append(r3.toString());
        com.lynx.canvas.KryptonLLog.w("PlayerContext", com.bytedance.memoryx.StringBuilderCache.release(r1));
     */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0089  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00ed  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void load(java.lang.String r8) {
        /*
            Method dump skipped, instructions count: 287
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.lynx.canvas.player.PlayerContext.load(java.lang.String):void");
    }

    public final void LIZ(final int i, final String str) {
        TransmitHandler transmitHandler = new TransmitHandler(this.LJI);
        QmiHandler.setName2(transmitHandler, "PlayerContext_callbackOnThreadTriggerLoad");
        transmitHandler.post(new Runnable() { // from class: X.0wdQ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                int[] iArr = new int[0];
                if (i == 0) {
                    PlayerContext playerContext = this.c;
                    if (playerContext.LIZ != null) {
                        double d = playerContext.LIZLLL;
                        if (d != 0.0d) {
                            playerContext.setCurrentTime(d);
                        }
                        iArr = new int[]{this.c.LIZ.getVideoWidth(), this.c.LIZ.getVideoHeight(), this.c.LIZ.getDuration(), this.c.LIZ.getRotation()};
                    }
                }
                long j = this.c.LIZIZ;
                if (j != 0) {
                    PlayerContext.nativeNotifyPlayerState(j, i, iArr, str);
                }
            }
        });
    }

    @Override // com.lynx.canvas.KryptonVideoPlayer.Listener
    public final boolean onError(KryptonVideoPlayer kryptonVideoPlayer, Object obj) {
        if (obj != null) {
            LIZ(2, obj.toString());
            return false;
        }
        LIZ(2, "Internal error");
        return false;
    }

    public static PlayerContext create(long j, KryptonApp kryptonApp, Object obj) {
        return new PlayerContext(j, kryptonApp, (Map) obj);
    }

    public PlayerContext(long j, KryptonApp kryptonApp, Map<String, String> map) {
        this.LIZIZ = j;
        this.LIZJ = kryptonApp;
        this.LJFF = kryptonApp.LIZIZ;
        this.LJII = map;
    }
}
