package com.ss.android.videoshop.mediaview;

import X.C0IPA;
import X.C0XNL;
import X.C1HSJ;
import X.C1HSV;
import X.C1HT3;
import X.C1HTP;
import X.C1HTR;
import X.C1HTS;
import X.C1HTT;
import X.C1HTU;
import X.C1HTV;
import X.C21412818kF;
import X.C21412918kG;
import X.C21422018lj;
import X.C21600619Yr;
import X.C2330251G3g;
import X.C2350681GtD;
import X.C2350721GtH;
import X.C2362191HSc;
import X.InterfaceC21422118lk;
import X.InterfaceC2362221HSf;
import Y.ATListenerS655S0100000_51;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Pair;
import android.view.MotionEvent;
import android.view.PixelCopy;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.videoshop.api.IVideoContext;
import com.ss.android.videoshop.api.IVideoPlayListener;
import com.ss.android.videoshop.api.LayerStateInquirer;
import com.ss.android.videoshop.api.VideoShop;
import com.ss.android.videoshop.api.VideoStateInquirer;
import com.ss.android.videoshop.command.IVideoLayerCommand;
import com.ss.android.videoshop.context.VideoContext;
import com.ss.android.videoshop.entity.PlayEntity;
import com.ss.android.videoshop.event.BufferUpdateEvent;
import com.ss.android.videoshop.event.CommonLayerEvent;
import com.ss.android.videoshop.event.FullScreenChangeEvent;
import com.ss.android.videoshop.event.IVideoLayerEvent;
import com.ss.android.videoshop.event.ProgressChangeEvent;
import com.ss.android.videoshop.layer.ILayer;
import com.ss.android.videoshop.log.VideoTraceState;
import com.ss.android.videoshop.log.VideoTracer;
import com.ss.android.videoshop.log.tracer.LogTracer;
import com.ss.android.videoshop.log.tracer.PathID;
import com.ss.android.videoshop.mediaview.LayerHostMediaLayout;
import com.ss.ttm.player.PlaybackParams;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.VideoEngineInfos;
import com.ss.ttvideoengine.model.VideoInfo;
import com.ss.ttvideoengine.model.VideoModel;
import com.ss.ttvideoengine.model.VideoRef;
import com.ss.ttvideoengine.utils.Error;
import com.xiaomi.camera.sdk.BuildConfig;
import defpackage.v2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeSet;

/* loaded from: classes48.dex */
public class LayerHostMediaLayout extends VideoPatchLayout implements InterfaceC21422118lk {
    public C21422018lj a;
    public RelativeLayout b;
    public RelativeLayout c;
    public final ProgressChangeEvent d;
    public final BufferUpdateEvent e;
    public SimpleMediaView f;
    public List<VideoPatchLayout> g;
    public boolean h;
    public VideoContext i;

    @Override // com.ss.android.videoshop.mediaview.VideoPatchLayout, com.ss.android.videoshop.api.IFullScreenChangeListener
    public final void onPreFullScreen(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, IVideoContext iVideoContext, boolean z, int i, boolean z2, boolean z3) {
    }

    @Override // X.InterfaceC21422118lk
    public ViewGroup getLayerForePlayContainer() {
        return this.c;
    }

    public C21422018lj getLayerHost() {
        return this.a;
    }

    @Override // X.InterfaceC21422118lk
    public ViewGroup getLayerMainContainer() {
        return this.b;
    }

    public RelativeLayout getLayerRoot() {
        return this.b;
    }

    @Override // X.InterfaceC21422118lk
    public ViewGroup getLayerRootContainer() {
        return this.b;
    }

    public List<VideoPatchLayout> getVideoPatchLayouts() {
        return this.g;
    }

    @Override // com.ss.android.videoshop.mediaview.VideoPatchLayout
    public final C2362191HSc fetchVideoSnapshotInfo() {
        C2362191HSc c2362191HScFetchVideoSnapshotInfo = super.fetchVideoSnapshotInfo();
        if (c2362191HScFetchVideoSnapshotInfo != null) {
            c2362191HScFetchVideoSnapshotInfo.LJIIJJI = this.h;
        }
        return c2362191HScFetchVideoSnapshotInfo;
    }

    @Override // X.InterfaceC21422118lk
    public PlayEntity getBindPlayEntity() {
        SimpleMediaView simpleMediaView = this.f;
        if (simpleMediaView != null) {
            return simpleMediaView.getPlayEntity();
        }
        return null;
    }

    public boolean getDeactiveLayerWhenRelease() {
        C21422018lj c21422018lj = this.a;
        if (c21422018lj != null && c21422018lj.LJIIIIZZ) {
            return true;
        }
        return false;
    }

    public C1HTP getLayerEventListener() {
        C21422018lj c21422018lj = this.a;
        if (c21422018lj != null) {
            c21422018lj.getClass();
        }
        return null;
    }

    public boolean getUseActiveLayers() {
        C21422018lj c21422018lj = this.a;
        if (c21422018lj != null && c21422018lj.LJII) {
            return true;
        }
        return false;
    }

    public int getVideoHeight() {
        InterfaceC2362221HSf videoView = this.mVideoViewContainer.getVideoView();
        if (videoView != null) {
            return videoView.getHeight();
        }
        return 0;
    }

    public int getVideoWidth() {
        InterfaceC2362221HSf videoView = this.mVideoViewContainer.getVideoView();
        if (videoView != null) {
            return videoView.getWidth();
        }
        return 0;
    }

    @Override // com.ss.android.videoshop.mediaview.VideoPatchLayout
    public final void pause() {
        super.pause();
        this.i.setKeepScreenOn(hashCode(), false);
    }

    private PlaybackParams getPlaybackParams() {
        PlaybackParams playbackParams;
        VideoStateInquirer videoStateInquirer = getVideoStateInquirer();
        if (videoStateInquirer == null || (playbackParams = videoStateInquirer.getPlaybackParams()) == null) {
            return new PlaybackParams();
        }
        return playbackParams;
    }

    public final void LJFF() {
        List<VideoPatchLayout> list = this.g;
        if (list != null) {
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                ((VideoPatchLayout) it.next()).release();
            }
        }
    }

    public SimpleMediaView getParentView() {
        SimpleMediaView simpleMediaView = this.f;
        if (simpleMediaView != null && simpleMediaView == getParent()) {
            return this.f;
        }
        if (getParent() instanceof SimpleMediaView) {
            this.f = (SimpleMediaView) getParent();
        }
        return this.f;
    }

    public VideoPatchLayout getPlayingVideoPatch() {
        List<VideoPatchLayout> list = this.g;
        if (list != null) {
            for (VideoPatchLayout videoPatchLayout : list) {
                if (videoPatchLayout.isPlaying()) {
                    return videoPatchLayout;
                }
            }
            return null;
        }
        return null;
    }

    @Override // com.ss.android.videoshop.mediaview.VideoPatchLayout
    public final void release() {
        VideoContext videoContext;
        if (!isExecutingActionsEmpty() && this.h) {
            UIUtils.setViewVisibility(this.b, 8);
            UIUtils.setViewVisibility(this.mVideoViewContainer.getVideoContainer(), 8);
            UIUtils.setViewVisibility(this.c, 0);
        }
        if (isUseSurfaceView() && (videoContext = this.i) != null && !videoContext.isFullScreen()) {
            dismissVideoViewDelay();
            clearBlackBackgroundIfUseSurfaceView();
        }
        super.release();
    }

    public final void LIZ() {
        C21422018lj c21422018lj = this.a;
        TreeSet<ILayer> treeSet = c21422018lj.LJ;
        if (treeSet != null) {
            Iterator<ILayer> it = treeSet.iterator();
            while (it.hasNext()) {
                ILayer next = it.next();
                if (next != null) {
                    C21422018lj.LIZJ(c21422018lj.LIZ, next);
                    C21422018lj.LIZJ(c21422018lj.LIZIZ, next);
                    TreeSet<ILayer> treeSet2 = c21422018lj.LJ;
                    if (treeSet2 != null && treeSet2.contains(next)) {
                        it.remove();
                        LayerStateInquirer layerStateInquirer = c21422018lj.LIZLLL.get(next.getLayerType());
                        if (layerStateInquirer != null) {
                            ((HashMap) c21422018lj.LJI).remove(layerStateInquirer.getClass());
                        }
                        c21422018lj.LIZLLL.remove(next.getLayerType());
                        c21422018lj.LIZJ.delete(next.getLayerType());
                        next.onUnregister(c21422018lj);
                    }
                }
            }
        }
    }

    @Override // com.ss.android.videoshop.mediaview.VideoPatchLayout
    public final void play() {
        PlayEntity playEntity = this.playEntity;
        if (playEntity == null) {
            return;
        }
        VideoTracer videoTracer = VideoTracer.INS;
        videoTracer.trace(playEntity, VideoTraceState.LAYER_HOST_PLAY, null, null, getVideoStateInquirer());
        this.shouldPlay = true;
        if (!this.i.isCurrentSource(this.playEntity)) {
            C21600619Yr.LIZIZ(this.i.getPlayEntity(), "play_next");
            this.i.release();
        }
        releaseLastVideo();
        videoTracer.trace(this.playEntity, VideoTraceState.LAYER_HOST_RELEASE_LAST, null, null, getVideoStateInquirer());
        if (!this.videoController.isPlayed()) {
            setTextureLayout(this.playSettings.getTextureLayout());
        }
        setRenderMode(this.playSettings.getRenderMode());
        if (VideoShop.onlyHDRUseSurfaceView) {
            initVideoViewIfNeeded();
        }
        this.i.setLayerHostMediaLayout(this);
        this.i.setPlaySettings(this.playEntity.getPlaySettings());
        UIUtils.setViewVisibility(this, 0);
        UIUtils.setViewVisibility(this.b, 0);
        UIUtils.setViewVisibility(this.mVideoViewContainer.getVideoContainer(), 0);
        playInternal();
        UIUtils.setViewVisibility(this.b, 0);
        UIUtils.setViewVisibility(this.mVideoViewContainer.getVideoContainer(), 0);
        this.i.setPortrait(this.playEntity.isPortrait());
        this.i.setRotateEnabled(this.playEntity.isRotateToFullScreenEnable());
        this.i.changeOrientationIfNeed();
    }

    @Override // com.ss.android.videoshop.mediaview.VideoPatchLayout
    public final void releaseLastVideo() {
        super.releaseLastVideo();
        C1HSJ c1hsjRetrievePreparedVideoController = this.i.retrievePreparedVideoController(this.playEntity);
        if (c1hsjRetrievePreparedVideoController != null) {
            this.videoController = c1hsjRetrievePreparedVideoController;
            if (this.playEntity != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("1 retrieve prepared controller vid:");
                sb.append(this.playEntity.getVideoId());
                sb.append(" title:");
                sb.append(this.playEntity.getTitle());
                StringBuilderCache.release(sb);
            }
            if (isUseSurfaceView()) {
                updateVideoSize(this.videoController.getCurrentVideoInfo());
            } else {
                C2350721GtH c2350721GtHRetrievePreparedTextureVideoView = this.i.retrievePreparedTextureVideoView(this.playEntity);
                C1HSV c1hsv = this.mVideoViewContainer;
                if ((c1hsv instanceof C2350681GtD) && c2350721GtHRetrievePreparedTextureVideoView != null) {
                    C2350681GtD c2350681GtD = (C2350681GtD) c1hsv;
                    c2350681GtD.getClass();
                    UIUtils.detachFromParent(c2350721GtHRetrievePreparedTextureVideoView);
                    UIUtils.detachFromParent(c2350681GtD.a);
                    c2350681GtD.a = c2350721GtHRetrievePreparedTextureVideoView;
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
                    layoutParams.gravity = 17;
                    c2350681GtD.addView(c2350721GtHRetrievePreparedTextureVideoView, 0, layoutParams);
                    c2350681GtD.a.setAlpha(C2350681GtD.LJI());
                    c2350721GtHRetrievePreparedTextureVideoView.setSurfaceTextureListener(null);
                    c2350681GtD.e = 0;
                    c2350681GtD.d = 0;
                    C2350721GtH textureVideoView = c2350681GtD.getTextureVideoView();
                    this.mVideoView = textureVideoView;
                    textureVideoView.setSurfaceCallback(this);
                    updateVideoSize(this.videoController.getCurrentVideoInfo());
                }
            }
            LogTracer.INS.addTrace(this.playEntity, C2330251G3g.LIZIZ("RetrieveVC", PathID.PLAY, 6));
            this.videoController.setPlayEntity(this.playEntity);
        }
    }

    public void setCanPlayBackground(boolean z) {
        this.canPlayBackground = z;
    }

    public void setHideHostWhenRelease(boolean z) {
        this.h = z;
    }

    public void setParentView(SimpleMediaView simpleMediaView) {
        this.f = simpleMediaView;
    }

    @Override // com.ss.android.videoshop.mediaview.VideoPatchLayout
    public final IVideoContext getVideoContext(Context context) {
        return VideoContext.getVideoContext(context);
    }

    @Override // com.ss.android.videoshop.mediaview.VideoPatchLayout, X.InterfaceC21422118lk
    public final void registerVideoPlayListener(IVideoPlayListener iVideoPlayListener) {
        VideoContext videoContext = this.i;
        if (videoContext != null) {
            videoContext.registerVideoPlayListener(iVideoPlayListener);
        }
    }

    public void setDeactiveLayerWhenRelease(boolean z) {
        C21422018lj c21422018lj = this.a;
        if (c21422018lj != null) {
            c21422018lj.LJIIIIZZ = z;
        }
    }

    public void setKeepPosition(boolean z) {
        this.playSettings.setKeepPosition(z);
    }

    public void setLayerEventListener(C1HTP c1htp) {
        C21422018lj c21422018lj = this.a;
        if (c21422018lj != null) {
            c21422018lj.getClass();
        }
    }

    public void setUseActiveLayers(boolean z) {
        C21422018lj c21422018lj = this.a;
        if (c21422018lj != null) {
            c21422018lj.LJII = z;
        }
    }

    @Override // com.ss.android.videoshop.mediaview.VideoPatchLayout, X.InterfaceC21422118lk
    public final void unregisterVideoPlayListener(IVideoPlayListener iVideoPlayListener) {
        VideoContext videoContext = this.i;
        if (videoContext != null) {
            videoContext.unregisterVideoPlayListener(iVideoPlayListener);
        }
    }

    public final boolean LJ(IVideoLayerEvent iVideoLayerEvent) {
        if (iVideoLayerEvent != null) {
            return this.a.notifyEvent(iVideoLayerEvent);
        }
        return false;
    }

    @Override // com.ss.android.videoshop.mediaview.VideoPatchLayout
    public final void resumeVideoSnapshotInfo(C2362191HSc c2362191HSc) {
        if (c2362191HSc != null) {
            this.h = c2362191HSc.LJIIJJI;
        }
        this.i.setLayerHostMediaLayout(this);
        super.resumeVideoSnapshotInfo(c2362191HSc);
    }

    public void setLayerRootOnTouchListener(View.OnTouchListener onTouchListener) {
        RelativeLayout relativeLayout = this.b;
        if (relativeLayout != null && onTouchListener != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(relativeLayout, onTouchListener);
        }
    }

    public LayerHostMediaLayout(Context context) {
        super(context);
        this.d = new ProgressChangeEvent();
        this.e = new BufferUpdateEvent();
        this.h = true;
    }

    @Override // com.ss.android.videoshop.mediaview.VideoPatchLayout, X.InterfaceC2362341HSr
    public final boolean interceptPlay(NetworkUtils.NetworkType networkType) {
        boolean zInterceptPlay = super.interceptPlay(networkType);
        if (!this.a.notifyEvent(new CommonLayerEvent() { // from class: X.1HTB
        }) && !zInterceptPlay) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.videoshop.mediaview.VideoPatchLayout, X.InterfaceC2362341HSr
    public final boolean interceptPlayWhenVideoInfoReady(VideoRef videoRef) {
        boolean zInterceptPlayWhenVideoInfoReady = super.interceptPlayWhenVideoInfoReady(videoRef);
        if (!this.a.notifyEvent(new CommonLayerEvent() { // from class: X.1HTF
        }) && !zInterceptPlayWhenVideoInfoReady) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.videoshop.mediaview.VideoPatchLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.videoshop.mediaview.LayerHostMediaLayout", "com_ss_android_videoshop_mediaview_LayerHostMediaLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.ss.android.videoshop.mediaview.VideoPatchLayout
    public void setMute(boolean z) {
        super.setMute(z);
        if (z) {
            if (this.i.isNoAudioFocusWhenMute()) {
                this.i.stopVideoAudioFocusController();
            }
        } else {
            if (this.i.isAbandonAudioFocusWhenComplete() && this.i.isPlayCompleted()) {
                return;
            }
            if (this.i.isAbandonAudioFocusWhenPause() && this.i.isPaused()) {
                return;
            }
            this.i.startVideoAudioFocusController();
        }
    }

    @Override // com.ss.android.videoshop.mediaview.VideoPatchLayout
    public final void initView(Context context) {
        super.initView(context);
        this.i = VideoContext.getVideoContext(context);
        RelativeLayout relativeLayout = new RelativeLayout(context);
        this.b = relativeLayout;
        addView(relativeLayout, new FrameLayout.LayoutParams(-1, -1));
        RelativeLayout relativeLayout2 = new RelativeLayout(context);
        this.c = relativeLayout2;
        addView(relativeLayout2, new FrameLayout.LayoutParams(-1, -1));
        C21422018lj c21422018lj = new C21422018lj();
        this.a = c21422018lj;
        c21422018lj.LJFF = this;
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.b, new ATListenerS655S0100000_51(this, 2));
        UIUtils.setViewVisibility(this.b, 8);
        this.b.setOnHierarchyChangeListener(new ViewGroup.OnHierarchyChangeListener() { // from class: X.1FSA
            @Override // android.view.ViewGroup.OnHierarchyChangeListener
            public final void onChildViewRemoved(View view, View view2) {
                LayerHostMediaLayout layerHostMediaLayout = this.a;
                if (view == layerHostMediaLayout.b) {
                    if (layerHostMediaLayout.g == null) {
                        layerHostMediaLayout.g = new ArrayList();
                    }
                    this.a.getClass();
                    ArrayList arrayList = new ArrayList();
                    LayerHostMediaLayout.LIZLLL(view2, arrayList);
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        ((ArrayList) this.a.g).remove(it.next());
                    }
                }
            }

            @Override // android.view.ViewGroup.OnHierarchyChangeListener
            public final void onChildViewAdded(View view, View view2) {
                LayerHostMediaLayout layerHostMediaLayout = this.a;
                if (view == layerHostMediaLayout.b) {
                    if (layerHostMediaLayout.g == null) {
                        layerHostMediaLayout.g = new ArrayList();
                    }
                    this.a.getClass();
                    ArrayList arrayList = new ArrayList();
                    LayerHostMediaLayout.LIZLLL(view2, arrayList);
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        Object next = it.next();
                        if (!((ArrayList) this.a.g).contains(next)) {
                            ((ArrayList) this.a.g).add(next);
                        }
                    }
                }
            }
        });
    }

    public final void LIZIZ(Runnable runnable) {
        int width;
        int height;
        Pair pair;
        int i;
        if (!this.i.isReleased() && isUseSurfaceView()) {
            final C1HT3 c1ht3 = new C1HT3(runnable);
            if (Build.VERSION.SDK_INT >= 24) {
                if (this.mVideoView.getSurface() != null && this.mVideoView.getSurface().isValid()) {
                    InterfaceC2362221HSf interfaceC2362221HSf = this.mVideoView;
                    if (interfaceC2362221HSf == null) {
                        width = 0;
                    } else {
                        width = interfaceC2362221HSf.getWidth();
                    }
                    InterfaceC2362221HSf interfaceC2362221HSf2 = this.mVideoView;
                    if (interfaceC2362221HSf2 == null) {
                        height = 0;
                    } else {
                        height = interfaceC2362221HSf2.getHeight();
                    }
                    if (width != 0 && height != 0) {
                        int i2 = 960;
                        if (width > height) {
                            i = 960;
                        } else {
                            i = 540;
                        }
                        if (width > height) {
                            i2 = 540;
                        }
                        while (width > i) {
                            width >>= 1;
                            height >>= 1;
                        }
                        while (height > i2) {
                            width >>= 1;
                            height >>= 1;
                        }
                        pair = new Pair(Integer.valueOf(width), Integer.valueOf(height));
                    } else {
                        pair = new Pair(0, 0);
                    }
                    if (((Integer) pair.first).intValue() != 0 && ((Integer) pair.second).intValue() != 0) {
                        final Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(((Integer) pair.first).intValue(), ((Integer) pair.second).intValue(), Bitmap.Config.ARGB_8888);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("capture surface view bitmap size = 【");
                        sb.append(pair.first);
                        sb.append(" * ");
                        sb.append(pair.second);
                        sb.append("】");
                        StringBuilderCache.release(sb);
                        Surface surface = this.mVideoView.getSurface();
                        PixelCopy.OnPixelCopyFinishedListener onPixelCopyFinishedListener = new PixelCopy.OnPixelCopyFinishedListener() { // from class: X.1HSe
                            @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
                            public final void onPixelCopyFinished(int i3) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("display surface capture view mVideoViewContainer = ");
                                sb2.append(this.LIZJ.mVideoViewContainer);
                                StringBuilderCache.release(sb2);
                                this.LIZJ.mVideoViewContainer.LIZJ(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                                C1HTK c1htk = c1ht3;
                                if (c1htk != null) {
                                    ((C1HT3) c1htk).LIZ.run();
                                }
                            }
                        };
                        Handler handler = getHandler();
                        if (!HeliosOptimize.shouldSkip(102104, PixelCopy.class)) {
                            Object[] objArr = {surface, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, onPixelCopyFinishedListener, handler};
                            if (!HeliosOptimize.shouldSkip(102104, PixelCopy.class, objArr)) {
                                HeliosApiHook heliosApiHook = new HeliosApiHook();
                                ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/view/Surface;Landroid/graphics/Bitmap;Landroid/view/PixelCopy$OnPixelCopyFinishedListener;Landroid/os/Handler;)V");
                                extraInfo.setHashTokenValue(260639028);
                                extraInfo.psm = 0;
                                if (heliosApiHook.preInvoke(102104, "android/view/PixelCopy", "request", PixelCopy.class, objArr, "void", extraInfo).isIntercept()) {
                                    return;
                                }
                            }
                        }
                        PixelCopy.request(surface, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, onPixelCopyFinishedListener, handler);
                        return;
                    }
                    c1ht3.LIZ.run();
                    return;
                }
                runnable.run();
                return;
            }
            this.mVideoViewContainer.LIZJ(this.videoController.captureVideoCurrentFrame());
            runnable.run();
            return;
        }
        runnable.run();
    }

    public final void LIZJ(IVideoLayerCommand iVideoLayerCommand) {
        C1HSJ c1hsj;
        C1HSJ c1hsj2;
        if (iVideoLayerCommand == null) {
            return;
        }
        VideoContext videoContext = this.i;
        boolean zEquals = false;
        if (videoContext != null && videoContext.isCurrentSource(this.playEntity) && this.i.onExecCommand(getVideoStateInquirer(), this.playEntity, iVideoLayerCommand)) {
            return;
        }
        int command = iVideoLayerCommand.getCommand();
        if (command == 209) {
            seekTo(((Long) iVideoLayerCommand.getParams()).longValue());
            return;
        }
        if (command == 208) {
            VideoContext videoContext2 = this.i;
            if (videoContext2 == null) {
                return;
            }
            videoContext2.pause();
            return;
        }
        if (command != 207 && command != 214) {
            if (command != 103 && command != 102) {
                if (command == 104) {
                    VideoContext videoContext3 = this.i;
                    if (videoContext3 == null) {
                        return;
                    }
                    videoContext3.exitFullScreen();
                    return;
                }
                if (command == 213) {
                    int iIntValue = ((Integer) iVideoLayerCommand.getParams()).intValue();
                    if (iIntValue < 0) {
                        return;
                    }
                    if (getVideoPatchLayouts() != null) {
                        for (VideoPatchLayout videoPatchLayout : getVideoPatchLayouts()) {
                            if (videoPatchLayout.isPlayed()) {
                                float f = iIntValue;
                                videoPatchLayout.setVolume(f, f);
                                return;
                            }
                        }
                    }
                    float f2 = iIntValue;
                    setVolume(f2, f2);
                    return;
                }
                String str = null;
                if (command == 211) {
                    Object params = iVideoLayerCommand.getParams();
                    if (params instanceof String) {
                        str = (String) params;
                    }
                    if (iVideoLayerCommand instanceof C21412918kG) {
                        zEquals = "".equals(((C21412918kG) iVideoLayerCommand).LIZ);
                    }
                    if (TextUtils.isEmpty(str)) {
                        return;
                    }
                    setResolution(C0IPA.LIZ(str), zEquals);
                    return;
                }
                if (command == 217) {
                    try {
                        Object params2 = iVideoLayerCommand.getParams();
                        if (params2 == null) {
                            return;
                        }
                        float fFloatValue = ((Float) params2).floatValue();
                        PlaybackParams playbackParams = getPlaybackParams();
                        playbackParams.setSpeed(fFloatValue);
                        this.a.notifyEvent(new CommonLayerEvent(209, Float.valueOf(fFloatValue)));
                        setPlayBackParams(playbackParams);
                        return;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.videoshop.mediaview.LayerHostMediaLayout", "exe1com5", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        return;
                    }
                }
                if (command == 216) {
                    Object params3 = iVideoLayerCommand.getParams();
                    if (!(params3 instanceof PlaybackParams)) {
                        return;
                    }
                    setPlayBackParams((PlaybackParams) params3);
                    return;
                }
                if (command == 218) {
                    if (!(iVideoLayerCommand.getParams() instanceof Boolean)) {
                        return;
                    }
                    setMute(((Boolean) iVideoLayerCommand.getParams()).booleanValue());
                    return;
                }
                if (command == 219) {
                    if (!(iVideoLayerCommand instanceof C21412818kF) || (c1hsj2 = this.videoController) == null) {
                        return;
                    }
                    c1hsj2.setEngineOption(0, null);
                    return;
                }
                if (command == 220) {
                    if (!(iVideoLayerCommand.getParams() instanceof Boolean)) {
                        return;
                    }
                    setLoop(((Boolean) iVideoLayerCommand.getParams()).booleanValue());
                    return;
                }
                if (command == 221) {
                    if (!(iVideoLayerCommand.getParams() instanceof Boolean)) {
                        return;
                    }
                    boolean zBooleanValue = ((Boolean) iVideoLayerCommand.getParams()).booleanValue();
                    VideoContext videoContext4 = this.i;
                    if (videoContext4 == null) {
                        return;
                    }
                    videoContext4.setKeepScreenOn(hashCode(), zBooleanValue);
                    return;
                }
                if (command == 222) {
                    if (!(iVideoLayerCommand instanceof C1HTS) || TextUtils.isEmpty(null) || (c1hsj = this.videoController) == null) {
                        return;
                    }
                    c1hsj.configResolutionByQuality(false, null, false, "byUser".equals(null), null);
                    return;
                }
                if (command == 223) {
                    if (!(iVideoLayerCommand.getParams() instanceof Boolean)) {
                        return;
                    }
                    boolean zBooleanValue2 = ((Boolean) iVideoLayerCommand.getParams()).booleanValue();
                    C1HSJ c1hsj3 = this.videoController;
                    if (c1hsj3 == null) {
                        return;
                    }
                    c1hsj3.openTextureRenderSR(zBooleanValue2);
                    return;
                }
                if (command == 400) {
                    if (!(iVideoLayerCommand instanceof C1HTR)) {
                        return;
                    }
                    updateVideoViewLayout(0, 0, 0, 0, 0);
                    this.a.notifyEvent(new CommonLayerEvent() { // from class: X.1HT4
                    });
                    return;
                }
                if (command == 401) {
                    TTVideoEngine videoEngine = getVideoEngine();
                    if ((iVideoLayerCommand instanceof C1HTV) && videoEngine == null) {
                        return;
                    } else {
                        return;
                    }
                }
                if (command == 402) {
                    TTVideoEngine videoEngine2 = getVideoEngine();
                    if (!(iVideoLayerCommand instanceof C1HTT) || videoEngine2 == null) {
                        return;
                    }
                    videoEngine2.initSRStrategyConfig(null);
                    return;
                }
                if (command != 403) {
                    return;
                }
                TTVideoEngine videoEngine3 = getVideoEngine();
                if (!(iVideoLayerCommand instanceof C1HTU) || videoEngine3 == null) {
                    return;
                }
                videoEngine3.updateSRStrategyConfig(null);
                return;
            }
            VideoContext videoContext5 = this.i;
            if (videoContext5 == null) {
                return;
            }
            videoContext5.enterFullScreen();
            return;
        }
        SimpleMediaView parentView = getParentView();
        if (parentView != null) {
            parentView.play();
            return;
        }
        VideoContext videoContext6 = this.i;
        if (videoContext6 == null) {
            return;
        }
        videoContext6.play();
    }

    @Override // com.ss.android.videoshop.mediaview.VideoPatchLayout
    public final void onFullScreen(boolean z, boolean z2) {
        super.onFullScreen(z, z2);
        this.a.notifyEvent(new FullScreenChangeEvent(z));
    }

    @Override // com.ss.android.videoshop.mediaview.VideoPatchLayout, com.ss.android.videoshop.api.IVideoEngineStateListener
    public final void onVideoPreCompleted(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
        VideoContext videoContext = this.i;
        if (videoContext != null && videoContext.isCurrentSource(playEntity)) {
            this.i.onVideoPreCompleted(videoStateInquirer, playEntity);
        }
    }

    @Override // com.ss.android.videoshop.mediaview.VideoPatchLayout, com.ss.android.videoshop.api.IVideoEngineStateListener
    public final void onBufferEnd(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
        this.a.notifyEvent(new CommonLayerEvent(109));
        VideoContext videoContext = this.i;
        if (videoContext != null && videoContext.isCurrentSource(playEntity)) {
            this.i.onBufferEnd(videoStateInquirer, playEntity);
        }
    }

    @Override // com.ss.android.videoshop.mediaview.VideoPatchLayout, com.ss.android.videoshop.api.IVideoEngineStateListener
    public final void onBufferStart(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
        this.a.notifyEvent(new CommonLayerEvent(107));
        VideoContext videoContext = this.i;
        if (videoContext != null && videoContext.isCurrentSource(playEntity)) {
            this.i.onBufferStart(videoStateInquirer, playEntity);
        }
    }

    @Override // com.ss.android.videoshop.mediaview.VideoPatchLayout, com.ss.android.videoshop.api.IVideoEngineStateListener
    public final void onEngineInitPlay(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
        super.onEngineInitPlay(videoStateInquirer, playEntity);
        this.a.notifyEvent(new CommonLayerEvent(100));
        VideoContext videoContext = this.i;
        if (videoContext != null && videoContext.isCurrentSource(playEntity)) {
            this.i.onEngineInitPlay(videoStateInquirer, playEntity);
        }
    }

    @Override // com.ss.android.videoshop.mediaview.VideoPatchLayout, com.ss.android.videoshop.api.IVideoEngineStateListener
    public final void onFirstPlayStart(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
        super.onFirstPlayStart(videoStateInquirer, playEntity);
        this.a.notifyEvent(new CommonLayerEvent(122));
        VideoContext videoContext = this.i;
        if (videoContext != null && videoContext.isCurrentSource(playEntity)) {
            this.i.onFirstPlayStart(videoStateInquirer, playEntity);
        }
    }

    @Override // com.ss.android.videoshop.mediaview.VideoPatchLayout, com.ss.android.videoshop.api.IVideoEngineStateListener
    public final void onPreRenderStart(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
        super.onPreRenderStart(videoStateInquirer, playEntity);
        VideoContext videoContext = this.i;
        if (videoContext != null && videoContext.isCurrentSource(playEntity)) {
            this.i.onPreRenderStart(videoStateInquirer, playEntity);
        }
    }

    @Override // com.ss.android.videoshop.mediaview.VideoPatchLayout, com.ss.android.videoshop.api.IVideoEngineStateListener
    public final void onPrepare(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
        this.a.notifyEvent(new CommonLayerEvent(110));
        VideoContext videoContext = this.i;
        if (videoContext != null && videoContext.isCurrentSource(playEntity)) {
            this.i.onPrepare(videoStateInquirer, playEntity);
        }
    }

    @Override // com.ss.android.videoshop.mediaview.VideoPatchLayout, com.ss.android.videoshop.api.IVideoEngineStateListener
    public final void onPrepared(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
        this.a.notifyEvent(new CommonLayerEvent(111));
        VideoContext videoContext = this.i;
        if (videoContext != null && videoContext.isCurrentSource(playEntity)) {
            this.i.onPrepared(videoStateInquirer, playEntity);
        }
    }

    @Override // com.ss.android.videoshop.mediaview.VideoPatchLayout, com.ss.android.videoshop.api.IVideoEngineStateListener
    public final void onRenderStart(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
        super.onRenderStart(videoStateInquirer, playEntity);
        this.a.notifyEvent(new CommonLayerEvent(112));
        VideoContext videoContext = this.i;
        if (videoContext != null && videoContext.isCurrentSource(playEntity)) {
            this.i.onRenderStart(videoStateInquirer, playEntity);
        }
    }

    @Override // com.ss.android.videoshop.mediaview.VideoPatchLayout, com.ss.android.videoshop.api.IVideoEngineStateListener
    public final void onVideoPause(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
        this.a.notifyEvent(new CommonLayerEvent(106));
        VideoContext videoContext = this.i;
        if (videoContext != null && videoContext.isCurrentSource(playEntity)) {
            this.i.onVideoPause(videoStateInquirer, playEntity);
        }
    }

    @Override // com.ss.android.videoshop.mediaview.VideoPatchLayout, com.ss.android.videoshop.api.IVideoEngineStateListener
    public final void onVideoPlay(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
        this.a.notifyEvent(new CommonLayerEvent(105));
        VideoContext videoContext = this.i;
        if (videoContext != null && videoContext.isCurrentSource(playEntity)) {
            this.i.onVideoPlay(videoStateInquirer, playEntity);
        }
    }

    @Override // com.ss.android.videoshop.mediaview.VideoPatchLayout, com.ss.android.videoshop.api.IVideoEngineStateListener
    public final void onVideoReleased(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
        super.onVideoReleased(videoStateInquirer, playEntity);
        this.a.notifyEvent(new CommonLayerEvent(101));
        VideoContext videoContext = this.i;
        if (videoContext != null) {
            videoContext.onVideoReleased(videoStateInquirer, playEntity);
            this.i.removePrepareLayerHostMediaLayout(this);
        }
    }

    @Override // com.ss.android.videoshop.mediaview.VideoPatchLayout, com.ss.android.videoshop.api.IVideoEngineStateListener
    public final void onVideoReplay(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
        super.onVideoReplay(videoStateInquirer, playEntity);
        this.a.notifyEvent(new CommonLayerEvent(202));
        VideoContext videoContext = this.i;
        if (videoContext != null && videoContext.isCurrentSource(playEntity)) {
            this.i.onVideoReplay(videoStateInquirer, playEntity);
        }
    }

    @Override // com.ss.android.videoshop.mediaview.VideoPatchLayout, com.ss.android.videoshop.api.IVideoEngineStateListener
    public final void onVideoRetry(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
        super.onVideoRetry(videoStateInquirer, playEntity);
        this.a.notifyEvent(new CommonLayerEvent(203));
        VideoContext videoContext = this.i;
        if (videoContext != null && videoContext.isCurrentSource(playEntity)) {
            this.i.onVideoRetry(videoStateInquirer, playEntity);
        }
    }

    public static void LIZLLL(View view, List list) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (viewGroup.getChildCount() > 0) {
                for (int i = 0; i < viewGroup.getChildCount(); i++) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof VideoPatchLayout) {
                        ArrayList arrayList = (ArrayList) list;
                        if (!arrayList.contains(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt)) {
                            arrayList.add(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt);
                        }
                    } else if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof ViewGroup) {
                        LIZLLL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, list);
                    }
                }
            }
        }
    }

    @Override // com.ss.android.videoshop.mediaview.VideoPatchLayout, com.ss.android.videoshop.api.IVideoEngineStateListener
    public final void onVideoPreRelease(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
        if (this.h) {
            UIUtils.setViewVisibility(this.b, 8);
            UIUtils.setViewVisibility(this.mVideoViewContainer.getVideoContainer(), 8);
            UIUtils.setViewVisibility(this.c, 0);
        }
        super.onVideoPreRelease(videoStateInquirer, playEntity);
        this.i.setKeepScreenOn(hashCode(), false);
        this.a.notifyEvent(new CommonLayerEvent() { // from class: X.1HTC
        });
        VideoContext videoContext = this.i;
        if (videoContext != null) {
            videoContext.onVideoPreRelease(videoStateInquirer, playEntity);
        }
    }

    @Override // com.ss.android.videoshop.mediaview.VideoPatchLayout, com.ss.android.videoshop.api.IVideoEngineStateListener
    public final void onVideoCompleted(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
        super.onVideoCompleted(videoStateInquirer, playEntity);
        if (videoStateInquirer == null || !videoStateInquirer.isLoop()) {
            this.i.setKeepScreenOn(hashCode(), false);
        }
        this.a.notifyEvent(new CommonLayerEvent(102));
        if (this.playSettings.isLoop()) {
            this.a.notifyEvent(new CommonLayerEvent(114));
        }
        VideoContext videoContext = this.i;
        if (videoContext != null && videoContext.isCurrentSource(playEntity)) {
            this.i.onVideoCompleted(videoStateInquirer, playEntity);
        }
    }

    @Override // com.ss.android.videoshop.mediaview.VideoPatchLayout, com.ss.android.videoshop.api.IVideoEngineStateListener
    public final void onVideoStatusException(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, int i) {
        VideoContext videoContext = this.i;
        if (videoContext != null && videoContext.isCurrentSource(playEntity)) {
            this.i.onVideoStatusException(videoStateInquirer, playEntity, i);
        }
    }

    @Override // com.ss.android.videoshop.mediaview.VideoPatchLayout, com.ss.android.videoshop.api.IVideoEngineStateListener
    public final void onBufferCount(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, int i) {
        this.a.notifyEvent(new CommonLayerEvent(BuildConfig.VERSION_CODE, Integer.valueOf(i)));
        VideoContext videoContext = this.i;
        if (videoContext != null && videoContext.isCurrentSource(playEntity)) {
            this.i.onBufferCount(videoStateInquirer, playEntity, i);
        }
    }

    @Override // com.ss.android.videoshop.mediaview.VideoPatchLayout, com.ss.android.videoshop.api.IVideoEngineStateListener
    public final void onBufferingUpdate(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, int i) {
        BufferUpdateEvent bufferUpdateEvent = this.e;
        bufferUpdateEvent.LIZJ = i;
        this.a.notifyEvent(bufferUpdateEvent);
        VideoContext videoContext = this.i;
        if (videoContext != null && videoContext.isCurrentSource(playEntity)) {
            this.i.onBufferingUpdate(videoStateInquirer, playEntity, i);
        }
    }

    @Override // com.ss.android.videoshop.mediaview.VideoPatchLayout, com.ss.android.videoshop.api.IVideoEngineStateListener
    public final void onFetchVideoModel(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, boolean z) {
        super.onFetchVideoModel(videoStateInquirer, playEntity, z);
        this.a.notifyEvent(new CommonLayerEvent(118));
        VideoContext videoContext = this.i;
        if (videoContext != null && videoContext.isCurrentSource(playEntity)) {
            this.i.onFetchVideoModel(videoStateInquirer, playEntity, z);
        }
    }

    @Override // com.ss.android.videoshop.mediaview.VideoPatchLayout, com.ss.android.videoshop.api.IVideoEngineStateListener
    public final void onPlaybackStateChanged(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, int i) {
        super.onPlaybackStateChanged(videoStateInquirer, playEntity, i);
        VideoContext videoContext = this.i;
        if (videoContext != null && videoContext.isCurrentSource(playEntity)) {
            this.i.onPlaybackStateChanged(videoStateInquirer, playEntity, i);
        }
    }

    @Override // com.ss.android.videoshop.mediaview.VideoPatchLayout, com.ss.android.videoshop.api.IVideoEngineStateListener
    public final void onPreVideoSeek(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, long j) {
        super.onPreVideoSeek(videoStateInquirer, playEntity, j);
        VideoContext videoContext = this.i;
        if (videoContext != null && videoContext.isCurrentSource(playEntity)) {
            this.i.onPreVideoSeek(videoStateInquirer, playEntity, j);
        }
    }

    @Override // com.ss.android.videoshop.mediaview.VideoPatchLayout, com.ss.android.videoshop.api.IVideoEngineStateListener
    public final void onRenderSeekComplete(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, boolean z) {
        super.onRenderSeekComplete(videoStateInquirer, playEntity, z);
        VideoContext videoContext = this.i;
        if (videoContext != null && videoContext.isCurrentSource(playEntity)) {
            this.i.onRenderSeekComplete(videoStateInquirer, playEntity, z);
        }
    }

    @Override // com.ss.android.videoshop.mediaview.VideoPatchLayout, com.ss.android.videoshop.api.IVideoEngineStateListener
    public final void onStreamChanged(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, int i) {
        this.a.notifyEvent(new CommonLayerEvent(117, Integer.valueOf(i)));
        VideoContext videoContext = this.i;
        if (videoContext != null && videoContext.isCurrentSource(playEntity)) {
            this.i.onStreamChanged(videoStateInquirer, playEntity, i);
        }
    }

    @Override // com.ss.android.videoshop.mediaview.VideoPatchLayout, com.ss.android.videoshop.api.IVideoEngineStateListener
    public final void onVideoEngineInfos(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, VideoEngineInfos videoEngineInfos) {
        super.onVideoEngineInfos(videoStateInquirer, playEntity, videoEngineInfos);
        VideoContext videoContext = this.i;
        if (videoContext != null && videoContext.isCurrentSource(playEntity)) {
            this.i.onVideoEngineInfos(videoStateInquirer, playEntity, videoEngineInfos);
        }
    }

    @Override // com.ss.android.videoshop.mediaview.VideoPatchLayout, com.ss.android.videoshop.api.IVideoEngineStateListener
    public final void onVideoSeekComplete(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, boolean z) {
        CommonLayerEvent commonLayerEvent = new CommonLayerEvent() { // from class: X.1HTD
        };
        videoStateInquirer.getCurrentPosition();
        videoStateInquirer.getDuration();
        this.a.notifyEvent(commonLayerEvent);
        VideoContext videoContext = this.i;
        if (videoContext != null && videoContext.isCurrentSource(playEntity)) {
            this.i.onVideoSeekComplete(videoStateInquirer, playEntity, z);
        }
    }

    @Override // com.ss.android.videoshop.mediaview.VideoPatchLayout, X.InterfaceC2362361HSt
    public final VideoInfo selectVideoInfoToPlayV2(VideoStateInquirer videoStateInquirer, VideoModel videoModel, PlayEntity playEntity) {
        VideoInfo videoInfoSelectVideoInfoToPlayV2 = super.selectVideoInfoToPlayV2(videoStateInquirer, videoModel, playEntity);
        this.a.notifyEvent(new CommonLayerEvent(311, videoInfoSelectVideoInfoToPlayV2));
        return videoInfoSelectVideoInfoToPlayV2;
    }

    @Override // com.ss.android.videoshop.mediaview.VideoPatchLayout, com.ss.android.videoshop.api.IVideoEngineStateListener
    public final void onEnginePlayStart(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, int i) {
        super.onEnginePlayStart(videoStateInquirer, playEntity, i);
        this.i.setKeepScreenOn(hashCode(), true);
        this.a.notifyEvent(new CommonLayerEvent(104, Integer.valueOf(i)));
        VideoContext videoContext = this.i;
        if (videoContext != null && videoContext.isCurrentSource(playEntity)) {
            this.i.onEnginePlayStart(videoStateInquirer, playEntity, i);
        }
        if (i == 1 || i == 6 || i == 4 || i == 5) {
            onFirstPlayStart(videoStateInquirer, playEntity);
        }
    }

    @Override // com.ss.android.videoshop.mediaview.VideoPatchLayout, com.ss.android.videoshop.api.IVideoEngineStateListener
    public void onError(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, Error error) {
        super.onError(videoStateInquirer, playEntity, error);
        this.i.setKeepScreenOn(hashCode(), false);
        this.a.notifyEvent(new CommonLayerEvent(113, error));
        VideoContext videoContext = this.i;
        if (videoContext != null && videoContext.isCurrentSource(playEntity)) {
            this.i.onError(videoStateInquirer, playEntity, error);
        }
    }

    @Override // com.ss.android.videoshop.mediaview.VideoPatchLayout, com.ss.android.videoshop.api.IVideoEngineStateListener
    public final void onLoadStateChanged(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, int i) {
        super.onLoadStateChanged(videoStateInquirer, playEntity, i);
        if (i == 3) {
            this.a.notifyEvent(new CommonLayerEvent(116));
        }
        VideoContext videoContext = this.i;
        if (videoContext != null && videoContext.isCurrentSource(playEntity)) {
            this.i.onLoadStateChanged(videoStateInquirer, playEntity, i);
        }
    }

    @Override // com.ss.android.videoshop.mediaview.VideoPatchLayout, com.ss.android.videoshop.api.IVideoEngineStateListener
    public final void onVideoSeekStart(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, long j) {
        super.onVideoSeekStart(videoStateInquirer, playEntity, j);
        this.a.notifyEvent(new CommonLayerEvent(207, Long.valueOf(j)));
        VideoContext videoContext = this.i;
        if (videoContext != null && videoContext.isCurrentSource(playEntity)) {
            this.i.onVideoSeekStart(videoStateInquirer, playEntity, j);
        }
    }

    @Override // com.ss.android.videoshop.mediaview.VideoPatchLayout, com.ss.android.videoshop.api.IVideoBusinessInfoListener
    public final void onBarrageMaskCallback(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, int i, String str) {
        super.onBarrageMaskCallback(videoStateInquirer, playEntity, i, str);
        this.a.notifyEvent(new CommonLayerEvent() { // from class: X.1HT6
        });
        VideoContext videoContext = this.i;
        if (videoContext != null && videoContext.isCurrentSource(playEntity)) {
            this.i.onBarrageMaskCallback(videoStateInquirer, playEntity, i, str);
        }
    }

    @Override // com.ss.android.videoshop.mediaview.VideoPatchLayout, com.ss.android.videoshop.api.IVideoBusinessInfoListener
    public final void onExternalSubtitlesCallback(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, int i, String str) {
        super.onExternalSubtitlesCallback(videoStateInquirer, playEntity, i, str);
        this.a.notifyEvent(new CommonLayerEvent() { // from class: X.1HT8
        });
        VideoContext videoContext = this.i;
        if (videoContext != null && videoContext.isCurrentSource(playEntity)) {
            this.i.onExternalSubtitlesCallback(videoStateInquirer, playEntity, i, str);
        }
    }

    @Override // com.ss.android.videoshop.mediaview.VideoPatchLayout, com.ss.android.videoshop.api.IVideoBusinessInfoListener
    public final void onExternalSubtitlesPathInfoCallback(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, String str, Error error) {
        super.onExternalSubtitlesPathInfoCallback(videoStateInquirer, playEntity, str, error);
        this.a.notifyEvent(new CommonLayerEvent() { // from class: X.1HT9
        });
        VideoContext videoContext = this.i;
        if (videoContext != null && videoContext.isCurrentSource(playEntity)) {
            this.i.onExternalSubtitlesPathInfoCallback(videoStateInquirer, playEntity, str, error);
        }
    }

    @Override // com.ss.android.videoshop.mediaview.VideoPatchLayout, com.ss.android.videoshop.api.IVideoEngineStateListener
    public final void onResolutionChanged(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, final Resolution resolution, boolean z) {
        this.a.notifyEvent(new CommonLayerEvent(resolution) { // from class: X.1HSz
            {
                super(201);
                if (resolution != null) {
                    resolution.toString();
                }
            }
        });
        VideoContext videoContext = this.i;
        if (videoContext != null && videoContext.isCurrentSource(playEntity)) {
            this.i.onResolutionChanged(videoStateInquirer, playEntity, resolution, z);
        }
    }

    @Override // com.ss.android.videoshop.mediaview.VideoPatchLayout, com.ss.android.videoshop.api.IVideoBusinessInfoListener
    public final void onSubSwitchCompletedCallback(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, int i, int i2) {
        super.onSubSwitchCompletedCallback(videoStateInquirer, playEntity, i, i2);
        this.a.notifyEvent(new CommonLayerEvent() { // from class: X.1HTA
        });
        VideoContext videoContext = this.i;
        if (videoContext != null && videoContext.isCurrentSource(playEntity)) {
            this.i.onSubSwitchCompletedCallback(videoStateInquirer, playEntity, i, i2);
        }
    }

    @Override // com.ss.android.videoshop.mediaview.VideoPatchLayout, com.ss.android.videoshop.api.IVideoEngineStateListener
    public final void onVideoSizeChanged(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, int i, int i2) {
        super.onVideoSizeChanged(videoStateInquirer, this.playEntity, i, i2);
        VideoContext videoContext = this.i;
        if (videoContext != null && videoContext.isCurrentSource(playEntity)) {
            this.i.onVideoSizeChanged(videoStateInquirer, playEntity, i, i2);
        }
    }

    @Override // com.ss.android.videoshop.mediaview.VideoPatchLayout, com.ss.android.videoshop.api.IVideoEngineStateListener
    public final void onVideoStreamBitrateChanged(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, Resolution resolution, int i) {
        super.onVideoStreamBitrateChanged(videoStateInquirer, playEntity, resolution, i);
        this.a.notifyEvent(new CommonLayerEvent() { // from class: X.1HT5
        });
        VideoContext videoContext = this.i;
        if (videoContext != null && videoContext.isCurrentSource(playEntity)) {
            this.i.onVideoStreamBitrateChanged(videoStateInquirer, playEntity, resolution, i);
        }
    }

    @Override // com.ss.android.videoshop.mediaview.VideoPatchLayout, com.ss.android.videoshop.api.IVideoEngineStateListener
    public final void onFrameDraw(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, int i, Map map) {
        super.onFrameDraw(videoStateInquirer, playEntity, i, map);
        this.a.notifyEvent(new CommonLayerEvent(215, Integer.valueOf(i)));
        VideoContext videoContext = this.i;
        if (videoContext != null && videoContext.isCurrentSource(playEntity)) {
            this.i.onFrameDraw(videoStateInquirer, playEntity, i, map);
        }
    }

    @Override // com.ss.android.videoshop.mediaview.VideoPatchLayout, com.ss.android.videoshop.api.IVideoEngineStateListener
    public final void onProgressUpdate(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, int i, int i2) {
        super.onProgressUpdate(videoStateInquirer, this.playEntity, i, i2);
        ProgressChangeEvent progressChangeEvent = this.d;
        progressChangeEvent.LIZLLL = i2;
        progressChangeEvent.LIZJ = i;
        this.a.notifyEvent(progressChangeEvent);
        VideoContext videoContext = this.i;
        if (videoContext != null && videoContext.isCurrentSource(playEntity)) {
            this.i.onProgressUpdate(videoStateInquirer, playEntity, i, i2);
        }
    }

    @Override // com.ss.android.videoshop.mediaview.VideoPatchLayout, com.ss.android.videoshop.api.IVideoEngineStateListener
    public final void onResolutionChangedByQuality(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, String str, boolean z, boolean z2) {
        this.a.notifyEvent(new CommonLayerEvent() { // from class: X.1HT7
        });
        VideoContext videoContext = this.i;
        if (videoContext != null && videoContext.isCurrentSource(playEntity)) {
            this.i.onResolutionChangedByQuality(videoStateInquirer, playEntity, str, z, z2);
        }
    }

    @Override // com.ss.android.videoshop.mediaview.VideoPatchLayout, com.ss.android.videoshop.api.IFullScreenChangeListener
    public final void onFullScreen(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, boolean z, int i, boolean z2, boolean z3) {
        VideoContext videoContext = this.i;
        if (videoContext != null && videoContext.isCurrentSource(playEntity)) {
            this.i.onFullScreen(videoStateInquirer, playEntity, z, i, z2, z3);
        }
    }
}
