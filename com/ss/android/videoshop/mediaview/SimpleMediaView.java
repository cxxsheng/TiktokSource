package com.ss.android.videoshop.mediaview;

import X.C0IPA;
import X.C0XNL;
import X.C1HTI;
import X.C1HTN;
import X.C1HTO;
import X.C1HTP;
import X.C1HTQ;
import X.C21576819Pn;
import X.C21600619Yr;
import X.C2330251G3g;
import X.C2362191HSc;
import X.C818160VwR;
import X.C934010aIu;
import X.InterfaceC2362341HSr;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.os.Build;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import android.widget.AbsListView;
import android.widget.RelativeLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.reflect.ReflectUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.videoshop.api.AttachListener;
import com.ss.android.videoshop.api.IPlayUrlConstructor;
import com.ss.android.videoshop.api.IVideoEngineFactory;
import com.ss.android.videoshop.api.IVideoPlayListener;
import com.ss.android.videoshop.api.VideoShop;
import com.ss.android.videoshop.api.VideoStateInquirer;
import com.ss.android.videoshop.context.VideoContext;
import com.ss.android.videoshop.entity.PlayEntity;
import com.ss.android.videoshop.event.IVideoLayerEvent;
import com.ss.android.videoshop.layer.ILayer;
import com.ss.android.videoshop.layer.stub.BaseVideoLayer;
import com.ss.android.videoshop.log.tracer.LogTracer;
import com.ss.android.videoshop.log.tracer.PathID;
import com.ss.android.videoshop.mediaview.SimpleMediaView;
import com.ss.android.videoshop.settings.PlaySettings;
import com.ss.ttm.player.PlaybackParams;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.net.TTVNetClient;
import defpackage.v2;
import java.util.List;

/* loaded from: classes48.dex */
public class SimpleMediaView extends RelativeLayout {
    public static boolean LOG_SIZE;
    public boolean asyncPosition;
    public boolean asyncRelease;
    public AttachListener attachListener;
    public Rect cacheRect;
    public boolean canPlayBackground;
    public boolean deactiveLayerWhenRelease;
    public float dimens;
    public boolean hideHostWhenRelease;
    public boolean inList;
    public boolean isAttached;
    public boolean isViewInited;
    public int lastHeight;
    public int lastWidth;
    public C1HTP layerEventListener;
    public LayerHostMediaLayout layerHostMediaLayout;
    public boolean mUseSurfaceView;
    public boolean mVideoMethodOpt;
    public int mVideoViewType;
    public Lifecycle observedLifecycle;
    public C934010aIu outlineProvider;
    public PlaybackParams playBackParams;
    public PlaySettings playSettings;
    public IPlayUrlConstructor playUrlConstructor;
    public PlayEntity playerEntity;
    public float radius;
    public C1HTN roundViewDelegate;
    public ViewTreeObserver.OnScrollChangedListener scrollChangedListener;
    public boolean scrollVisible;
    public C1HTQ surfaceViewConfiger;
    public boolean tryToInterceptPlay;
    public TTVNetClient ttvNetClient;
    public boolean useActiveLayers;
    public boolean useBlackCover;
    public VideoContext videoContext;
    public IVideoEngineFactory videoEngineFactory;
    public InterfaceC2362341HSr videoPlayConfiger;
    public ViewTreeObserver viewTreeObserver;

    public boolean com_ss_android_videoshop_mediaview_SimpleMediaView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    public C1HTP getLayerEventListener() {
        return null;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_ss_android_videoshop_mediaview_SimpleMediaView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public AttachListener getAttachListener() {
        return this.attachListener;
    }

    public Lifecycle getObservedLifecycle() {
        return this.observedLifecycle;
    }

    public PlayEntity getPlayEntity() {
        return this.playerEntity;
    }

    public float getRadius() {
        return this.radius;
    }

    public InterfaceC2362341HSr getVideoPlayConfiger() {
        return this.videoPlayConfiger;
    }

    public boolean isInList() {
        return this.inList;
    }

    public void onAttach() {
        doAttach();
    }

    public void onDetach() {
        doDetach();
    }

    public void doAttach() {
        this.isAttached = true;
        attachOrDetachView();
    }

    public void doDetach() {
        this.isAttached = false;
        attachOrDetachView();
    }

    public int getCurrentPosition() {
        return getCurrentPosition(this.asyncPosition);
    }

    public boolean isLoop() {
        return this.playSettings.isLoop();
    }

    public boolean isMute() {
        return this.playSettings.isMute();
    }

    private void attachOrDetachView() {
        if (this.isAttached) {
            attachView();
        } else {
            detachView();
        }
    }

    private void initVideoContextIfNeed() {
        if (this.videoContext == null) {
            this.videoContext = VideoContext.getVideoContext(getContext());
        }
    }

    private void initViewAndPlay() {
        initViewIfNeed(getContext());
        playInternal();
    }

    public void detachLayerHostLayout() {
        if (this.layerHostMediaLayout != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
            this.layerHostMediaLayout.setParentView(null);
            this.layerHostMediaLayout = null;
        }
    }

    public void enterFullScreen() {
        VideoContext videoContext;
        LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
        if (layerHostMediaLayout != null && (videoContext = layerHostMediaLayout.i) != null) {
            videoContext.enterFullScreen();
        }
    }

    public int getVideoViewMarginTop() {
        LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
        if (layerHostMediaLayout != null) {
            return layerHostMediaLayout.getVideoViewMarginTop();
        }
        return -1;
    }

    private void playInternal() {
        VideoContext videoContext = this.videoContext;
        if (videoContext != null) {
            videoContext.setSimpleMediaView(this);
        }
        setParams();
        this.layerHostMediaLayout.setCanPlayBackground(this.canPlayBackground);
        this.layerHostMediaLayout.play();
    }

    private void removeListener() {
        ViewTreeObserver viewTreeObserver = this.viewTreeObserver;
        if (viewTreeObserver != null && viewTreeObserver.isAlive()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnScrollChangedListener(this.viewTreeObserver, this.scrollChangedListener);
            return;
        }
        ViewTreeObserver viewTreeObserver2 = getViewTreeObserver();
        if (viewTreeObserver2 == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnScrollChangedListener(viewTreeObserver2, this.scrollChangedListener);
    }

    public void clearLayers() {
        LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
        if (layerHostMediaLayout != null) {
            layerHostMediaLayout.LIZ();
            return;
        }
        VideoContext videoContext = this.videoContext;
        if (videoContext == null || !videoContext.isCurrentView(this)) {
            return;
        }
        this.videoContext.clearLayers();
    }

    public void exitFullScreen() {
        LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
        if (layerHostMediaLayout != null) {
            VideoContext videoContext = layerHostMediaLayout.i;
            if (videoContext != null) {
                videoContext.exitFullScreen();
                return;
            }
            return;
        }
        VideoContext videoContext2 = this.videoContext;
        if (videoContext2 == null || !videoContext2.isCurrentView(this)) {
            return;
        }
        this.videoContext.exitFullScreen();
    }

    public C2362191HSc fetchVideoSnapshotInfo() {
        LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
        if (layerHostMediaLayout != null) {
            return layerHostMediaLayout.fetchVideoSnapshotInfo();
        }
        VideoContext videoContext = this.videoContext;
        if (videoContext != null && videoContext.isCurrentView(this)) {
            return this.videoContext.fetchVideoSnapshotInfo();
        }
        return null;
    }

    public int getDuration() {
        LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
        if (layerHostMediaLayout != null) {
            return layerHostMediaLayout.getDuration();
        }
        VideoContext videoContext = this.videoContext;
        if (videoContext != null && videoContext.isCurrentView(this)) {
            return this.videoContext.getDuration();
        }
        return 0;
    }

    public LayerHostMediaLayout getLayerHostMediaLayout() {
        LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
        if (layerHostMediaLayout != null) {
            return layerHostMediaLayout;
        }
        VideoContext videoContext = this.videoContext;
        if (videoContext != null && videoContext.isCurrentView(this)) {
            return this.videoContext.getLayerHostMediaLayout();
        }
        return null;
    }

    public PlaybackParams getPlayBackParams() {
        LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
        if (layerHostMediaLayout != null) {
            return layerHostMediaLayout.getPlayBackParams();
        }
        VideoContext videoContext = this.videoContext;
        if (videoContext != null && videoContext.isCurrentView(this)) {
            return this.videoContext.getPlayBackParams();
        }
        return this.playBackParams;
    }

    public TTVideoEngine getVideoEngine() {
        LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
        if (layerHostMediaLayout != null) {
            return layerHostMediaLayout.getVideoEngine();
        }
        VideoContext videoContext = this.videoContext;
        if (videoContext != null && videoContext.isCurrentView(this)) {
            return this.videoContext.getVideoEngine();
        }
        return null;
    }

    public VideoStateInquirer getVideoStateInquirer() {
        LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
        if (layerHostMediaLayout != null) {
            return layerHostMediaLayout.getVideoStateInquirer();
        }
        VideoContext videoContext = this.videoContext;
        if (videoContext != null && videoContext.isCurrentView(this)) {
            return this.videoContext.getVideoStateInquirer();
        }
        return null;
    }

    public int getWatchedDuration() {
        LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
        if (layerHostMediaLayout != null) {
            return layerHostMediaLayout.getWatchedDuration();
        }
        VideoContext videoContext = this.videoContext;
        if (videoContext != null && videoContext.isCurrentView(this)) {
            return this.videoContext.getWatchedDuration();
        }
        return 0;
    }

    public boolean isEnteringFullScreen() {
        VideoContext videoContext = this.videoContext;
        if (videoContext != null && videoContext.isCurrentView(this) && this.videoContext.isEnteringFullScreen()) {
            return true;
        }
        return false;
    }

    public boolean isExitingFullScreen() {
        VideoContext videoContext = this.videoContext;
        if (videoContext != null && videoContext.isCurrentView(this) && this.videoContext.isExitingFullScreen()) {
            return true;
        }
        return false;
    }

    public boolean isFullScreen() {
        VideoContext videoContext = this.videoContext;
        if (videoContext != null && videoContext.isCurrentView(this) && this.videoContext.isFullScreen()) {
            return true;
        }
        return false;
    }

    public boolean isFullScreening() {
        VideoContext videoContext = this.videoContext;
        if (videoContext != null && videoContext.isCurrentView(this) && this.videoContext.isFullScreening()) {
            return true;
        }
        return false;
    }

    public boolean isHalfScreen() {
        VideoContext videoContext = this.videoContext;
        if (videoContext != null && videoContext.isCurrentView(this) && this.videoContext.isHalfScreen()) {
            return true;
        }
        return false;
    }

    public boolean isPaused() {
        LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
        if (layerHostMediaLayout != null) {
            return layerHostMediaLayout.isPaused();
        }
        VideoContext videoContext = this.videoContext;
        if (videoContext != null && videoContext.isCurrentView(this)) {
            return this.videoContext.isPaused();
        }
        return false;
    }

    public boolean isPlayCompleted() {
        LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
        if (layerHostMediaLayout != null) {
            return layerHostMediaLayout.isPlayCompleted();
        }
        VideoContext videoContext = this.videoContext;
        if (videoContext != null && videoContext.isCurrentView(this)) {
            return this.videoContext.isPlayCompleted();
        }
        return false;
    }

    public boolean isPlayed() {
        LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
        if (layerHostMediaLayout != null) {
            return layerHostMediaLayout.isPlayed();
        }
        VideoContext videoContext = this.videoContext;
        if (videoContext != null && videoContext.isCurrentView(this)) {
            return this.videoContext.isPlayed();
        }
        return false;
    }

    public boolean isPlaying() {
        LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
        if (layerHostMediaLayout != null) {
            return layerHostMediaLayout.isPlaying();
        }
        VideoContext videoContext = this.videoContext;
        if (videoContext != null && videoContext.isCurrentView(this)) {
            return this.videoContext.isPlaying();
        }
        return false;
    }

    public boolean isReleased() {
        LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
        if (layerHostMediaLayout != null) {
            return layerHostMediaLayout.isReleased();
        }
        VideoContext videoContext = this.videoContext;
        if (videoContext != null && videoContext.isCurrentView(this)) {
            return this.videoContext.isReleased();
        }
        return true;
    }

    public boolean isStarted() {
        LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
        if (layerHostMediaLayout != null) {
            return layerHostMediaLayout.isStarted();
        }
        VideoContext videoContext = this.videoContext;
        if (videoContext != null && videoContext.isCurrentView(this)) {
            return this.videoContext.isStarted();
        }
        return false;
    }

    public boolean isUseBlackCover() {
        LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
        if (layerHostMediaLayout != null) {
            return layerHostMediaLayout.isUseBlackCover();
        }
        VideoContext videoContext = this.videoContext;
        if (videoContext != null && videoContext.isCurrentView(this)) {
            return this.videoContext.isUseBlackCover();
        }
        return false;
    }

    public boolean isZoomingEnabled() {
        LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
        if (layerHostMediaLayout != null) {
            return layerHostMediaLayout.isZoomingEnabled();
        }
        VideoContext videoContext = this.videoContext;
        if (videoContext != null && videoContext.isCurrentView(this)) {
            return this.videoContext.isZoomingEnabled();
        }
        return false;
    }

    public void pause() {
        LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
        if (layerHostMediaLayout != null) {
            layerHostMediaLayout.pause();
            return;
        }
        VideoContext videoContext = this.videoContext;
        if (videoContext == null || !videoContext.isCurrentView(this)) {
            return;
        }
        this.videoContext.pause();
    }

    public void release() {
        LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
        if (layerHostMediaLayout != null && layerHostMediaLayout.getParent() == this) {
            this.layerHostMediaLayout.release();
            return;
        }
        VideoContext videoContext = this.videoContext;
        if (videoContext == null || !videoContext.isCurrentView(this)) {
            return;
        }
        this.videoContext.release();
    }

    public void resumeProgressUpdate() {
        LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
        if (layerHostMediaLayout != null) {
            layerHostMediaLayout.resumeProgressUpdate();
            return;
        }
        VideoContext videoContext = this.videoContext;
        if (videoContext == null || !videoContext.isCurrentView(this)) {
            return;
        }
        this.videoContext.resumeProgressUpdate();
    }

    private void attachView() {
        VideoContext videoContext;
        if (this.inList && (videoContext = this.videoContext) != null) {
            videoContext.attachMediaView(this);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("attachView simplemediaview hash:");
        sb.append(hashCode());
        sb.append(" scrollVisible:");
        sb.append(this.scrollVisible);
        StringBuilderCache.release(sb);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDetachedFromWindow hash:");
        sb.append(hashCode());
        sb.append(" class:");
        sb.append(getClass().getSimpleName());
        StringBuilderCache.release(sb);
        onDetach();
        removeListener();
    }

    @Override // android.view.View
    public void onFinishTemporaryDetach() {
        super.onFinishTemporaryDetach();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onFinishTemporaryDetach hash:");
        sb.append(hashCode());
        sb.append(" class:");
        sb.append(getClass().getSimpleName());
        StringBuilderCache.release(sb);
        onAttach();
    }

    @Override // android.view.View
    public void onStartTemporaryDetach() {
        super.onStartTemporaryDetach();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onStartTemporaryDetach hash:");
        sb.append(hashCode());
        sb.append(" class:");
        sb.append(getClass().getSimpleName());
        StringBuilderCache.release(sb);
        onDetach();
    }

    public void play() {
        if (this.playerEntity == null) {
            return;
        }
        if (this.layerHostMediaLayout != null) {
            playInternal();
            return;
        }
        VideoContext videoContext = this.videoContext;
        if (videoContext != null && videoContext.isCurrentView(this)) {
            LayerHostMediaLayout layerHostMediaLayout = this.videoContext.getLayerHostMediaLayout();
            if (layerHostMediaLayout == null) {
                return;
            }
            layerHostMediaLayout.setPlayEntity(this.playerEntity);
            this.videoContext.play();
            return;
        }
        initViewAndPlay();
    }

    private void detachView() {
        String videoId;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(">>>>>>> detachView called hash:");
        sb.append(hashCode());
        sb.append(" vid:");
        PlayEntity playEntity = this.playerEntity;
        if (playEntity != null) {
            videoId = playEntity.getVideoId();
        } else {
            videoId = "null";
        }
        sb.append(videoId);
        StringBuilderCache.release(sb);
        VideoContext videoContext = this.videoContext;
        if (videoContext != null && this.inList) {
            videoContext.detachMediaView(this);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("<<<<<<<< detachView end hash:");
        sb2.append(hashCode());
        StringBuilderCache.release(sb2);
    }

    private void setParams() {
        this.layerHostMediaLayout.setPlayEntity(this.playerEntity);
        this.layerHostMediaLayout.observeLifeCycle(this.observedLifecycle);
        InterfaceC2362341HSr interfaceC2362341HSr = this.videoPlayConfiger;
        if (interfaceC2362341HSr != null) {
            this.layerHostMediaLayout.setVideoPlayConfiger(interfaceC2362341HSr);
        }
        C1HTQ c1htq = this.surfaceViewConfiger;
        if (c1htq != null) {
            this.layerHostMediaLayout.setSurfaceViewConfiger(c1htq);
        }
        this.layerHostMediaLayout.setUseActiveLayers(this.useActiveLayers);
        this.layerHostMediaLayout.setDeactiveLayerWhenRelease(this.deactiveLayerWhenRelease);
        this.layerHostMediaLayout.setVideoMethodOpt(this.mVideoMethodOpt);
        this.layerHostMediaLayout.setUseBlackCover(this.useBlackCover);
        this.layerHostMediaLayout.setHideHostWhenRelease(this.hideHostWhenRelease);
        this.layerHostMediaLayout.setVideoEngineFactory(this.videoEngineFactory);
        this.layerHostMediaLayout.setPlayUrlConstructor(this.playUrlConstructor);
        this.layerHostMediaLayout.setTtvNetClient(this.ttvNetClient);
        this.layerHostMediaLayout.setTryToInterceptPlay(this.tryToInterceptPlay);
        this.layerHostMediaLayout.setPlayBackParams(this.playBackParams);
        this.layerHostMediaLayout.setAsyncPosition(this.asyncPosition);
        this.layerHostMediaLayout.setAsyncRelease(this.asyncRelease);
        this.layerHostMediaLayout.setLayerEventListener(null);
    }

    public Bitmap getVideoFrame() {
        LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
        if (layerHostMediaLayout != null) {
            return layerHostMediaLayout.getVideoFrame();
        }
        VideoContext videoContext = this.videoContext;
        if (videoContext != null && videoContext.isCurrentView(this)) {
            return this.videoContext.getVideoFrame();
        }
        return null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        boolean z;
        PlayEntity playEntity;
        super.onAttachedToWindow();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onAttachedToWindow hash:");
        sb.append(hashCode());
        sb.append(" class:");
        sb.append(getClass().getSimpleName());
        StringBuilderCache.release(sb);
        ViewParent parent = getParent();
        while (true) {
            z = true;
            if (parent != null) {
                if (parent instanceof AbsListView) {
                    break;
                } else {
                    parent = parent.getParent();
                }
            } else {
                for (ViewParent parent2 = getParent(); parent2 != null; parent2 = parent2.getParent()) {
                    try {
                        if (parent2 instanceof RecyclerView) {
                            break;
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.videoshop.ut.VideoUIUtils", "isInRecyclerView", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }
                z = false;
            }
        }
        this.inList = z;
        onAttach();
        LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
        if (layerHostMediaLayout != null && (playEntity = this.playerEntity) != null && playEntity.equals(layerHostMediaLayout.playEntity) && this.layerHostMediaLayout.playEntity != this.playerEntity && !isReleased()) {
            this.playerEntity = this.layerHostMediaLayout.playEntity;
        }
        this.viewTreeObserver = getViewTreeObserver();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnScrollChangedListener(this.viewTreeObserver, this.scrollChangedListener);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
    }

    public void setAttachListener(AttachListener attachListener) {
        this.attachListener = attachListener;
    }

    public void setCanPlayBackground(boolean z) {
        this.canPlayBackground = z;
    }

    public void setUseSurfaceView(boolean z) {
        this.mUseSurfaceView = z;
    }

    public SimpleMediaView(Context context) {
        this(context, null);
    }

    public void onFoldScreenConfigChange(boolean z) {
        this.videoContext.onFoldScreenConfigChange(z);
    }

    public void registerVideoPlayListener(IVideoPlayListener iVideoPlayListener) {
        VideoContext videoContext = this.videoContext;
        if (videoContext != null) {
            videoContext.registerVideoPlayListener(iVideoPlayListener);
        }
    }

    public void setEnablePortraitFullScreen(boolean z) {
        this.videoContext.setEnablePortraitFullScreen(z);
    }

    public void setLayerEventListener(C1HTP c1htp) {
        LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
        if (layerHostMediaLayout != null) {
            layerHostMediaLayout.setLayerEventListener(c1htp);
        }
    }

    public void setPlayEntity(PlayEntity playEntity) {
        setPlayEntity(playEntity, false);
    }

    public void setPortrait(boolean z) {
        VideoContext videoContext = this.videoContext;
        if (videoContext != null) {
            videoContext.setPortrait(z);
        }
    }

    public void setTextureLayout(int i) {
        setTextureLayout(i, null);
    }

    public void unregisterVideoPlayListener(IVideoPlayListener iVideoPlayListener) {
        VideoContext videoContext = this.videoContext;
        if (videoContext != null) {
            videoContext.unregisterVideoPlayListener(iVideoPlayListener);
        }
    }

    public void observeLifeCycle(Lifecycle lifecycle) {
        if (lifecycle != null) {
            this.observedLifecycle = lifecycle;
            LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
            if (layerHostMediaLayout != null) {
                layerHostMediaLayout.observeLifeCycle(lifecycle);
            }
        }
    }

    public void setDeactiveLayerWhenRelease(boolean z) {
        this.deactiveLayerWhenRelease = z;
        LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
        if (layerHostMediaLayout != null) {
            layerHostMediaLayout.setDeactiveLayerWhenRelease(z);
        }
    }

    public void setPlayUrlConstructor(IPlayUrlConstructor iPlayUrlConstructor) {
        this.playUrlConstructor = iPlayUrlConstructor;
        LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
        if (layerHostMediaLayout != null) {
            layerHostMediaLayout.setPlayUrlConstructor(iPlayUrlConstructor);
        }
    }

    public void setSurfaceViewConfiger(C1HTQ c1htq) {
        this.surfaceViewConfiger = c1htq;
        LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
        if (layerHostMediaLayout != null) {
            layerHostMediaLayout.setVideoPlayConfiger(this.videoPlayConfiger);
        }
    }

    public void setTtvNetClient(TTVNetClient tTVNetClient) {
        this.ttvNetClient = tTVNetClient;
        LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
        if (layerHostMediaLayout != null) {
            layerHostMediaLayout.setTtvNetClient(tTVNetClient);
        }
    }

    public void setUseActiveLayers(boolean z) {
        this.useActiveLayers = z;
        LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
        if (layerHostMediaLayout != null) {
            layerHostMediaLayout.setUseActiveLayers(z);
        }
    }

    public void setVideoMethodOpt(boolean z) {
        this.mVideoMethodOpt = z;
        LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
        if (layerHostMediaLayout != null) {
            layerHostMediaLayout.setVideoMethodOpt(z);
        }
    }

    public void setVideoPlayConfiger(InterfaceC2362341HSr interfaceC2362341HSr) {
        this.videoPlayConfiger = interfaceC2362341HSr;
        LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
        if (layerHostMediaLayout != null) {
            layerHostMediaLayout.setVideoPlayConfiger(interfaceC2362341HSr);
        }
    }

    private boolean recheckLayerHostMediaLayoutParent(LayerHostMediaLayout layerHostMediaLayout) {
        try {
            layerHostMediaLayout.getParent();
            return false;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.videoshop.mediaview.SimpleMediaView", "recheckLayerHostMediaLayoutParent", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return false;
        }
    }

    public int getCurrentPosition(boolean z) {
        LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
        if (layerHostMediaLayout != null) {
            return layerHostMediaLayout.getCurrentPosition(z);
        }
        VideoContext videoContext = this.videoContext;
        if (videoContext != null && videoContext.isCurrentView(this)) {
            return this.videoContext.getCurrentPosition(z);
        }
        return 0;
    }

    public boolean isVisible(View view) {
        if (view == null || !view.isShown()) {
            return false;
        }
        this.cacheRect.setEmpty();
        return view.getGlobalVisibleRect(this.cacheRect);
    }

    public boolean notifyEvent(IVideoLayerEvent iVideoLayerEvent) {
        if (iVideoLayerEvent != null) {
            LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
            if (layerHostMediaLayout != null) {
                return layerHostMediaLayout.LJ(iVideoLayerEvent);
            }
            VideoContext videoContext = this.videoContext;
            if (videoContext != null && videoContext.isCurrentView(this)) {
                return this.videoContext.notifyEvent(iVideoLayerEvent);
            }
            return false;
        }
        return false;
    }

    public void removeLayer(int i) {
        LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
        if (layerHostMediaLayout != null) {
            layerHostMediaLayout.a.removeLayer(i);
            return;
        }
        VideoContext videoContext = this.videoContext;
        if (videoContext == null || !videoContext.isCurrentView(this)) {
            return;
        }
        this.videoContext.removeLayer(i);
    }

    public void resumeVideoSnapshotInfo(C2362191HSc c2362191HSc) {
        LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
        if (layerHostMediaLayout != null) {
            layerHostMediaLayout.resumeVideoSnapshotInfo(c2362191HSc);
            return;
        }
        VideoContext videoContext = this.videoContext;
        if (videoContext == null || !videoContext.isCurrentView(this)) {
            return;
        }
        this.videoContext.resumeVideoSnapshotInfo(c2362191HSc);
    }

    public void seekTo(long j) {
        LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
        if (layerHostMediaLayout != null) {
            layerHostMediaLayout.seekTo(j);
            return;
        }
        VideoContext videoContext = this.videoContext;
        if (videoContext == null || !videoContext.isCurrentView(this)) {
            return;
        }
        this.videoContext.seekTo(j);
    }

    public void setAsyncPosition(boolean z) {
        this.asyncPosition = z;
        LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
        if (layerHostMediaLayout != null) {
            layerHostMediaLayout.setAsyncPosition(z);
            return;
        }
        VideoContext videoContext = this.videoContext;
        if (videoContext == null || !videoContext.isCurrentView(this)) {
            return;
        }
        this.videoContext.setAsyncPosition(z);
    }

    public void setAsyncRelease(boolean z) {
        this.asyncRelease = z;
        LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
        if (layerHostMediaLayout != null) {
            layerHostMediaLayout.setAsyncRelease(z);
            return;
        }
        VideoContext videoContext = this.videoContext;
        if (videoContext == null || !videoContext.isCurrentView(this)) {
            return;
        }
        this.videoContext.setAsyncRelease(z);
    }

    public void setHideHostWhenRelease(boolean z) {
        this.hideHostWhenRelease = z;
        LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
        if (layerHostMediaLayout != null) {
            layerHostMediaLayout.setHideHostWhenRelease(z);
            return;
        }
        VideoContext videoContext = this.videoContext;
        if (videoContext == null || !videoContext.isCurrentView(this)) {
            return;
        }
        this.videoContext.setHideHostWhenRelease(z);
    }

    public void setLoop(boolean z) {
        this.playSettings.setLoop(z);
        LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
        if (layerHostMediaLayout != null) {
            layerHostMediaLayout.setLoop(z);
            return;
        }
        VideoContext videoContext = this.videoContext;
        if (videoContext == null || !videoContext.isCurrentView(this)) {
            return;
        }
        this.videoContext.setLoop(z);
    }

    public void setMute(boolean z) {
        this.playSettings.setMute(z);
        LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
        if (layerHostMediaLayout != null) {
            layerHostMediaLayout.setMute(z);
            return;
        }
        VideoContext videoContext = this.videoContext;
        if (videoContext == null || !videoContext.isCurrentView(this)) {
            return;
        }
        this.videoContext.setMute(z);
    }

    public void setPlayBackParams(PlaybackParams playbackParams) {
        this.playBackParams = playbackParams;
        LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
        if (layerHostMediaLayout != null) {
            layerHostMediaLayout.setPlayBackParams(playbackParams);
            return;
        }
        VideoContext videoContext = this.videoContext;
        if (videoContext == null || !videoContext.isCurrentView(this)) {
            return;
        }
        this.videoContext.setPlayBackParams(playbackParams);
    }

    public void setReleaseEngineEnabled(boolean z) {
        LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
        if (layerHostMediaLayout != null) {
            layerHostMediaLayout.setReleaseEngineEnabled(z);
            return;
        }
        VideoContext videoContext = this.videoContext;
        if (videoContext == null || !videoContext.isCurrentView(this)) {
            return;
        }
        this.videoContext.setReleaseEngineEnabled(z);
    }

    public void setRenderMode(int i) {
        this.playSettings.setRenderMode(i);
        LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
        if (layerHostMediaLayout != null) {
            layerHostMediaLayout.setRenderMode(i);
            return;
        }
        VideoContext videoContext = this.videoContext;
        if (videoContext == null || !videoContext.isCurrentView(this)) {
            return;
        }
        this.videoContext.setRenderMode(i);
    }

    public void setStartTime(int i) {
        LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
        if (layerHostMediaLayout != null) {
            layerHostMediaLayout.setStartTime(i);
            return;
        }
        VideoContext videoContext = this.videoContext;
        if (videoContext == null || !videoContext.isCurrentView(this)) {
            return;
        }
        this.videoContext.setStartTime(i);
    }

    public void setTryToInterceptPlay(boolean z) {
        this.tryToInterceptPlay = z;
        LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
        if (layerHostMediaLayout != null) {
            layerHostMediaLayout.setTryToInterceptPlay(z);
            return;
        }
        VideoContext videoContext = this.videoContext;
        if (videoContext == null || !videoContext.isCurrentView(this)) {
            return;
        }
        this.videoContext.setTryToInterceptPlay(z);
    }

    public void setUseBlackCover(boolean z) {
        this.useBlackCover = z;
        LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
        if (layerHostMediaLayout != null) {
            layerHostMediaLayout.setUseBlackCover(z);
            return;
        }
        VideoContext videoContext = this.videoContext;
        if (videoContext == null || !videoContext.isCurrentView(this)) {
            return;
        }
        this.videoContext.setUseBlackCover(z);
    }

    public void setVideoEngineFactory(IVideoEngineFactory iVideoEngineFactory) {
        this.videoEngineFactory = iVideoEngineFactory;
        LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
        if (layerHostMediaLayout != null) {
            layerHostMediaLayout.setVideoEngineFactory(iVideoEngineFactory);
            return;
        }
        VideoContext videoContext = this.videoContext;
        if (videoContext == null || !videoContext.isCurrentView(this)) {
            return;
        }
        this.videoContext.setVideoEngineFactory(iVideoEngineFactory);
    }

    public void setZoomingEnabled(boolean z) {
        LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
        if (layerHostMediaLayout != null) {
            layerHostMediaLayout.setZoomingEnabled(z);
            return;
        }
        VideoContext videoContext = this.videoContext;
        if (videoContext == null || !videoContext.isCurrentView(this)) {
            return;
        }
        this.videoContext.setZoomingEnabled(z);
    }

    public static void detachFromParent(View view) {
        if (view != null && view.getParent() != null) {
            ViewParent parent = view.getParent();
            if (!(parent instanceof ViewGroup)) {
                return;
            }
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, view);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.videoshop.mediaview.SimpleMediaView", "detachFromParent", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public void addLayers(BaseVideoLayer... baseVideoLayerArr) {
        LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
        if (layerHostMediaLayout != null) {
            layerHostMediaLayout.a.addLayers(baseVideoLayerArr);
            return;
        }
        VideoContext videoContext = this.videoContext;
        if (videoContext != null && videoContext.isCurrentView(this)) {
            this.videoContext.addLayers(baseVideoLayerArr);
            return;
        }
        initViewIfNeed(getContext());
        LayerHostMediaLayout layerHostMediaLayout2 = this.layerHostMediaLayout;
        if (layerHostMediaLayout2 == null) {
            return;
        }
        layerHostMediaLayout2.a.addLayers(baseVideoLayerArr);
    }

    public BaseVideoLayer getLayer(int i) {
        LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
        if (layerHostMediaLayout != null) {
            ILayer layer = layerHostMediaLayout.a.getLayer(i);
            if (!(layer instanceof BaseVideoLayer)) {
                return null;
            }
            return (BaseVideoLayer) layer;
        }
        VideoContext videoContext = this.videoContext;
        if (videoContext == null || !videoContext.isCurrentView(this)) {
            return null;
        }
        return this.videoContext.getLayer(i);
    }

    public void removeLayer(BaseVideoLayer baseVideoLayer) {
        if (baseVideoLayer == null) {
            return;
        }
        LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
        if (layerHostMediaLayout != null) {
            layerHostMediaLayout.a.removeLayer(baseVideoLayer);
            return;
        }
        VideoContext videoContext = this.videoContext;
        if (videoContext == null || !videoContext.isCurrentView(this)) {
            return;
        }
        this.videoContext.removeLayer(baseVideoLayer);
    }

    public void setRadius(float f) {
        if (f > 0.0f && this.radius != f) {
            this.radius = f;
            if (!getClipToOutline()) {
                setOutlineProvider(this.outlineProvider);
                setClipToOutline(true);
            }
            this.outlineProvider.LIZ = f;
            invalidate();
        }
    }

    private void initViewIfNeed(Context context) {
        if (context != null && this.layerHostMediaLayout == null) {
            if (this.mUseSurfaceView && !VideoShop.onlyHDRUseSurfaceView) {
                if (Build.VERSION.SDK_INT < 24) {
                    this.mVideoViewType = 2;
                } else {
                    this.mVideoViewType = 1;
                }
            } else {
                this.mVideoViewType = 0;
            }
            LayerHostMediaLayout layerHostMediaLayout = new LayerHostMediaLayout(context);
            this.layerHostMediaLayout = layerHostMediaLayout;
            if (!VideoShop.onlyHDRUseSurfaceView) {
                layerHostMediaLayout.setVideoViewType(this.mVideoViewType);
            }
            this.layerHostMediaLayout.initVideoViewIfNeeded();
            this.layerHostMediaLayout.setUseActiveLayers(this.useActiveLayers);
            this.layerHostMediaLayout.setDeactiveLayerWhenRelease(this.deactiveLayerWhenRelease);
            addView(this.layerHostMediaLayout, new ViewGroup.LayoutParams(-1, -1));
            this.layerHostMediaLayout.setUseActiveLayers(this.useActiveLayers);
            this.layerHostMediaLayout.setDeactiveLayerWhenRelease(this.deactiveLayerWhenRelease);
            this.layerHostMediaLayout.setParentView(this);
            this.layerHostMediaLayout.observeLifeCycle(this.observedLifecycle);
        }
    }

    public void addLayers(List<BaseVideoLayer> list) {
        LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
        if (layerHostMediaLayout != null) {
            layerHostMediaLayout.a.addLayers(list);
            return;
        }
        VideoContext videoContext = this.videoContext;
        if (videoContext != null && videoContext.isCurrentView(this)) {
            this.videoContext.addLayers(list);
            return;
        }
        initViewIfNeed(getContext());
        LayerHostMediaLayout layerHostMediaLayout2 = this.layerHostMediaLayout;
        if (layerHostMediaLayout2 == null) {
            return;
        }
        layerHostMediaLayout2.a.addLayers(list);
    }

    public void attachLayerHostLayout(LayerHostMediaLayout layerHostMediaLayout) {
        if (layerHostMediaLayout != null) {
            detachLayerHostLayout();
            detachFromParent(layerHostMediaLayout);
            boolean zRecheckLayerHostMediaLayoutParent = recheckLayerHostMediaLayoutParent(layerHostMediaLayout);
            this.layerHostMediaLayout = layerHostMediaLayout;
            PlaybackParams playbackParams = layerHostMediaLayout.playBackParams;
            if (playbackParams != this.playBackParams) {
                this.playBackParams = playbackParams;
            }
            this.useActiveLayers = layerHostMediaLayout.getUseActiveLayers();
            this.deactiveLayerWhenRelease = layerHostMediaLayout.getDeactiveLayerWhenRelease();
            layerHostMediaLayout.getLayerEventListener();
            this.observedLifecycle = layerHostMediaLayout.getObservedLifecycle();
            try {
                addView(layerHostMediaLayout, new ViewGroup.LayoutParams(-1, -1));
                this.layerHostMediaLayout.setParentView(this);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.videoshop.mediaview.SimpleMediaView", "attachLayerHostLayout", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = new StringBuilder("removeAgain:");
                sb.append(zRecheckLayerHostMediaLayoutParent);
                sb.append("\n");
                for (ViewParent parent = layerHostMediaLayout.getParent(); parent != null; parent = parent.getParent()) {
                    sb.append(parent.toString());
                    sb.append("\n");
                }
                throw new RuntimeException(sb.toString(), e);
            }
        }
    }

    public void getVideoFrame(C1HTI c1hti) {
        LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
        if (layerHostMediaLayout != null) {
            layerHostMediaLayout.getVideoFrame(c1hti);
            return;
        }
        VideoContext videoContext = this.videoContext;
        if (videoContext != null && videoContext.isCurrentView(this)) {
            this.videoContext.getVideoFrame(c1hti);
        } else {
            c1hti.LIZ(null);
        }
    }

    public void initView(Context context) {
        ComponentCallbacks2 componentCallbacks2LIZ = C21600619Yr.LIZ(context);
        long id = ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()).getId();
        long id2 = ThreadMethodProxy.currentThread().getId();
        if (componentCallbacks2LIZ != null && !this.isViewInited && id == id2) {
            if (componentCallbacks2LIZ instanceof LifecycleOwner) {
                this.observedLifecycle = ((LifecycleOwner) componentCallbacks2LIZ).getLifecycle();
            }
            initVideoContextIfNeed();
            this.outlineProvider = new C934010aIu();
            setRadius(this.dimens);
            this.isViewInited = true;
        }
    }

    @Override // android.view.View
    public void setLayoutParams(ViewGroup.LayoutParams layoutParams) {
        INVOKESPECIAL_com_ss_android_videoshop_mediaview_SimpleMediaView_com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, layoutParams);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setLayoutParams:");
        sb.append(layoutParams.width);
        sb.append("*");
        sb.append(layoutParams.height);
        StringBuilderCache.release(sb);
        C2330251G3g c2330251G3gLIZIZ = C2330251G3g.LIZIZ("SMVSetLayoutParams", PathID.TEXTURE_SIZE, 3);
        if (c2330251G3gLIZIZ != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("width:");
            sb2.append(layoutParams.width);
            sb2.append("  height:");
            sb2.append(layoutParams.height);
            c2330251G3gLIZIZ.LIZ("info", StringBuilderCache.release(sb2));
            LogTracer.INS.addTrace(this.videoContext.getPlayEntity(), c2330251G3gLIZIZ);
        }
        if (LOG_SIZE) {
            ThreadMethodProxy.currentThread().getStackTrace();
        }
    }

    public Bitmap getVideoFrame(Bitmap bitmap) {
        LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
        if (layerHostMediaLayout != null) {
            return layerHostMediaLayout.getVideoFrame(bitmap);
        }
        VideoContext videoContext = this.videoContext;
        if (videoContext != null && videoContext.isCurrentView(this)) {
            return this.videoContext.getVideoFrame(bitmap);
        }
        return null;
    }

    public SimpleMediaView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public static void INVOKESPECIAL_com_ss_android_videoshop_mediaview_SimpleMediaView_com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(RelativeLayout relativeLayout, ViewGroup.LayoutParams layoutParams) {
        if (Looper.getMainLooper() != Looper.myLooper() && (relativeLayout instanceof ViewGroup)) {
            synchronized (C818160VwR.g) {
                super.setLayoutParams(layoutParams);
            }
            return;
        }
        super.setLayoutParams(layoutParams);
    }

    private void initAttr(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f04093b});
            this.dimens = typedArrayObtainStyledAttributes.getDimension(0, 0.0f);
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    public void getVideoFrame(C1HTI c1hti, Bitmap bitmap) {
        LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
        if (layerHostMediaLayout != null) {
            layerHostMediaLayout.getVideoFrame(c1hti, bitmap);
            return;
        }
        VideoContext videoContext = this.videoContext;
        if (videoContext != null && videoContext.isCurrentView(this)) {
            this.videoContext.getVideoFrame(c1hti, bitmap);
        } else {
            c1hti.LIZ(null);
        }
    }

    @Override // android.view.View
    public void onVisibilityChanged(View view, int i) {
        super.onVisibilityChanged(view, i);
        if (view == this) {
            this.scrollVisible = isVisible(this);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onVisibilityChanged:");
            sb.append(this.scrollVisible);
            StringBuilderCache.release(sb);
        }
    }

    public void setResolution(Resolution resolution, boolean z) {
        LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
        if (layerHostMediaLayout != null) {
            layerHostMediaLayout.setResolution(resolution, z);
            return;
        }
        VideoContext videoContext = this.videoContext;
        if (videoContext == null || !videoContext.isCurrentView(this)) {
            return;
        }
        this.videoContext.setResolution(resolution, z);
    }

    public void setTextureLayout(int i, C1HTO c1hto) {
        this.playSettings.setTextureLayout(i);
        LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
        if (layerHostMediaLayout != null) {
            layerHostMediaLayout.setTextureLayout(i, c1hto);
            return;
        }
        VideoContext videoContext = this.videoContext;
        if (videoContext == null || !videoContext.isCurrentView(this)) {
            return;
        }
        this.videoContext.setTextureLayout(i, c1hto);
    }

    public static boolean com_ss_android_videoshop_mediaview_SimpleMediaView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(SimpleMediaView simpleMediaView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(simpleMediaView.com_ss_android_videoshop_mediaview_SimpleMediaView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, simpleMediaView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.videoshop.mediaview.SimpleMediaView", "com_ss_android_videoshop_mediaview_SimpleMediaView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    private boolean isViewTransitioning(ViewGroup viewGroup, View view) {
        Object objInvokeMethod = ReflectUtils.invokeMethod(ViewGroup.class, "isViewTransitioning", new Class[]{View.class}, new Object[]{view}, viewGroup);
        if (!(objInvokeMethod instanceof Boolean)) {
            return false;
        }
        return ((Boolean) objInvokeMethod).booleanValue();
    }

    public void setResolution(int i, boolean z) {
        Resolution resolutionLIZ = C0IPA.LIZ(C0IPA.LIZIZ(i));
        LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
        if (layerHostMediaLayout != null) {
            layerHostMediaLayout.setResolution(resolutionLIZ, z);
            return;
        }
        VideoContext videoContext = this.videoContext;
        if (videoContext == null || !videoContext.isCurrentView(this)) {
            return;
        }
        this.videoContext.setResolution(resolutionLIZ, z);
    }

    public void setPlayEntity(PlayEntity playEntity, boolean z) {
        String videoId;
        LayerHostMediaLayout layerHostMediaLayout;
        this.playerEntity = playEntity;
        if (playEntity != null) {
            this.playSettings = playEntity.getPlaySettings();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setPlayEntity this.hash:");
        sb.append(hashCode());
        sb.append(" vid:");
        if (playEntity != null) {
            videoId = playEntity.getVideoId();
        } else {
            videoId = "null";
        }
        sb.append(videoId);
        StringBuilderCache.release(sb);
        if (z) {
            LayerHostMediaLayout layerHostMediaLayout2 = this.layerHostMediaLayout;
            if (layerHostMediaLayout2 != null) {
                layerHostMediaLayout2.setPlayEntity(playEntity);
                return;
            }
            VideoContext videoContext = this.videoContext;
            if (videoContext == null || !videoContext.isCurrentView(this) || (layerHostMediaLayout = this.videoContext.getLayerHostMediaLayout()) == null) {
                return;
            }
            layerHostMediaLayout.setPlayEntity(playEntity);
        }
    }

    public Bitmap getVideoFrame(int i, int i2) {
        LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
        if (layerHostMediaLayout != null) {
            return layerHostMediaLayout.getVideoFrame(i, i2);
        }
        VideoContext videoContext = this.videoContext;
        if (videoContext != null && videoContext.isCurrentView(this)) {
            return this.videoContext.getVideoFrame(i, i2);
        }
        return null;
    }

    public SimpleMediaView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.playSettings = PlaySettings.getDefaultSettings();
        this.attachListener = new C21576819Pn();
        this.useBlackCover = true;
        this.hideHostWhenRelease = true;
        this.canPlayBackground = false;
        this.cacheRect = new Rect();
        this.mUseSurfaceView = false;
        this.dimens = 0.0f;
        this.useActiveLayers = false;
        this.deactiveLayerWhenRelease = false;
        this.mVideoMethodOpt = false;
        this.scrollChangedListener = new ViewTreeObserver.OnScrollChangedListener() { // from class: X.1HSb
            @Override // android.view.ViewTreeObserver.OnScrollChangedListener
            public final void onScrollChanged() {
                SimpleMediaView simpleMediaView = this.a;
                boolean zIsVisible = simpleMediaView.isVisible(simpleMediaView);
                VideoContext videoContext = this.a.videoContext;
                if (videoContext != null && videoContext.isHalfScreen()) {
                    SimpleMediaView simpleMediaView2 = this.a;
                    if (simpleMediaView2.attachListener != null && videoContext.isCurrentView(simpleMediaView2) && videoContext.isCurrentSource(this.a.playerEntity)) {
                        SimpleMediaView simpleMediaView3 = this.a;
                        simpleMediaView3.attachListener.onScrollVisibilityChange(simpleMediaView3, zIsVisible);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onScrollVisibilityChange simpleMediaView hash:");
                        sb.append(this.a.hashCode());
                        sb.append(" nowVisible:");
                        sb.append(zIsVisible);
                        StringBuilderCache.release(sb);
                    }
                }
            }
        };
        initAttr(context, attributeSet);
        initView(context);
    }

    public void getVideoFrame(C1HTI c1hti, int i, int i2) {
        LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
        if (layerHostMediaLayout != null) {
            layerHostMediaLayout.getVideoFrame(c1hti, i, i2);
            return;
        }
        VideoContext videoContext = this.videoContext;
        if (videoContext != null && videoContext.isCurrentView(this)) {
            this.videoContext.getVideoFrame(c1hti, i, i2);
        } else {
            c1hti.LIZ(null);
        }
    }

    public Bitmap getVideoFrameMax(int i, int i2, boolean z) {
        LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
        if (layerHostMediaLayout != null) {
            return layerHostMediaLayout.getVideoFrameMax(i, i2, z);
        }
        VideoContext videoContext = this.videoContext;
        if (videoContext != null && videoContext.isCurrentView(this)) {
            return this.videoContext.getVideoFrameMax(i, i2, z);
        }
        return null;
    }

    public void getVideoFrameMax(C1HTI c1hti, int i, int i2, boolean z) {
        LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
        if (layerHostMediaLayout != null) {
            layerHostMediaLayout.getVideoFrameMax(c1hti, i, i2, z);
            return;
        }
        VideoContext videoContext = this.videoContext;
        if (videoContext != null && videoContext.isCurrentView(this)) {
            this.videoContext.getVideoFrameMax(c1hti, i, i2, z);
        } else {
            c1hti.LIZ(null);
        }
    }

    @Override // android.widget.RelativeLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        int width = getWidth();
        int height = getHeight();
        if (this.lastWidth != width || this.lastHeight != height) {
            this.lastWidth = width;
            this.lastHeight = height;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("smv_size_layout:");
            sb.append(width);
            sb.append("*");
            sb.append(height);
            StringBuilderCache.release(sb);
        }
    }
}
