package com.ss.android.ugc.aweme.o.common.alphavideo;

import X.AbstractC2310311FOo;
import X.C0XNL;
import X.C1743760vMx;
import X.C1FRC;
import X.C21246017yR;
import X.C2310341FOr;
import X.C2310361FOt;
import X.C2339031GaQ;
import X.C2354571GzU;
import X.C658060Pkn;
import X.InterfaceC21398518hw;
import X.InterfaceC21406918jI;
import X.InterfaceC21407118jK;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.Surface;
import android.widget.FrameLayout;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.live.alphaplayer.model.DataSource;
import com.ss.android.ugc.aweme.live.alphaplayer.model.VideoInfo;
import com.ss.android.ugc.aweme.utils.FileUtils;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.texturerender.VideoSurface;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.VideoEngineListener;
import com.ss.ttvideoengine.utils.Error;
import defpackage.v2;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public class AlphaVideoView extends FrameLayout {
    public C2354571GzU a;
    public AbstractC2310311FOo b;

    public final AbstractC2310311FOo getListener() {
        return this.b;
    }

    public final C2354571GzU getPlayerController() {
        return this.a;
    }

    public final void LIZJ() {
        C2354571GzU c2354571GzU = this.a;
        if (c2354571GzU != null) {
            c2354571GzU.LIZJ(this);
        }
        C2354571GzU c2354571GzU2 = this.a;
        if (c2354571GzU2 != null) {
            c2354571GzU2.release();
        }
    }

    public final int getDuration() {
        C2354571GzU c2354571GzU = this.a;
        if (c2354571GzU != null) {
            return c2354571GzU.getDuration();
        }
        return -1;
    }

    public final void setAlphaListener(AbstractC2310311FOo abstractC2310311FOo) {
        this.b = abstractC2310311FOo;
    }

    public final void setListener(AbstractC2310311FOo abstractC2310311FOo) {
        this.b = abstractC2310311FOo;
    }

    public final void setPlayerController(C2354571GzU c2354571GzU) {
        this.a = c2354571GzU;
    }

    public final void setFirstFrameListener(InterfaceC21398518hw listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        C2354571GzU c2354571GzU = this.a;
        if (c2354571GzU != null) {
            c2354571GzU.LJIIZILJ(listener);
        }
    }

    public final void setMonitor(InterfaceC21406918jI monitor) {
        Intrinsics.checkNotNullParameter(monitor, "monitor");
        C2354571GzU c2354571GzU = this.a;
        if (c2354571GzU != null) {
            c2354571GzU.LIZIZ(monitor);
        }
    }

    public final boolean LIZLLL(DataSource dataSource) {
        C2354571GzU c2354571GzU = this.a;
        if (c2354571GzU == null) {
            ALog.i("AlphaVideoView", "播放器未初始化");
            return false;
        }
        if (dataSource == null) {
            return false;
        }
        c2354571GzU.LJII(dataSource, false);
        return true;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.com.alp1.alp4", "com_ss_android_ugc_aweme_o_common_alphavideo_AlphaVideoView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        if (i != 0) {
            if (i == 8) {
                C2354571GzU c2354571GzU = this.a;
                if (c2354571GzU != null) {
                    c2354571GzU.stop();
                }
                C2354571GzU c2354571GzU2 = this.a;
                if (c2354571GzU2 != null) {
                    c2354571GzU2.cancel();
                }
            }
        } else {
            C2354571GzU c2354571GzU3 = this.a;
            if (c2354571GzU3 != null) {
                c2354571GzU3.LIZLLL();
            }
        }
        super.setVisibility(i);
        C2354571GzU c2354571GzU4 = this.a;
        if (c2354571GzU4 != null) {
            c2354571GzU4.f4945m.setVisibility(i);
            if (i == 0) {
                c2354571GzU4.f4945m.bringToFront();
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AlphaVideoView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public void LIZIZ(final Context context, LifecycleOwner lifecycleOwner) {
        C2354571GzU c2354571GzU;
        Intrinsics.checkNotNullParameter(context, "context");
        C2339031GaQ c2339031GaQ = new C2339031GaQ();
        c2339031GaQ.LIZ = context;
        c2339031GaQ.LIZIZ = lifecycleOwner;
        c2339031GaQ.LIZJ = 1;
        try {
            c2354571GzU = new C2354571GzU(c2339031GaQ, new C658060Pkn<C21246017yR>(context) { // from class: X.17yR
                public final Context g;
                public TTVideoEngine h;
                public final C212622182n i;

                @Override // X.C658060Pkn, X.InterfaceC2354601GzX
                public final void LIZIZ() {
                }

                @Override // X.C658060Pkn, X.InterfaceC2354601GzX
                public final String LJI() {
                    return "TTEnginePlayerImpl";
                }

                @Override // X.C658060Pkn, X.InterfaceC2354601GzX
                public final void reset() {
                }

                @Override // X.C658060Pkn, X.InterfaceC2354601GzX
                public final void pause() {
                    TTVideoEngine tTVideoEngine = this.h;
                    if (tTVideoEngine != null) {
                        tTVideoEngine.pause();
                    }
                }

                @Override // X.C658060Pkn, X.InterfaceC2354601GzX
                public final void prepareAsync() {
                    InterfaceC657990Pkg<C658060Pkn<T>> interfaceC657990Pkg = this.d;
                    if (interfaceC657990Pkg != 0) {
                        interfaceC657990Pkg.LIZ(this);
                    }
                }

                @Override // X.C658060Pkn, X.InterfaceC2354601GzX
                public final void release() {
                    TTVideoEngine tTVideoEngine = this.h;
                    if (tTVideoEngine != null) {
                        tTVideoEngine.release();
                    }
                }

                @Override // X.C658060Pkn, X.InterfaceC2354601GzX
                public final void start() {
                    TTVideoEngine tTVideoEngine = this.h;
                    if (tTVideoEngine != null) {
                        tTVideoEngine.play();
                    }
                }

                @Override // X.C658060Pkn, X.InterfaceC2354601GzX
                public final void stop() {
                    TTVideoEngine tTVideoEngine = this.h;
                    if (tTVideoEngine != null) {
                        tTVideoEngine.stop();
                    }
                }

                @Override // X.C658060Pkn, X.InterfaceC2354601GzX
                public final int getCurrentPosition() {
                    TTVideoEngine tTVideoEngine = this.h;
                    if (tTVideoEngine != null) {
                        return tTVideoEngine.getCurrentPlaybackTime();
                    }
                    return 0;
                }

                @Override // X.C658060Pkn, X.InterfaceC2354601GzX
                public final void LIZLLL() throws Exception {
                    TTVideoEngine tTVideoEngine = new TTVideoEngine(this.g, 0);
                    this.h = tTVideoEngine;
                    if (tTVideoEngine.isSystemPlayer()) {
                        throw new Exception("create ttVideoEngine failure");
                    }
                    TTVideoEngine tTVideoEngine2 = this.h;
                    if (tTVideoEngine2 != null) {
                        tTVideoEngine2.setIntOption(4, 1);
                    }
                    TTVideoEngine tTVideoEngine3 = this.h;
                    if (tTVideoEngine3 != null) {
                        tTVideoEngine3.setIntOption(3, 1);
                    }
                    TTVideoEngine tTVideoEngine4 = this.h;
                    if (tTVideoEngine4 != null) {
                        tTVideoEngine4.setListener(this.i);
                    }
                }

                @Override // X.C658060Pkn, X.InterfaceC2354601GzX
                public final VideoInfo getVideoInfo() {
                    int videoHeight;
                    TTVideoEngine tTVideoEngine = this.h;
                    int duration = 0;
                    if (tTVideoEngine != null) {
                        int videoWidth = tTVideoEngine.getVideoWidth();
                        TTVideoEngine tTVideoEngine2 = this.h;
                        if (tTVideoEngine2 != null) {
                            videoHeight = tTVideoEngine2.getVideoHeight();
                        } else {
                            videoHeight = 0;
                        }
                        TTVideoEngine tTVideoEngine3 = this.h;
                        if (tTVideoEngine3 != null) {
                            duration = tTVideoEngine3.getDuration();
                        }
                        return new VideoInfo(videoWidth, videoHeight, duration);
                    }
                    return new VideoInfo(0, 0, 0);
                }

                @Override // X.C658060Pkn, X.InterfaceC2354601GzX
                public final void setDataSource(String str) {
                    TTVideoEngine tTVideoEngine = this.h;
                    if (tTVideoEngine != null) {
                        tTVideoEngine.setLocalURL(str);
                    }
                }

                @Override // X.C658060Pkn, X.InterfaceC2354601GzX
                public final void setLooping(boolean z) {
                    TTVideoEngine tTVideoEngine = this.h;
                    if (tTVideoEngine != null) {
                        tTVideoEngine.setLooping(z);
                    }
                }

                @Override // X.C658060Pkn, X.InterfaceC2354601GzX
                public final void setSurface(Surface surface) {
                    TTVideoEngine tTVideoEngine = this.h;
                    if (tTVideoEngine != null) {
                        tTVideoEngine.setSurface(surface);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Type inference failed for: r0v1, types: [X.182n] */
                {
                    super(context);
                    Intrinsics.checkNotNullParameter(context, "context");
                    this.g = context;
                    this.i = new VideoEngineListener() { // from class: X.182n
                        @Override // com.ss.ttvideoengine.VideoEngineListener
                        public final void onBufferingUpdate(TTVideoEngine engine, int i) {
                            Intrinsics.checkNotNullParameter(engine, "engine");
                        }

                        @Override // com.ss.ttvideoengine.VideoEngineListener
                        public final /* synthetic */ void onFirstAVSyncFrame(TTVideoEngine tTVideoEngine) {
                            VideoEngineListener.CC.$default$onFirstAVSyncFrame(this, tTVideoEngine);
                        }

                        @Override // com.ss.ttvideoengine.VideoEngineListener
                        public void onLoadStateChanged(TTVideoEngine engine, int i) {
                            Intrinsics.checkNotNullParameter(engine, "engine");
                        }

                        @Override // com.ss.ttvideoengine.VideoEngineListener
                        public void onPlaybackStateChanged(TTVideoEngine engine, int i) {
                            Intrinsics.checkNotNullParameter(engine, "engine");
                        }

                        @Override // com.ss.ttvideoengine.VideoEngineListener
                        public final void onPrepare(TTVideoEngine engine) {
                            Intrinsics.checkNotNullParameter(engine, "engine");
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
                        public final void onStreamChanged(TTVideoEngine engine, int i) {
                            Intrinsics.checkNotNullParameter(engine, "engine");
                        }

                        @Override // com.ss.ttvideoengine.VideoEngineListener
                        public final /* synthetic */ void onVideoSecondFrame(TTVideoEngine tTVideoEngine) {
                            VideoEngineListener.CC.$default$onVideoSecondFrame(this, tTVideoEngine);
                        }

                        @Override // com.ss.ttvideoengine.VideoEngineListener
                        public final void onVideoSizeChanged(TTVideoEngine engine, int i, int i2) {
                            Intrinsics.checkNotNullParameter(engine, "engine");
                        }

                        @Override // com.ss.ttvideoengine.VideoEngineListener
                        public final void onVideoStatusException(int i) {
                        }

                        @Override // com.ss.ttvideoengine.VideoEngineListener
                        public final void onCompletion(TTVideoEngine engine) {
                            Intrinsics.checkNotNullParameter(engine, "engine");
                            C21246017yR c21246017yR = this.a;
                            InterfaceC657960Pkd<C658060Pkn<T>> interfaceC657960Pkd = c21246017yR.c;
                            if (interfaceC657960Pkd != 0) {
                                interfaceC657960Pkd.LIZ(c21246017yR.a);
                            }
                        }

                        @Override // com.ss.ttvideoengine.VideoEngineListener
                        public final void onError(Error error) {
                            C21246017yR c21246017yR = this.a;
                            InterfaceC657970Pke<C658060Pkn<T>> interfaceC657970Pke = c21246017yR.e;
                            if (interfaceC657970Pke != 0 && error != null) {
                                interfaceC657970Pke.LIZ(error.code, error.internalCode, error.description, c21246017yR.a);
                            }
                        }

                        @Override // com.ss.ttvideoengine.VideoEngineListener
                        public final void onPrepared(TTVideoEngine engine) {
                            Intrinsics.checkNotNullParameter(engine, "engine");
                            C21246017yR c21246017yR = this.a;
                            InterfaceC657990Pkg<C658060Pkn<T>> interfaceC657990Pkg = c21246017yR.d;
                            if (interfaceC657990Pkg != 0) {
                                interfaceC657990Pkg.LIZ(c21246017yR.a);
                            }
                        }

                        @Override // com.ss.ttvideoengine.VideoEngineListener
                        public void onRenderStart(TTVideoEngine engine) {
                            Intrinsics.checkNotNullParameter(engine, "engine");
                            C21246017yR c21246017yR = this.a;
                            InterfaceC657980Pkf<C658060Pkn<T>> interfaceC657980Pkf = c21246017yR.f;
                            if (interfaceC657980Pkf != 0) {
                                interfaceC657980Pkf.LIZ(c21246017yR.a);
                            }
                        }
                    };
                }
            });
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.com.alp1.alp4", "inplacon25", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            c2354571GzU = new C2354571GzU(c2339031GaQ, new C1FRC());
        }
        c2354571GzU.LIZ(this);
        c2354571GzU.LJIIZILJ(new InterfaceC21398518hw() { // from class: X.1FOq
            @Override // X.InterfaceC21398518hw
            public final void LIZJ() {
                this.LIZ.getListener();
            }
        });
        c2354571GzU.h = new InterfaceC21407118jK() { // from class: X.1FOp
            @Override // X.InterfaceC21407118jK
            public final void LIZ() {
                AbstractC2310311FOo listener = this.LIZ.getListener();
                if (listener != null) {
                    listener.LIZ();
                }
            }

            @Override // X.InterfaceC21407118jK
            public final void LIZLLL() {
                AbstractC2310311FOo listener = this.LIZ.getListener();
                if (listener != null) {
                    listener.LIZLLL();
                }
            }

            @Override // X.InterfaceC21407118jK
            public final void LIZIZ(int i, int i2, DataSource.ScaleType scaleType) {
                this.LIZ.getListener();
            }
        };
        this.a = c2354571GzU;
    }

    public static DataSource LIZ(C1743760vMx c1743760vMx, boolean z) {
        String str;
        String str2;
        if (c1743760vMx != null) {
            str = c1743760vMx.LIZ;
            str2 = c1743760vMx.LIZIZ;
        } else {
            str = null;
            str2 = null;
        }
        if (str != null && str2 != null) {
            File file = new File(str2);
            if (file.exists()) {
                String strLJ = FileUtils.LJ(file, "UTF-8");
                if (strLJ != null && strLJ.length() != 0) {
                    try {
                        C2310361FOt c2310361FOt = (C2310361FOt) GsonUtil.getGson().fromJson(strLJ, C2310361FOt.class);
                        DataSource dataSource = new DataSource();
                        if (c2310361FOt != null) {
                            C2310341FOr c2310341FOrLIZIZ = c2310361FOt.LIZIZ();
                            if (c2310341FOrLIZIZ != null) {
                                DataSource.DataInfo dataInfo = new DataSource.DataInfo(str);
                                dataInfo.setScaleType(c2310341FOrLIZIZ.LIZJ());
                                dataInfo.setVersion(c2310341FOrLIZIZ.LJIIIIZZ());
                                dataInfo.setTotalFrame(c2310341FOrLIZIZ.LJII());
                                dataInfo.setVideoWidth(c2310341FOrLIZIZ.LJIIJ());
                                dataInfo.setVideoHeight(c2310341FOrLIZIZ.LJIIIZ());
                                dataInfo.setActualWidth(c2310341FOrLIZIZ.LIZIZ());
                                dataInfo.setActualHeight(c2310341FOrLIZIZ.LIZ());
                                dataInfo.setAlphaArea(c2310341FOrLIZIZ.LIZLLL());
                                dataInfo.setRgbArea(c2310341FOrLIZIZ.LJI());
                                dataInfo.setMasks(c2310341FOrLIZIZ.LJFF());
                                dataInfo.setLayers(c2310341FOrLIZIZ.LJ());
                                dataSource.setPortraitDataInfo(dataInfo);
                                dataSource.setLoop(z);
                            }
                            C2310341FOr c2310341FOrLIZ = c2310361FOt.LIZ();
                            if (c2310341FOrLIZ != null) {
                                DataSource.DataInfo dataInfo2 = new DataSource.DataInfo(str);
                                dataInfo2.setScaleType(c2310341FOrLIZ.LIZJ());
                                dataInfo2.setVersion(c2310341FOrLIZ.LJIIIIZZ());
                                dataInfo2.setTotalFrame(c2310341FOrLIZ.LJII());
                                dataInfo2.setVideoWidth(c2310341FOrLIZ.LJIIJ());
                                dataInfo2.setVideoHeight(c2310341FOrLIZ.LJIIIZ());
                                dataInfo2.setActualWidth(c2310341FOrLIZ.LIZIZ());
                                dataInfo2.setActualHeight(c2310341FOrLIZ.LIZ());
                                dataInfo2.setAlphaArea(c2310341FOrLIZ.LIZLLL());
                                dataInfo2.setRgbArea(c2310341FOrLIZ.LJI());
                                dataInfo2.setMasks(c2310341FOrLIZ.LJFF());
                                dataInfo2.setLayers(c2310341FOrLIZ.LJ());
                                dataSource.setLandscapeDataInfo(dataInfo2);
                                dataSource.setLoop(z);
                            }
                        }
                        if (c2310361FOt.LIZ() != null && c2310361FOt.LIZIZ() == null) {
                            dataSource.setPortraitDataInfo(dataSource.getDataInfo(2));
                        }
                        if (c2310361FOt.LIZIZ() != null && c2310361FOt.LIZ() == null) {
                            dataSource.setLandscapeDataInfo(dataSource.getDataInfo(1));
                        }
                        return dataSource;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.com.alp1.alp4", "getDataSource", "java/lang/Exception", ProfileManager.VERSION);
                        return null;
                    }
                }
                ALog.i("AlphaVideoView", "播放资源文件不存在");
                return null;
            }
            ALog.i("AlphaVideoView", "播放资源文件不存在");
            return null;
        }
        ALog.i("AlphaVideoView", "播放资源路径为空");
        return null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AlphaVideoView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
