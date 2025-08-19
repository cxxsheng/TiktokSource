package com.bytedance.ies.ugc.aweme.classroom.player;

import X.C0X0O;
import X.C0XNL;
import X.C1HS4;
import X.C2282941EHh;
import X.C2282951EHi;
import X.C2352021GvN;
import X.C2352041GvP;
import X.C2362101HRt;
import X.C2362141HRx;
import X.C2362151HRy;
import X.C283600AxH;
import X.C842130Wu0;
import X.C842160Wu3;
import X.C844080Wx9;
import X.C844740WyD;
import X.C845570WzY;
import X.InterfaceC2282961EHj;
import X.InterfaceC2282971EHk;
import X.InterfaceC2362161HRz;
import X.InterfaceC842820Wv7;
import X.InterfaceC843780Wwf;
import X.RunnableC2362131HRw;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import androidx.lifecycle.Lifecycle;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.classroom.hostapi.dependency.video.EPPlayRequest;
import com.bytedance.classroom.hostapi.dependency.video.FirstFrameEvent;
import com.bytedance.classroom.hostapi.dependency.video.IEPVideoResolution;
import com.bytedance.classroom.hostapi.dependency.video.IHostVideoPlayerListener;
import com.bytedance.classroom.hostapi.dependency.video.IVideoPlayer;
import com.bytedance.classroom.hostapi.foundation.IHostApp;
import com.bytedance.classroom.hostapi.platform.IHostPlayer;
import com.bytedance.classroom.hostapi.platform.base.IBaseHostPlayer;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.classroom.player.fullscreen.VideoFullScreenOperator;
import com.bytedance.ies.ugc.aweme.classroom.player.fullscreen.VideoScreenState;
import com.bytedance.ies.ugc.aweme.classroom.player.info.EPVideoStateInquirer;
import com.bytedance.ies.ugc.aweme.classroom.player.info.state.EPPlayerState;
import com.bytedance.ies.ugc.aweme.classroom.utils.hostutil.PadUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.NotImplementedError;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS523S0200000_51;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.TypeIntrinsics;
import org.json.JSONException;

/* loaded from: classes48.dex */
public final class EPVideoView extends FrameLayout implements InterfaceC843780Wwf, InterfaceC2282961EHj, InterfaceC2362161HRz {
    public final C2282941EHh a;
    public final View b;
    public final IVideoPlayer c;
    public final EPPlayController d;

    @Override // com.bytedance.classroom.hostapi.dependency.video.IVideoPlayer
    public final void LJIIIZ(boolean z) {
    }

    @Override // X.InterfaceC2362161HRz
    public final void screenOrientationChangeBySensorRotate(int i, boolean z, boolean z2) {
    }

    public final EPPlayController getVideoPlayController$aweme_classroom_release() {
        return this.d;
    }

    @Override // X.InterfaceC843780Wwf
    public final void LIZIZ() {
        this.d.k = true;
    }

    @Override // com.bytedance.classroom.hostapi.dependency.video.IVideoPlayer
    public final void LJFF() {
        this.d.LJIIIZ();
    }

    @Override // X.InterfaceC2282961EHj
    public View getBlackCoverView() {
        return this.a.getBlackCoverView();
    }

    @Override // X.InterfaceC843780Wwf
    public Context getContainerContext() {
        return getContext();
    }

    @Override // com.bytedance.classroom.hostapi.dependency.video.IVideoPlayer
    public long getCurrentPlayPosition() {
        return this.c.getCurrentPlayPosition();
    }

    @Override // X.InterfaceC843780Wwf
    public ViewGroup getRenderViewContainer() {
        C2282941EHh c2282941EHh = this.a;
        c2282941EHh.getVideoContainer();
        return c2282941EHh;
    }

    @Override // X.InterfaceC2282961EHj
    public ScaleType getScaleType() {
        return this.a.getScaleType();
    }

    @Override // com.bytedance.classroom.hostapi.dependency.video.IVideoPlayer
    public Surface getSurface() {
        return this.c.getSurface();
    }

    @Override // X.InterfaceC2282961EHj
    public ViewGroup getVideoContainer() {
        C2282941EHh c2282941EHh = this.a;
        c2282941EHh.getVideoContainer();
        return c2282941EHh;
    }

    @Override // X.InterfaceC843780Wwf
    public InterfaceC842820Wv7 getVideoStateInquirer() {
        return this.d.d;
    }

    @Override // X.InterfaceC2282961EHj
    public InterfaceC2282971EHk getVideoView() {
        return this.a.getVideoView();
    }

    @Override // com.bytedance.classroom.hostapi.dependency.video.IVideoPlayer
    public final boolean isUseSurfaceView() {
        return this.c.isUseSurfaceView();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        setKeepScreenOn(true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setKeepScreenOn(false);
    }

    @Override // X.InterfaceC843780Wwf
    public final void LJJLIIIJ() {
        this.d.l.LJFF(false);
    }

    @Override // com.bytedance.classroom.hostapi.dependency.video.IVideoPlayer
    public IEPVideoResolution getCurrentResolution() {
        return this.d.d.LIZLLL.LJIIIZ;
    }

    @Override // com.bytedance.classroom.hostapi.dependency.video.IVideoPlayer
    public final void release() {
        EPPlayController ePPlayController = this.d;
        if (!ePPlayController.d.LJIIIIZZ()) {
            ePPlayController.b.release();
        }
    }

    @Override // com.bytedance.classroom.hostapi.dependency.video.IVideoPlayer
    public final void resume() {
        EPPlayController ePPlayController = this.d;
        ePPlayController.b.resume();
        ePPlayController.d.LIZJ = false;
    }

    public final void LJIILL() {
        if (isUseSurfaceView()) {
            IVideoPlayer iVideoPlayer = this.c;
            Object videoView = this.a.getVideoView();
            Intrinsics.checkNotNull(videoView, "null cannot be cast to non-null type android.widget.FrameLayout");
            iVideoPlayer.LJIIJJI((FrameLayout) videoView);
        }
    }

    @Override // com.bytedance.classroom.hostapi.dependency.video.IVideoPlayer
    public final void stop() {
        EPPlayController ePPlayController = this.d;
        if (ePPlayController.d.LJII().b != EPPlayerState.STATE_STOPPED) {
            ePPlayController.b.stop();
        }
    }

    @Override // X.InterfaceC843780Wwf
    public final void clear() {
        EPPlayController ePPlayController = this.d;
        ePPlayController.LJIIJ();
        ePPlayController.j = false;
        C2352021GvN c2352021GvN = ePPlayController.f;
        if (c2352021GvN != null) {
            C2352041GvP.LIZ(c2352021GvN.b, c2352021GvN);
            QmiHandler.removeCallbacksAndMessages2(c2352021GvN.a, null);
            ePPlayController.b.LJIIIZ(true);
        } else {
            ePPlayController.b.LJIIIZ(false);
        }
        Context context = ePPlayController.a.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        InterfaceC843780Wwf interfaceC843780WwfRemove = C842160Wu3.LIZ.remove(Integer.valueOf(System.identityHashCode(context)));
        if (interfaceC843780WwfRemove != null) {
            interfaceC843780WwfRemove.release();
        }
        ePPlayController.c.clear();
        VideoFullScreenOperator videoFullScreenOperator = ePPlayController.l;
        C2362101HRt c2362101HRt = videoFullScreenOperator.y;
        if (c2362101HRt.LIZIZ) {
            c2362101HRt.LIZJ = true;
            c2362101HRt.LIZIZ = false;
            c2362101HRt.LJFF.postDelayed(c2362101HRt.LJI, 2000L);
        }
        videoFullScreenOperator.y.LIZLLL.remove(videoFullScreenOperator);
        C2362101HRt c2362101HRt2 = videoFullScreenOperator.y;
        c2362101HRt2.LIZLLL.clear();
        if (c2362101HRt2.LIZIZ) {
            c2362101HRt2.LIZJ = true;
            c2362101HRt2.LIZIZ = false;
            c2362101HRt2.LJFF.postDelayed(c2362101HRt2.LJI, 2000L);
        }
        ePPlayController.e.clear();
        IHostApp iHostApp = ePPlayController.g;
        if (iHostApp != null) {
            iHostApp.registerAppEnterBackgroundOb(ePPlayController);
        }
        C845570WzY listener = ePPlayController.i;
        Intrinsics.checkNotNullParameter(listener, "listener");
        ePPlayController.c.remove(listener);
    }

    @Override // com.bytedance.classroom.hostapi.dependency.video.IVideoPlayer
    public final Callable<C283600AxH> LJ(float f) {
        return this.d.LIZLLL(f);
    }

    @Override // com.bytedance.classroom.hostapi.dependency.video.IVideoPlayer
    public final long getPreCacheSize(EPPlayRequest ePPlayRequest) {
        return this.c.getPreCacheSize(ePPlayRequest);
    }

    @Override // com.bytedance.classroom.hostapi.dependency.video.IVideoPlayer
    public void setHostPlayerListener(IHostVideoPlayerListener hostPlayerListener) {
        Intrinsics.checkNotNullParameter(hostPlayerListener, "hostPlayerListener");
    }

    @Override // com.bytedance.classroom.hostapi.dependency.video.IVideoPlayer
    public void setRadioPlayMode(boolean z) {
        this.d.b.setRadioPlayMode(z);
    }

    @Override // X.InterfaceC843780Wwf
    public final void LIZ(InterfaceC2362161HRz listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        EPPlayController ePPlayController = this.d;
        ePPlayController.getClass();
        ePPlayController.c.remove(listener);
    }

    @Override // com.bytedance.classroom.hostapi.dependency.video.IVideoPlayer
    public final void LIZLLL(Function1<? super Bitmap, Unit> fetcher) {
        Intrinsics.checkNotNullParameter(fetcher, "fetcher");
        EPPlayController ePPlayController = this.d;
        ePPlayController.getClass();
        ePPlayController.b.LIZLLL(fetcher);
    }

    @Override // X.InterfaceC843780Wwf
    public final void LJII(boolean z) {
        this.d.l.LJI(false, z);
    }

    @Override // com.bytedance.classroom.hostapi.dependency.video.IVideoPlayer
    public final void LJIIJJI(FrameLayout container) {
        Intrinsics.checkNotNullParameter(container, "container");
        LJIILL();
    }

    @Override // com.bytedance.classroom.hostapi.dependency.video.IVideoPlayer
    public final void LJIIL(ViewGroup view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.c.LJIIL(view);
        this.d.LJII(this);
    }

    @Override // X.InterfaceC843780Wwf
    public final void LJIILIIL(InterfaceC2362161HRz listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.d.LJII(listener);
    }

    @Override // com.bytedance.classroom.hostapi.dependency.video.IVideoPlayer
    public final void clearPreload(List<EPPlayRequest> playRequestList) {
        Intrinsics.checkNotNullParameter(playRequestList, "playRequestList");
        this.c.clearPreload(playRequestList);
    }

    @Override // com.bytedance.classroom.hostapi.dependency.video.IVideoPlayer
    public final void pause(boolean z) {
        EPPlayController ePPlayController = this.d;
        ePPlayController.b.pause(true);
        ePPlayController.d.LIZJ = z;
    }

    public void setFullScreenRoot(ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(viewGroup, "viewGroup");
        EPPlayController ePPlayController = this.d;
        ePPlayController.getClass();
        ePPlayController.l.n = viewGroup;
    }

    @Override // com.bytedance.classroom.hostapi.dependency.video.IVideoPlayer
    public void setLoop(boolean z) {
        EPPlayController ePPlayController = this.d;
        ePPlayController.b.setLoop(z);
        ePPlayController.d.LIZLLL.LJII = z;
    }

    @Override // X.InterfaceC2282961EHj
    public void setScaleType(ScaleType scaleType) {
        Intrinsics.checkNotNullParameter(scaleType, "scaleType");
        this.a.setScaleType(scaleType);
    }

    @Override // com.bytedance.classroom.hostapi.dependency.video.IVideoPlayer
    public final void LJIIIIZZ(IEPVideoResolution resolution) {
        Intrinsics.checkNotNullParameter(resolution, "resolution");
        EPPlayController ePPlayController = this.d;
        ePPlayController.getClass();
        ePPlayController.b.LJIIIIZZ(resolution);
        ePPlayController.d.LIZLLL.LJIIIZ = resolution;
    }

    @Override // com.bytedance.classroom.hostapi.dependency.video.IVideoPlayer
    public final void LJIIJ(EPPlayRequest playRequest) throws JSONException {
        Intrinsics.checkNotNullParameter(playRequest, "playRequest");
        C842130Wu0.LJFF(this.a.getBlackCoverView());
        this.d.LJFF(playRequest);
    }

    public void setPreLoadPlayList(List<EPPlayRequest> preloadList) {
        Intrinsics.checkNotNullParameter(preloadList, "preloadList");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("An operation is not implemented: ");
        sb.append("Not yet implemented");
        throw new NotImplementedError(StringBuilderCache.release(sb));
    }

    public final void LJIILJJIL(RunnableC2362131HRw runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        if (this.d.d.LJIIIIZZ()) {
            return;
        }
        if (isUseSurfaceView()) {
            LIZLLL(new ALambdaS523S0200000_51(this, runnable, 17));
        } else {
            runnable.run();
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.cla.pl.EPVideoView", "com_bytedance_ies_ugc_aweme_classroom_player_EPVideoView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.bytedance.classroom.hostapi.dependency.video.IVideoPlayer
    public final void seek(float f) {
        EPPlayController ePPlayController = this.d;
        Iterator<InterfaceC2362161HRz> it = ePPlayController.c.iterator();
        while (it.hasNext()) {
            InterfaceC2362161HRz next = it.next();
            EPVideoStateInquirer ePVideoStateInquirer = ePPlayController.d;
            next.onSeekStart(ePVideoStateInquirer, ePVideoStateInquirer.getCurrentPlayPosition());
        }
        ePPlayController.b.seek(f);
    }

    @Override // com.bytedance.classroom.hostapi.dependency.video.IVideoPlayer
    public void setSpeed(float f) {
        EPPlayController ePPlayController = this.d;
        ePPlayController.b.setSpeed(f);
        C2362151HRy c2362151HRy = ePPlayController.d.LIZLLL;
        float f2 = c2362151HRy.LJI;
        c2362151HRy.LJI = f;
        Iterator<InterfaceC2362161HRz> it = ePPlayController.c.iterator();
        while (it.hasNext()) {
            it.next().onSeepedChange(ePPlayController.d, f2, f);
        }
    }

    @Override // X.InterfaceC843780Wwf
    public void setSensorEnabled(boolean z) {
        VideoFullScreenOperator videoFullScreenOperator = this.d.l;
        videoFullScreenOperator.l = z;
        int iLIZIZ = C842130Wu0.LIZIZ(videoFullScreenOperator.LJIIIZ());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setRotateEnabled  ");
        sb.append(z);
        sb.append(" current Orientation ");
        sb.append(VideoFullScreenOperator.LIZIZ(iLIZIZ));
        C844080Wx9.LIZ("VideoFullScreenOperator", StringBuilderCache.release(sb));
        if (!z) {
            QmiHandler.removeMessages2(videoFullScreenOperator.f7641m, 1);
            C2362101HRt c2362101HRt = videoFullScreenOperator.y;
            if (c2362101HRt.LIZIZ) {
                c2362101HRt.LIZJ = true;
                c2362101HRt.LIZIZ = false;
                c2362101HRt.LJFF.postDelayed(c2362101HRt.LJI, 2000L);
            }
            videoFullScreenOperator.y.LIZLLL.remove(videoFullScreenOperator);
            videoFullScreenOperator.LJIIZILJ(iLIZIZ);
            return;
        }
        videoFullScreenOperator.LJIJJ();
        if (!PadUtils.LIZJ()) {
            return;
        }
        videoFullScreenOperator.LJIIZILJ(videoFullScreenOperator.LJIIIIZZ());
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        boolean z;
        int iCom_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation;
        super.onConfigurationChanged(configuration);
        VideoFullScreenOperator videoFullScreenOperator = this.d.l;
        videoFullScreenOperator.getClass();
        if (configuration != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onConfigurationChange :  new Config orientation ");
            sb.append(VideoFullScreenOperator.LIZIZ(configuration.orientation));
            sb.append("  old Config orientation ");
            sb.append(VideoFullScreenOperator.LIZIZ(videoFullScreenOperator.i));
            C844080Wx9.LIZ("VideoFullScreenOperator", StringBuilderCache.release(sb));
            int i = videoFullScreenOperator.i;
            int i2 = configuration.orientation;
            if (i != i2) {
                videoFullScreenOperator.i = i2;
                z = true;
            } else {
                z = false;
            }
            Activity activityLJIJI = videoFullScreenOperator.LJIJI();
            int i3 = -1;
            if (activityLJIJI != null) {
                iCom_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation(activityLJIJI);
            } else {
                iCom_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation = -1;
            }
            if (z) {
                int i4 = videoFullScreenOperator.i;
                if (i4 != 1) {
                    if (i4 != 2) {
                        videoFullScreenOperator.h = -1;
                    } else {
                        if (iCom_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation == 0 || iCom_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation == 8) {
                            i3 = iCom_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation;
                        }
                        videoFullScreenOperator.h = i3;
                    }
                } else {
                    if (iCom_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation == 1 || iCom_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation == 9) {
                        i3 = iCom_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation;
                    }
                    videoFullScreenOperator.h = i3;
                }
                if (videoFullScreenOperator.b == VideoScreenState.ENTERING_FULL) {
                    QmiHandler.removeMessages2(videoFullScreenOperator.f7641m, 2);
                    boolean z2 = videoFullScreenOperator.d;
                    videoFullScreenOperator.a.LJIILJJIL(new RunnableC2362131HRw(true, videoFullScreenOperator, videoFullScreenOperator.g, z2, false));
                    videoFullScreenOperator.b = VideoScreenState.FULL;
                }
                videoFullScreenOperator.j = false;
            }
        }
    }

    @Override // X.InterfaceC2362161HRz
    public final void onPrepare(EPVideoStateInquirer videoStateInquirer, String str) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onSeekStart(EPVideoStateInquirer videoStateInquirer, long j) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onVideoCompleted(EPVideoStateInquirer videoStateInquirer, String str) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onVideoPause(EPVideoStateInquirer videoStateInquirer, String str) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onVideoPlay(EPVideoStateInquirer videoStateInquirer, String str) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onVideoRelease(EPVideoStateInquirer videoStateInquirer, String str) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onVideoReplay(EPVideoStateInquirer videoStateInquirer, String str) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onVideoResume(EPVideoStateInquirer videoStateInquirer, String str) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onVideoStop(EPVideoStateInquirer videoStateInquirer, String str) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC843780Wwf
    public final void LIZJ(Lifecycle lifecycle, C1HS4 lifeCycleVideoHandler) {
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        Intrinsics.checkNotNullParameter(lifeCycleVideoHandler, "lifeCycleVideoHandler");
        this.d.LJI(lifecycle, lifeCycleVideoHandler);
    }

    @Override // com.bytedance.classroom.hostapi.dependency.video.IVideoPlayer
    public final void preload(List<EPPlayRequest> playRequestList, int i) {
        Intrinsics.checkNotNullParameter(playRequestList, "playRequestList");
        this.c.preload(playRequestList, i);
    }

    @Override // X.InterfaceC843780Wwf
    public final void LJI(Lifecycle lifecycle, C1HS4 lifeCycleVideoHandler) {
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        Intrinsics.checkNotNullParameter(lifeCycleVideoHandler, "lifeCycleVideoHandler");
        EPPlayController ePPlayController = this.d;
        ePPlayController.getClass();
        List<C2362141HRx> list = ePPlayController.e.get(lifecycle);
        if (list == null) {
            list = null;
        }
        List<C2362141HRx> list2 = list;
        if (list2 != null) {
            TypeIntrinsics.asMutableCollection(list2).remove(lifeCycleVideoHandler);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EPVideoView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = ((IBaseHostPlayer) C0X0O.LIZLLL(Reflection.getOrCreateKotlinClass(IHostPlayer.class))).createVideoPlayer();
        this.d = new EPPlayController(this, this.c);
        setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new View.OnClickListener() { // from class: X.04fL
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, ViewOnClickListenerC1196004fL.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(ViewOnClickListenerC1196004fL viewOnClickListenerC1196004fL, View view) {
                String simpleName;
                viewOnClickListenerC1196004fL.getClass();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC1196004fL.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.cla.pl.EPVideoView$1", "com_bytedance_ies_ugc_aweme_classroom_player_EPVideoView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        C2282941EHh c2282941EHh = new C2282941EHh(context);
        this.a = c2282941EHh;
        addView(c2282941EHh, 0, layoutParams);
        this.b = c2282941EHh.getBlackCoverView();
        LJIIL(c2282941EHh.getVideoView().getVideoView());
        LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d0681, this);
        C842160Wu3.LIZ.put(Integer.valueOf(System.identityHashCode(context)), this);
    }

    @Override // X.InterfaceC2362161HRz
    public final void onBuffering(EPVideoStateInquirer videoStateInquirer, String str, boolean z) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onSeekEnd(EPVideoStateInquirer videoStateInquirer, boolean z, long j) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onSeepedChange(EPVideoStateInquirer videoStateInquirer, float f, float f2) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onVideoRenderStart(InterfaceC842820Wv7 stateInquirer, String str, FirstFrameEvent event) {
        Intrinsics.checkNotNullParameter(stateInquirer, "stateInquirer");
        Intrinsics.checkNotNullParameter(event, "event");
        C844740WyD.LIZIZ(stateInquirer, event);
        C842130Wu0.LJ(this.a.getBlackCoverView());
    }

    @Override // X.InterfaceC2362161HRz
    public final void onPlayStateChange(EPVideoStateInquirer ePVideoStateInquirer, String str, EPPlayerState ePPlayerState, EPPlayerState ePPlayerState2) {
        C844740WyD.LIZ(ePVideoStateInquirer, ePPlayerState, ePPlayerState2);
    }

    @Override // X.InterfaceC2362161HRz
    public final void onBufferedPercent(EPVideoStateInquirer videoStateInquirer, String str, long j, int i) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onProgressUpdate(EPVideoStateInquirer videoStateInquirer, String str, long j, long j2) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onVideoBitrateChanged(EPVideoStateInquirer videoStateInquirer, String str, IEPVideoResolution iEPVideoResolution, int i) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onVideoError(EPVideoStateInquirer videoStateInquirer, String str, Integer num, String str2) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onVideoSizeChange(EPVideoStateInquirer videoStateInquirer, String str, int i, int i2) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
        C2282951EHi c2282951EHi = this.a.d;
        if (c2282951EHi.LIZIZ != i || c2282951EHi.LIZJ != i2) {
            c2282951EHi.LIZIZ = i;
            c2282951EHi.LIZJ = i2;
            c2282951EHi.LIZLLL = 0;
            c2282951EHi.LJ = 0;
            c2282951EHi.LIZ.requestLayout();
        }
    }

    @Override // X.InterfaceC2362161HRz
    public final void onFullScreenChange(EPVideoStateInquirer videoStateInquirer, boolean z, int i, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final boolean onInterceptFullScreenChange(EPVideoStateInquirer videoStateInquirer, boolean z, int i, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
        return false;
    }

    @Override // X.InterfaceC2362161HRz
    public final void onPreFullScreenChange(EPVideoStateInquirer videoStateInquirer, boolean z, int i, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }
}
