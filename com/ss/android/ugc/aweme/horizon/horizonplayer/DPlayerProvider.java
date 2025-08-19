package com.ss.android.ugc.aweme.horizon.horizonplayer;

import X.C018F;
import X.InterfaceC1662220tFR;
import android.view.Surface;
import android.view.TextureView;
import android.view.View;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.bytedance.android.horizon.base.player.ext.IHorizonPlayerProvider;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.horizon.ab.HorizonWaitSurfaceToPlay;
import com.ss.android.ugc.aweme.horizon.horizonplayer.DHorizonPlayVideoManager;
import com.ss.android.ugc.aweme.horizon.horizonplayer.DHorizonPreRenderManager;
import com.ss.android.ugc.aweme.horizon.horizonplayer.DHorizonRetryManager;
import com.ss.android.ugc.aweme.horizon.horizonplayer.PreRenderType;
import com.ss.android.ugc.aweme.o.common.logger.DPlayerLogger;
import com.ss.android.ugc.aweme.o.oplayer.DPlayerScene;
import com.ss.android.ugc.aweme.o.oplayer.config.DClientConfig;
import com.ss.android.ugc.aweme.o.oplayer.experiment.DPlayerResumeCheckExp;
import com.ss.android.ugc.aweme.o.oplayer.experiment.FeedSlidesVideoPreRenderExp;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayerService;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolderImpl;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS391S0000000_33;
import kotlin.jvm.internal.AFLambdaS398S0000000_40;
import kotlin.jvm.internal.AFLambdaS467S0000000_53;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class DPlayerProvider implements IHorizonPlayerProvider {
    public static volatile DPlayerProvider LIZ;

    public static DPlayerProvider LIZ() {
        if (LIZ == null) {
            synchronized (DPlayerProvider.class) {
                if (LIZ == null) {
                    LIZ = new DPlayerProvider();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.android.horizon.base.player.ext.IHorizonPlayerProvider
    public final InterfaceC1662220tFR createPlayer() {
        if (!C018F.LIZ) {
            return null;
        }
        if (FeedSlidesVideoPreRenderExp.LIZ()) {
            return new InterfaceC1662220tFR() { // from class: X.13hE
                public final DHorizonRetryManager LIZ;
                public final DHorizonPreRenderManager LIZIZ;
                public final DHorizonPlayVideoManager LIZJ;

                @Override // X.InterfaceC1662220tFR
                public final void LJ(List<? extends InterfaceC20076613aD> list) {
                }

                @Override // X.InterfaceC1662220tFR
                public final void LJFF(List<? extends InterfaceC20076613aD> list) {
                }

                @Override // X.InterfaceC1662220tFR
                public final boolean LIZJ() {
                    return this.LIZJ.LIZIZ.getPlayer().LJLJJL();
                }

                @Override // X.InterfaceC1662220tFR
                public final ISimPlayer.IVideoInfoProvider LJI() {
                    return this.LIZJ.LIZIZ.getPlayer().getVideoInfoProvider();
                }

                @Override // X.InterfaceC1662220tFR
                public final ISimPlayer.IPlayState LJIILIIL() {
                    return this.LIZJ.LIZIZ.getPlayer().LLII();
                }

                @Override // X.InterfaceC1662220tFR
                public final long getCurrentPosition() {
                    return this.LIZJ.LIZIZ.getPlayer().getCurrentPosition();
                }

                @Override // X.InterfaceC1662220tFR
                public final boolean isLoading() {
                    return this.LIZJ.LIZIZ.getPlayer().LJJLIIIJJIZ();
                }

                @Override // X.InterfaceC1662220tFR
                public final boolean isPaused() {
                    return this.LIZJ.LIZIZ.getPlayer().LLD();
                }

                @Override // X.InterfaceC1662220tFR
                public final boolean isPlaying() {
                    return this.LIZJ.LIZIZ.getPlayer().LJJLIIIJL();
                }

                @Override // X.InterfaceC1662220tFR
                public final void mute() {
                    this.LIZJ.LIZIZ.getPlayer().mute();
                }

                @Override // X.InterfaceC1662220tFR
                public final void pause() {
                    this.LIZJ.LIZIZ.getPlayer().pause();
                }

                @Override // X.InterfaceC1662220tFR
                public final void resume() {
                    this.LIZJ.LIZIZ.getPlayer().resume();
                }

                @Override // X.InterfaceC1662220tFR
                public final void stop() {
                    this.LIZJ.LIZIZ.getPlayer().stop();
                }

                @Override // X.InterfaceC1662220tFR
                public final void unMute() {
                    this.LIZJ.LIZIZ.getPlayer().unMute();
                }

                @Override // X.InterfaceC1662220tFR
                public final void release() {
                    this.LIZ.getClass();
                    DHorizonPreRenderManager dHorizonPreRenderManager = this.LIZIZ;
                    dHorizonPreRenderManager.LIZLLL();
                    dHorizonPreRenderManager.LIZLLL.evictAll();
                    DHorizonPlayVideoManager dHorizonPlayVideoManager = this.LIZJ;
                    C20120413hH c20120413hH = dHorizonPlayVideoManager.LIZ;
                    c20120413hH.LJ = null;
                    c20120413hH.LJFF = null;
                    dHorizonPlayVideoManager.LJ.a = null;
                    dHorizonPlayVideoManager.LIZIZ.getPlayer().LLF();
                    dHorizonPlayVideoManager.LIZIZ.release();
                    if (dHorizonPlayVideoManager.LIZJ) {
                        Iterator<Map.Entry<View, String>> it = dHorizonPlayVideoManager.LIZ.LIZLLL.entrySet().iterator();
                        while (it.hasNext()) {
                            View key = it.next().getKey();
                            if (key instanceof TextureView) {
                                Object tag = key.getTag();
                                if (tag instanceof VideoSurfaceHolderImpl) {
                                    VideoSurfaceHolderImpl videoSurfaceHolderImpl = (VideoSurfaceHolderImpl) tag;
                                    videoSurfaceHolderImpl.release();
                                    videoSurfaceHolderImpl.LJII(dHorizonPlayVideoManager.LJFF);
                                }
                            } else if (key != null) {
                            }
                            ViewExtensionsKt.LJIIIZ(key);
                        }
                        dHorizonPlayVideoManager.LIZ.LIZLLL.clear();
                    }
                }

                {
                    boolean z = C018G.LIZ;
                    ISimPlayer iSimPlayerCreateSimPlayerFromBuilderV2 = ISimPlayerService.Companion.get().createSimPlayerFromBuilderV2(C20086313bm.LIZ(PlayerSettingCenter.INSTANCE.getSIM_PLAYER_BU_CONTAINER().getDefault()));
                    iSimPlayerCreateSimPlayerFromBuilderV2.getConfigSetter().setSdkReporterInfoFetcher(new C13SG());
                    DClientConfig.BuilderDSL builderDSL = new DClientConfig.BuilderDSL(DPlayerScene.HORIZON_PLAYER);
                    builderDSL.LJFF(new ALambdaS917S0100000_33(iSimPlayerCreateSimPlayerFromBuilderV2, 318));
                    builderDSL.LJI(AFLambdaS391S0000000_33.get$arr$(150));
                    builderDSL.LJIIIIZZ(AFLambdaS391S0000000_33.get$arr$(151));
                    builderDSL.LIZLLL(AFLambdaS398S0000000_40.get$arr$(72));
                    if (z) {
                        builderDSL.LJII(AFLambdaS467S0000000_53.get$arr$(2));
                    }
                    C20120413hH c20120413hH = new C20120413hH(C1684210tou.LIZLLL(builderDSL.LIZJ()));
                    this.LIZ = new DHorizonRetryManager(c20120413hH);
                    this.LIZIZ = new DHorizonPreRenderManager(c20120413hH);
                    this.LIZJ = new DHorizonPlayVideoManager(c20120413hH);
                }

                @Override // X.InterfaceC1662220tFR
                public final void LJIIIIZZ(C20180913r2 c20180913r2) {
                    this.LIZJ.LJ.a = c20180913r2;
                }

                @Override // X.InterfaceC1662220tFR
                public final void seek(float f) {
                    this.LIZJ.LIZIZ.getPlayer().seek(f);
                }

                @Override // X.InterfaceC1662220tFR
                public final void setSpeed(float f) {
                    this.LIZJ.LIZIZ.getPlayer().setSpeed(f);
                }

                @Override // X.InterfaceC1662220tFR
                public final void LIZ(InterfaceC20076613aD playRequest) {
                    VideoSurfaceHolderImpl videoSurfaceHolderImpl;
                    Intrinsics.checkNotNullParameter(playRequest, "playRequest");
                    DHorizonPlayVideoManager dHorizonPlayVideoManager = this.LIZJ;
                    dHorizonPlayVideoManager.getClass();
                    dHorizonPlayVideoManager.LIZ.LJ = playRequest;
                    if (!(playRequest instanceof C13TW)) {
                        DPlayerLogger.LIZLLL("多段容器使用非ClipPlayRequestWrapper起播");
                    }
                    dHorizonPlayVideoManager.LIZLLL = false;
                    if (((Boolean) FeedSlidesVideoPreRenderExp.LJFF.getValue()).booleanValue() && (videoSurfaceHolderImpl = dHorizonPlayVideoManager.LIZ.LJFF) != null && !videoSurfaceHolderImpl.isTextureAvailable()) {
                        dHorizonPlayVideoManager.LIZLLL = true;
                    } else {
                        dHorizonPlayVideoManager.LJ(playRequest);
                    }
                }

                @Override // X.InterfaceC1662220tFR
                public final void LIZIZ(InterfaceC20091213cZ host) {
                    ViewParent parent;
                    ViewParent parent2;
                    View view;
                    View view2;
                    Intrinsics.checkNotNullParameter(host, "host");
                    DHorizonPreRenderManager dHorizonPreRenderManager = this.LIZIZ;
                    dHorizonPreRenderManager.getClass();
                    VideoSurfaceHolderImpl videoSurfaceHolderImpl = dHorizonPreRenderManager.LIZ.LJFF;
                    if (videoSurfaceHolderImpl != null && (view2 = videoSurfaceHolderImpl.getView()) != null) {
                        parent = view2.getParent();
                    } else {
                        parent = null;
                    }
                    if (Intrinsics.areEqual(parent, host.getPlayViewContainer())) {
                        dHorizonPreRenderManager.LIZLLL();
                        dHorizonPreRenderManager.LIZIZ.getPlayer().execCommand(C1298350jmY.c);
                    }
                    DHorizonPlayVideoManager dHorizonPlayVideoManager = this.LIZJ;
                    dHorizonPlayVideoManager.getClass();
                    if (host.getPlayViewContainer() != null && PlayerSettingCenter.getFixPlayHostBindMemLeak()) {
                        VideoSurfaceHolderImpl videoSurfaceHolderImpl2 = dHorizonPlayVideoManager.LIZ.LJFF;
                        if (videoSurfaceHolderImpl2 != null && (view = videoSurfaceHolderImpl2.getView()) != null) {
                            parent2 = view.getParent();
                        } else {
                            parent2 = null;
                        }
                        if (Intrinsics.areEqual(parent2, host.getPlayViewContainer())) {
                            C20120413hH c20120413hH = dHorizonPlayVideoManager.LIZ;
                            c20120413hH.LJ = null;
                            c20120413hH.LJFF = null;
                            if (DPlayerResumeCheckExp.LIZ()) {
                                dHorizonPlayVideoManager.LIZIZ.getPlayer().releaseCurrentPlayerManually();
                            }
                            if (dHorizonPlayVideoManager.LIZJ) {
                                Iterator<Map.Entry<View, String>> it = dHorizonPlayVideoManager.LIZ.LIZLLL.entrySet().iterator();
                                while (it.hasNext()) {
                                    View key = it.next().getKey();
                                    if (key instanceof TextureView) {
                                        Object tag = key.getTag();
                                        if (tag instanceof VideoSurfaceHolderImpl) {
                                            VideoSurfaceHolderImpl videoSurfaceHolderImpl3 = (VideoSurfaceHolderImpl) tag;
                                            videoSurfaceHolderImpl3.release();
                                            videoSurfaceHolderImpl3.LJII(dHorizonPlayVideoManager.LJFF);
                                        }
                                    } else if (key != null) {
                                    }
                                    ViewExtensionsKt.LJIIIZ(key);
                                }
                                dHorizonPlayVideoManager.LIZ.LIZLLL.clear();
                            }
                        }
                    }
                }

                @Override // X.InterfaceC1662220tFR
                public final void LIZLLL(InterfaceC20091213cZ host) {
                    Surface surface;
                    VideoSurfaceHolderImpl videoSurfaceHolderImpl;
                    Intrinsics.checkNotNullParameter(host, "host");
                    DHorizonPlayVideoManager dHorizonPlayVideoManager = this.LIZJ;
                    dHorizonPlayVideoManager.getClass();
                    FrameLayout playViewContainer = host.getPlayViewContainer();
                    if (playViewContainer != null) {
                        VideoSurfaceHolderImpl videoSurfaceHolderImpl2 = dHorizonPlayVideoManager.LIZ.LJFF;
                        if (videoSurfaceHolderImpl2 != null) {
                            videoSurfaceHolderImpl2.LJII(dHorizonPlayVideoManager.LJFF);
                        }
                        dHorizonPlayVideoManager.LIZ.LJFF = AbstractC20120213hF.LIZIZ(playViewContainer);
                        C20120413hH c20120413hH = dHorizonPlayVideoManager.LIZ;
                        VideoSurfaceHolderImpl videoSurfaceHolderImpl3 = c20120413hH.LJFF;
                        if (videoSurfaceHolderImpl3 == null) {
                            c20120413hH.LJFF = AbstractC20120213hF.LIZ(playViewContainer);
                        } else {
                            Surface surface2 = videoSurfaceHolderImpl3.getSurface();
                            if (surface2 != null && surface2.isValid()) {
                                if (dHorizonPlayVideoManager.LIZJ && (videoSurfaceHolderImpl = dHorizonPlayVideoManager.LIZ.LJFF) != null) {
                                    videoSurfaceHolderImpl.LIZJ();
                                }
                                C09DR player = dHorizonPlayVideoManager.LIZIZ.getPlayer();
                                VideoSurfaceHolderImpl videoSurfaceHolderImpl4 = dHorizonPlayVideoManager.LIZ.LJFF;
                                if (videoSurfaceHolderImpl4 != null) {
                                    surface = videoSurfaceHolderImpl4.getSurface();
                                } else {
                                    surface = null;
                                }
                                player.setSurface(surface);
                            }
                        }
                        VideoSurfaceHolderImpl videoSurfaceHolderImpl5 = dHorizonPlayVideoManager.LIZ.LJFF;
                        if (videoSurfaceHolderImpl5 != null) {
                            videoSurfaceHolderImpl5.LJII(dHorizonPlayVideoManager.LJFF);
                        }
                        VideoSurfaceHolderImpl videoSurfaceHolderImpl6 = dHorizonPlayVideoManager.LIZ.LJFF;
                        if (videoSurfaceHolderImpl6 != null) {
                            videoSurfaceHolderImpl6.LJ(dHorizonPlayVideoManager.LJFF);
                        }
                    }
                    DHorizonPreRenderManager dHorizonPreRenderManager = this.LIZIZ;
                    dHorizonPreRenderManager.getClass();
                    VideoSurfaceHolderImpl videoSurfaceHolderImpl7 = dHorizonPreRenderManager.LIZ.LJFF;
                    if (videoSurfaceHolderImpl7 != null) {
                        videoSurfaceHolderImpl7.LJII(dHorizonPreRenderManager.LJII);
                    }
                }

                @Override // X.InterfaceC1662220tFR
                public final void LJII(InterfaceC20120813hL renderInfo) {
                    String key;
                    InterfaceC20076613aD interfaceC20076613aDLIZIZ;
                    Intrinsics.checkNotNullParameter(renderInfo, "renderInfo");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("DHorizonPlayerImplV3:tryPreRender, key = ");
                    InterfaceC20076613aD interfaceC20076613aDLIZIZ2 = renderInfo.LIZIZ();
                    String key2 = null;
                    if (interfaceC20076613aDLIZIZ2 != null) {
                        key = interfaceC20076613aDLIZIZ2.getKey();
                    } else {
                        key = null;
                    }
                    sb.append(key);
                    sb.append(", cur key = ");
                    sb.append(renderInfo.LIZ());
                    sb.append(", enter from = ");
                    sb.append(renderInfo.trigger());
                    sb.append(", container = ");
                    sb.append(renderInfo.getVideoContainer());
                    StringBuilderCache.release(sb);
                    DHorizonPreRenderManager dHorizonPreRenderManager = this.LIZIZ;
                    dHorizonPreRenderManager.getClass();
                    InterfaceC20076613aD interfaceC20076613aDLIZIZ3 = renderInfo.LIZIZ();
                    FrameLayout videoContainer = renderInfo.getVideoContainer();
                    if (interfaceC20076613aDLIZIZ3 != null && videoContainer != null) {
                        InterfaceC20120813hL interfaceC20120813hL = dHorizonPreRenderManager.LJ;
                        if (interfaceC20120813hL != null && (interfaceC20076613aDLIZIZ = interfaceC20120813hL.LIZIZ()) != null) {
                            key2 = interfaceC20076613aDLIZIZ.getKey();
                        }
                        if (!Intrinsics.areEqual(key2, interfaceC20076613aDLIZIZ3.getKey())) {
                            dHorizonPreRenderManager.LJ = renderInfo;
                            VideoSurfaceHolderImpl videoSurfaceHolderImpl = dHorizonPreRenderManager.LJFF;
                            if (videoSurfaceHolderImpl != null) {
                                videoSurfaceHolderImpl.LJII(dHorizonPreRenderManager.LJII);
                            }
                            VideoSurfaceHolderImpl videoSurfaceHolderImplLIZIZ = AbstractC20120213hF.LIZIZ(videoContainer);
                            dHorizonPreRenderManager.LJFF = videoSurfaceHolderImplLIZIZ;
                            if (videoSurfaceHolderImplLIZIZ == null) {
                                dHorizonPreRenderManager.LJFF = AbstractC20120213hF.LIZ(videoContainer);
                            } else {
                                Surface surface = videoSurfaceHolderImplLIZIZ.getSurface();
                                if (surface != null && surface.isValid()) {
                                    dHorizonPreRenderManager.LIZJ(PreRenderType.SURFACE_VALID);
                                }
                            }
                            VideoSurfaceHolderImpl videoSurfaceHolderImpl2 = dHorizonPreRenderManager.LJFF;
                            if (videoSurfaceHolderImpl2 != null) {
                                videoSurfaceHolderImpl2.LJII(dHorizonPreRenderManager.LJII);
                            }
                            VideoSurfaceHolderImpl videoSurfaceHolderImpl3 = dHorizonPreRenderManager.LJFF;
                            if (videoSurfaceHolderImpl3 != null) {
                                videoSurfaceHolderImpl3.LJ(dHorizonPreRenderManager.LJII);
                            }
                        }
                    }
                }
            };
        }
        if (((Boolean) HorizonWaitSurfaceToPlay.LIZ.getValue()).booleanValue()) {
            return new DHorizonPlayerImplV2();
        }
        return new DHorizonPlayerImpl();
    }
}
