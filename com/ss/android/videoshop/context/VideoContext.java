package com.ss.android.videoshop.context;

import X.C0H0O;
import X.C0HD9;
import X.C0HDA;
import X.C0IPA;
import X.C1HSE;
import X.C1HSH;
import X.C1HSJ;
import X.C1HSP;
import X.C1HSY;
import X.C1HTI;
import X.C1HTO;
import X.C21412818kF;
import X.C21600619Yr;
import X.C21600719Ys;
import X.C2231601CFv;
import X.C2231611CFw;
import X.C2330251G3g;
import X.C2330271G3i;
import X.C2350721GtH;
import X.C2351461GuT;
import X.C2362191HSc;
import X.InterfaceC2351491GuW;
import X.InterfaceC2362001HRj;
import X.InterfaceC2362071HRq;
import X.InterfaceC2362081HRr;
import X.InterfaceC2362341HSr;
import X.WindowCallbackC1907270zcg;
import Y.AUListenerS232S0100000_50;
import android.R;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.media.session.MediaSession;
import android.os.Message;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.videoshop.api.AttachListener;
import com.ss.android.videoshop.api.IPlayUrlConstructor;
import com.ss.android.videoshop.api.IVideoContext;
import com.ss.android.videoshop.api.IVideoEngineFactory;
import com.ss.android.videoshop.api.IVideoPlayListener;
import com.ss.android.videoshop.api.VideoShop;
import com.ss.android.videoshop.api.VideoStateInquirer;
import com.ss.android.videoshop.api.stub.AutoPauseResumeLifeCycleHandler;
import com.ss.android.videoshop.command.IVideoLayerCommand;
import com.ss.android.videoshop.context.VideoContext;
import com.ss.android.videoshop.entity.PlayEntity;
import com.ss.android.videoshop.event.CommonLayerEvent;
import com.ss.android.videoshop.event.IVideoLayerEvent;
import com.ss.android.videoshop.fullscreen.FullScreenOperator;
import com.ss.android.videoshop.layer.ILayer;
import com.ss.android.videoshop.layer.stub.BaseVideoLayer;
import com.ss.android.videoshop.log.tracer.LogTracer;
import com.ss.android.videoshop.log.tracer.PathID;
import com.ss.android.videoshop.mediaview.LayerHostMediaLayout;
import com.ss.android.videoshop.mediaview.SimpleMediaView;
import com.ss.android.videoshop.mediaview.VideoPatchLayout;
import com.ss.android.videoshop.settings.PlaySettings;
import com.ss.ttm.player.PlaybackParams;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.VideoEngineInfos;
import com.ss.ttvideoengine.model.VideoInfo;
import com.ss.ttvideoengine.model.VideoModel;
import com.ss.ttvideoengine.net.TTVNetClient;
import com.ss.ttvideoengine.utils.Error;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import t.TimonTransmit;

/* loaded from: classes48.dex */
public class VideoContext extends IVideoPlayListener.Stub implements InterfaceC2362071HRq, WeakHandler.IHandler, KeyEvent.Callback, IVideoContext, ByteXGenericLifecycleObserver {
    public static final Map<Resolution, String> resolutionQualityMap = new ConcurrentHashMap();
    public static int sFullscreenOperatorInterval = 400;
    public static int sSurfaceViewDismissCoverInterval = 50;
    public Context context;
    public boolean enablePortraitFullScreen;
    public ViewGroup floatScreenRoot;
    public FullScreenOperator fullScreenOperator;
    public FrameLayout fullScreenRoot;
    public ValueAnimator fullscreenAnimator;
    public long fullscreenFinishedTimeStamp;
    public int halfScreenHeight;
    public int halfScreenWidth;
    public WeakHandler handler;
    public C2231611CFw headsetHelper;
    public C2231601CFv headsetHelperOpt;
    public C2330271G3i helperView;
    public Set<Integer> keepScreenOnStatus;
    public TreeSet<Integer> keyCodes;
    public LayerHostMediaLayout layerHostMediaLayout;
    public Map<Lifecycle, C1HSP> lifeCycleVideoHandlerMap;
    public int[] location;
    public final KeyEvent.DispatcherState mKeyDispatchState;
    public Window.Callback mOldWindowCallback;
    public boolean mOnExternalConfigurationChanged;
    public boolean mVideoMethodOpt;
    public WindowCallbackC1907270zcg mWindowCallbackWrapper;
    public PlaySettings playSettings;
    public List<LayerHostMediaLayout> prepareLayerHostList;
    public int screenHeight;
    public int screenWidth;
    public SimpleMediaView simpleMediaView;
    public ViewGroup userFullScreenRoot;
    public C2351461GuT videoAudioFocusController;
    public List<IVideoPlayListener> videoPlayListeners;
    public C1HSH videoPrepareManager;
    public C0HD9 videoScreenStateController;

    public static void android_widget_FrameLayout_fork_by_sceneContext_setId(FrameLayout frameLayout, int i) {
        frameLayout.setId(i);
        SceneContextHookUtil.setViewInvokePoint(frameLayout, "com.ss.android.videoshop.context.VideoContext.getFullScreenRoot()");
    }

    public static void com_ss_android_videoshop_context_HelperView_fork_by_sceneContext_setId(C2330271G3i c2330271G3i, int i) {
        c2330271G3i.setId(i);
        SceneContextHookUtil.setViewInvokePoint(c2330271G3i, "com.ss.android.videoshop.context.VideoContext.addOrientationDetectionViewIfNull()");
    }

    @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IFullScreenChangeListener
    public void onFullScreen(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, boolean z, int i, boolean z2, boolean z3) {
    }

    @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IFullScreenChangeListener
    public boolean onInterceptFullScreen(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, boolean z, int i, boolean z2) {
        return false;
    }

    @Override // android.view.KeyEvent.Callback
    public boolean onKeyMultiple(int i, int i2, KeyEvent keyEvent) {
        return false;
    }

    @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IFullScreenChangeListener
    public void onPreFullScreen(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, IVideoContext iVideoContext, boolean z, int i, boolean z2, boolean z3) {
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_CREATE) {
            onLifeCycleOnCreate(lifecycleOwner);
            return;
        }
        if (event == Lifecycle.Event.ON_START) {
            onLifeCycleOnStart(lifecycleOwner);
            return;
        }
        if (event == Lifecycle.Event.ON_RESUME) {
            onLifeCycleOnResume(lifecycleOwner);
            return;
        }
        if (event == Lifecycle.Event.ON_PAUSE) {
            onLifeCycleOnPause(lifecycleOwner);
        } else if (event == Lifecycle.Event.ON_STOP) {
            onLifeCycleOnStop(lifecycleOwner);
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onLifeCycleOnDestroy(lifecycleOwner);
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Keeper implements InterfaceC2351491GuW, C0HDA {
        public static final /* synthetic */ Keeper[] $VALUES;
        public static final Keeper KEEPER;
        public VideoContext currentVideoContext;
        public NetworkUtils.NetworkType networkType;
        public boolean registerNetReceiver;
        public C2351461GuT videoAudioFocusController;
        public C0HD9 videoScreenStateController;
        public Map<Context, VideoContext> videoContextMap = new HashMap();
        public final BroadcastReceiver netReceiver = new BroadcastReceiver() { // from class: X.19mo
            public AsyncContext _async_context;

            @Override // android.content.BroadcastReceiver
            public final void onReceive(Context context, Intent intent) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    LIZ(context, intent);
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            public final void LIZ(Context context, Intent intent) {
                AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
                LocationManagerLancet.dealWithLocationEnableChanged(intent);
                if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                    PlayerJatoHelper.onReceiverReceive();
                }
                NetworkUtils.NetworkType networkType = NetworkUtils.getNetworkType(context);
                VideoContext.Keeper keeper = this.LIZ;
                if (keeper.networkType != networkType) {
                    keeper.networkType = networkType;
                    if (keeper.currentVideoContext != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onNetWorkChanged networkType:");
                        sb.append(networkType);
                        StringBuilderCache.release(sb);
                        this.LIZ.currentVideoContext.notifyEvent(new CommonLayerEvent() { // from class: X.19mp
                        });
                        Iterator<Map.Entry<Lifecycle, C1HSP>> it = this.LIZ.currentVideoContext.lifeCycleVideoHandlerMap.entrySet().iterator();
                        while (it.hasNext()) {
                            C1HSP value = it.next().getValue();
                            if (value != null) {
                                value.onNetWorkChanged(networkType, this.LIZ.currentVideoContext, context, intent);
                            }
                        }
                    }
                }
            }
        };

        @Override // X.C0HDA
        public void onScreenOn() {
        }

        public C2351461GuT getVideoAudioFocusController() {
            return this.videoAudioFocusController;
        }

        static {
            Keeper keeper = new Keeper();
            KEEPER = keeper;
            $VALUES = new Keeper[]{keeper};
        }

        public static Keeper[] values() {
            return (Keeper[]) $VALUES.clone();
        }

        public final void LIZIZ() {
            Context appContext = VideoShop.getAppContext();
            if (appContext != null) {
                if (this.videoAudioFocusController == null) {
                    this.videoAudioFocusController = new C2351461GuT(appContext, this);
                }
                if (this.videoScreenStateController == null) {
                    this.videoScreenStateController = new C0HD9(appContext, this);
                }
            }
        }

        public NetworkUtils.NetworkType getNetworkType() {
            Context appContext = VideoShop.getAppContext();
            if (!this.registerNetReceiver && appContext != null) {
                this.networkType = NetworkUtils.getNetworkType(appContext);
            }
            return this.networkType;
        }

        public Keeper() {
            if (VideoShop.getAppContext() != null) {
                LIZIZ();
            }
            LIZJ();
        }

        public final void LIZJ() {
            Context appContext = VideoShop.getAppContext();
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
            if (appContext != null) {
                try {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(appContext, this.netReceiver, intentFilter);
                    this.registerNetReceiver = true;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.videoshop.con5.VideoContext$Keeper", "registerNetReceiver", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        }

        @Override // X.C0HDA
        public void onScreenOff() {
            VideoContext videoContext = this.currentVideoContext;
            if (videoContext != null) {
                Iterator<Map.Entry<Lifecycle, C1HSP>> it = videoContext.lifeCycleVideoHandlerMap.entrySet().iterator();
                while (it.hasNext()) {
                    C1HSP value = it.next().getValue();
                    if (value != null) {
                        value.onScreenOff(this.currentVideoContext);
                    }
                }
            }
        }

        public static Keeper valueOf(String str) {
            return (Keeper) Enum.valueOf(Keeper.class, str);
        }

        public void onActResume(VideoContext videoContext) {
            LIZIZ();
            if (videoContext != null) {
                videoContext.videoAudioFocusController = this.videoAudioFocusController;
                videoContext.videoScreenStateController = this.videoScreenStateController;
                videoContext.setTryToInterceptPlay(true);
                this.currentVideoContext = videoContext;
            }
        }

        @Override // X.InterfaceC2351491GuW
        public void onAudioFocusGain(boolean z) {
            VideoContext videoContext = this.currentVideoContext;
            if (videoContext != null) {
                Iterator<Map.Entry<Lifecycle, C1HSP>> it = videoContext.lifeCycleVideoHandlerMap.entrySet().iterator();
                while (it.hasNext()) {
                    C1HSP value = it.next().getValue();
                    if (value != null) {
                        value.onAudioFocusGain(this.currentVideoContext, z);
                    }
                }
            }
        }

        @Override // X.InterfaceC2351491GuW
        public void onAudioFocusLoss(boolean z) {
            VideoContext videoContext = this.currentVideoContext;
            if (videoContext != null) {
                Iterator<Map.Entry<Lifecycle, C1HSP>> it = videoContext.lifeCycleVideoHandlerMap.entrySet().iterator();
                while (it.hasNext()) {
                    C1HSP value = it.next().getValue();
                    if (value != null) {
                        value.onAudioFocusLoss(this.currentVideoContext, z);
                    }
                }
            }
        }

        @Override // X.C0HDA
        public void onScreenUserPresent(boolean z) {
            VideoContext videoContext = this.currentVideoContext;
            if (videoContext != null) {
                Iterator<Map.Entry<Lifecycle, C1HSP>> it = videoContext.lifeCycleVideoHandlerMap.entrySet().iterator();
                while (it.hasNext()) {
                    C1HSP value = it.next().getValue();
                    if (value != null) {
                        value.onScreenUserPresent(this.currentVideoContext);
                    }
                }
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public VideoContext getVideoContext(Context context) {
            if (VideoShop.getAppContext() == null && context != null) {
                VideoShop.setAppContext(context.getApplicationContext());
            }
            if (!this.registerNetReceiver) {
                LIZJ();
            }
            Activity activityLIZ = C21600619Yr.LIZ(context);
            if (activityLIZ instanceof LifecycleOwner) {
                if (this.videoContextMap.containsKey(activityLIZ)) {
                    return this.videoContextMap.get(activityLIZ);
                }
                VideoContext videoContext = new VideoContext(activityLIZ);
                if (((LifecycleOwner) activityLIZ).getLifecycle().getCurrentState() != Lifecycle.State.DESTROYED) {
                    this.videoContextMap.put(activityLIZ, videoContext);
                }
                return videoContext;
            }
            if (VideoShop.isDebug()) {
                StringBuilder sb = new StringBuilder("context:");
                if (context != null) {
                    sb.append(context.getClass().getName());
                } else {
                    sb.append("null");
                }
                sb.append(", activity:");
                if (activityLIZ != 0) {
                    sb.append(activityLIZ.getClass().getName());
                } else {
                    sb.append("null");
                }
                sb.append(", context must be LifecycleOwner");
                new RuntimeException(sb.toString()).getStackTrace();
            }
            return null;
        }

        public void onActDestroy(Context context, VideoContext videoContext) {
            if (videoContext != null) {
                videoContext.videoAudioFocusController = null;
                videoContext.videoScreenStateController = null;
                if (videoContext == this.currentVideoContext) {
                    this.currentVideoContext = null;
                }
            }
            this.videoContextMap.remove(context);
            Iterator<Context> it = this.videoContextMap.keySet().iterator();
            while (it.hasNext()) {
                Object obj = (Context) it.next();
                if ((obj instanceof LifecycleOwner) && ((LifecycleOwner) obj).getLifecycle().getCurrentState() == Lifecycle.State.DESTROYED) {
                    it.remove();
                }
            }
        }
    }

    @Override // com.ss.android.videoshop.api.IVideoContext
    public Context getContext() {
        return this.context;
    }

    public FullScreenOperator getFullScreenOperator() {
        return this.fullScreenOperator;
    }

    public ViewGroup getFullScreenRoot() {
        return this.userFullScreenRoot;
    }

    public long getFullscreenFinishedTimeStamp() {
        return this.fullscreenFinishedTimeStamp;
    }

    public C2231611CFw getHeadsetHelper() {
        return this.headsetHelper;
    }

    public C2231601CFv getHeadsetHelperOpt() {
        return this.headsetHelperOpt;
    }

    public LayerHostMediaLayout getLayerHostMediaLayout() {
        return this.layerHostMediaLayout;
    }

    public SimpleMediaView getSimpleMediaView() {
        return this.simpleMediaView;
    }

    public C2351461GuT getVideoAudioFocusController() {
        return this.videoAudioFocusController;
    }

    public boolean isEnablePortraitFullScreen() {
        return this.enablePortraitFullScreen;
    }

    public static NetworkUtils.NetworkType getNetworkType() {
        return Keeper.KEEPER.getNetworkType();
    }

    public static VideoContext getResumedVideoContext() {
        return Keeper.KEEPER.currentVideoContext;
    }

    public void applyOptTextureAlpha() {
        LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
        if (layerHostMediaLayout != null) {
            layerHostMediaLayout.applyOptTextureAlpha();
        }
    }

    public void applyPreTextureAlpha() {
        LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
        if (layerHostMediaLayout != null) {
            layerHostMediaLayout.applyPreTextureAlpha();
        }
    }

    public int changeOrientationIfNeed() {
        return this.fullScreenOperator.changeOrientationIfNeed();
    }

    public void clearLayers() {
        LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
        if (layerHostMediaLayout != null) {
            layerHostMediaLayout.LIZ();
        }
    }

    @Override // com.ss.android.videoshop.api.IVideoContext
    public boolean isEnteringFullScreen() {
        return this.fullScreenOperator.isEnteringFullScreen();
    }

    @Override // com.ss.android.videoshop.api.IVideoContext
    public boolean isExitingFullScreen() {
        return this.fullScreenOperator.isExitingFullScreen();
    }

    @Override // com.ss.android.videoshop.api.IVideoContext
    public boolean isFullScreen() {
        return this.fullScreenOperator.isFullScreen();
    }

    @Override // com.ss.android.videoshop.api.IVideoContext
    public boolean isFullScreening() {
        return this.fullScreenOperator.isFullScreening();
    }

    @Override // com.ss.android.videoshop.api.IVideoContext
    public boolean isHalfScreen() {
        return this.fullScreenOperator.isHalfScreen();
    }

    public boolean isRotateToFullScreenEnable() {
        return this.fullScreenOperator.isRotateToFullScreenEnable();
    }

    public void pause() {
        LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
        if (layerHostMediaLayout != null) {
            layerHostMediaLayout.pause();
        }
    }

    public void play() {
        LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
        if (layerHostMediaLayout != null) {
            layerHostMediaLayout.play();
        }
    }

    public void release() {
        LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
        if (layerHostMediaLayout != null) {
            layerHostMediaLayout.release();
        }
    }

    public void releaseVideoPatch() {
        LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
        if (layerHostMediaLayout != null) {
            layerHostMediaLayout.LJFF();
        }
    }

    public void resumeProgressUpdate() {
        LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
        if (layerHostMediaLayout != null) {
            layerHostMediaLayout.resumeProgressUpdate();
        }
    }

    public void startTrackOrientation() {
        this.fullScreenOperator.startTrackOrientation();
    }

    public void startTrackOrientationNow() {
        this.fullScreenOperator.startTrackOrientationNow();
    }

    public void stopTrackOrientation() {
        this.fullScreenOperator.stopTrackOrientation();
    }

    public void stopTrackOrientationNow() {
        this.fullScreenOperator.stopTrackOrientationNow();
    }

    private Lifecycle getActivityLifecycle() {
        Object obj = this.context;
        if (obj instanceof LifecycleOwner) {
            return ((LifecycleOwner) obj).getLifecycle();
        }
        return null;
    }

    public static boolean isCurrentFullScreen() {
        VideoContext videoContext = Keeper.KEEPER.currentVideoContext;
        if (videoContext != null && videoContext.isFullScreen()) {
            return true;
        }
        return false;
    }

    public static boolean isWifiOn() {
        if (getNetworkType() == NetworkUtils.NetworkType.WIFI) {
            return true;
        }
        return false;
    }

    public void dismissCaptureViewWhenSurfaceCreated() {
        LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
        if (layerHostMediaLayout != null && layerHostMediaLayout.isUseSurfaceView()) {
            this.layerHostMediaLayout.dismissCaptureViewWhenSurfaceCreated();
        }
    }

    public void dismissVideoViewIfUseSurfaceView() {
        LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
        if (layerHostMediaLayout != null && layerHostMediaLayout.isUseSurfaceView()) {
            this.layerHostMediaLayout.dismissVideoViewDelay();
        }
    }

    public void enterFullScreen() {
        if (!isMusic()) {
            this.fullScreenOperator.enterFullScreen();
        }
    }

    public void exitFullScreen() {
        if (!isMusic()) {
            this.fullScreenOperator.exitFullScreen();
        }
    }

    public C2362191HSc fetchVideoSnapshotInfo() {
        LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
        if (layerHostMediaLayout != null) {
            return layerHostMediaLayout.fetchVideoSnapshotInfo();
        }
        return null;
    }

    public Lifecycle getCurrentLifecycle() {
        LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
        if (layerHostMediaLayout != null) {
            return layerHostMediaLayout.getObservedLifecycle();
        }
        return null;
    }

    public int getCurrentPosition() {
        LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
        if (layerHostMediaLayout == null) {
            return 0;
        }
        return layerHostMediaLayout.getCurrentPosition();
    }

    public int getDuration() {
        LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
        if (layerHostMediaLayout == null) {
            return 0;
        }
        return layerHostMediaLayout.getDuration();
    }

    public ViewGroup getFullScreenContainer() {
        FrameLayout frameLayout = this.fullScreenRoot;
        if (frameLayout == null) {
            return getFullScreenRoot(this.context);
        }
        return frameLayout;
    }

    public PlaybackParams getPlayBackParams() {
        LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
        if (layerHostMediaLayout != null) {
            return layerHostMediaLayout.getPlayBackParams();
        }
        return null;
    }

    public PlayEntity getPlayEntity() {
        LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
        if (layerHostMediaLayout != null) {
            return layerHostMediaLayout.getPlayEntity();
        }
        return null;
    }

    public VideoPatchLayout getPlayingVideoPatch() {
        LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
        if (layerHostMediaLayout != null) {
            return layerHostMediaLayout.getPlayingVideoPatch();
        }
        return null;
    }

    public int getPortraitAnimationInterval() {
        PlaySettings playSettings = this.playSettings;
        if (playSettings != null) {
            return playSettings.getPortraitAnimationInterval();
        }
        return -1;
    }

    public List<PlayEntity> getPreparePlayEntityList() {
        C1HSH c1hsh = this.videoPrepareManager;
        c1hsh.getClass();
        return new ArrayList(c1hsh.LIZJ);
    }

    public TTVideoEngine getVideoEngine() {
        LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
        if (layerHostMediaLayout != null) {
            return layerHostMediaLayout.getVideoEngine();
        }
        return null;
    }

    public List<VideoPatchLayout> getVideoPatchLayouts() {
        LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
        if (layerHostMediaLayout != null) {
            return layerHostMediaLayout.getVideoPatchLayouts();
        }
        return null;
    }

    public VideoStateInquirer getVideoStateInquirer() {
        LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
        if (layerHostMediaLayout != null) {
            return layerHostMediaLayout.getVideoStateInquirer();
        }
        return null;
    }

    public int getWatchedDuration() {
        LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
        if (layerHostMediaLayout == null) {
            return 0;
        }
        return layerHostMediaLayout.getWatchedDuration();
    }

    public boolean isAbandonAudioFocusWhenComplete() {
        PlaySettings playSettings = this.playSettings;
        if (playSettings == null || (playSettings.getAudioFocusFlags() & 4) == 0) {
            return false;
        }
        return true;
    }

    public boolean isAbandonAudioFocusWhenPause() {
        PlaySettings playSettings = this.playSettings;
        if (playSettings == null || (playSettings.getAudioFocusFlags() & 8) == 0) {
            return false;
        }
        return true;
    }

    public boolean isKeepScreenOn() {
        C2330271G3i c2330271G3i = this.helperView;
        if (c2330271G3i != null && c2330271G3i.getKeepScreenOn()) {
            return true;
        }
        return false;
    }

    public boolean isLoop() {
        LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
        if (layerHostMediaLayout != null && layerHostMediaLayout.isLoop()) {
            return true;
        }
        return false;
    }

    public boolean isMusic() {
        PlayEntity playEntity = getPlayEntity();
        if (playEntity != null && playEntity.isMusic()) {
            return true;
        }
        return false;
    }

    public boolean isMute() {
        LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
        if (layerHostMediaLayout != null && layerHostMediaLayout.isMute()) {
            return true;
        }
        return false;
    }

    public boolean isNoAudioFocusWhenMute() {
        PlaySettings playSettings = this.playSettings;
        if (playSettings == null || (playSettings.getAudioFocusFlags() & 2) == 0) {
            return false;
        }
        return true;
    }

    public boolean isPaused() {
        LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
        if (layerHostMediaLayout != null) {
            return layerHostMediaLayout.isPaused();
        }
        return false;
    }

    public boolean isPlayCompleted() {
        LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
        if (layerHostMediaLayout != null && layerHostMediaLayout.isPlayCompleted()) {
            return true;
        }
        return false;
    }

    public boolean isPlayed() {
        LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
        if (layerHostMediaLayout != null && layerHostMediaLayout.isPlayed()) {
            return true;
        }
        return false;
    }

    public boolean isPlaying() {
        LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
        if (layerHostMediaLayout != null) {
            return layerHostMediaLayout.isPlaying();
        }
        return false;
    }

    public boolean isPortraitAnimationEnable() {
        PlaySettings playSettings = this.playSettings;
        if (playSettings != null && playSettings.isPortraitAnimationEnable()) {
            return true;
        }
        return false;
    }

    public boolean isReleased() {
        LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
        if (layerHostMediaLayout != null && !layerHostMediaLayout.isReleased()) {
            return false;
        }
        return true;
    }

    public boolean isShouldPlay() {
        LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
        if (layerHostMediaLayout != null && layerHostMediaLayout.isShouldPlay()) {
            return true;
        }
        return false;
    }

    public boolean isStarted() {
        LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
        if (layerHostMediaLayout != null && layerHostMediaLayout.isStarted()) {
            return true;
        }
        return false;
    }

    public boolean isUseBlackCover() {
        LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
        if (layerHostMediaLayout != null && layerHostMediaLayout.isUseBlackCover()) {
            return true;
        }
        return false;
    }

    public boolean isZoomingEnabled() {
        LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
        if (layerHostMediaLayout != null && layerHostMediaLayout.isZoomingEnabled()) {
            return true;
        }
        return false;
    }

    public void onViewPaused() {
        C1HSY currentLifeCycleVideoHandler = getCurrentLifeCycleVideoHandler();
        if (currentLifeCycleVideoHandler instanceof AutoPauseResumeLifeCycleHandler) {
            ((AutoPauseResumeLifeCycleHandler) currentLifeCycleVideoHandler).onViewPaused();
        }
    }

    private void ensureScreenParams() {
        if (this.screenHeight <= 0 || this.screenWidth <= 0) {
            this.screenWidth = C21600719Ys.LJ(this.context);
            this.screenHeight = C21600719Ys.LIZLLL(this.context);
        }
    }

    private void resetWindowCallback() {
        WindowCallbackC1907270zcg windowCallbackC1907270zcg;
        Activity activityLIZ;
        Window.Callback callback = this.mOldWindowCallback;
        if (callback == null || (windowCallbackC1907270zcg = this.mWindowCallbackWrapper) == null || windowCallbackC1907270zcg.a != callback || (activityLIZ = C21600619Yr.LIZ(this.context)) == null) {
            return;
        }
        activityLIZ.getWindow().setCallback(this.mOldWindowCallback);
    }

    public void detachLayerHostMediaLayout() {
        LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
        if (layerHostMediaLayout != null) {
            ViewParent parent = layerHostMediaLayout.getParent();
            cleanSurfaceOnDetachIfUseSurfaceView(getLayerHostMediaLayout());
            if (parent instanceof SimpleMediaView) {
                ((SimpleMediaView) parent).detachLayerHostLayout();
            } else {
                UIUtils.detachFromParent(this.layerHostMediaLayout);
            }
        }
    }

    public void enterOrExitFullScreen() {
        if (!isMusic()) {
            if (isFullScreen()) {
                exitFullScreen();
            } else {
                enterFullScreen();
            }
        }
    }

    public C1HSY getCurrentLifeCycleVideoHandler() {
        C1HSP c1hsp;
        Lifecycle currentLifecycle = getCurrentLifecycle();
        if (currentLifecycle != null && (c1hsp = this.lifeCycleVideoHandlerMap.get(currentLifecycle)) != null) {
            return c1hsp.a;
        }
        return null;
    }

    public void startVideoAudioFocusController() {
        int audioFocusDurationHint;
        if (this.videoAudioFocusController != null) {
            PlaySettings playSettings = this.playSettings;
            if (playSettings != null) {
                audioFocusDurationHint = playSettings.getAudioFocusDurationHint();
            } else {
                audioFocusDurationHint = 1;
            }
            this.videoAudioFocusController.LIZIZ(audioFocusDurationHint);
        }
    }

    private void addFullScreenRootToTop() {
        if (this.userFullScreenRoot != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.userFullScreenRoot, r0.getChildCount() - 1);
            FrameLayout frameLayout = this.fullScreenRoot;
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != frameLayout && frameLayout != null) {
                UIUtils.detachFromParent(frameLayout);
                this.userFullScreenRoot.addView(this.fullScreenRoot, new ViewGroup.LayoutParams(-1, -1));
            }
        }
    }

    private void setWindowCallbackWrapper() {
        Activity activityLIZ = C21600619Yr.LIZ(this.context);
        if (activityLIZ == null) {
            return;
        }
        final Window.Callback callback = activityLIZ.getWindow().getCallback();
        if (callback == null) {
            callback = activityLIZ;
        }
        WindowCallbackC1907270zcg windowCallbackC1907270zcg = this.mWindowCallbackWrapper;
        if (windowCallbackC1907270zcg == null || callback != windowCallbackC1907270zcg.a) {
            this.mOldWindowCallback = callback;
            this.mWindowCallbackWrapper = new WindowCallbackC1907270zcg(callback) { // from class: X.1HSl
                @Override // X.WindowCallbackC1907270zcg, android.view.Window.Callback
                public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
                    if (this.b.isFullScreen() && ((keyEvent.getKeyCode() == 4 || (!this.b.keyCodes.isEmpty() && this.b.keyCodes.contains(Integer.valueOf(keyEvent.getKeyCode())))) && this.b.dispatchKeyEvent(keyEvent))) {
                        return true;
                    }
                    return super.dispatchKeyEvent(keyEvent);
                }
            };
        }
        if (this.mWindowCallbackWrapper != null) {
            activityLIZ.getWindow().setCallback(this.mWindowCallbackWrapper);
        }
    }

    public void changeFullScreenRoot() {
        if (isFullScreen()) {
            getFullScreenRoot(this.context);
            addFullScreenRootToTop();
            LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
            if (layerHostMediaLayout != null) {
                UIUtils.detachFromParent(layerHostMediaLayout);
                this.fullScreenRoot.addView(this.layerHostMediaLayout, new ViewGroup.LayoutParams(-1, -1));
            }
        }
    }

    public boolean isVideoPatchPlaying() {
        List<VideoPatchLayout> list;
        LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
        if (layerHostMediaLayout == null || (list = layerHostMediaLayout.g) == null) {
            return false;
        }
        Iterator<VideoPatchLayout> it = list.iterator();
        while (it.hasNext()) {
            if (it.next().isPlaying()) {
                return true;
            }
        }
        return false;
    }

    public boolean onBackPressedWhenFullScreen() {
        boolean zNotifyEvent;
        LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
        if (layerHostMediaLayout != null) {
            zNotifyEvent = layerHostMediaLayout.a.notifyEvent(new CommonLayerEvent(307));
            if (!zNotifyEvent) {
            }
            return zNotifyEvent;
        }
        zNotifyEvent = false;
        Iterator<Map.Entry<Lifecycle, C1HSP>> it = this.lifeCycleVideoHandlerMap.entrySet().iterator();
        while (it.hasNext()) {
            C1HSP value = it.next().getValue();
            if (value != null) {
                if (!zNotifyEvent && !value.onBackPressedWhenFullScreen(this)) {
                    zNotifyEvent = false;
                } else {
                    zNotifyEvent = true;
                }
            }
        }
        return zNotifyEvent;
    }

    public void pauseVideoPatch() {
        List<VideoPatchLayout> list;
        LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
        if (layerHostMediaLayout != null && (list = layerHostMediaLayout.g) != null) {
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                VideoPatchLayout videoPatchLayout = (VideoPatchLayout) it.next();
                if (videoPatchLayout.isPlaying()) {
                    videoPatchLayout.pause();
                }
            }
        }
    }

    public void stopVideoAudioFocusController() {
        C2351461GuT c2351461GuT = this.videoAudioFocusController;
        if (c2351461GuT != null && c2351461GuT.c.get() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_player_AudioFocusLancet_abandonAudioFocus(c2351461GuT.b, c2351461GuT);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.videoshop.kits.autopause.VideoAudioFocusController", "ret1foc", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            c2351461GuT.d = true;
            QmiHandler.removeCallbacksAndMessages2(c2351461GuT.a, null);
        }
    }

    private void addOrientationDetectionViewIfNull() {
        ViewGroup viewGroup;
        Activity activityLIZ = C21600619Yr.LIZ(this.context);
        if (activityLIZ == null || (viewGroup = (ViewGroup) activityLIZ.findViewById(R.id.content)) == null) {
            return;
        }
        View viewFindHelpViewFromContentView = findHelpViewFromContentView(viewGroup);
        if (viewFindHelpViewFromContentView == null) {
            C2330271G3i c2330271G3i = this.helperView;
            if (c2330271G3i == null) {
                C2330271G3i c2330271G3i2 = new C2330271G3i(this.context);
                this.helperView = c2330271G3i2;
                c2330271G3i2.setVideoContext(this);
                com_ss_android_videoshop_context_HelperView_fork_by_sceneContext_setId(this.helperView, com.ss.android.ugc.aweme.R.id._4lg_res_0x7f0ac677);
            } else {
                C21600719Ys.LIZ(c2330271G3i);
            }
            viewGroup.addView(this.helperView, new ViewGroup.LayoutParams(1, 1));
            return;
        }
        if (viewFindHelpViewFromContentView instanceof C2330271G3i) {
            this.helperView = (C2330271G3i) viewFindHelpViewFromContentView;
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("find helpview is illegal type: ");
        sb.append(viewFindHelpViewFromContentView.getClass().getSimpleName());
        StringBuilderCache.release(sb);
        C21600719Ys.LIZ(this.helperView);
        C21600719Ys.LIZ(viewFindHelpViewFromContentView);
        C2330271G3i c2330271G3i3 = new C2330271G3i(this.context);
        this.helperView = c2330271G3i3;
        c2330271G3i3.setVideoContext(this);
        com_ss_android_videoshop_context_HelperView_fork_by_sceneContext_setId(this.helperView, com.ss.android.ugc.aweme.R.id._4lg_res_0x7f0ac677);
        viewGroup.addView(this.helperView, new ViewGroup.LayoutParams(1, 1));
    }

    public Bitmap getVideoFrame() {
        LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
        if (layerHostMediaLayout != null) {
            return layerHostMediaLayout.getVideoFrame();
        }
        return null;
    }

    public void releaseAllPreparedVideoControllers() {
        C1HSH c1hsh = this.videoPrepareManager;
        c1hsh.getClass();
        try {
            c1hsh.LJIIIZ.getContext().getClass();
            ((LinkedList) c1hsh.LIZJ).size();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.videoshop.con5.VideoPrepareManager", "releaseAllPreparedVideoControllers", "java/lang/Exception", ProfileManager.VERSION);
        }
        ((LinkedList) c1hsh.LIZJ).clear();
        Iterator it = ((HashMap) c1hsh.LIZIZ).entrySet().iterator();
        while (it.hasNext()) {
            C2350721GtH c2350721GtH = (C2350721GtH) ((Map.Entry) it.next()).getValue();
            if (c2350721GtH != null) {
                c2350721GtH.setSurfaceTextureListener(null);
            }
            UIUtils.detachFromParent(c2350721GtH);
        }
        ((HashMap) c1hsh.LIZIZ).clear();
        Iterator it2 = ((HashMap) c1hsh.LIZ).entrySet().iterator();
        while (it2.hasNext()) {
            ((C1HSJ) ((Map.Entry) it2.next()).getValue()).release();
        }
        ((HashMap) c1hsh.LIZ).clear();
    }

    public void setEnablePortraitFullScreen(boolean z) {
        this.enablePortraitFullScreen = z;
    }

    public void setVideoMethodOpt(boolean z) {
        this.mVideoMethodOpt = z;
    }

    public static VideoContext getVideoContext(Context context) {
        return Keeper.KEEPER.getVideoContext(context);
    }

    public void addOnScreenOrientationChangedListener(InterfaceC2362001HRj interfaceC2362001HRj) {
        if (interfaceC2362001HRj != null) {
            this.fullScreenOperator.addOnScreenOrientationChangedListener(interfaceC2362001HRj);
        }
    }

    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return keyEvent.dispatch(this, this.mKeyDispatchState, this);
    }

    public void prepare(PlayEntity playEntity) {
        this.videoPrepareManager.LIZIZ(playEntity, false);
    }

    public void releasePreparedVideoController(PlayEntity playEntity) {
        this.videoPrepareManager.LIZJ(playEntity);
    }

    public void removeOnScreenOrientationChangedListener(InterfaceC2362001HRj interfaceC2362001HRj) {
        if (interfaceC2362001HRj != null) {
            this.fullScreenOperator.removeOnScreenOrientationChangedListener(interfaceC2362001HRj);
        }
    }

    public void removePrepareLayerHostMediaLayout(LayerHostMediaLayout layerHostMediaLayout) {
        if (layerHostMediaLayout != null) {
            this.prepareLayerHostList.remove(layerHostMediaLayout);
        }
    }

    public void resumeVideoSnapshotInfo(C2362191HSc c2362191HSc) {
        LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
        if (layerHostMediaLayout != null) {
            layerHostMediaLayout.resumeVideoSnapshotInfo(c2362191HSc);
        }
    }

    public C2350721GtH retrievePreparedTextureVideoView(PlayEntity playEntity) {
        return this.videoPrepareManager.LIZLLL(playEntity);
    }

    public C1HSJ retrievePreparedVideoController(PlayEntity playEntity) {
        return this.videoPrepareManager.LJ(playEntity);
    }

    public void seekTo(long j) {
        LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
        if (layerHostMediaLayout != null) {
            layerHostMediaLayout.seekTo(j);
        }
    }

    public void setAsyncPosition(boolean z) {
        LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
        if (layerHostMediaLayout != null) {
            layerHostMediaLayout.setAsyncPosition(z);
        }
    }

    public void setAsyncRelease(boolean z) {
        LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
        if (layerHostMediaLayout != null) {
            layerHostMediaLayout.setAsyncRelease(z);
        }
    }

    public void setAutoChangeOrientation(boolean z) {
        this.fullScreenOperator.setCanChangeOrientation(z);
    }

    public void setAutoUpdateUiFlags(boolean z) {
        this.fullScreenOperator.setCanAutoUpdateUiFlags(z);
    }

    public void setHideHostWhenRelease(boolean z) {
        LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
        if (layerHostMediaLayout != null) {
            layerHostMediaLayout.setHideHostWhenRelease(z);
        }
    }

    public void setLoop(boolean z) {
        LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
        if (layerHostMediaLayout != null) {
            layerHostMediaLayout.setLoop(z);
        }
    }

    public void setMaxPrepareCount(int i) {
        this.videoPrepareManager.LJIIJ = i;
    }

    public void setMute(boolean z) {
        LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
        if (layerHostMediaLayout != null) {
            layerHostMediaLayout.setMute(z);
        }
    }

    public void setOrientationMaxOffsetDegree(int i) {
        this.fullScreenOperator.setOrientationMaxOffsetDegree(i);
    }

    public void setPlayBackParams(PlaybackParams playbackParams) {
        LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
        if (layerHostMediaLayout != null) {
            layerHostMediaLayout.setPlayBackParams(playbackParams);
        }
    }

    public void setPlaySettings(PlaySettings playSettings) {
        this.playSettings = playSettings;
        this.fullScreenOperator.setPlaySettings(playSettings);
    }

    public void setPortrait(boolean z) {
        this.fullScreenOperator.setPortrait(z);
    }

    public void setPreparePlayListener(IVideoPlayListener iVideoPlayListener) {
        this.videoPrepareManager.LJIIIIZZ = iVideoPlayListener;
    }

    public void setPreparePlayUrlConstructor(IPlayUrlConstructor iPlayUrlConstructor) {
        this.videoPrepareManager.LJII = iPlayUrlConstructor;
    }

    public void setPrepareTtvNetClient(TTVNetClient tTVNetClient) {
        this.videoPrepareManager.LJFF = tTVNetClient;
    }

    public void setPrepareVideoEngineFactory(IVideoEngineFactory iVideoEngineFactory) {
        this.videoPrepareManager.LJ = iVideoEngineFactory;
    }

    public void setPrepareVideoPlayConfiger(InterfaceC2362341HSr interfaceC2362341HSr) {
        this.videoPrepareManager.LJI = interfaceC2362341HSr;
    }

    public void setReleaseEngineEnabled(boolean z) {
        LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
        if (layerHostMediaLayout != null) {
            layerHostMediaLayout.setReleaseEngineEnabled(z);
        }
    }

    public void setRenderMode(int i) {
        LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
        if (layerHostMediaLayout != null) {
            layerHostMediaLayout.setRenderMode(i);
        }
    }

    public void setRotateEnabled(boolean z) {
        this.fullScreenOperator.setRotateEnabled(z);
    }

    public void setScreenOrientation(int i) {
        this.fullScreenOperator.setScreenOrientation(i);
    }

    public void setScreenOrientationChangeListener(InterfaceC2362081HRr interfaceC2362081HRr) {
        this.fullScreenOperator.setScreenOrientationChangeListener(interfaceC2362081HRr);
    }

    public void setStartTime(int i) {
        LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
        if (layerHostMediaLayout != null) {
            layerHostMediaLayout.setStartTime(i);
        }
    }

    public void setTextureLayout(int i) {
        setTextureLayout(i, null);
    }

    public void setTryToInterceptPlay(boolean z) {
        LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
        if (layerHostMediaLayout != null) {
            layerHostMediaLayout.setTryToInterceptPlay(z);
        }
    }

    public void setUseBlackCover(boolean z) {
        LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
        if (layerHostMediaLayout != null) {
            layerHostMediaLayout.setUseBlackCover(z);
        }
    }

    public void setVideoEngineFactory(IVideoEngineFactory iVideoEngineFactory) {
        LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
        if (layerHostMediaLayout != null) {
            layerHostMediaLayout.setVideoEngineFactory(iVideoEngineFactory);
        }
    }

    public void setZoomingEnabled(boolean z) {
        LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
        if (layerHostMediaLayout != null) {
            layerHostMediaLayout.setZoomingEnabled(z);
        }
    }

    public void unregisterVideoPlayListener(IVideoPlayListener iVideoPlayListener) {
        if (iVideoPlayListener != null) {
            this.videoPlayListeners.remove(iVideoPlayListener);
        }
    }

    public void addLayers(BaseVideoLayer... baseVideoLayerArr) {
        LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
        if (layerHostMediaLayout != null) {
            layerHostMediaLayout.a.addLayers(baseVideoLayerArr);
        }
    }

    public void addPrepareLayerHostMediaLayout(LayerHostMediaLayout layerHostMediaLayout) {
        if (layerHostMediaLayout != null && !this.prepareLayerHostList.contains(layerHostMediaLayout)) {
            this.prepareLayerHostList.add(layerHostMediaLayout);
        }
    }

    public void cleanSurfaceOnDetachIfUseSurfaceView(LayerHostMediaLayout layerHostMediaLayout) {
        if (layerHostMediaLayout != null && layerHostMediaLayout.isUseSurfaceView()) {
            layerHostMediaLayout.clearSurfaceIfSurfaceViewDetach();
        }
    }

    public void doTransferSurfaceTaskAfterCheck(Runnable runnable) {
        LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
        if (layerHostMediaLayout != null) {
            layerHostMediaLayout.LIZIZ(runnable);
        } else {
            runnable.run();
        }
    }

    public void getVideoFrame(C1HTI c1hti) {
        LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
        if (layerHostMediaLayout != null) {
            layerHostMediaLayout.getVideoFrame(c1hti);
        } else {
            c1hti.LIZ(null);
        }
    }

    public boolean isCurrentView(View view) {
        if (view != null && this.simpleMediaView == view) {
            return true;
        }
        return false;
    }

    public void observeKeyCode(int i) {
        this.keyCodes.add(Integer.valueOf(i));
    }

    public void onConfigurationChanged(Configuration configuration) {
        this.mOnExternalConfigurationChanged = true;
        this.fullScreenOperator.onConfigurationChanged(configuration);
    }

    public void onInternalConfigurationChanged(Configuration configuration) {
        if (!this.mOnExternalConfigurationChanged) {
            this.fullScreenOperator.onConfigurationChanged(configuration);
        }
    }

    public void registerVideoPlayListener(IVideoPlayListener iVideoPlayListener) {
        if (iVideoPlayListener != null && !this.videoPlayListeners.contains(iVideoPlayListener)) {
            this.videoPlayListeners.add(iVideoPlayListener);
        }
    }

    public void removeLayer(BaseVideoLayer baseVideoLayer) {
        LayerHostMediaLayout layerHostMediaLayout;
        if (baseVideoLayer != null && (layerHostMediaLayout = this.layerHostMediaLayout) != null) {
            layerHostMediaLayout.a.removeLayer(baseVideoLayer);
        }
    }

    public void setFullScreenRoot(ViewGroup viewGroup) {
        if (viewGroup != null && this.userFullScreenRoot != viewGroup) {
            this.userFullScreenRoot = viewGroup;
            this.fullScreenRoot = null;
        }
    }

    public void unregisterLifeCycleVideoHandler(Lifecycle lifecycle) {
        C1HSP c1hspRemove = this.lifeCycleVideoHandlerMap.remove(lifecycle);
        if (c1hspRemove != null) {
            lifecycle.removeObserver(c1hspRemove);
        }
    }

    public void addLayers(List<BaseVideoLayer> list) {
        LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
        if (layerHostMediaLayout != null) {
            layerHostMediaLayout.a.addLayers(list);
        }
    }

    public void exitFullScreen(boolean z) {
        if (!isMusic()) {
            this.fullScreenOperator.exitFullScreen(z);
        }
    }

    public int getCurrentPosition(boolean z) {
        LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
        if (layerHostMediaLayout == null) {
            return 0;
        }
        return layerHostMediaLayout.getCurrentPosition(z);
    }

    public BaseVideoLayer getLayer(int i) {
        LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
        if (layerHostMediaLayout == null) {
            return null;
        }
        ILayer layer = layerHostMediaLayout.a.getLayer(i);
        if (!(layer instanceof BaseVideoLayer)) {
            return null;
        }
        return (BaseVideoLayer) layer;
    }

    public boolean isCurrentSource(PlayEntity playEntity) {
        LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
        if (layerHostMediaLayout != null && playEntity != null && playEntity.equals(layerHostMediaLayout.getPlayEntity())) {
            return true;
        }
        return false;
    }

    public boolean notifyEvent(IVideoLayerEvent iVideoLayerEvent) {
        LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
        if (layerHostMediaLayout != null && !layerHostMediaLayout.isReleased()) {
            return this.layerHostMediaLayout.LJ(iVideoLayerEvent);
        }
        return false;
    }

    public void onFoldScreenConfigChange(boolean z) {
        setEnablePortraitFullScreen(!z);
        if (isFullScreen() && this.fullScreenOperator.getCurrentOrientation() == 1 && z) {
            exitFullScreen();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    public void onLifeCycleOnCreate(LifecycleOwner lifecycleOwner) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLifeCycleOnCreate owner:");
        sb.append(lifecycleOwner.getClass().getSimpleName());
        StringBuilderCache.release(sb);
        addOrientationDetectionViewIfNull();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    public void onLifeCycleOnStart(LifecycleOwner lifecycleOwner) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLifeCycleOnStart owner:");
        sb.append(lifecycleOwner.getClass().getSimpleName());
        StringBuilderCache.release(sb);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public void onLifeCycleOnStop(LifecycleOwner lifecycleOwner) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLifeCycleOnStop owner:");
        sb.append(lifecycleOwner.getClass().getSimpleName());
        StringBuilderCache.release(sb);
        releaseAllPreparedVideoControllers();
    }

    public void removeLayer(int i) {
        LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
        if (layerHostMediaLayout != null) {
            layerHostMediaLayout.a.removeLayer(i);
        }
    }

    public void setSimpleMediaView(SimpleMediaView simpleMediaView) {
        Integer numValueOf;
        this.simpleMediaView = simpleMediaView;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setSimpleMediaView hash:");
        if (simpleMediaView != null) {
            numValueOf = Integer.valueOf(simpleMediaView.hashCode());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        StringBuilderCache.release(sb);
    }

    private View findHelpViewFromContentView(ViewGroup viewGroup) {
        if (viewGroup == null) {
            return null;
        }
        for (int i = 0; i < viewGroup.getChildCount(); i++) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt != null && com.ss.android.ugc.aweme.R.id._4lg_res_0x7f0ac677 == viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getId() && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof C2330271G3i)) {
                return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt;
            }
        }
        return null;
    }

    private ViewGroup getFullScreenRoot(Context context) {
        FrameLayout frameLayout = this.fullScreenRoot;
        if (frameLayout == null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            if (this.userFullScreenRoot == null) {
                Activity activityLIZ = C21600619Yr.LIZ(context);
                if (activityLIZ == null) {
                    return null;
                }
                this.userFullScreenRoot = (ViewGroup) activityLIZ.findViewById(R.id.content);
            }
            ViewGroup viewGroup = this.userFullScreenRoot;
            if (viewGroup != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, com.ss.android.ugc.aweme.R.id._4lf_res_0x7f0ac676);
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof FrameLayout) {
                FrameLayout frameLayout2 = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                this.fullScreenRoot = frameLayout2;
                return frameLayout2;
            }
            FrameLayout frameLayout3 = new FrameLayout(context);
            this.fullScreenRoot = frameLayout3;
            android_widget_FrameLayout_fork_by_sceneContext_setId(frameLayout3, com.ss.android.ugc.aweme.R.id._4lf_res_0x7f0ac676);
            return this.fullScreenRoot;
        }
        return frameLayout;
    }

    public void cleanUp(Lifecycle lifecycle) {
        LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
        if (layerHostMediaLayout != null && layerHostMediaLayout.getObservedLifecycle() == lifecycle) {
            this.layerHostMediaLayout.LJFF();
            this.layerHostMediaLayout.release();
            this.layerHostMediaLayout = null;
            this.simpleMediaView = null;
        }
        for (int size = this.prepareLayerHostList.size() - 1; size >= 0; size--) {
            LayerHostMediaLayout layerHostMediaLayout2 = this.prepareLayerHostList.get(size);
            if (layerHostMediaLayout2.getObservedLifecycle() == lifecycle) {
                layerHostMediaLayout2.LJFF();
                layerHostMediaLayout2.release();
                this.prepareLayerHostList.remove(layerHostMediaLayout2);
            }
        }
    }

    public void dismissSurfaceCoverFrameIfUseSurfaceView(boolean z) {
        LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
        if (layerHostMediaLayout != null && layerHostMediaLayout.isUseSurfaceView()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("dismiss surface capture view. post = ");
            sb.append(z);
            StringBuilderCache.release(sb);
            if (z) {
                TimonTransmit.android_view_View_postDelayed(this.layerHostMediaLayout, new Runnable() { // from class: X.1HSB
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        LayerHostMediaLayout layerHostMediaLayout2 = this.a.layerHostMediaLayout;
                        if (layerHostMediaLayout2 != null) {
                            layerHostMediaLayout2.dismissCaptureFrameView();
                        }
                    }
                }, sSurfaceViewDismissCoverInterval);
            } else {
                this.layerHostMediaLayout.dismissCaptureFrameView();
            }
        }
    }

    public boolean isPrepared(String str) {
        for (PlayEntity playEntity : this.videoPrepareManager.LIZJ) {
            if (playEntity != null && !TextUtils.isEmpty(str) && str.equals(playEntity.getVideoId())) {
                return true;
            }
        }
        return false;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onLifeCycleOnDestroy(LifecycleOwner lifecycleOwner) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLifeCycleOnDestroy owner:");
        sb.append(lifecycleOwner.getClass().getSimpleName());
        StringBuilderCache.release(sb);
        Lifecycle lifecycle = lifecycleOwner.getLifecycle();
        Keeper.KEEPER.onActDestroy(this.context, this);
        releaseAllPreparedVideoControllers();
        lifecycle.removeObserver(this);
    }

    public void onWindowFocusChanged(boolean z) {
        Iterator<Map.Entry<Lifecycle, C1HSP>> it = this.lifeCycleVideoHandlerMap.entrySet().iterator();
        while (it.hasNext()) {
            C1HSP value = it.next().getValue();
            if (value != null) {
                value.onWindowFocusChanged(this, z);
            }
        }
        notifyEvent(new CommonLayerEvent() { // from class: X.1HTG
        });
    }

    private void detachFromParent(View view) {
        if (view != null && view.getParent() != null) {
            ViewParent parent = view.getParent();
            if (!(parent instanceof ViewGroup)) {
                return;
            }
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, view);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.videoshop.con5.VideoContext", "detachFromParent", "java/lang/Exception", ProfileManager.VERSION);
                try {
                    for (StackTraceElement stackTraceElement : ThreadMethodProxy.currentThread().getStackTrace()) {
                        stackTraceElement.getClassName();
                        stackTraceElement.getMethodName();
                        stackTraceElement.getFileName();
                        stackTraceElement.getLineNumber();
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.videoshop.con5.VideoContext", "detachFromParent", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                }
            }
        }
    }

    public void attachMediaView(SimpleMediaView simpleMediaView) {
        if (simpleMediaView != null && simpleMediaView.getObservedLifecycle() == getCurrentLifecycle()) {
            SimpleMediaView simpleMediaView2 = this.simpleMediaView;
            if (simpleMediaView2 == null || simpleMediaView2.isInList()) {
                if (isCurrentSource(simpleMediaView.getPlayEntity())) {
                    updateSimpleMediaView(simpleMediaView);
                    QmiHandler.removeCallbacksAndMessages2(this.handler, null);
                    this.handler.sendMessage(this.handler.obtainMessage(101, simpleMediaView));
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("send MSG_DISPATCH_ATTACH simpleMediaView:");
                    sb.append(simpleMediaView.hashCode());
                    StringBuilderCache.release(sb);
                    return;
                }
                if (!isHalfScreen() || !isCurrentView(simpleMediaView)) {
                    return;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("send 0 MSG_DISPATCH_DETACH simpleMediaView:");
                sb2.append(simpleMediaView.hashCode());
                StringBuilderCache.release(sb2);
                this.handler.sendMessage(this.handler.obtainMessage(100, simpleMediaView));
            }
        }
    }

    public void detachMediaView(SimpleMediaView simpleMediaView) {
        if (simpleMediaView != null && simpleMediaView.isInList()) {
            if (isHalfScreen() || isExitingFullScreen()) {
                if ((!isCurrentView(simpleMediaView) || !isCurrentSource(simpleMediaView.getPlayEntity())) && simpleMediaView.isReleased()) {
                    this.handler.sendMessage(this.handler.obtainMessage(102, simpleMediaView));
                    return;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("send 200 MSG_DISPATCH_DETACH simpleMediaView:");
                sb.append(simpleMediaView.hashCode());
                StringBuilderCache.release(sb);
                this.handler.sendMessage(this.handler.obtainMessage(100, simpleMediaView));
            }
        }
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public void handleMsg(Message message) {
        int i = message.what;
        if (i == 100) {
            SimpleMediaView simpleMediaView = (SimpleMediaView) message.obj;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("MSG_DISPATCH_DETACH simpleMediaView:");
            sb.append(simpleMediaView.hashCode());
            StringBuilderCache.release(sb);
            AttachListener attachListener = simpleMediaView.getAttachListener();
            if (attachListener != null) {
                attachListener.detachCurrent(simpleMediaView);
                return;
            }
            return;
        }
        if (i == 101) {
            SimpleMediaView simpleMediaView2 = (SimpleMediaView) message.obj;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("MSG_DISPATCH_ATTACH simpleMediaView:");
            sb2.append(simpleMediaView2.hashCode());
            StringBuilderCache.release(sb2);
            AttachListener attachListener2 = simpleMediaView2.getAttachListener();
            if (attachListener2 == null) {
                return;
            }
            attachListener2.attachCurrent(simpleMediaView2);
            return;
        }
        if (i != 102) {
            return;
        }
        this.videoPrepareManager.LIZJ(((SimpleMediaView) message.obj).getPlayEntity());
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public void onLifeCycleOnPause(LifecycleOwner lifecycleOwner) {
        MediaSession mediaSession;
        C2231601CFv c2231601CFv;
        WeakReference<VideoContext> weakReference;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLifeCycleOnPause owner:");
        sb.append(lifecycleOwner.getClass().getSimpleName());
        StringBuilderCache.release(sb);
        if (this.mVideoMethodOpt) {
            if (this.headsetHelperOpt != null && VideoShop.isHeadsetButtonEnable() && (weakReference = (c2231601CFv = this.headsetHelperOpt).LIZLLL) != null && weakReference.get() == this) {
                c2231601CFv.LIZLLL = null;
                return;
            }
            return;
        }
        if (this.headsetHelper == null || !VideoShop.isHeadsetButtonEnable()) {
            return;
        }
        C2231611CFw c2231611CFw = this.headsetHelper;
        if (!c2231611CFw.LIZLLL || (mediaSession = c2231611CFw.LIZ) == null) {
            return;
        }
        mediaSession.release();
        c2231611CFw.LIZ = null;
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public void onLifeCycleOnResume(LifecycleOwner lifecycleOwner) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLifeCycleOnResume owner:");
        sb.append(lifecycleOwner.getClass().getSimpleName());
        StringBuilderCache.release(sb);
        addOrientationDetectionViewIfNull();
        if (isFullScreen()) {
            this.fullScreenOperator.enterFullScreenHideNavigation();
        }
        Keeper.KEEPER.onActResume(this);
        if (this.mVideoMethodOpt) {
            if (this.headsetHelperOpt != null && VideoShop.isHeadsetButtonEnable()) {
                this.headsetHelperOpt.LIZ(this);
                return;
            }
            return;
        }
        if (this.headsetHelper == null || !VideoShop.isHeadsetButtonEnable()) {
            return;
        }
        C2231611CFw c2231611CFw = this.headsetHelper;
        if (!c2231611CFw.LIZLLL) {
            return;
        }
        c2231611CFw.LIZ();
    }

    public void setLayerHostMediaLayout(LayerHostMediaLayout layerHostMediaLayout) {
        int iHashCode;
        String videoId;
        dismissVideoViewIfUseSurfaceView();
        this.layerHostMediaLayout = layerHostMediaLayout;
        this.prepareLayerHostList.remove(layerHostMediaLayout);
        if (layerHostMediaLayout != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setLayerHostMediaLayout parent hash:");
            if (layerHostMediaLayout.getParent() != null) {
                iHashCode = layerHostMediaLayout.getParent().hashCode();
            } else {
                iHashCode = -1;
            }
            sb.append(iHashCode);
            sb.append(" entity vid:");
            if (layerHostMediaLayout.getPlayEntity() != null) {
                videoId = layerHostMediaLayout.getPlayEntity().getVideoId();
            } else {
                videoId = null;
            }
            sb.append(videoId);
            StringBuilderCache.release(sb);
        }
        if (this.simpleMediaView == null && layerHostMediaLayout != null) {
            this.simpleMediaView = layerHostMediaLayout.getParentView();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("setLayerHostMediaLayout set simpleMediaView:");
            sb2.append(this.simpleMediaView);
            StringBuilderCache.release(sb2);
        }
    }

    public void updateSimpleMediaView(SimpleMediaView simpleMediaView) {
        Integer numValueOf;
        LayerHostMediaLayout layerHostMediaLayout;
        if (simpleMediaView != null && this.simpleMediaView != simpleMediaView && (layerHostMediaLayout = this.layerHostMediaLayout) != null) {
            ViewParent parent = layerHostMediaLayout.getParent();
            if (parent instanceof SimpleMediaView) {
                ((SimpleMediaView) parent).detachLayerHostLayout();
                simpleMediaView.attachLayerHostLayout(this.layerHostMediaLayout);
                if (!isReleased()) {
                    UIUtils.setViewVisibility(simpleMediaView, 0);
                }
            }
        }
        this.simpleMediaView = simpleMediaView;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateSimpleMediaView hash:");
        if (simpleMediaView != null) {
            numValueOf = Integer.valueOf(simpleMediaView.hashCode());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public VideoContext(Context context) {
        WeakHandler weakHandler = new WeakHandler(this);
        QmiHandler.setName2(weakHandler, "VideoContext_<init>_handler");
        this.handler = weakHandler;
        this.location = new int[2];
        this.enablePortraitFullScreen = false;
        this.videoPrepareManager = new C1HSH();
        this.mVideoMethodOpt = false;
        this.headsetHelperOpt = null;
        this.mOnExternalConfigurationChanged = false;
        this.keepScreenOnStatus = new TreeSet();
        this.mKeyDispatchState = new KeyEvent.DispatcherState();
        this.context = context;
        FullScreenOperator fullScreenOperator = new FullScreenOperator(context);
        this.fullScreenOperator = fullScreenOperator;
        fullScreenOperator.setFullScreenMsgInterval(sFullscreenOperatorInterval);
        this.fullScreenOperator.setFullScreenListener(this);
        this.fullScreenOperator.setVideoContext(this);
        this.lifeCycleVideoHandlerMap = new ConcurrentHashMap();
        this.videoPlayListeners = new CopyOnWriteArrayList();
        ensureScreenParams();
        try {
            ((LifecycleOwner) context).getLifecycle().addObserver(this);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.videoshop.con5.VideoContext", "<i", "java/lang/Exception", ProfileManager.VERSION);
        }
        this.keyCodes = new TreeSet<>();
        this.prepareLayerHostList = new ArrayList();
        this.videoPrepareManager.LJIIIZ = this;
        if (C2231601CFv.LJFF == null) {
            synchronized (C2231601CFv.class) {
                if (C2231601CFv.LJFF == null) {
                    C2231601CFv.LJFF = new C2231601CFv();
                }
            }
        }
        this.headsetHelperOpt = C2231601CFv.LJFF;
        this.headsetHelper = new C2231611CFw(context, this);
    }

    public Bitmap getVideoFrame(Bitmap bitmap) {
        LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
        if (layerHostMediaLayout != null) {
            return layerHostMediaLayout.getVideoFrame(bitmap);
        }
        return null;
    }

    public void setResolution(Resolution resolution, boolean z) {
        LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
        if (layerHostMediaLayout != null) {
            layerHostMediaLayout.setResolution(resolution, z);
        }
    }

    public void setVolume(float f, float f2) {
        LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
        if (layerHostMediaLayout != null) {
            layerHostMediaLayout.setVolume(f, f2);
        }
    }

    public void prepare(PlayEntity playEntity, boolean z) {
        this.videoPrepareManager.LIZIZ(playEntity, z);
    }

    public void registerLifeCycleVideoHandler(Lifecycle lifecycle, C1HSY c1hsy) {
        if (lifecycle != null && c1hsy != null) {
            this.lifeCycleVideoHandlerMap.put(lifecycle, new C1HSP(lifecycle, c1hsy, this));
        }
    }

    public void setResolution(int i, boolean z) {
        setResolution(C0IPA.LIZ(C0IPA.LIZIZ(i)), z);
    }

    public void setTextureLayout(int i, C1HTO c1hto) {
        LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
        if (layerHostMediaLayout != null) {
            layerHostMediaLayout.setTextureLayout(i, c1hto);
        }
    }

    public void getVideoFrame(C1HTI c1hti, Bitmap bitmap) {
        LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
        if (layerHostMediaLayout != null) {
            layerHostMediaLayout.getVideoFrame(c1hti, bitmap);
        } else {
            c1hti.LIZ(null);
        }
    }

    @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IFullScreenChangeListener
    public void handleOtherSensorRotateAnyway(boolean z, int i) {
        Iterator<IVideoPlayListener> it = this.videoPlayListeners.iterator();
        while (it.hasNext()) {
            it.next().handleOtherSensorRotateAnyway(z, i);
        }
    }

    @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
    public void onBufferEnd(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
        Iterator<IVideoPlayListener> it = this.videoPlayListeners.iterator();
        while (it.hasNext()) {
            it.next().onBufferEnd(videoStateInquirer, playEntity);
        }
    }

    @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
    public void onBufferStart(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
        Iterator<IVideoPlayListener> it = this.videoPlayListeners.iterator();
        while (it.hasNext()) {
            it.next().onBufferStart(videoStateInquirer, playEntity);
        }
    }

    @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
    public void onFirstPlayStart(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
        Iterator<IVideoPlayListener> it = this.videoPlayListeners.iterator();
        while (it.hasNext()) {
            it.next().onFirstPlayStart(videoStateInquirer, playEntity);
        }
    }

    @Override // android.view.KeyEvent.Callback
    public boolean onKeyDown(int i, KeyEvent keyEvent) {
        if (i == 4) {
            keyEvent.startTracking();
            return true;
        }
        LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
        if (layerHostMediaLayout != null) {
            return layerHostMediaLayout.LJ(new CommonLayerEvent(308, Integer.valueOf(i)));
        }
        return false;
    }

    @Override // android.view.KeyEvent.Callback
    public boolean onKeyLongPress(int i, KeyEvent keyEvent) {
        LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
        if (layerHostMediaLayout != null) {
            layerHostMediaLayout.LJ(new CommonLayerEvent(310, Integer.valueOf(i)));
            return false;
        }
        return false;
    }

    @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
    public void onPreRenderStart(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
        Iterator<IVideoPlayListener> it = this.videoPlayListeners.iterator();
        while (it.hasNext()) {
            it.next().onPreRenderStart(videoStateInquirer, playEntity);
        }
    }

    @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
    public void onPrepare(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
        Iterator<IVideoPlayListener> it = this.videoPlayListeners.iterator();
        while (it.hasNext()) {
            it.next().onPrepare(videoStateInquirer, playEntity);
        }
    }

    @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
    public void onPrepared(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
        Iterator<IVideoPlayListener> it = this.videoPlayListeners.iterator();
        while (it.hasNext()) {
            it.next().onPrepared(videoStateInquirer, playEntity);
        }
    }

    @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
    public void onRenderStart(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
        if (isFullScreen()) {
            addOrientationDetectionViewIfNull();
        }
        Iterator<IVideoPlayListener> it = this.videoPlayListeners.iterator();
        while (it.hasNext()) {
            it.next().onRenderStart(videoStateInquirer, playEntity);
        }
    }

    @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
    public void onVideoCompleted(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
        if (isAbandonAudioFocusWhenComplete()) {
            stopVideoAudioFocusController();
        }
        Iterator<IVideoPlayListener> it = this.videoPlayListeners.iterator();
        while (it.hasNext()) {
            it.next().onVideoCompleted(videoStateInquirer, playEntity);
        }
    }

    @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
    public void onVideoPreCompleted(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
        Iterator<IVideoPlayListener> it = this.videoPlayListeners.iterator();
        while (it.hasNext()) {
            it.next().onVideoPreCompleted(videoStateInquirer, playEntity);
        }
    }

    @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
    public void onVideoReplay(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
        Iterator<IVideoPlayListener> it = this.videoPlayListeners.iterator();
        while (it.hasNext()) {
            it.next().onVideoReplay(videoStateInquirer, playEntity);
        }
    }

    @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
    public void onVideoRetry(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
        Iterator<IVideoPlayListener> it = this.videoPlayListeners.iterator();
        while (it.hasNext()) {
            it.next().onVideoRetry(videoStateInquirer, playEntity);
        }
    }

    public void setPrepareEngineOption(PlayEntity playEntity, C21412818kF c21412818kF) {
        C1HSJ c1hsj = (C1HSJ) ((HashMap) this.videoPrepareManager.LIZ).get(playEntity);
        if (c1hsj != null && c21412818kF != null) {
            c1hsj.setEngineOption(0, null);
        }
    }

    public boolean notifyEvent(Lifecycle lifecycle, IVideoLayerEvent iVideoLayerEvent) {
        LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
        if (layerHostMediaLayout != null && !layerHostMediaLayout.isReleased() && this.layerHostMediaLayout.getObservedLifecycle() == lifecycle) {
            return this.layerHostMediaLayout.LJ(iVideoLayerEvent);
        }
        return false;
    }

    @Override // android.view.KeyEvent.Callback
    public boolean onKeyUp(int i, KeyEvent keyEvent) {
        if (isFullScreen()) {
            if (i == 4 && keyEvent.isTracking() && !keyEvent.isCanceled()) {
                if (onBackPressedWhenFullScreen()) {
                    return true;
                }
                return false;
            }
            LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
            if (layerHostMediaLayout != null) {
                return layerHostMediaLayout.LJ(new CommonLayerEvent(309, Integer.valueOf(i)));
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
    public void onVideoPause(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
        C2231611CFw c2231611CFw;
        C0H0O c0h0o;
        if (isAbandonAudioFocusWhenPause()) {
            stopVideoAudioFocusController();
        }
        if (!this.mVideoMethodOpt && this.headsetHelper != null && VideoShop.isHeadsetButtonEnable() && (c0h0o = (c2231611CFw = this.headsetHelper).LJ) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_unregisterReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_unregisterReceiver(c2231611CFw.LIZIZ, c0h0o);
            c2231611CFw.LJ = null;
        }
        Iterator<IVideoPlayListener> it = this.videoPlayListeners.iterator();
        while (it.hasNext()) {
            it.next().onVideoPause(videoStateInquirer, playEntity);
        }
    }

    @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
    public void onVideoPreRelease(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
        stopTrackOrientation();
        stopVideoAudioFocusController();
        C0HD9 c0hd9 = this.videoScreenStateController;
        if (c0hd9 != null) {
            c0hd9.getClass();
        }
        Iterator<IVideoPlayListener> it = this.videoPlayListeners.iterator();
        while (it.hasNext()) {
            it.next().onVideoPreRelease(videoStateInquirer, playEntity);
        }
    }

    public void setKeepScreenOn(int i, boolean z) {
        addOrientationDetectionViewIfNull();
        if (this.helperView != null) {
            if (z) {
                this.keepScreenOnStatus.add(Integer.valueOf(i));
            } else {
                this.keepScreenOnStatus.remove(Integer.valueOf(i));
            }
            this.helperView.setKeepScreenOn(!this.keepScreenOnStatus.isEmpty());
        }
    }

    @Override // com.ss.android.videoshop.api.IVideoContext
    public Bitmap getVideoFrame(int i, int i2) {
        LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
        if (layerHostMediaLayout != null) {
            return layerHostMediaLayout.getVideoFrame(i, i2);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0024  */
    @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onEngineInitPlay(com.ss.android.videoshop.api.VideoStateInquirer r9, com.ss.android.videoshop.entity.PlayEntity r10) {
        /*
            r8 = this;
            X.0HD9 r7 = r8.videoScreenStateController
            r5 = 1
            if (r7 == 0) goto L2a
            r6 = 0
            android.os.PowerManager r0 = r7.LIZJ     // Catch: java.lang.Exception -> L11
            if (r0 == 0) goto L1e
            boolean r0 = r0.isInteractive()     // Catch: java.lang.Exception -> L11
            if (r0 == 0) goto L25
            goto L1e
        L11:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.videoshop.kits.autopause.VideoScreenStateController"
            java.lang.String r2 = "isscro"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            goto L25
        L1e:
            boolean r0 = r7.LIZIZ()
            if (r0 == 0) goto L25
            r6 = 1
        L25:
            r7.LJ = r6
            r7.LIZJ()
        L2a:
            r8.addOrientationDetectionViewIfNull()
            r8.startTrackOrientation()
            boolean r0 = r8.isFullScreen()
            if (r0 == 0) goto L39
            r8.addOrientationDetectionViewIfNull()
        L39:
            boolean r0 = r8.mVideoMethodOpt
            if (r0 == 0) goto L62
            X.1CFv r0 = r8.headsetHelperOpt
            if (r0 == 0) goto L4c
            boolean r0 = com.ss.android.videoshop.api.VideoShop.isHeadsetButtonEnable()
            if (r0 == 0) goto L4c
            X.1CFv r0 = r8.headsetHelperOpt
            r0.LIZ(r8)
        L4c:
            java.util.List<com.ss.android.videoshop.api.IVideoPlayListener> r0 = r8.videoPlayListeners
            java.util.Iterator r1 = r0.iterator()
        L52:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L78
            java.lang.Object r0 = r1.next()
            com.ss.android.videoshop.api.IVideoEngineStateListener r0 = (com.ss.android.videoshop.api.IVideoEngineStateListener) r0
            r0.onEngineInitPlay(r9, r10)
            goto L52
        L62:
            X.1CFw r0 = r8.headsetHelper
            if (r0 == 0) goto L4c
            boolean r0 = com.ss.android.videoshop.api.VideoShop.isHeadsetButtonEnable()
            if (r0 == 0) goto L4c
            X.1CFw r1 = r8.headsetHelper
            boolean r0 = r1.LIZLLL
            if (r0 != 0) goto L4c
            r1.LIZ()
            r1.LIZLLL = r5
            goto L4c
        L78:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.videoshop.context.VideoContext.onEngineInitPlay(com.ss.android.videoshop.api.VideoStateInquirer, com.ss.android.videoshop.entity.PlayEntity):void");
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [X.0H0O, android.content.BroadcastReceiver] */
    @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
    public void onVideoPlay(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
        if (!this.mVideoMethodOpt && this.headsetHelper != null && VideoShop.isHeadsetButtonEnable()) {
            final C2231611CFw c2231611CFw = this.headsetHelper;
            c2231611CFw.getClass();
            IntentFilter intentFilter = new IntentFilter("android.media.AUDIO_BECOMING_NOISY");
            ?? r1 = new BroadcastReceiver() { // from class: X.0H0O
                public AsyncContext _async_context;

                @Override // android.content.BroadcastReceiver
                public final void onReceive(Context context, Intent intent) {
                    boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                    try {
                        LIZ(intent);
                    } finally {
                        CallbackContextCarrier.restore(zReplay);
                    }
                }

                public final void LIZ(Intent intent) {
                    AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
                    LocationManagerLancet.dealWithLocationEnableChanged(intent);
                    if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                        PlayerJatoHelper.onReceiverReceive();
                    }
                    if ("android.media.AUDIO_BECOMING_NOISY".equals(intent.getAction())) {
                        c2231611CFw.LIZJ.pause();
                    }
                }
            };
            c2231611CFw.LJ = r1;
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(c2231611CFw.LIZIZ, r1, intentFilter);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.videoshop.hea23.HeadsetHelper", "registerBecomingNoisyReceiver", "java/lang/Exception", ProfileManager.VERSION);
                c2231611CFw.LJ = null;
            }
        }
        Iterator<IVideoPlayListener> it = this.videoPlayListeners.iterator();
        while (it.hasNext()) {
            it.next().onVideoPlay(videoStateInquirer, playEntity);
        }
    }

    @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
    public void onVideoReleased(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
        C2231601CFv c2231601CFv;
        WeakReference<VideoContext> weakReference;
        if (this.mVideoMethodOpt) {
            if (this.headsetHelperOpt != null && VideoShop.isHeadsetButtonEnable() && (weakReference = (c2231601CFv = this.headsetHelperOpt).LIZLLL) != null && weakReference.get() == this) {
                c2231601CFv.LIZLLL = null;
            }
        } else if (this.headsetHelper != null && VideoShop.isHeadsetButtonEnable()) {
            C2231611CFw c2231611CFw = this.headsetHelper;
            if (c2231611CFw.LIZLLL) {
                MediaSession mediaSession = c2231611CFw.LIZ;
                if (mediaSession != null) {
                    mediaSession.release();
                    c2231611CFw.LIZ = null;
                }
                c2231611CFw.LIZLLL = false;
            }
            C2231611CFw c2231611CFw2 = this.headsetHelper;
            C0H0O c0h0o = c2231611CFw2.LJ;
            if (c0h0o != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_unregisterReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_unregisterReceiver(c2231611CFw2.LIZIZ, c0h0o);
                c2231611CFw2.LJ = null;
            }
        }
        Iterator<IVideoPlayListener> it = this.videoPlayListeners.iterator();
        while (it.hasNext()) {
            it.next().onVideoReleased(videoStateInquirer, playEntity);
        }
    }

    public void releasePreparedIfResolutionNotMatch(PlayEntity playEntity, Resolution resolution) {
        VideoInfo videoInfoLIZ;
        C1HSH c1hsh = this.videoPrepareManager;
        C1HSJ c1hsj = (C1HSJ) ((HashMap) c1hsh.LIZ).get(playEntity);
        if (c1hsj != null) {
            VideoModel videoModel = c1hsj.getVideoModel();
            if (resolution == Resolution.Auto && videoModel != null && videoModel.isDashSource()) {
                if (c1hsj.getResolution() != resolution) {
                    c1hsh.LIZJ(playEntity);
                }
            } else {
                if (c1hsh.LJI == null || videoModel == null || (videoInfoLIZ = c1hsh.LIZ(c1hsj.getVideoStateInquirer(), videoModel, playEntity)) == null || videoInfoLIZ.getResolution() == c1hsj.getResolution()) {
                    return;
                }
                c1hsh.LIZJ(playEntity);
            }
        }
    }

    @Override // com.ss.android.videoshop.api.IVideoContext
    public Bitmap getVideoFrameMax(int i, int i2, boolean z) {
        LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
        if (layerHostMediaLayout != null) {
            return layerHostMediaLayout.getVideoFrameMax(i, i2, z);
        }
        return null;
    }

    @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
    public void onBufferCount(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, int i) {
        Iterator<IVideoPlayListener> it = this.videoPlayListeners.iterator();
        while (it.hasNext()) {
            it.next().onBufferCount(videoStateInquirer, playEntity, i);
        }
    }

    @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
    public void onBufferingUpdate(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, int i) {
        Iterator<IVideoPlayListener> it = this.videoPlayListeners.iterator();
        while (it.hasNext()) {
            it.next().onBufferingUpdate(videoStateInquirer, playEntity, i);
        }
    }

    @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
    public void onError(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, Error error) {
        Iterator<IVideoPlayListener> it = this.videoPlayListeners.iterator();
        while (it.hasNext()) {
            it.next().onError(videoStateInquirer, playEntity, error);
        }
    }

    @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoPlayListener
    public boolean onExecCommand(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, IVideoLayerCommand iVideoLayerCommand) {
        while (true) {
            boolean z = false;
            for (IVideoPlayListener iVideoPlayListener : this.videoPlayListeners) {
                if (z || iVideoPlayListener.onExecCommand(videoStateInquirer, playEntity, iVideoLayerCommand)) {
                    z = true;
                }
            }
            return z;
        }
    }

    @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
    public void onFetchVideoModel(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, boolean z) {
        Iterator<IVideoPlayListener> it = this.videoPlayListeners.iterator();
        while (it.hasNext()) {
            it.next().onFetchVideoModel(videoStateInquirer, playEntity, z);
        }
    }

    @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
    public void onLoadStateChanged(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, int i) {
        Iterator<IVideoPlayListener> it = this.videoPlayListeners.iterator();
        while (it.hasNext()) {
            it.next().onLoadStateChanged(videoStateInquirer, playEntity, i);
        }
    }

    @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
    public void onPlaybackStateChanged(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, int i) {
        Iterator<IVideoPlayListener> it = this.videoPlayListeners.iterator();
        while (it.hasNext()) {
            it.next().onPlaybackStateChanged(videoStateInquirer, playEntity, i);
        }
    }

    @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
    public void onPreVideoSeek(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, long j) {
        Iterator<IVideoPlayListener> it = this.videoPlayListeners.iterator();
        while (it.hasNext()) {
            it.next().onPreVideoSeek(videoStateInquirer, playEntity, j);
        }
    }

    @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
    public void onRenderSeekComplete(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, boolean z) {
        Iterator<IVideoPlayListener> it = this.videoPlayListeners.iterator();
        while (it.hasNext()) {
            it.next().onRenderSeekComplete(videoStateInquirer, playEntity, z);
        }
    }

    @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
    public void onStreamChanged(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, int i) {
        Iterator<IVideoPlayListener> it = this.videoPlayListeners.iterator();
        while (it.hasNext()) {
            it.next().onStreamChanged(videoStateInquirer, playEntity, i);
        }
    }

    @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
    public void onVideoEngineInfos(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, VideoEngineInfos videoEngineInfos) {
        Iterator<IVideoPlayListener> it = this.videoPlayListeners.iterator();
        while (it.hasNext()) {
            it.next().onVideoEngineInfos(videoStateInquirer, playEntity, videoEngineInfos);
        }
    }

    @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
    public void onVideoSeekComplete(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, boolean z) {
        Iterator<IVideoPlayListener> it = this.videoPlayListeners.iterator();
        while (it.hasNext()) {
            it.next().onVideoSeekComplete(videoStateInquirer, playEntity, z);
        }
    }

    @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
    public void onVideoSeekStart(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, long j) {
        Iterator<IVideoPlayListener> it = this.videoPlayListeners.iterator();
        while (it.hasNext()) {
            it.next().onVideoSeekStart(videoStateInquirer, playEntity, j);
        }
    }

    @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
    public void onVideoStatusException(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, int i) {
        Iterator<IVideoPlayListener> it = this.videoPlayListeners.iterator();
        while (it.hasNext()) {
            it.next().onVideoStatusException(videoStateInquirer, playEntity, i);
        }
    }

    @Override // com.ss.android.videoshop.api.IVideoContext
    public void getVideoFrame(C1HTI c1hti, int i, int i2) {
        LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
        if (layerHostMediaLayout != null) {
            layerHostMediaLayout.getVideoFrame(c1hti, i, i2);
        } else {
            c1hti.LIZ(null);
        }
    }

    @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
    public void onEnginePlayStart(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, int i) {
        if (!isNoAudioFocusWhenMute() || !playEntity.getPlaySettings().isMute()) {
            startVideoAudioFocusController();
        }
        Iterator<IVideoPlayListener> it = this.videoPlayListeners.iterator();
        while (it.hasNext()) {
            it.next().onEnginePlayStart(videoStateInquirer, playEntity, i);
        }
    }

    @Override // X.InterfaceC2362071HRq
    public boolean onInterceptFullScreen(boolean z, int i, boolean z2) {
        Iterator<Map.Entry<Lifecycle, C1HSP>> it = this.lifeCycleVideoHandlerMap.entrySet().iterator();
        while (it.hasNext()) {
            C1HSP value = it.next().getValue();
            if (value != null && value.onInterceptFullScreen(z, i, z2)) {
                return true;
            }
        }
        LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
        if (layerHostMediaLayout == null) {
            return false;
        }
        Iterator<IVideoPlayListener> it2 = this.videoPlayListeners.iterator();
        while (it2.hasNext()) {
            if (it2.next().onInterceptFullScreen(layerHostMediaLayout.getVideoStateInquirer(), layerHostMediaLayout.getPlayEntity(), z, i, z2)) {
                return true;
            }
        }
        return false;
    }

    public void releasePreparedIfQualityNotMatch(PlayEntity playEntity, String str, boolean z) {
        VideoModel videoModel;
        VideoInfo videoInfoLIZ;
        C1HSH c1hsh = this.videoPrepareManager;
        C1HSJ c1hsj = (C1HSJ) ((HashMap) c1hsh.LIZ).get(playEntity);
        if (c1hsj != null) {
            if (z && !c1hsj.isCurrentAutoQuality()) {
                c1hsh.LIZJ(playEntity);
                return;
            }
            if (c1hsh.LJI == null || (videoModel = c1hsj.getVideoModel()) == null || (videoInfoLIZ = c1hsh.LIZ(c1hsj.getVideoStateInquirer(), videoModel, playEntity)) == null || TextUtils.isEmpty(videoInfoLIZ.getValueStr(32)) || videoInfoLIZ.getValueStr(32).equals(c1hsj.getCurrentQualityDesc())) {
                return;
            }
            c1hsh.LIZJ(playEntity);
        }
    }

    @Override // com.ss.android.videoshop.api.IVideoContext
    public void getVideoFrameMax(C1HTI c1hti, int i, int i2, boolean z) {
        LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
        if (layerHostMediaLayout != null) {
            layerHostMediaLayout.getVideoFrameMax(c1hti, i, i2, z);
        } else {
            c1hti.LIZ(null);
        }
    }

    @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoBusinessInfoListener
    public void onBarrageMaskCallback(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, int i, String str) {
        Iterator<IVideoPlayListener> it = this.videoPlayListeners.iterator();
        while (it.hasNext()) {
            it.next().onBarrageMaskCallback(videoStateInquirer, playEntity, i, str);
        }
    }

    @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoBusinessInfoListener
    public void onExternalSubtitlesCallback(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, int i, String str) {
        Iterator<IVideoPlayListener> it = this.videoPlayListeners.iterator();
        while (it.hasNext()) {
            it.next().onExternalSubtitlesCallback(videoStateInquirer, playEntity, i, str);
        }
    }

    @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoBusinessInfoListener
    public void onExternalSubtitlesPathInfoCallback(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, String str, Error error) {
        Iterator<IVideoPlayListener> it = this.videoPlayListeners.iterator();
        while (it.hasNext()) {
            it.next().onExternalSubtitlesPathInfoCallback(videoStateInquirer, playEntity, str, error);
        }
    }

    @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
    public void onProgressUpdate(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, int i, int i2) {
        Iterator<IVideoPlayListener> it = this.videoPlayListeners.iterator();
        while (it.hasNext()) {
            it.next().onProgressUpdate(videoStateInquirer, playEntity, i, i2);
        }
    }

    @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
    public void onResolutionChanged(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, Resolution resolution, boolean z) {
        Iterator<IVideoPlayListener> it = this.videoPlayListeners.iterator();
        while (it.hasNext()) {
            it.next().onResolutionChanged(videoStateInquirer, playEntity, resolution, z);
        }
    }

    @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoBusinessInfoListener
    public void onSubSwitchCompletedCallback(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, int i, int i2) {
        Iterator<IVideoPlayListener> it = this.videoPlayListeners.iterator();
        while (it.hasNext()) {
            it.next().onSubSwitchCompletedCallback(videoStateInquirer, playEntity, i, i2);
        }
    }

    @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
    public void onVideoSizeChanged(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, int i, int i2) {
        Iterator<IVideoPlayListener> it = this.videoPlayListeners.iterator();
        while (it.hasNext()) {
            it.next().onVideoSizeChanged(videoStateInquirer, playEntity, i, i2);
        }
    }

    @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
    public void onVideoStreamBitrateChanged(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, Resolution resolution, int i) {
        Iterator<IVideoPlayListener> it = this.videoPlayListeners.iterator();
        while (it.hasNext()) {
            it.next().onVideoStreamBitrateChanged(videoStateInquirer, playEntity, resolution, i);
        }
    }

    @Override // X.InterfaceC2362071HRq
    public void onPreFullScreen(boolean z, int i, boolean z2, boolean z3) {
        LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
        if (layerHostMediaLayout == null) {
            return;
        }
        Iterator<IVideoPlayListener> it = this.videoPlayListeners.iterator();
        while (it.hasNext()) {
            it.next().onPreFullScreen(layerHostMediaLayout.getVideoStateInquirer(), layerHostMediaLayout.getPlayEntity(), this, z, i, z2, z3);
        }
    }

    @Override // X.InterfaceC2362071HRq
    public void onFullScreen(boolean z, int i, boolean z2, boolean z3) {
        Object parent;
        SimpleMediaView simpleMediaView;
        Object objValueOf;
        if (this.layerHostMediaLayout == null) {
            return;
        }
        C2330251G3g c2330251G3gLIZIZ = C2330251G3g.LIZIZ("OnFullScreen", PathID.ENTER_FULLSCREEN, 6);
        if (c2330251G3gLIZIZ != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("full:");
            sb.append(z);
            sb.append(" targetOrientation:");
            sb.append(i);
            sb.append(" gravity:");
            sb.append(z2);
            c2330251G3gLIZIZ.LIZ("info", StringBuilderCache.release(sb));
            LogTracer.INS.addTrace(getPlayEntity(), c2330251G3gLIZIZ);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onFullScreen ");
        sb2.append(z);
        sb2.append(" gravity:");
        sb2.append(z2);
        StringBuilderCache.release(sb2);
        int portraitAnimationInterval = getPortraitAnimationInterval();
        if (z) {
            ViewParent parent2 = this.layerHostMediaLayout.getParent();
            if ((parent2 instanceof SimpleMediaView) && ((simpleMediaView = this.simpleMediaView) == null || parent2 != simpleMediaView)) {
                this.simpleMediaView = (SimpleMediaView) parent2;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("onFullScreen SimpleMediaView hash:");
                SimpleMediaView simpleMediaView2 = this.simpleMediaView;
                if (simpleMediaView2 != null) {
                    objValueOf = Integer.valueOf(simpleMediaView2.hashCode());
                } else {
                    objValueOf = "null simpleMediaView";
                }
                sb3.append(objValueOf);
                StringBuilderCache.release(sb3);
            }
            getFullScreenRoot(this.context);
            addFullScreenRootToTop();
            setWindowCallbackWrapper();
            if (isPortraitAnimationEnable() && portraitAnimationInterval > 0 && i == 1) {
                this.halfScreenWidth = this.layerHostMediaLayout.getWidth();
                this.halfScreenHeight = this.layerHostMediaLayout.getHeight();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(this.layerHostMediaLayout, this.location);
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("onFullScreen startBounds:");
                sb4.append(this.location);
                StringBuilderCache.release(sb4);
                SimpleMediaView simpleMediaView3 = this.simpleMediaView;
                if (simpleMediaView3 != null) {
                    simpleMediaView3.detachLayerHostLayout();
                    addOrientationDetectionViewIfNull();
                }
                ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(this.halfScreenWidth, this.halfScreenHeight);
                marginLayoutParams.topMargin = this.location[1];
                this.fullScreenRoot.addView(this.layerHostMediaLayout, marginLayoutParams);
                ensureScreenParams();
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.fullscreenAnimator = valueAnimatorOfFloat;
                valueAnimatorOfFloat.addUpdateListener(new AUListenerS232S0100000_50(this, 23));
                TimonTransmit.android_animation_Animator_addListener(this.fullscreenAnimator, new AnimatorListenerAdapter() { // from class: X.1HSD
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) {
                        ViewGroup.MarginLayoutParams marginLayoutParams2;
                        LayerHostMediaLayout layerHostMediaLayout = this.a.layerHostMediaLayout;
                        if (layerHostMediaLayout != null && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layerHostMediaLayout.getLayoutParams()) != null) {
                            marginLayoutParams2.width = -1;
                            marginLayoutParams2.height = -1;
                            marginLayoutParams2.topMargin = 0;
                            marginLayoutParams2.leftMargin = 0;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(layerHostMediaLayout, marginLayoutParams2);
                        }
                        this.a.fullScreenOperator.setVideoScreenState(2);
                        this.a.notifyEvent(new CommonLayerEvent(312));
                    }
                });
                this.fullscreenAnimator.setDuration(portraitAnimationInterval);
                TimeInterpolator portraitAnimationInterpolator = this.playSettings.getPortraitAnimationInterpolator();
                if (portraitAnimationInterpolator != null) {
                    this.fullscreenAnimator.setInterpolator(portraitAnimationInterpolator);
                }
                this.fullscreenAnimator.start();
            } else {
                if (this.simpleMediaView != null) {
                    cleanSurfaceOnDetachIfUseSurfaceView(this.layerHostMediaLayout);
                    this.simpleMediaView.detachLayerHostLayout();
                    addOrientationDetectionViewIfNull();
                }
                cleanSurfaceOnDetachIfUseSurfaceView(this.layerHostMediaLayout);
                detachFromParent(this.layerHostMediaLayout);
                this.fullScreenRoot.addView(this.layerHostMediaLayout, new ViewGroup.LayoutParams(-1, -1));
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("fullScreenRoot addView:");
                sb5.append(this.fullScreenRoot);
                StringBuilderCache.release(sb5);
            }
        } else {
            resetWindowCallback();
            ensureScreenParams();
            if (this.fullScreenOperator.isPortraitAnimationEnable() && portraitAnimationInterval > 0 && (this.fullScreenOperator.isPortrait() || this.enablePortraitFullScreen)) {
                ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
                this.fullscreenAnimator = valueAnimatorOfFloat2;
                valueAnimatorOfFloat2.addUpdateListener(new AUListenerS232S0100000_50(this, 24));
                TimonTransmit.android_animation_Animator_addListener(this.fullscreenAnimator, new C1HSE(this));
                this.fullscreenAnimator.setDuration(portraitAnimationInterval);
                TimeInterpolator portraitAnimationInterpolator2 = this.playSettings.getPortraitAnimationInterpolator();
                if (portraitAnimationInterpolator2 != null) {
                    this.fullscreenAnimator.setInterpolator(portraitAnimationInterpolator2);
                }
                this.fullscreenAnimator.start();
            } else {
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("detachFromParent fullscreen: false, parent:");
                LayerHostMediaLayout layerHostMediaLayout = this.layerHostMediaLayout;
                if (layerHostMediaLayout != null) {
                    parent = layerHostMediaLayout.getParent();
                } else {
                    parent = "null";
                }
                sb6.append(parent);
                StringBuilderCache.release(sb6);
                cleanSurfaceOnDetachIfUseSurfaceView(this.layerHostMediaLayout);
                detachFromParent(this.layerHostMediaLayout);
                SimpleMediaView simpleMediaView4 = this.simpleMediaView;
                if (simpleMediaView4 != null) {
                    simpleMediaView4.attachLayerHostLayout(this.layerHostMediaLayout);
                }
                this.fullScreenOperator.setVideoScreenState(0);
                this.fullScreenOperator.resetLayoutInDisplayCutoutMode();
            }
        }
        this.fullscreenFinishedTimeStamp = System.currentTimeMillis();
        this.layerHostMediaLayout.onFullScreen(z, this.fullScreenOperator.isPortrait());
        Iterator<IVideoPlayListener> it = this.videoPlayListeners.iterator();
        while (it.hasNext()) {
            it.next().onFullScreen(this.layerHostMediaLayout.getVideoStateInquirer(), this.layerHostMediaLayout.getPlayEntity(), z, i, z2, z3);
        }
        Iterator<Map.Entry<Lifecycle, C1HSP>> it2 = this.lifeCycleVideoHandlerMap.entrySet().iterator();
        while (it2.hasNext()) {
            C1HSP value = it2.next().getValue();
            if (value != null) {
                value.onFullScreen(z, i, z2);
            }
        }
    }

    @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
    public void onResolutionChangedByQuality(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, String str, boolean z, boolean z2) {
        Iterator<IVideoPlayListener> it = this.videoPlayListeners.iterator();
        while (it.hasNext()) {
            it.next().onResolutionChangedByQuality(videoStateInquirer, playEntity, str, z, z2);
        }
    }
}
