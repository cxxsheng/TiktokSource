package com.ss.android.videoshop.mediaview;

import X.C0IPA;
import X.C0XNL;
import X.C1232900i4z;
import X.C1HSJ;
import X.C1HSV;
import X.C1HTI;
import X.C1HTL;
import X.C1HTM;
import X.C1HTO;
import X.C1HTQ;
import X.C21600619Yr;
import X.C2330251G3g;
import X.C2350681GtD;
import X.C2350701GtF;
import X.C2350721GtH;
import X.C2362191HSc;
import X.C915600ZpD;
import X.InterfaceC2362221HSf;
import X.InterfaceC2362341HSr;
import X.InterfaceC2362361HSt;
import X.InterfaceC915620ZpF;
import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.RectF;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.PixelCopy;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.videoshop.api.IPlayUrlConstructor;
import com.ss.android.videoshop.api.IVideoContext;
import com.ss.android.videoshop.api.IVideoEngineFactory;
import com.ss.android.videoshop.api.IVideoPlayListener;
import com.ss.android.videoshop.api.VideoShop;
import com.ss.android.videoshop.api.VideoStateInquirer;
import com.ss.android.videoshop.command.IVideoLayerCommand;
import com.ss.android.videoshop.controller.RefactorVideoController;
import com.ss.android.videoshop.controller.VideoController;
import com.ss.android.videoshop.entity.PlayEntity;
import com.ss.android.videoshop.log.VideoTraceState;
import com.ss.android.videoshop.log.VideoTracer;
import com.ss.android.videoshop.log.tracer.LogTracer;
import com.ss.android.videoshop.log.tracer.PathID;
import com.ss.android.videoshop.mediaview.VideoPatchLayout;
import com.ss.android.videoshop.settings.PlaySettings;
import com.ss.android.videoshop.utils.GlobalHandler;
import com.ss.android.videoshop.widget.CropStrategy;
import com.ss.ttm.player.PlaybackParams;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.VideoEngineInfos;
import com.ss.ttvideoengine.model.VideoInfo;
import com.ss.ttvideoengine.model.VideoModel;
import com.ss.ttvideoengine.model.VideoRef;
import com.ss.ttvideoengine.net.TTVNetClient;
import com.ss.ttvideoengine.utils.Error;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.functions.Function1;

/* loaded from: classes48.dex */
public class VideoPatchLayout extends FrameLayout implements InterfaceC915620ZpF, IVideoPlayListener, InterfaceC2362361HSt {
    public static boolean sDismissSurfaceViewUseDelay = true;
    public boolean asyncPosition;
    public boolean asyncRelease;
    public View blackCoverView;
    public boolean canPlayBackground;
    public boolean dismissCaptureViewWhenSurfaceCreated;
    public boolean isPlayNeedSurfaceValid;
    public Handler mSurfaceViewHandler;
    public boolean mVideoMethodOpt;
    public InterfaceC2362221HSf mVideoView;
    public C1HSV mVideoViewContainer;
    public final C1HTL mVideoViewFactory;
    public int mVideoViewType;
    public Lifecycle observedLifecycle;
    public C1232900i4z pendingActionManager;
    public PlaybackParams playBackParams;
    public PlayEntity playEntity;
    public Runnable playRunnable;
    public PlaySettings playSettings;
    public IPlayUrlConstructor playUrlConstructor;
    public int resolution;
    public boolean shouldPlay;
    public C1HTQ surfaceViewConfiger;
    public boolean tryToInterceptPlay;
    public TTVNetClient ttvNetClient;
    public boolean useBlackCover;
    public IVideoContext videoContext;
    public C1HSJ videoController;
    public C1HTM videoControllerFactory;
    public IVideoEngineFactory videoEngineFactory;
    public InterfaceC2362341HSr videoPlayConfiger;
    public List<IVideoPlayListener> videoPlayListeners;
    public long videoStopTimeStamp;

    /* renamed from: com_ss_android_videoshop_mediaview_VideoPatchLayout_-1119718238_android_view_PixelCopy_request, reason: not valid java name */
    public static void m993x113508c5(Surface surface, Bitmap bitmap, PixelCopy.OnPixelCopyFinishedListener onPixelCopyFinishedListener, Handler handler) {
        if (HeliosOptimize.shouldSkip(102104, PixelCopy.class)) {
            PixelCopy.request(surface, bitmap, onPixelCopyFinishedListener, handler);
            return;
        }
        Object[] objArr = {surface, bitmap, onPixelCopyFinishedListener, handler};
        if (HeliosOptimize.shouldSkip(102104, PixelCopy.class, objArr)) {
            PixelCopy.request(surface, bitmap, onPixelCopyFinishedListener, handler);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/view/Surface;Landroid/graphics/Bitmap;Landroid/view/PixelCopy$OnPixelCopyFinishedListener;Landroid/os/Handler;)V");
        extraInfo.setHashTokenValue(-1119718238);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(102104, "android/view/PixelCopy", "request", PixelCopy.class, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        PixelCopy.request(surface, bitmap, onPixelCopyFinishedListener, handler);
    }

    /* renamed from: com_ss_android_videoshop_mediaview_VideoPatchLayout_-1842760780_android_view_PixelCopy_request, reason: not valid java name */
    public static void m994x9890d9c3(Surface surface, Bitmap bitmap, PixelCopy.OnPixelCopyFinishedListener onPixelCopyFinishedListener, Handler handler) {
        if (HeliosOptimize.shouldSkip(102104, PixelCopy.class)) {
            PixelCopy.request(surface, bitmap, onPixelCopyFinishedListener, handler);
            return;
        }
        Object[] objArr = {surface, bitmap, onPixelCopyFinishedListener, handler};
        if (HeliosOptimize.shouldSkip(102104, PixelCopy.class, objArr)) {
            PixelCopy.request(surface, bitmap, onPixelCopyFinishedListener, handler);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/view/Surface;Landroid/graphics/Bitmap;Landroid/view/PixelCopy$OnPixelCopyFinishedListener;Landroid/os/Handler;)V");
        extraInfo.setHashTokenValue(-1842760780);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(102104, "android/view/PixelCopy", "request", PixelCopy.class, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        PixelCopy.request(surface, bitmap, onPixelCopyFinishedListener, handler);
    }

    public static void com_ss_android_videoshop_mediaview_VideoPatchLayout_1391980372_android_view_PixelCopy_request(Surface surface, Bitmap bitmap, PixelCopy.OnPixelCopyFinishedListener onPixelCopyFinishedListener, Handler handler) {
        if (HeliosOptimize.shouldSkip(102104, PixelCopy.class)) {
            PixelCopy.request(surface, bitmap, onPixelCopyFinishedListener, handler);
            return;
        }
        Object[] objArr = {surface, bitmap, onPixelCopyFinishedListener, handler};
        if (HeliosOptimize.shouldSkip(102104, PixelCopy.class, objArr)) {
            PixelCopy.request(surface, bitmap, onPixelCopyFinishedListener, handler);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/view/Surface;Landroid/graphics/Bitmap;Landroid/view/PixelCopy$OnPixelCopyFinishedListener;Landroid/os/Handler;)V");
        extraInfo.setHashTokenValue(1391980372);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(102104, "android/view/PixelCopy", "request", PixelCopy.class, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        PixelCopy.request(surface, bitmap, onPixelCopyFinishedListener, handler);
    }

    public boolean com_ss_android_videoshop_mediaview_VideoPatchLayout__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    public IVideoContext getVideoContext(Context context) {
        return null;
    }

    @Override // com.ss.android.videoshop.api.IFullScreenChangeListener
    public void handleOtherSensorRotateAnyway(boolean z, int i) {
    }

    public boolean interceptPlayWhenVideoInfoReady(VideoRef videoRef) {
        return false;
    }

    @Override // com.ss.android.videoshop.api.IVideoPlayListener
    public boolean onExecCommand(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, IVideoLayerCommand iVideoLayerCommand) {
        return false;
    }

    public void onFullScreen(boolean z, boolean z2) {
    }

    @Override // com.ss.android.videoshop.api.IFullScreenChangeListener
    public boolean onInterceptFullScreen(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, boolean z, int i, boolean z2) {
        return false;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_ss_android_videoshop_mediaview_VideoPatchLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public Lifecycle getObservedLifecycle() {
        return this.observedLifecycle;
    }

    public PlayEntity getPlayEntity() {
        return this.playEntity;
    }

    public PlaySettings getPlaySettings() {
        return this.playSettings;
    }

    public C1HSV getTextureContainer() {
        return this.mVideoViewContainer;
    }

    public InterfaceC2362341HSr getVideoPlayConfiger() {
        return this.videoPlayConfiger;
    }

    public long getVideoStopTimeStamp() {
        return this.videoStopTimeStamp;
    }

    public int getVideoViewType() {
        return this.mVideoViewType;
    }

    public boolean isUseBlackCover() {
        return this.useBlackCover;
    }

    public void applyOptTextureAlpha() {
        C1HSV c1hsv = this.mVideoViewContainer;
        if (c1hsv != null) {
            c1hsv.LJ();
        }
    }

    public void applyPreTextureAlpha() {
        C1HSV c1hsv = this.mVideoViewContainer;
        if (c1hsv != null) {
            c1hsv.LIZIZ();
        }
    }

    public int getCurrentPosition() {
        return getCurrentPosition(this.asyncPosition);
    }

    public int getTextureLayout() {
        return this.mVideoViewContainer.getTextureLayout();
    }

    public IVideoContext getVideoContext() {
        return this.videoContext;
    }

    public boolean isExecutingActionsEmpty() {
        return this.pendingActionManager.LIZJ();
    }

    public boolean isLoop() {
        return this.playSettings.isLoop();
    }

    public boolean isMute() {
        return this.playSettings.isMute();
    }

    public void clearBlackBackgroundIfUseSurfaceView() {
        if (isUseSurfaceView()) {
            setBackgroundColor(0);
        }
    }

    public int getDuration() {
        C1HSJ c1hsj = this.videoController;
        if (c1hsj == null) {
            return 0;
        }
        return c1hsj.getDuration();
    }

    public PlaybackParams getPlayBackParams() {
        C1HSJ c1hsj = this.videoController;
        if (c1hsj != null) {
            return c1hsj.getPlaybackParams();
        }
        return this.playBackParams;
    }

    public Surface getSurface() {
        InterfaceC2362221HSf interfaceC2362221HSf = this.mVideoView;
        if (interfaceC2362221HSf != null) {
            return interfaceC2362221HSf.getSurface();
        }
        return null;
    }

    public SurfaceHolder getSurfaceHolder() {
        InterfaceC2362221HSf interfaceC2362221HSf = this.mVideoView;
        if (interfaceC2362221HSf != null) {
            return interfaceC2362221HSf.getSurfaceHolder();
        }
        return null;
    }

    public TTVideoEngine getVideoEngine() {
        C1HSJ c1hsj = this.videoController;
        if (c1hsj != null) {
            return c1hsj.getVideoEngine();
        }
        return null;
    }

    public Bitmap getVideoFrame() {
        InterfaceC2362221HSf interfaceC2362221HSf = this.mVideoView;
        if (interfaceC2362221HSf != null) {
            return interfaceC2362221HSf.getBitmap();
        }
        return null;
    }

    public VideoStateInquirer getVideoStateInquirer() {
        C1HSJ c1hsj = this.videoController;
        if (c1hsj != null) {
            return c1hsj.getVideoStateInquirer();
        }
        return null;
    }

    public int getVideoViewMarginTop() {
        C1HSV c1hsv = this.mVideoViewContainer;
        if (c1hsv != null) {
            return c1hsv.getVideoViewMarginTop();
        }
        return -1;
    }

    public int getWatchedDuration() {
        C1HSJ c1hsj = this.videoController;
        if (c1hsj == null) {
            return 0;
        }
        return c1hsj.getWatchedDuration();
    }

    public boolean isPaused() {
        C1HSJ c1hsj = this.videoController;
        if (c1hsj != null && c1hsj.isPaused()) {
            return true;
        }
        return false;
    }

    public boolean isPlayCompleted() {
        C1HSJ c1hsj = this.videoController;
        if (c1hsj != null && c1hsj.isVideoPlayCompleted()) {
            return true;
        }
        return false;
    }

    public boolean isPlayed() {
        C1HSJ c1hsj = this.videoController;
        if (c1hsj != null && c1hsj.isPlayed()) {
            return true;
        }
        return false;
    }

    public boolean isPlaying() {
        C1HSJ c1hsj = this.videoController;
        if (c1hsj != null && c1hsj.isPlaying()) {
            return true;
        }
        return false;
    }

    public boolean isReleased() {
        C1HSJ c1hsj = this.videoController;
        if (c1hsj != null && !c1hsj.isReleased()) {
            return false;
        }
        return true;
    }

    public boolean isStarted() {
        C1HSJ c1hsj = this.videoController;
        if (c1hsj != null && c1hsj.isStarted()) {
            return true;
        }
        return false;
    }

    public boolean isUseSurfaceView() {
        int i = this.mVideoViewType;
        if (i == 1 || i == 2) {
            return true;
        }
        return false;
    }

    public boolean isZoomingEnabled() {
        C1HSV c1hsv = this.mVideoViewContainer;
        if (c1hsv != null && c1hsv.LIZ()) {
            return true;
        }
        return false;
    }

    public void pause() {
        this.shouldPlay = false;
        this.pendingActionManager.LIZ();
        C1HSJ c1hsj = this.videoController;
        if (c1hsj != null) {
            c1hsj.pause();
        }
    }

    public void release() {
        this.shouldPlay = false;
        C1HSJ c1hsj = this.videoController;
        if (c1hsj != null) {
            c1hsj.release();
        }
        this.pendingActionManager.LIZ();
    }

    public void setBlackBackgroundIfUseSurfaceView() {
        if (isUseSurfaceView()) {
            setBackgroundColor(ViewCompat.MEASURED_STATE_MASK);
        }
    }

    private boolean isActivityFinishing() {
        Activity activityLIZ = C21600619Yr.LIZ(getContext());
        if (activityLIZ != null && activityLIZ.isFinishing()) {
            return true;
        }
        return false;
    }

    private boolean isCorrectVideoView() {
        InterfaceC2362221HSf interfaceC2362221HSf = this.mVideoView;
        if (interfaceC2362221HSf == null) {
            return true;
        }
        if (this.surfaceViewConfiger == null) {
            this.surfaceViewConfiger = new C1HTQ() { // from class: X.1HTJ
            };
        }
        boolean z = interfaceC2362221HSf instanceof SurfaceView;
        this.surfaceViewConfiger.getClass();
        if (!z) {
            return true;
        }
        setUseSurfaceView(false);
        return false;
    }

    public void clearSurfaceIfSurfaceViewDetach() {
        if (this.videoController != null && getSurface() != null && getSurface().isValid()) {
            this.videoController.clearSurfaceIfUseSurfaceView();
        }
    }

    public void dismissCaptureFrameView() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("dismiss surface capture view mVideoViewContainer = ");
        sb.append(this.mVideoViewContainer);
        StringBuilderCache.release(sb);
        this.mVideoViewContainer.LJFF();
    }

    public void dismissCaptureViewWhenSurfaceCreated() {
        if (getSurface().isValid()) {
            dismissCaptureFrameView();
        } else {
            this.dismissCaptureViewWhenSurfaceCreated = true;
        }
    }

    public void dismissVideoView() {
        InterfaceC2362221HSf interfaceC2362221HSf = this.mVideoView;
        if (interfaceC2362221HSf != null && UIUtils.isViewVisible(interfaceC2362221HSf.getView())) {
            UIUtils.setViewVisibility(this.mVideoView.getView(), 8);
        }
    }

    public void doPlay() {
        VideoTracer.INS.trace(this.playEntity, VideoTraceState.VIDEO_PATCH_DO_PLAY, null, null, getVideoStateInquirer());
        this.videoController.play();
        if (!this.shouldPlay) {
            pause();
        }
    }

    public float getTextureScaleX() {
        if (this.mVideoViewType == 0) {
            InterfaceC2362221HSf interfaceC2362221HSf = this.mVideoView;
            if (interfaceC2362221HSf == null) {
                return 0.0f;
            }
            return interfaceC2362221HSf.getView().getScaleX();
        }
        C1HSV c1hsv = this.mVideoViewContainer;
        if (c1hsv == null) {
            return 0.0f;
        }
        return c1hsv.getVideoContainer().getScaleX();
    }

    public float getTextureScaleY() {
        if (this.mVideoViewType == 0) {
            InterfaceC2362221HSf interfaceC2362221HSf = this.mVideoView;
            if (interfaceC2362221HSf == null) {
                return 0.0f;
            }
            return interfaceC2362221HSf.getView().getScaleY();
        }
        C1HSV c1hsv = this.mVideoViewContainer;
        if (c1hsv == null) {
            return 0.0f;
        }
        return c1hsv.getVideoContainer().getScaleY();
    }

    public int getTextureViewHeight() {
        if (this.mVideoViewType == 0) {
            InterfaceC2362221HSf interfaceC2362221HSf = this.mVideoView;
            if (interfaceC2362221HSf == null) {
                return 0;
            }
            return interfaceC2362221HSf.getHeight();
        }
        C1HSV c1hsv = this.mVideoViewContainer;
        if (c1hsv == null) {
            return 0;
        }
        return c1hsv.getVideoContainer().getHeight();
    }

    public int getTextureViewWidth() {
        if (this.mVideoViewType == 0) {
            InterfaceC2362221HSf interfaceC2362221HSf = this.mVideoView;
            if (interfaceC2362221HSf == null) {
                return 0;
            }
            return interfaceC2362221HSf.getWidth();
        }
        C1HSV c1hsv = this.mVideoViewContainer;
        if (c1hsv == null) {
            return 0;
        }
        return c1hsv.getVideoContainer().getWidth();
    }

    public boolean isShouldPlay() {
        C1HSJ c1hsj = this.videoController;
        if ((c1hsj == null || !c1hsj.isShouldPlay()) && !this.shouldPlay) {
            return false;
        }
        return true;
    }

    public void play() {
        if (this.playEntity == null) {
            return;
        }
        this.shouldPlay = true;
        initVideoViewIfNeeded();
        releaseLastVideo();
        playInternal();
    }

    public void resumeProgressUpdate() {
        if (this.videoController == null) {
            this.videoController = newVideoController(this.videoContext);
        }
        if (this.videoController.isPlaying()) {
            this.videoController.resumeProgressUpdate();
        }
    }

    private void detachAllVideoView() {
        this.mVideoView.setSurfaceCallback(null);
        detachViewFromParent(this.mVideoViewContainer.getVideoContainer());
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this, this.mVideoViewContainer.getVideoContainer());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.videoshop.mediaview.VideoPatchLayout", "detachAllVideoView", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public void dismissVideoViewDelay() {
        if (!sDismissSurfaceViewUseDelay) {
            dismissVideoView();
            return;
        }
        if (this.mSurfaceViewHandler == null) {
            final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
            TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.0i7J
                @Override // android.os.Handler
                public final void handleMessage(Message message) {
                    try {
                        StackCarrier.replay(message);
                        super.handleMessage(message);
                        this.r.dismissVideoView();
                    } finally {
                        StackCarrier.restore();
                    }
                }
            };
            QmiHandler.setName2(transmitHandler, "VideoPatchLayout_dismissVideoViewDelay_mSurfaceViewHandler");
            this.mSurfaceViewHandler = transmitHandler;
        }
        this.mSurfaceViewHandler.sendEmptyMessageDelayed(0, 500L);
    }

    public C2362191HSc fetchVideoSnapshotInfo() {
        C1HSV c1hsv;
        C1HSJ c1hsj = this.videoController;
        if (c1hsj != null) {
            C2362191HSc c2362191HScFetchVideoSnapshotInfo = c1hsj.fetchVideoSnapshotInfo();
            if (c2362191HScFetchVideoSnapshotInfo != null && (c1hsv = this.mVideoViewContainer) != null && c1hsv.getVideoView() != null) {
                c2362191HScFetchVideoSnapshotInfo.LJIIIZ = this.mVideoViewContainer.getVideoHeight();
                c2362191HScFetchVideoSnapshotInfo.LJIIIIZZ = this.mVideoViewContainer.getVideoWidth();
            }
            return c2362191HScFetchVideoSnapshotInfo;
        }
        return null;
    }

    public RectF getTextureRealRectF() {
        if (this.mVideoViewType == 0) {
            if (this.mVideoView == null) {
                return null;
            }
            return new RectF(((C2350721GtH) this.mVideoView).getViewRect());
        }
        C1HSV c1hsv = this.mVideoViewContainer;
        if (c1hsv == null) {
            return null;
        }
        return ((C2350701GtF) c1hsv).getViewRect();
    }

    private void setControllerParams() {
        IVideoEngineFactory iVideoEngineFactory = this.videoEngineFactory;
        if (iVideoEngineFactory != null) {
            this.videoController.setVideoEngineFactory(iVideoEngineFactory);
        }
        TTVNetClient tTVNetClient = this.ttvNetClient;
        if (tTVNetClient != null) {
            this.videoController.setTtvNetClient(tTVNetClient);
        }
        this.videoController.setTryToInterceptPlay(this.tryToInterceptPlay);
        this.videoController.setLoop(this.playSettings.isLoop());
        this.videoController.setVideoPlayListener(this);
        this.videoController.setRenderMode(this.playSettings.getRenderMode());
        this.videoController.setPlayEntity(this.playEntity);
        this.videoController.setPlaybackParams(this.playBackParams);
        this.videoController.setVideoPlayConfiger(this);
        this.videoController.setPlayUrlConstructor(this.playUrlConstructor);
        this.videoController.setAsyncPosition(this.asyncPosition);
        this.videoController.setAsyncRelease(this.asyncRelease);
        this.videoController.setVideoMethodOpt(this.mVideoMethodOpt);
        this.videoController.setRememberVideoPosition(this.playSettings.isKeepPosition());
        InterfaceC2362221HSf interfaceC2362221HSf = this.mVideoView;
        if (interfaceC2362221HSf != null) {
            interfaceC2362221HSf.setPlayEntity(this.playEntity);
        }
    }

    @Override // X.InterfaceC915620ZpF
    public void onSurfaceChanged() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onSurfaceChanged setSurface vid:");
        sb.append(this.playEntity.getVideoId());
        sb.append(" title:");
        sb.append(this.playEntity.getTitle());
        sb.append("hash:");
        sb.append(this.videoController.hashCode());
        sb.append(" VideoViewType = ");
        sb.append(this.mVideoViewType);
        StringBuilderCache.release(sb);
        C1HSJ c1hsj = this.videoController;
        if (c1hsj != null && this.mVideoViewType == 2) {
            c1hsj.setSurface(getSurface());
        }
    }

    @Override // X.InterfaceC915620ZpF
    public void onSurfaceDestroyed() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onSurfaceDestroyed setSurface vid:");
        sb.append(this.playEntity.getVideoId());
        sb.append(" title:");
        sb.append(this.playEntity.getTitle());
        sb.append("hash:");
        sb.append(this.videoController.hashCode());
        sb.append(" VideoViewType = ");
        sb.append(this.mVideoViewType);
        StringBuilderCache.release(sb);
        C1HSJ c1hsj = this.videoController;
        if (c1hsj != null && this.mVideoViewType == 2) {
            c1hsj.setSurface(null);
        }
    }

    public void releaseLastVideo() {
        C1HSJ c1hsj = this.videoController;
        if (c1hsj == null) {
            C1HSJ c1hsjNewVideoController = newVideoController(this.videoContext);
            this.videoController = c1hsjNewVideoController;
            c1hsjNewVideoController.setVideoViewType(this.mVideoViewType);
            return;
        }
        PlayEntity playEntity = c1hsj.getPlayEntity();
        if (playEntity == null || playEntity.equals(this.playEntity)) {
            return;
        }
        C21600619Yr.LIZIZ(playEntity, "play_next");
        this.videoController.release();
        if (!isUseSurfaceView() || this.videoController.isPlayed() || !UIUtils.isViewVisible(this.mVideoView.getView())) {
            return;
        }
        dismissVideoView();
    }

    public void initVideoViewIfNeeded() {
        boolean z;
        C1HSV c2350701GtF;
        PlaySettings playSettings;
        if (this.mVideoView != null) {
            if (!isCorrectVideoView() && VideoShop.onlyHDRUseSurfaceView) {
                detachAllVideoView();
                z = true;
            } else {
                return;
            }
        } else {
            z = false;
        }
        C1HTL c1htl = this.mVideoViewFactory;
        c1htl.LIZ = this.mVideoViewType;
        Context context = getContext();
        if (c1htl.LIZ == 0) {
            c2350701GtF = new C2350681GtD(context);
        } else {
            c2350701GtF = new C2350701GtF(context);
        }
        this.mVideoViewContainer = c2350701GtF;
        setTextureLayout(this.playSettings.getTextureLayout());
        Object obj = this.mVideoViewContainer;
        if (obj instanceof C2350681GtD) {
            ((View) obj).setBackgroundColor(this.playSettings.getBackgroundColor());
        }
        InterfaceC2362221HSf videoView = this.mVideoViewContainer.getVideoView();
        this.mVideoView = videoView;
        videoView.setSurfaceCallback(this);
        this.blackCoverView = this.mVideoViewContainer.getBlackCoverView();
        if (!isUseBlackCover()) {
            this.blackCoverView.setVisibility(8);
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        addView(this.mVideoViewContainer.getVideoContainer(), 0, layoutParams);
        UIUtils.setViewVisibility(this.mVideoViewContainer.getVideoContainer(), 8);
        if (z && (playSettings = this.playSettings) != null) {
            this.mVideoViewContainer.setTextureLayout(playSettings.getTextureLayout());
        }
    }

    @Override // X.InterfaceC915620ZpF
    public void onSurfaceCreated() {
        if (this.videoController != null) {
            if (this.playEntity != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onSurfaceCreated setSurface vid:");
                sb.append(this.playEntity.getVideoId());
                sb.append(" title:");
                sb.append(this.playEntity.getTitle());
                sb.append("hash:");
                sb.append(this.videoController.hashCode());
                sb.append(" VideoViewType = ");
                sb.append(this.mVideoViewType);
                StringBuilderCache.release(sb);
            }
            if (this.playSettings.isSurfaceDelay() && this.mVideoViewType == 0) {
                Surface surface = getSurface();
                if (surface != null && surface.isValid()) {
                    this.videoController.setSurface(surface);
                }
            } else {
                int i = this.mVideoViewType;
                if (i == 0 || i == 2) {
                    this.videoController.setSurface(getSurface());
                }
                if (this.mVideoViewType == 1 && this.videoController.isPrepared() && !this.videoController.isRenderStarted()) {
                    this.videoController.setSurfaceHolder(getSurfaceHolder());
                }
                this.pendingActionManager.LIZIZ();
            }
        }
        VideoTracer videoTracer = VideoTracer.INS;
        PlayEntity playEntity = this.playEntity;
        VideoTraceState videoTraceState = VideoTraceState.SURFACE_AVAILABLE;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("VideoViewType = ");
        sb2.append(this.mVideoViewType);
        videoTracer.trace(playEntity, videoTraceState, StringBuilderCache.release(sb2), null, getVideoStateInquirer());
        if (this.dismissCaptureViewWhenSurfaceCreated && isUseSurfaceView()) {
            GlobalHandler.getMainHandler().post(new Runnable() { // from class: X.1HSC
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.dismissCaptureFrameView();
                }
            });
            this.dismissCaptureViewWhenSurfaceCreated = false;
        }
    }

    public void playInternal() {
        if (isActivityFinishing() && !this.canPlayBackground) {
            return;
        }
        VideoTracer.INS.trace(this.playEntity, VideoTraceState.VIDEO_PATCH_PLAY_INTERNAL, null, null, getVideoStateInquirer());
        PlaySettings playSettings = this.playSettings;
        if (playSettings != null) {
            if (this.mVideoViewType == 0) {
                ((C2350721GtH) this.mVideoView).setReuseSurfaceTexture(playSettings.isReuseTexture());
            }
            setMute(this.playSettings.isMute());
            this.isPlayNeedSurfaceValid = this.playSettings.isPlayNeedSurfaceValid();
        }
        setControllerParams();
        if (this.playEntity.isMusic()) {
            UIUtils.setViewVisibility(this.mVideoView.getView(), 8);
            doPlay();
            return;
        }
        setBlackBackgroundIfUseSurfaceView();
        UIUtils.setViewVisibility(this, 0);
        Handler handler = this.mSurfaceViewHandler;
        if (handler != null) {
            QmiHandler.removeMessages2(handler, 0);
        }
        UIUtils.setViewVisibility(this.mVideoView.getView(), 0);
        UIUtils.setViewVisibility(this.mVideoViewContainer.getVideoContainer(), 0);
        dismissCaptureFrameView();
        if ((!this.playSettings.isSurfaceDelay() || this.mVideoViewType != 0) && this.isPlayNeedSurfaceValid) {
            execAction(this.playRunnable);
            return;
        }
        if (isUseSurfaceView()) {
            this.videoController.setSurfaceHolder(getSurfaceHolder());
        } else {
            Surface surface = getSurface();
            if (surface != null && surface.isValid()) {
                this.videoController.setSurface(getSurface());
            }
        }
        doPlay();
    }

    public void setPlayNeedSurfaceValid(boolean z) {
        this.isPlayNeedSurfaceValid = z;
    }

    public void setSurfaceViewConfiger(C1HTQ c1htq) {
        this.surfaceViewConfiger = c1htq;
    }

    public void setVideoContext(IVideoContext iVideoContext) {
        this.videoContext = iVideoContext;
    }

    public void setVideoEngineFactory(IVideoEngineFactory iVideoEngineFactory) {
        this.videoEngineFactory = iVideoEngineFactory;
    }

    public void setVideoMethodOpt(boolean z) {
        this.mVideoMethodOpt = z;
    }

    public void setVideoViewType(int i) {
        this.mVideoViewType = i;
    }

    public void observeLifeCycle(Lifecycle lifecycle) {
        if (lifecycle != null) {
            this.observedLifecycle = lifecycle;
        }
    }

    public void setOptimizeBlackSide(boolean z) {
        C1HSV c1hsv = this.mVideoViewContainer;
        if (c1hsv != null) {
            c1hsv.setOptimizeBlackSide(z);
        }
    }

    public void setOptimizeNormalFillScreen(boolean z) {
        C1HSV c1hsv = this.mVideoViewContainer;
        if (c1hsv != null) {
            c1hsv.setOptimizeNormalFillScreen(z);
        }
    }

    public void setStartTime(int i) {
        C1HSJ c1hsj = this.videoController;
        if (c1hsj != null) {
            c1hsj.setStartTime(i);
        }
    }

    public void setTextureCropStrategy(CropStrategy cropStrategy) {
        C1HSV c1hsv = this.mVideoViewContainer;
        if (c1hsv != null) {
            c1hsv.setCropStrategy(cropStrategy);
        }
    }

    public void setTextureLayout(int i) {
        setTextureLayout(i, null);
    }

    public void setZoomingEnabled(boolean z) {
        C1HSV c1hsv = this.mVideoViewContainer;
        if (c1hsv != null) {
            c1hsv.setZoomingEnabled(z);
        }
    }

    public void unregisterVideoPlayListener(IVideoPlayListener iVideoPlayListener) {
        if (iVideoPlayListener != null) {
            this.videoPlayListeners.remove(iVideoPlayListener);
        }
    }

    public int getCurrentPosition(boolean z) {
        C1HSJ c1hsj = this.videoController;
        if (c1hsj == null) {
            return 0;
        }
        return c1hsj.getCurrentPosition(z);
    }

    public boolean interceptPlay(NetworkUtils.NetworkType networkType) {
        InterfaceC2362341HSr interfaceC2362341HSr = this.videoPlayConfiger;
        if (interfaceC2362341HSr != null) {
            return interfaceC2362341HSr.interceptPlay(networkType);
        }
        return false;
    }

    public void registerVideoPlayListener(IVideoPlayListener iVideoPlayListener) {
        if (iVideoPlayListener != null && !this.videoPlayListeners.contains(iVideoPlayListener)) {
            this.videoPlayListeners.add(iVideoPlayListener);
        }
    }

    public void seekTo(long j) {
        C1HSJ c1hsj;
        if (j >= 0 && (c1hsj = this.videoController) != null) {
            c1hsj.seekTo(j);
        }
    }

    public void setAsyncPosition(boolean z) {
        this.asyncPosition = z;
        C1HSJ c1hsj = this.videoController;
        if (c1hsj != null) {
            c1hsj.setAsyncPosition(z);
        }
    }

    public void setAsyncRelease(boolean z) {
        this.asyncRelease = z;
        C1HSJ c1hsj = this.videoController;
        if (c1hsj != null) {
            c1hsj.setAsyncRelease(z);
        }
    }

    public void setLoop(boolean z) {
        this.playSettings.setLoop(z);
        C1HSJ c1hsj = this.videoController;
        if (c1hsj != null) {
            c1hsj.setLoop(z);
        }
    }

    public void setMute(boolean z) {
        this.playSettings.setMute(z);
        C1HSJ c1hsj = this.videoController;
        if (c1hsj != null) {
            c1hsj.setMute(z);
        }
    }

    public void setPlayBackParams(PlaybackParams playbackParams) {
        this.playBackParams = playbackParams;
        C1HSJ c1hsj = this.videoController;
        if (c1hsj != null) {
            c1hsj.setPlaybackParams(playbackParams);
        }
    }

    public void setPlayEntity(PlayEntity playEntity) {
        this.playEntity = playEntity;
        if (playEntity != null) {
            this.playSettings = playEntity.getPlaySettings();
        }
        this.shouldPlay = false;
    }

    public void setPlayUrlConstructor(IPlayUrlConstructor iPlayUrlConstructor) {
        this.playUrlConstructor = iPlayUrlConstructor;
        C1HSJ c1hsj = this.videoController;
        if (c1hsj != null) {
            c1hsj.setPlayUrlConstructor(iPlayUrlConstructor);
        }
    }

    public void setRenderMode(int i) {
        this.playSettings.setRenderMode(i);
        C1HSJ c1hsj = this.videoController;
        if (c1hsj != null) {
            c1hsj.setRenderMode(i);
        }
    }

    public void setTryToInterceptPlay(boolean z) {
        this.tryToInterceptPlay = z;
        C1HSJ c1hsj = this.videoController;
        if (c1hsj != null) {
            c1hsj.setTryToInterceptPlay(z);
        }
    }

    public void setTtvNetClient(TTVNetClient tTVNetClient) {
        this.ttvNetClient = tTVNetClient;
        C1HSJ c1hsj = this.videoController;
        if (c1hsj != null) {
            c1hsj.setTtvNetClient(tTVNetClient);
        }
    }

    public void setUseBlackCover(boolean z) {
        this.useBlackCover = z;
        if (!z) {
            UIUtils.setViewVisibility(this.blackCoverView, 8);
        }
    }

    public void setVideoContext(Function1<Context, IVideoContext> function1) {
        if (function1 != null) {
            this.videoContext = function1.invoke(getContext());
        }
    }

    public void setVideoPlayConfiger(InterfaceC2362341HSr interfaceC2362341HSr) {
        this.videoPlayConfiger = interfaceC2362341HSr;
        C1HSJ c1hsj = this.videoController;
        if (c1hsj != null) {
            c1hsj.setVideoPlayConfiger(this);
        }
    }

    private C1HSJ newVideoController(IVideoContext iVideoContext) {
        this.videoControllerFactory.getClass();
        if (VideoShop.isUseRefControllerEnable()) {
            return new RefactorVideoController(iVideoContext);
        }
        return new VideoController(iVideoContext);
    }

    public Bitmap getVideoFrame(Bitmap bitmap) {
        InterfaceC2362221HSf interfaceC2362221HSf = this.mVideoView;
        if (interfaceC2362221HSf != null) {
            return interfaceC2362221HSf.getBitmap(bitmap);
        }
        return null;
    }

    public boolean isVideoShouldUseSurfaceView(PlayEntity playEntity) {
        if (VideoShop.onlyHDRUseSurfaceView) {
            C1HTQ c1htq = this.surfaceViewConfiger;
            if (c1htq != null) {
                c1htq.getClass();
            }
            return false;
        }
        return isUseSurfaceView();
    }

    @Override // X.InterfaceC2362341HSr
    public VideoInfo selectVideoInfoToPlay(VideoRef videoRef) {
        VideoInfo videoInfoSelectVideoInfoToPlay;
        InterfaceC2362341HSr interfaceC2362341HSr = this.videoPlayConfiger;
        if (interfaceC2362341HSr != null) {
            videoInfoSelectVideoInfoToPlay = interfaceC2362341HSr.selectVideoInfoToPlay(videoRef);
        } else {
            videoInfoSelectVideoInfoToPlay = C0IPA.LIZJ(videoRef).get(Resolution.Standard.getIndex());
        }
        updateVideoSize(videoInfoSelectVideoInfoToPlay);
        return videoInfoSelectVideoInfoToPlay;
    }

    public void setReleaseEngineEnabled(boolean z) {
        if (this.videoController == null) {
            C1HSJ c1hsjNewVideoController = newVideoController(this.videoContext);
            this.videoController = c1hsjNewVideoController;
            c1hsjNewVideoController.setVideoViewType(this.mVideoViewType);
        }
        this.videoController.setReleaseEngineEnabled(z);
    }

    public void setUseSurfaceView(boolean z) {
        if (z) {
            if (Build.VERSION.SDK_INT < 24) {
                this.mVideoViewType = 2;
            } else {
                this.mVideoViewType = 1;
            }
        } else {
            this.mVideoViewType = 0;
        }
        C1HSJ c1hsj = this.videoController;
        if (c1hsj != null) {
            c1hsj.setVideoViewType(this.mVideoViewType);
        }
    }

    public void setVideoEngine(TTVideoEngine tTVideoEngine) {
        if (this.videoController == null) {
            C1HSJ c1hsjNewVideoController = newVideoController(this.videoContext);
            this.videoController = c1hsjNewVideoController;
            c1hsjNewVideoController.setVideoViewType(this.mVideoViewType);
        }
        this.videoController.setVideoEngine(tTVideoEngine);
    }

    public void execAction(Runnable runnable) {
        if (runnable == null) {
            return;
        }
        Surface surface = getSurface();
        if (surface != null && surface.isValid()) {
            runnable.run();
            return;
        }
        C1232900i4z c1232900i4z = this.pendingActionManager;
        if (c1232900i4z.LIZ == null) {
            c1232900i4z.LIZ = new ArrayList();
        }
        ((ArrayList) c1232900i4z.LIZ).add(runnable);
    }

    public void initView(Context context) {
        this.pendingActionManager = new C1232900i4z();
        this.videoContext = getVideoContext(context);
        this.videoControllerFactory = new C1HTM();
        ComponentCallbacks2 componentCallbacks2LIZ = C21600619Yr.LIZ(context);
        if (componentCallbacks2LIZ instanceof LifecycleOwner) {
            this.observedLifecycle = ((LifecycleOwner) componentCallbacks2LIZ).getLifecycle();
        }
    }

    @Override // com.ss.android.videoshop.api.IVideoEngineStateListener
    public void onUpdateVideoSize(VideoInfo videoInfo) {
        if (videoInfo != null) {
            LogTracer.INS.addTrace(this.playEntity, C2330251G3g.LIZIZ("OnUpdateVideoSize", PathID.PLAY, 6));
            int valueInt = videoInfo.getValueInt(1);
            int valueInt2 = videoInfo.getValueInt(2);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onUpdateVideoSize width:");
            sb.append(valueInt);
            sb.append(" height:");
            sb.append(valueInt2);
            StringBuilderCache.release(sb);
            this.mVideoViewContainer.setVideoSize(valueInt, valueInt2);
        }
    }

    public void resumeVideoSnapshotInfo(C2362191HSc c2362191HSc) {
        if (c2362191HSc == null) {
            return;
        }
        if (this.videoController == null) {
            C1HSJ c1hsjNewVideoController = newVideoController(this.videoContext);
            this.videoController = c1hsjNewVideoController;
            c1hsjNewVideoController.setVideoViewType(this.mVideoViewType);
        }
        C1HSV c1hsv = this.mVideoViewContainer;
        if (c1hsv != null && c1hsv.getVideoView() != null) {
            this.mVideoViewContainer.setVideoSize(c2362191HSc.LJIIIIZZ, c2362191HSc.LJIIIZ);
        }
        this.videoController.setVideoPlayListener(this);
        this.videoController.resumeVideoSnapshotInfo(c2362191HSc);
    }

    @Override // X.InterfaceC2362341HSr
    public VideoInfo selectVideoInfoToPlay(VideoModel videoModel) {
        VideoRef videoRef;
        VideoInfo videoInfoSelectVideoInfoToPlay;
        LogTracer.INS.addTrace(this.playEntity, C2330251G3g.LIZIZ("SelectVideoInfoToPlay", PathID.PLAY, 6));
        if (videoModel != null) {
            videoRef = videoModel.getVideoRef();
        } else {
            videoRef = null;
        }
        InterfaceC2362341HSr interfaceC2362341HSr = this.videoPlayConfiger;
        if (interfaceC2362341HSr != null) {
            videoInfoSelectVideoInfoToPlay = interfaceC2362341HSr.selectVideoInfoToPlay(videoModel);
        } else {
            videoInfoSelectVideoInfoToPlay = C0IPA.LIZJ(videoRef).get(Resolution.Standard.getIndex());
        }
        updateVideoSize(videoInfoSelectVideoInfoToPlay);
        return videoInfoSelectVideoInfoToPlay;
    }

    public VideoPatchLayout(Context context) {
        super(context);
        this.mVideoViewFactory = new C1HTL();
        this.canPlayBackground = false;
        this.playSettings = PlaySettings.getDefaultSettings();
        this.mVideoViewType = 0;
        this.videoPlayListeners = new CopyOnWriteArrayList();
        this.useBlackCover = true;
        this.shouldPlay = true;
        this.isPlayNeedSurfaceValid = true;
        this.mVideoMethodOpt = false;
        this.dismissCaptureViewWhenSurfaceCreated = false;
        this.playRunnable = new Runnable() { // from class: X.1HSg
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                VideoPatchLayout videoPatchLayout = this.a;
                int i = videoPatchLayout.mVideoViewType;
                if (i != 0 && i != 2) {
                    videoPatchLayout.videoController.setSurfaceHolder(videoPatchLayout.getSurfaceHolder());
                } else {
                    videoPatchLayout.videoController.setSurface(videoPatchLayout.getSurface());
                }
                this.a.doPlay();
            }
        };
        initView(context);
    }

    public void updateVideoSize(VideoInfo videoInfo) {
        if (videoInfo != null && videoInfo.getResolution() != Resolution.Auto) {
            LogTracer.INS.addTrace(this.playEntity, C2330251G3g.LIZIZ("UpdateVideoSize", PathID.PLAY, 6));
            int valueInt = videoInfo.getValueInt(1);
            int valueInt2 = videoInfo.getValueInt(2);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("selectVideoInfoToPlay width:");
            sb.append(valueInt);
            sb.append(" height:");
            sb.append(valueInt2);
            StringBuilderCache.release(sb);
            this.mVideoViewContainer.setVideoSize(valueInt, valueInt2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void getVideoFrame(final C1HTI c1hti) {
        InterfaceC2362221HSf interfaceC2362221HSf = this.mVideoView;
        if (interfaceC2362221HSf == 0) {
            c1hti.LIZ(null);
            return;
        }
        if (interfaceC2362221HSf instanceof SurfaceView) {
            if (Build.VERSION.SDK_INT >= 24) {
                if (interfaceC2362221HSf.getSurface() != null && this.mVideoView.getSurface().isValid()) {
                    if (this.mVideoView.getView().getWidth() > 0 && this.mVideoView.getView().getWidth() > 0) {
                        final Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(this.mVideoView.getWidth(), this.mVideoView.getWidth(), Bitmap.Config.ARGB_8888);
                        com_ss_android_videoshop_mediaview_VideoPatchLayout_1391980372_android_view_PixelCopy_request(this.mVideoView.getSurface(), bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, new PixelCopy.OnPixelCopyFinishedListener() { // from class: X.1HSw
                            @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
                            public final void onPixelCopyFinished(int i) {
                                C1HTI c1hti2 = c1hti;
                                if (c1hti2 != null) {
                                    c1hti2.LIZ(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                                }
                            }
                        }, getHandler());
                        return;
                    } else {
                        c1hti.LIZ(null);
                        return;
                    }
                }
                if (c1hti != null) {
                    c1hti.LIZ(null);
                    return;
                }
                return;
            }
            if (c1hti == null) {
                return;
            }
            c1hti.LIZ(this.videoController.captureVideoCurrentFrame());
            return;
        }
        c1hti.LIZ(((TextureView) interfaceC2362221HSf).getBitmap());
    }

    public void setResolution(Resolution resolution, boolean z) {
        C1HSJ c1hsj = this.videoController;
        if (c1hsj != null) {
            c1hsj.setResolution(resolution, z);
        }
    }

    public void setVolume(float f, float f2) {
        C1HSJ c1hsj = this.videoController;
        if (c1hsj != null) {
            c1hsj.setVolume(f, f2);
        }
    }

    public void setTextureLayout(int i, C1HTO c1hto) {
        PlaySettings playSettings = this.playSettings;
        if (playSettings != null) {
            playSettings.setTextureLayout(i);
        }
        C1HSV c1hsv = this.mVideoViewContainer;
        if (c1hsv != null) {
            c1hsv.LIZLLL(i);
        }
    }

    public void setVideoSize(int i, int i2) {
        C1HSV c1hsv;
        if (i > 0 && i2 > 0 && (c1hsv = this.mVideoViewContainer) != null) {
            c1hsv.setVideoSize(i, i2);
        }
    }

    public void onBufferEnd(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
        Iterator<IVideoPlayListener> it = this.videoPlayListeners.iterator();
        while (it.hasNext()) {
            it.next().onBufferEnd(videoStateInquirer, playEntity);
        }
    }

    public void onBufferStart(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
        Iterator<IVideoPlayListener> it = this.videoPlayListeners.iterator();
        while (it.hasNext()) {
            it.next().onBufferStart(videoStateInquirer, playEntity);
        }
    }

    public void onFirstPlayStart(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
        Iterator<IVideoPlayListener> it = this.videoPlayListeners.iterator();
        while (it.hasNext()) {
            it.next().onFirstPlayStart(videoStateInquirer, playEntity);
        }
    }

    public void onPreRenderStart(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
        Iterator<IVideoPlayListener> it = this.videoPlayListeners.iterator();
        while (it.hasNext()) {
            it.next().onPreRenderStart(videoStateInquirer, playEntity);
        }
    }

    public void onPrepare(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
        Iterator<IVideoPlayListener> it = this.videoPlayListeners.iterator();
        while (it.hasNext()) {
            it.next().onPrepare(videoStateInquirer, playEntity);
        }
    }

    public void onPrepared(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
        Iterator<IVideoPlayListener> it = this.videoPlayListeners.iterator();
        while (it.hasNext()) {
            it.next().onPrepared(videoStateInquirer, playEntity);
        }
    }

    public void onRenderStart(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
        UIUtils.setViewVisibility(this.blackCoverView, 8);
        Iterator<IVideoPlayListener> it = this.videoPlayListeners.iterator();
        while (it.hasNext()) {
            it.next().onRenderStart(videoStateInquirer, playEntity);
        }
    }

    public void onVideoCompleted(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
        Iterator<IVideoPlayListener> it = this.videoPlayListeners.iterator();
        while (it.hasNext()) {
            it.next().onVideoCompleted(videoStateInquirer, playEntity);
        }
    }

    public void onVideoPause(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
        Iterator<IVideoPlayListener> it = this.videoPlayListeners.iterator();
        while (it.hasNext()) {
            it.next().onVideoPause(videoStateInquirer, playEntity);
        }
    }

    public void onVideoPlay(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
        Iterator<IVideoPlayListener> it = this.videoPlayListeners.iterator();
        while (it.hasNext()) {
            it.next().onVideoPlay(videoStateInquirer, playEntity);
        }
    }

    public void onVideoPreCompleted(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
        Iterator<IVideoPlayListener> it = this.videoPlayListeners.iterator();
        while (it.hasNext()) {
            it.next().onVideoPreCompleted(videoStateInquirer, playEntity);
        }
    }

    public static boolean com_ss_android_videoshop_mediaview_VideoPatchLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(VideoPatchLayout videoPatchLayout, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(videoPatchLayout.com_ss_android_videoshop_mediaview_VideoPatchLayout__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, videoPatchLayout);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.videoshop.mediaview.VideoPatchLayout", "com_ss_android_videoshop_mediaview_VideoPatchLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public Bitmap getVideoFrame(int i, int i2) {
        if (i > 0 && i2 > 0) {
            InterfaceC2362221HSf interfaceC2362221HSf = this.mVideoView;
            if (interfaceC2362221HSf != null) {
                return interfaceC2362221HSf.getBitmap(i, i2);
            }
            return null;
        }
        return getVideoFrame();
    }

    public void onEngineInitPlay(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
        LogTracer.INS.addTrace(this.playEntity, C2330251G3g.LIZIZ("OnEngineInitPlay", PathID.PLAY, 6));
        if (this.useBlackCover) {
            UIUtils.setViewVisibility(this.blackCoverView, 0);
        }
        Iterator<IVideoPlayListener> it = this.videoPlayListeners.iterator();
        while (it.hasNext()) {
            it.next().onEngineInitPlay(videoStateInquirer, playEntity);
        }
    }

    public void onVideoPreRelease(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
        this.playBackParams = null;
        InterfaceC2362221HSf interfaceC2362221HSf = this.mVideoView;
        if (interfaceC2362221HSf != null) {
            interfaceC2362221HSf.setPlayEntity(null);
        }
        Iterator<IVideoPlayListener> it = this.videoPlayListeners.iterator();
        while (it.hasNext()) {
            it.next().onVideoPreRelease(videoStateInquirer, playEntity);
        }
    }

    public void onVideoReleased(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
        if (this.useBlackCover) {
            UIUtils.setViewVisibility(this.blackCoverView, 0);
        }
        Iterator<IVideoPlayListener> it = this.videoPlayListeners.iterator();
        while (it.hasNext()) {
            it.next().onVideoReleased(videoStateInquirer, playEntity);
        }
    }

    public void onVideoReplay(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
        LogTracer.INS.addTrace(this.playEntity, C2330251G3g.LIZIZ("OnVideoReplay", PathID.PLAY, 6));
        Iterator<IVideoPlayListener> it = this.videoPlayListeners.iterator();
        while (it.hasNext()) {
            it.next().onVideoReplay(videoStateInquirer, playEntity);
        }
    }

    public void onVideoRetry(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
        LogTracer.INS.addTrace(this.playEntity, C2330251G3g.LIZIZ("OnVideoRetry", PathID.PLAY, 6));
        Iterator<IVideoPlayListener> it = this.videoPlayListeners.iterator();
        while (it.hasNext()) {
            it.next().onVideoRetry(videoStateInquirer, playEntity);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void getVideoFrame(final C1HTI c1hti, final Bitmap bitmap) {
        InterfaceC2362221HSf interfaceC2362221HSf = this.mVideoView;
        if (interfaceC2362221HSf == 0) {
            c1hti.LIZ(null);
            return;
        }
        if (interfaceC2362221HSf instanceof SurfaceView) {
            if (Build.VERSION.SDK_INT >= 24) {
                if (interfaceC2362221HSf.getSurface() != null && this.mVideoView.getSurface().isValid()) {
                    m993x113508c5(this.mVideoView.getSurface(), bitmap, new PixelCopy.OnPixelCopyFinishedListener() { // from class: X.1HSx
                        @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
                        public final void onPixelCopyFinished(int i) {
                            C1HTI c1hti2 = c1hti;
                            if (c1hti2 != null) {
                                c1hti2.LIZ(bitmap);
                            }
                        }
                    }, getHandler());
                    return;
                } else {
                    if (c1hti != null) {
                        c1hti.LIZ(null);
                        return;
                    }
                    return;
                }
            }
            if (c1hti == null) {
                return;
            }
            c1hti.LIZ(this.videoController.captureVideoCurrentFrame());
            return;
        }
        c1hti.LIZ(((TextureView) interfaceC2362221HSf).getBitmap(bitmap));
    }

    public VideoPatchLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mVideoViewFactory = new C1HTL();
        this.canPlayBackground = false;
        this.playSettings = PlaySettings.getDefaultSettings();
        this.mVideoViewType = 0;
        this.videoPlayListeners = new CopyOnWriteArrayList();
        this.useBlackCover = true;
        this.shouldPlay = true;
        this.isPlayNeedSurfaceValid = true;
        this.mVideoMethodOpt = false;
        this.dismissCaptureViewWhenSurfaceCreated = false;
        this.playRunnable = new Runnable() { // from class: X.1HSg
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                VideoPatchLayout videoPatchLayout = this.a;
                int i = videoPatchLayout.mVideoViewType;
                if (i != 0 && i != 2) {
                    videoPatchLayout.videoController.setSurfaceHolder(videoPatchLayout.getSurfaceHolder());
                } else {
                    videoPatchLayout.videoController.setSurface(videoPatchLayout.getSurface());
                }
                this.a.doPlay();
            }
        };
        initView(context);
    }

    public void onBufferCount(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, int i) {
        Iterator<IVideoPlayListener> it = this.videoPlayListeners.iterator();
        while (it.hasNext()) {
            it.next().onBufferCount(videoStateInquirer, playEntity, i);
        }
    }

    public void onBufferingUpdate(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, int i) {
        Iterator<IVideoPlayListener> it = this.videoPlayListeners.iterator();
        while (it.hasNext()) {
            it.next().onBufferingUpdate(videoStateInquirer, playEntity, i);
        }
    }

    public void onError(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, Error error) {
        Iterator<IVideoPlayListener> it = this.videoPlayListeners.iterator();
        while (it.hasNext()) {
            it.next().onError(videoStateInquirer, playEntity, error);
        }
    }

    public void onFetchVideoModel(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, boolean z) {
        Iterator<IVideoPlayListener> it = this.videoPlayListeners.iterator();
        while (it.hasNext()) {
            it.next().onFetchVideoModel(videoStateInquirer, playEntity, z);
        }
    }

    public void onLoadStateChanged(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, int i) {
        Iterator<IVideoPlayListener> it = this.videoPlayListeners.iterator();
        while (it.hasNext()) {
            it.next().onLoadStateChanged(videoStateInquirer, playEntity, i);
        }
    }

    public void onPreVideoSeek(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, long j) {
        Iterator<IVideoPlayListener> it = this.videoPlayListeners.iterator();
        while (it.hasNext()) {
            it.next().onPreVideoSeek(videoStateInquirer, playEntity, j);
        }
    }

    public void onRenderSeekComplete(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, boolean z) {
        Iterator<IVideoPlayListener> it = this.videoPlayListeners.iterator();
        while (it.hasNext()) {
            it.next().onVideoSeekComplete(videoStateInquirer, playEntity, z);
        }
    }

    public void onStreamChanged(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, int i) {
        Iterator<IVideoPlayListener> it = this.videoPlayListeners.iterator();
        while (it.hasNext()) {
            it.next().onStreamChanged(videoStateInquirer, playEntity, i);
        }
    }

    public void onVideoEngineInfos(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, VideoEngineInfos videoEngineInfos) {
        Iterator<IVideoPlayListener> it = this.videoPlayListeners.iterator();
        while (it.hasNext()) {
            it.next().onVideoEngineInfos(videoStateInquirer, playEntity, videoEngineInfos);
        }
    }

    public void onVideoSeekComplete(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, boolean z) {
        Iterator<IVideoPlayListener> it = this.videoPlayListeners.iterator();
        while (it.hasNext()) {
            it.next().onVideoSeekComplete(videoStateInquirer, playEntity, z);
        }
    }

    public void onVideoSeekStart(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, long j) {
        Iterator<IVideoPlayListener> it = this.videoPlayListeners.iterator();
        while (it.hasNext()) {
            it.next().onVideoSeekStart(videoStateInquirer, playEntity, j);
        }
    }

    public void onVideoStatusException(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, int i) {
        Iterator<IVideoPlayListener> it = this.videoPlayListeners.iterator();
        while (it.hasNext()) {
            it.next().onVideoStatusException(videoStateInquirer, playEntity, i);
        }
    }

    public VideoPatchLayout(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.mVideoViewFactory = new C1HTL();
        this.canPlayBackground = false;
        this.playSettings = PlaySettings.getDefaultSettings();
        this.mVideoViewType = 0;
        this.videoPlayListeners = new CopyOnWriteArrayList();
        this.useBlackCover = true;
        this.shouldPlay = true;
        this.isPlayNeedSurfaceValid = true;
        this.mVideoMethodOpt = false;
        this.dismissCaptureViewWhenSurfaceCreated = false;
        this.playRunnable = new Runnable() { // from class: X.1HSg
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                VideoPatchLayout videoPatchLayout = this.a;
                int i2 = videoPatchLayout.mVideoViewType;
                if (i2 != 0 && i2 != 2) {
                    videoPatchLayout.videoController.setSurfaceHolder(videoPatchLayout.getSurfaceHolder());
                } else {
                    videoPatchLayout.videoController.setSurface(videoPatchLayout.getSurface());
                }
                this.a.doPlay();
            }
        };
        initView(context);
    }

    public void onEnginePlayStart(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, int i) {
        LogTracer.INS.addTrace(this.playEntity, C2330251G3g.LIZIZ("OnEnginePlayStart", PathID.PLAY, 6));
        Iterator<IVideoPlayListener> it = this.videoPlayListeners.iterator();
        while (it.hasNext()) {
            it.next().onEnginePlayStart(videoStateInquirer, playEntity, i);
        }
    }

    public void onPlaybackStateChanged(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, int i) {
        if (i == 0 || i == 2) {
            this.videoStopTimeStamp = System.currentTimeMillis();
        }
        Iterator<IVideoPlayListener> it = this.videoPlayListeners.iterator();
        while (it.hasNext()) {
            it.next().onPlaybackStateChanged(videoStateInquirer, playEntity, i);
        }
    }

    public VideoInfo selectVideoInfoToPlayV2(VideoStateInquirer videoStateInquirer, VideoModel videoModel, PlayEntity playEntity) {
        if (this.videoPlayConfiger instanceof InterfaceC2362361HSt) {
            LogTracer.INS.addTrace(playEntity, C2330251G3g.LIZIZ("SelectVideoInfoToPlayV2", PathID.PLAY, 6));
            VideoInfo videoInfoSelectVideoInfoToPlayV2 = ((InterfaceC2362361HSt) this.videoPlayConfiger).selectVideoInfoToPlayV2(videoStateInquirer, videoModel, playEntity);
            updateVideoSize(videoInfoSelectVideoInfoToPlayV2);
            return videoInfoSelectVideoInfoToPlayV2;
        }
        return null;
    }

    public Bitmap getVideoFrameMax(int i, int i2, boolean z) {
        if (i > 0 && i2 > 0) {
            InterfaceC2362221HSf interfaceC2362221HSf = this.mVideoView;
            if (interfaceC2362221HSf != null) {
                int width = interfaceC2362221HSf.getWidth();
                int height = this.mVideoView.getHeight();
                if (height != 0 && z) {
                    float f = width / height;
                    int i3 = (int) (i2 * f);
                    if (i3 <= i) {
                        return getVideoFrame(i3, i2);
                    }
                    return getVideoFrame(i, (int) (i / f));
                }
                return getVideoFrame(i, i2);
            }
            return null;
        }
        return getVideoFrame();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void getVideoFrame(final C1HTI c1hti, int i, int i2) {
        InterfaceC2362221HSf interfaceC2362221HSf = this.mVideoView;
        if (interfaceC2362221HSf == 0) {
            getVideoFrame(c1hti);
            return;
        }
        if (interfaceC2362221HSf instanceof SurfaceView) {
            if (Build.VERSION.SDK_INT >= 24) {
                if (interfaceC2362221HSf.getSurface() != null && this.mVideoView.getSurface().isValid()) {
                    final Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i, i2, Bitmap.Config.ARGB_8888);
                    m994x9890d9c3(this.mVideoView.getSurface(), bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, new PixelCopy.OnPixelCopyFinishedListener() { // from class: X.1HSy
                        @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
                        public final void onPixelCopyFinished(int i3) {
                            C1HTI c1hti2 = c1hti;
                            if (c1hti2 != null) {
                                c1hti2.LIZ(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                            }
                        }
                    }, getHandler());
                    return;
                } else {
                    if (c1hti != null) {
                        c1hti.LIZ(null);
                        return;
                    }
                    return;
                }
            }
            if (c1hti == null) {
                return;
            }
            c1hti.LIZ(this.videoController.captureVideoCurrentFrame());
            return;
        }
        c1hti.LIZ(((TextureView) interfaceC2362221HSf).getBitmap(i, i2));
    }

    public void onBarrageMaskCallback(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, int i, String str) {
        Iterator<IVideoPlayListener> it = this.videoPlayListeners.iterator();
        while (it.hasNext()) {
            it.next().onBarrageMaskCallback(videoStateInquirer, playEntity, i, str);
        }
    }

    public void onExternalSubtitlesCallback(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, int i, String str) {
        Iterator<IVideoPlayListener> it = this.videoPlayListeners.iterator();
        while (it.hasNext()) {
            it.next().onExternalSubtitlesCallback(videoStateInquirer, playEntity, i, str);
        }
    }

    public void onExternalSubtitlesPathInfoCallback(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, String str, Error error) {
        Iterator<IVideoPlayListener> it = this.videoPlayListeners.iterator();
        while (it.hasNext()) {
            it.next().onExternalSubtitlesPathInfoCallback(videoStateInquirer, playEntity, str, error);
        }
    }

    public void onFrameDraw(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, int i, Map map) {
        Iterator<IVideoPlayListener> it = this.videoPlayListeners.iterator();
        while (it.hasNext()) {
            it.next().onFrameDraw(videoStateInquirer, playEntity, i, map);
        }
    }

    public void onProgressUpdate(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, int i, int i2) {
        Iterator<IVideoPlayListener> it = this.videoPlayListeners.iterator();
        while (it.hasNext()) {
            it.next().onProgressUpdate(videoStateInquirer, playEntity, i, i2);
        }
    }

    public void onResolutionChanged(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, Resolution resolution, boolean z) {
        Iterator<IVideoPlayListener> it = this.videoPlayListeners.iterator();
        while (it.hasNext()) {
            it.next().onResolutionChanged(videoStateInquirer, playEntity, resolution, z);
        }
    }

    public void onSubSwitchCompletedCallback(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, int i, int i2) {
        Iterator<IVideoPlayListener> it = this.videoPlayListeners.iterator();
        while (it.hasNext()) {
            it.next().onSubSwitchCompletedCallback(videoStateInquirer, playEntity, i, i2);
        }
    }

    @Override // X.InterfaceC2362361HSt
    public void onVideoInfoSelected(VideoInfo videoInfo, VideoStateInquirer videoStateInquirer, VideoModel videoModel, PlayEntity playEntity) {
        if (this.videoPlayConfiger instanceof InterfaceC2362361HSt) {
            LogTracer.INS.addTrace(playEntity, C2330251G3g.LIZIZ("OnVideoInfoSelected", PathID.PLAY, 3));
            ((InterfaceC2362361HSt) this.videoPlayConfiger).onVideoInfoSelected(videoInfo, videoStateInquirer, videoModel, playEntity);
        }
    }

    public void onVideoStreamBitrateChanged(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, Resolution resolution, int i) {
        Iterator<IVideoPlayListener> it = this.videoPlayListeners.iterator();
        while (it.hasNext()) {
            it.next().onVideoStreamBitrateChanged(videoStateInquirer, playEntity, resolution, i);
        }
    }

    public void getVideoFrameMax(C1HTI c1hti, int i, int i2, boolean z) {
        if (i > 0 && i2 > 0) {
            InterfaceC2362221HSf interfaceC2362221HSf = this.mVideoView;
            if (interfaceC2362221HSf != null) {
                int width = interfaceC2362221HSf.getWidth();
                int height = this.mVideoView.getHeight();
                if (height != 0 && z) {
                    float f = width / height;
                    int i3 = (int) (i2 * f);
                    if (i3 <= i) {
                        getVideoFrame(c1hti, i3, i2);
                        return;
                    } else {
                        getVideoFrame(c1hti, i, (int) (i / f));
                        return;
                    }
                }
                getVideoFrame(c1hti, i, i2);
                return;
            }
            c1hti.LIZ(null);
            return;
        }
        getVideoFrame(c1hti);
    }

    public void onVideoSizeChanged(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, int i, int i2) {
        if (this.mVideoViewContainer.getVideoWidth() * this.mVideoViewContainer.getVideoHeight() == 0) {
            this.mVideoViewContainer.setVideoSize(i, i2);
        }
        Iterator<IVideoPlayListener> it = this.videoPlayListeners.iterator();
        while (it.hasNext()) {
            it.next().onVideoSizeChanged(videoStateInquirer, playEntity, i, i2);
        }
    }

    public void onResolutionChangedByQuality(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, String str, boolean z, boolean z2) {
        Iterator<IVideoPlayListener> it = this.videoPlayListeners.iterator();
        while (it.hasNext()) {
            it.next().onResolutionChangedByQuality(videoStateInquirer, playEntity, str, z, z2);
        }
    }

    public void updateVideoViewLayout(int i, int i2, int i3, int i4, int i5) {
        C1HSV c1hsv = this.mVideoViewContainer;
        if (c1hsv != null) {
            Object videoView = c1hsv.getVideoView();
            if (videoView instanceof C915600ZpD) {
                ViewGroup.LayoutParams layoutParams = this.mVideoViewContainer.getLayoutParams();
                if (layoutParams instanceof FrameLayout.LayoutParams) {
                    updateMarginLayoutParams((FrameLayout.LayoutParams) layoutParams, i, i2, i3, i4, i5);
                    return;
                }
                return;
            }
            if (!(videoView instanceof C2350721GtH)) {
                return;
            }
            ViewGroup.LayoutParams layoutParams2 = ((View) videoView).getLayoutParams();
            if (!(layoutParams2 instanceof FrameLayout.LayoutParams)) {
                return;
            }
            updateMarginLayoutParams((FrameLayout.LayoutParams) layoutParams2, i, i2, i3, i4, i5);
        }
    }

    public void onFullScreen(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, boolean z, int i, boolean z2, boolean z3) {
        Iterator<IVideoPlayListener> it = this.videoPlayListeners.iterator();
        while (it.hasNext()) {
            it.next().onFullScreen(videoStateInquirer, playEntity, z, i, z2, z3);
        }
    }

    private void updateMarginLayoutParams(FrameLayout.LayoutParams layoutParams, int i, int i2, int i3, int i4, int i5) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateMarginLayoutParams. left=");
        sb.append(i);
        sb.append(", top=");
        sb.append(i2);
        sb.append(", right=");
        sb.append(i3);
        sb.append(", bottom=");
        sb.append(i4);
        sb.append(", gravity=");
        sb.append(i5);
        StringBuilderCache.release(sb);
        if (i >= 0) {
            layoutParams.leftMargin = i;
        }
        if (i2 >= 0) {
            layoutParams.topMargin = i2;
        }
        if (i3 >= 0) {
            layoutParams.rightMargin = i3;
        }
        if (i4 >= 0) {
            layoutParams.bottomMargin = i4;
        }
        if (i5 >= 0) {
            layoutParams.gravity = i5;
        }
    }

    public void onPreFullScreen(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, IVideoContext iVideoContext, boolean z, int i, boolean z2, boolean z3) {
        Iterator<IVideoPlayListener> it = this.videoPlayListeners.iterator();
        while (it.hasNext()) {
            it.next().onPreFullScreen(videoStateInquirer, playEntity, iVideoContext, z, i, z2, z3);
        }
    }
}
