package com.bytedance.android.livesdk.player.surfacecontrol;

import X.C0ZOY;
import X.C0ZY0;
import X.C0ZY6;
import X.C0ZY7;
import X.C0ZYP;
import X.C0ZZ2;
import X.C903550ZPy;
import X.C905480ZXj;
import X.C905510ZXm;
import X.C905570ZXs;
import X.C905620ZXx;
import X.InterfaceC903120ZOh;
import X.RunnableC905630ZXy;
import Y.AObjectS78S0200000_22;
import android.hardware.HardwareBuffer;
import android.os.Build;
import android.view.Surface;
import android.view.SurfaceControl;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.player.api.IPlayerFeature;
import com.bytedance.android.livesdk.player.LivePlayerClient;
import com.bytedance.android.livesdk.player.LivePlayerService;
import com.bytedance.android.livesdk.player.PlayerEventHub;
import com.bytedance.android.livesdk.player.PlayerLoggerNextLiveData;
import com.bytedance.android.livesdk.player.api.ITTLivePlayer;
import com.bytedance.android.livesdk.player.surfacecontrol.SurfaceControlCompat;
import com.bytedance.android.livesdk.player.surfacecontrol.SurfaceControlRender;
import com.bytedance.android.livesdk.player.surfacecontrol.SurfaceControlRenderManager;
import com.bytedance.android.livesdkapi.host.ILivePlayerHostService;
import com.bytedance.android.livesdkapi.player.ISetSurfaceInterceptor;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerExtraRenderController;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.android.livesdkapi.view.SurfaceRenderView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes16.dex */
public final class SurfaceControlRenderManager extends C0ZY7 {
    public final WeakReference<LivePlayerClient> a;
    public final C0ZY6 b;
    public boolean c;
    public final C905620ZXx d;
    public boolean e;
    public C905570ZXs f;
    public Pair<Integer, Integer> g;
    public final C0ZYP h;

    public final class NormalSurfaceSmoothSolution extends C0ZY6 {
        public volatile SurfaceControlRender LIZ;
        public final C0ZY0 LIZIZ;
        public C0ZY0 LIZJ;
        public final RunnableC905630ZXy LIZLLL;
        public final AObjectS78S0200000_22 LJ;
        public boolean LJFF;

        @Override // X.C0ZY6
        public final SurfaceControl LIZ() {
            return null;
        }

        @Override // X.C0ZY6
        public final void LIZJ() {
        }

        @Override // X.C0ZY6
        public final void LJII(int i, int i2) {
        }

        @Override // X.C0ZY6
        public final boolean LIZIZ() {
            if (this.LIZ != null) {
                return true;
            }
            return false;
        }

        @Override // X.C0ZY6
        public final void LJ() {
            SurfaceControlRender surfaceControlRender = this.LIZ;
            if (surfaceControlRender != null) {
                surfaceControlRender.LIZJ();
            }
        }

        @Override // X.C0ZY6
        public final void LJFF() {
            SurfaceControlRenderManager.this.LJIILIIL("onSurfaceViewAttach:");
            LJI();
        }

        @Override // X.C0ZY6
        public final boolean LJI() {
            IRenderView iRenderViewLIZ;
            IRenderView iRenderViewLIZ2;
            Surface surface;
            Surface actualPlayerSurface;
            C905480ZXj playerContext;
            ITTLivePlayer iTTLivePlayer;
            Object objLIZ;
            SurfaceView surfaceView;
            C905480ZXj playerContext2;
            C905480ZXj playerContext3;
            ITTLivePlayer iTTLivePlayer2;
            SurfaceRenderView surfaceRenderView;
            SurfaceHolder surfaceHolder;
            C905480ZXj playerContext4;
            C905480ZXj playerContext5;
            IRenderView iRenderViewLIZ3;
            View selfView;
            C905480ZXj playerContext6;
            IRenderView iRenderViewLIZ4;
            View selfView2;
            IRoomEventHub eventHub;
            MutableLiveData<Boolean> surfaceReadyFirstFrameRender;
            IRoomEventHub eventHub2;
            MutableLiveData<Boolean> surfaceReadyFirstFrameRender2;
            C905480ZXj playerContext7;
            ITTLivePlayer iTTLivePlayer3;
            Object objLIZ2;
            SurfaceView surfaceView2;
            C905480ZXj playerContext8;
            C905480ZXj playerContext9;
            ITTLivePlayer iTTLivePlayer4;
            C905480ZXj playerContext10;
            LivePlayerClient livePlayerClient = SurfaceControlRenderManager.this.a.get();
            if (livePlayerClient != null && livePlayerClient.isTextureRender()) {
                return false;
            }
            LivePlayerClient livePlayerClient2 = SurfaceControlRenderManager.this.a.get();
            SurfaceHolder holder = null;
            if (livePlayerClient2 != null && (playerContext10 = livePlayerClient2.getPlayerContext()) != null) {
                iRenderViewLIZ = playerContext10.LIZ();
            } else {
                iRenderViewLIZ = null;
            }
            if (iRenderViewLIZ instanceof SurfaceRenderView) {
                if (this.LIZ != null) {
                    SurfaceControlRenderManager surfaceControlRenderManager = SurfaceControlRenderManager.this;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("resetSurface1: ");
                    sb.append(this.LJFF);
                    surfaceControlRenderManager.LJIILIIL(StringBuilderCache.release(sb));
                    if (!this.LJFF) {
                        LivePlayerClient livePlayerClient3 = SurfaceControlRenderManager.this.a.get();
                        if (livePlayerClient3 != null && (playerContext9 = livePlayerClient3.getPlayerContext()) != null && (iTTLivePlayer4 = playerContext9.f2671m) != null) {
                            iTTLivePlayer4.setSetSurfaceInterceptor(null);
                        }
                        LivePlayerClient livePlayerClient4 = SurfaceControlRenderManager.this.a.get();
                        if (livePlayerClient4 != null && (playerContext7 = livePlayerClient4.getPlayerContext()) != null && (iTTLivePlayer3 = playerContext7.f2671m) != null) {
                            LivePlayerClient livePlayerClient5 = SurfaceControlRenderManager.this.a.get();
                            if (livePlayerClient5 != null && (playerContext8 = livePlayerClient5.getPlayerContext()) != null) {
                                objLIZ2 = playerContext8.LIZ();
                            } else {
                                objLIZ2 = null;
                            }
                            if ((objLIZ2 instanceof SurfaceRenderView) && (surfaceView2 = (SurfaceView) objLIZ2) != null) {
                                holder = surfaceView2.getHolder();
                            }
                            iTTLivePlayer3.o0(holder, true);
                        }
                        LivePlayerClient livePlayerClient6 = SurfaceControlRenderManager.this.a.get();
                        if (livePlayerClient6 != null && (eventHub2 = livePlayerClient6.getEventHub()) != null && (surfaceReadyFirstFrameRender2 = eventHub2.getSurfaceReadyFirstFrameRender()) != null) {
                            surfaceReadyFirstFrameRender2.removeObserver(this.LJ);
                        }
                        LivePlayerClient livePlayerClient7 = SurfaceControlRenderManager.this.a.get();
                        if (livePlayerClient7 != null && (eventHub = livePlayerClient7.getEventHub()) != null && (surfaceReadyFirstFrameRender = eventHub.getSurfaceReadyFirstFrameRender()) != null) {
                            surfaceReadyFirstFrameRender.observeForever(this.LJ);
                        }
                        LivePlayerClient livePlayerClient8 = SurfaceControlRenderManager.this.a.get();
                        if (livePlayerClient8 != null && (playerContext6 = livePlayerClient8.getPlayerContext()) != null && (iRenderViewLIZ4 = playerContext6.LIZ()) != null && (selfView2 = iRenderViewLIZ4.getSelfView()) != null) {
                            TimonTransmit.android_view_View_removeCallbacks(selfView2, this.LIZLLL);
                        }
                        LivePlayerClient livePlayerClient9 = SurfaceControlRenderManager.this.a.get();
                        if (livePlayerClient9 != null && (playerContext5 = livePlayerClient9.getPlayerContext()) != null && (iRenderViewLIZ3 = playerContext5.LIZ()) != null && (selfView = iRenderViewLIZ3.getSelfView()) != null) {
                            TimonTransmit.android_view_View_postDelayed(selfView, this.LIZLLL, SurfaceControlRenderManager.this.d.LJIIIIZZ());
                        }
                        this.LJFF = true;
                    }
                    return true;
                }
                LivePlayerClient livePlayerClient10 = SurfaceControlRenderManager.this.a.get();
                if (livePlayerClient10 != null && !livePlayerClient10.isTextureRender()) {
                    LivePlayerClient livePlayerClient11 = SurfaceControlRenderManager.this.a.get();
                    if (livePlayerClient11 != null && (playerContext4 = livePlayerClient11.getPlayerContext()) != null) {
                        iRenderViewLIZ2 = playerContext4.LIZ();
                    } else {
                        iRenderViewLIZ2 = null;
                    }
                    if ((iRenderViewLIZ2 instanceof SurfaceRenderView) && (surfaceRenderView = (SurfaceRenderView) iRenderViewLIZ2) != null && (surfaceHolder = surfaceRenderView.getSurfaceHolder()) != null) {
                        surface = surfaceHolder.getSurface();
                    } else {
                        surface = null;
                    }
                    LivePlayerClient livePlayerClient12 = SurfaceControlRenderManager.this.a.get();
                    if (livePlayerClient12 != null) {
                        actualPlayerSurface = livePlayerClient12.getActualPlayerSurface();
                    } else {
                        actualPlayerSurface = null;
                    }
                    if (!Intrinsics.areEqual(actualPlayerSurface, surface)) {
                        LivePlayerClient livePlayerClient13 = SurfaceControlRenderManager.this.a.get();
                        if (livePlayerClient13 != null && (playerContext3 = livePlayerClient13.getPlayerContext()) != null && (iTTLivePlayer2 = playerContext3.f2671m) != null) {
                            iTTLivePlayer2.setSetSurfaceInterceptor(null);
                        }
                        LivePlayerClient livePlayerClient14 = SurfaceControlRenderManager.this.a.get();
                        if (livePlayerClient14 != null && (playerContext = livePlayerClient14.getPlayerContext()) != null && (iTTLivePlayer = playerContext.f2671m) != null) {
                            LivePlayerClient livePlayerClient15 = SurfaceControlRenderManager.this.a.get();
                            if (livePlayerClient15 != null && (playerContext2 = livePlayerClient15.getPlayerContext()) != null) {
                                objLIZ = playerContext2.LIZ();
                            } else {
                                objLIZ = null;
                            }
                            if ((objLIZ instanceof SurfaceRenderView) && (surfaceView = (SurfaceView) objLIZ) != null) {
                                holder = surfaceView.getHolder();
                            }
                            iTTLivePlayer.o0(holder, false);
                        }
                        SurfaceControlRenderManager.this.LJIILIIL("resetSurface2:");
                    }
                }
            }
            return false;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [X.0ZXy] */
        public NormalSurfaceSmoothSolution() {
            this.LIZIZ = new C0ZY0(this, SurfaceControlRenderManager.this);
            this.LIZLLL = new Runnable() { // from class: X.0ZXy
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    LivePlayerClient livePlayerClient;
                    int i;
                    IRoomEventHub eventHub;
                    MutableLiveData<Boolean> surfaceReadyFirstFrameRender;
                    if (this.a.LIZ != null) {
                        SurfaceControlRenderManager.NormalSurfaceSmoothSolution normalSurfaceSmoothSolution = this.a;
                        SurfaceControlRenderManager surfaceControlRenderManager = surfaceControlRenderManager;
                        normalSurfaceSmoothSolution.LIZIZ.run();
                        surfaceControlRenderManager.LJIILIIL("doubleRender force release");
                        LivePlayerClient livePlayerClient2 = surfaceControlRenderManager.a.get();
                        if (livePlayerClient2 != null) {
                            livePlayerClient2.registerPlayerFeature(IPlayerFeature.LIZ.featureIntValue("smooth_enter_force_render", 1, 2));
                        }
                        LivePlayerClient livePlayerClient3 = surfaceControlRenderManager.a.get();
                        if (livePlayerClient3 != null && (eventHub = livePlayerClient3.getEventHub()) != null && (surfaceReadyFirstFrameRender = eventHub.getSurfaceReadyFirstFrameRender()) != null) {
                            surfaceReadyFirstFrameRender.removeObserver(normalSurfaceSmoothSolution.LJ);
                        }
                        if (surfaceControlRenderManager.d.LJ() && (livePlayerClient = surfaceControlRenderManager.a.get()) != null) {
                            String strLIZIZ = C905510ZXm.LIZIZ(livePlayerClient, C905510ZXm.LIZ(livePlayerClient), "hwb_e");
                            IPlayerFeature.Companion companion = IPlayerFeature.LIZ;
                            SurfaceControlRender surfaceControlRender = normalSurfaceSmoothSolution.LIZ;
                            int i2 = 0;
                            if (surfaceControlRender != null) {
                                i = surfaceControlRender.LJIIIIZZ;
                            } else {
                                i = 0;
                            }
                            livePlayerClient.registerPlayerFeature(companion.featureIntValue("hwb_e_render_count", 0, i));
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("HWBExceptionReporter: ");
                            sb.append(strLIZIZ);
                            sb.append(" renderCount:");
                            SurfaceControlRender surfaceControlRender2 = normalSurfaceSmoothSolution.LIZ;
                            if (surfaceControlRender2 != null) {
                                i2 = surfaceControlRender2.LJIIIIZZ;
                            }
                            sb.append(i2);
                            surfaceControlRenderManager.LJIILIIL(StringBuilderCache.release(sb));
                        }
                    }
                }
            };
            this.LJ = new AObjectS78S0200000_22(SurfaceControlRenderManager.this, this, 6);
        }

        @Override // X.C0ZY6
        public final boolean LJIIIIZZ(SurfaceHolder surfaceHolder) throws SecurityException {
            Object objLIZ;
            ISetSurfaceInterceptor.MODE modeLIZ;
            C905480ZXj playerContext;
            ITTLivePlayer iTTLivePlayer;
            C905480ZXj playerContext2;
            ITTLivePlayer iTTLivePlayer2;
            LivePlayerClient livePlayerClient;
            LivePlayerClient livePlayerClient2;
            LivePlayerClient livePlayerClient3;
            ILivePlayerExtraRenderController iLivePlayerExtraRenderControllerExtraRenderController;
            LivePlayerClient livePlayerClient4;
            C0ZOY c0zoyGameExtraRenderController;
            LivePlayerClient livePlayerClient5;
            InterfaceC903120ZOh interfaceC903120ZOhMultiRenderController;
            int iIntValue;
            int iIntValue2;
            SurfaceControlRender surfaceControlRender;
            IRoomEventHub eventHub;
            MutableLiveData<Boolean> surfaceReadyFirstFrameRender;
            int iIntValue3;
            int iIntValue4;
            Pair<Integer, Integer> videoSize;
            Pair<Integer, Integer> videoSize2;
            Pair<Integer, Integer> videoSize3;
            Pair<Integer, Integer> videoSize4;
            C905480ZXj playerContext3;
            ITTLivePlayer iTTLivePlayer3;
            ISetSurfaceInterceptor iSetSurfaceInterceptorW;
            C905480ZXj playerContext4;
            LivePlayerClient livePlayerClient6 = SurfaceControlRenderManager.this.a.get();
            if ((livePlayerClient6 != null && livePlayerClient6.isTextureRender()) || surfaceHolder == null) {
                return false;
            }
            LivePlayerClient livePlayerClient7 = SurfaceControlRenderManager.this.a.get();
            if (livePlayerClient7 != null) {
                livePlayerClient7.getPlayerContext();
            }
            LivePlayerClient livePlayerClient8 = SurfaceControlRenderManager.this.a.get();
            SurfaceControlRender surfaceControlRender2 = null;
            if (livePlayerClient8 != null && (playerContext4 = livePlayerClient8.getPlayerContext()) != null) {
                objLIZ = playerContext4.LIZ();
            } else {
                objLIZ = null;
            }
            Intrinsics.checkNotNull(objLIZ, "null cannot be cast to non-null type com.bytedance.android.livesdkapi.view.SurfaceRenderView");
            SurfaceView surfaceView = (SurfaceView) objLIZ;
            LivePlayerClient livePlayerClient9 = SurfaceControlRenderManager.this.a.get();
            if (livePlayerClient9 != null && (playerContext3 = livePlayerClient9.getPlayerContext()) != null && (iTTLivePlayer3 = playerContext3.f2671m) != null && (iSetSurfaceInterceptorW = iTTLivePlayer3.W()) != null) {
                LivePlayerClient livePlayerClient10 = SurfaceControlRenderManager.this.a.get();
                Intrinsics.checkNotNull(livePlayerClient10);
                modeLIZ = iSetSurfaceInterceptorW.LIZ(livePlayerClient10);
            } else {
                modeLIZ = null;
            }
            if (modeLIZ == ISetSurfaceInterceptor.MODE.ADD) {
                SurfaceControlRenderManager surfaceControlRenderManager = SurfaceControlRenderManager.this;
                if (surfaceControlRenderManager.c && (livePlayerClient = surfaceControlRenderManager.a.get()) != null && !livePlayerClient.isTextureRender() && (livePlayerClient2 = SurfaceControlRenderManager.this.a.get()) != null && !livePlayerClient2.isVrLive() && (livePlayerClient3 = SurfaceControlRenderManager.this.a.get()) != null && (iLivePlayerExtraRenderControllerExtraRenderController = livePlayerClient3.extraRenderController()) != null && !iLivePlayerExtraRenderControllerExtraRenderController.isEnable() && (livePlayerClient4 = SurfaceControlRenderManager.this.a.get()) != null && (c0zoyGameExtraRenderController = livePlayerClient4.gameExtraRenderController()) != null && !c0zoyGameExtraRenderController.isEnable() && (livePlayerClient5 = SurfaceControlRenderManager.this.a.get()) != null && (interfaceC903120ZOhMultiRenderController = livePlayerClient5.multiRenderController()) != null && !interfaceC903120ZOhMultiRenderController.isEnable()) {
                    if (this.LIZ == null) {
                        LivePlayerClient livePlayerClient11 = SurfaceControlRenderManager.this.a.get();
                        if (livePlayerClient11 != null && (videoSize4 = livePlayerClient11.getVideoSize()) != null) {
                            iIntValue = videoSize4.getFirst().intValue();
                        } else {
                            iIntValue = 1;
                        }
                        LivePlayerClient livePlayerClient12 = SurfaceControlRenderManager.this.a.get();
                        if (livePlayerClient12 != null && (videoSize3 = livePlayerClient12.getVideoSize()) != null) {
                            iIntValue2 = videoSize3.getSecond().intValue();
                        } else {
                            iIntValue2 = 1;
                        }
                        if (iIntValue > 0 && iIntValue2 > 0) {
                            surfaceControlRender = new SurfaceControlRender();
                            SurfaceControl.Builder opaque = new SurfaceControl.Builder().setName("live-double-layer").setBufferSize(iIntValue, iIntValue2).setOpaque(false);
                            Intrinsics.checkNotNullExpressionValue(opaque, "setOpaque(...)");
                            surfaceControlRender.LIZ = new SurfaceControlCompat(opaque);
                        } else {
                            surfaceControlRender = null;
                        }
                        if (surfaceControlRender != null) {
                            SurfaceControlRenderManager surfaceControlRenderManager2 = SurfaceControlRenderManager.this;
                            surfaceControlRender.LIZLLL = 2;
                            LivePlayerClient livePlayerClient13 = surfaceControlRenderManager2.a.get();
                            if (livePlayerClient13 != null && (videoSize2 = livePlayerClient13.getVideoSize()) != null) {
                                iIntValue3 = videoSize2.getFirst().intValue();
                            } else {
                                iIntValue3 = 1;
                            }
                            LivePlayerClient livePlayerClient14 = surfaceControlRenderManager2.a.get();
                            if (livePlayerClient14 != null && (videoSize = livePlayerClient14.getVideoSize()) != null) {
                                iIntValue4 = videoSize.getSecond().intValue();
                            } else {
                                iIntValue4 = 1;
                            }
                            surfaceControlRender.LIZLLL(iIntValue3, iIntValue4);
                            surfaceControlRender.LJ(surfaceView);
                            surfaceControlRender2 = surfaceControlRender;
                        }
                        this.LIZ = surfaceControlRender2;
                        SurfaceControlRenderManager.this.LJIILL();
                        SurfaceControlRenderManager.this.LJIILIIL("updateRenderView createDoubleRender:");
                        LivePlayerClient livePlayerClient15 = SurfaceControlRenderManager.this.a.get();
                        if (livePlayerClient15 != null) {
                            livePlayerClient15.registerPlayerFeature(IPlayerFeature.LIZ.featureIntValue("use_hwb_dbr", 1, 2));
                        }
                        LivePlayerClient livePlayerClient16 = SurfaceControlRenderManager.this.a.get();
                        if (livePlayerClient16 != null && (eventHub = livePlayerClient16.getEventHub()) != null && (surfaceReadyFirstFrameRender = eventHub.getSurfaceReadyFirstFrameRender()) != null) {
                            surfaceReadyFirstFrameRender.removeObserver(this.LJ);
                        }
                        return true;
                    }
                } else {
                    LivePlayerClient livePlayerClient17 = SurfaceControlRenderManager.this.a.get();
                    if (livePlayerClient17 != null && !livePlayerClient17.isTextureRender()) {
                        LivePlayerClient livePlayerClient18 = SurfaceControlRenderManager.this.a.get();
                        if (livePlayerClient18 != null && (playerContext2 = livePlayerClient18.getPlayerContext()) != null && (iTTLivePlayer2 = playerContext2.f2671m) != null) {
                            iTTLivePlayer2.setSetSurfaceInterceptor(null);
                        }
                        LivePlayerClient livePlayerClient19 = SurfaceControlRenderManager.this.a.get();
                        if (livePlayerClient19 != null && (playerContext = livePlayerClient19.getPlayerContext()) != null && (iTTLivePlayer = playerContext.f2671m) != null) {
                            iTTLivePlayer.o0(surfaceHolder, false);
                        }
                    }
                }
            }
            return false;
        }

        @Override // X.C0ZY6
        public final boolean LIZLLL(HardwareBuffer hardwareBuffer, int[] roi, int i) {
            int i2;
            C905480ZXj playerContext;
            IRenderView iRenderViewLIZ;
            View selfView;
            LivePlayerClient livePlayerClient;
            C905480ZXj playerContext2;
            IRenderView iRenderViewLIZ2;
            View selfView2;
            Intrinsics.checkNotNullParameter(hardwareBuffer, "hardwareBuffer");
            Intrinsics.checkNotNullParameter(roi, "roi");
            if (roi.length >= 4) {
                SurfaceControlRenderManager surfaceControlRenderManager = SurfaceControlRenderManager.this;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onHWBDrawFrame: ");
                sb.append(hardwareBuffer);
                sb.append(' ');
                sb.append(i);
                sb.append(' ');
                SurfaceControlRender surfaceControlRender = this.LIZ;
                if (surfaceControlRender != null) {
                    i2 = surfaceControlRender.LJIIIIZZ;
                } else {
                    i2 = 0;
                }
                sb.append(i2);
                surfaceControlRenderManager.LJIILJJIL(StringBuilderCache.release(sb));
                SurfaceControlRender surfaceControlRender2 = this.LIZ;
                if (surfaceControlRender2 != null) {
                    int i3 = roi[2];
                    int i4 = roi[3];
                    if (Build.VERSION.SDK_INT >= 33 && surfaceControlRender2.LIZ != null) {
                        synchronized (surfaceControlRender2.LJIIJ) {
                            SurfaceControlCompat surfaceControlCompat = surfaceControlRender2.LIZ;
                            if (surfaceControlCompat != null) {
                                SurfaceControlCompat.Transaction transaction = surfaceControlRender2.LJII;
                                transaction.LIZJ(surfaceControlCompat, hardwareBuffer);
                                if (surfaceControlRender2.LJIIIZ != i) {
                                    transaction.LJ(surfaceControlCompat, SurfaceControlRender.LIZIZ(i));
                                    surfaceControlRender2.LJIIIZ = i;
                                }
                                transaction.LIZ();
                                surfaceControlRender2.LIZLLL(i3, i4);
                                surfaceControlRender2.LJIIIIZZ++;
                            }
                        }
                    }
                }
                SurfaceControlRender surfaceControlRender3 = this.LIZ;
                if (surfaceControlRender3 != null && surfaceControlRender3.LJIIIIZZ == SurfaceControlRenderManager.this.d.LJIIJ() && (livePlayerClient = SurfaceControlRenderManager.this.a.get()) != null && (playerContext2 = livePlayerClient.getPlayerContext()) != null && (iRenderViewLIZ2 = playerContext2.LIZ()) != null && (selfView2 = iRenderViewLIZ2.getSelfView()) != null) {
                    final SurfaceControlRenderManager surfaceControlRenderManager2 = SurfaceControlRenderManager.this;
                    TimonTransmit.android_view_View_post(selfView2, new Runnable() { // from class: X.0ZY2
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C905480ZXj playerContext3;
                            PlayerEventHub playerEventHub;
                            PlayerLoggerNextLiveData<Boolean> playerLoggerNextLiveData;
                            LivePlayerClient livePlayerClient2 = surfaceControlRenderManager2.a.get();
                            if (livePlayerClient2 != null && (playerContext3 = livePlayerClient2.getPlayerContext()) != null && (playerEventHub = playerContext3.f) != null && (playerLoggerNextLiveData = playerEventHub.LJIIZILJ) != null) {
                                playerLoggerNextLiveData.LIZ(Boolean.TRUE, "SurfaceControlRenderManager");
                            }
                        }
                    });
                }
                if (this.LIZJ != null) {
                    LivePlayerClient livePlayerClient2 = SurfaceControlRenderManager.this.a.get();
                    if (livePlayerClient2 != null && (playerContext = livePlayerClient2.getPlayerContext()) != null && (iRenderViewLIZ = playerContext.LIZ()) != null && (selfView = iRenderViewLIZ.getSelfView()) != null) {
                        TimonTransmit.android_view_View_removeCallbacks(selfView, this.LIZLLL);
                    }
                    C903550ZPy.LJ(0L, true, false, new ALambdaS853S0100000_22(this.LIZJ, 446), 5);
                    this.LIZJ = null;
                }
            }
            if (this.LIZ != null) {
                return true;
            }
            return false;
        }
    }

    @Override // X.C0ZY7, X.InterfaceC905580ZXt
    public final void onRelease() {
        C0ZY6 c0zy6 = this.b;
        if (c0zy6 != null) {
            c0zy6.LJ();
        }
        this.c = false;
        this.f = null;
        this.g = null;
    }

    public final void LJIILL() {
        C905480ZXj playerContext;
        ITTLivePlayer iTTLivePlayer;
        if (!this.d.LIZLLL()) {
            this.c = false;
        }
        LivePlayerClient livePlayerClient = this.a.get();
        if (livePlayerClient != null && (playerContext = livePlayerClient.getPlayerContext()) != null && (iTTLivePlayer = playerContext.f2671m) != null) {
            iTTLivePlayer.a0(1);
        }
    }

    @Override // X.C0ZY7, X.InterfaceC905580ZXt
    public final void onFirstFrame() {
        ILivePlayerHostService iLivePlayerHostServiceHostService;
        LivePlayerClient livePlayerClient;
        LJIILL();
        if (this.d.LJI() && (iLivePlayerHostServiceHostService = LivePlayerService.INSTANCE.hostService()) != null && iLivePlayerHostServiceHostService.isLocalTest() && (livePlayerClient = this.a.get()) != null) {
            String strLIZIZ = C905510ZXm.LIZIZ(livePlayerClient, C905510ZXm.LIZ(livePlayerClient), "");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onFirstFrame judgeAndReport: ");
            sb.append(strLIZIZ);
            LJIILIIL(StringBuilderCache.release(sb));
        }
    }

    @Override // X.C0ZY7, X.InterfaceC905580ZXt
    public final void LJIIJ(IRenderView iRenderView) {
        C0ZY6 c0zy6 = this.b;
        if (c0zy6 != null) {
            c0zy6.LIZJ();
        }
    }

    public final void LJIILIIL(String msg) {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SurfaceControlRender:");
        sb.append(msg);
        sb.append(" client_code:");
        LivePlayerClient livePlayerClient = this.a.get();
        if (livePlayerClient != null) {
            numValueOf = Integer.valueOf(livePlayerClient.hashCode());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        C0ZZ2.LJI(StringBuilderCache.release(sb));
    }

    @Override // X.C0ZY7, X.InterfaceC905580ZXt
    public final void LIZIZ(Pair<Integer, Integer> size) {
        IRoomEventHub eventHub;
        MutableLiveData<Boolean> firstFrame;
        Pair<Integer, Integer> pair;
        Intrinsics.checkNotNullParameter(size, "size");
        Pair<Integer, Integer> pair2 = this.g;
        if (pair2 != null && size.getFirst().intValue() == pair2.getFirst().intValue() && (pair = this.g) != null && size.getSecond().intValue() == pair.getSecond().intValue()) {
            return;
        }
        C0ZY6 c0zy6 = this.b;
        if (c0zy6 != null) {
            c0zy6.LJII(size.getFirst().intValue(), size.getSecond().intValue());
        }
        LivePlayerClient livePlayerClient = this.a.get();
        if (livePlayerClient != null && (eventHub = livePlayerClient.getEventHub()) != null && (firstFrame = eventHub.getFirstFrame()) != null && Intrinsics.areEqual(firstFrame.getValue(), Boolean.TRUE)) {
            LJIILL();
        }
        this.g = size;
    }

    public final void LJIILJJIL(String msg) {
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(msg);
        sb.append(" hashcode:");
        sb.append(hashCode());
        sb.append(" textruerender:");
        LivePlayerClient livePlayerClient = this.a.get();
        String identifier = null;
        if (livePlayerClient != null) {
            boolValueOf = Boolean.valueOf(livePlayerClient.isTextureRender());
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        sb.append(" roomId:");
        LivePlayerClient livePlayerClient2 = this.a.get();
        if (livePlayerClient2 != null) {
            identifier = livePlayerClient2.getIdentifier();
        }
        sb.append(identifier);
        StringBuilderCache.release(sb);
    }

    @Override // X.C0ZY7, X.InterfaceC905580ZXt
    public void onStallEvent(int i) {
        C0ZY6 c0zy6;
        super.onStallEvent(i);
        if ((i == 2001 || i == 2002) && this.c && (((c0zy6 = this.b) == null || !c0zy6.LIZIZ()) && !this.d.LIZLLL())) {
            LJIILL();
        }
        if (this.d.LIZJ()) {
            if (i != 1001) {
                if (i == 1002) {
                    this.e = false;
                }
            } else {
                this.e = true;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onStallEvent ");
        sb.append(i);
        LJIILJJIL(StringBuilderCache.release(sb));
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0037 A[PHI: r3
      0x0037: PHI (r3v3 int) = (r3v1 int), (r3v1 int), (r3v1 int), (r3v0 int), (r3v0 int), (r3v0 int) binds: [B:42:0x009e, B:37:0x0090, B:39:0x0094, B:22:0x0065, B:33:0x0085, B:10:0x0035] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0087  */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0ZYP] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public SurfaceControlRenderManager(java.lang.ref.WeakReference<com.bytedance.android.livesdk.player.LivePlayerClient> r6) {
        /*
            r5 = this;
            java.lang.String r0 = "playerClient"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            r5.<init>()
            r5.a = r6
            com.bytedance.android.livesdk.player.LivePlayerService r1 = com.bytedance.android.livesdk.player.LivePlayerService.INSTANCE
            java.lang.Class<X.0ZXx> r0 = X.C905620ZXx.class
            java.lang.Object r4 = r1.getConfig(r0)
            X.0ZXx r4 = (X.C905620ZXx) r4
            r5.d = r4
            boolean r0 = r4.LIZIZ()
            if (r0 == 0) goto L4d
            java.lang.Object r0 = r6.get()
            com.bytedance.android.livesdk.player.LivePlayerClient r0 = (com.bytedance.android.livesdk.player.LivePlayerClient) r0
            r3 = 0
            if (r0 == 0) goto L28
            r0.addEventListener(r5, r3)
        L28:
            java.lang.Object r0 = r6.get()
            com.bytedance.android.livesdk.player.LivePlayerClient r0 = (com.bytedance.android.livesdk.player.LivePlayerClient) r0
            r2 = 1
            if (r0 == 0) goto L55
            boolean r0 = r0.isVrLive()
            if (r0 != r2) goto L55
        L37:
            r0 = 0
        L38:
            r5.b = r0
            java.lang.Object r4 = r6.get()
            com.bytedance.android.livesdk.player.LivePlayerClient r4 = (com.bytedance.android.livesdk.player.LivePlayerClient) r4
            if (r4 == 0) goto L4d
            com.bytedance.android.live.player.api.IPlayerFeature$Companion r1 = com.bytedance.android.live.player.api.IPlayerFeature.LIZ
            java.lang.String r0 = "enable_hwb_dbr"
            com.bytedance.android.live.player.api.IPlayerFeature r0 = r1.featureIntValue(r0, r2, r3)
            r4.registerPlayerFeature(r0)
        L4d:
            X.0ZYP r0 = new X.0ZYP
            r0.<init>()
            r5.h = r0
            return
        L55:
            java.util.List r0 = r4.LIZ()
            if (r0 == 0) goto L87
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L87
            java.util.List r1 = r4.LIZ()
            if (r1 == 0) goto L37
            java.lang.Object r0 = r6.get()
            com.bytedance.android.livesdk.player.LivePlayerClient r0 = (com.bytedance.android.livesdk.player.LivePlayerClient) r0
            if (r0 == 0) goto L7f
            X.0ZPw r0 = r0.context()
            if (r0 == 0) goto L7f
            X.0ZP4 r0 = r0.LIZIZ
            if (r0 == 0) goto L7f
            java.lang.String r0 = r0.LIZ()
            if (r0 != 0) goto L81
        L7f:
            java.lang.String r0 = "undefined"
        L81:
            boolean r0 = r1.contains(r0)
            if (r0 != r2) goto L37
        L87:
            int r3 = r4.LJIIJJI()
            r1 = 33
            if (r3 == r2) goto L9c
            r0 = 2
            if (r3 != r0) goto L37
            int r0 = android.os.Build.VERSION.SDK_INT
            if (r0 < r1) goto L37
            com.bytedance.android.livesdk.player.surfacecontrol.SurfaceControlRenderManager$NormalSurfaceSmoothSolution r0 = new com.bytedance.android.livesdk.player.surfacecontrol.SurfaceControlRenderManager$NormalSurfaceSmoothSolution
            r0.<init>()
            goto L38
        L9c:
            int r0 = android.os.Build.VERSION.SDK_INT
            if (r0 < r1) goto L37
            X.0ZXz r0 = new X.0ZXz
            r0.<init>(r5)
            goto L38
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.player.surfacecontrol.SurfaceControlRenderManager.<init>(java.lang.ref.WeakReference):void");
    }

    @Override // X.C0ZY7, X.InterfaceC905580ZXt
    public final void LIZJ(HardwareBuffer hardwareBuffer, int[] roi, int i) {
        C905480ZXj playerContext;
        ITTLivePlayer iTTLivePlayer;
        Intrinsics.checkNotNullParameter(hardwareBuffer, "hardwareBuffer");
        Intrinsics.checkNotNullParameter(roi, "roi");
        C0ZY6 c0zy6 = this.b;
        boolean z = false;
        if (c0zy6 == null || !c0zy6.LIZLLL(hardwareBuffer, roi, i)) {
            LivePlayerClient livePlayerClient = this.a.get();
            if (livePlayerClient != null && (playerContext = livePlayerClient.getPlayerContext()) != null && (iTTLivePlayer = playerContext.f2671m) != null) {
                iTTLivePlayer.a0(0);
            }
            LJIILJJIL("onHWBDrawFrame closeHardwareBufferOutput");
        }
        boolean z2 = true;
        if (!this.c && i >= 65536 && this.d.LJIIIZ()) {
            if ((130023424 & i) == 12582912) {
                z = true;
            }
            z2 = z;
        }
        this.c = z2;
        if (z2 && this.f == null && this.d.LIZLLL()) {
            this.f = C905510ZXm.LIZ(this.a.get());
        }
    }
}
