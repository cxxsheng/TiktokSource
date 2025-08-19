package com.ss.android.ugc.aweme.music.core.player;

import X.C14IU;
import X.C14IY;
import X.C14IZ;
import X.InterfaceC20284914Iq;
import X.InterfaceC20285014Ir;
import android.os.SystemClock;
import android.view.Surface;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.music.core.player.MusicPlayerManager;
import com.ss.android.ugc.aweme.music.utils.ThreadUtilsKt;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.thread.ThreadPoolOptions;
import com.ss.android.ugc.aweme.thread.ThreadPoolType;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.texturerender.VideoSurface;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.VideoEngineListener;
import com.ss.ttvideoengine.utils.Error;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class MusicPlayerManager {
    public static final MusicPlayerManager LIZ = new MusicPlayerManager();
    public static TTVideoEngine LIZIZ;
    public static final ExecutorService LIZJ;
    public static final TransmitHandler LIZLLL;
    public static final AtomicInteger LJ;
    public static InterfaceC20284914Iq LJFF;
    public static InterfaceC20285014Ir LJI;
    public static C14IU LJII;
    public static final C14IY LJIIIIZZ;
    public static final C14IZ LJIIIZ;

    public static void LIZIZ() {
        ThreadUtilsKt.LIZ(LIZJ, AFLambdaS338S0000000_40.get$arr$(669));
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [X.14IZ] */
    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "MusicPlayerManager_<clinit>_mMainHandler");
        LIZLLL = transmitHandler;
        LJ = new AtomicInteger(0);
        ExecutorService executorServiceCreateExecutor = ThreadPoolHelper.createExecutor(ThreadPoolOptions.newBuilder(ThreadPoolType.SERIAL).build());
        Intrinsics.checkNotNull(executorServiceCreateExecutor, "null cannot be cast to non-null type java.util.concurrent.ExecutorService");
        LIZJ = executorServiceCreateExecutor;
        LJIIIIZZ = C14IY.a;
        LJIIIZ = new VideoEngineListener() { // from class: X.14IZ
            @Override // com.ss.ttvideoengine.VideoEngineListener
            public final void onBufferingUpdate(TTVideoEngine tTVideoEngine, int i) {
            }

            @Override // com.ss.ttvideoengine.VideoEngineListener
            public final /* synthetic */ void onFirstAVSyncFrame(TTVideoEngine tTVideoEngine) {
                VideoEngineListener.CC.$default$onFirstAVSyncFrame(this, tTVideoEngine);
            }

            @Override // com.ss.ttvideoengine.VideoEngineListener
            public final void onPrepare(TTVideoEngine tTVideoEngine) {
            }

            @Override // com.ss.ttvideoengine.VideoEngineListener
            public final /* synthetic */ void onRefreshSurface(TTVideoEngine tTVideoEngine) {
                VideoEngineListener.CC.$default$onRefreshSurface(this, tTVideoEngine);
            }

            @Override // com.ss.ttvideoengine.VideoEngineListener
            public final /* synthetic */ int onSetSurface(TTVideoEngine tTVideoEngine, VideoSurface videoSurface, Surface surface) {
                return VideoEngineListener.CC.$default$onSetSurface(this, tTVideoEngine, videoSurface, surface);
            }

            @Override // com.ss.ttvideoengine.VideoEngineListener
            public final void onStreamChanged(TTVideoEngine tTVideoEngine, int i) {
            }

            @Override // com.ss.ttvideoengine.VideoEngineListener
            public final /* synthetic */ void onVideoSecondFrame(TTVideoEngine tTVideoEngine) {
                VideoEngineListener.CC.$default$onVideoSecondFrame(this, tTVideoEngine);
            }

            @Override // com.ss.ttvideoengine.VideoEngineListener
            public final void onVideoSizeChanged(TTVideoEngine tTVideoEngine, int i, int i2) {
            }

            @Override // com.ss.ttvideoengine.VideoEngineListener
            public final void onVideoStatusException(int i) {
            }

            @Override // com.ss.ttvideoengine.VideoEngineListener
            public final void onCompletion(TTVideoEngine tTVideoEngine) {
                MusicPlayerManager musicPlayerManager = MusicPlayerManager.LIZ;
                MusicPlayerManager.LIZ(new Runnable() { // from class: X.14Ic
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        InterfaceC20284914Iq interfaceC20284914Iq = MusicPlayerManager.LJFF;
                        if (interfaceC20284914Iq != null) {
                            interfaceC20284914Iq.LIZ();
                        }
                        C14IU c14iu = MusicPlayerManager.LJII;
                        if (c14iu != null) {
                            c14iu.onPlayCompleted();
                        }
                    }
                });
            }

            @Override // com.ss.ttvideoengine.VideoEngineListener
            public final void onPrepared(TTVideoEngine tTVideoEngine) {
                MusicPlayerManager musicPlayerManager = MusicPlayerManager.LIZ;
                MusicPlayerManager.LIZ(new Runnable() { // from class: X.14Ij
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C14IU c14iu = MusicPlayerManager.LJII;
                        if (c14iu != null) {
                            c14iu.onPrepared();
                        }
                    }
                });
            }

            @Override // com.ss.ttvideoengine.VideoEngineListener
            public final void onError(final Error error) {
                MusicPlayerManager musicPlayerManager = MusicPlayerManager.LIZ;
                MusicPlayerManager.LIZ(new Runnable() { // from class: X.14Ia
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C14IU c14iu = MusicPlayerManager.LJII;
                        if (c14iu != null) {
                            c14iu.LJJIZ(0, error);
                        }
                        MusicPlayerManager.LIZ.LIZJ(false);
                    }
                });
            }

            @Override // com.ss.ttvideoengine.VideoEngineListener
            public void onRenderStart(TTVideoEngine tTVideoEngine) {
                if (tTVideoEngine != null) {
                    final int duration = tTVideoEngine.getDuration();
                    MusicPlayerManager musicPlayerManager = MusicPlayerManager.LIZ;
                    MusicPlayerManager.LIZ(new Runnable() { // from class: X.14Ib
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            InterfaceC20285014Ir interfaceC20285014Ir = MusicPlayerManager.LJI;
                            if (interfaceC20285014Ir != null) {
                                interfaceC20285014Ir.LIZ(duration);
                            }
                            C14IU c14iu = MusicPlayerManager.LJII;
                            if (c14iu != null) {
                                c14iu.LJJIL(duration);
                            }
                        }
                    });
                }
            }

            @Override // com.ss.ttvideoengine.VideoEngineListener
            public void onPlaybackStateChanged(TTVideoEngine tTVideoEngine, int i) {
                MusicPlayerManager musicPlayerManager = MusicPlayerManager.LIZ;
                boolean z = true;
                if (i != 1) {
                    z = false;
                }
                musicPlayerManager.LIZJ(z);
            }

            @Override // com.ss.ttvideoengine.VideoEngineListener
            public void onLoadStateChanged(TTVideoEngine tTVideoEngine, int i) {
                if (i != 1) {
                    if (i != 2) {
                        if (i == 3) {
                            C14IU c14iu = MusicPlayerManager.LJII;
                            if (c14iu != null) {
                                c14iu.LJJIZ(458753, null);
                            }
                            MusicPlayerManager.LIZ.LIZJ(false);
                            return;
                        }
                        return;
                    }
                    C14IU c14iu2 = MusicPlayerManager.LJII;
                    if (c14iu2 != null) {
                        c14iu2.LJJII();
                    }
                    InterfaceC20285014Ir interfaceC20285014Ir = MusicPlayerManager.LJI;
                    if (interfaceC20285014Ir instanceof InterfaceC20284514Im) {
                        Intrinsics.checkNotNull(interfaceC20285014Ir, "null cannot be cast to non-null type com.ss.android.ugc.music_legacy.interfaces.OnPlayListenerPlus");
                        ((InterfaceC20284514Im) interfaceC20285014Ir).LJJII();
                    }
                    MusicPlayerManager.LIZ.LIZJ(false);
                    return;
                }
                C14IU c14iu3 = MusicPlayerManager.LJII;
                if (c14iu3 != null) {
                    c14iu3.LJJIFFI();
                }
                InterfaceC20285014Ir interfaceC20285014Ir2 = MusicPlayerManager.LJI;
                if (interfaceC20285014Ir2 instanceof InterfaceC20284514Im) {
                    Intrinsics.checkNotNull(interfaceC20285014Ir2, "null cannot be cast to non-null type com.ss.android.ugc.music_legacy.interfaces.OnPlayListenerPlus");
                    ((InterfaceC20284514Im) interfaceC20285014Ir2).LJJIFFI();
                }
                MusicPlayerManager.LIZ.LIZJ(true);
            }
        };
    }

    public static void LIZ(Runnable runnable) {
        if (ThreadMethodProxy.currentThread() == ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            runnable.run();
        } else {
            LIZLLL.post(runnable);
        }
    }

    public final void LIZJ(boolean z) {
        TransmitHandler transmitHandler = LIZLLL;
        C14IY c14iy = LJIIIIZZ;
        QmiHandler.removeCallbacks2(transmitHandler, c14iy);
        if (z) {
            transmitHandler.postAtTime(c14iy, this, SystemClock.uptimeMillis() + 100);
        }
    }
}
