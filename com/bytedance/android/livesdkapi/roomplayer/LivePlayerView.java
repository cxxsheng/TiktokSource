package com.bytedance.android.livesdkapi.roomplayer;

import X.C0XNL;
import X.C0ZP4;
import X.C0ZP5;
import X.C0ZP6;
import X.C0ZR7;
import X.C280750Asg;
import X.C903750ZQs;
import X.InterfaceC903770ZQu;
import X.InterfaceC903780ZQv;
import Y.AObjectS160S0100000_22;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Handler;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.SurfaceView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.model.PlayerModularizationConfig;
import com.bytedance.android.livesdkapi.model.PlayerOptimizeConfig;
import com.bytedance.android.livesdkapi.model.PlayerSurfaceRenderConfig;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.android.livesdkapi.view.SurfaceRenderView;
import com.bytedance.android.livesdkapi.view.TextureRenderView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class LivePlayerView extends AbsLivePlayerView {
    public final String TAG;
    public final int TYPE_NPRMAL;
    public final int TYPE_VS_FIRST_SHOW;
    public final int VIEW_TYPE_KEEP_TEXTURE;
    public final int VIEW_TYPE_SURFACE;
    public final int VIEW_TYPE_TEXTURE;
    public IRenderView _renderView;
    public final ArrayList<InterfaceC903770ZQu> attachSurfaceListenerList;
    public ILivePlayerClient client;
    public C903750ZQs config;
    public long detachFromWindowTime;
    public InterfaceC903780ZQv extraRenderView;
    public Observer<Boolean> firstFrameRenderObs;
    public final ArrayList<OperateInterceptor> interceptorList;
    public final Lazy livePlayerService$delegate;
    public IRenderView mainCameraRenderView;
    public Handler mainHandler;
    public long notVisibleTime;
    public final Lazy optimizeConfig$delegate;
    public LivePlayerShareController sharePlayerController;

    /* loaded from: classes34.dex */
    public interface OperateInterceptor {
        boolean interceptSetVisible();
    }

    public static void android_view_View_fork_by_sceneContext_setId(View view, int i) {
        view.setId(i);
        SceneContextHookUtil.setViewInvokePoint(view, "com.bytedance.android.livesdkapi.roomplayer.LivePlayerView.attachRenderView()");
    }

    public boolean com_bytedance_android_livesdkapi_roomplayer_LivePlayerView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.AbsLivePlayerView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_bytedance_android_livesdkapi_roomplayer_LivePlayerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.AbsLivePlayerView
    public ILivePlayerClient getClient() {
        return this.client;
    }

    public final C903750ZQs getConfig() {
        return this.config;
    }

    public final long getDetachFromWindowTime() {
        return this.detachFromWindowTime;
    }

    public final InterfaceC903780ZQv getExtraRenderView() {
        return this.extraRenderView;
    }

    public final IRenderView getMainCameraRenderView() {
        return this.mainCameraRenderView;
    }

    public final long getNotVisibleTime() {
        return this.notVisibleTime;
    }

    public final void directRunningDelayStopOrRelease() {
        this.sharePlayerController.LIZIZ();
    }

    public final Bitmap getPreSceneRenderBitmap() {
        return this.sharePlayerController.b;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.AbsLivePlayerView
    public boolean isCheckedRenderViewParent() {
        return this.sharePlayerController.f6990m;
    }

    public final boolean isEnableDelayStopOrRelease() {
        return this.sharePlayerController.l;
    }

    private final PlayerOptimizeConfig getOptimizeConfig() {
        return (PlayerOptimizeConfig) this.optimizeConfig$delegate.getValue();
    }

    public final ILivePlayerService getLivePlayerService() {
        return (ILivePlayerService) this.livePlayerService$delegate.getValue();
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.AbsLivePlayerView
    public IRenderView getRenderView() {
        IRenderView iRenderView = this._renderView;
        if (iRenderView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_renderView");
            return null;
        }
        return iRenderView;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.AbsLivePlayerView
    public int getScaleType() {
        return getRenderView().getScaleType();
    }

    private final InterfaceC903780ZQv createExtraRenderView() {
        ILivePlayerClient client = getClient();
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        return client.createExtraRenderView(context);
    }

    public final void cancelRunningDelayStopOrRelease() {
        PlayerDelayTimer playerDelayTimer;
        LivePlayerShareController livePlayerShareController = this.sharePlayerController;
        if (livePlayerShareController.f && (playerDelayTimer = livePlayerShareController.c) != null && playerDelayTimer.LIZJ == 2) {
            livePlayerShareController.LIZJ("cancelRunningDelayStopOrRelease");
            PlayerDelayTimer playerDelayTimer2 = livePlayerShareController.c;
            if (playerDelayTimer2 != null) {
                playerDelayTimer2.LIZ();
            }
        }
    }

    public final boolean isInDelayStopOrRelease() {
        PlayerDelayTimer playerDelayTimer;
        LivePlayerShareController livePlayerShareController = this.sharePlayerController;
        if (!livePlayerShareController.f || (playerDelayTimer = livePlayerShareController.c) == null || playerDelayTimer.LIZJ != 2) {
            return false;
        }
        return true;
    }

    private final void attachRenderView() {
        if (getRenderView().getSelfView().getId() == -1) {
            android_view_View_fork_by_sceneContext_setId(getRenderView().getSelfView(), R.id._1bj_res_0x7f0ab1ff);
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = this.config.LJIIIIZZ;
        addView(getRenderView().getSelfView(), layoutParams);
    }

    private final void registerFirstRender() {
        if (getOptimizeConfig().getPlayerBitmapLeakFix() && this.firstFrameRenderObs == null) {
            AObjectS160S0100000_22 aObjectS160S0100000_22 = new AObjectS160S0100000_22(this, 168);
            getClient().getEventHub().getSurfaceReadyFirstFrameRender().observeForever(aObjectS160S0100000_22);
            this.firstFrameRenderObs = aObjectS160S0100000_22;
        }
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.AbsLivePlayerView
    public void attachSurfaceView() {
        if (getRenderView() instanceof SurfaceView) {
            IPlayerLogger iPlayerLoggerLogger = getClient().logger();
            if (iPlayerLoggerLogger != null) {
                iPlayerLoggerLogger.logPlayerView("attachSurfaceView", null, true);
            }
            setTranslationX(0.0f);
            Iterator<InterfaceC903770ZQu> it = this.attachSurfaceListenerList.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                InterfaceC903770ZQu next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                next.LIZIZ();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        PlayerModularizationConfig playerModularizationConfig = (PlayerModularizationConfig) getLivePlayerService().getConfig(PlayerModularizationConfig.class);
        if (playerModularizationConfig != null && playerModularizationConfig.getEnableV1()) {
            getClient().bindRenderView(getRenderView());
        }
        registerFirstRender();
        ILivePlayerClient client = getClient();
        Object parent = getParent();
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
        client.updateContextPage((View) parent);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.detachFromWindowTime = SystemClock.elapsedRealtime();
        IPlayerLogger iPlayerLoggerLogger = getClient().logger();
        if (iPlayerLoggerLogger != null) {
            iPlayerLoggerLogger.logPlayerView("LivePlayerView onDetachedFromWindow", null, false);
        }
        getLivePlayerService().checkAudioMixedEvent(getClient(), 2);
        unregisterFirstRender();
    }

    public final void unregisterFirstRender() {
        if (getOptimizeConfig().getPlayerBitmapLeakFix() && this.firstFrameRenderObs != null) {
            MutableLiveData<Boolean> surfaceReadyFirstFrameRender = getClient().getEventHub().getSurfaceReadyFirstFrameRender();
            Observer<Boolean> observer = this.firstFrameRenderObs;
            Intrinsics.checkNotNull(observer);
            surfaceReadyFirstFrameRender.removeObserver(observer);
            this.firstFrameRenderObs = null;
        }
    }

    public final void checkAbnormalSurfaceViewCase() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        Rect surfaceViewPos = getSurfaceViewPos(getRenderView().getSelfView());
        int i = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().heightPixels;
        if (((PlayerSurfaceRenderConfig) getLivePlayerService().getConfig(PlayerSurfaceRenderConfig.class)).LJ()) {
            if (surfaceViewPos == null || surfaceViewPos.centerX() == 0) {
                return;
            }
        } else if (surfaceViewPos == null) {
            return;
        }
        if (surfaceViewPos.centerX() < i) {
            getRenderView().setVisibility(8);
            getRenderView().setVisibility(0);
            if (getClient().gameExtraRenderController().isEnable() || getClient().multiRenderController().isEnable()) {
                InterfaceC903780ZQv interfaceC903780ZQv = this.extraRenderView;
                if (interfaceC903780ZQv != null) {
                    interfaceC903780ZQv.setVisibility(8);
                }
                InterfaceC903780ZQv interfaceC903780ZQv2 = this.extraRenderView;
                if (interfaceC903780ZQv2 != null) {
                    interfaceC903780ZQv2.setVisibility(0);
                }
            }
        }
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.AbsLivePlayerView
    public void detachSurfaceViewNotCheck() {
        if (getRenderView() instanceof SurfaceView) {
            IPlayerLogger iPlayerLoggerLogger = getClient().logger();
            if (iPlayerLoggerLogger != null) {
                iPlayerLoggerLogger.logPlayerView("detachSurfaceViewNotCheck", null, true);
            }
            setTranslationX(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().heightPixels * 5.0f);
            Iterator<InterfaceC903770ZQu> it = this.attachSurfaceListenerList.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                InterfaceC903770ZQu next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                next.LIZ();
            }
        }
    }

    public final void disableDelayStopOrRelease() {
        LifecycleOwner lifecycleOwner;
        Lifecycle lifecycle;
        LivePlayerShareController livePlayerShareController = this.sharePlayerController;
        if (livePlayerShareController.f) {
            ILivePlayerClient client = livePlayerShareController.a.getClient();
            client.removeSharePlayerController((LivePlayerShareController$stopAndReleaseIntercept$2$1) livePlayerShareController.h.getValue());
            client.getEventHub().getSceneChange().removeObserver((AObjectS160S0100000_22) livePlayerShareController.i.getValue());
            client.getEventHub().getStartPullStream().removeObserver((androidx.lifecycle.Observer) livePlayerShareController.j.getValue());
            Object context = livePlayerShareController.a.getContext();
            if ((context instanceof LifecycleOwner) && (lifecycleOwner = (LifecycleOwner) context) != null && (lifecycle = lifecycleOwner.getLifecycle()) != null) {
                lifecycle.removeObserver(livePlayerShareController);
            }
            IPlayerLogger iPlayerLoggerLogger = client.logger();
            if (iPlayerLoggerLogger != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("disableDelayStopOrRelease : ");
                sb.append(livePlayerShareController.a.getConfig().LIZ);
                iPlayerLoggerLogger.logLifeCycle(StringBuilderCache.release(sb), null, true);
            }
            livePlayerShareController.l = false;
        }
    }

    public final void release() {
        PlayerModularizationConfig playerModularizationConfig = (PlayerModularizationConfig) getLivePlayerService().getConfig(PlayerModularizationConfig.class);
        if (playerModularizationConfig != null && playerModularizationConfig.getEnableV2()) {
            if (Intrinsics.areEqual(getClient().context().LIZJ, this.config.LIZ)) {
                getClient().release();
                return;
            }
            IPlayerLogger iPlayerLoggerLogger = getClient().logger();
            if (iPlayerLoggerLogger == null) {
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("scene[");
            sb.append(this.config.LIZ);
            sb.append("] != use_scene[");
            sb.append(getClient().context().LIZJ);
            sb.append("]! release failed!");
            iPlayerLoggerLogger.logLifeCycle(StringBuilderCache.release(sb), null, true);
            return;
        }
        getClient().release();
    }

    public final void resetRenderView() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        IRenderView iRenderView = this.mainCameraRenderView;
        if (iRenderView != null) {
            setRenderView(iRenderView);
        }
        if (getClient().context().LIZ() && getOptimizeConfig().getSetVideoSizeWithSharePlayer()) {
            Pair<Integer, Integer> videoSize = getClient().getVideoSize();
            if (videoSize.getFirst().intValue() != 0 && videoSize.getSecond().intValue() != 0) {
                getRenderView().setVideoSize(videoSize.getFirst().intValue(), videoSize.getSecond().intValue());
            }
        }
        attachRenderView();
    }

    public final void stop() {
        PlayerModularizationConfig playerModularizationConfig = (PlayerModularizationConfig) getLivePlayerService().getConfig(PlayerModularizationConfig.class);
        if (playerModularizationConfig != null && playerModularizationConfig.getEnableV2()) {
            if (Intrinsics.areEqual(getClient().context().LIZJ, this.config.LIZ)) {
                getClient().stop();
                return;
            }
            IPlayerLogger iPlayerLoggerLogger = getClient().logger();
            if (iPlayerLoggerLogger == null) {
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("scene[");
            sb.append(this.config.LIZ);
            sb.append("] != use_scene[");
            sb.append(getClient().context().LIZJ);
            sb.append("]! stop failed!");
            iPlayerLoggerLogger.logLifeCycle(StringBuilderCache.release(sb), null, true);
            return;
        }
        getClient().stop();
    }

    private final void trySetRenderViewVideoSize() {
        Pair<Integer, Integer> videoSizeOnCreateRenderView = getClient().getVideoSizeOnCreateRenderView();
        if (videoSizeOnCreateRenderView != null) {
            getRenderView().setVideoSize(videoSizeOnCreateRenderView.getFirst().intValue(), videoSizeOnCreateRenderView.getSecond().intValue());
            if (videoSizeOnCreateRenderView.getFirst().intValue() > videoSizeOnCreateRenderView.getSecond().intValue() && getOptimizeConfig().getOptimizeStartStreamSize()) {
                getRenderView().setScaleType(0);
                return;
            }
            return;
        }
        if (!getClient().context().LIZ() || !getOptimizeConfig().getSetVideoSizeWithSharePlayer()) {
            return;
        }
        Pair<Integer, Integer> videoSize = getClient().getVideoSize();
        if (videoSize.getFirst().intValue() == 0 || videoSize.getSecond().intValue() == 0) {
            return;
        }
        getRenderView().setVideoSize(videoSize.getFirst().intValue(), videoSize.getSecond().intValue());
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.AbsLivePlayerView
    public void detachSurfaceView() {
        Boolean boolValueOf;
        if (getRenderView() instanceof SurfaceView) {
            int i = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().heightPixels;
            float translationX = getTranslationX();
            IPlayerLogger iPlayerLoggerLogger = getClient().logger();
            if (iPlayerLoggerLogger != null) {
                iPlayerLoggerLogger.logPlayerView("detachSurfaceView", null, true);
            }
            setTranslationX(i * 5.0f);
            Iterator<InterfaceC903770ZQu> it = this.attachSurfaceListenerList.iterator();
            Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
            while (it.hasNext()) {
                InterfaceC903770ZQu next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                next.LIZ();
            }
            if (translationX == getTranslationX()) {
                return;
            }
            PlayerSurfaceRenderConfig playerSurfaceRenderConfig = (PlayerSurfaceRenderConfig) getLivePlayerService().getConfig(PlayerSurfaceRenderConfig.class);
            if (playerSurfaceRenderConfig != null) {
                boolValueOf = Boolean.valueOf(playerSurfaceRenderConfig.LIZLLL());
            } else {
                boolValueOf = null;
            }
            if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                this.mainHandler.postDelayed(new Runnable() { // from class: X.0ZQt
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
                        this.a.checkAbnormalSurfaceViewCase();
                    }
                }, 100L);
            }
        }
    }

    public final void setDetachFromWindowTime(long j) {
        this.detachFromWindowTime = j;
    }

    public final void setExtraRenderView(InterfaceC903780ZQv interfaceC903780ZQv) {
        this.extraRenderView = interfaceC903780ZQv;
    }

    public final void setMainCameraRenderView(IRenderView iRenderView) {
        this.mainCameraRenderView = iRenderView;
    }

    public final void setNotVisibleTime(long j) {
        this.notVisibleTime = j;
    }

    public void setClient(ILivePlayerClient iLivePlayerClient) {
        Intrinsics.checkNotNullParameter(iLivePlayerClient, "<set-?>");
        this.client = iLivePlayerClient;
    }

    public final void setConfig(C903750ZQs c903750ZQs) {
        Intrinsics.checkNotNullParameter(c903750ZQs, "<set-?>");
        this.config = c903750ZQs;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.AbsLivePlayerView
    public void setScaleType(int i) {
        getRenderView().setScaleType(i);
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.AbsLivePlayerView
    public void shouldCheckRenderViewParent(boolean z) {
        this.sharePlayerController.f6990m = z;
    }

    public final void addOperateInterceptor(OperateInterceptor interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        this.interceptorList.add(interceptor);
    }

    public final void removeAttachSurfaceViewListener(InterfaceC903770ZQu listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.attachSurfaceListenerList.remove(listener);
    }

    public final void removeOperateInterceptor(OperateInterceptor interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        this.interceptorList.remove(interceptor);
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.AbsLivePlayerView
    public void saveFrame(Function1<? super Bitmap, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        getClient().saveFrame(callback);
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.AbsLivePlayerView
    public void setRenderView(IRenderView value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this._renderView = value;
        getClient().bindRenderView(value);
    }

    public final void start(LiveRequest request) {
        Intrinsics.checkNotNullParameter(request, "request");
        getClient().stream(request, null);
    }

    @Deprecated(message = "处理特定问题，未经验证不建议乱改")
    public final void updateClient(ILivePlayerClient livePlayer) {
        Intrinsics.checkNotNullParameter(livePlayer, "livePlayer");
        setClient(livePlayer);
    }

    public final void addAttachSurfaceViewListener(InterfaceC903770ZQu listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (!this.attachSurfaceListenerList.contains(listener)) {
            this.attachSurfaceListenerList.add(listener);
        }
    }

    public final boolean updateIdentifier(String identifier) {
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        return getLivePlayerService().updatePlayerIdentifier(getClient(), identifier);
    }

    private final IRenderView createRenderView(Context context) {
        IRenderView c0zr7;
        int i = C280750Asg.LIZ[this.config.LJII.ordinal()];
        if (i != 1) {
            if (i != 2) {
                c0zr7 = new TextureRenderView(context);
            } else {
                c0zr7 = new SurfaceRenderView(context);
            }
        } else {
            c0zr7 = new C0ZR7(context);
        }
        c0zr7.setPlayerLogger(getClient().logger());
        return c0zr7;
    }

    private final Rect getSurfaceViewPos(View view) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        Field declaredField;
        Object obj;
        if (view != null && (view instanceof SurfaceView)) {
            try {
                Class<? super Object> superclass = view.getClass().getSuperclass();
                if (superclass != null) {
                    declaredField = superclass.getDeclaredField("mRTLastReportedPosition");
                } else {
                    declaredField = null;
                }
                if (declaredField != null) {
                    declaredField.setAccessible(true);
                }
                if (declaredField == null) {
                    obj = null;
                } else {
                    obj = declaredField.get(view);
                }
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type android.graphics.Rect");
                return (Rect) obj;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.liv4.roo6.liv224", "gsurvpos1", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return null;
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        if (i == 0) {
            Iterator<OperateInterceptor> it = this.interceptorList.iterator();
            while (it.hasNext()) {
                if (it.next().interceptSetVisible()) {
                    return;
                }
            }
        }
        super.setVisibility(i);
        if (i != 0) {
            this.notVisibleTime = SystemClock.elapsedRealtime();
        }
        IPlayerLogger iPlayerLoggerLogger = getClient().logger();
        if (iPlayerLoggerLogger != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("player view setVisibility ");
            sb.append(i);
            iPlayerLoggerLogger.logPlayerView(StringBuilderCache.release(sb), null, false);
        }
    }

    public final void resumePlay(Function1<? super LifecycleOwner, Unit> function1) {
        View selfView;
        ViewGroup viewGroup;
        View selfView2;
        ViewGroup viewGroup2;
        LivePlayerShareController livePlayerShareController = this.sharePlayerController;
        if (livePlayerShareController.f) {
            ILivePlayerClient client = livePlayerShareController.a.getClient();
            if (client.context().LIZ()) {
                IRenderView renderView = client.getRenderView();
                if (Intrinsics.areEqual(renderView, livePlayerShareController.a.getRenderView())) {
                    if (livePlayerShareController.f6990m && (selfView2 = renderView.getSelfView()) != null && (!Intrinsics.areEqual(selfView2.getParent(), livePlayerShareController.a))) {
                        ViewParent parent = selfView2.getParent();
                        if ((parent instanceof ViewGroup) && (viewGroup2 = (ViewGroup) parent) != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup2, selfView2);
                        }
                        livePlayerShareController.a.addView(selfView2);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("restore render view to ");
                        sb.append(livePlayerShareController.a.getConfig().LIZ);
                        livePlayerShareController.LIZJ(StringBuilderCache.release(sb));
                    }
                } else {
                    if (livePlayerShareController.f6990m && (selfView = livePlayerShareController.a.getRenderView().getSelfView()) != null && (!Intrinsics.areEqual(selfView.getParent(), livePlayerShareController.a))) {
                        ViewParent parent2 = selfView.getParent();
                        if ((parent2 instanceof ViewGroup) && (viewGroup = (ViewGroup) parent2) != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, selfView);
                        }
                        livePlayerShareController.a.addView(selfView);
                    }
                    client.bindRenderView(livePlayerShareController.a.getRenderView());
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(livePlayerShareController.a.getConfig().LIZ);
                    sb2.append(" rebind render view");
                    livePlayerShareController.LIZJ(StringBuilderCache.release(sb2));
                }
                client.context().LIZIZ(livePlayerShareController.a.getConfig().LIZ);
                if (function1 != null) {
                    function1.invoke(client.getLifecycleOwner());
                }
                client.notifyEventForSharePlayer(function1);
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LivePlayerView(Context context, C903750ZQs config) {
        this(context, null, 0, config);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(config, "config");
    }

    public static boolean com_bytedance_android_livesdkapi_roomplayer_LivePlayerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(LivePlayerView livePlayerView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(livePlayerView.com_bytedance_android_livesdkapi_roomplayer_LivePlayerView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, livePlayerView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.liv4.roo6.liv224", "com_bytedance_android_livesdkapi_roomplayer_LivePlayerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public LivePlayerView(Context context, AttributeSet attributeSet) {
        Intrinsics.checkNotNullParameter(context, "context");
        C0ZP5 c0zp5 = C0ZP4.LIZ;
        C903750ZQs c903750ZQs = new C903750ZQs(C0ZP6.LIZ("xml"), null, null, false, false, false, null, false, 2046);
        c903750ZQs.LJIILIIL = false;
        this(context, attributeSet, 0, c903750ZQs);
    }

    private final void initXmlAttrs(AttributeSet attributeSet, Context context) {
        IRenderView.RenderViewType renderViewType;
        if (attributeSet != null) {
            try {
                TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040c2b, R.attr.__res_0x7f040c2d, R.attr.__res_0x7f040e8d, R.attr.__res_0x7f040e8e, R.attr.__res_0x7f040e8f});
                Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
                try {
                    String string = typedArrayObtainStyledAttributes.getString(3);
                    if (string != null) {
                        C903750ZQs c903750ZQs = this.config;
                        C0ZP5 c0zp5 = C0ZP4.LIZ;
                        C0ZP5 c0zp5LIZ = C0ZP6.LIZ(string);
                        c903750ZQs.getClass();
                        Intrinsics.checkNotNullParameter(c0zp5LIZ, "<set-?>");
                        c903750ZQs.LIZ = c0zp5LIZ;
                    }
                    int i = typedArrayObtainStyledAttributes.getInt(4, this.TYPE_NPRMAL);
                    if (i == this.TYPE_NPRMAL) {
                        C903750ZQs c903750ZQs2 = this.config;
                        PlayerClientType playerClientType = PlayerClientType.NORMAL;
                        c903750ZQs2.getClass();
                        Intrinsics.checkNotNullParameter(playerClientType, "<set-?>");
                        c903750ZQs2.LIZJ = playerClientType;
                    } else if (i == this.TYPE_VS_FIRST_SHOW) {
                        C903750ZQs c903750ZQs3 = this.config;
                        PlayerClientType playerClientType2 = PlayerClientType.FIRST_SHOW;
                        c903750ZQs3.getClass();
                        Intrinsics.checkNotNullParameter(playerClientType2, "<set-?>");
                        c903750ZQs3.LIZJ = playerClientType2;
                    }
                    int i2 = typedArrayObtainStyledAttributes.getInt(2, this.VIEW_TYPE_TEXTURE);
                    C903750ZQs c903750ZQs4 = this.config;
                    if (i2 == this.VIEW_TYPE_SURFACE) {
                        renderViewType = IRenderView.RenderViewType.SURFACE_VIEW;
                    } else if (i2 == this.VIEW_TYPE_KEEP_TEXTURE) {
                        renderViewType = IRenderView.RenderViewType.KEEP_TEXTURE_RENDER_VIEW;
                    } else {
                        renderViewType = IRenderView.RenderViewType.TEXTURE_VIEW;
                    }
                    c903750ZQs4.getClass();
                    Intrinsics.checkNotNullParameter(renderViewType, "<set-?>");
                    c903750ZQs4.LJII = renderViewType;
                    this.config.LIZLLL = typedArrayObtainStyledAttributes.getBoolean(1, false);
                    this.config.LJFF = typedArrayObtainStyledAttributes.getBoolean(0, false);
                } finally {
                    typedArrayObtainStyledAttributes.recycle();
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.liv4.roo6.liv224", "inxmatt6", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public final void recreateRenderView(boolean z, boolean z2) {
        IRenderView renderView = getRenderView();
        if (getClient().getRenderView() != null && getClient().context().LIZ() && this.config.LJI) {
            IRenderView iRenderViewLIZLLL = this.sharePlayerController.LIZLLL();
            if (iRenderViewLIZLLL == null) {
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                iRenderViewLIZLLL = createRenderView(context);
            }
            setRenderView(iRenderViewLIZLLL);
        } else {
            Context context2 = getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            setRenderView(createRenderView(context2));
        }
        if (z) {
            if (z2) {
                getRenderView().setVrMode(z);
                getRenderView().setVrStyle(10001);
                this.mainCameraRenderView = renderView;
            }
            this.mainCameraRenderView = getRenderView();
        } else if (z2) {
            this.mainCameraRenderView = renderView;
        } else {
            this.mainCameraRenderView = getRenderView();
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        if (getClient().context().LIZ() && getOptimizeConfig().getSetVideoSizeWithSharePlayer()) {
            Pair<Integer, Integer> videoSize = getClient().getVideoSize();
            if (videoSize.getFirst().intValue() != 0 && videoSize.getSecond().intValue() != 0) {
                getRenderView().setVideoSize(videoSize.getFirst().intValue(), videoSize.getSecond().intValue());
            }
        }
        attachRenderView();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LivePlayerView(Context context, AttributeSet attributeSet, int i, C903750ZQs _Config) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(_Config, "_Config");
        this.TAG = "live_player_view";
        this.TYPE_NPRMAL = 1;
        this.TYPE_VS_FIRST_SHOW = 2;
        this.VIEW_TYPE_TEXTURE = 3;
        this.VIEW_TYPE_SURFACE = 4;
        this.VIEW_TYPE_KEEP_TEXTURE = 5;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "LivePlayerView_<init>_mainHandler");
        this.mainHandler = transmitHandler;
        this.config = new C903750ZQs(C0ZP4.LIZ, null, null, false, false, false, null, false, 2046);
        this.livePlayerService$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(582));
        this.optimizeConfig$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 451));
        this.interceptorList = new ArrayList<>();
        this.attachSurfaceListenerList = new ArrayList<>();
        this.config = _Config;
        initXmlAttrs(attributeSet, context);
        ILivePlayerClient iLivePlayerClient = this.config.LJ;
        setClient(iLivePlayerClient == null ? getLivePlayerService().createClient(this.config) : iLivePlayerClient);
        if (context.getApplicationContext() != null) {
            ILivePlayerClient client = getClient();
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            client.setApplicationContext(applicationContext);
        }
        this.sharePlayerController = new LivePlayerShareController(this);
        if (getClient().context().LIZ()) {
            getClient().context().LJFF = getClient().getRenderView() instanceof SurfaceRenderView;
        }
        if (getClient().getRenderView() != null && getClient().context().LIZ() && this.config.LJI) {
            IRenderView iRenderViewLIZLLL = this.sharePlayerController.LIZLLL();
            setRenderView(iRenderViewLIZLLL == null ? createRenderView(context) : iRenderViewLIZLLL);
        } else {
            setRenderView(createRenderView(context));
        }
        if (this.config.LJIIJJI) {
            getRenderView().setVrMode(this.config.LJIIJJI);
            getRenderView().setVrStyle(10001);
        }
        trySetRenderViewVideoSize();
        attachRenderView();
        if (this.config.LJIIIZ) {
            getLiveStatusController().LIZ(getClient());
        }
        InterfaceC903780ZQv interfaceC903780ZQvCreateExtraRenderView = createExtraRenderView();
        this.extraRenderView = interfaceC903780ZQvCreateExtraRenderView;
        if (interfaceC903780ZQvCreateExtraRenderView != null) {
            addView(interfaceC903780ZQvCreateExtraRenderView.LIZ());
        }
        IPlayerLogger iPlayerLoggerLogger = getClient().logger();
        if (iPlayerLoggerLogger != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.config.LIZ);
            sb.append(" player view create, bind client@");
            sb.append(getClient().hashCode());
            iPlayerLoggerLogger.logPlayerView(StringBuilderCache.release(sb), null, true);
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    @Deprecated(message = "兼容旧的API")
    public LivePlayerView(Context context, AttributeSet attributeSet, int i, long j, PlayerClientType clientType, PlayerClientScene clientScene, boolean z) {
        IRenderView.RenderViewType renderViewType;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(clientType, "clientType");
        Intrinsics.checkNotNullParameter(clientScene, "clientScene");
        C0ZP5 c0zp5 = C0ZP4.LIZ;
        C0ZP5 c0zp5LIZ = C0ZP6.LIZ(clientScene.getScene());
        String strValueOf = String.valueOf(j);
        if (z) {
            renderViewType = IRenderView.RenderViewType.SURFACE_VIEW;
        } else {
            renderViewType = IRenderView.RenderViewType.TEXTURE_VIEW;
        }
        this(context, attributeSet, i, new C903750ZQs(c0zp5LIZ, strValueOf, clientType, false, false, false, renderViewType, false, 1912));
    }

    /* JADX WARN: Illegal instructions before constructor call */
    @Deprecated(message = "兼容旧的API")
    public LivePlayerView(Context context, AttributeSet attributeSet, int i, long j, long j2, boolean z, boolean z2, boolean z3, boolean z4, boolean z5) {
        PlayerClientType playerClientType;
        Intrinsics.checkNotNullParameter(context, "context");
        C0ZP5 c0zp5 = C0ZP4.LIZ;
        String strValueOf = String.valueOf(j);
        if (z4) {
            playerClientType = PlayerClientType.FIRST_SHOW;
        } else {
            playerClientType = PlayerClientType.NORMAL;
        }
        this(context, attributeSet, i, new C903750ZQs(c0zp5, strValueOf, playerClientType, false, false, false, null, false, 2040));
    }
}
