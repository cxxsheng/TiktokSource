package com.tt.miniapp.component.nativeview.video;

import X.C0XNL;
import X.C1CCE;
import X.InterfaceC2230541CBt;
import X.InterfaceC2230551CBu;
import android.graphics.SurfaceTexture;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.SurfaceHolder;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bdp.app.miniapp.ttwebview.IBdpTTWebComponentPluginManager;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.WebViewManager;
import com.tt.miniapp.component.nativeview.api.ComponentPositionEntity;
import com.tt.miniapp.component.nativeview.api.ComponentSignatureEntity;
import com.tt.miniapp.component.nativeview.api.VideoModelWrap;
import com.tt.miniapp.component.nativeview.bgplay.video.EmbedVideoBgPlayWindow;
import com.tt.miniapp.component.nativeview.bgplay.video.VideoBgPlayWindow;
import com.tt.miniapp.component.nativeview.video.VideoEvents;
import com.tt.miniapp.component.nativeview.video.controller.EmbedController;
import com.tt.miniapp.report.pagetimeline.PageTimeline;
import com.tt.miniapp.report.pagetimeline.compoment.events.TEVideoCreatePluginSurfaceResult;
import com.tt.miniapp.report.pagetimeline.compoment.events.TEVideoCreatePluginSurfaceStart;
import com.tt.miniapp.report.pagetimeline.compoment.events.TEVideoOnSurfaceTextured;
import com.tt.miniapp.report.pagetimeline.compoment.events.TEVideoUsePreCreatePluginSurface;
import com.tt.miniapp.video.console.VideoConsole;
import com.tt.miniapp.video.core.PluginVideoController;
import com.tt.miniapp.video.core.VideoGestureSupportViewGroup;
import com.tt.miniapp.video.event.VideoModelWrapExtKt;
import com.tt.miniapp.video.precreate.TTVideoPreCreateSurface;
import com.tt.miniapp.video.report.VideoReporter;
import com.tt.miniapp.video.utils.VideoLogger;
import com.tt.miniapp.view.webcore.AbsoluteLayout;
import com.tt.miniapp.view.webcore.BaseWebView;
import com.tt.miniapp.view.webcore.ComponentConfig;
import com.vivo.push.BuildConfig;
import com.xiaomi.mipush.sdk.MiPushMessage;
import defpackage.v2;
import java.util.LinkedList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS312S0000000_15;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class EmbedVideoView extends NativeVideoView {
    public final String TAG;
    public TEVideoCreatePluginSurfaceResult createPluginSurfaceResult;
    public TEVideoCreatePluginSurfaceStart createPluginSurfaceStart;
    public int hashCodePreCreateSurfaceTexture;
    public boolean interceptResetVideoEngineSurface;
    public boolean isSurfaceLogicPerformed;
    public boolean isTryUsePreCreatedSurfacePerformed;
    public AbsoluteLayout mViewParent;
    public String pluginId;
    public IBdpTTWebComponentPluginManager pluginManager;
    public VideoModelWrap recentVideoModelWrap;
    public int surfaceHeight;
    public volatile SurfaceTexture surfaceTexture;
    public int surfaceWidth;
    public final Lazy taskAfterTextureDestroy$delegate;
    public String videoControlId;
    public int videoHeight;
    public String videoPlayerId;
    public int videoSampleHeight;
    public int videoSampleWidth;
    public int videoWidth;

    public boolean com_tt_miniapp_component_nativeview_video_EmbedVideoView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.tt.miniapp.component.nativeview.video.NativeVideoView, com.tt.miniapp.component.nativeview.video.VideoView, com.tt.miniapp.video.patchad.PatchAdVideoView, com.tt.miniapp.video.TTVideoView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_tt_miniapp_component_nativeview_video_EmbedVideoView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public final SurfaceTexture getSurfaceTexture() {
        return this.surfaceTexture;
    }

    @Override // com.tt.miniapp.component.nativeview.video.VideoView
    public String getTAG() {
        return this.TAG;
    }

    @Override // com.tt.miniapp.component.nativeview.video.NativeVideoView
    public int getVideoHeight() {
        return this.surfaceHeight;
    }

    @Override // com.tt.miniapp.component.nativeview.video.NativeVideoView
    public int getVideoWidth() {
        return this.surfaceWidth;
    }

    @Override // com.tt.miniapp.component.nativeview.video.NativeVideoView, com.tt.miniapp.video.TTVideoView
    public PluginVideoController createVideoController() {
        return new EmbedController(this, getMVideoComponent(), this.mViewParent);
    }

    public final LinkedList<Runnable> getTaskAfterTextureDestroy() {
        return (LinkedList) this.taskAfterTextureDestroy$delegate.getValue();
    }

    @Override // com.tt.miniapp.component.nativeview.video.NativeVideoView
    public String getVideoId() {
        String str = this.videoPlayerId;
        if (str == null) {
            Intrinsics.throwUninitializedPropertyAccessException("videoPlayerId");
            return null;
        }
        return str;
    }

    @Override // com.tt.miniapp.component.nativeview.video.NativeVideoView
    public VideoBgPlayWindow initVideoBgPlayWindow() {
        return new EmbedVideoBgPlayWindow(getAppContext(), this);
    }

    @Override // com.tt.miniapp.component.nativeview.video.NativeVideoView
    public boolean isLandScape() {
        if (this.surfaceWidth > this.surfaceHeight) {
            return true;
        }
        return false;
    }

    @Override // com.tt.miniapp.component.nativeview.video.NativeVideoView, com.tt.miniapp.component.nativeview.video.VideoView
    public void onViewResume() {
        super.onViewResume();
        VideoLogger.i(getTAG(), "[Lifecycle] onViewResume");
        if (this.surfaceTexture != null) {
            getVideoController().textureViewCreated(this.surfaceTexture);
        }
    }

    @Override // com.tt.miniapp.component.nativeview.video.VideoView
    public void removeView() {
        BaseWebView webView;
        IBdpTTWebComponentPluginManager pluginManager;
        VideoLogger.i(getTAG(), "[Lifecycle] onViewRemove");
        WebViewManager.IRender webViewRuntime = getMVideoComponent().getWebViewRuntime();
        if (webViewRuntime != null && (webView = webViewRuntime.getWebView()) != null && (pluginManager = webView.getPluginManager()) != null) {
            if (TTVideoPreCreateSurface.INSTANCE.isEnableOptPreCreatePluginDestroy()) {
                String str = this.videoPlayerId;
                if (str == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("videoPlayerId");
                    str = null;
                }
                pluginManager.LIZLLL(str);
            }
            String str2 = this.pluginId;
            if (str2.length() == 0 && (str2 = this.videoPlayerId) == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoPlayerId");
                str2 = null;
            }
            pluginManager.unbindSurfaceView(str2);
            String str3 = this.videoControlId;
            if (str3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoControlId");
                str3 = null;
            }
            VideoGestureSupportViewGroup pluginMainContainer = this.mVideoController.getPluginMainContainer();
            Intrinsics.checkNotNullExpressionValue(pluginMainContainer, "mVideoController.pluginMainContainer");
            pluginManager.unbindComponent(str3, pluginMainContainer);
        }
        this.surfaceTexture = null;
        this.recentVideoModelWrap = null;
        super.removeView();
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0119  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void applyFitType() {
        /*
            Method dump skipped, instructions count: 305
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.component.nativeview.video.EmbedVideoView.applyFitType():void");
    }

    public final void postAfterTextureDestory(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        getTaskAfterTextureDestroy().offer(runnable);
    }

    private final void doBindComponent(String str) {
        IBdpTTWebComponentPluginManager iBdpTTWebComponentPluginManager = this.pluginManager;
        if (iBdpTTWebComponentPluginManager != null) {
            VideoGestureSupportViewGroup pluginMainContainer = this.mVideoController.getPluginMainContainer();
            Intrinsics.checkNotNullExpressionValue(pluginMainContainer, "mVideoController.pluginMainContainer");
            iBdpTTWebComponentPluginManager.LJ(str, pluginMainContainer, null);
        }
    }

    @Override // com.tt.miniapp.component.nativeview.video.NativeVideoView
    public void addView(VideoModelWrap entity) {
        Intrinsics.checkNotNullParameter(entity, "entity");
        VideoLogger.i(getTAG(), "[Lifecycle] onAddView");
        String str = entity.videoId;
        Intrinsics.checkNotNullExpressionValue(str, "entity.videoId");
        this.videoPlayerId = str;
        String str2 = entity.videoControlId;
        Intrinsics.checkNotNullExpressionValue(str2, "entity.videoControlId");
        this.videoControlId = str2;
        bindSurfaceLogic(entity);
        updateView(entity);
        this.recentVideoModelWrap = entity;
    }

    @Override // com.tt.miniapp.component.nativeview.video.NativeVideoView
    public void updateViewPreference(VideoModelWrap entity) {
        int i;
        Intrinsics.checkNotNullParameter(entity, "entity");
        this.recentVideoModelWrap = entity;
        VideoConsole videoConsole = getVideoController().mVideoConsole;
        ComponentPositionEntity componentPositionEntity = entity.position;
        int i2 = 0;
        if (componentPositionEntity != null) {
            i = componentPositionEntity.width;
        } else {
            i = 0;
        }
        videoConsole.setWidth(i);
        VideoConsole videoConsole2 = getVideoController().mVideoConsole;
        ComponentPositionEntity componentPositionEntity2 = entity.position;
        if (componentPositionEntity2 != null) {
            i2 = componentPositionEntity2.height;
        }
        videoConsole2.setHeight(i2);
        getVideoController().mVideoConsole.setHidden(entity.hidden);
        getVideoController().mVideoConsole.setComponentId(entity.videoComponentId);
        getVideoController().mVideoConsole.setDesensitizedSource(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(VideoModelWrapExtKt.getDesensitizedSource(entity)));
        applyFitType();
        PluginVideoController pluginVideoController = this.mVideoController;
        if (pluginVideoController instanceof EmbedController) {
            EmbedController embedController = (EmbedController) pluginVideoController;
            if (embedController.isVideoPaused()) {
                embedController.setNeedInvalidateVideoAndPoster(true);
                embedController.tryInvalidateVideoAndPoster();
            }
        }
        if (entity.hidden) {
            pauseVideo(VideoEvents.OnVideoLogicEvent.Action.PAUSE_BY_VISIBILITY_HIDE);
        } else {
            updateShowState(entity);
            playVideo(entity);
        }
    }

    public final void changeViewParent(AbsoluteLayout viewParent) {
        BaseWebView webView;
        IBdpTTWebComponentPluginManager pluginManager;
        Intrinsics.checkNotNullParameter(viewParent, "viewParent");
        VideoLogger.i(getTAG(), "changeViewParent");
        this.mViewParent = viewParent;
        PluginVideoController pluginVideoController = this.mVideoController;
        if (pluginVideoController instanceof EmbedController) {
            ((EmbedController) pluginVideoController).changeViewParent(viewParent);
        }
        this.mVideoController.textureViewPreDestroyed();
        WebViewManager.IRender webViewRuntime = getMVideoComponent().getWebViewRuntime();
        if (webViewRuntime != null && (webView = webViewRuntime.getWebView()) != null && (pluginManager = webView.getPluginManager()) != null) {
            if (TTVideoPreCreateSurface.INSTANCE.isEnableOptPreCreatePluginDestroy()) {
                String str = this.videoPlayerId;
                if (str == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("videoPlayerId");
                    str = null;
                }
                pluginManager.LIZLLL(str);
            }
            String str2 = this.pluginId;
            if (str2.length() == 0 && (str2 = this.videoPlayerId) == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoPlayerId");
                str2 = null;
            }
            pluginManager.unbindSurfaceView(str2);
            String str3 = this.videoControlId;
            if (str3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("videoControlId");
                str3 = null;
            }
            VideoGestureSupportViewGroup pluginMainContainer = this.mVideoController.getPluginMainContainer();
            Intrinsics.checkNotNullExpressionValue(pluginMainContainer, "mVideoController.pluginMainContainer");
            pluginManager.unbindComponent(str3, pluginMainContainer);
        }
        this.pluginManager = null;
        this.surfaceTexture = null;
    }

    @Override // com.tt.miniapp.component.nativeview.video.NativeVideoView, com.tt.miniapp.component.nativeview.video.VideoView
    public void updateView(VideoModelWrap entity) {
        Intrinsics.checkNotNullParameter(entity, "entity");
        VideoLogger.i(getTAG(), "[Lifecycle] onUpdateView");
        String str = entity.videoId;
        Intrinsics.checkNotNullExpressionValue(str, "entity.videoId");
        this.videoPlayerId = str;
        String str2 = entity.videoControlId;
        Intrinsics.checkNotNullExpressionValue(str2, "entity.videoControlId");
        this.videoControlId = str2;
        bindSurfaceLogic(entity);
        startUpdateVideoModel(entity);
        ComponentSignatureEntity componentSignatureEntity = entity.signature;
        if (entity.hasSignature && componentSignatureEntity != null) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("enable", componentSignatureEntity.enable);
            bundle.putString(MiPushMessage.KEY_CONTENT, componentSignatureEntity.content);
            bundle.putString("color", componentSignatureEntity.color);
            bundle.putInt("position", componentSignatureEntity.position);
            getVideoController().notifyPatchAdEvent(502, bundle);
        }
        if (entity.enableDarkWaterMark) {
            getVideoController().notifyPatchAdEvent(503, new Bundle());
        } else {
            getVideoController().notifyPatchAdEvent(BuildConfig.VERSION_CODE, new Bundle());
        }
        updateViewPreference(entity);
    }

    private final void bindSurfaceLogic(VideoModelWrap videoModelWrap) {
        IBdpTTWebComponentPluginManager pluginManager;
        int iHashCode;
        String strLJIIIIZZ;
        BaseWebView webView;
        String tag = getTAG();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[BindSurface] prepare, prerender: ");
        sb.append(videoModelWrap.prerender);
        sb.append(", prerender mode: ");
        sb.append(videoModelWrap.preRenderMode);
        sb.append(", pre create surface: ");
        TTVideoPreCreateSurface tTVideoPreCreateSurface = TTVideoPreCreateSurface.INSTANCE;
        sb.append(tTVideoPreCreateSurface.isEnable());
        sb.append(", performed: ");
        sb.append(this.isSurfaceLogicPerformed);
        VideoLogger.i(tag, StringBuilderCache.release(sb));
        if (!tryUsePreCreatedSurface(videoModelWrap) && !videoModelWrap.prerender && !this.isSurfaceLogicPerformed) {
            this.isSurfaceLogicPerformed = true;
            WebViewManager.IRender webViewRuntime = getMVideoComponent().getWebViewRuntime();
            if (webViewRuntime != null && (webView = webViewRuntime.getWebView()) != null) {
                pluginManager = webView.getPluginManager();
            } else {
                pluginManager = null;
            }
            this.pluginManager = pluginManager;
            VideoReporter.Companion companion = VideoReporter.Companion;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("pluginManager hash: ");
            IBdpTTWebComponentPluginManager iBdpTTWebComponentPluginManager = this.pluginManager;
            if (iBdpTTWebComponentPluginManager != null) {
                iHashCode = iBdpTTWebComponentPluginManager.hashCode();
            } else {
                iHashCode = 0;
            }
            sb2.append(iHashCode);
            companion.reportSurfaceStep("requestSurface", StringBuilderCache.release(sb2), "", getAppContext());
            if (tTVideoPreCreateSurface.isEnableOptBind()) {
                IBdpTTWebComponentPluginManager iBdpTTWebComponentPluginManager2 = this.pluginManager;
                if (iBdpTTWebComponentPluginManager2 != null) {
                    String str = videoModelWrap.videoId;
                    Intrinsics.checkNotNullExpressionValue(str, "entity.videoId");
                    iBdpTTWebComponentPluginManager2.LIZ(str, new AnonymousClass1(videoModelWrap));
                }
                String str2 = videoModelWrap.videoControlId;
                Intrinsics.checkNotNullExpressionValue(str2, "entity.videoControlId");
                doBindComponent(str2);
                return;
            }
            IBdpTTWebComponentPluginManager iBdpTTWebComponentPluginManager3 = this.pluginManager;
            if (iBdpTTWebComponentPluginManager3 == null || (strLJIIIIZZ = iBdpTTWebComponentPluginManager3.LJIIIIZZ(videoModelWrap.videoId, videoModelWrap)) == null) {
                strLJIIIIZZ = "";
            }
            if (strLJIIIIZZ.length() > 0 && Intrinsics.areEqual(this.pluginId, strLJIIIIZZ)) {
                this.interceptResetVideoEngineSurface = true;
            }
            if (strLJIIIIZZ.length() > 0) {
                this.mVideoController.setUsePreCreateSurface(true);
                this.mVideoController.getVideoReporter().getNaVideoInfo().usePreCreateSurface = true;
            }
            this.pluginId = strLJIIIIZZ;
            if (strLJIIIIZZ.length() == 0) {
                strLJIIIIZZ = videoModelWrap.videoId;
            }
            Intrinsics.checkNotNullExpressionValue(strLJIIIIZZ, "pluginId.ifEmpty { entity.videoId }");
            doBindSurface(strLJIIIIZZ, videoModelWrap);
            String str3 = videoModelWrap.videoControlId;
            Intrinsics.checkNotNullExpressionValue(str3, "entity.videoControlId");
            doBindComponent(str3);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v39, types: [com.tt.miniapp.component.nativeview.video.EmbedVideoView$tryUsePreCreatedSurface$1] */
    private final boolean tryUsePreCreatedSurface(final VideoModelWrap videoModelWrap) {
        String curRouteId;
        IBdpTTWebComponentPluginManager pluginManager;
        String strLJI;
        String curRouteId2;
        String str;
        int iHashCode;
        BaseWebView webView;
        if (!videoModelWrap.prerender || !TTVideoPreCreateSurface.INSTANCE.isEnable()) {
            return false;
        }
        String tag = getTAG();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[PreCreateSurface] bind start, performed: ");
        sb.append(this.isTryUsePreCreatedSurfacePerformed);
        VideoLogger.i(tag, StringBuilderCache.release(sb));
        if (this.isTryUsePreCreatedSurfacePerformed) {
            return true;
        }
        this.isTryUsePreCreatedSurfacePerformed = true;
        String str2 = videoModelWrap.routeId;
        if (str2 != null && str2.length() != 0) {
            curRouteId = videoModelWrap.routeId;
        } else {
            curRouteId = ((PageTimeline) getAppContext().getService(PageTimeline.class)).getCurRouteId();
        }
        Intrinsics.checkNotNullExpressionValue(curRouteId, "if (entity.routeId.isNul…} else { entity.routeId }");
        this.createPluginSurfaceStart = new TEVideoCreatePluginSurfaceStart(curRouteId, videoModelWrap);
        PageTimeline pageTimeline = (PageTimeline) getAppContext().getService(PageTimeline.class);
        TEVideoCreatePluginSurfaceStart tEVideoCreatePluginSurfaceStart = this.createPluginSurfaceStart;
        Intrinsics.checkNotNull(tEVideoCreatePluginSurfaceStart);
        pageTimeline.collectCompInfo(tEVideoCreatePluginSurfaceStart, false);
        WebViewManager.IRender webViewRuntime = getMVideoComponent().getWebViewRuntime();
        if (webViewRuntime != null && (webView = webViewRuntime.getWebView()) != null) {
            pluginManager = webView.getPluginManager();
        } else {
            pluginManager = 0;
        }
        this.pluginManager = pluginManager;
        if (pluginManager == 0 || (strLJI = pluginManager.LJI(new InterfaceC2230541CBt() { // from class: com.tt.miniapp.component.nativeview.video.EmbedVideoView.tryUsePreCreatedSurface.1
            @Override // X.C1CCK
            public void onBindSurface(SurfaceTexture surface, SurfaceHolder surfaceHoder) {
                Intrinsics.checkNotNullParameter(surface, "surface");
                Intrinsics.checkNotNullParameter(surfaceHoder, "surfaceHoder");
            }

            @Override // X.C1CCK
            public boolean onTouchEvent(MotionEvent event) {
                Intrinsics.checkNotNullParameter(event, "event");
                return false;
            }

            @Override // X.C1CCK
            public void onSurfaceDestroyed() {
                String tag2 = EmbedVideoView.this.getTAG();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[PreCreateSurface] onSurfaceDestroyed, intercept: ");
                sb2.append(EmbedVideoView.this.interceptResetVideoEngineSurface);
                VideoLogger.i(tag2, StringBuilderCache.release(sb2));
                EmbedVideoView embedVideoView = EmbedVideoView.this;
                if (!embedVideoView.interceptResetVideoEngineSurface) {
                    embedVideoView.mVideoController.textureViewPreDestroyed();
                }
            }

            @Override // X.InterfaceC2230541CBt
            public void onBindSurface(SurfaceTexture surface, SurfaceHolder surfaceHoder, C1CCE c1cce) {
                String curRouteId3;
                Intrinsics.checkNotNullParameter(surface, "surface");
                Intrinsics.checkNotNullParameter(surfaceHoder, "surfaceHoder");
                VideoLogger.i(EmbedVideoView.this.getTAG(), "[PreCreateSurface] onBindSurface");
                EmbedVideoView.this.hashCodePreCreateSurfaceTexture = surface.hashCode();
                EmbedVideoView.this.mVideoController.textureViewPreCreated(surface);
                PageTimeline pageTimeline2 = (PageTimeline) EmbedVideoView.this.getAppContext().getService(PageTimeline.class);
                String str3 = videoModelWrap.routeId;
                if (str3 != null && str3.length() != 0) {
                    curRouteId3 = videoModelWrap.routeId;
                } else {
                    curRouteId3 = ((PageTimeline) EmbedVideoView.this.getAppContext().getService(PageTimeline.class)).getCurRouteId();
                }
                Intrinsics.checkNotNullExpressionValue(curRouteId3, "if (entity.routeId.isNul…} else { entity.routeId }");
                pageTimeline2.collectCompInfo(new TEVideoOnSurfaceTextured(curRouteId3, videoModelWrap, c1cce, EmbedVideoView.this.interceptResetVideoEngineSurface), false);
            }

            @Override // X.C1CCK
            public void onSurfaceSizeChanged(int i, int i2, int i3, int i4) {
                String tag2 = EmbedVideoView.this.getTAG();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[PreCreateSurface] onSurfaceSizeChanged, x: ");
                sb2.append(i);
                sb2.append(", y: ");
                sb2.append(i2);
                sb2.append(", width: ");
                sb2.append(i3);
                sb2.append(", height: ");
                sb2.append(i4);
                VideoLogger.i(tag2, StringBuilderCache.release(sb2));
            }
        })) == null) {
            strLJI = "";
        }
        this.pluginId = strLJI;
        String str3 = videoModelWrap.routeId;
        if (str3 != null && str3.length() != 0) {
            curRouteId2 = videoModelWrap.routeId;
        } else {
            curRouteId2 = ((PageTimeline) getAppContext().getService(PageTimeline.class)).getCurRouteId();
        }
        Intrinsics.checkNotNullExpressionValue(curRouteId2, "if (entity.routeId.isNul…} else { entity.routeId }");
        String str4 = this.pluginId;
        if (str4.length() > 0) {
            str = "success";
        } else {
            str = "fail";
        }
        this.createPluginSurfaceResult = new TEVideoCreatePluginSurfaceResult(curRouteId2, videoModelWrap, str4, str);
        PageTimeline pageTimeline2 = (PageTimeline) getAppContext().getService(PageTimeline.class);
        TEVideoCreatePluginSurfaceResult tEVideoCreatePluginSurfaceResult = this.createPluginSurfaceResult;
        Intrinsics.checkNotNull(tEVideoCreatePluginSurfaceResult);
        pageTimeline2.collectCompInfo(tEVideoCreatePluginSurfaceResult, false);
        String tag2 = getTAG();
        Object[] objArr = new Object[1];
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("[PreCreateSurface] id: ");
        sb2.append(this.pluginId);
        sb2.append(", pluginManager hash: ");
        IBdpTTWebComponentPluginManager iBdpTTWebComponentPluginManager = this.pluginManager;
        if (iBdpTTWebComponentPluginManager != null) {
            iHashCode = iBdpTTWebComponentPluginManager.hashCode();
        } else {
            iHashCode = 0;
        }
        sb2.append(iHashCode);
        objArr[0] = StringBuilderCache.release(sb2);
        VideoLogger.i(tag2, objArr);
        return true;
    }

    /* renamed from: com.tt.miniapp.component.nativeview.video.EmbedVideoView$bindSurfaceLogic$1, reason: invalid class name */
    public static final class AnonymousClass1 implements InterfaceC2230551CBu {
        public final /* synthetic */ VideoModelWrap $entity;

        public AnonymousClass1(VideoModelWrap videoModelWrap) {
            this.$entity = videoModelWrap;
        }

        @Override // X.InterfaceC2230551CBu
        public void onPluginReady(String pluginId, C1CCE pluginInfo, String embedId, String embedType) {
            String curRouteId;
            String str;
            Intrinsics.checkNotNullParameter(pluginId, "pluginId");
            Intrinsics.checkNotNullParameter(pluginInfo, "pluginInfo");
            Intrinsics.checkNotNullParameter(embedId, "embedId");
            Intrinsics.checkNotNullParameter(embedType, "embedType");
            String tag = EmbedVideoView.this.getTAG();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[BindSurface] onPluginReady, pluginId: ");
            sb.append(pluginId);
            sb.append(", embedId: ");
            sb.append(embedId);
            sb.append(", embedType: ");
            sb.append(embedType);
            VideoLogger.i(tag, StringBuilderCache.release(sb));
            if (!Intrinsics.areEqual(pluginId, embedId)) {
                if (Intrinsics.areEqual(EmbedVideoView.this.pluginId, pluginId)) {
                    EmbedVideoView.this.interceptResetVideoEngineSurface = true;
                }
                EmbedVideoView.this.mVideoController.setUsePreCreateSurface(true);
                EmbedVideoView.this.mVideoController.getVideoReporter().getNaVideoInfo().usePreCreateSurface = true;
                PageTimeline pageTimeline = (PageTimeline) EmbedVideoView.this.getAppContext().getService(PageTimeline.class);
                String str2 = this.$entity.routeId;
                if (str2 != null && str2.length() != 0) {
                    curRouteId = this.$entity.routeId;
                } else {
                    curRouteId = ((PageTimeline) EmbedVideoView.this.getAppContext().getService(PageTimeline.class)).getCurRouteId();
                }
                Intrinsics.checkNotNullExpressionValue(curRouteId, "if (entity.routeId.isNul…} else { entity.routeId }");
                VideoModelWrap videoModelWrap = this.$entity;
                if (pluginInfo.LIZIZ) {
                    str = "success";
                } else {
                    str = "fail";
                }
                pageTimeline.collectCompInfo(new TEVideoUsePreCreatePluginSurface(curRouteId, videoModelWrap, embedId, pluginInfo, str), false);
            }
            EmbedVideoView embedVideoView = EmbedVideoView.this;
            embedVideoView.pluginId = pluginId;
            embedVideoView.doBindSurface(pluginId, this.$entity);
        }
    }

    public final synchronized boolean checkAndUpdateSize(int i, int i2) {
        if (i == this.surfaceWidth && i2 == this.surfaceHeight) {
            return false;
        }
        this.surfaceWidth = i;
        this.surfaceHeight = i2;
        return true;
    }

    public static boolean com_tt_miniapp_component_nativeview_video_EmbedVideoView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(EmbedVideoView embedVideoView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(embedVideoView.com_tt_miniapp_component_nativeview_video_EmbedVideoView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, embedVideoView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.vi.EmbedVideoView", "com_tt_miniapp_component_nativeview_video_EmbedVideoView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [com.tt.miniapp.component.nativeview.video.EmbedVideoView$doBindSurface$1] */
    public final void doBindSurface(String str, final VideoModelWrap videoModelWrap) {
        int iHashCode;
        String tag = getTAG();
        Object[] objArr = new Object[1];
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[BindSurface] bind start, id: ");
        sb.append(str);
        sb.append(", pluginManager hash: ");
        IBdpTTWebComponentPluginManager iBdpTTWebComponentPluginManager = this.pluginManager;
        if (iBdpTTWebComponentPluginManager != null) {
            iHashCode = iBdpTTWebComponentPluginManager.hashCode();
        } else {
            iHashCode = 0;
        }
        sb.append(iHashCode);
        objArr[0] = StringBuilderCache.release(sb);
        VideoLogger.i(tag, objArr);
        IBdpTTWebComponentPluginManager iBdpTTWebComponentPluginManager2 = this.pluginManager;
        if (iBdpTTWebComponentPluginManager2 != 0) {
            iBdpTTWebComponentPluginManager2.LIZIZ(str, new InterfaceC2230541CBt() { // from class: com.tt.miniapp.component.nativeview.video.EmbedVideoView.doBindSurface.1
                @Override // X.C1CCK
                public void onBindSurface(SurfaceTexture surface, SurfaceHolder surfaceHoder) {
                    Intrinsics.checkNotNullParameter(surface, "surface");
                    Intrinsics.checkNotNullParameter(surfaceHoder, "surfaceHoder");
                }

                @Override // X.C1CCK
                public boolean onTouchEvent(MotionEvent event) {
                    Intrinsics.checkNotNullParameter(event, "event");
                    return false;
                }

                @Override // X.C1CCK
                public void onSurfaceDestroyed() {
                    VideoLogger.i(EmbedVideoView.this.getTAG(), "[BindSurface] onSurfaceDestroyed");
                    if (EmbedVideoView.this.surfaceTexture != null) {
                        EmbedVideoView embedVideoView = EmbedVideoView.this;
                        embedVideoView.mVideoController.textureViewDestroyed(embedVideoView.surfaceTexture);
                    }
                    EmbedVideoView.this.surfaceTexture = null;
                }

                @Override // X.InterfaceC2230541CBt
                public void onBindSurface(SurfaceTexture surface, SurfaceHolder surfaceHoder, C1CCE c1cce) {
                    String curRouteId;
                    Intrinsics.checkNotNullParameter(surface, "surface");
                    Intrinsics.checkNotNullParameter(surfaceHoder, "surfaceHoder");
                    VideoLogger.i(EmbedVideoView.this.getTAG(), "[BindSurface] onBindSurface");
                    if (!ComponentConfig.Companion.getRollbackVideoBindSurfaceFix() || EmbedVideoView.this.surfaceTexture == null) {
                        EmbedVideoView.this.mVideoController.textureViewCreated(surface);
                    }
                    EmbedVideoView.this.surfaceTexture = surface;
                    int i = EmbedVideoView.this.hashCodePreCreateSurfaceTexture;
                    if (i != 0 && i != surface.hashCode()) {
                        EmbedVideoView.this.interceptResetVideoEngineSurface = true;
                    }
                    EmbedVideoView.this.applyFitType();
                    PageTimeline pageTimeline = (PageTimeline) EmbedVideoView.this.getAppContext().getService(PageTimeline.class);
                    String str2 = videoModelWrap.routeId;
                    if (str2 != null && str2.length() != 0) {
                        curRouteId = videoModelWrap.routeId;
                    } else {
                        curRouteId = ((PageTimeline) EmbedVideoView.this.getAppContext().getService(PageTimeline.class)).getCurRouteId();
                    }
                    Intrinsics.checkNotNullExpressionValue(curRouteId, "if (entity.routeId.isNul…} else { entity.routeId }");
                    pageTimeline.collectCompInfo(new TEVideoOnSurfaceTextured(curRouteId, videoModelWrap, c1cce, EmbedVideoView.this.interceptResetVideoEngineSurface), false);
                }

                @Override // X.C1CCK
                public void onSurfaceSizeChanged(int i, int i2, int i3, int i4) {
                    String tag2 = EmbedVideoView.this.getTAG();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("[BindSurface] onSurfaceSizeChanged, x: ");
                    sb2.append(i);
                    sb2.append(", y: ");
                    sb2.append(i2);
                    sb2.append(", width: ");
                    sb2.append(i3);
                    sb2.append(", height: ");
                    sb2.append(i4);
                    BdpLogger.i(tag2, StringBuilderCache.release(sb2));
                    if (EmbedVideoView.this.checkAndUpdateSize(i3, i4) && EmbedVideoView.this.surfaceTexture != null) {
                        EmbedVideoView.this.applyFitType();
                        EmbedVideoView embedVideoView = EmbedVideoView.this;
                        embedVideoView.mVideoController.textureViewSizeChanged(embedVideoView.surfaceTexture, i3, i4);
                    }
                }
            });
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EmbedVideoView(AbsoluteLayout mViewParent, VideoComponent videoComponent, VideoModelWrap model) {
        super(mViewParent, videoComponent, model);
        Intrinsics.checkNotNullParameter(mViewParent, "mViewParent");
        Intrinsics.checkNotNullParameter(videoComponent, "videoComponent");
        Intrinsics.checkNotNullParameter(model, "model");
        this.mViewParent = mViewParent;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getVideoModel().tagPrefix);
        sb.append("EmbedVideoView");
        this.TAG = StringBuilderCache.release(sb);
        this.videoSampleWidth = 1;
        this.videoSampleHeight = 1;
        this.pluginId = "";
        this.taskAfterTextureDestroy$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS312S0000000_15.get$arr$(233));
    }

    @Override // com.tt.miniapp.component.nativeview.video.NativeVideoView
    public void onVideoSizeChanged(int i, int i2, int i3, int i4) {
        super.onVideoSizeChanged(i, i2, i3, i4);
        this.videoWidth = i;
        this.videoHeight = i2;
        this.videoSampleWidth = i3;
        this.videoSampleHeight = i4;
        applyFitType();
    }
}
