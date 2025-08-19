package com.bytedance.android.livesdk.player;

import O.O;
import X.C026H;
import X.C07W2;
import X.C0IQC;
import X.C0ZNT;
import X.C0ZNX;
import X.C0ZOR;
import X.C0ZOS;
import X.C0ZOY;
import X.C0ZP4;
import X.C0ZP7;
import X.C0ZP9;
import X.C0ZPO;
import X.C0ZQE;
import X.C0ZQF;
import X.C0ZUV;
import X.C0ZVB;
import X.C0ZVC;
import X.C0ZVP;
import X.C0ZX6;
import X.C0ZXR;
import X.C0ZY4;
import X.C0ZY6;
import X.C0ZY7;
import X.C0ZYD;
import X.C0ZYH;
import X.C0ZYK;
import X.C0ZYL;
import X.C0ZYM;
import X.C0ZYN;
import X.C0ZYO;
import X.C0ZYQ;
import X.C0ZYR;
import X.C0ZYS;
import X.C0ZYT;
import X.C0ZYV;
import X.C0ZYY;
import X.C0ZZ2;
import X.C0ZZ9;
import X.C0ZZQ;
import X.C670380QBd;
import X.C710402jD;
import X.C776830USo;
import X.C902420ZLp;
import X.C903530ZPw;
import X.C903550ZPy;
import X.C903750ZQs;
import X.C905480ZXj;
import X.C905490ZXk;
import X.C905530ZXo;
import X.C905540ZXp;
import X.C905610ZXw;
import X.C905620ZXx;
import X.C905720ZYh;
import X.C905730ZYi;
import X.C905780ZYn;
import X.C905790ZYo;
import X.C905890ZYy;
import X.C905990ZZi;
import X.C906000ZZj;
import X.C906070ZZq;
import X.C906110ZZu;
import X.C906120ZZv;
import X.C906210Za4;
import X.C906510ZaY;
import X.C906630Zak;
import X.C906880Zb9;
import X.C906930ZbE;
import X.C907040ZbP;
import X.C907160Zbb;
import X.C907750ZcY;
import X.C915100ZoP;
import X.InterfaceC1152904We;
import X.InterfaceC435260GvJ;
import X.InterfaceC902130ZKm;
import X.InterfaceC903120ZOh;
import X.InterfaceC903780ZQv;
import X.InterfaceC903910ZRi;
import X.InterfaceC905580ZXt;
import X.InterfaceC905600ZXv;
import android.animation.Animator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.SurfaceTexture;
import android.hardware.HardwareBuffer;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.util.Log;
import android.view.MotionEvent;
import android.view.PixelCopy;
import android.view.Surface;
import android.view.SurfaceControl;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.player.api.IPlayerFeature;
import com.bytedance.android.live.player.api.LivePlayer;
import com.bytedance.android.livesdk.player.Event;
import com.bytedance.android.livesdk.player.LivePlayerClient;
import com.bytedance.android.livesdk.player.LivePlayerService;
import com.bytedance.android.livesdk.player.State;
import com.bytedance.android.livesdk.player.api.ITTLivePlayer;
import com.bytedance.android.livesdk.player.extrarender.ExtraRenderController;
import com.bytedance.android.livesdk.player.extrarender.RevenueExtraRenderController;
import com.bytedance.android.livesdk.player.extrarender.game.GameExtraRenderView;
import com.bytedance.android.livesdk.player.extrarender.gamev2.GameExtraPlayerController;
import com.bytedance.android.livesdk.player.extrarender.gamev2.GameExtraPlayerView;
import com.bytedance.android.livesdk.player.extrarender.multirender.MultiRenderController;
import com.bytedance.android.livesdk.player.extrarender.multirender.MultiRenderView;
import com.bytedance.android.livesdk.player.model.LiveStreamData;
import com.bytedance.android.livesdk.player.monitor.ActivityLeakChecker;
import com.bytedance.android.livesdk.player.monitor.BackGroundStreamCheckMonitor;
import com.bytedance.android.livesdk.player.monitor.LivePlayerExceptionLogger;
import com.bytedance.android.livesdk.player.monitor.LivePlayerVqosLogger;
import com.bytedance.android.livesdk.player.monitor.NewPlayerTrafficMonitor;
import com.bytedance.android.livesdk.player.monitor.PlayerTimer;
import com.bytedance.android.livesdk.player.setting.SettingKeyUtils;
import com.bytedance.android.livesdk.player.surfacecontrol.SurfaceControlRenderManager;
import com.bytedance.android.livesdk.player.utils.PlayerGsonHelper;
import com.bytedance.android.livesdk.player.vr.BaseVrStateManager;
import com.bytedance.android.livesdkapi.host.ILivePlayerHostService;
import com.bytedance.android.livesdkapi.model.PlayerApplogConfig;
import com.bytedance.android.livesdkapi.model.PlayerBlackScreenMonitorConfig;
import com.bytedance.android.livesdkapi.model.PlayerConfig;
import com.bytedance.android.livesdkapi.model.PlayerFeatureConfig;
import com.bytedance.android.livesdkapi.model.PlayerModularizationConfig;
import com.bytedance.android.livesdkapi.model.PlayerMonitorConfig;
import com.bytedance.android.livesdkapi.model.PlayerOptimizeConfig;
import com.bytedance.android.livesdkapi.model.PlayerPrePrepareConfig;
import com.bytedance.android.livesdkapi.model.PlayerShareConfig;
import com.bytedance.android.livesdkapi.model.PlayerSpmLoggerConfig;
import com.bytedance.android.livesdkapi.model.PlayerSurfaceRenderConfig;
import com.bytedance.android.livesdkapi.model.PlayerVrConfig;
import com.bytedance.android.livesdkapi.model.VolumeBalanceParams;
import com.bytedance.android.livesdkapi.player.ISetSurfaceInterceptor;
import com.bytedance.android.livesdkapi.roomplayer.ComposerResult;
import com.bytedance.android.livesdkapi.roomplayer.IFrameCallback;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerEventObserver;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerExtraRenderController;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerVRController;
import com.bytedance.android.livesdkapi.roomplayer.IPlayerLogger;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.android.livesdkapi.roomplayer.IVideoEffectControl;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerScene;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerView;
import com.bytedance.android.livesdkapi.roomplayer.LiveRequest;
import com.bytedance.android.livesdkapi.roomplayer.VideoEffectInitConfig;
import com.bytedance.android.livesdkapi.roomplayer.WtnPlayCallback;
import com.bytedance.android.livesdkapi.view.IRenderView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.texturerender.VideoSurface;
import com.ss.videoarch.liveplayer.IABRObserver;
import com.ss.videoarch.liveplayer.ILiveListener;
import com.ss.videoarch.liveplayer.VeLivePlayerDef$VeLivePlayerResolutionSwitchReason;
import com.ss.videoarch.liveplayer.VeLivePlayerDef$VeLivePlayerStatus;
import com.ss.videoarch.liveplayer.VideoLiveManager;
import com.ss.videoarch.liveplayer.b0;
import com.ss.videoarch.liveplayer.c;
import com.ss.videoarch.liveplayer.log.LiveError;
import com.ss.videoarch.liveplayer.p;
import com.ss.videoarch.liveplayer.q;
import com.ss.videoarch.liveplayer.r;
import com.ss.videoarch.liveplayer.s;
import com.ss.videoarch.liveplayer.t;
import com.ss.videoarch.liveplayer.v;
import com.ss.videoarch.liveplayer.w;
import com.ss.videoarch.liveplayer.x;
import com.xiaomi.push.BuildConfig;
import defpackage.p5;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS135S0110000_22;
import kotlin.jvm.internal.ALambdaS151S1200000_22;
import kotlin.jvm.internal.ALambdaS166S0101000_22;
import kotlin.jvm.internal.ALambdaS198S1100000_22;
import kotlin.jvm.internal.ALambdaS19S0102000_22;
import kotlin.jvm.internal.ALambdaS35S1101000_22;
import kotlin.jvm.internal.ALambdaS495S0200000_22;
import kotlin.jvm.internal.ALambdaS547S0200000_22;
import kotlin.jvm.internal.ALambdaS79S0100100_22;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public class LivePlayerClient implements ILivePlayerClient, C0ZVB, C0ZVC, IVideoEffectControl, C0ZOS {
    public final C905540ZXp abnormalMuteChecker;
    public final C0ZYV abrControl;
    public final ActivityLeakChecker activityLeakChecker;
    public final C906510ZaY audioFocusController;
    public final C905890ZYy audioProcessorProxy;
    public final C0ZY4 businessManager;
    public final C903750ZQs config;
    public Context context;
    public final C905610ZXw costTracer;
    public boolean enableBackgroundStop;
    public boolean enableShare;
    public final LivePlayerEventController eventController;
    public final IRoomEventHub eventHub;
    public final ExtraRenderController extraSurfaceController;
    public final Map<Integer, Boolean> extraSurfaces;
    public C907750ZcY fadeAudioController;
    public final C905530ZXo featureManager;
    public final GameExtraPlayerController gameExtraPlayerController;
    public boolean hasFirstFrame;
    public boolean hasFirstFrameCacheForSurfaceView;
    public Boolean hasRoiSr;
    public String identifier;
    public boolean is6DofVrStream;
    public boolean isDynamicOpenTextureRender;
    public String lastCdnUrl;
    public Integer lastSeiHashCode;
    public final C905720ZYh livePlayerLogger;
    public final IPlayerLogger livePlayerOuterLogger;
    public final BackGroundStreamCheckMonitor mBackGroundStreamCheckMonitor;
    public volatile IFrameCallback mFrameCallback;
    public final NewPlayerTrafficMonitor mNewPlayerTrafficMonitor;
    public final Lazy mVrEffectManager$delegate;
    public final Lazy mVrStreamManager$delegate;
    public Surface mainSurface;
    public final MultiRenderController multiRenderController;
    public final CopyOnWriteArrayList<Function0<Boolean>> onMixedAudioListener;
    public final C903530ZPw outerPlayerContext;
    public final LivePlayerBuilder playerBuilder;
    public final C905480ZXj playerContext;
    public final PlayerTimer playerTimer;
    public final RevenueExtraRenderController revenueExtraRenderContext;
    public C0ZYN roiSrParams;
    public final Boolean seiCacheOptimizeEnable;
    public final Boolean seiJsonOptimizeEnable;
    public final Boolean seiRedundantOptimizeEnable;
    public final C0IQC sharedDataManager;
    public boolean shouldDestroy;
    public final InterfaceC905600ZXv spmLogger;
    public final Lazy srControl$delegate;
    public final LivePlayerStateMachine stateMachine;
    public CopyOnWriteArrayList<WeakReference<C0ZYO>> stopAndReleaseInterceptors;
    public boolean stopBarrier;
    public final StreamControlManager streamControlManager;
    public final SurfaceControlRenderManager surfaceControlRenderManager;
    public Boolean surfaceIntercepted;
    public final C905490ZXk videoEffectControl;
    public Pair<Integer, Integer> videoSize;
    public final ILivePlayerVRController vrController;

    /* renamed from: com_bytedance_android_livesdk_player_LivePlayerClient_-1404661086_android_view_PixelCopy_request, reason: not valid java name */
    public static void m315x246493cb(Surface surface, Rect rect, Bitmap bitmap, PixelCopy.OnPixelCopyFinishedListener onPixelCopyFinishedListener, Handler handler) {
        if (HeliosOptimize.shouldSkip(102104, PixelCopy.class)) {
            PixelCopy.request(surface, rect, bitmap, onPixelCopyFinishedListener, handler);
            return;
        }
        Object[] objArr = {surface, rect, bitmap, onPixelCopyFinishedListener, handler};
        if (HeliosOptimize.shouldSkip(102104, PixelCopy.class, objArr)) {
            PixelCopy.request(surface, rect, bitmap, onPixelCopyFinishedListener, handler);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/view/Surface;Landroid/graphics/Rect;Landroid/graphics/Bitmap;Landroid/view/PixelCopy$OnPixelCopyFinishedListener;Landroid/os/Handler;)V");
        extraInfo.setHashTokenValue(-1404661086);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(102104, "android/view/PixelCopy", "request", PixelCopy.class, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        PixelCopy.request(surface, rect, bitmap, onPixelCopyFinishedListener, handler);
    }

    /* renamed from: com_bytedance_android_livesdk_player_LivePlayerClient_-164432206_android_view_PixelCopy_request, reason: not valid java name */
    public static void m316xcc5d0e9d(Surface surface, Bitmap bitmap, PixelCopy.OnPixelCopyFinishedListener onPixelCopyFinishedListener, Handler handler) {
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
        extraInfo.setHashTokenValue(-164432206);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(102104, "android/view/PixelCopy", "request", PixelCopy.class, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        PixelCopy.request(surface, bitmap, onPixelCopyFinishedListener, handler);
    }

    /* renamed from: com_bytedance_android_livesdk_player_LivePlayerClient_-231829895_android_view_PixelCopy_request, reason: not valid java name */
    public static void m317xa1f18cac(Surface surface, Bitmap bitmap, PixelCopy.OnPixelCopyFinishedListener onPixelCopyFinishedListener, Handler handler) {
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
        extraInfo.setHashTokenValue(-231829895);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(102104, "android/view/PixelCopy", "request", PixelCopy.class, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        PixelCopy.request(surface, bitmap, onPixelCopyFinishedListener, handler);
    }

    /* renamed from: com_bytedance_android_livesdk_player_LivePlayerClient_-8027725_android_view_PixelCopy_request, reason: not valid java name */
    public static void m318x31b53c14(Surface surface, Bitmap bitmap, PixelCopy.OnPixelCopyFinishedListener onPixelCopyFinishedListener, Handler handler) {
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
        extraInfo.setHashTokenValue(-8027725);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(102104, "android/view/PixelCopy", "request", PixelCopy.class, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        PixelCopy.request(surface, bitmap, onPixelCopyFinishedListener, handler);
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient, X.C0ZVB
    public void addEventListener(InterfaceC905580ZXt listener, boolean z) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.eventController.addEventListener(listener, z);
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.IVideoEffectControl
    public void appendComposerNodes(String[] strArr, String[] strArr2, ComposerResult composerResult) {
        Intrinsics.checkNotNullParameter(composerResult, "composerResult");
        this.videoEffectControl.appendComposerNodes(strArr, strArr2, composerResult);
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.IVideoEffectControl
    public String[] getComposerNodePaths() {
        return this.videoEffectControl.getComposerNodePaths();
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.IVideoEffectControl
    public String getEffectTrackData(int i) {
        return this.videoEffectControl.getEffectTrackData(i);
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.IVideoEffectControl
    public boolean isEffectInited() {
        return this.videoEffectControl.isEffectInited();
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient, com.bytedance.android.livesdkapi.roomplayer.IVideoEffectControl
    public boolean isEffectUsed(int i) {
        return this.videoEffectControl.isEffectUsed(i);
    }

    public final void onCacheFileCompletion() {
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.IVideoEffectControl
    public void releaseEffect() {
        this.videoEffectControl.releaseEffect();
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.IVideoEffectControl
    public void removeComposerNodes(String[] strArr, ComposerResult composerResult) {
        Intrinsics.checkNotNullParameter(composerResult, "composerResult");
        this.videoEffectControl.removeComposerNodes(strArr, composerResult);
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.IVideoEffectControl
    public void sendMessage(int i, int i2, int i3, String str) {
        this.videoEffectControl.sendMessage(i, i2, i3, str);
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient, X.C0ZVC
    public void setAudioProcessor(C0ZYR audioProcessorWrapper, boolean z) {
        Intrinsics.checkNotNullParameter(audioProcessorWrapper, "audioProcessorWrapper");
        this.audioProcessorProxy.setAudioProcessor(audioProcessorWrapper, z);
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.IVideoEffectControl
    public void setComposerNodes(String[] strArr, String[] strArr2, ComposerResult composerResult) {
        Intrinsics.checkNotNullParameter(composerResult, "composerResult");
        this.videoEffectControl.setComposerNodes(strArr, strArr2, composerResult);
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.IVideoEffectControl
    public void setRenderCacheStringValue(String str, String str2) {
        this.videoEffectControl.setRenderCacheStringValue(str, str2);
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.IVideoEffectControl
    public void setupWithConfig(VideoEffectInitConfig config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.videoEffectControl.setupWithConfig(config);
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient, X.C0ZVC
    public void unbindAudioProcessor(C0ZYR audioProcessorWrapper, boolean z) {
        Intrinsics.checkNotNullParameter(audioProcessorWrapper, "audioProcessorWrapper");
        this.audioProcessorProxy.unbindAudioProcessor(audioProcessorWrapper, z);
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient
    public InterfaceC1152904We businessManager() {
        return this.businessManager;
    }

    @Override // com.bytedance.android.live.player.api.ILivePlayerControl
    public boolean canShare() {
        return this.enableShare;
    }

    @Override // com.bytedance.android.live.player.api.ILivePlayerStatus
    public C903530ZPw context() {
        return this.outerPlayerContext;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient
    public C0ZOY gameExtraRenderController() {
        return this.gameExtraPlayerController;
    }

    public final C0ZYV getAbrControl$live_player_impl_release() {
        return this.abrControl;
    }

    public final C905890ZYy getAudioProcessorProxy() {
        return this.audioProcessorProxy;
    }

    public final C903750ZQs getConfig() {
        return this.config;
    }

    public final C905610ZXw getCostTracer() {
        return this.costTracer;
    }

    @Override // com.bytedance.android.live.player.api.ILivePlayerStatus
    public boolean getEnableBackgroundStop() {
        return this.enableBackgroundStop;
    }

    public final LivePlayerEventController getEventController() {
        return this.eventController;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient
    public IRoomEventHub getEventHub() {
        return this.eventHub;
    }

    public final C905530ZXo getFeatureManager() {
        return this.featureManager;
    }

    @Override // com.bytedance.android.live.player.api.ILivePlayerStatus
    public boolean getHasFirstFrame() {
        return this.hasFirstFrame;
    }

    @Override // com.bytedance.android.live.player.api.ILivePlayerStatus
    public boolean getHasFirstFrameCacheForSurfaceView() {
        return this.hasFirstFrameCacheForSurfaceView;
    }

    public final Boolean getHasRoiSr() {
        return this.hasRoiSr;
    }

    public final String getIdentifier() {
        return this.identifier;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient
    public LifecycleOwner getLifecycleOwner() {
        return this.playerContext;
    }

    public final C905720ZYh getLivePlayerLogger$live_player_impl_release() {
        return this.livePlayerLogger;
    }

    public final BackGroundStreamCheckMonitor getMBackGroundStreamCheckMonitor() {
        return this.mBackGroundStreamCheckMonitor;
    }

    public final NewPlayerTrafficMonitor getMNewPlayerTrafficMonitor() {
        return this.mNewPlayerTrafficMonitor;
    }

    public final C903530ZPw getOuterPlayerContext() {
        return this.outerPlayerContext;
    }

    public final C905480ZXj getPlayerContext() {
        return this.playerContext;
    }

    public final PlayerTimer getPlayerTimer() {
        return this.playerTimer;
    }

    public final C0ZYN getRoiSrParams() {
        return this.roiSrParams;
    }

    public final C0IQC getSharedDataManager() {
        return this.sharedDataManager;
    }

    @Override // com.bytedance.android.live.player.api.ILivePlayerStatus
    public boolean getShouldDestroy() {
        return this.shouldDestroy;
    }

    public final InterfaceC905600ZXv getSpmLogger() {
        return this.spmLogger;
    }

    public final LivePlayerStateMachine getStateMachine() {
        return this.stateMachine;
    }

    @Override // com.bytedance.android.live.player.api.ILivePlayerControl
    public boolean getStopBarrier() {
        return this.stopBarrier;
    }

    public final Boolean getSurfaceIntercepted() {
        return this.surfaceIntercepted;
    }

    @Override // com.bytedance.android.live.player.api.ILivePlayerStatus
    public Pair<Integer, Integer> getVideoSize() {
        return this.videoSize;
    }

    public final ILivePlayerVRController getVrController() {
        return this.vrController;
    }

    @Override // com.bytedance.android.live.player.api.ILivePlayerStatus
    public String identifier() {
        return this.identifier;
    }

    public final boolean isDynamicOpenTextureRender() {
        return this.isDynamicOpenTextureRender;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient
    public IPlayerLogger logger() {
        return this.livePlayerOuterLogger;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient
    public InterfaceC903120ZOh multiRenderController() {
        return this.multiRenderController;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient
    public InterfaceC902130ZKm sharedDataManager() {
        return this.sharedDataManager;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient
    public boolean enableEventHubLeakFix() {
        return SettingKeyUtils.LIZ();
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient
    public int getAutoResolutionState() {
        return this.playerContext.u;
    }

    @Override // com.bytedance.android.live.player.api.ILivePlayerStatus
    public State getCurrentState() {
        return this.stateMachine.LIZIZ();
    }

    @Override // com.bytedance.android.live.player.api.ILivePlayerStatus
    public boolean getHasAudioFocus() {
        return this.audioFocusController.LIZIZ;
    }

    @Override // com.bytedance.android.live.player.api.ILivePlayerStatus
    public LiveRequest getLiveRequest() {
        return this.playerContext.i;
    }

    @Override // com.bytedance.android.live.player.api.ILivePlayerStatus
    public long getPlayerStartPullStreamTime() {
        return this.playerContext.I;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient
    public IRenderView getRenderView() {
        return this.playerContext.LIZ();
    }

    @Override // com.bytedance.android.live.player.api.ILivePlayerStatus
    public String getSessionId() {
        return this.playerContext.E;
    }

    @Override // com.bytedance.android.live.player.api.ILivePlayerStatus
    public Surface getViewSurface() {
        return this.playerContext.d;
    }

    @Override // com.bytedance.android.live.player.api.ILivePlayerStatus
    public SurfaceTexture getViewSurfaceTexture() {
        return this.playerContext.c;
    }

    public final C0ZOR getVrStreamManager() {
        return getMVrStreamManager();
    }

    @Override // com.bytedance.android.live.player.api.ILivePlayerControl
    public void mute() {
        mute("");
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient
    public void onBackground() {
        this.stateMachine.LJ(Event.Background.INSTANCE);
    }

    public final String onMuteIssueWarning() {
        return this.eventController.onMuteIssueWarning();
    }

    @Override // com.bytedance.android.live.player.api.ILivePlayerControl
    public void pause() {
        this.stateMachine.LJ(Event.Pause.INSTANCE);
    }

    @Override // com.bytedance.android.live.player.api.ILivePlayerControl
    public InterfaceC435260GvJ srControl() {
        return getSrControl();
    }

    @Override // com.bytedance.android.live.player.api.ILivePlayerControl
    public void stop() {
        stop(null);
    }

    @Override // com.bytedance.android.live.player.api.ILivePlayerControl
    public void unmute() {
        unmute("");
    }

    private final void clearSurface() {
        this.mainSurface = null;
        this.extraSurfaces.clear();
    }

    private final InterfaceC435260GvJ getSrControl() {
        return (InterfaceC435260GvJ) this.srControl$delegate.getValue();
    }

    @Override // com.bytedance.android.live.player.api.ILivePlayerControl
    public float curPlayerVolume() {
        ITTLivePlayer iTTLivePlayer = this.playerContext.f2671m;
        if (iTTLivePlayer != null) {
            return iTTLivePlayer.getPlayerVolume();
        }
        return 1.0f;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient
    public ILivePlayerExtraRenderController extraRenderController() {
        return extraRenderController(0);
    }

    @Override // com.bytedance.android.live.player.api.ILivePlayerStatus
    public Surface getActualPlayerSurface() {
        ITTLivePlayer iTTLivePlayer = this.playerContext.f2671m;
        if (iTTLivePlayer != null) {
            return iTTLivePlayer.getActualPlayerSurface();
        }
        return null;
    }

    @Override // com.bytedance.android.live.player.api.ILivePlayerStatus
    public long getAudioLostFocusTime() {
        C0ZYS c0zys = this.playerContext.e;
        if (c0zys != null) {
            return c0zys.LIZLLL();
        }
        return -1L;
    }

    @Override // com.bytedance.android.live.player.api.ILivePlayerRender
    public Bitmap getBitmap() {
        ITTLivePlayer iTTLivePlayer = this.playerContext.f2671m;
        if (iTTLivePlayer != null) {
            return iTTLivePlayer.getBitmap();
        }
        return null;
    }

    @Override // com.bytedance.android.live.player.api.ILivePlayerStatus
    public boolean getBufferFull() {
        ITTLivePlayer iTTLivePlayer = this.playerContext.f2671m;
        if (iTTLivePlayer == null || !iTTLivePlayer.L()) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.live.player.api.ILivePlayerStatus
    public String getCurrentResolution() {
        String currentResolution;
        ITTLivePlayer iTTLivePlayer = this.playerContext.f2671m;
        if (iTTLivePlayer == null || (currentResolution = iTTLivePlayer.getCurrentResolution()) == null) {
            return "";
        }
        return currentResolution;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient
    public C776830USo getDropFrameConfig() {
        C905480ZXj c905480ZXj = this.playerContext;
        return new C776830USo(c905480ZXj.v, c905480ZXj.w);
    }

    @Override // com.bytedance.android.live.player.api.ILivePlayerStatus
    public JSONObject getFirstFrameBlockInfo() {
        ITTLivePlayer iTTLivePlayer = this.playerContext.f2671m;
        if (iTTLivePlayer != null) {
            return iTTLivePlayer.getFirstFrameBlockInfo();
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerVRController
    public int getGyroStatusInitial() {
        ILivePlayerVRController iLivePlayerVRController = this.vrController;
        if (iLivePlayerVRController != null) {
            return iLivePlayerVRController.getGyroStatusInitial();
        }
        return 0;
    }

    @Override // com.bytedance.android.live.player.api.ILivePlayerStatus
    public Object getLiveMode() {
        LiveRequest liveRequest = this.playerContext.i;
        if (liveRequest != null) {
            return liveRequest.LIZLLL;
        }
        return null;
    }

    @Override // com.bytedance.android.live.player.api.ILivePlayerStatus
    public String getLivePlayerState() {
        ITTLivePlayer iTTLivePlayer = this.playerContext.f2671m;
        if (iTTLivePlayer != null) {
            return iTTLivePlayer.getLivePlayerState();
        }
        return null;
    }

    @Override // com.bytedance.android.live.player.api.ILivePlayerStatus
    public Map<String, String> getLiveStreamBaseInfo() {
        C905480ZXj c905480ZXj = this.playerContext;
        ITTLivePlayer iTTLivePlayer = c905480ZXj.f2671m;
        if (iTTLivePlayer == null) {
            return c905480ZXj.p;
        }
        return iTTLivePlayer.getLiveStreamBaseInfo();
    }

    @Override // com.bytedance.android.live.player.api.ILivePlayerStatus
    public JSONObject getLiveStreamInfoForSlardarReport() {
        ITTLivePlayer iTTLivePlayer = this.playerContext.f2671m;
        if (iTTLivePlayer != null) {
            return iTTLivePlayer.getLiveStreamInfoForSlardarReport();
        }
        return null;
    }

    public final C0ZNT getMVrEffectManager() {
        return (C0ZNT) this.mVrEffectManager$delegate.getValue();
    }

    public final C0ZOR getMVrStreamManager() {
        return (C0ZOR) this.mVrStreamManager$delegate.getValue();
    }

    @Override // com.bytedance.android.live.player.api.ILivePlayerStatus
    public long getMobileTrafficThreshold() {
        LiveRequest liveRequest = this.playerContext.i;
        if (liveRequest != null) {
            return liveRequest.LJJIJIIJIL;
        }
        return -1L;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient
    public int getPlayerBlurInitResult() {
        ITTLivePlayer iTTLivePlayer = this.playerContext.f2671m;
        if (iTTLivePlayer != null) {
            return iTTLivePlayer.X();
        }
        return 0;
    }

    @Override // com.bytedance.android.live.player.api.ILivePlayerStatus
    public String getPlayerState() {
        ITTLivePlayer iTTLivePlayer = this.playerContext.f2671m;
        if (iTTLivePlayer != null) {
            return iTTLivePlayer.getPlayerState();
        }
        return null;
    }

    @Override // com.bytedance.android.live.player.api.ILivePlayerStatus
    public Surface getPlayerSurface() {
        ITTLivePlayer iTTLivePlayer = this.playerContext.f2671m;
        if (iTTLivePlayer != null) {
            return iTTLivePlayer.getCurrentSurface();
        }
        return null;
    }

    @Override // com.bytedance.android.live.player.api.ILivePlayerStatus
    public String getPullStreamData() {
        LiveRequest liveRequest = this.playerContext.i;
        if (liveRequest != null) {
            return liveRequest.LIZ;
        }
        return null;
    }

    @Override // com.bytedance.android.live.player.api.ILivePlayerStatus
    public String getStreamFormat() {
        String streamFormat;
        ITTLivePlayer iTTLivePlayer = this.playerContext.f2671m;
        if (iTTLivePlayer == null || (streamFormat = iTTLivePlayer.getStreamFormat()) == null) {
            return "";
        }
        return streamFormat;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient, com.bytedance.android.livesdkapi.roomplayer.ILivePlayerVRController
    public int getVRFov() {
        ILivePlayerVRController iLivePlayerVRController = this.vrController;
        if (iLivePlayerVRController != null) {
            return iLivePlayerVRController.getVRFov();
        }
        return -1;
    }

    @Override // com.bytedance.android.live.player.api.ILivePlayerStatus
    public int getVoiceDB() {
        ITTLivePlayer iTTLivePlayer = this.playerContext.f2671m;
        if (iTTLivePlayer != null) {
            return iTTLivePlayer.getVoiceDB();
        }
        return 0;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient
    public String getVrEffectContextId() {
        String str;
        C902420ZLp vrEffectManagerVrEffectInfoCopy = getVrEffectManagerVrEffectInfoCopy();
        if (vrEffectManagerVrEffectInfoCopy == null || (str = vrEffectManagerVrEffectInfoCopy.LJI) == null) {
            return "";
        }
        return str;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient
    public C902420ZLp getVrEffectInfo() {
        LiveRequest liveRequest = this.playerContext.i;
        if (liveRequest != null) {
            return liveRequest.LJJII;
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient
    public C902420ZLp getVrEffectManagerVrEffectInfoCopy() {
        return getMVrEffectManager().LIZLLL();
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient
    public boolean hasRealPlayer() {
        if (this.playerContext.f2671m != null) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.live.player.api.ILivePlayerStatus
    public boolean isPlaying() {
        ITTLivePlayer iTTLivePlayer = this.playerContext.f2671m;
        if (iTTLivePlayer == null || !iTTLivePlayer.isPlaying()) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.live.player.api.ILivePlayerStatus
    public boolean isPrePrepare() {
        ITTLivePlayer iTTLivePlayer = this.playerContext.f2671m;
        if (iTTLivePlayer == null || !iTTLivePlayer.isPrePrepare()) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient
    public Boolean isPreloading() {
        ITTLivePlayer iTTLivePlayer = this.playerContext.f2671m;
        if (iTTLivePlayer != null) {
            return iTTLivePlayer.isPreloading();
        }
        return null;
    }

    @Override // com.bytedance.android.live.player.api.ILivePlayerControl
    public boolean isSharpenUsed() {
        ITTLivePlayer iTTLivePlayer = this.playerContext.f2671m;
        if (iTTLivePlayer != null) {
            return iTTLivePlayer.isSharpenUsed();
        }
        return false;
    }

    @Override // com.bytedance.android.live.player.api.ILivePlayerControl
    public boolean isSrUsed() {
        ITTLivePlayer iTTLivePlayer = this.playerContext.f2671m;
        if (iTTLivePlayer != null) {
            return iTTLivePlayer.isSrUsed();
        }
        return false;
    }

    @Override // com.bytedance.android.live.player.api.ILivePlayerStatus
    public boolean isTextureRender() {
        ITTLivePlayer iTTLivePlayer = this.playerContext.f2671m;
        if (iTTLivePlayer != null) {
            return iTTLivePlayer.isTextureRender();
        }
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient
    public boolean isVrLive() {
        LiveStreamData liveStreamData = this.playerContext.y;
        if (liveStreamData == null || !liveStreamData.LIZJ()) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient
    public void markStart() {
        LivePlayerVqosLogger livePlayerVqosLogger;
        C905720ZYh c905720ZYh = this.livePlayerLogger;
        if (c905720ZYh != null && (livePlayerVqosLogger = c905720ZYh.LIZIZ) != null) {
            livePlayerVqosLogger.markStart();
        }
    }

    public final void onCompletion() {
        C903550ZPy.LJ(0L, true, false, new ALambdaS853S0100000_22(this, 405), 5);
    }

    @Override // com.bytedance.android.live.player.api.ILivePlayerControl
    public void prePlaySwitchRes() {
        C903550ZPy.LJ(0L, true, false, new ALambdaS853S0100000_22(this, 409), 5);
    }

    @Override // com.bytedance.android.live.player.api.ILivePlayerControl
    public void resetLastSwitchResolutionOperation() {
        ITTLivePlayer iTTLivePlayer = this.playerContext.f2671m;
        if (iTTLivePlayer != null) {
            iTTLivePlayer.resetLastSwitchResolutionOperation();
        }
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient
    public void resetMark() {
        LivePlayerVqosLogger livePlayerVqosLogger;
        C905720ZYh c905720ZYh = this.livePlayerLogger;
        if (c905720ZYh != null && (livePlayerVqosLogger = c905720ZYh.LIZIZ) != null) {
            livePlayerVqosLogger.resetMark();
        }
    }

    @Override // com.bytedance.android.live.player.api.ILivePlayerControl
    public void resume() {
        this.stateMachine.LJ(new Event.Start(false));
    }

    public final void updatePreviewFlag$live_player_impl_release() {
        ITTLivePlayer iTTLivePlayer = this.playerContext.f2671m;
        if (iTTLivePlayer != null) {
            iTTLivePlayer.setPreviewFlag(LivePlayerService.INSTANCE.clientIsPreviewUse(this));
        }
    }

    private final void clearObserversType1() {
        LifecycleRegistry lifecycleRegistry = this.playerContext.C;
        if (lifecycleRegistry.getCurrentState() != Lifecycle.State.INITIALIZED) {
            lifecycleRegistry.markState(Lifecycle.State.DESTROYED);
        }
        lifecycleRegistry.markState(Lifecycle.State.RESUMED);
    }

    private final View getPlayerViewParent() {
        ViewParent parent;
        ViewParent parent2;
        IRenderView renderView = getRenderView();
        if (renderView != null && (parent2 = renderView.getParent()) != null) {
            parent = parent2.getParent();
        } else {
            parent = null;
        }
        if (!(parent instanceof View)) {
            return null;
        }
        return (View) parent;
    }

    @Override // com.bytedance.android.live.player.api.ILivePlayerControl
    public void disableShare() {
        this.enableShare = false;
        IPlayerLogger iPlayerLoggerLogger = logger();
        if (iPlayerLoggerLogger != null) {
            iPlayerLoggerLogger.logLifeCycle("disableShare", null, true);
        }
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient
    public void disableVrRenderForStrategy() {
        getMVrStreamManager().LJFF = true;
        LiveStreamData liveStreamData = this.playerContext.y;
        if (liveStreamData != null) {
            liveStreamData.LJFF = true;
        }
        toggleVr(false);
    }

    @Override // com.bytedance.android.live.player.api.ILivePlayerControl
    public void dynamicOpenTextureRender() {
        ITTLivePlayer iTTLivePlayer = this.playerContext.f2671m;
        if (iTTLivePlayer != null) {
            iTTLivePlayer.E();
        }
        log$default(this, "dynamicOpenTextureRender ", null, false, 6, null);
        this.isDynamicOpenTextureRender = true;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient
    public InterfaceC903780ZQv getExtraRenderView() {
        ViewParent parent;
        LivePlayerView livePlayerView;
        IRenderView renderView = getRenderView();
        if (renderView != null) {
            parent = renderView.getParent();
        } else {
            parent = null;
        }
        if (!(parent instanceof LivePlayerView) || (livePlayerView = (LivePlayerView) parent) == null) {
            return null;
        }
        return livePlayerView.getExtraRenderView();
    }

    @Override // com.bytedance.android.live.player.api.ILivePlayerStatus
    public String getLiveManagerHashCode() {
        VideoLiveManager videoLiveManagerK0;
        ITTLivePlayer iTTLivePlayer = this.playerContext.f2671m;
        if (iTTLivePlayer != null && (videoLiveManagerK0 = iTTLivePlayer.k0()) != null) {
            return Integer.valueOf(videoLiveManagerK0.hashCode()).toString();
        }
        return null;
    }

    @Override // com.bytedance.android.live.player.api.ILivePlayerStatus
    public JSONObject getStatsLog() {
        ITTLivePlayer iTTLivePlayer = this.playerContext.f2671m;
        if (iTTLivePlayer == null || !(!(this.stateMachine.LIZIZ() instanceof State.Released))) {
            return null;
        }
        return iTTLivePlayer.getStaticLog();
    }

    @Override // com.bytedance.android.live.player.api.ILivePlayerStatus
    public String getTTlivePlayerHashCode() {
        ITTLivePlayer iTTLivePlayer = this.playerContext.f2671m;
        if (iTTLivePlayer != null) {
            return Integer.valueOf(iTTLivePlayer.hashCode()).toString();
        }
        return null;
    }

    @Override // com.bytedance.android.live.player.api.ILivePlayerControl
    public boolean isMute() {
        Boolean value = this.playerContext.f.LJIILL.getValue();
        if (value != null) {
            return value.booleanValue();
        }
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient
    public boolean isRtsStream() {
        String str;
        LiveRequest liveRequest = this.playerContext.i;
        if (liveRequest == null || (str = liveRequest.LIZ) == null) {
            return false;
        }
        return StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "EnableRtsSDK", false, 2, (Object) null);
    }

    @Override // com.bytedance.android.live.player.api.ILivePlayerStatus
    public boolean isVideoHorizontal() {
        Pair<Integer, Integer> videoSize = getVideoSize();
        if (videoSize.getFirst().intValue() > videoSize.getSecond().intValue()) {
            return true;
        }
        return false;
    }

    public final void onStallEnd() {
        this.eventController.onStallEvent(1002);
        C903550ZPy.LJ(0L, true, false, new ALambdaS853S0100000_22(this, 407), 5);
    }

    public final void onStallStart() {
        this.eventController.onStallEvent(1001);
        C903550ZPy.LJ(0L, true, false, new ALambdaS853S0100000_22(this, 408), 5);
    }

    @Override // com.bytedance.android.live.player.api.ILivePlayerControl
    public void unblur() {
        C903550ZPy.LJ(0L, false, false, new ALambdaS853S0100000_22(this, 411), 7);
        this.playerContext.r = false;
    }

    private final void clearObserversType3() {
        LifecycleRegistry lifecycleRegistry = this.playerContext.C;
        if (lifecycleRegistry.getCurrentState() != Lifecycle.State.INITIALIZED) {
            lifecycleRegistry.markState(Lifecycle.State.DESTROYED);
            C905480ZXj c905480ZXj = this.playerContext;
            c905480ZXj.getClass();
            c905480ZXj.C = new LifecycleRegistry(c905480ZXj);
        }
        this.playerContext.C.markState(Lifecycle.State.RESUMED);
    }

    private final boolean isInDelayStopOrRelease() {
        Iterator<WeakReference<C0ZYO>> it = this.stopAndReleaseInterceptors.iterator();
        while (it.hasNext()) {
            C0ZYO c0zyo = it.next().get();
            if (c0zyo != null && c0zyo.isInDelayStopOrRelease()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.bytedance.android.live.player.api.ILivePlayerControl
    public void blur() {
        C903550ZPy.LJ(0L, false, false, new ALambdaS853S0100000_22(this, 402), 7);
        IPlayerFeature.LIZ.getClass();
        registerPlayerFeature(IPlayerFeature.Companion.LIZIZ("use_blur"));
        this.playerContext.r = true;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient
    public void clearObservers() {
        int iLIZIZ = ((C0ZZ9) LivePlayerService.INSTANCE.getConfig(C0ZZ9.class)).LIZIZ();
        if (iLIZIZ != 0) {
            if (iLIZIZ != 1) {
                if (iLIZIZ == 2) {
                    clearObserversType3();
                    return;
                }
                return;
            }
            clearObserversType2();
            return;
        }
        clearObserversType1();
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient
    public SurfaceControl getSurfaceControl() {
        C0ZY6 c0zy6;
        SurfaceControl surfaceControl;
        if (Build.VERSION.SDK_INT >= 29) {
            ITTLivePlayer iTTLivePlayer = this.playerContext.f2671m;
            if (iTTLivePlayer == null || (surfaceControl = iTTLivePlayer.getSurfaceControl()) == null) {
                SurfaceControlRenderManager surfaceControlRenderManager = this.surfaceControlRenderManager;
                if (surfaceControlRenderManager != null && (c0zy6 = surfaceControlRenderManager.b) != null) {
                    return c0zy6.LIZ();
                }
            } else {
                return surfaceControl;
            }
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient
    public Pair<Integer, Integer> getVideoSizeOnCreateRenderView() {
        LiveStreamData liveStreamData = this.playerContext.y;
        if (liveStreamData != null) {
            Pair<Integer, Integer> pairLIZIZ = liveStreamData.LIZIZ();
            if (pairLIZIZ.getFirst().intValue() != 0 && pairLIZIZ.getSecond().intValue() != 0) {
                return pairLIZIZ;
            }
            return null;
        }
        return null;
    }

    @Override // com.bytedance.android.live.player.api.ILivePlayerRender
    public boolean isRenderViewRealVisible() {
        View selfView;
        IRenderView renderView;
        View selfView2;
        Rect rect = new Rect();
        IRenderView renderView2 = getRenderView();
        if (renderView2 != null && (selfView = renderView2.getSelfView()) != null && selfView.isShown() && (renderView = getRenderView()) != null && (selfView2 = renderView.getSelfView()) != null && selfView2.getGlobalVisibleRect(rect)) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient
    public boolean isVrEffectPlusVersion() {
        C0ZXR c0zxr;
        C902420ZLp c902420ZLpLIZLLL = getMVrEffectManager().LIZLLL();
        if (c902420ZLpLIZLLL != null && c902420ZLpLIZLLL.LIZ == 2) {
            return true;
        }
        LiveStreamData liveStreamData = this.playerContext.y;
        if (liveStreamData != null && (c0zxr = liveStreamData.LIZLLL) != null && c0zxr.LIZ() == 1) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient
    public void onForeground() {
        LiveRequest liveRequest;
        LivePlayerService livePlayerService = LivePlayerService.INSTANCE;
        if (((PlayerModularizationConfig) livePlayerService.getConfig(PlayerModularizationConfig.class)).getEnableV2() && (liveRequest = this.playerContext.i) != null) {
            liveRequest.LJIIIIZZ = false;
        }
        this.stateMachine.LJ(Event.Foreground.INSTANCE);
        Iterator<ILivePlayerEventObserver> it = livePlayerService.getEventObserver().iterator();
        while (it.hasNext()) {
            it.next().LIZIZ(this.stateMachine.LIZIZ());
        }
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient
    public boolean onMixedAudioDetected() {
        Iterator<Function0<Boolean>> it = this.onMixedAudioListener.iterator();
        while (it.hasNext()) {
            if (it.next().invoke().booleanValue()) {
                return true;
            }
        }
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient
    public void onRoomBackgroundV2() {
        Iterator<ILivePlayerEventObserver> it = LivePlayerService.INSTANCE.getEventObserver().iterator();
        while (it.hasNext()) {
            it.next().LIZ(this.stateMachine.LIZIZ(), getCurrentResolution(), this.outerPlayerContext.LIZJ);
        }
    }

    private final void clearObserversType2() {
        LifecycleRegistry lifecycleRegistry = this.playerContext.C;
        if (lifecycleRegistry.getCurrentState() != Lifecycle.State.INITIALIZED) {
            lifecycleRegistry.markState(Lifecycle.State.DESTROYED);
        }
        try {
            lifecycleRegistry.markState(Lifecycle.State.RESUMED);
        } catch (IllegalStateException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.pl.liv96", "cleobs2typ6", "java/lang/IllegalStateException", ProfileManager.VERSION);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("error_from", "clearObserversType2");
            String stackTraceString = Log.getStackTraceString(e);
            Intrinsics.checkNotNullExpressionValue(stackTraceString, "getStackTraceString(...)");
            linkedHashMap.put("trace", stackTraceString);
            reportError(linkedHashMap);
        }
    }

    private final boolean jumpSameStream() {
        boolean z;
        LivePlayerService livePlayerService = LivePlayerService.INSTANCE;
        if (((PlayerOptimizeConfig) livePlayerService.getConfig(PlayerOptimizeConfig.class)).getOptimizeSameStream() && context().LIZ()) {
            z = true;
        } else {
            z = false;
        }
        C0ZP4 c0zp4 = this.outerPlayerContext.LIZJ;
        LivePlayerScene.LIZ.getClass();
        if ((Intrinsics.areEqual(c0zp4, LivePlayerScene.LIZIZ) || !z) && !((PlayerShareConfig) livePlayerService.getConfig(PlayerShareConfig.class)).getJumpSameStreamScenes().contains(context().LIZIZ.LIZ()) && !this.extraSurfaceController.LJIJJ() && !context().LJ) {
            return false;
        }
        return true;
    }

    private final void updateSessionId() {
        if (((C0ZZ9) LivePlayerService.INSTANCE.getConfig(C0ZZ9.class)).LJI()) {
            C905480ZXj c905480ZXj = this.playerContext;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("01");
            sb.append(System.currentTimeMillis());
            Random random = new Random();
            StringBuilder sb2 = new StringBuilder();
            int i = 0;
            do {
                sb2.append("abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789".charAt(random.nextInt(62)));
                i++;
            } while (i < 6);
            String string = sb2.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            sb.append(string);
            String strRelease = StringBuilderCache.release(sb);
            c905480ZXj.getClass();
            Intrinsics.checkNotNullParameter(strRelease, "<set-?>");
            c905480ZXj.E = strRelease;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("updateSessionId ");
            sb3.append(this.playerContext.E);
            log$default(this, StringBuilderCache.release(sb3), null, false, 6, null);
        }
    }

    public final void checkRenderViewValid() {
        LivePlayerAppLogger livePlayerAppLogger;
        IRenderView renderView;
        View selfView;
        C905480ZXj c905480ZXj = this.playerContext;
        if (c905480ZXj.x == null && c905480ZXj.d == null) {
            if (getRenderView() != null && (renderView = getRenderView()) != null && (selfView = renderView.getSelfView()) != null && selfView.isShown()) {
                return;
            }
            log$default(this, "renderView is not valid", null, false, 2, null);
            C905720ZYh c905720ZYh = this.livePlayerLogger;
            if (c905720ZYh != null && (livePlayerAppLogger = c905720ZYh.LIZ) != null) {
                livePlayerAppLogger.LJIIIIZZ("render_view_invalid", new LinkedHashMap(), null);
            }
        }
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient
    public void closeWtnPlay() {
        String str;
        LivePlayerAppLogger livePlayerAppLogger;
        C670380QBd first;
        log$default(this, "LivePlayerClient.LiveRTCPlayer:closeWtnPlay", null, false, 6, null);
        Pair<C670380QBd, ? extends WtnPlayCallback> pair = this.playerContext.M;
        if (pair == null || (first = pair.getFirst()) == null || (str = first.LIZ) == null) {
            str = "";
        }
        C905480ZXj c905480ZXj = this.playerContext;
        c905480ZXj.M = null;
        ITTLivePlayer iTTLivePlayer = c905480ZXj.f2671m;
        if (iTTLivePlayer != null) {
            iTTLivePlayer.c0();
        }
        C905720ZYh c905720ZYh = this.livePlayerLogger;
        if (c905720ZYh != null && (livePlayerAppLogger = c905720ZYh.LIZ) != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("switch_to", "0");
            linkedHashMap.put("stream_id", str);
            livePlayerAppLogger.LJIIIIZZ("switch_player", linkedHashMap, null);
        }
    }

    @Override // com.bytedance.android.live.player.api.ILivePlayerStatus
    public void logEnd() {
        ILivePlayerHostService iLivePlayerHostServiceHostService;
        ConcurrentLinkedQueue concurrentLinkedQueue = (ConcurrentLinkedQueue) ((LinkedHashMap) C0ZZ2.LIZ).get(Integer.valueOf(hashCode()));
        if (concurrentLinkedQueue != null) {
            if (!concurrentLinkedQueue.contains("client-firstframe") && (iLivePlayerHostServiceHostService = LivePlayer.playerService().hostService()) != null) {
                iLivePlayerHostServiceHostService.teaLog("livesdk_abs_player_widget_room_error", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("error_code", "1000"), TuplesKt.to("msg", concurrentLinkedQueue.toString())));
            }
            concurrentLinkedQueue.clear();
        }
    }

    public final void onPrepared() {
        this.outerPlayerContext.LJIIL = null;
        this.eventController.onPrepare();
        C907750ZcY c907750ZcY = this.fadeAudioController;
        if (c907750ZcY != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("runPendingFadeInVolume, hasPendingVolumeIn=");
            sb.append(c907750ZcY.LJII);
            C0ZYQ.LIZ(StringBuilderCache.release(sb));
            if (c907750ZcY.LJII) {
                c907750ZcY.LJII = false;
                c907750ZcY.LIZ(c907750ZcY.LJI, c907750ZcY.LIZJ, c907750ZcY.LIZLLL, c907750ZcY.LJ, c907750ZcY.LJFF, true);
            }
        }
        C903550ZPy.LJ(0L, true, false, new ALambdaS853S0100000_22(this, 406), 5);
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient
    public void resetSmoothDoubleRenderSurface() {
        C0ZY6 c0zy6;
        boolean zLJI;
        LivePlayerView livePlayerView;
        C905480ZXj playerContext;
        IRenderView iRenderViewLIZ;
        SurfaceControlRenderManager surfaceControlRenderManager = this.surfaceControlRenderManager;
        if (surfaceControlRenderManager != null && (c0zy6 = surfaceControlRenderManager.b) != null && (zLJI = c0zy6.LJI())) {
            LivePlayerClient livePlayerClient = surfaceControlRenderManager.a.get();
            ViewParent parent = null;
            if (livePlayerClient != null && (playerContext = livePlayerClient.getPlayerContext()) != null && (iRenderViewLIZ = playerContext.LIZ()) != null) {
                parent = iRenderViewLIZ.getParent();
            }
            if ((parent instanceof LivePlayerView) && (livePlayerView = (LivePlayerView) parent) != null) {
                livePlayerView.removeAttachSurfaceViewListener(surfaceControlRenderManager.h);
            }
            if (zLJI) {
                return;
            }
        }
        C905480ZXj c905480ZXj = this.playerContext;
        ITTLivePlayer iTTLivePlayer = c905480ZXj.f2671m;
        if (iTTLivePlayer != null) {
            c905480ZXj.f.LJJJJJ.setValue(Boolean.TRUE);
            SurfaceHolder surfaceHolder = this.playerContext.x;
            if (surfaceHolder != null) {
                iTTLivePlayer.resetSurface(surfaceHolder);
            }
            Surface surface = this.playerContext.d;
            if (surface != null) {
                iTTLivePlayer.resetSurface(surface);
            }
        }
    }

    public final boolean enableHardwareBufferOutput$live_player_impl_release() {
        LivePlayerClient livePlayerClient;
        String strLIZ;
        C903530ZPw c903530ZPwContext;
        C0ZP4 c0zp4;
        SurfaceControlRenderManager surfaceControlRenderManager = this.surfaceControlRenderManager;
        if (surfaceControlRenderManager != null && surfaceControlRenderManager.d.LJFF() && ((livePlayerClient = surfaceControlRenderManager.a.get()) == null || !livePlayerClient.isVrLive())) {
            if (C915100ZoP.LIZIZ() == 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("isSupportVideoCodec2 ");
                sb.append(C915100ZoP.LIZIZ());
                surfaceControlRenderManager.LJIILIIL(StringBuilderCache.release(sb));
                LivePlayerClient livePlayerClient2 = surfaceControlRenderManager.a.get();
                if (livePlayerClient2 != null) {
                    livePlayerClient2.registerPlayerFeature(IPlayerFeature.LIZ.featureIntValue("hwb_is_support_c2", 1, 1));
                    return false;
                }
            } else {
                List<String> listLIZ = surfaceControlRenderManager.d.LIZ();
                if (listLIZ != null && !listLIZ.isEmpty()) {
                    List<String> listLIZ2 = surfaceControlRenderManager.d.LIZ();
                    if (listLIZ2 != null) {
                        LivePlayerClient livePlayerClient3 = surfaceControlRenderManager.a.get();
                        if (livePlayerClient3 == null || (c903530ZPwContext = livePlayerClient3.context()) == null || (c0zp4 = c903530ZPwContext.LIZIZ) == null || (strLIZ = c0zp4.LIZ()) == null) {
                            strLIZ = "undefined";
                        }
                        if (listLIZ2.contains(strLIZ)) {
                            return true;
                        }
                    }
                } else {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.bytedance.android.live.player.api.ILivePlayerControl
    public boolean release() {
        C905720ZYh c905720ZYh;
        LivePlayerExceptionLogger livePlayerExceptionLogger;
        C906630Zak c906630Zak;
        C0ZZ2.LIZ(hashCode(), "client-release");
        setHasFirstFrame(false);
        LivePlayerService livePlayerService = LivePlayerService.INSTANCE;
        if (((C0ZZQ) livePlayerService.getConfig(C0ZZQ.class)).LJI()) {
            return false;
        }
        InterfaceC905600ZXv interfaceC905600ZXv = this.spmLogger;
        if (interfaceC905600ZXv != null) {
            interfaceC905600ZXv.logCallStack(BuildConfig.BUILD_TYPE);
        }
        if (getStopBarrier()) {
            InterfaceC905600ZXv interfaceC905600ZXv2 = this.spmLogger;
            if (interfaceC905600ZXv2 != null) {
                interfaceC905600ZXv2.logLifeCycle("stop barrier enable! release failed!", null, true);
            }
            return false;
        }
        if (((PlayerBlackScreenMonitorConfig) livePlayerService.getConfig(PlayerBlackScreenMonitorConfig.class)).getCheckInStopOrRelease() && ((PlayerBlackScreenMonitorConfig) livePlayerService.getConfig(PlayerBlackScreenMonitorConfig.class)).getCheckBeforeStopOrRelease() && !isInDelayStopOrRelease() && (c905720ZYh = this.livePlayerLogger) != null && (livePlayerExceptionLogger = c905720ZYh.LIZLLL) != null && (c906630Zak = livePlayerExceptionLogger.LIZLLL) != null) {
            c906630Zak.LIZ(BuildConfig.BUILD_TYPE, false);
        }
        if (interceptSharePlayerOperation(true)) {
            return false;
        }
        this.outerPlayerContext.LJIILL = -1L;
        boolean zLJ = this.stateMachine.LJ(Event.Release.INSTANCE);
        livePlayerService.destroyClient(this);
        clearSurface();
        Iterator<ILivePlayerEventObserver> it = livePlayerService.getEventObserver().iterator();
        while (it.hasNext()) {
            it.next().onRelease();
        }
        this.onMixedAudioListener.clear();
        return zLJ;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00d8  */
    /* JADX WARN: Type inference failed for: r1v2, types: [T, android.graphics.Bitmap] */
    /* JADX WARN: Type inference failed for: r5v2, types: [T, android.graphics.Bitmap, java.lang.Object] */
    @Override // com.bytedance.android.live.player.api.ILivePlayerRender
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public kotlin.Pair<android.graphics.Bitmap, java.lang.Integer> getBitmapV2() {
        /*
            Method dump skipped, instructions count: 266
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.player.LivePlayerClient.getBitmapV2():kotlin.Pair");
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00b5  */
    @Override // com.bytedance.android.live.player.api.ILivePlayerStatus
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean supportHardwareBufferOutput() {
        /*
            Method dump skipped, instructions count: 322
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.player.LivePlayerClient.supportHardwareBufferOutput():boolean");
    }

    public final void setDynamicOpenTextureRender(boolean z) {
        this.isDynamicOpenTextureRender = z;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient
    public void setFrameCallback(IFrameCallback iFrameCallback) {
        this.mFrameCallback = iFrameCallback;
    }

    public void setHasFirstFrame(boolean z) {
        this.hasFirstFrame = z;
    }

    @Override // com.bytedance.android.live.player.api.ILivePlayerStatus
    public void setHasFirstFrameCacheForSurfaceView(boolean z) {
        this.hasFirstFrameCacheForSurfaceView = z;
    }

    public final void setHasRoiSr(Boolean bool) {
        this.hasRoiSr = bool;
    }

    public final void setRoiSrParams(C0ZYN c0zyn) {
        this.roiSrParams = c0zyn;
    }

    @Override // com.bytedance.android.live.player.api.ILivePlayerControl
    public void setStopBarrier(boolean z) {
        this.stopBarrier = z;
    }

    public final void setSurfaceIntercepted(Boolean bool) {
        this.surfaceIntercepted = bool;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient, com.bytedance.android.livesdkapi.roomplayer.ILivePlayerVRController
    public void gyroEnable(boolean z) {
        ILivePlayerVRController iLivePlayerVRController = this.vrController;
        if (iLivePlayerVRController != null) {
            iLivePlayerVRController.gyroEnable(z);
        }
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient, com.bytedance.android.livesdkapi.roomplayer.ILivePlayerVRController
    public void recenter(boolean z) {
        ILivePlayerVRController iLivePlayerVRController = this.vrController;
        if (iLivePlayerVRController != null) {
            iLivePlayerVRController.recenter(z);
        }
    }

    @Override // com.bytedance.android.live.player.api.ILivePlayerStatus
    public void setEnableBackgroundStop(boolean z) {
        this.enableBackgroundStop = z;
        this.playerContext.q = z;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerVRController
    public void setGyroStatusInitial(int i) {
        ILivePlayerVRController iLivePlayerVRController = this.vrController;
        if (iLivePlayerVRController != null) {
            iLivePlayerVRController.setGyroStatusInitial(i);
        }
    }

    public final void setIdentifier(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.identifier = str;
    }

    @Override // com.bytedance.android.live.player.api.ILivePlayerStatus
    public void setShouldDestroy(boolean z) {
        this.shouldDestroy = z;
        this.playerContext.o = z;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient, com.bytedance.android.livesdkapi.roomplayer.ILivePlayerVRController
    public void setVrDirectMode(int i) {
        ILivePlayerVRController iLivePlayerVRController = this.vrController;
        if (iLivePlayerVRController != null) {
            iLivePlayerVRController.setVrDirectMode(i);
        }
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient, com.bytedance.android.livesdkapi.roomplayer.ILivePlayerVRController
    public void setVrFovParsed(boolean z) {
        ILivePlayerVRController iLivePlayerVRController = this.vrController;
        if (iLivePlayerVRController != null) {
            iLivePlayerVRController.setVrFovParsed(z);
        }
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient
    public boolean stopAndRelease(Context context) {
        return release();
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient, com.bytedance.android.livesdkapi.roomplayer.ILivePlayerVRController
    public void toggleVr(boolean z) {
        ILivePlayerVRController iLivePlayerVRController = this.vrController;
        if (iLivePlayerVRController != null) {
            iLivePlayerVRController.toggleVr(z);
        }
    }

    @Override // com.bytedance.android.live.player.api.ILivePlayerStatus
    public void updateIdentifier(String newIdentifier) {
        Intrinsics.checkNotNullParameter(newIdentifier, "newIdentifier");
        this.identifier = newIdentifier;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient
    public void updateVrEffectLayerStatus(List<Integer> list) {
        getMVrEffectManager().LJII(list);
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient, com.bytedance.android.livesdkapi.roomplayer.ILivePlayerVRController
    public void vrWatchMode(int i) {
        ILivePlayerVRController iLivePlayerVRController = this.vrController;
        if (iLivePlayerVRController != null) {
            iLivePlayerVRController.vrWatchMode(i);
        }
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient
    public void addMixedAudioHandler(Function0<Boolean> handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.onMixedAudioListener.add(handler);
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerVRController
    public boolean checkSeiRawForVrMode(String seiRaw) {
        Intrinsics.checkNotNullParameter(seiRaw, "seiRaw");
        ILivePlayerVRController iLivePlayerVRController = this.vrController;
        if (iLivePlayerVRController != null) {
            return iLivePlayerVRController.checkSeiRawForVrMode(seiRaw);
        }
        return true;
    }

    @Override // com.bytedance.android.live.player.api.ILivePlayerControl
    public void enableRTMPauseUseStop(boolean z) {
        ITTLivePlayer iTTLivePlayer = this.playerContext.f2671m;
        if (iTTLivePlayer != null) {
            iTTLivePlayer.enableRTMPauseUseStop(z);
        }
    }

    @Override // com.bytedance.android.live.player.api.ILivePlayerControl
    public void executeCommand(C906110ZZu c906110ZZu) {
        ITTLivePlayer iTTLivePlayer;
        if (c906110ZZu != null && (iTTLivePlayer = this.playerContext.f2671m) != null) {
            iTTLivePlayer.executeCommand(c906110ZZu);
        }
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient
    public Object getObjectOption(int i) {
        ITTLivePlayer iTTLivePlayer = this.playerContext.f2671m;
        if (iTTLivePlayer != null) {
            return iTTLivePlayer.getObjectOption(i);
        }
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient
    public void ignoreLossAudioFocus(boolean z) {
        C0ZYS c0zys = this.playerContext.e;
        if (c0zys != null) {
            c0zys.LIZ(z);
        }
    }

    public final void onAudioPtsUpdate(long j) {
        C903550ZPy.LJ(0L, true, false, new ALambdaS79S0100100_22(this, j, 1), 5);
    }

    public final void onBinarySeiUpdate(ByteBuffer byteBuffer) {
        C903550ZPy.LJ(0L, true, false, new ALambdaS547S0200000_22(this, byteBuffer, 102), 5);
    }

    public final void onResolutionDegrade(String str) {
        C903550ZPy.LJ(0L, true, false, new ALambdaS198S1100000_22(this, str, 5), 5);
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient, com.bytedance.android.livesdkapi.roomplayer.ILivePlayerVRController
    public void onTouchEvent(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        ILivePlayerVRController iLivePlayerVRController = this.vrController;
        if (iLivePlayerVRController != null) {
            iLivePlayerVRController.onTouchEvent(event);
        }
    }

    public final void onVideoPtsUpdate(long j) {
        C903550ZPy.LJ(0L, true, false, new ALambdaS79S0100100_22(this, j, 3), 5);
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient
    public <T> void registerPlayerFeature(IPlayerFeature<T> feature) {
        Intrinsics.checkNotNullParameter(feature, "feature");
        C905530ZXo c905530ZXo = this.featureManager;
        if (c905530ZXo != null) {
            c905530ZXo.LIZ.add(feature);
        }
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient
    public void removeMixedAudioHandler(Function0<Boolean> handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.onMixedAudioListener.remove(handler);
    }

    @Override // com.bytedance.android.live.player.api.ILivePlayerControl
    public void setDsharpen(boolean z) {
        ITTLivePlayer iTTLivePlayer = this.playerContext.f2671m;
        if (iTTLivePlayer != null) {
            iTTLivePlayer.Y(z);
        }
    }

    @Override // com.bytedance.android.live.player.api.ILivePlayerControl
    public void setDsr(boolean z) {
        ITTLivePlayer iTTLivePlayer = this.playerContext.f2671m;
        if (iTTLivePlayer != null) {
            iTTLivePlayer.l0(z);
        }
    }

    @Override // com.bytedance.android.live.player.api.ILivePlayerControl
    public void setEnablePtsRollback(boolean z) {
        ITTLivePlayer iTTLivePlayer = this.playerContext.f2671m;
        if (iTTLivePlayer != null) {
            iTTLivePlayer.j0(z);
        }
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient
    public void setEnableSr(boolean z) {
        C903550ZPy.LJ(0L, true, false, new ALambdaS135S0110000_22(this, z, 13), 5);
    }

    @Override // com.bytedance.android.live.player.api.ILivePlayerRender
    public void setImageLayout(int i) {
        ITTLivePlayer iTTLivePlayer = this.playerContext.f2671m;
        if (iTTLivePlayer != null) {
            iTTLivePlayer.setImageLayout(i);
        }
    }

    @Override // com.bytedance.android.live.player.api.ILivePlayerControl
    public void setIsPrePlay(boolean z) {
        C903550ZPy.LJ(0L, true, false, new ALambdaS135S0110000_22(this, z, 14), 5);
    }

    @Override // com.bytedance.android.live.player.api.ILivePlayerControl
    public void setLiveRoomState(boolean z) {
        ITTLivePlayer iTTLivePlayer = this.playerContext.f2671m;
        if (iTTLivePlayer != null) {
            iTTLivePlayer.setLiveRoomState(z);
        }
    }

    @Override // com.bytedance.android.live.player.api.ILivePlayerControl
    public void setPlayerVolumeWithAnim(float f) {
        ITTLivePlayer iTTLivePlayer = this.playerContext.f2671m;
        if (iTTLivePlayer != null) {
            iTTLivePlayer.setPlayerVolume(f);
        }
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient
    public void setPreplayShow(int i) {
        C903550ZPy.LJ(0L, true, false, new ALambdaS166S0101000_22(this, i, 6), 5);
    }

    @Override // com.bytedance.android.live.player.api.ILivePlayerRender
    public void setSetSurfaceInterceptor(ISetSurfaceInterceptor iSetSurfaceInterceptor) {
        ITTLivePlayer iTTLivePlayer = this.playerContext.f2671m;
        if (iTTLivePlayer != null) {
            iTTLivePlayer.setSetSurfaceInterceptor(iSetSurfaceInterceptor);
        }
        if (iSetSurfaceInterceptor != null) {
            this.surfaceIntercepted = Boolean.TRUE;
        }
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient
    public void setUseScene(C0ZP4 scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.outerPlayerContext.LIZIZ(scene);
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient
    public void setVrEffectLiteMode(int i) {
        ITTLivePlayer iTTLivePlayer = this.playerContext.f2671m;
        if (iTTLivePlayer != null) {
            iTTLivePlayer.h0(i);
        }
    }

    @Override // com.bytedance.android.live.player.api.ILivePlayerControl
    public void switchResolution(String resolutionKey) {
        Intrinsics.checkNotNullParameter(resolutionKey, "resolutionKey");
        switchResolution(resolutionKey, "fallback_reason", null);
    }

    @Override // com.bytedance.android.live.player.api.ILivePlayerControl
    public void switchStreamData(String streamData) throws JSONException {
        Intrinsics.checkNotNullParameter(streamData, "streamData");
        switchStreamData(streamData, null);
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient
    public void updateBizDomain(String bizDomain) {
        C905790ZYo c905790ZYo;
        Intrinsics.checkNotNullParameter(bizDomain, "bizDomain");
        C905720ZYh c905720ZYh = this.livePlayerLogger;
        if (c905720ZYh != null && (c905790ZYo = c905720ZYh.LJFF) != null) {
            c905790ZYo.LJIIIIZZ = bizDomain;
        }
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient
    public void updatePicoInfo(JSONObject jSONObject) {
        ITTLivePlayer iTTLivePlayer = this.playerContext.f2671m;
        if (iTTLivePlayer != null) {
            iTTLivePlayer.updatePicoInfo(jSONObject);
        }
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient
    public void updateVRBgImage(JSONObject jSONObject) {
        ITTLivePlayer iTTLivePlayer = this.playerContext.f2671m;
        if (iTTLivePlayer != null) {
            iTTLivePlayer.Z(jSONObject);
        }
    }

    private final void updateRequest(LiveRequest liveRequest) {
        C905480ZXj c905480ZXj = this.playerContext;
        c905480ZXj.D = null;
        c905480ZXj.i = liveRequest;
        c905480ZXj.e = this.audioFocusController;
        ILivePlayerVRController iLivePlayerVRController = this.vrController;
        if (iLivePlayerVRController != null) {
            iLivePlayerVRController.setVrFovParsed(false);
        }
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerMonitor
    public void assembleStabilityParams(HashMap<String, String> mapOut) {
        C905790ZYo c905790ZYo;
        Intrinsics.checkNotNullParameter(mapOut, "mapOut");
        C905720ZYh c905720ZYh = this.livePlayerLogger;
        if (c905720ZYh != null && (c905790ZYo = c905720ZYh.LJFF) != null) {
            c905790ZYo.LJIIIZ(true, mapOut);
        }
    }

    @Override // com.bytedance.android.live.player.api.ILivePlayerStatus
    public void callLog(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("widget-");
        sb.append(msg);
        C0ZZ2.LIZ(hashCode(), StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient
    public ILivePlayerExtraRenderController extraRenderController(Integer num) {
        if (num != null && num.intValue() == 0) {
            return this.extraSurfaceController;
        }
        return this.revenueExtraRenderContext;
    }

    @Override // com.bytedance.android.live.player.api.ILivePlayerStatus
    public boolean isSupportResolutionSwitch(String resolution) {
        Intrinsics.checkNotNullParameter(resolution, "resolution");
        ITTLivePlayer iTTLivePlayer = this.playerContext.f2671m;
        if (iTTLivePlayer == null || !iTTLivePlayer.isSupportResolutionSwitch(resolution)) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.live.player.api.ILivePlayerControl
    public void notifyEventForSharePlayer(Function1<? super LifecycleOwner, Unit> function1) {
        IRoomEventHub eventHub = getEventHub();
        eventHub.getVideoSizeChanged().setValue(eventHub.getVideoSizeChanged().getValue());
    }

    public final void onAudioRenderStall(int i) {
        this.eventController.onStallEvent(3001);
        C903550ZPy.LJ(0L, true, false, new ALambdaS166S0101000_22(this, i, 4), 5);
    }

    public final void onAudioRenderStallNew(long j) {
        this.eventController.onStallEvent(3002);
        C903550ZPy.LJ(0L, true, false, new ALambdaS79S0100100_22(this, j, 2), 5);
    }

    public final void onTextureRenderDrawFrame(Surface surface) {
        if (this.mFrameCallback != null) {
            C903550ZPy.LJ(0L, true, false, new ALambdaS547S0200000_22(this, surface, 104), 5);
        }
        checkSurfaceReady(surface);
    }

    public final void onVideoRenderStall(int i) {
        this.eventController.onStallEvent(2001);
        C903550ZPy.LJ(0L, true, false, new ALambdaS166S0101000_22(this, i, 5), 5);
    }

    public final void onVideoRenderStallNew(long j) {
        this.eventController.onStallEvent(2002);
        C903550ZPy.LJ(0L, true, false, new ALambdaS79S0100100_22(this, j, 4), 5);
    }

    @Override // X.C0ZOS
    public void onVrStreamEnable(boolean z) {
        toggleVr(z);
        getEventHub().getVrStreamEnable().postValue(Boolean.valueOf(z));
        IRenderView iRenderViewLIZ = this.playerContext.LIZ();
        if (iRenderViewLIZ != null) {
            iRenderViewLIZ.setVrMode(z);
        }
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient
    public boolean preCreateSurface(Context activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.stateMachine.LJ(new Event.Prepare.PreCreateSurface(activity));
        return this.playerContext.n;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient
    public void registerMuteAudioCheck(Function0<Pair<Integer, String>> handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        C905540ZXp c905540ZXp = this.abnormalMuteChecker;
        if (c905540ZXp != null) {
            c905540ZXp.LJ.put(handler, Boolean.TRUE);
        }
    }

    @Override // com.bytedance.android.live.player.api.ILivePlayerRender
    public boolean roiSrUsed(boolean z) {
        Boolean boolValueOf;
        if (z) {
            C0ZYN c0zyn = this.roiSrParams;
            if (c0zyn != null) {
                boolValueOf = Boolean.valueOf(c0zyn.LIZ);
            } else {
                return false;
            }
        } else {
            boolValueOf = this.hasRoiSr;
        }
        if (boolValueOf != null) {
            return boolValueOf.booleanValue();
        }
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient
    public void setApplicationContext(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (this.context == null) {
            this.context = context;
            this.playerContext.a = context;
            this.playerBuilder.LIZ = context;
        }
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient
    public void setAutoResolutionState(int i) {
        C905480ZXj c905480ZXj = this.playerContext;
        c905480ZXj.u = i;
        if (i == 1) {
            ITTLivePlayer iTTLivePlayer = c905480ZXj.f2671m;
            if (iTTLivePlayer != null) {
                iTTLivePlayer.setAutoResolutionState(1);
                return;
            }
            return;
        }
        ITTLivePlayer iTTLivePlayer2 = c905480ZXj.f2671m;
        if (iTTLivePlayer2 == null) {
            return;
        }
        iTTLivePlayer2.setAutoResolutionState(0);
    }

    @Override // com.bytedance.android.live.player.api.ILivePlayerControl
    public void setProcessAudioAddr(long j) {
        C903550ZPy.LJ(0L, false, false, new ALambdaS79S0100100_22(this, j, 5), 7);
        this.playerContext.getClass();
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient
    public void setSurfaceControl(SurfaceControl surfaceControl) {
        ITTLivePlayer iTTLivePlayer;
        if (Build.VERSION.SDK_INT >= 29) {
            C905480ZXj c905480ZXj = this.playerContext;
            if (c905480ZXj != null && (iTTLivePlayer = c905480ZXj.f2671m) != null) {
                iTTLivePlayer.setSurfaceControl(surfaceControl);
            }
            C0ZZ2.LIZ(hashCode(), "client-setSurfaceControl");
        }
    }

    @Override // com.bytedance.android.live.player.api.ILivePlayerRender
    public void setSurfaceDisplay(Surface surface) {
        ITTLivePlayer iTTLivePlayer = this.playerContext.f2671m;
        if (iTTLivePlayer != null) {
            iTTLivePlayer.setSurfaceDisplay(surface);
        }
        internalSetSurface(surface);
        C0ZZ2.LIZ(hashCode(), "client-setSurfaceDisplay");
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient
    public void unRegisterMuteAudioCheck(Function0<Pair<Integer, String>> handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        C905540ZXp c905540ZXp = this.abnormalMuteChecker;
        if (c905540ZXp != null) {
            c905540ZXp.LJ.remove(handler);
            if (c905540ZXp.LJ.isEmpty()) {
                c905540ZXp.LIZIZ();
            }
        }
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient
    public void updateContextPage(View view) {
        C905790ZYo c905790ZYo;
        Intrinsics.checkNotNullParameter(view, "view");
        C905720ZYh c905720ZYh = this.livePlayerLogger;
        if (c905720ZYh != null && (c905790ZYo = c905720ZYh.LJFF) != null) {
            c905790ZYo.LJIJI(view);
        }
    }

    private final void checkSurfaceReady(Surface surface) {
        if (Intrinsics.areEqual(getEventHub().getAllSurfaceReadyFirstFrameRender().getValue(), Boolean.TRUE)) {
            return;
        }
        C903550ZPy.LJ(0L, false, false, new ALambdaS547S0200000_22(this, surface, 101), 7);
    }

    private final void clearSurfaceInfo(IRenderView iRenderView) {
        if ((iRenderView instanceof TextureView) && iRenderView != null) {
            C905480ZXj c905480ZXj = this.playerContext;
            c905480ZXj.x = null;
            c905480ZXj.l = null;
            if (((PlayerConfig) LivePlayerService.INSTANCE.getConfig(PlayerConfig.class)).getFixSurfaceViewCLearWhenBind()) {
                setDisplay(null);
            }
        }
        if ((iRenderView instanceof SurfaceView) && iRenderView != null) {
            C905480ZXj c905480ZXj2 = this.playerContext;
            c905480ZXj2.d = null;
            c905480ZXj2.c = null;
        }
    }

    private final boolean interceptSharePlayerOperation(boolean z) {
        if (((PlayerModularizationConfig) LivePlayerService.INSTANCE.getConfig(PlayerModularizationConfig.class)).getEnableV2()) {
            Iterator<WeakReference<C0ZYO>> it = this.stopAndReleaseInterceptors.iterator();
            while (it.hasNext()) {
                WeakReference<C0ZYO> next = it.next();
                if (next.get() == null) {
                    this.stopAndReleaseInterceptors.remove(next);
                } else {
                    C0ZYO c0zyo = next.get();
                    if (c0zyo != null && c0zyo.interceptStopOrRelease(z)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    private final void internalSetExtraSurface(Surface surface) {
        int iHashCode;
        Map<Integer, Boolean> map = this.extraSurfaces;
        int iHashCode2 = 0;
        if (surface != null) {
            iHashCode = surface.hashCode();
        } else {
            iHashCode = 0;
        }
        if (map.containsKey(Integer.valueOf(iHashCode))) {
            return;
        }
        Map<Integer, Boolean> map2 = this.extraSurfaces;
        if (surface != null) {
            iHashCode2 = surface.hashCode();
        }
        Integer numValueOf = Integer.valueOf(iHashCode2);
        Boolean bool = Boolean.FALSE;
        map2.put(numValueOf, bool);
        getEventHub().getExtraSurfaceReadyFirstFrameRender().setValue(bool);
        getEventHub().getAllSurfaceReadyFirstFrameRender().setValue(bool);
    }

    private final void internalSetSurface(Surface surface) {
        if (Intrinsics.areEqual(this.mainSurface, surface)) {
            return;
        }
        this.mainSurface = surface;
        MutableLiveData<Boolean> mainSurfaceReadyFirstFrameRender = getEventHub().getMainSurfaceReadyFirstFrameRender();
        Boolean bool = Boolean.FALSE;
        mainSurfaceReadyFirstFrameRender.setValue(bool);
        getEventHub().getAllSurfaceReadyFirstFrameRender().setValue(bool);
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient
    public void addSharePlayerController(C0ZYO interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addSharePlayerController(), interceptor`s hash is ");
        sb.append(interceptor.hashCode());
        sb.append(", before adding, current stopAndReleaseInterceptors`s size is ");
        sb.append(this.stopAndReleaseInterceptors.size());
        C0ZZ2.LJI(StringBuilderCache.release(sb));
        this.stopAndReleaseInterceptors.add(new WeakReference<>(interceptor));
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient
    public InterfaceC903780ZQv createExtraRenderView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (this.gameExtraPlayerController.LJFF) {
            return new GameExtraPlayerView(context, this.gameExtraPlayerController);
        }
        if (this.extraSurfaceController.isGameRoom()) {
            return new GameExtraRenderView(context, this.extraSurfaceController);
        }
        if (this.multiRenderController.LIZLLL) {
            return new MultiRenderView(context, this.multiRenderController);
        }
        return null;
    }

    @Override // com.bytedance.android.live.player.api.ILivePlayerControl
    public void disableVideoRender(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("disableVideoRender() ");
        sb.append(z);
        log$default(this, StringBuilderCache.release(sb), null, false, 6, null);
        ITTLivePlayer iTTLivePlayer = this.playerContext.f2671m;
        if (iTTLivePlayer != null) {
            iTTLivePlayer.G(z);
        }
    }

    @Override // com.bytedance.android.live.player.api.ILivePlayerRender
    public boolean forceDrawOnceWhenSwitchSurface(boolean z) {
        if (isTextureRender() && Intrinsics.areEqual(getEventHub().getFirstFrame().getValue(), Boolean.TRUE)) {
            ITTLivePlayer iTTLivePlayer = this.playerContext.f2671m;
            if (iTTLivePlayer != null) {
                iTTLivePlayer.forceDrawOnceWhenSwitchSurface(z);
                return true;
            }
            return true;
        }
        return false;
    }

    public final JSONObject getStreamDataObject(String str) {
        JSONObject streamDataJsonObject;
        try {
            ILivePlayerHostService iLivePlayerHostServiceHostService = LivePlayerService.INSTANCE.hostService();
            if (iLivePlayerHostServiceHostService == null || (streamDataJsonObject = iLivePlayerHostServiceHostService.getStreamDataJsonObject(str)) == null) {
                return new JSONObject(str);
            }
            return streamDataJsonObject;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.pl.liv96", "gstr1dob", "java/lang/Exception", ProfileManager.VERSION);
            return new JSONObject();
        }
    }

    @Override // com.bytedance.android.live.player.api.ILivePlayerControl
    public void mute(String callStack) {
        InterfaceC905600ZXv interfaceC905600ZXv;
        Intrinsics.checkNotNullParameter(callStack, "callStack");
        this.eventController.LJ();
        InterfaceC905600ZXv interfaceC905600ZXv2 = this.spmLogger;
        if (interfaceC905600ZXv2 != null) {
            interfaceC905600ZXv2.logCallStack("mute");
        }
        C903550ZPy.LJ(0L, true, false, new ALambdaS198S1100000_22(this, callStack, 3), 5);
        if (!isMute() && (interfaceC905600ZXv = this.spmLogger) != null) {
            interfaceC905600ZXv.logCallStack("mute");
        }
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient
    public void removeEventListener(InterfaceC905580ZXt listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        LivePlayerEventController livePlayerEventController = this.eventController;
        livePlayerEventController.getClass();
        if (((Boolean) livePlayerEventController.b.getValue()).booleanValue()) {
            livePlayerEventController.a.remove(new C0ZYD(listener));
        }
    }

    @Override // com.bytedance.android.live.player.api.ILivePlayerRender
    public void saveFrame(Function1<? super Bitmap, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (((PlayerSurfaceRenderConfig) LivePlayerService.INSTANCE.getConfig(PlayerSurfaceRenderConfig.class)).LIZIZ()) {
            getBitmap(callback);
            return;
        }
        ITTLivePlayer iTTLivePlayer = this.playerContext.f2671m;
        if (iTTLivePlayer == null) {
            return;
        }
        iTTLivePlayer.saveFrame(new ALambdaS495S0200000_22(this, (LivePlayerClient) callback, (Function1<? super Bitmap, Unit>) 54));
    }

    @Override // com.bytedance.android.live.player.api.ILivePlayerControl
    public void seekBy(int i) {
        ITTLivePlayer iTTLivePlayer = this.playerContext.f2671m;
        if (iTTLivePlayer != null) {
            iTTLivePlayer.seekBy(i);
        }
        this.stateMachine.LJ(new Event.Prepare.Reset(""));
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient
    public void setAudioChannelExpand(C905990ZZi params) {
        Intrinsics.checkNotNullParameter(params, "params");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("set AudioChannelExpand stragety ");
        sb.append(params);
        log$default(this, StringBuilderCache.release(sb), null, false, 6, null);
        C905480ZXj c905480ZXj = this.playerContext;
        c905480ZXj.F.LIZLLL = params;
        ITTLivePlayer iTTLivePlayer = c905480ZXj.f2671m;
        if (iTTLivePlayer != null) {
            iTTLivePlayer.setAudioChannelExpand(params);
        }
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient
    public void setAudioStereo(C906000ZZj audioStereoParams) {
        Intrinsics.checkNotNullParameter(audioStereoParams, "audioStereoParams");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("set audio stereo params, value");
        sb.append(audioStereoParams);
        log$default(this, StringBuilderCache.release(sb), null, false, 6, null);
        C905480ZXj c905480ZXj = this.playerContext;
        c905480ZXj.F.LIZJ = audioStereoParams;
        ITTLivePlayer iTTLivePlayer = c905480ZXj.f2671m;
        if (iTTLivePlayer != null) {
            iTTLivePlayer.setAudioStereo(audioStereoParams);
        }
    }

    @Override // com.bytedance.android.live.player.api.ILivePlayerControl
    public void setPlayerVolume(float f) {
        C907750ZcY c907750ZcY = this.fadeAudioController;
        if (c907750ZcY != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setPlayerVolume: volume=");
            sb.append(f);
            ALog.i("FadeAudio", StringBuilderCache.release(sb));
            Animator animator = c907750ZcY.LIZIZ;
            if (animator != null && true == animator.isRunning()) {
                C0ZYQ.LIZ("cancel on user changed volume");
                Animator animator2 = c907750ZcY.LIZIZ;
                if (animator2 != null) {
                    animator2.cancel();
                }
            }
        }
        ITTLivePlayer iTTLivePlayer = this.playerContext.f2671m;
        if (iTTLivePlayer != null) {
            iTTLivePlayer.setPlayerVolume(f);
        }
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient
    public void setVolumeBalanceParams(VolumeBalanceParams volumeBalanceParams) {
        Intrinsics.checkNotNullParameter(volumeBalanceParams, "volumeBalanceParams");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("set volume balance params, value");
        sb.append(volumeBalanceParams);
        log$default(this, StringBuilderCache.release(sb), null, false, 6, null);
        C0ZYK c0zyk = this.playerContext.F;
        c0zyk.getClass();
        c0zyk.LIZ = volumeBalanceParams;
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient
    public void setVolumeGain(C906070ZZq params) {
        Intrinsics.checkNotNullParameter(params, "params");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("set volume gain ");
        sb.append(params);
        log$default(this, StringBuilderCache.release(sb), null, false, 6, null);
        C905480ZXj c905480ZXj = this.playerContext;
        c905480ZXj.F.LIZIZ = params;
        ITTLivePlayer iTTLivePlayer = c905480ZXj.f2671m;
        if (iTTLivePlayer != null) {
            iTTLivePlayer.setVolumeGain(params);
        }
    }

    @Override // com.bytedance.android.live.player.api.ILivePlayerControl
    public void unmute(String callStack) {
        Intrinsics.checkNotNullParameter(callStack, "callStack");
        this.eventController.LJFF();
        InterfaceC905600ZXv interfaceC905600ZXv = this.spmLogger;
        if (interfaceC905600ZXv != null) {
            interfaceC905600ZXv.logCallStack("unmute");
        }
        C903550ZPy.LJ(0L, true, false, new ALambdaS198S1100000_22(this, callStack, 6), 5);
    }

    @Override // com.bytedance.android.live.player.api.ILivePlayerControl
    public void updateVideoStreamTransmissionStateIfPossible(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioOnlyABR -- updateVideoStreamTransmissionStateIfPossible(");
        sb.append(z);
        sb.append(") for ");
        sb.append(getPullStreamData());
        log$default(this, StringBuilderCache.release(sb), null, false, 6, null);
        ITTLivePlayer iTTLivePlayer = this.playerContext.f2671m;
        if (iTTLivePlayer != null) {
            iTTLivePlayer.updateVideoStreamTransmissionStateIfPossible(z);
        }
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient
    public void updateVrEffectContextId(String contextId) {
        Intrinsics.checkNotNullParameter(contextId, "contextId");
        C0ZNT mVrEffectManager = getMVrEffectManager();
        mVrEffectManager.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateContextId effectInfo:");
        sb.append(mVrEffectManager.LIZLLL);
        sb.append(" contextId:");
        sb.append(contextId);
        C0ZZ2.LIZJ("LiveVrEffect", StringBuilderCache.release(sb));
        C902420ZLp c902420ZLp = mVrEffectManager.LIZLLL;
        if (c902420ZLp != null) {
            if (contextId.length() > 0) {
                c902420ZLp.LJI = contextId;
            }
            mVrEffectManager.LJII(null);
        }
    }

    private final void reportError(Map<String, String> map) {
        LivePlayerAppLogger livePlayerAppLogger;
        C905790ZYo c905790ZYo;
        HashMap map2 = new HashMap();
        map2.putAll(map);
        C905720ZYh c905720ZYh = this.livePlayerLogger;
        if (c905720ZYh != null && (c905790ZYo = c905720ZYh.LJFF) != null) {
            c905790ZYo.LJIIIZ(true, map2);
        }
        C905720ZYh c905720ZYh2 = this.livePlayerLogger;
        if (c905720ZYh2 != null && (livePlayerAppLogger = c905720ZYh2.LIZ) != null) {
            livePlayerAppLogger.LJIIIIZZ("live_player_error", map2, null);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("client-onError ");
        sb.append(map.get("error_code"));
        C0ZZ2.LIZ(hashCode(), StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient
    public void changeRenderView(IRenderView view) {
        InterfaceC905600ZXv interfaceC905600ZXv;
        C905790ZYo c905790ZYo;
        Intrinsics.checkNotNullParameter(view, "view");
        this.playerContext.LJ(view);
        C905720ZYh c905720ZYh = this.livePlayerLogger;
        if (c905720ZYh != null && (c905790ZYo = c905720ZYh.LJFF) != null) {
            c905790ZYo.LJIJI(getPlayerViewParent());
        }
        clearSurfaceInfo(view);
        if (this.stateMachine.LJ(Event.ChangeRenderView.INSTANCE) && (interfaceC905600ZXv = this.spmLogger) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("change render view : ");
            sb.append(view.hashCode());
            interfaceC905600ZXv.logLifeCycle(StringBuilderCache.release(sb), null, true);
        }
        ActivityLeakChecker activityLeakChecker = this.activityLeakChecker;
        if (activityLeakChecker != null) {
            activityLeakChecker.LIZIZ(view.getContext());
        }
        C0ZZ2.LIZ(hashCode(), "client-bindrenderview");
    }

    public final void onError(LiveError liveError) {
        String str;
        String string;
        String string2;
        if (liveError == null) {
            return;
        }
        int i = liveError.code;
        if (i != 0) {
            str = "prepare_failed";
        } else {
            str = "media_error";
        }
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("error_code", String.valueOf(i)), TuplesKt.to("error_description", str));
        Map map = liveError.info;
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                Object key = entry.getKey();
                if (key != null && (string = key.toString()) != null) {
                    Object value = entry.getValue();
                    if (value == null || (string2 = value.toString()) == null) {
                        string2 = "";
                    }
                    mapMutableMapOf.put(string, string2);
                }
            }
        }
        reportError(mapMutableMapOf);
        C903550ZPy.LJ(0L, true, false, new ALambdaS198S1100000_22(this, GsonProtectorUtils.toJson(PlayerGsonHelper.LIZ(), mapMutableMapOf), 4), 5);
    }

    public final void onFirstFrame(boolean z) {
        ILivePlayerHostService iLivePlayerHostServiceHostService;
        int playerThreadPriorityAfterFrame;
        ITTLivePlayer iTTLivePlayer;
        setHasFirstFrame(z);
        this.eventController.onFirstFrame();
        C903550ZPy.LJ(0L, true, false, new ALambdaS135S0110000_22(this, z, 12), 5);
        LivePlayerService livePlayerService = LivePlayerService.INSTANCE;
        boolean enablePlayerThreadDynamic = ((PlayerOptimizeConfig) livePlayerService.getConfig(PlayerOptimizeConfig.class)).getEnablePlayerThreadDynamic();
        if (z) {
            if (enablePlayerThreadDynamic && ((PlayerOptimizeConfig) livePlayerService.getConfig(PlayerOptimizeConfig.class)).getPlayerThreadPriority() != (playerThreadPriorityAfterFrame = ((PlayerOptimizeConfig) livePlayerService.getConfig(PlayerOptimizeConfig.class)).getPlayerThreadPriorityAfterFrame()) && (iTTLivePlayer = this.playerContext.f2671m) != null) {
                iTTLivePlayer.S(playerThreadPriorityAfterFrame);
            }
            if (((PlayerOptimizeConfig) livePlayerService.getConfig(PlayerOptimizeConfig.class)).getJatoCpuCoreRest() && (iLivePlayerHostServiceHostService = livePlayerService.hostService()) != null) {
                iLivePlayerHostServiceHostService.doJatoRestCore();
            }
        }
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient
    public void removeSharePlayerController(C0ZYO intercept) {
        Intrinsics.checkNotNullParameter(intercept, "intercept");
        Iterator<WeakReference<C0ZYO>> it = this.stopAndReleaseInterceptors.iterator();
        Integer numValueOf = null;
        WeakReference<C0ZYO> weakReference = null;
        while (it.hasNext()) {
            WeakReference<C0ZYO> next = it.next();
            if (Intrinsics.areEqual(next.get(), intercept)) {
                weakReference = next;
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("removeSharePlayerController(), interceptor`s hash is ");
        if (weakReference != null) {
            numValueOf = Integer.valueOf(weakReference.hashCode());
        }
        sb.append(numValueOf);
        sb.append(", after removing, current stopAndReleaseInterceptors`s size is ");
        sb.append(this.stopAndReleaseInterceptors.size());
        C0ZZ2.LJI(StringBuilderCache.release(sb));
        if (weakReference != null) {
            this.stopAndReleaseInterceptors.remove(weakReference);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x004e A[Catch: Exception -> 0x0065, PHI: r3
      0x004e: PHI (r3v8 java.lang.String) = (r3v1 java.lang.String), (r3v9 java.lang.String) binds: [B:26:0x004c, B:24:0x0049] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {Exception -> 0x0065, blocks: (B:20:0x0041, B:23:0x0047, B:27:0x004e, B:35:0x005c, B:38:0x0061, B:31:0x0055), top: B:43:0x0041 }] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0052 A[PHI: r3
      0x0052: PHI (r3v7 java.lang.String) = (r3v1 java.lang.String), (r3v8 java.lang.String) binds: [B:26:0x004c, B:28:0x0050] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0055 A[Catch: Exception -> 0x0065, PHI: r3 r4
      0x0055: PHI (r3v2 java.lang.String) = (r3v7 java.lang.String), (r3v8 java.lang.String) binds: [B:30:0x0053, B:28:0x0050] A[DONT_GENERATE, DONT_INLINE]
      0x0055: PHI (r4v1 java.lang.String) = (r4v6 java.lang.String), (r4v7 java.lang.String) binds: [B:30:0x0053, B:28:0x0050] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {Exception -> 0x0065, blocks: (B:20:0x0041, B:23:0x0047, B:27:0x004e, B:35:0x005c, B:38:0x0061, B:31:0x0055), top: B:43:0x0041 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0059 A[PHI: r3 r4
      0x0059: PHI (r3v6 java.lang.String) = (r3v2 java.lang.String), (r3v7 java.lang.String) binds: [B:32:0x0057, B:30:0x0053] A[DONT_GENERATE, DONT_INLINE]
      0x0059: PHI (r4v5 java.lang.String) = (r4v1 java.lang.String), (r4v6 java.lang.String) binds: [B:32:0x0057, B:30:0x0053] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x005c A[Catch: Exception -> 0x0065, PHI: r3 r4 r5
      0x005c: PHI (r3v5 java.lang.String) = (r3v2 java.lang.String), (r3v6 java.lang.String) binds: [B:32:0x0057, B:34:0x005a] A[DONT_GENERATE, DONT_INLINE]
      0x005c: PHI (r4v4 java.lang.String) = (r4v1 java.lang.String), (r4v5 java.lang.String) binds: [B:32:0x0057, B:34:0x005a] A[DONT_GENERATE, DONT_INLINE]
      0x005c: PHI (r5v3 java.lang.String) = (r5v0 java.lang.String), (r5v4 java.lang.String) binds: [B:32:0x0057, B:34:0x005a] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {Exception -> 0x0065, blocks: (B:20:0x0041, B:23:0x0047, B:27:0x004e, B:35:0x005c, B:38:0x0061, B:31:0x0055), top: B:43:0x0041 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0060 A[PHI: r3 r4 r5
      0x0060: PHI (r3v3 java.lang.String) = (r3v5 java.lang.String), (r3v6 java.lang.String) binds: [B:36:0x005e, B:34:0x005a] A[DONT_GENERATE, DONT_INLINE]
      0x0060: PHI (r4v2 java.lang.String) = (r4v4 java.lang.String), (r4v5 java.lang.String) binds: [B:36:0x005e, B:34:0x005a] A[DONT_GENERATE, DONT_INLINE]
      0x0060: PHI (r5v1 java.lang.String) = (r5v3 java.lang.String), (r5v4 java.lang.String) binds: [B:36:0x005e, B:34:0x005a] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void sendStreamSwitchLogToSlardar(org.json.JSONObject r9) {
        /*
            r8 = this;
            com.bytedance.android.livesdk.player.LivePlayerService r1 = com.bytedance.android.livesdk.player.LivePlayerService.INSTANCE
            java.lang.Class<com.bytedance.android.livesdkapi.model.PlayerOptimizeConfig> r0 = com.bytedance.android.livesdkapi.model.PlayerOptimizeConfig.class
            java.lang.Object r0 = r1.getConfig(r0)
            com.bytedance.android.livesdkapi.model.PlayerOptimizeConfig r0 = (com.bytedance.android.livesdkapi.model.PlayerOptimizeConfig) r0
            boolean r0 = r0.getDisableStreamSwitchLog()
            if (r0 == 0) goto L11
            return
        L11:
            r7 = r9
            if (r7 == 0) goto L71
            java.lang.String r0 = "cdn_play_url"
            java.lang.String r1 = r7.optString(r0)
            if (r1 == 0) goto L71
            boolean r0 = kotlin.text.StringsKt.isBlank(r1)
            if (r0 != 0) goto L71
            java.lang.String r0 = "none"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L71
            java.lang.String r0 = r8.lastCdnUrl
            boolean r0 = kotlin.text.StringsKt.isBlank(r0)
            if (r0 == 0) goto L35
            r8.lastCdnUrl = r1
            return
        L35:
            java.lang.String r0 = r8.lastCdnUrl
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 != 0) goto L71
            X.0ZXj r0 = r8.playerContext
            com.bytedance.android.livesdkapi.roomplayer.LiveRequest r1 = r0.i
            java.lang.String r2 = r8.lastCdnUrl     // Catch: java.lang.Exception -> L65
            java.lang.String r0 = ""
            if (r1 == 0) goto L4b
            java.lang.String r3 = r1.LJIJJLI     // Catch: java.lang.Exception -> L65
            if (r3 != 0) goto L4e
        L4b:
            r3 = r0
            if (r1 == 0) goto L52
        L4e:
            java.lang.String r4 = r1.LIZ     // Catch: java.lang.Exception -> L65
            if (r4 != 0) goto L55
        L52:
            r4 = r0
            if (r1 == 0) goto L59
        L55:
            java.lang.String r5 = r1.LIZIZ     // Catch: java.lang.Exception -> L65
            if (r5 != 0) goto L5c
        L59:
            r5 = r0
            if (r1 == 0) goto L60
        L5c:
            java.lang.String r6 = r1.LJIL     // Catch: java.lang.Exception -> L65
            if (r6 != 0) goto L61
        L60:
            r6 = r0
        L61:
            X.C905950ZZe.LIZIZ(r2, r3, r4, r5, r6, r7)     // Catch: java.lang.Exception -> L65
            return
        L65:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.a.li.pl.liv96"
            java.lang.String r0 = "senstr1swltsla"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L71:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.player.LivePlayerClient.sendStreamSwitchLogToSlardar(org.json.JSONObject):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0046  */
    @Override // com.bytedance.android.live.player.api.ILivePlayerRender
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void setDisplay(android.view.SurfaceHolder r7) {
        /*
            r6 = this;
            com.bytedance.android.livesdk.player.surfacecontrol.SurfaceControlRenderManager r5 = r6.surfaceControlRenderManager
            r4 = 0
            r3 = 0
            if (r5 == 0) goto L46
            X.0ZY6 r0 = r5.b
            if (r0 == 0) goto L46
            boolean r2 = r0.LJIIIIZZ(r7)
            if (r2 == 0) goto L46
            java.lang.ref.WeakReference<com.bytedance.android.livesdk.player.LivePlayerClient> r0 = r5.a
            java.lang.Object r0 = r0.get()
            com.bytedance.android.livesdk.player.LivePlayerClient r0 = (com.bytedance.android.livesdk.player.LivePlayerClient) r0
            if (r0 == 0) goto L44
            X.0ZXj r0 = r0.getPlayerContext()
            if (r0 == 0) goto L44
            com.bytedance.android.livesdkapi.view.IRenderView r0 = r0.LIZ()
            if (r0 == 0) goto L44
            android.view.ViewParent r1 = r0.getParent()
        L2a:
            boolean r0 = r1 instanceof com.bytedance.android.livesdkapi.roomplayer.LivePlayerView
            if (r0 == 0) goto L37
            com.bytedance.android.livesdkapi.roomplayer.LivePlayerView r1 = (com.bytedance.android.livesdkapi.roomplayer.LivePlayerView) r1
            if (r1 == 0) goto L37
            X.0ZYP r0 = r5.h
            r1.addAttachSurfaceViewListener(r0)
        L37:
            r0 = 1
            if (r2 != r0) goto L46
        L3a:
            if (r7 == 0) goto L40
            android.view.Surface r4 = r7.getSurface()
        L40:
            r6.internalSetSurface(r4)
            return
        L44:
            r1 = r4
            goto L2a
        L46:
            X.0ZXj r0 = r6.playerContext
            com.bytedance.android.livesdk.player.api.ITTLivePlayer r0 = r0.f2671m
            if (r0 == 0) goto L3a
            r0.o0(r7, r3)
            goto L3a
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.player.LivePlayerClient.setDisplay(android.view.SurfaceHolder):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0067  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final boolean isSameStream(com.bytedance.android.livesdkapi.roomplayer.LiveRequest r7) {
        /*
            r6 = this;
            X.0ZXw r0 = r6.costTracer
            java.lang.String r2 = "is_same_stream_cost"
            if (r0 == 0) goto L9
            r0.LIZLLL(r2)
        L9:
            java.lang.System.currentTimeMillis()
            com.bytedance.android.livesdk.player.LivePlayerService r1 = com.bytedance.android.livesdk.player.LivePlayerService.INSTANCE
            java.lang.Class<com.bytedance.android.livesdkapi.model.PlayerOptimizeConfig> r0 = com.bytedance.android.livesdkapi.model.PlayerOptimizeConfig.class
            java.lang.Object r0 = r1.getConfig(r0)
            com.bytedance.android.livesdkapi.model.PlayerOptimizeConfig r0 = (com.bytedance.android.livesdkapi.model.PlayerOptimizeConfig) r0
            boolean r0 = r0.getSameStreamLoginOpt()
            r4 = 1
            r5 = 0
            if (r0 == 0) goto La3
            X.0ZXj r1 = r6.playerContext
            com.bytedance.android.livesdkapi.roomplayer.LiveRequest r0 = r1.i
            if (r0 == 0) goto La1
            java.lang.String r3 = r0.LIZ
            if (r3 == 0) goto La1
            com.bytedance.android.livesdk.player.api.ITTLivePlayer r1 = r1.f2671m
            if (r1 == 0) goto La1
            java.lang.String r0 = r7.LIZ
            boolean r0 = r1.m0(r3, r0)
            if (r0 != r4) goto La1
            r3 = 1
        L35:
            com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub r0 = r6.getEventHub()
            androidx.lifecycle.MutableLiveData r0 = r0.getPlayerMediaError()
            java.lang.Object r0 = r0.getValue()
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L9f
            com.bytedance.android.livesdk.player.State r0 = r6.getCurrentState()
            boolean r0 = r0 instanceof com.bytedance.android.livesdk.player.State.Preparing
            if (r0 == 0) goto L9f
            X.0ZXj r0 = r6.playerContext
            com.bytedance.android.livesdkapi.roomplayer.LiveRequest r1 = r0.i
            if (r1 == 0) goto L9d
            com.bytedance.android.livesdk.player.LivePlayerClient$isSameStream$isSameStream$isSameStreamByLiveRequestWhenPrepareError$1 r0 = new com.bytedance.android.livesdk.player.LivePlayerClient$isSameStream$isSameStream$isSameStreamByLiveRequestWhenPrepareError$1
            r0.<init>(r6)
            boolean r0 = r1.LIZIZ(r7, r0)
            if (r0 != r4) goto L9d
            r0 = 1
        L63:
            if (r3 == 0) goto L68
            if (r0 == 0) goto L68
        L67:
            r5 = 1
        L68:
            X.0ZXw r0 = r6.costTracer
            if (r0 == 0) goto L6f
            r0.LIZIZ(r2)
        L6f:
            boolean r0 = r6.jumpSameStream()
            if (r0 != 0) goto L7b
            X.0ZQs r0 = r6.config
            boolean r0 = r0.LJIIL
            if (r0 == 0) goto Lb5
        L7b:
            if (r5 != 0) goto Lb5
            X.0ZXv r3 = r6.spmLogger
            if (r3 == 0) goto L9c
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            X.0ZPw r0 = r6.context()
            X.0ZP4 r0 = r0.LIZJ
            r1.append(r0)
            java.lang.String r0 = "  jump same stream logic!"
            r1.append(r0)
            java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r1 = 0
            r0 = 1
            r3.logLifeCycle(r2, r1, r0)
        L9c:
            return r4
        L9d:
            r0 = 0
            goto L63
        L9f:
            r5 = r3
            goto L68
        La1:
            r3 = 0
            goto L35
        La3:
            X.0ZXj r0 = r6.playerContext
            com.bytedance.android.livesdkapi.roomplayer.LiveRequest r1 = r0.i
            if (r1 == 0) goto L68
            com.bytedance.android.livesdk.player.LivePlayerClient$isSameStream$isSameStream$1 r0 = new com.bytedance.android.livesdk.player.LivePlayerClient$isSameStream$isSameStream$1
            r0.<init>(r6)
            boolean r0 = r1.LIZIZ(r7, r0)
            if (r0 != r4) goto L68
            goto L67
        Lb5:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.player.LivePlayerClient.isSameStream(com.bytedance.android.livesdkapi.roomplayer.LiveRequest):boolean");
    }

    @Override // com.bytedance.android.live.player.api.ILivePlayerRender
    public void bindRenderView(IRenderView view) {
        C905790ZYo c905790ZYo;
        Intrinsics.checkNotNullParameter(view, "view");
        if (Intrinsics.areEqual(view, this.playerContext.LIZ())) {
            return;
        }
        C905610ZXw c905610ZXw = this.costTracer;
        if (c905610ZXw != null) {
            c905610ZXw.LIZLLL("bind_render_view");
        }
        this.playerContext.LJ(view);
        C905720ZYh c905720ZYh = this.livePlayerLogger;
        if (c905720ZYh != null && (c905790ZYo = c905720ZYh.LJFF) != null) {
            c905790ZYo.LJIJI(getPlayerViewParent());
        }
        IRenderView iRenderViewLIZ = this.playerContext.LIZ();
        if (iRenderViewLIZ != null) {
            iRenderViewLIZ.setPlayerLogger(logger());
        }
        clearSurfaceInfo(view);
        if (this.stateMachine.LJ(Event.Prepare.RenderViewBound.INSTANCE)) {
            getEventHub().getBindRenderView().setValue(view);
            InterfaceC905600ZXv interfaceC905600ZXv = this.spmLogger;
            if (interfaceC905600ZXv != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("bind render view : ");
                sb.append(view.hashCode());
                interfaceC905600ZXv.logLifeCycle(StringBuilderCache.release(sb), null, true);
            }
        }
        if (view.getParent() instanceof LivePlayerView) {
            ViewParent parent = view.getParent();
            Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type com.bytedance.android.livesdkapi.roomplayer.LivePlayerView");
            if (!Intrinsics.areEqual(((LivePlayerView) parent).getConfig().LIZ, this.outerPlayerContext.LIZJ)) {
                C903530ZPw c903530ZPw = this.outerPlayerContext;
                ViewParent parent2 = view.getParent();
                Intrinsics.checkNotNull(parent2, "null cannot be cast to non-null type com.bytedance.android.livesdkapi.roomplayer.LivePlayerView");
                c903530ZPw.LIZIZ(((LivePlayerView) parent2).getConfig().LIZ);
            }
        }
        InterfaceC905600ZXv interfaceC905600ZXv2 = this.spmLogger;
        if (interfaceC905600ZXv2 != null) {
            interfaceC905600ZXv2.logCallStack("bind render view");
        }
        C905610ZXw c905610ZXw2 = this.costTracer;
        if (c905610ZXw2 != null) {
            c905610ZXw2.LIZIZ("bind_render_view");
        }
        ActivityLeakChecker activityLeakChecker = this.activityLeakChecker;
        if (activityLeakChecker != null) {
            activityLeakChecker.LIZIZ(view.getContext());
        }
    }

    @Override // com.bytedance.android.live.player.api.ILivePlayerRender
    public void getBitmap(final Function1<? super Bitmap, Unit> callback) {
        TextureView textureView;
        int i;
        Surface surface;
        Object renderView;
        TextureView textureView2;
        SurfaceControlRenderManager surfaceControlRenderManager;
        C0ZY6 c0zy6;
        Intrinsics.checkNotNullParameter(callback, "callback");
        Bitmap bitmap = null;
        if ((getRenderView() instanceof SurfaceView) && (i = Build.VERSION.SDK_INT) >= 24) {
            Object renderView2 = getRenderView();
            Intrinsics.checkNotNull(renderView2, "null cannot be cast to non-null type android.view.SurfaceView");
            SurfaceView surfaceView = (SurfaceView) renderView2;
            SurfaceHolder holder = surfaceView.getHolder();
            SurfaceControl surfaceControl = getSurfaceControl();
            if (i >= 29 && (surfaceControl != null || ((surfaceControlRenderManager = this.surfaceControlRenderManager) != null && (c0zy6 = surfaceControlRenderManager.b) != null && c0zy6.LIZ() != null))) {
                surface = getPlayerSurface();
            } else {
                if (holder != null && holder.getSurface() != null) {
                    surface = holder.getSurface();
                }
                renderView = getRenderView();
                if ((renderView instanceof TextureView) && (textureView2 = (TextureView) renderView) != null) {
                    bitmap = textureView2.getBitmap();
                }
                callback.invoke(bitmap);
                return;
            }
            if (surface != null && surface.isValid()) {
                int width = surfaceView.getWidth();
                int height = surfaceView.getHeight();
                if (width > 0 && height > 0) {
                    final Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(width, height, Bitmap.Config.ARGB_8888);
                    Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                    m318x31b53c14(surface, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, new PixelCopy.OnPixelCopyFinishedListener() { // from class: X.0WSt
                        @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
                        public final void onPixelCopyFinished(int i2) {
                            if (i2 == 0) {
                                callback.invoke(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                            } else {
                                callback.invoke(null);
                            }
                        }
                    }, C903550ZPy.LIZ);
                    return;
                }
                callback.invoke(null);
                return;
            }
            renderView = getRenderView();
            if (renderView instanceof TextureView) {
                bitmap = textureView2.getBitmap();
            }
            callback.invoke(bitmap);
            return;
        }
        Object renderView3 = getRenderView();
        if ((renderView3 instanceof TextureView) && (textureView = (TextureView) renderView3) != null) {
            bitmap = textureView.getBitmap();
        }
        callback.invoke(bitmap);
    }

    public final void onError(w wVar) {
        String str;
        if (wVar == null) {
            return;
        }
        int i = wVar.LIZ;
        int i2 = wVar.LIZJ;
        if (i2 != -1) {
            i = i2;
        }
        if (i != 0) {
            str = "prepare_failed";
        } else {
            str = "media_error";
        }
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("error_code", String.valueOf(i)), TuplesKt.to("error_description", str), TuplesKt.to("error_msg", wVar.LIZIZ));
        reportError(mapMutableMapOf);
        C903550ZPy.LJ(0L, true, false, new ALambdaS151S1200000_22(this, GsonProtectorUtils.toJson(PlayerGsonHelper.LIZ(), mapMutableMapOf), wVar, 4), 5);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v8, types: [T, org.json.JSONObject] */
    public final void onSeiUpdate(String str) {
        ILivePlayerHostService iLivePlayerHostServiceHostService;
        Boolean bool = this.seiRedundantOptimizeEnable;
        Boolean bool2 = Boolean.TRUE;
        if (Intrinsics.areEqual(bool, bool2) && str != null) {
            int iHashCode = str.hashCode();
            Integer num = this.lastSeiHashCode;
            if (num != null && iHashCode == num.intValue()) {
                return;
            } else {
                this.lastSeiHashCode = Integer.valueOf(str.hashCode());
            }
        }
        if (str != null && (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "TTLiveSDK_Android", false, 2, (Object) null) || StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "TTLiveSDK_IOS", false, 2, (Object) null) || StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "TTLiveSDK_Windows", false, 2, (Object) null) || StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "app_data", false, 2, (Object) null) || StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "multi_view_data", false, 2, (Object) null))) {
            this.outerPlayerContext.LJIIL = str;
        }
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        if (Intrinsics.areEqual(this.seiJsonOptimizeEnable, bool2) && str != null) {
            try {
                if (C710402jD.LIZ(str)) {
                    objectRef.element = new JSONObject(str);
                    if (Intrinsics.areEqual(this.seiCacheOptimizeEnable, bool2) && objectRef.element != 0 && (iLivePlayerHostServiceHostService = LivePlayerService.INSTANCE.hostService()) != null) {
                        iLivePlayerHostServiceHostService.writeToSeiJsonCache(str, (JSONObject) objectRef.element);
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.pl.liv96", "oseiu", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        this.eventController.onSei(str);
        C903550ZPy.LJ(0L, true, false, new ALambdaS151S1200000_22(str, (String) this, (LivePlayerClient) objectRef, (Ref.ObjectRef<JSONObject>) 5), 5);
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00ab  */
    @Override // com.bytedance.android.live.player.api.ILivePlayerRender
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void saveFrameV2(final kotlin.jvm.functions.Function2<? super java.util.Map<java.lang.String, ? extends java.lang.Object>, ? super android.graphics.Bitmap, kotlin.Unit> r8) {
        /*
            r7 = this;
            java.lang.String r0 = "callback"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            com.bytedance.android.livesdkapi.view.IRenderView r0 = r7.getRenderView()
            boolean r0 = r0 instanceof android.view.SurfaceView
            java.lang.String r3 = "from"
            r2 = 0
            if (r0 == 0) goto Lb3
            int r5 = android.os.Build.VERSION.SDK_INT
            r0 = 24
            if (r5 < r0) goto Lb3
            com.bytedance.android.livesdkapi.view.IRenderView r6 = r7.getRenderView()
            java.lang.String r0 = "null cannot be cast to non-null type android.view.SurfaceView"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6, r0)
            android.view.SurfaceView r6 = (android.view.SurfaceView) r6
            android.view.SurfaceHolder r4 = r6.getHolder()
            android.view.SurfaceControl r1 = r7.getSurfaceControl()
            r0 = 29
            if (r5 < r0) goto L6b
            if (r1 != 0) goto L3d
            com.bytedance.android.livesdk.player.surfacecontrol.SurfaceControlRenderManager r0 = r7.surfaceControlRenderManager
            if (r0 == 0) goto L6b
            X.0ZY6 r0 = r0.b
            if (r0 == 0) goto L6b
            android.view.SurfaceControl r0 = r0.LIZ()
            if (r0 == 0) goto L6b
        L3d:
            android.view.Surface r5 = r7.getPlayerSurface()
        L41:
            if (r5 == 0) goto L94
            boolean r0 = r5.isValid()
            if (r0 == 0) goto L97
            int r4 = r6.getWidth()
            int r1 = r6.getHeight()
            if (r4 <= 0) goto L78
            if (r1 <= 0) goto L78
            android.graphics.Bitmap$Config r0 = android.graphics.Bitmap.Config.ARGB_8888
            android.graphics.Bitmap r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(r4, r1, r0)
            java.lang.String r0 = "createBitmap(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            X.0ZPt r1 = new X.0ZPt
            r1.<init>()
            com.ss.android.ugc.bytex.async.stack.TransmitHandler r0 = X.C903550ZPy.LIZ
            m317xa1f18cac(r5, r2, r1, r0)
            return
        L6b:
            if (r4 == 0) goto L94
            android.view.Surface r0 = r4.getSurface()
            if (r0 == 0) goto L94
            android.view.Surface r5 = r4.getSurface()
            goto L41
        L78:
            r0 = 10
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            kotlin.Pair r0 = kotlin.TuplesKt.to(r3, r0)
            java.util.Map r1 = kotlin.collections.MapsKt.mapOf(r0)
            X.0ZXj r0 = r7.playerContext
            com.bytedance.android.livesdk.player.api.ITTLivePlayer r0 = r0.f2671m
            if (r0 == 0) goto L90
            android.graphics.Bitmap r2 = r0.getBitmap()
        L90:
            r8.invoke(r1, r2)
            return
        L94:
            r0 = 11
            goto L99
        L97:
            r0 = 12
        L99:
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            kotlin.Pair r0 = kotlin.TuplesKt.to(r3, r0)
            java.util.Map r1 = kotlin.collections.MapsKt.mapOf(r0)
            X.0ZXj r0 = r7.playerContext
            com.bytedance.android.livesdk.player.api.ITTLivePlayer r0 = r0.f2671m
            if (r0 == 0) goto Laf
            android.graphics.Bitmap r2 = r0.getBitmap()
        Laf:
            r8.invoke(r1, r2)
            return
        Lb3:
            com.bytedance.android.livesdkapi.view.IRenderView r1 = r7.getRenderView()
            boolean r0 = r1 instanceof android.view.TextureView
            if (r0 == 0) goto Ld7
            android.view.TextureView r1 = (android.view.TextureView) r1
            if (r1 == 0) goto Ld7
            android.graphics.Bitmap r1 = r1.getBitmap()
            if (r1 == 0) goto Ld7
            r0 = 13
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            kotlin.Pair r0 = kotlin.TuplesKt.to(r3, r0)
            java.util.Map r0 = kotlin.collections.MapsKt.mapOf(r0)
            r8.invoke(r0, r1)
            return
        Ld7:
            r0 = 14
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            kotlin.Pair r0 = kotlin.TuplesKt.to(r3, r0)
            java.util.Map r1 = kotlin.collections.MapsKt.mapOf(r0)
            X.0ZXj r0 = r7.playerContext
            com.bytedance.android.livesdk.player.api.ITTLivePlayer r0 = r0.f2671m
            if (r0 == 0) goto Lef
            android.graphics.Bitmap r2 = r0.getBitmap()
        Lef:
            r8.invoke(r1, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.player.LivePlayerClient.saveFrameV2(kotlin.jvm.functions.Function2):void");
    }

    @Override // com.bytedance.android.live.player.api.ILivePlayerStatus
    public void setVideoSize(Pair<Integer, Integer> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        if (isVrLive()) {
            this.videoSize = TuplesKt.to(Integer.valueOf(C0ZP9.LJ()), Integer.valueOf(C0ZP9.LIZLLL()));
        } else {
            GameExtraPlayerController gameExtraPlayerController = this.gameExtraPlayerController;
            if (gameExtraPlayerController.LJFF) {
                C0ZP7 c0zp7 = gameExtraPlayerController.LJ.LIZJ;
                this.videoSize = TuplesKt.to(Integer.valueOf(c0zp7.LIZLLL), Integer.valueOf(c0zp7.LJ));
            } else {
                ExtraRenderController extraRenderController = this.extraSurfaceController;
                if (extraRenderController.LJII) {
                    C0ZP7 c0zp72 = extraRenderController.LJFF.LIZIZ;
                    this.videoSize = TuplesKt.to(Integer.valueOf(c0zp72.LIZIZ), Integer.valueOf(c0zp72.LIZJ));
                } else {
                    MultiRenderController multiRenderController = this.multiRenderController;
                    if (multiRenderController.LIZLLL) {
                        C0ZP7 c0zp73 = multiRenderController.LJ.LIZIZ.get(0);
                        if (c0zp73 != null) {
                            this.videoSize = TuplesKt.to(Integer.valueOf(c0zp73.LIZLLL), Integer.valueOf(c0zp73.LJ));
                        }
                    } else {
                        this.videoSize = value;
                    }
                }
            }
        }
        IRenderView iRenderViewLIZ = this.playerContext.LIZ();
        if (iRenderViewLIZ != null) {
            iRenderViewLIZ.setVideoSize(this.videoSize.getFirst().intValue(), this.videoSize.getSecond().intValue());
        }
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient
    public boolean stop(Context context) {
        C905720ZYh c905720ZYh;
        LivePlayerExceptionLogger livePlayerExceptionLogger;
        C906630Zak c906630Zak;
        C0ZZ2.LIZ(hashCode(), "client-stop");
        setHasFirstFrame(false);
        LivePlayerService livePlayerService = LivePlayerService.INSTANCE;
        if (((C0ZZQ) livePlayerService.getConfig(C0ZZQ.class)).LJI()) {
            return false;
        }
        InterfaceC905600ZXv interfaceC905600ZXv = this.spmLogger;
        if (interfaceC905600ZXv != null) {
            interfaceC905600ZXv.logCallStack("stop");
        }
        if (getStopBarrier()) {
            InterfaceC905600ZXv interfaceC905600ZXv2 = this.spmLogger;
            if (interfaceC905600ZXv2 != null) {
                interfaceC905600ZXv2.logLifeCycle("stop barrier enable! stop failed!", null, true);
            }
            return false;
        }
        if (((PlayerBlackScreenMonitorConfig) livePlayerService.getConfig(PlayerBlackScreenMonitorConfig.class)).getCheckInStopOrRelease() && ((PlayerBlackScreenMonitorConfig) livePlayerService.getConfig(PlayerBlackScreenMonitorConfig.class)).getCheckBeforeStopOrRelease() && !isInDelayStopOrRelease() && (c905720ZYh = this.livePlayerLogger) != null && (livePlayerExceptionLogger = c905720ZYh.LIZLLL) != null && (c906630Zak = livePlayerExceptionLogger.LIZLLL) != null) {
            c906630Zak.LIZ("stop", false);
        }
        if (interceptSharePlayerOperation(false)) {
            return false;
        }
        clearSurface();
        this.outerPlayerContext.LJIILL = -1L;
        this.onMixedAudioListener.clear();
        return this.stateMachine.LJ(Event.Stop.INSTANCE);
    }

    @Override // com.bytedance.android.live.player.api.ILivePlayerControl
    public boolean prePrepare(LiveRequest liveRequest) {
        boolean z;
        ITTLivePlayer iTTLivePlayer;
        ILivePlayerHostService iLivePlayerHostServiceHostService;
        ITTLivePlayer iTTLivePlayer2;
        C0ZNX colorWeakModelEffectInfo;
        List<Bitmap> list;
        Intrinsics.checkNotNullParameter(liveRequest, "liveRequest");
        String str = liveRequest.LIZ;
        if (Intrinsics.areEqual(getEventHub().getStartPullStream().getValue(), Boolean.TRUE) || TextUtils.isEmpty(str)) {
            return false;
        }
        LiveStreamData liveStreamData = new LiveStreamData(str);
        if (liveRequest.LJJI == 3) {
            z = true;
        } else {
            z = false;
        }
        liveStreamData.LJFF = z;
        if (liveStreamData.LIZJ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("pre prepare failed! isVR : ");
            sb.append(liveStreamData.LIZJ());
            log$default(this, StringBuilderCache.release(sb), null, false, 6, null);
            return false;
        }
        if (liveRequest.LJJI >= 1) {
            this.playerContext.H = 2;
        }
        TTLivePlayer tTLivePlayer = null;
        log$default(this, "pre prepare", null, false, 2, null);
        Iterator<WeakReference<C0ZYO>> it = this.stopAndReleaseInterceptors.iterator();
        while (it.hasNext()) {
            C0ZYO c0zyo = it.next().get();
            if (c0zyo != null) {
                c0zyo.cancelDelayStopOrRelease();
            }
        }
        C905480ZXj c905480ZXj = this.playerContext;
        if (c905480ZXj.f2671m == null) {
            LivePlayerBuilder livePlayerBuilder = c905480ZXj.b;
            if (livePlayerBuilder != null) {
                tTLivePlayer = new TTLivePlayer(livePlayerBuilder, livePlayerBuilder.LJIIIZ, livePlayerBuilder.LIZIZ);
            }
            c905480ZXj.LIZLLL(tTLivePlayer);
        }
        if (liveRequest.LJIILJJIL == 2 && (((iLivePlayerHostServiceHostService = LivePlayerService.INSTANCE.hostService()) == null || (colorWeakModelEffectInfo = iLivePlayerHostServiceHostService.getColorWeakModelEffectInfo()) == null || !colorWeakModelEffectInfo.LIZJ || (list = colorWeakModelEffectInfo.LIZIZ) == null || list.isEmpty()) && (iTTLivePlayer2 = this.playerContext.f2671m) != null)) {
            iTTLivePlayer2.U();
        }
        LivePlayerService livePlayerService = LivePlayerService.INSTANCE;
        PlayerPrePrepareConfig playerPrePrepareConfig = (PlayerPrePrepareConfig) livePlayerService.getConfig(PlayerPrePrepareConfig.class);
        if (playerPrePrepareConfig.getEnableUnifyPip()) {
            Iterator<ILivePlayerEventObserver> it2 = livePlayerService.getEventObserver().iterator();
            while (it2.hasNext()) {
                it2.next().onStreamPreparePlay(this, liveRequest);
            }
        }
        ITTLivePlayer iTTLivePlayer3 = this.playerContext.f2671m;
        if (iTTLivePlayer3 != null) {
            iTTLivePlayer3.setPreviewFlag(LivePlayerService.INSTANCE.clientIsPreviewUse(this));
        }
        C906120ZZv c906120ZZv = liveRequest.LJJJI;
        if (c906120ZZv != null && (iTTLivePlayer = this.playerContext.f2671m) != null) {
            iTTLivePlayer.g0(c906120ZZv);
        }
        ITTLivePlayer iTTLivePlayer4 = this.playerContext.f2671m;
        if (iTTLivePlayer4 != null) {
            iTTLivePlayer4.prePrepare(str, liveRequest.LIZIZ);
        }
        HashMap<String, String> map = new HashMap<>();
        map.put("is_pre_prepared", "true");
        injectAppLoggerParams("live_player_play_start", map);
        if (playerPrePrepareConfig.getUpdateStateMachine()) {
            this.stateMachine.LJ(Event.Prepare.PrePrepare.INSTANCE);
        }
        return true;
    }

    public final void onAbrSwitch(String str, int i) {
        C903550ZPy.LJ(0L, false, false, new ALambdaS35S1101000_22(this, str, i, 0), 7);
    }

    public final void onResponseSmoothSwitch(final boolean z, final int i) {
        C903550ZPy.LJ(0L, false, false, new Function0<Unit>() { // from class: com.bytedance.android.livesdk.player.LivePlayerClient.onResponseSmoothSwitch.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                C907040ZbP<Integer> c907040ZbP;
                LivePlayerAppLogger livePlayerAppLogger;
                LivePlayerAppLogger livePlayerAppLogger2;
                LivePlayerClient livePlayerClient = LivePlayerClient.this;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onResponseSmoothSwitch: success: ");
                sb.append(z);
                sb.append("; errorCode: ");
                sb.append(i);
                LivePlayerClient.log$default(livePlayerClient, StringBuilderCache.release(sb), null, false, 6, null);
                if (!z) {
                    C905720ZYh livePlayerLogger$live_player_impl_release = LivePlayerClient.this.getLivePlayerLogger$live_player_impl_release();
                    if (livePlayerLogger$live_player_impl_release != null && (livePlayerAppLogger2 = livePlayerLogger$live_player_impl_release.LIZ) != null) {
                        livePlayerAppLogger2.LJIIIZ("smooth_switch_failed_code", String.valueOf(i));
                    }
                    C905720ZYh livePlayerLogger$live_player_impl_release2 = LivePlayerClient.this.getLivePlayerLogger$live_player_impl_release();
                    if (livePlayerLogger$live_player_impl_release2 != null && (livePlayerAppLogger = livePlayerLogger$live_player_impl_release2.LIZ) != null) {
                        livePlayerAppLogger.LJIIIIZZ("switch_resolution_error", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("isSmooth", "true"), TuplesKt.to("errorCode", String.valueOf(i))), null);
                    }
                }
                PlayerEventHub playerEventHub = LivePlayerClient.this.getPlayerContext().f;
                if ((playerEventHub instanceof PlayerEventHub) && playerEventHub != null && (c907040ZbP = playerEventHub.LJJIJIIJI) != null) {
                    c907040ZbP.setValue(Integer.valueOf(i));
                }
                return Unit.INSTANCE;
            }
        }, 7);
    }

    @Override // com.bytedance.android.live.player.api.ILivePlayerRender
    public void setExtraSurface(Surface surface, int i) {
        ITTLivePlayer iTTLivePlayer = this.playerContext.f2671m;
        if (iTTLivePlayer != null) {
            iTTLivePlayer.setExtraSurface(surface, i);
        }
        internalSetExtraSurface(surface);
    }

    @Override // com.bytedance.android.live.player.api.ILivePlayerRender
    public void removeExtraSurface(Surface surface, int i) {
        Integer numValueOf;
        ITTLivePlayer iTTLivePlayer = this.playerContext.f2671m;
        if (iTTLivePlayer != null) {
            iTTLivePlayer.removeExtraSurface(surface, i);
        }
        Map<Integer, Boolean> map = this.extraSurfaces;
        if (surface != null) {
            numValueOf = Integer.valueOf(surface.hashCode());
        } else {
            numValueOf = null;
        }
        TypeIntrinsics.asMutableMap(map).remove(numValueOf);
    }

    @Override // com.bytedance.android.live.player.api.ILivePlayerRender
    public void saveByteBuffer(Bundle bundle, VideoSurface.SaveFrameCallback callback) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(callback, "callback");
        ITTLivePlayer iTTLivePlayer = this.playerContext.f2671m;
        if (iTTLivePlayer != null) {
            iTTLivePlayer.saveBytebuffer(bundle, callback);
        }
    }

    @Override // com.bytedance.android.live.player.api.ILivePlayerControl
    public void seekBy(int i, String resolutionKey) {
        Intrinsics.checkNotNullParameter(resolutionKey, "resolutionKey");
        ITTLivePlayer iTTLivePlayer = this.playerContext.f2671m;
        if (iTTLivePlayer != null) {
            iTTLivePlayer.seekBy(i);
        }
        this.stateMachine.LJ(new Event.Prepare.Reset(resolutionKey));
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient
    public void surfaceControlReparent(int i, int i2) {
        C905480ZXj c905480ZXj;
        ITTLivePlayer iTTLivePlayer;
        if (Build.VERSION.SDK_INT >= 29 && (c905480ZXj = this.playerContext) != null && (iTTLivePlayer = c905480ZXj.f2671m) != null) {
            iTTLivePlayer.surfaceControlReparent(i, i2);
        }
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient
    public void switchToCellularNetwork(int i, String detail) {
        Intrinsics.checkNotNullParameter(detail, "detail");
        if (Build.VERSION.SDK_INT < 24) {
            return;
        }
        C905480ZXj c905480ZXj = this.playerContext;
        c905480ZXj.B = 1;
        ITTLivePlayer iTTLivePlayer = c905480ZXj.f2671m;
        if (iTTLivePlayer != null) {
            iTTLivePlayer.switchToCellularNetwork(i, detail);
        }
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient
    public void switchToDefaultNetwork(int i, String detail) {
        Intrinsics.checkNotNullParameter(detail, "detail");
        if (Build.VERSION.SDK_INT < 24) {
            return;
        }
        C905480ZXj c905480ZXj = this.playerContext;
        c905480ZXj.B = 0;
        ITTLivePlayer iTTLivePlayer = c905480ZXj.f2671m;
        if (iTTLivePlayer != null) {
            iTTLivePlayer.switchToDefaultNetwork(i, detail);
        }
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient
    public void onNetworkQualityChanged(int i, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onNetworkQualityChanged behavior : ");
        sb.append(i);
        sb.append(", detail : ");
        sb.append(str);
        log$default(this, StringBuilderCache.release(sb), null, false, 6, null);
        ILivePlayerHostService iLivePlayerHostServiceHostService = LivePlayerService.INSTANCE.hostService();
        if (iLivePlayerHostServiceHostService != null) {
            iLivePlayerHostServiceHostService.onNetworkQualityChanged(i, str);
        }
        C903550ZPy.LJ(0L, true, false, new ALambdaS35S1101000_22(this, i, str, 1), 5);
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient
    public void preload(String streamInfoJson, C0ZVP preloadParam) {
        TTLivePlayer tTLivePlayer;
        Intrinsics.checkNotNullParameter(streamInfoJson, "streamInfoJson");
        Intrinsics.checkNotNullParameter(preloadParam, "preloadParam");
        C905480ZXj c905480ZXj = this.playerContext;
        if (c905480ZXj.f2671m == null) {
            LivePlayerBuilder livePlayerBuilder = c905480ZXj.b;
            if (livePlayerBuilder != null) {
                tTLivePlayer = new TTLivePlayer(livePlayerBuilder, livePlayerBuilder.LJIIIZ, livePlayerBuilder.LIZIZ);
            } else {
                tTLivePlayer = null;
            }
            c905480ZXj.LIZLLL(tTLivePlayer);
            ITTLivePlayer iTTLivePlayer = this.playerContext.f2671m;
            if (iTTLivePlayer != null) {
                iTTLivePlayer.preload(streamInfoJson, preloadParam);
            }
        }
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient
    public void setEnable(boolean z, int i) {
        ITTLivePlayer iTTLivePlayer;
        C905490ZXk c905490ZXk = this.videoEffectControl;
        boolean zIsEffectInited = c905490ZXk.isEffectInited();
        C905480ZXj c905480ZXj = c905490ZXk.a;
        if (c905480ZXj != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("video effect set enable hasInitConfig:");
            sb.append(zIsEffectInited);
            c905480ZXj.LIZIZ(StringBuilderCache.release(sb), true);
        }
        if (zIsEffectInited) {
            c905490ZXk.b.put(Integer.valueOf(i), Boolean.valueOf(z));
            C905480ZXj c905480ZXj2 = c905490ZXk.a;
            if (c905480ZXj2 != null && (iTTLivePlayer = c905480ZXj2.f2671m) != null) {
                iTTLivePlayer.setEnable(z, i);
            }
        }
    }

    private final String requestStatsLog(LiveRequest liveRequest, boolean z) throws JSONException {
        Pair[] pairArr = new Pair[4];
        boolean zIsPlaying = false;
        pairArr[0] = TuplesKt.to("状态", this.stateMachine.LIZIZ().toString());
        pairArr[1] = TuplesKt.to("同流", String.valueOf(z));
        ITTLivePlayer iTTLivePlayer = this.playerContext.f2671m;
        if (iTTLivePlayer != null) {
            zIsPlaying = iTTLivePlayer.isPlaying();
        }
        pairArr[2] = TuplesKt.to("播放中", String.valueOf(zIsPlaying));
        pairArr[3] = TuplesKt.to("共享播放器", String.valueOf(liveRequest.LJIJJ));
        String string = new JSONObject(MapsKt__MapsKt.mapOf(pairArr)).toString(4);
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003f  */
    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerMonitor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void assemblePlayerParams(java.lang.String r5, java.util.Map<java.lang.String, java.lang.String> r6) {
        /*
            r4 = this;
            java.lang.String r0 = "eventName"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "params"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "playerClient"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r0 = "livesdk_live_duration"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r0)
            if (r0 == 0) goto L5d
            java.lang.String r1 = r4.getCurrentResolution()
            java.lang.String r0 = "player_resolution"
            r6.put(r0, r1)
            X.0ZYh r0 = r4.getLivePlayerLogger$live_player_impl_release()
            java.lang.String r3 = ""
            java.lang.String r2 = "resolution_strategy"
            if (r0 == 0) goto L3f
            com.bytedance.android.livesdk.player.LivePlayerAppLogger r0 = r0.LIZ
            if (r0 == 0) goto L3f
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.String> r0 = r0.d
            java.lang.Object r1 = r0.get(r2)
            java.lang.String r1 = (java.lang.String) r1
            if (r1 != 0) goto L39
            r1 = r3
        L39:
            int r0 = r1.length()
            if (r0 != 0) goto L4d
        L3f:
            X.0ZPw r0 = r4.context()
            X.0ZUV r0 = r0.LJIILIIL
            if (r0 == 0) goto L4c
            java.lang.String r0 = r0.LIZIZ
            if (r0 == 0) goto L4c
            r3 = r0
        L4c:
            r1 = r3
        L4d:
            r6.put(r2, r1)
            int r0 = r4.hashCode()
            java.lang.String r1 = X.C0ZZ2.LJFF(r0)
            java.lang.String r0 = "live_event_info"
            r6.put(r0, r1)
        L5d:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.player.LivePlayerClient.assemblePlayerParams(java.lang.String, java.util.Map):void");
    }

    @Override // com.bytedance.android.live.player.api.ILivePlayerRender
    public void clipRenderViewVertical(int i, int i2) {
        View selfView;
        Rect rect;
        IRenderView renderView = getRenderView();
        if (renderView != null && (selfView = renderView.getSelfView()) != null) {
            Rect clipBounds = selfView.getClipBounds();
            if (i == -1) {
                if (clipBounds != null) {
                    i = clipBounds.top;
                } else {
                    i = 0;
                }
            }
            if (i2 == -1) {
                if (clipBounds != null) {
                    i2 = selfView.getMeasuredHeight() - clipBounds.bottom;
                } else {
                    i2 = 0;
                }
            }
            if (i == 0 && i2 == 0) {
                rect = null;
            } else if (i + i2 >= selfView.getHeight()) {
                rect = new Rect();
                rect.left = 0;
                rect.top = selfView.getHeight();
                rect.right = selfView.getWidth();
                rect.bottom = rect.top;
            } else {
                rect = new Rect();
                rect.left = 0;
                rect.top = i;
                rect.right = selfView.getWidth();
                rect.bottom = selfView.getHeight() - i2;
            }
            selfView.setClipBounds(rect);
        }
    }

    public final void onReportALog(int i, String str) {
        InterfaceC905600ZXv interfaceC905600ZXv;
        InterfaceC905600ZXv interfaceC905600ZXv2;
        if (!((PlayerSpmLoggerConfig) LivePlayerService.INSTANCE.getConfig(PlayerSpmLoggerConfig.class)).getUnusedLogOpt() && (interfaceC905600ZXv2 = this.spmLogger) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onReportALog: logLevel: ");
            sb.append(i);
            sb.append(", info: ");
            sb.append(str);
            interfaceC905600ZXv2.logPlayerClient(StringBuilderCache.release(sb), null, true, "report_alog");
        }
        if (str != null && str.length() != 0 && (interfaceC905600ZXv = this.spmLogger) != null) {
            interfaceC905600ZXv.logLivePlayer(str);
        }
    }

    public final void reportMuteCallStack(int i, String callStack) {
        C905720ZYh c905720ZYh;
        C905790ZYo c905790ZYo;
        C0ZYM c0zym;
        if (((Boolean) SettingKeyUtils.LJIIIIZZ.getValue()).booleanValue() && (c905720ZYh = this.livePlayerLogger) != null && (c905790ZYo = c905720ZYh.LJFF) != null && (c0zym = c905790ZYo.LJ) != null) {
            Intrinsics.checkNotNullParameter(callStack, "callStack");
            new StringBuilder();
            String strC = O.C(C906930ZbE.LIZ(), " ", callStack, " ", String.valueOf(i));
            Intrinsics.checkNotNullExpressionValue(strC, "toString(...)");
            if (i == 1) {
                c0zym.LIZIZ = strC;
            }
            c0zym.LIZ.add(strC);
            c0zym.LIZJ = CollectionsKt___CollectionsKt.joinToString$default(c0zym.LIZ, ", ", null, null, 0, null, null, 62, null);
        }
    }

    @Override // com.bytedance.android.live.player.api.ILivePlayerControl
    public void setPullControlMessageInfo(String controlMsg, Function1<? super Boolean, Unit> function1) {
        ITTLivePlayer iTTLivePlayer;
        Intrinsics.checkNotNullParameter(controlMsg, "controlMsg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setPullControlMessageInfo, curState: ");
        sb.append(this.stateMachine.LIZIZ());
        log$default(this, StringBuilderCache.release(sb), null, false, 6, null);
        if (!(this.stateMachine.LIZIZ() instanceof State.Stopped) && !(this.stateMachine.LIZIZ() instanceof State.Released) && (iTTLivePlayer = this.playerContext.f2671m) != null) {
            iTTLivePlayer.setPullControlMessageInfo(controlMsg, function1);
        }
    }

    @Override // com.bytedance.android.live.player.api.ILivePlayerControl
    public void stream(LiveRequest request, Function1<? super LifecycleOwner, Unit> function1) throws JSONException {
        Intrinsics.checkNotNullParameter(request, "request");
        C905610ZXw c905610ZXw = this.costTracer;
        if (c905610ZXw != null) {
            c905610ZXw.LIZLLL("stream");
        }
        if (LivePlayer.playerService().getInterceptStream()) {
            return;
        }
        C903530ZPw c903530ZPw = this.outerPlayerContext;
        if (c903530ZPw.LJIILL == -1) {
            c903530ZPw.LJIILL = System.currentTimeMillis();
        }
        if (((PlayerModularizationConfig) LivePlayerService.INSTANCE.getConfig(PlayerModularizationConfig.class)).getEnableV2()) {
            streamNew(request, function1);
        } else {
            streamOld(request, function1);
        }
        C905610ZXw c905610ZXw2 = this.costTracer;
        if (c905610ZXw2 != null) {
            c905610ZXw2.LIZIZ("stream");
        }
        C0ZZ2.LIZ(hashCode(), "client-stream");
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient
    public void switchToWtnPlay(C670380QBd wtnPlayRequest, WtnPlayCallback wtnPlayCallback) {
        LivePlayerAppLogger livePlayerAppLogger;
        Intrinsics.checkNotNullParameter(wtnPlayRequest, "wtnPlayRequest");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LivePlayerClient.LiveRTCPlayer:switchToWtnPlay ");
        sb.append(wtnPlayRequest.LIZ);
        sb.append(' ');
        sb.append(wtnPlayRequest.LIZIZ);
        log$default(this, StringBuilderCache.release(sb), null, false, 6, null);
        this.playerContext.M = new Pair<>(wtnPlayRequest, wtnPlayCallback);
        ITTLivePlayer iTTLivePlayer = this.playerContext.f2671m;
        if (iTTLivePlayer != null) {
            iTTLivePlayer.H(wtnPlayRequest.LIZ);
        }
        C905720ZYh c905720ZYh = this.livePlayerLogger;
        if (c905720ZYh != null && (livePlayerAppLogger = c905720ZYh.LIZ) != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("switch_to", ProfileManager.VERSION);
            linkedHashMap.put("stream_id", wtnPlayRequest.LIZ);
            livePlayerAppLogger.LJIIIIZZ("switch_player", linkedHashMap, null);
        }
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient
    public void injectAppLoggerParams(String targetEvent, HashMap<String, String> params) {
        InterfaceC903910ZRi interfaceC903910ZRiAppLog;
        Object feature;
        Object feature2;
        Object feature3;
        Object feature4;
        Object feature5;
        Object feature6;
        Object feature7;
        Intrinsics.checkNotNullParameter(targetEvent, "targetEvent");
        Intrinsics.checkNotNullParameter(params, "params");
        IPlayerLogger iPlayerLoggerLogger = logger();
        if (iPlayerLoggerLogger != null && (interfaceC903910ZRiAppLog = iPlayerLoggerLogger.appLog()) != null) {
            LivePlayerService livePlayerService = LivePlayerService.INSTANCE;
            C0ZX6 playerFeature = livePlayerService.getPlayerFeature();
            Object feature8 = null;
            if (playerFeature != null) {
                feature = playerFeature.getFeature("handle_room_time", 0L);
            } else {
                feature = null;
            }
            params.put("handle_room_time", String.valueOf(feature));
            C0ZX6 playerFeature2 = livePlayerService.getPlayerFeature();
            if (playerFeature2 != null) {
                feature2 = playerFeature2.getFeature("room_use_gap", 0L);
            } else {
                feature2 = null;
            }
            params.put("room_use_gap", String.valueOf(feature2));
            C0ZX6 playerFeature3 = livePlayerService.getPlayerFeature();
            if (playerFeature3 != null) {
                feature3 = playerFeature3.getFeature("stream_ao", "");
            } else {
                feature3 = null;
            }
            params.put("stream_ao", String.valueOf(feature3));
            C0ZX6 playerFeature4 = livePlayerService.getPlayerFeature();
            if (playerFeature4 != null) {
                feature4 = playerFeature4.getFeature("live_roomid", "");
            } else {
                feature4 = null;
            }
            params.put("feature_roomid", String.valueOf(feature4));
            C0ZX6 playerFeature5 = livePlayerService.getPlayerFeature();
            if (playerFeature5 != null) {
                feature5 = playerFeature5.getFeature("publish_point", "");
            } else {
                feature5 = null;
            }
            params.put("publish_point", String.valueOf(feature5));
            C0ZX6 playerFeature6 = livePlayerService.getPlayerFeature();
            if (playerFeature6 != null) {
                feature6 = playerFeature6.getFeature("is_open_game_app_id", "");
            } else {
                feature6 = null;
            }
            params.put("is_open_game_app_id", String.valueOf(feature6));
            C0ZX6 playerFeature7 = livePlayerService.getPlayerFeature();
            if (playerFeature7 != null) {
                feature7 = playerFeature7.getFeature("is_group_live", "");
            } else {
                feature7 = null;
            }
            params.put("is_group_live", String.valueOf(feature7));
            C0ZX6 playerFeature8 = livePlayerService.getPlayerFeature();
            if (playerFeature8 != null) {
                feature8 = playerFeature8.getFeature("is_game_live", "");
            }
            params.put("is_game_live", String.valueOf(feature8));
            if (Intrinsics.areEqual(targetEvent, "live_player_play_start")) {
                interfaceC903910ZRiAppLog.LJIIL(params);
            } else {
                if (!Intrinsics.areEqual(targetEvent, "live_player_play_end")) {
                    return;
                }
                interfaceC903910ZRiAppLog.LJI(params);
            }
        }
    }

    public final void onVideoSizeChanged(int i, int i2) {
        C0ZQF c0zqf;
        ITTLivePlayer iTTLivePlayer;
        this.eventController.LIZIZ(new Pair<>(Integer.valueOf(i), Integer.valueOf(i2)));
        GameExtraPlayerController gameExtraPlayerController = this.gameExtraPlayerController;
        if (gameExtraPlayerController.LJFF) {
            gameExtraPlayerController.LJII(false);
            return;
        }
        ExtraRenderController extraRenderController = this.extraSurfaceController;
        if (extraRenderController.LJII && (c0zqf = extraRenderController.LJFF.LJFF) != null) {
            Pair<C0ZPO, C0ZPO> pairLIZLLL = ((C0ZQE) extraRenderController.LJIIIZ.getValue()).LIZLLL(c0zqf);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("directSetCropParamsToLivePlayer! ");
            sb.append(pairLIZLLL);
            extraRenderController.LJJ(StringBuilderCache.release(sb), true);
            C0ZPO first = pairLIZLLL.getFirst();
            ITTLivePlayer iTTLivePlayer2 = extraRenderController.LIZ.f2671m;
            if (iTTLivePlayer2 != null) {
                iTTLivePlayer2.cropSurfaceOrSurfaceHolder(first.LIZ, first.LIZIZ, first.LIZJ, first.LIZLLL, 0);
            }
            C0ZPO second = pairLIZLLL.getSecond();
            if (second != null && (iTTLivePlayer = extraRenderController.LIZ.f2671m) != null) {
                iTTLivePlayer.cropSurfaceOrSurfaceHolder(second.LIZ, second.LIZIZ, second.LIZJ, second.LIZLLL, 1);
            }
        }
        MultiRenderController multiRenderController = this.multiRenderController;
        if (multiRenderController.LIZLLL) {
            multiRenderController.LJII(false);
        }
        C903550ZPy.LJ(0L, true, false, new ALambdaS19S0102000_22(this, i, i2, 0), 5);
    }

    public final void reportMuteChangeToTrace(boolean z, boolean z2) throws JSONException {
        String str;
        boolean z3;
        C905730ZYi c905730ZYi;
        C905720ZYh c905720ZYh;
        C905730ZYi c905730ZYi2;
        if (((Boolean) SettingKeyUtils.LJII.getValue()).booleanValue() && z2) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("time", C906930ZbE.LIZ());
            if (z) {
                str = "mute";
            } else {
                str = "unmute";
            }
            if (str.length() > 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (z3) {
                StackTraceElement[] stackTraceElementArrLIZ = C026H.LIZ();
                int length = stackTraceElementArrLIZ.length;
                int i = 0;
                while (true) {
                    if (i < length) {
                        String methodName = stackTraceElementArrLIZ[i].getMethodName();
                        Intrinsics.checkNotNullExpressionValue(methodName, "getMethodName(...)");
                        if (StringsKt__StringsKt.contains$default((CharSequence) methodName, (CharSequence) str, false, 2, (Object) null)) {
                            break;
                        } else {
                            i++;
                        }
                    } else {
                        i = -1;
                        break;
                    }
                }
                Integer numValueOf = Integer.valueOf(i);
                int iIntValue = numValueOf.intValue();
                if (iIntValue >= 0 && iIntValue < C026H.LIZ().length - 1) {
                    int iIntValue2 = numValueOf.intValue();
                    StringBuilder sb = StringBuilderCache.get();
                    int i2 = iIntValue2 + 1;
                    sb.append(C026H.LIZ()[i2].getClassName());
                    sb.append('#');
                    sb.append(C026H.LIZ()[i2].getMethodName());
                    sb.append("()");
                    String strRelease = StringBuilderCache.release(sb);
                    if (strRelease != null && strRelease.length() > 0) {
                        jSONObject.put("mute_changed_from", strRelease);
                    }
                }
            }
            jSONObject.put("client_is_mute", String.valueOf(z));
            if ((getCurrentState() instanceof State.Playing) && (c905720ZYh = this.livePlayerLogger) != null && (c905730ZYi2 = c905720ZYh.LJ) != null) {
                c905730ZYi2.LJIILJJIL("ttlive_live_player_mute", null, jSONObject);
            }
            C905720ZYh c905720ZYh2 = this.livePlayerLogger;
            if (c905720ZYh2 != null && (c905730ZYi = c905720ZYh2.LJ) != null) {
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                StringBuilder sb2 = c905730ZYi.e.get("mute_call_list");
                if (sb2 == null) {
                    sb2 = new StringBuilder();
                }
                sb2.append(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                c905730ZYi.e.put("mute_call_list", sb2);
            }
        }
    }

    @Override // com.bytedance.android.live.player.api.ILivePlayerControl
    public void switchStreamData(String streamData, Function1<? super LiveRequest, Unit> function1) throws JSONException {
        ViewParent parent;
        LivePlayerView livePlayerView;
        Intrinsics.checkNotNullParameter(streamData, "streamData");
        IRenderView renderView = getRenderView();
        if (renderView != null) {
            parent = renderView.getParent();
        } else {
            parent = null;
        }
        if ((parent instanceof LivePlayerView) && (livePlayerView = (LivePlayerView) parent) != null) {
            livePlayerView.disableDelayStopOrRelease();
        }
        stop();
        LiveRequest liveRequest = this.playerContext.i;
        if (liveRequest == null) {
            log$default(this, "switchStreamData,  playerContext.liveRequest == null", null, false, 6, null);
            return;
        }
        LiveRequest.Builder builder = new LiveRequest.Builder();
        builder.LJIIJ = liveRequest.LJIIJ;
        builder.LJIIJJI = liveRequest.LJIIJJI;
        builder.LIZ(liveRequest.LJ);
        String enterType = liveRequest.LJFF;
        Intrinsics.checkNotNullParameter(enterType, "enterType");
        builder.LJFF = enterType;
        builder.LJIIIIZZ = liveRequest.LJIIIIZZ;
        builder.mute(liveRequest.LJIIIZ);
        builder.LJII = liveRequest.LJII;
        builder.LJI = liveRequest.LJI;
        builder.LIZIZ(liveRequest.LIZIZ);
        builder.streamData(streamData);
        builder.LIZJ(liveRequest.LIZLLL);
        builder.LJIILJJIL = liveRequest.LJIILJJIL;
        LiveRequest liveRequestBuild = builder.build();
        liveRequestBuild.LJIJJ = liveRequest.LJIJJ;
        liveRequestBuild.LJIJJLI = liveRequest.LJIJJLI;
        liveRequestBuild.LJIL = liveRequest.LJIL;
        liveRequestBuild.LJJ = liveRequest.LJJ;
        liveRequestBuild.LJJIIJ = liveRequest.LJJIIJ;
        if (function1 != null) {
            function1.invoke(liveRequestBuild);
        }
        stream(liveRequestBuild, null);
    }

    private final void streamNew(LiveRequest liveRequest, Function1<? super LifecycleOwner, Unit> function1) {
        if (((PlayerShareConfig) LivePlayerService.INSTANCE.getConfig(PlayerShareConfig.class)).getEnableDirectStopWhenStream()) {
            Iterator<WeakReference<C0ZYO>> it = this.stopAndReleaseInterceptors.iterator();
            while (it.hasNext()) {
                C0ZYO c0zyo = it.next().get();
                if (c0zyo != null) {
                    c0zyo.directRunStopOrRelease();
                }
            }
        }
        InterfaceC905600ZXv interfaceC905600ZXv = this.spmLogger;
        if (interfaceC905600ZXv != null) {
            interfaceC905600ZXv.logPlayerClient("streamNew()", null, false, "");
        }
        boolean zIsSameStream = isSameStream(liveRequest);
        ITTLivePlayer iTTLivePlayer = this.playerContext.f2671m;
        if (iTTLivePlayer != null) {
            iTTLivePlayer.setPreviewFlag(LivePlayerService.INSTANCE.clientIsPreviewUse(this));
        }
        clipRenderViewVertical(0, 0);
        if (!liveRequest.LJJIIJ && zIsSameStream) {
            if (function1 != null) {
                function1.invoke(this.playerContext);
            }
            if (this.outerPlayerContext.LIZ() && Intrinsics.areEqual(this.playerContext.f.LIZJ.getValue(), Boolean.TRUE)) {
                InterfaceC905600ZXv interfaceC905600ZXv2 = this.spmLogger;
                if (interfaceC905600ZXv2 != null) {
                    interfaceC905600ZXv2.logLifeCycle("cur is share player! no need re pull stream", null, true);
                }
                updateRequest(liveRequest);
                this.playerContext.C.markState(Lifecycle.State.RESUMED);
                if (liveRequest.LJIJJ) {
                    this.playerContext.f.LIZJ.LIZ(Boolean.TRUE, "LivePlayerClient stream()");
                }
                this.stateMachine.LJ(new Event.Start(false));
                return;
            }
            Boolean value = getEventHub().getStartPullStream().getValue();
            if (value != null && value.booleanValue()) {
                InterfaceC905600ZXv interfaceC905600ZXv3 = this.spmLogger;
                if (interfaceC905600ZXv3 != null) {
                    interfaceC905600ZXv3.logLifeCycle("has launch pull stream!", null, true);
                    return;
                }
                return;
            }
            resetState(liveRequest, function1, "normal_reset");
            InterfaceC905600ZXv interfaceC905600ZXv4 = this.spmLogger;
            if (interfaceC905600ZXv4 != null) {
                interfaceC905600ZXv4.logCallStack("pull stream");
                return;
            }
            return;
        }
        InterfaceC905600ZXv interfaceC905600ZXv5 = this.spmLogger;
        if (interfaceC905600ZXv5 != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("reset player! needRePullStream : ");
            sb.append(liveRequest.LJJIIJ);
            sb.append(", isSameStream : ");
            sb.append(zIsSameStream);
            interfaceC905600ZXv5.logLifeCycle(StringBuilderCache.release(sb), null, true);
        }
        String strRelease = "";
        if (liveRequest.LJJIIJ) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("");
            sb2.append("&need_repull_stream&");
            strRelease = StringBuilderCache.release(sb2);
        }
        if (!zIsSameStream) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(strRelease);
            sb3.append("&is_not_same_stream&");
            strRelease = StringBuilderCache.release(sb3);
        }
        resetState(liveRequest, function1, strRelease);
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x0114  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void streamOld(com.bytedance.android.livesdkapi.roomplayer.LiveRequest r8, kotlin.jvm.functions.Function1<? super androidx.lifecycle.LifecycleOwner, kotlin.Unit> r9) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 282
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.player.LivePlayerClient.streamOld(com.bytedance.android.livesdkapi.roomplayer.LiveRequest, kotlin.jvm.functions.Function1):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:63:? A[RETURN, SYNTHETIC] */
    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient, com.bytedance.android.livesdkapi.roomplayer.ILivePlayerVRController
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void applyVrEffect(X.C902420ZLp r11, boolean r12) {
        /*
            Method dump skipped, instructions count: 384
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.player.LivePlayerClient.applyVrEffect(X.0ZLp, boolean):void");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00f9  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x010a  */
    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerMonitor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void assembleVolumeParams(java.lang.String r4, java.util.Map<java.lang.String, java.lang.String> r5) {
        /*
            Method dump skipped, instructions count: 306
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.player.LivePlayerClient.assembleVolumeParams(java.lang.String, java.util.Map):void");
    }

    /* JADX WARN: Type inference failed for: r10v4, types: [T, org.json.JSONObject] */
    public final void onMonitorLog(final JSONObject jSONObject, final String str) throws JSONException {
        final boolean z;
        C905790ZYo c905790ZYo;
        C905790ZYo c905790ZYo2;
        String string;
        boolean zIsShown;
        IRenderView renderView;
        ViewParent parent;
        ViewGroup viewGroup;
        String simpleName;
        Integer numValueOf;
        String str2;
        View selfView;
        Boolean mute;
        String string2;
        String str3;
        C670380QBd first;
        C905730ZYi c905730ZYi;
        boolean z2;
        Long l;
        InterfaceC905600ZXv interfaceC905600ZXv;
        LivePlayerService livePlayerService = LivePlayerService.INSTANCE;
        if (!((PlayerSpmLoggerConfig) livePlayerService.getConfig(PlayerSpmLoggerConfig.class)).getUnusedLogOpt() && (interfaceC905600ZXv = this.spmLogger) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onMonitorLog: event: ");
            sb.append(jSONObject);
            sb.append(", tag: ");
            sb.append(str);
            interfaceC905600ZXv.logPlayerClient(StringBuilderCache.release(sb), null, true, "monitor_log");
        }
        if (jSONObject == null) {
            return;
        }
        PlayerApplogConfig playerApplogConfig = (PlayerApplogConfig) livePlayerService.getConfig(PlayerApplogConfig.class);
        Object objOpt = jSONObject.opt("event_key");
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = !playerApplogConfig.getAudiencePlayerInternalUseAppLog();
        long audiencePlayerInternalUseAppLogEventMask = playerApplogConfig.getAudiencePlayerInternalUseAppLogEventMask();
        if (objOpt != null) {
            if (!booleanRef.element && (l = (Long) ((LinkedHashMap) LivePlayerVqosLogger.LIZLLL).get(objOpt)) != null && (audiencePlayerInternalUseAppLogEventMask & l.longValue()) != 0) {
                z2 = false;
            } else {
                z2 = true;
            }
            booleanRef.element = z2;
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        if (!booleanRef.element) {
            ?? jSONObject2 = new JSONObject();
            Iterator<String> itKeys = jSONObject.keys();
            if (itKeys != null) {
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    String strOptString = jSONObject.optString(next);
                    Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                    jSONObject2.put(next, strOptString);
                }
            }
            objectRef.element = jSONObject2;
        }
        if (booleanRef.element && ((PlayerOptimizeConfig) LivePlayerService.INSTANCE.getConfig(PlayerOptimizeConfig.class)).getVqosLoggerAssemblerOpt()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            try {
                C905720ZYh c905720ZYh = this.livePlayerLogger;
                if (c905720ZYh != null && (c905790ZYo = c905720ZYh.LJFF) != null) {
                    c905790ZYo.LJIILIIL(jSONObject);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.pl.liv96", "onMonitorLog", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("fillBusinessParamsToVqosTrace error: ");
                sb2.append(e);
                C0ZZ2.LIZLLL(StringBuilderCache.release(sb2));
            }
        }
        C905720ZYh c905720ZYh2 = this.livePlayerLogger;
        if (c905720ZYh2 != null && (c905790ZYo2 = c905720ZYh2.LJFF) != null) {
            String str4 = "";
            if (Intrinsics.areEqual("play_stop", jSONObject.opt("event_key"))) {
                C905720ZYh livePlayerLogger$live_player_impl_release = c905790ZYo2.LIZ.getLivePlayerLogger$live_player_impl_release();
                if (livePlayerLogger$live_player_impl_release != null && (c905730ZYi = livePlayerLogger$live_player_impl_release.LJ) != null) {
                    c905730ZYi.LJIILIIL(jSONObject);
                }
                try {
                    Boolean bool = c905790ZYo2.LIZ.context().LJIIJ;
                    if (bool == null || (string2 = bool.toString()) == null) {
                        string2 = "";
                    }
                    jSONObject.put("is_0vv", string2);
                    C906210Za4 value = c905790ZYo2.LIZ.getPlayerContext().f.LJJL.getValue();
                    if (value != null) {
                        Integer numValueOf2 = Integer.valueOf(value.LIZ);
                        if (numValueOf2.intValue() >= 0) {
                            jSONObject.put("wtn_state", numValueOf2.intValue());
                            Pair<C670380QBd, ? extends WtnPlayCallback> pair = c905790ZYo2.LIZ.getPlayerContext().M;
                            if (pair == null || (first = pair.getFirst()) == null || (str3 = first.LIZ) == null) {
                                str3 = "";
                            }
                            jSONObject.put("wtn_stream", str3);
                        }
                    }
                } catch (JSONException e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.a.li.pl.mon.liv79", "ubusptvqtra1", "org/json/JSONException", ProfileManager.VERSION);
                    StackTraceElement[] stackTrace = e2.getStackTrace();
                    Intrinsics.checkNotNullExpressionValue(stackTrace, "getStackTrace(...)");
                    C0ZZ2.LIZIZ(ArraysKt___ArraysKt.joinToString$default(stackTrace, (CharSequence) null, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (Function1) null, 63, (Object) null));
                }
            }
            try {
                jSONObject.put("client_is_mute", String.valueOf(c905790ZYo2.LIZ.isMute()));
                ITTLivePlayer iTTLivePlayer = c905790ZYo2.LIZ.getPlayerContext().f2671m;
                if (iTTLivePlayer == null || (mute = iTTLivePlayer.getMute()) == null || (string = mute.toString()) == null) {
                    string = "undefined";
                }
                jSONObject.put("live_player_is_mute", string);
                jSONObject.put("use_scene", c905790ZYo2.LIZ.context().LIZJ.LIZ());
                jSONObject.put("resolution", c905790ZYo2.LIZ.getCurrentResolution());
                IRenderView renderView2 = c905790ZYo2.LIZ.getRenderView();
                if (renderView2 != null && (selfView = renderView2.getSelfView()) != null) {
                    zIsShown = selfView.isShown();
                } else {
                    zIsShown = false;
                }
                jSONObject.put("render_view_is_show", String.valueOf(zIsShown));
                LiveRequest liveRequest = c905790ZYo2.LIZ.getLiveRequest();
                if (liveRequest != null && (str2 = liveRequest.LIZJ) != null) {
                    str4 = str2;
                }
                jSONObject.put("trigger_type", str4);
                if (Intrinsics.areEqual(c905790ZYo2.LIZ.context().LIZJ.LIZ(), "feed_preview") && !zIsShown && (renderView = c905790ZYo2.LIZ.getRenderView()) != null && renderView.getVisibility() == 0) {
                    IRenderView renderView3 = c905790ZYo2.LIZ.getRenderView();
                    if (renderView3 != null) {
                        parent = renderView3.getParent();
                    } else {
                        parent = null;
                    }
                    if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null && viewGroup.getVisibility() == 0) {
                        Pair<ViewGroup, Integer> pairLJIILL = c905790ZYo2.LJIILL();
                        if (pairLJIILL.getFirst() != null) {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("view:");
                            ViewGroup first2 = pairLJIILL.getFirst();
                            if (first2 != null) {
                                simpleName = first2.getClass().getSimpleName();
                            } else {
                                simpleName = null;
                            }
                            sb3.append(simpleName);
                            sb3.append(",index:");
                            sb3.append(pairLJIILL.getSecond().intValue());
                            sb3.append(",visibility:");
                            ViewGroup first3 = pairLJIILL.getFirst();
                            if (first3 != null) {
                                numValueOf = Integer.valueOf(first3.getVisibility());
                            } else {
                                numValueOf = null;
                            }
                            sb3.append(numValueOf);
                            jSONObject.put("invisible_view_info", StringBuilderCache.release(sb3));
                        }
                    }
                }
            } catch (Exception e3) {
                CatcherTrace.reportThrowable(e3, "c.b.a.li.pl.mon.liv79", "ubusptvqtra1", "java/lang/Exception", ProfileManager.VERSION);
                C0ZZ2.LIZIZ(e3.toString());
            }
        }
        Iterator<ILivePlayerEventObserver> it = LivePlayerService.INSTANCE.getEventObserver().iterator();
        while (it.hasNext()) {
            it.next().LJ(this, jSONObject);
        }
        C903550ZPy.LJ(0L, true, false, new Function0<Unit>() { // from class: com.bytedance.android.livesdk.player.LivePlayerClient.onMonitorLog.3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                LivePlayerVqosLogger livePlayerVqosLogger;
                LivePlayerExceptionLogger livePlayerExceptionLogger;
                C905720ZYh livePlayerLogger$live_player_impl_release2;
                C905790ZYo c905790ZYo3;
                if (booleanRef.element) {
                    if (!z && (livePlayerLogger$live_player_impl_release2 = this.getLivePlayerLogger$live_player_impl_release()) != null && (c905790ZYo3 = livePlayerLogger$live_player_impl_release2.LJFF) != null) {
                        c905790ZYo3.LJIILIIL(jSONObject);
                    }
                    this.getPlayerContext().f.LJJIIZI.setValue(jSONObject);
                    C905720ZYh livePlayerLogger$live_player_impl_release3 = this.getLivePlayerLogger$live_player_impl_release();
                    if (livePlayerLogger$live_player_impl_release3 != null && (livePlayerExceptionLogger = livePlayerLogger$live_player_impl_release3.LIZLLL) != null) {
                        livePlayerExceptionLogger.LIZIZ(jSONObject);
                    }
                    this.sendStreamSwitchLogToSlardar(jSONObject);
                    C905720ZYh livePlayerLogger$live_player_impl_release4 = this.getLivePlayerLogger$live_player_impl_release();
                    if (livePlayerLogger$live_player_impl_release4 != null && (livePlayerVqosLogger = livePlayerLogger$live_player_impl_release4.LIZIZ) != null) {
                        livePlayerVqosLogger.LIZIZ(str, jSONObject);
                    }
                } else {
                    JSONObject jSONObject3 = objectRef.element;
                    if (jSONObject3 != null) {
                        LivePlayerClient livePlayerClient = this;
                        livePlayerClient.getPlayerContext().f.LJJIIZI.setValue(jSONObject3);
                        livePlayerClient.sendStreamSwitchLogToSlardar(jSONObject3);
                    }
                }
                return Unit.INSTANCE;
            }
        }, 5);
    }

    @Override // com.bytedance.android.live.player.api.ILivePlayerControl
    public void handleControlMessage(String str, long j, long j2) {
        this.streamControlManager.LIZ(str, j, j2);
    }

    public final void log(String msg, HashMap<String, Object> map, boolean z) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        InterfaceC905600ZXv interfaceC905600ZXv = this.spmLogger;
        if (interfaceC905600ZXv != null) {
            interfaceC905600ZXv.logPlayerClient(msg, map, z, "");
        }
    }

    public final void onHWDrawFrame(HardwareBuffer hardwareBuffer, int[] roi, int i) {
        Intrinsics.checkNotNullParameter(hardwareBuffer, "hardwareBuffer");
        Intrinsics.checkNotNullParameter(roi, "roi");
        this.eventController.LIZJ(hardwareBuffer, roi, i);
    }

    public final void onResolutionSwitch(v vVar, w wVar, VeLivePlayerDef$VeLivePlayerResolutionSwitchReason veLivePlayerDef$VeLivePlayerResolutionSwitchReason) {
        C903550ZPy.LJ(0L, false, false, new ALambdaS547S0200000_22(wVar, this, 103), 7);
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient
    public void setDropFrame(int i, int i2, int i3) {
        if (i2 > -2) {
            this.playerContext.v = i2;
        }
        if (i3 > -1) {
            this.playerContext.w = i3;
        }
        ITTLivePlayer iTTLivePlayer = this.playerContext.f2671m;
        if (iTTLivePlayer != null) {
            iTTLivePlayer.setDropFrame(i, i2, i3);
        }
    }

    private final void resetState(LiveRequest liveRequest, Function1<? super LifecycleOwner, Unit> function1, String str) {
        C905790ZYo c905790ZYo;
        C0ZYM c0zym;
        BackGroundStreamCheckMonitor backGroundStreamCheckMonitor;
        NewPlayerTrafficMonitor newPlayerTrafficMonitor;
        InterfaceC905600ZXv interfaceC905600ZXv = this.spmLogger;
        if (interfaceC905600ZXv != null) {
            interfaceC905600ZXv.logLifeCycle("reset player to pull stream", null, true);
        }
        InterfaceC905600ZXv interfaceC905600ZXv2 = this.spmLogger;
        if (interfaceC905600ZXv2 != null) {
            interfaceC905600ZXv2.logCallStack("reset player to pull stream");
        }
        Iterator<ILivePlayerEventObserver> it = LivePlayerService.INSTANCE.getEventObserver().iterator();
        while (it.hasNext()) {
            it.next().onStreamPreparePlay(this, liveRequest);
        }
        NewPlayerTrafficMonitor newPlayerTrafficMonitor2 = this.mNewPlayerTrafficMonitor;
        if (newPlayerTrafficMonitor2 != null && newPlayerTrafficMonitor2.b && ((C906880Zb9) LivePlayerService.INSTANCE.getConfig(C906880Zb9.class)).LJFF() && (newPlayerTrafficMonitor = this.mNewPlayerTrafficMonitor) != null) {
            newPlayerTrafficMonitor.LJII();
        }
        BackGroundStreamCheckMonitor backGroundStreamCheckMonitor2 = this.mBackGroundStreamCheckMonitor;
        if (backGroundStreamCheckMonitor2 != null && backGroundStreamCheckMonitor2.j && ((C907160Zbb) LivePlayerService.INSTANCE.getConfig(C907160Zbb.class)).LIZLLL() && (backGroundStreamCheckMonitor = this.mBackGroundStreamCheckMonitor) != null) {
            backGroundStreamCheckMonitor.LIZ();
        }
        C905480ZXj c905480ZXj = this.playerContext;
        c905480ZXj.getClass();
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        c905480ZXj.s = str;
        this.playerContext.f2672t++;
        C903530ZPw c903530ZPwContext = context();
        String str2 = liveRequest.LIZJ;
        c903530ZPwContext.getClass();
        Intrinsics.checkNotNullParameter(str2, "<set-?>");
        c903530ZPwContext.LJIIJJI = str2;
        this.outerPlayerContext.LJI = null;
        updateRequest(liveRequest);
        clearObservers();
        if (function1 != null) {
            function1.invoke(this.playerContext);
        }
        if (this.playerContext.f2672t == 1) {
            updateSessionId();
        }
        C905720ZYh c905720ZYh = this.livePlayerLogger;
        if (c905720ZYh != null && (c905790ZYo = c905720ZYh.LJFF) != null && (c0zym = c905790ZYo.LJ) != null) {
            c0zym.LIZIZ = "";
            c0zym.LIZJ = "";
            c0zym.LIZ.clear();
        }
        this.stateMachine.LJ(new Event.Prepare.Reset(""));
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0084  */
    @Override // com.bytedance.android.live.player.api.ILivePlayerControl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void smoothSwitchResolution(java.lang.String r13, int r14, boolean r15) {
        /*
            r12 = this;
            java.lang.String r0 = "resolution"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "switchResolution "
            r1.append(r0)
            r1.append(r13)
            java.lang.String r0 = " reason "
            r1.append(r0)
            r1.append(r14)
            java.lang.String r7 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r8 = 0
            r9 = 0
            r10 = 2
            r6 = r12
            r11 = r8
            log$default(r6, r7, r8, r9, r10, r11)
            if (r15 == 0) goto L3c
            com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub r0 = r6.getEventHub()
            androidx.lifecycle.MutableLiveData r3 = r0.getSmoothSwitchResolutionError()
            androidx.lifecycle.LifecycleOwner r2 = r6.getLifecycleOwner()
            Y.AObjectS109S1100000_22 r1 = new Y.AObjectS109S1100000_22
            r0 = 0
            r1.<init>(r6, r13, r0)
            r3.observe(r2, r1)
        L3c:
            X.0ZXj r0 = r6.playerContext
            com.bytedance.android.livesdk.player.api.ITTLivePlayer r0 = r0.f2671m
            if (r0 == 0) goto L45
            r0.smoothSwitchResolution(r13, r14)
        L45:
            X.0ZXj r5 = r6.playerContext
            if (r14 == 0) goto L84
            r0 = 1
            if (r14 == r0) goto L81
            if (r14 == r10) goto L84
            java.lang.String r2 = "4"
        L50:
            r5.K = r2
            X.0ZUV r4 = new X.0ZUV
            r0 = 12
            r1 = 0
            r4.<init>(r13, r2, r1, r0)
            com.bytedance.android.livesdk.player.LivePlayerService r0 = com.bytedance.android.livesdk.player.LivePlayerService.INSTANCE
            com.bytedance.android.livesdkapi.host.ILivePlayerHostService r3 = r0.hostService()
            if (r3 == 0) goto L72
            java.lang.String r2 = r6.identifier
            java.lang.String r0 = r4.LIZ
            java.util.Map r2 = r3.getQualityBySdkKey(r2, r0)
            if (r2 == 0) goto L72
            java.lang.String r0 = "name"
            java.lang.Object r1 = r2.get(r0)
        L72:
            boolean r0 = r1 instanceof java.lang.String
            if (r0 == 0) goto L7a
            java.lang.String r1 = (java.lang.String) r1
            if (r1 != 0) goto L7c
        L7a:
            java.lang.String r1 = ""
        L7c:
            r4.LIZLLL = r1
            r5.L = r4
            return
        L81:
            java.lang.String r2 = "2"
            goto L50
        L84:
            java.lang.String r2 = "3"
            goto L50
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.player.LivePlayerClient.smoothSwitchResolution(java.lang.String, int, boolean):void");
    }

    @Override // com.bytedance.android.live.player.api.ILivePlayerControl
    public void switchResolution(String resolutionKey, String reason, Map<String, String> map) {
        String str;
        String str2;
        Map<String, Object> qualityBySdkKey;
        InterfaceC903910ZRi interfaceC903910ZRiAppLog;
        Intrinsics.checkNotNullParameter(resolutionKey, "resolutionKey");
        Intrinsics.checkNotNullParameter(reason, "reason");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("switchResolution ");
        sb.append(resolutionKey);
        log$default(this, StringBuilderCache.release(sb), null, false, 2, null);
        IPlayerLogger iPlayerLoggerLogger = logger();
        if (iPlayerLoggerLogger != null && (interfaceC903910ZRiAppLog = iPlayerLoggerLogger.appLog()) != null) {
            interfaceC903910ZRiAppLog.LJIIJJI(getCurrentResolution(), resolutionKey, reason, map);
        }
        ITTLivePlayer iTTLivePlayer = this.playerContext.f2671m;
        if (iTTLivePlayer != null) {
            iTTLivePlayer.switchResolution(resolutionKey);
        }
        C905480ZXj c905480ZXj = this.playerContext;
        if (!Intrinsics.areEqual(reason, "portrait_user_select") && !Intrinsics.areEqual(reason, "landscape_user_select")) {
            str = "4";
        } else {
            str = "2";
        }
        c905480ZXj.K = str;
        C905480ZXj c905480ZXj2 = this.playerContext;
        String str3 = c905480ZXj2.K;
        String str4 = "";
        if (str3 == null) {
            str3 = "";
        }
        Object obj = null;
        C0ZUV c0zuv = new C0ZUV(resolutionKey, str3, null, 12);
        ILivePlayerHostService iLivePlayerHostServiceHostService = LivePlayerService.INSTANCE.hostService();
        if (iLivePlayerHostServiceHostService != null && (qualityBySdkKey = iLivePlayerHostServiceHostService.getQualityBySdkKey(this.identifier, c0zuv.LIZ)) != null) {
            obj = qualityBySdkKey.get("name");
        }
        if ((obj instanceof String) && (str2 = (String) obj) != null) {
            str4 = str2;
        }
        c0zuv.LIZLLL = str4;
        c905480ZXj2.L = c0zuv;
    }

    @Override // com.bytedance.android.live.player.api.ILivePlayerRender
    public int updateRoiSr(boolean z, RectF region, long j) {
        Intrinsics.checkNotNullParameter(region, "region");
        ITTLivePlayer iTTLivePlayer = this.playerContext.f2671m;
        if (iTTLivePlayer == null) {
            return 2;
        }
        C0ZYN c0zyn = this.roiSrParams;
        if (c0zyn != null) {
            Integer numValueOf = Integer.valueOf(iTTLivePlayer.hashCode());
            if (z == c0zyn.LIZ && Intrinsics.areEqual(region, c0zyn.LIZIZ) && j == c0zyn.LIZJ) {
                int i = c0zyn.LIZLLL;
                if (numValueOf != null && numValueOf.intValue() == i) {
                    return 1;
                }
            }
        }
        ITTLivePlayer iTTLivePlayer2 = this.playerContext.f2671m;
        if (iTTLivePlayer2 != null) {
            C0ZYN c0zyn2 = new C0ZYN(z, region, j, iTTLivePlayer2.hashCode());
            iTTLivePlayer2.J(c0zyn2);
            this.roiSrParams = c0zyn2;
            if (z) {
                this.hasRoiSr = Boolean.TRUE;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setRoiSr success:");
            sb.append(z);
            sb.append(',');
            sb.append(region);
            sb.append(',');
            sb.append(j);
            sb.append(',');
            sb.append(this.playerContext.f2671m);
            log$default(this, StringBuilderCache.release(sb), null, false, 6, null);
        }
        return 0;
    }

    @Override // com.bytedance.android.live.player.api.ILivePlayerRender
    public void getBitmap(int i, int i2, Rect srcRect, final Function1<? super Bitmap, Unit> callback) {
        TextureView textureView;
        Intrinsics.checkNotNullParameter(srcRect, "srcRect");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if ((getRenderView() instanceof SurfaceView) && Build.VERSION.SDK_INT >= 26) {
            Object renderView = getRenderView();
            Intrinsics.checkNotNull(renderView, "null cannot be cast to non-null type android.view.SurfaceView");
            SurfaceHolder holder = ((SurfaceView) renderView).getHolder();
            if (holder != null && holder.getSurface() != null && holder.getSurface().isValid() && i > 0 && i2 > 0) {
                final Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i, i2, Bitmap.Config.RGB_565);
                Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                m315x246493cb(holder.getSurface(), srcRect, bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, new PixelCopy.OnPixelCopyFinishedListener() { // from class: X.0WSu
                    @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
                    public final void onPixelCopyFinished(int i3) {
                        if (i3 == 0) {
                            callback.invoke(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                        }
                    }
                }, C903550ZPy.LIZ);
                return;
            }
            return;
        }
        Object renderView2 = getRenderView();
        Bitmap bitmap = null;
        if ((renderView2 instanceof TextureView) && (textureView = (TextureView) renderView2) != null) {
            bitmap = textureView.getBitmap();
        }
        callback.invoke(bitmap);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v57, types: [X.0IQC] */
    public LivePlayerClient(C903750ZQs config, LivePlayerEventController eventController, C905890ZYy audioProcessorProxy, C905490ZXk videoEffectControl) {
        Context context;
        C905720ZYh c905720ZYh;
        IPlayerLogger iPlayerLogger;
        LivePlayerSpmLogger livePlayerSpmLogger;
        C905610ZXw c905610ZXw;
        ILivePlayerVRController iLivePlayerVRController;
        PlayerTimer playerTimer;
        C905530ZXo c905530ZXo;
        NewPlayerTrafficMonitor newPlayerTrafficMonitor;
        Boolean bool;
        Boolean bool2;
        Boolean bool3;
        BackGroundStreamCheckMonitor backGroundStreamCheckMonitor;
        C0ZYV c0zyv;
        SurfaceControlRenderManager surfaceControlRenderManager;
        ActivityLeakChecker activityLeakChecker;
        C905540ZXp c905540ZXp;
        HashMap business;
        LivePlayerClient livePlayerClient;
        IRoomEventHub eventHub;
        final LivePlayerSpmLogger livePlayerSpmLogger2;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(eventController, "eventController");
        Intrinsics.checkNotNullParameter(audioProcessorProxy, "audioProcessorProxy");
        Intrinsics.checkNotNullParameter(videoEffectControl, "videoEffectControl");
        this.config = config;
        this.eventController = eventController;
        this.audioProcessorProxy = audioProcessorProxy;
        this.videoEffectControl = videoEffectControl;
        this.outerPlayerContext = new C903530ZPw(this, config);
        LivePlayerService livePlayerService = LivePlayerService.INSTANCE;
        ILivePlayerHostService iLivePlayerHostServiceHostService = livePlayerService.hostService();
        if (iLivePlayerHostServiceHostService != null) {
            context = iLivePlayerHostServiceHostService.context();
        } else {
            context = null;
        }
        this.context = context;
        if (((PlayerMonitorConfig) livePlayerService.getConfig(PlayerMonitorConfig.class)).getEnable()) {
            c905720ZYh = new C905720ZYh(this);
        } else {
            c905720ZYh = null;
        }
        this.livePlayerLogger = c905720ZYh;
        if (((PlayerMonitorConfig) livePlayerService.getConfig(PlayerMonitorConfig.class)).getEnableOuterLogger()) {
            if (c905720ZYh != null) {
                livePlayerSpmLogger2 = c905720ZYh.LIZJ;
            } else {
                livePlayerSpmLogger2 = null;
            }
            iPlayerLogger = new IPlayerLogger(this, livePlayerSpmLogger2) { // from class: X.0ZXq
                public final LivePlayerClient LIZ;
                public final InterfaceC905600ZXv LIZIZ;

                @Override // com.bytedance.android.livesdkapi.roomplayer.IPlayerLogger
                public final InterfaceC903910ZRi appLog() {
                    C905720ZYh livePlayerLogger$live_player_impl_release = this.LIZ.getLivePlayerLogger$live_player_impl_release();
                    if (livePlayerLogger$live_player_impl_release != null) {
                        return livePlayerLogger$live_player_impl_release.LIZ;
                    }
                    return null;
                }

                @Override // com.bytedance.android.livesdkapi.roomplayer.IPlayerLogger
                public final C0ZRS logAssembler() {
                    C905720ZYh livePlayerLogger$live_player_impl_release = this.LIZ.getLivePlayerLogger$live_player_impl_release();
                    if (livePlayerLogger$live_player_impl_release != null) {
                        return livePlayerLogger$live_player_impl_release.LJFF;
                    }
                    return null;
                }

                @Override // com.bytedance.android.livesdkapi.roomplayer.IPlayerLogger, X.InterfaceC905600ZXv
                public final void logAudio(String msg) {
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    InterfaceC905600ZXv interfaceC905600ZXv = this.LIZIZ;
                    if (interfaceC905600ZXv != null) {
                        interfaceC905600ZXv.logAudio(msg);
                    }
                }

                @Override // com.bytedance.android.livesdkapi.roomplayer.IPlayerLogger, X.InterfaceC905600ZXv
                public final void logCallStack(String msg) {
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    InterfaceC905600ZXv interfaceC905600ZXv = this.LIZIZ;
                    if (interfaceC905600ZXv != null) {
                        interfaceC905600ZXv.logCallStack(msg);
                    }
                }

                @Override // com.bytedance.android.livesdkapi.roomplayer.IPlayerLogger, X.InterfaceC905600ZXv
                public final void logExtraRender(String msg) {
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    InterfaceC905600ZXv interfaceC905600ZXv = this.LIZIZ;
                    if (interfaceC905600ZXv != null) {
                        interfaceC905600ZXv.logExtraRender(msg);
                    }
                }

                @Override // com.bytedance.android.livesdkapi.roomplayer.IPlayerLogger, X.InterfaceC905600ZXv
                public final void logLivePlayer(String msg) {
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    InterfaceC905600ZXv interfaceC905600ZXv = this.LIZIZ;
                    if (interfaceC905600ZXv != null) {
                        interfaceC905600ZXv.logLivePlayer(msg);
                    }
                }

                {
                    Intrinsics.checkNotNullParameter(this, "client");
                    this.LIZ = this;
                    this.LIZIZ = livePlayerSpmLogger2;
                }

                @Override // com.bytedance.android.livesdkapi.roomplayer.IPlayerLogger, X.InterfaceC905600ZXv
                public final void logPlayerClientEventHub(String msg, HashMap<String, Object> map) {
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    InterfaceC905600ZXv interfaceC905600ZXv = this.LIZIZ;
                    if (interfaceC905600ZXv != null) {
                        interfaceC905600ZXv.logPlayerClientEventHub(msg, map);
                    }
                }

                @Override // com.bytedance.android.livesdkapi.roomplayer.IPlayerLogger, X.InterfaceC905600ZXv
                public final void logPlayerException(String msg, HashMap<String, Object> map) {
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    InterfaceC905600ZXv interfaceC905600ZXv = this.LIZIZ;
                    if (interfaceC905600ZXv != null) {
                        interfaceC905600ZXv.logPlayerException(msg, map);
                    }
                }

                @Override // com.bytedance.android.livesdkapi.roomplayer.IPlayerLogger, X.InterfaceC905600ZXv
                public final void logPlayerMonitor(String msg, HashMap<String, Object> map) {
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    InterfaceC905600ZXv interfaceC905600ZXv = this.LIZIZ;
                    if (interfaceC905600ZXv != null) {
                        interfaceC905600ZXv.logPlayerMonitor(msg, map);
                    }
                }

                @Override // com.bytedance.android.livesdkapi.roomplayer.IPlayerLogger, X.InterfaceC905600ZXv
                public final void logPlayerMute(String msg, HashMap<String, Object> map) {
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    InterfaceC905600ZXv interfaceC905600ZXv = this.LIZIZ;
                    if (interfaceC905600ZXv != null) {
                        interfaceC905600ZXv.logPlayerMute(msg, map);
                    }
                }

                @Override // com.bytedance.android.livesdkapi.roomplayer.IPlayerLogger, X.InterfaceC905600ZXv
                public final void logPlayerWidget(String msg, HashMap<String, Object> map) {
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    InterfaceC905600ZXv interfaceC905600ZXv = this.LIZIZ;
                    if (interfaceC905600ZXv != null) {
                        interfaceC905600ZXv.logPlayerWidget(msg, map);
                    }
                }

                @Override // com.bytedance.android.livesdkapi.roomplayer.IPlayerLogger, X.InterfaceC905600ZXv
                public final void logLifeCycle(String msg, HashMap<String, Object> map, boolean z) {
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    InterfaceC905600ZXv interfaceC905600ZXv = this.LIZIZ;
                    if (interfaceC905600ZXv != null) {
                        interfaceC905600ZXv.logLifeCycle(msg, map, z);
                    }
                }

                @Override // com.bytedance.android.livesdkapi.roomplayer.IPlayerLogger, X.InterfaceC905600ZXv
                public final void logPlayerView(String msg, HashMap<String, Object> map, boolean z) {
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    InterfaceC905600ZXv interfaceC905600ZXv = this.LIZIZ;
                    if (interfaceC905600ZXv != null) {
                        interfaceC905600ZXv.logPlayerView(msg, map, z);
                    }
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // com.bytedance.android.livesdkapi.roomplayer.IPlayerLogger
                public final void feedbackException(String exception, String exceptionReason, Map<String, String> map) {
                    LivePlayerExceptionLogger livePlayerExceptionLogger;
                    Set<Map.Entry<String, String>> setEntrySet;
                    Intrinsics.checkNotNullParameter(exception, "exception");
                    Intrinsics.checkNotNullParameter(exceptionReason, "exceptionReason");
                    Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("exception_log_type", "feedback"));
                    if (map != null && (setEntrySet = map.entrySet()) != null) {
                        Iterator<T> it = setEntrySet.iterator();
                        while (it.hasNext()) {
                            Map.Entry entry = (Map.Entry) it.next();
                            mapMutableMapOf.put(entry.getKey(), entry.getValue());
                        }
                    }
                    C905720ZYh livePlayerLogger$live_player_impl_release = this.LIZ.getLivePlayerLogger$live_player_impl_release();
                    if (livePlayerLogger$live_player_impl_release != null && (livePlayerExceptionLogger = livePlayerLogger$live_player_impl_release.LIZLLL) != 0) {
                        livePlayerExceptionLogger.LIZLLL(exception, exceptionReason, mapMutableMapOf);
                    }
                }

                @Override // com.bytedance.android.livesdkapi.roomplayer.IPlayerLogger, X.InterfaceC905600ZXv
                public final void logPlayerClient(String msg, HashMap<String, Object> map, boolean z, String subTag) {
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    Intrinsics.checkNotNullParameter(subTag, "subTag");
                    InterfaceC905600ZXv interfaceC905600ZXv = this.LIZIZ;
                    if (interfaceC905600ZXv != null) {
                        interfaceC905600ZXv.logPlayerClient(msg, map, z, subTag);
                    }
                }
            };
        } else {
            iPlayerLogger = null;
        }
        this.livePlayerOuterLogger = iPlayerLogger;
        if (c905720ZYh != null) {
            livePlayerSpmLogger = c905720ZYh.LIZJ;
        } else {
            livePlayerSpmLogger = null;
        }
        this.spmLogger = livePlayerSpmLogger;
        if (((C0ZYY) livePlayerService.getConfig(C0ZYY.class)).LIZ()) {
            c905610ZXw = new C905610ZXw();
        } else {
            c905610ZXw = null;
        }
        this.costTracer = c905610ZXw;
        this.eventHub = new PlayerEventHub(this);
        Context context2 = this.context;
        IRoomEventHub eventHub2 = getEventHub();
        Intrinsics.checkNotNull(eventHub2, "null cannot be cast to non-null type com.bytedance.android.livesdk.player.PlayerEventHub");
        C905480ZXj c905480ZXj = new C905480ZXj(context2, (PlayerEventHub) eventHub2, this, ((C0ZYT) livePlayerService.getConfig(C0ZYT.class)).LIZJ());
        videoEffectControl.getClass();
        videoEffectControl.a = c905480ZXj;
        this.playerContext = c905480ZXj;
        LivePlayerBuilder livePlayerBuilder = new LivePlayerBuilder(this.context, c905480ZXj, this);
        final WeakReference weakReference = new WeakReference(this);
        livePlayerBuilder.LJ = new ILiveListener(weakReference) { // from class: X.0ZXn
            public final WeakReference<LivePlayerClient> LIZ;

            @Override // com.ss.videoarch.liveplayer.ILiveListener
            public final void onCacheFileCompletion() {
                LivePlayerClient livePlayerClient2 = this.LIZ.get();
                if (livePlayerClient2 != null) {
                    livePlayerClient2.onCacheFileCompletion();
                }
            }

            @Override // com.ss.videoarch.liveplayer.ILiveListener
            public final void onCompletion() {
                LivePlayerClient livePlayerClient2 = this.LIZ.get();
                if (livePlayerClient2 != null) {
                    livePlayerClient2.onCompletion();
                }
            }

            @Override // com.ss.videoarch.liveplayer.ILiveListener
            public final void onPrepared() {
                LivePlayerClient livePlayerClient2 = this.LIZ.get();
                if (livePlayerClient2 != null) {
                    livePlayerClient2.onPrepared();
                }
            }

            @Override // com.ss.videoarch.liveplayer.ILiveListener
            public final void onStallEnd() {
                LivePlayerClient livePlayerClient2 = this.LIZ.get();
                if (livePlayerClient2 != null) {
                    livePlayerClient2.onStallEnd();
                }
            }

            @Override // com.ss.videoarch.liveplayer.ILiveListener
            public final void onStallStart() {
                LivePlayerClient livePlayerClient2 = this.LIZ.get();
                if (livePlayerClient2 != null) {
                    livePlayerClient2.onStallStart();
                }
            }

            @Override // com.ss.videoarch.liveplayer.ILiveListener
            public final String onMuteIssueWarning() {
                String strOnMuteIssueWarning;
                LivePlayerClient livePlayerClient2 = this.LIZ.get();
                if (livePlayerClient2 == null || (strOnMuteIssueWarning = livePlayerClient2.onMuteIssueWarning()) == null) {
                    return "";
                }
                return strOnMuteIssueWarning;
            }

            {
                Intrinsics.checkNotNullParameter(weakReference, "playerClient");
                this.LIZ = weakReference;
            }

            @Override // com.ss.videoarch.liveplayer.ILiveListener
            public final void onAudioRenderStall(int i) {
                LivePlayerClient livePlayerClient2 = this.LIZ.get();
                if (livePlayerClient2 != null) {
                    livePlayerClient2.onAudioRenderStall(i);
                }
            }

            @Override // com.ss.videoarch.liveplayer.ILiveListener
            public final void onError(LiveError liveError) {
                LivePlayerClient livePlayerClient2 = this.LIZ.get();
                if (livePlayerClient2 != null) {
                    livePlayerClient2.onError(liveError);
                }
            }

            @Override // com.ss.videoarch.liveplayer.ILiveListener
            public final void onFirstFrame(boolean z) {
                LivePlayerClient livePlayerClient2 = this.LIZ.get();
                if (livePlayerClient2 != null) {
                    livePlayerClient2.onFirstFrame(z);
                }
            }

            @Override // com.ss.videoarch.liveplayer.ILiveListener
            public final void onResolutionDegrade(String str) {
                LivePlayerClient livePlayerClient2 = this.LIZ.get();
                if (livePlayerClient2 != null) {
                    livePlayerClient2.onResolutionDegrade(str);
                }
            }

            @Override // com.ss.videoarch.liveplayer.ILiveListener
            public final void onSeiUpdate(String str) {
                LivePlayerClient livePlayerClient2 = this.LIZ.get();
                if (livePlayerClient2 != null) {
                    livePlayerClient2.onSeiUpdate(str);
                }
            }

            @Override // com.ss.videoarch.liveplayer.ILiveListener
            public final void onTextureRenderDrawFrame(Surface surface) {
                LivePlayerClient livePlayerClient2 = this.LIZ.get();
                if (livePlayerClient2 != null) {
                    livePlayerClient2.onTextureRenderDrawFrame(surface);
                }
            }

            @Override // com.ss.videoarch.liveplayer.ILiveListener
            public final void onVideoRenderStall(int i) {
                LivePlayerClient livePlayerClient2 = this.LIZ.get();
                if (livePlayerClient2 != null) {
                    livePlayerClient2.onVideoRenderStall(i);
                }
            }

            @Override // com.ss.videoarch.liveplayer.ILiveListener
            public final void onAudioFrameRenderMetaInfo(s sVar) {
                LivePlayerClient livePlayerClient2;
                if (sVar != null && (livePlayerClient2 = this.LIZ.get()) != null) {
                    livePlayerClient2.onAudioPtsUpdate(sVar.LIZ);
                }
            }

            @Override // com.ss.videoarch.liveplayer.ILiveListener
            public final void onBinarySeiUpdate(ByteBuffer buffer) {
                Intrinsics.checkNotNullParameter(buffer, "buffer");
                LivePlayerClient livePlayerClient2 = this.LIZ.get();
                if (livePlayerClient2 != null) {
                    livePlayerClient2.onBinarySeiUpdate(buffer);
                }
            }

            @Override // com.ss.videoarch.liveplayer.ILiveListener
            public final void onVideoFrameRenderMetaInfo(b0 b0Var) {
                LivePlayerClient livePlayerClient2;
                if (b0Var != null && (livePlayerClient2 = this.LIZ.get()) != null) {
                    livePlayerClient2.onVideoPtsUpdate(b0Var.LIZ);
                }
            }

            @Override // com.ss.videoarch.liveplayer.ILiveListener
            public final void onAbrSwitch(String str, int i) {
                LivePlayerClient livePlayerClient2 = this.LIZ.get();
                if (livePlayerClient2 != null) {
                    livePlayerClient2.onAbrSwitch(str, i);
                }
            }

            @Override // com.ss.videoarch.liveplayer.ILiveListener
            public final void onMonitorLog(JSONObject jSONObject, String str) throws JSONException {
                LivePlayerClient livePlayerClient2 = this.LIZ.get();
                if (livePlayerClient2 != null) {
                    livePlayerClient2.onMonitorLog(jSONObject, str);
                }
            }

            @Override // com.ss.videoarch.liveplayer.ILiveListener
            public final void onNetworkQualityChanged(int i, String str) {
                LivePlayerClient livePlayerClient2 = this.LIZ.get();
                if (livePlayerClient2 != null) {
                    livePlayerClient2.onNetworkQualityChanged(i, str);
                }
            }

            @Override // com.ss.videoarch.liveplayer.ILiveListener
            public final void onReportALog(int i, String str) {
                LivePlayerClient livePlayerClient2 = this.LIZ.get();
                if (livePlayerClient2 != null) {
                    livePlayerClient2.onReportALog(i, str);
                }
            }

            @Override // com.ss.videoarch.liveplayer.ILiveListener
            public final void onResponseSmoothSwitch(boolean z, int i) {
                LivePlayerClient livePlayerClient2 = this.LIZ.get();
                if (livePlayerClient2 != null) {
                    livePlayerClient2.onResponseSmoothSwitch(z, i);
                }
            }

            @Override // com.ss.videoarch.liveplayer.ILiveListener
            public final void onVideoSizeChanged(int i, int i2) {
                LivePlayerClient livePlayerClient2 = this.LIZ.get();
                if (livePlayerClient2 != null) {
                    livePlayerClient2.onVideoSizeChanged(i, i2);
                }
            }

            @Override // com.ss.videoarch.liveplayer.ILiveListener
            public final void onResolutionSwitch(v vVar, w wVar, VeLivePlayerDef$VeLivePlayerResolutionSwitchReason veLivePlayerDef$VeLivePlayerResolutionSwitchReason) {
                LivePlayerClient livePlayerClient2 = this.LIZ.get();
                if (livePlayerClient2 != null) {
                    livePlayerClient2.onResolutionSwitch(vVar, wVar, veLivePlayerDef$VeLivePlayerResolutionSwitchReason);
                }
            }

            @Override // com.ss.videoarch.liveplayer.ILiveListener
            public final void onHeadPoseUpdate(float f, float f2, float f3, float f4, float f5, float f6, float f7) {
                LivePlayerClient livePlayerClient2 = this.LIZ.get();
                if (livePlayerClient2 != null) {
                    livePlayerClient2.onHeadPoseUpdate(f, f2, f3, f4, f5, f6, f7);
                }
            }
        };
        C905480ZXj c905480ZXj2 = livePlayerBuilder.LIZIZ;
        c905480ZXj2.b = livePlayerBuilder;
        c905480ZXj2.B = C905780ZYn.LIZ;
        final WeakReference weakReference2 = new WeakReference(this);
        livePlayerBuilder.LJI = new x(weakReference2) { // from class: X.0ZXl
            public final WeakReference<LivePlayerClient> LIZ;

            @Override // com.ss.videoarch.liveplayer.x
            public final void LIZJ() {
            }

            @Override // com.ss.videoarch.liveplayer.x
            public final void LIZLLL() {
            }

            @Override // com.ss.videoarch.liveplayer.x
            public final void LJIIJJI() {
            }

            @Override // com.ss.videoarch.liveplayer.x
            public final void LJIILL() {
            }

            @Override // com.ss.videoarch.liveplayer.x
            public final void LJIIZILJ() {
            }

            @Override // com.ss.videoarch.liveplayer.x
            public final void LJIJ() {
            }

            @Override // com.ss.videoarch.liveplayer.x
            public final void onStallEnd() {
                LivePlayerClient livePlayerClient2 = this.LIZ.get();
                if (livePlayerClient2 != null) {
                    livePlayerClient2.onStallEnd();
                }
            }

            @Override // com.ss.videoarch.liveplayer.x
            public final void onStallStart() {
                LivePlayerClient livePlayerClient2 = this.LIZ.get();
                if (livePlayerClient2 != null) {
                    livePlayerClient2.onStallStart();
                }
            }

            @Override // com.ss.videoarch.liveplayer.x
            public final void LJII() {
                C905890ZYy audioProcessorProxy2;
                C905900ZYz c905900ZYz;
                LivePlayerClient livePlayerClient2 = this.LIZ.get();
                if (livePlayerClient2 != null && (audioProcessorProxy2 = livePlayerClient2.getAudioProcessorProxy()) != null && (c905900ZYz = audioProcessorProxy2.i) != null) {
                    c905900ZYz.LIZJ();
                }
            }

            @Override // com.ss.videoarch.liveplayer.x
            public final void LJIJI() {
                C905890ZYy audioProcessorProxy2;
                C905900ZYz c905900ZYz;
                LivePlayerClient livePlayerClient2 = this.LIZ.get();
                if (livePlayerClient2 != null && (audioProcessorProxy2 = livePlayerClient2.getAudioProcessorProxy()) != null && (c905900ZYz = audioProcessorProxy2.i) != null) {
                    c905900ZYz.LJFF(2);
                }
            }

            @Override // com.ss.videoarch.liveplayer.x
            public final String onMuteIssueWarning() {
                String strOnMuteIssueWarning;
                LivePlayerClient livePlayerClient2 = this.LIZ.get();
                if (livePlayerClient2 == null || (strOnMuteIssueWarning = livePlayerClient2.onMuteIssueWarning()) == null) {
                    return "";
                }
                return strOnMuteIssueWarning;
            }

            {
                Intrinsics.checkNotNullParameter(weakReference2, "playerClient");
                this.LIZ = weakReference2;
            }

            @Override // com.ss.videoarch.liveplayer.x
            public final void LIZIZ(boolean z) {
                LivePlayerClient livePlayerClient2 = this.LIZ.get();
                if (livePlayerClient2 != null) {
                    livePlayerClient2.onFirstFrame(z);
                }
            }

            @Override // com.ss.videoarch.liveplayer.x
            public final void LJ(long j) {
                LivePlayerClient livePlayerClient2 = this.LIZ.get();
                if (livePlayerClient2 != null) {
                    livePlayerClient2.onVideoRenderStallNew(j);
                }
            }

            @Override // com.ss.videoarch.liveplayer.x
            public final void LJIIIIZZ(long j) {
                LivePlayerClient livePlayerClient2 = this.LIZ.get();
                if (livePlayerClient2 != null) {
                    livePlayerClient2.onAudioRenderStallNew(j);
                }
            }

            @Override // com.ss.videoarch.liveplayer.x
            public final void LJIIJ(v vVar) {
                LivePlayerClient livePlayerClient2 = this.LIZ.get();
                if (livePlayerClient2 != null) {
                    livePlayerClient2.onResolutionDegrade(vVar.LIZ);
                }
            }

            @Override // com.ss.videoarch.liveplayer.x
            public final void LJIJJLI(String str) {
                LivePlayerClient livePlayerClient2 = this.LIZ.get();
                if (livePlayerClient2 != null) {
                    livePlayerClient2.onSeiUpdate(str);
                }
            }

            @Override // com.ss.videoarch.liveplayer.x
            public final void onAudioFrameRenderMetaInfo(s sVar) {
                LivePlayerClient livePlayerClient2 = this.LIZ.get();
                if (livePlayerClient2 != null) {
                    livePlayerClient2.onAudioPtsUpdate(sVar.LIZ);
                }
            }

            @Override // com.ss.videoarch.liveplayer.x
            public final void onBinarySeiUpdate(ByteBuffer byteBuffer) {
                LivePlayerClient livePlayerClient2 = this.LIZ.get();
                if (livePlayerClient2 != null) {
                    livePlayerClient2.onBinarySeiUpdate(byteBuffer);
                }
            }

            @Override // com.ss.videoarch.liveplayer.x
            public final void onTextureRenderDrawFrame(Surface surface) {
                LivePlayerClient livePlayerClient2 = this.LIZ.get();
                if (livePlayerClient2 != null) {
                    livePlayerClient2.onTextureRenderDrawFrame(surface);
                }
            }

            @Override // com.ss.videoarch.liveplayer.x
            public final void onVideoFrameRenderMetaInfo(b0 b0Var) {
                LivePlayerClient livePlayerClient2 = this.LIZ.get();
                if (livePlayerClient2 != null) {
                    livePlayerClient2.onVideoPtsUpdate(b0Var.LIZ);
                }
            }

            @Override // com.ss.videoarch.liveplayer.x
            public final void LJIIIZ(VeLivePlayerDef$VeLivePlayerStatus veLivePlayerDef$VeLivePlayerStatus) {
                LivePlayerClient livePlayerClient2;
                if (veLivePlayerDef$VeLivePlayerStatus == VeLivePlayerDef$VeLivePlayerStatus.VeLivePlayerStatusPrepared && (livePlayerClient2 = this.LIZ.get()) != null) {
                    livePlayerClient2.onPrepared();
                }
            }

            @Override // com.ss.videoarch.liveplayer.x
            public final void LJI(t tVar) {
                C905480ZXj playerContext;
                p5 p5Var;
                LivePlayerClient livePlayerClient2 = this.LIZ.get();
                if (livePlayerClient2 != null && (playerContext = livePlayerClient2.getPlayerContext()) != null && (p5Var = playerContext.G) != null) {
                    p5Var.LJ = Integer.valueOf(-tVar.LIZIZ);
                    p5Var.LJFF = Integer.valueOf(-tVar.LIZ);
                }
            }

            @Override // com.ss.videoarch.liveplayer.x
            public final void LJIILJJIL(p pVar) {
                C905480ZXj playerContext;
                p5 p5Var;
                LivePlayerClient livePlayerClient2 = this.LIZ.get();
                if (livePlayerClient2 != null && (playerContext = livePlayerClient2.getPlayerContext()) != null && (p5Var = playerContext.G) != null) {
                    p5Var.LIZ = Float.valueOf(pVar.LIZ);
                    p5Var.LIZIZ = Float.valueOf(pVar.LIZIZ);
                    p5Var.LIZJ = Float.valueOf(pVar.LIZJ);
                    p5Var.LIZLLL = Boolean.valueOf(pVar.LIZLLL);
                }
            }

            @Override // com.ss.videoarch.liveplayer.x
            public final void LJIILLIIL(w wVar) {
                int i = wVar.LIZ;
                if (i == -3) {
                    return;
                }
                if (i == -101) {
                    LivePlayerClient livePlayerClient2 = this.LIZ.get();
                    if (livePlayerClient2 != null) {
                        livePlayerClient2.onCompletion();
                        return;
                    }
                    return;
                }
                LivePlayerClient livePlayerClient3 = this.LIZ.get();
                if (livePlayerClient3 == null) {
                    return;
                }
                livePlayerClient3.onError(wVar);
            }

            @Override // com.ss.videoarch.liveplayer.x
            public final void LJIJJ(r rVar) {
                C905890ZYy audioProcessorProxy2;
                LivePlayerClient livePlayerClient2 = this.LIZ.get();
                if (livePlayerClient2 != null && (audioProcessorProxy2 = livePlayerClient2.getAudioProcessorProxy()) != null && (!audioProcessorProxy2.a.isEmpty()) && rVar != null) {
                    audioProcessorProxy2.i.LJ(rVar.LIZIZ, rVar.LIZJ, rVar.LIZ);
                }
            }

            @Override // com.ss.videoarch.liveplayer.x
            public final void onMonitorLog(JSONObject jSONObject, String str) throws JSONException {
                LivePlayerClient livePlayerClient2 = this.LIZ.get();
                if (livePlayerClient2 != null) {
                    livePlayerClient2.onMonitorLog(jSONObject, str);
                }
            }

            @Override // com.ss.videoarch.liveplayer.x
            public final void onNetworkQualityChanged(int i, String str) {
                LivePlayerClient livePlayerClient2 = this.LIZ.get();
                if (livePlayerClient2 != null) {
                    livePlayerClient2.onNetworkQualityChanged(i, str);
                }
            }

            @Override // com.ss.videoarch.liveplayer.x
            public final void onReportALog(int i, String str) {
                LivePlayerClient livePlayerClient2 = this.LIZ.get();
                if (livePlayerClient2 != null) {
                    livePlayerClient2.onReportALog(i, str);
                }
            }

            @Override // com.ss.videoarch.liveplayer.x
            public final void onResponseSmoothSwitch(boolean z, int i) {
                LivePlayerClient livePlayerClient2 = this.LIZ.get();
                if (livePlayerClient2 != null) {
                    livePlayerClient2.onResponseSmoothSwitch(z, i);
                }
            }

            @Override // com.ss.videoarch.liveplayer.x
            public final void onVideoSizeChanged(int i, int i2) {
                LivePlayerClient livePlayerClient2 = this.LIZ.get();
                if (livePlayerClient2 != null) {
                    livePlayerClient2.onVideoSizeChanged(i, i2);
                }
            }

            @Override // com.ss.videoarch.liveplayer.x
            public final void LIZ(int i, int i2, int i3) {
                C905890ZYy audioProcessorProxy2;
                C905900ZYz c905900ZYz;
                LivePlayerClient livePlayerClient2 = this.LIZ.get();
                if (livePlayerClient2 != null && (audioProcessorProxy2 = livePlayerClient2.getAudioProcessorProxy()) != null && (c905900ZYz = audioProcessorProxy2.i) != null) {
                    c905900ZYz.LIZLLL(i, i2, -1, i3);
                }
            }

            @Override // com.ss.videoarch.liveplayer.IABRObserver
            public final void LJFF(q qVar, v vVar, v vVar2) {
                VideoLiveManager videoLiveManagerK0;
                LivePlayerClient livePlayerClient2;
                C905480ZXj playerContext;
                ITTLivePlayer iTTLivePlayer;
                LivePlayerClient livePlayerClient3 = this.LIZ.get();
                if (livePlayerClient3 != null && (playerContext = livePlayerClient3.getPlayerContext()) != null && (iTTLivePlayer = playerContext.f2671m) != null) {
                    videoLiveManagerK0 = iTTLivePlayer.k0();
                } else {
                    videoLiveManagerK0 = null;
                }
                if (Intrinsics.areEqual(qVar, videoLiveManagerK0) && (livePlayerClient2 = this.LIZ.get()) != null) {
                    livePlayerClient2.getAbrControl$live_player_impl_release();
                }
            }

            @Override // com.ss.videoarch.liveplayer.x
            public final void onResolutionSwitch(v vVar, w wVar, VeLivePlayerDef$VeLivePlayerResolutionSwitchReason veLivePlayerDef$VeLivePlayerResolutionSwitchReason) {
                LivePlayerClient livePlayerClient2;
                VeLivePlayerDef$VeLivePlayerResolutionSwitchReason veLivePlayerDef$VeLivePlayerResolutionSwitchReason2 = VeLivePlayerDef$VeLivePlayerResolutionSwitchReason.VeLiveplayerResolutionSwitchByAuto;
                if (veLivePlayerDef$VeLivePlayerResolutionSwitchReason == veLivePlayerDef$VeLivePlayerResolutionSwitchReason2 && wVar.LIZ == 0 && (livePlayerClient2 = this.LIZ.get()) != null) {
                    livePlayerClient2.onAbrSwitch(vVar.LIZ, veLivePlayerDef$VeLivePlayerResolutionSwitchReason2.ordinal());
                }
                LivePlayerClient livePlayerClient3 = this.LIZ.get();
                if (livePlayerClient3 != null) {
                    livePlayerClient3.onResolutionSwitch(vVar, wVar, veLivePlayerDef$VeLivePlayerResolutionSwitchReason);
                }
            }

            @Override // com.ss.videoarch.liveplayer.IABRObserver
            public final IABRObserver.SwitchPermissionRequestResult LJIILIIL(q qVar, v vVar, v vVar2) {
                VideoLiveManager videoLiveManagerK0;
                C0ZYV abrControl$live_player_impl_release;
                C905480ZXj playerContext;
                ITTLivePlayer iTTLivePlayer;
                LivePlayerClient livePlayerClient2 = this.LIZ.get();
                if (livePlayerClient2 != null && (playerContext = livePlayerClient2.getPlayerContext()) != null && (iTTLivePlayer = playerContext.f2671m) != null) {
                    videoLiveManagerK0 = iTTLivePlayer.k0();
                } else {
                    videoLiveManagerK0 = null;
                }
                if (Intrinsics.areEqual(qVar, videoLiveManagerK0)) {
                    LivePlayerClient livePlayerClient3 = this.LIZ.get();
                    if (livePlayerClient3 != null && (abrControl$live_player_impl_release = livePlayerClient3.getAbrControl$live_player_impl_release()) != null) {
                        String resolutionStr = vVar.LIZ;
                        Intrinsics.checkNotNullExpressionValue(resolutionStr, "resolutionStr");
                        String resolutionStr2 = vVar2.LIZ;
                        Intrinsics.checkNotNullExpressionValue(resolutionStr2, "resolutionStr");
                        IABRObserver.SwitchPermissionRequestResult switchPermissionRequestResult = IABRObserver.SwitchPermissionRequestResult.APPROVED;
                        if (Intrinsics.areEqual(abrControl$live_player_impl_release.LIZ.getPlayerContext().K, ProfileManager.VERSION) || Intrinsics.areEqual(abrControl$live_player_impl_release.LIZ.getPlayerContext().K, "2")) {
                            switchPermissionRequestResult = IABRObserver.SwitchPermissionRequestResult.REJECTED_FOR_FIXED_RESOLUTION;
                        }
                        LivePlayerClient livePlayerClient4 = abrControl$live_player_impl_release.LIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("shouldAutomaticallySwitch ");
                        sb.append(resolutionStr);
                        sb.append(' ');
                        sb.append(resolutionStr2);
                        sb.append(' ');
                        sb.append(switchPermissionRequestResult.name());
                        LivePlayerClient.log$default(livePlayerClient4, StringBuilderCache.release(sb), null, false, 6, null);
                        return switchPermissionRequestResult;
                    }
                    return IABRObserver.SwitchPermissionRequestResult.APPROVED;
                }
                return IABRObserver.SwitchPermissionRequestResult.APPROVED;
            }

            @Override // com.ss.videoarch.liveplayer.x
            public final void LJIIL(float f, float f2, float f3, float f4) {
                LivePlayerClient livePlayerClient2 = this.LIZ.get();
                if (livePlayerClient2 != null) {
                    livePlayerClient2.onHeadPoseUpdate(f, f2, f3, f4, 0.0f, 0.0f, 0.0f);
                }
            }
        };
        final WeakReference weakReference3 = new WeakReference(this);
        livePlayerBuilder.LJFF = new c(weakReference3) { // from class: X.0ZY5
            public final WeakReference<LivePlayerClient> LIZ;

            {
                Intrinsics.checkNotNullParameter(weakReference3, "playerClient");
                this.LIZ = weakReference3;
            }

            @Override // com.ss.videoarch.liveplayer.c
            public final void LIZ(c.a aVar) {
                LivePlayerClient livePlayerClient2;
                if (aVar.LIZIZ != null && aVar.LIZ != null && (livePlayerClient2 = this.LIZ.get()) != null) {
                    HardwareBuffer hardwareBuffer = aVar.LIZ;
                    Intrinsics.checkNotNullExpressionValue(hardwareBuffer, "hardwareBuffer");
                    int[] roi = aVar.LIZIZ;
                    Intrinsics.checkNotNullExpressionValue(roi, "roi");
                    livePlayerClient2.onHWDrawFrame(hardwareBuffer, roi, aVar.LIZJ);
                }
            }
        };
        this.playerBuilder = livePlayerBuilder;
        LivePlayerStateMachine livePlayerStateMachine = new LivePlayerStateMachine(c905480ZXj);
        this.stateMachine = livePlayerStateMachine;
        if (((PlayerVrConfig) livePlayerService.getConfig(PlayerVrConfig.class)).LJFF()) {
            iLivePlayerVRController = new ILivePlayerVRController(this) { // from class: X.0ZQk
                public final LivePlayerClient a;
                public boolean b;
                public int c;
                public boolean d;
                public float e;
                public float f;
                public float g;
                public boolean h;

                @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerVRController
                public final void applyVrEffect(C902420ZLp c902420ZLp, boolean z) {
                    throw null;
                }

                @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerVRController
                public final int getGyroStatusInitial() {
                    return this.a.getPlayerContext().H;
                }

                /* JADX WARN: Removed duplicated region for block: B:55:0x00bb  */
                @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerVRController
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final int getVRFov() {
                    /*
                        r10 = this;
                        kotlin.Lazy r0 = com.bytedance.android.livesdk.player.setting.SettingKeyUtils.LJFF
                        java.lang.Object r0 = r0.getValue()
                        java.lang.Boolean r0 = (java.lang.Boolean) r0
                        boolean r0 = r0.booleanValue()
                        r5 = -1
                        if (r0 == 0) goto L1e
                        com.bytedance.android.livesdk.player.LivePlayerClient r0 = r10.a
                        X.0ZXj r0 = r0.getPlayerContext()
                        com.bytedance.android.livesdk.player.model.LiveStreamData r0 = r0.y
                        if (r0 == 0) goto L1d
                        int r5 = r0.LIZLLL()
                    L1d:
                        return r5
                    L1e:
                        boolean r0 = r10.b
                        if (r0 == 0) goto L25
                        int r5 = r10.c
                        return r5
                    L25:
                        com.bytedance.android.livesdk.player.LivePlayerClient r0 = r10.a
                        X.0ZXj r0 = r0.getPlayerContext()
                        com.bytedance.android.livesdkapi.roomplayer.LiveRequest r0 = r0.i
                        r4 = 0
                        if (r0 == 0) goto L1d
                        java.lang.String r1 = r0.LIZ
                        if (r1 == 0) goto L1d
                        int r0 = r1.length()
                        r9 = 0
                        r6 = 1
                        if (r0 <= 0) goto L1d
                        r10.b = r6
                        org.json.JSONObject r8 = new org.json.JSONObject     // Catch: java.lang.Throwable -> Lbd
                        r8.<init>(r1)     // Catch: java.lang.Throwable -> Lbd
                        java.lang.String r0 = "common"
                        org.json.JSONObject r1 = r8.optJSONObject(r0)     // Catch: java.lang.Throwable -> Lbd
                        java.lang.String r7 = "main"
                        java.lang.String r2 = ""
                        if (r1 == 0) goto L50
                        goto L52
                    L50:
                        r1 = r2
                        goto L60
                    L52:
                        java.lang.String r0 = "common_sdk_params"
                        org.json.JSONObject r0 = r1.optJSONObject(r0)     // Catch: java.lang.Throwable -> Lbd
                        if (r0 == 0) goto L50
                        java.lang.String r1 = r0.optString(r7)     // Catch: java.lang.Throwable -> Lbd
                        if (r1 == 0) goto L50
                    L60:
                        int r0 = r1.length()     // Catch: java.lang.Throwable -> Lbd
                        if (r0 <= 0) goto L6b
                        org.json.JSONObject r4 = new org.json.JSONObject     // Catch: java.lang.Throwable -> Lbd
                        r4.<init>(r1)     // Catch: java.lang.Throwable -> Lbd
                    L6b:
                        org.json.JSONObject r3 = new org.json.JSONObject     // Catch: java.lang.Throwable -> Lbd
                        java.lang.String r0 = "data"
                        org.json.JSONObject r1 = r8.optJSONObject(r0)     // Catch: java.lang.Throwable -> Lbd
                        if (r1 == 0) goto L8c
                        java.lang.String r0 = "origin"
                        org.json.JSONObject r0 = r1.optJSONObject(r0)     // Catch: java.lang.Throwable -> Lbd
                        if (r0 == 0) goto L8c
                        org.json.JSONObject r1 = r0.optJSONObject(r7)     // Catch: java.lang.Throwable -> Lbd
                        if (r1 == 0) goto L8c
                        java.lang.String r0 = "sdk_params"
                        java.lang.String r0 = r1.optString(r0)     // Catch: java.lang.Throwable -> Lbd
                        if (r0 == 0) goto L8c
                        r2 = r0
                    L8c:
                        r3.<init>(r2)     // Catch: java.lang.Throwable -> Lbd
                        java.lang.String r2 = "VR"
                        if (r4 == 0) goto L9a
                        boolean r0 = r4.has(r2)     // Catch: java.lang.Throwable -> Lbd
                        if (r0 != r6) goto L9a
                        r9 = 1
                    L9a:
                        java.lang.String r1 = "FOV"
                        if (r9 == 0) goto La9
                        org.json.JSONObject r0 = r4.optJSONObject(r2)     // Catch: java.lang.Throwable -> Lbd
                        if (r0 == 0) goto Lbb
                        int r0 = com.bytedance.mt.protector.impl.JSONObjectProtectorUtils.getInt(r0, r1)     // Catch: java.lang.Throwable -> Lbd
                        goto Lb3
                    La9:
                        org.json.JSONObject r0 = r3.optJSONObject(r2)     // Catch: java.lang.Throwable -> Lbd
                        if (r0 == 0) goto Lbb
                        int r0 = com.bytedance.mt.protector.impl.JSONObjectProtectorUtils.getInt(r0, r1)     // Catch: java.lang.Throwable -> Lbd
                    Lb3:
                        java.lang.Integer r1 = java.lang.Integer.valueOf(r0)     // Catch: java.lang.Throwable -> Lbd
                        kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> Lbd
                        goto Ld0
                    Lbb:
                        r0 = -1
                        goto Lb3
                    Lbd:
                        r4 = move-exception
                        java.lang.String r3 = "java/lang/Throwable"
                        java.lang.String r2 = "1"
                        java.lang.String r1 = "c.b.a.li.pl.liv645"
                        java.lang.String r0 = "pafovfstr1d"
                        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
                        java.lang.Object r1 = kotlin.ResultKt.createFailure(r4)
                        kotlin.Result.m1866constructorimpl(r1)
                    Ld0:
                        java.lang.Throwable r0 = kotlin.Result.m1869exceptionOrNullimpl(r1)
                        if (r0 == 0) goto Lda
                        java.lang.Integer r1 = java.lang.Integer.valueOf(r5)
                    Lda:
                        java.lang.Number r1 = (java.lang.Number) r1
                        int r0 = r1.intValue()
                        r10.c = r0
                        int r5 = r1.intValue()
                        return r5
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C903670ZQk.getVRFov():int");
                }

                @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerVRController
                public final void gyroEnable(boolean z) {
                    ITTLivePlayer iTTLivePlayer = this.a.getPlayerContext().f2671m;
                    if (iTTLivePlayer != null) {
                        iTTLivePlayer.gyroEnable(z);
                    }
                }

                @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerVRController
                public final void recenter(boolean z) {
                    ITTLivePlayer iTTLivePlayer = this.a.getPlayerContext().f2671m;
                    if (iTTLivePlayer != null) {
                        iTTLivePlayer.recenter(z);
                    }
                }

                @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerVRController
                public final void setVrDirectMode(int i) {
                    ITTLivePlayer iTTLivePlayer = this.a.getPlayerContext().f2671m;
                    if (iTTLivePlayer != null) {
                        iTTLivePlayer.setVrDirectMode(i);
                    }
                }

                @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerVRController
                public final void toggleVr(boolean z) {
                    ITTLivePlayer iTTLivePlayer = this.a.getPlayerContext().f2671m;
                    if (iTTLivePlayer != null) {
                        iTTLivePlayer.toggleVr(z);
                    }
                }

                {
                    Intrinsics.checkNotNullParameter(this, "client");
                    this.a = this;
                    this.c = -1;
                    this.d = true;
                }

                @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerVRController
                public final boolean checkSeiRawForVrMode(String seiRaw) {
                    Intrinsics.checkNotNullParameter(seiRaw, "seiRaw");
                    C0ZOR vrStreamManager = this.a.getVrStreamManager();
                    vrStreamManager.getClass();
                    if (!vrStreamManager.LIZJ(seiRaw)) {
                        return true;
                    }
                    return BaseVrStateManager.LIZ(vrStreamManager.LIZIZ(seiRaw));
                }

                @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerVRController
                public void onTouchEvent(MotionEvent event) {
                    Intrinsics.checkNotNullParameter(event, "event");
                    ITTLivePlayer iTTLivePlayer = this.a.getPlayerContext().f2671m;
                    if (iTTLivePlayer != null) {
                        iTTLivePlayer.onTouchEvent(event);
                    }
                }

                @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerVRController
                public final void setGyroStatusInitial(int i) {
                    boolean z;
                    this.a.getPlayerContext().H = i;
                    ITTLivePlayer iTTLivePlayer = this.a.getPlayerContext().f2671m;
                    if (iTTLivePlayer != null) {
                        if (i == 0) {
                            z = true;
                        } else {
                            z = false;
                        }
                        iTTLivePlayer.gyroEnable(z);
                    }
                }

                @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerVRController
                public final void setVrFovParsed(boolean z) {
                    if (((Boolean) SettingKeyUtils.LJFF.getValue()).booleanValue()) {
                        return;
                    }
                    this.b = z;
                    if (!z) {
                        this.c = -1;
                    }
                }

                @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerVRController
                public final void vrWatchMode(int i) {
                    ILivePlayerVRController.LLLLIIL.getClass();
                    if (i == 1) {
                        this.h = true;
                        C903550ZPy.LJ(0L, false, false, new ALambdaS853S0100000_22(this, 413), 7);
                    }
                }

                @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerVRController
                public final void onHeadPoseUpdate(float f, float f2, float f3, float f4, float f5, float f6, float f7) {
                    float fAsin;
                    float f8 = f * f;
                    float f9 = ((f4 * f) + (f2 * f3)) * 2.0f;
                    float fAtan2 = (float) Math.atan2(((f4 * f3) + (f * f2)) * 2.0d, 1.0d - (((f3 * f3) + f8) * 2.0d));
                    float fAtan22 = (float) Math.atan2(((f4 * f2) + (f * f3)) * 2.0d, 1.0d - ((f8 + (f2 * f2)) * 2.0d));
                    if (Math.abs(f9) >= 1.0f) {
                        fAsin = Math.copySign(1.57075f, f9);
                    } else {
                        fAsin = (float) Math.asin(f9);
                    }
                    List<Float> listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Float[]{Float.valueOf((float) Math.toDegrees(fAtan2)), Float.valueOf((float) Math.toDegrees(fAtan22)), Float.valueOf((float) Math.toDegrees(fAsin))});
                    if (listListOf.size() < 3) {
                        return;
                    }
                    this.a.getEventHub().getVrViewAngleChange().postValue(listListOf);
                    float fFloatValue = listListOf.get(0).floatValue();
                    float fFloatValue2 = listListOf.get(1).floatValue();
                    float fFloatValue3 = listListOf.get(2).floatValue();
                    if (!this.h) {
                        if (this.d) {
                            this.e = fFloatValue;
                            this.f = fFloatValue2;
                            this.g = fFloatValue3;
                            this.d = false;
                            return;
                        }
                        if (Math.abs(fFloatValue - this.e) <= 2.0d && Math.abs(fFloatValue2 - this.f) <= 2.0d && Math.abs(fFloatValue3 - this.g) <= 2.0d) {
                            return;
                        }
                        this.h = true;
                        C903550ZPy.LJ(0L, false, false, new ALambdaS853S0100000_22(this, 412), 7);
                    }
                }
            };
        } else {
            iLivePlayerVRController = null;
        }
        this.vrController = iLivePlayerVRController;
        this.extraSurfaceController = new ExtraRenderController(c905480ZXj, this);
        this.gameExtraPlayerController = new GameExtraPlayerController(c905480ZXj, this);
        this.multiRenderController = new MultiRenderController(c905480ZXj, this);
        this.revenueExtraRenderContext = new RevenueExtraRenderController(c905480ZXj, this);
        if (((PlayerFeatureConfig) livePlayerService.getConfig(PlayerFeatureConfig.class)).getEnableInnerTimer()) {
            playerTimer = new PlayerTimer(this);
        } else {
            playerTimer = null;
        }
        this.playerTimer = playerTimer;
        this.shouldDestroy = true;
        this.lastCdnUrl = "";
        this.businessManager = new C0ZY4(this);
        this.audioFocusController = new C906510ZaY(this);
        this.identifier = config.LIZIZ;
        this.stopAndReleaseInterceptors = new CopyOnWriteArrayList<>();
        if (((PlayerFeatureConfig) livePlayerService.getConfig(PlayerFeatureConfig.class)).getEnableFeatureManager()) {
            c905530ZXo = new C905530ZXo(this);
        } else {
            c905530ZXo = null;
        }
        this.featureManager = c905530ZXo;
        this.sharedDataManager = new InterfaceC902130ZKm() { // from class: X.0IQC
            public final ConcurrentHashMap<String, Object> LIZ = new ConcurrentHashMap<>();

            @Override // X.InterfaceC902130ZKm
            public final Object LIZIZ(String key) {
                Intrinsics.checkNotNullParameter(key, "key");
                return this.LIZ.get(key);
            }

            @Override // X.InterfaceC902130ZKm
            public final void LIZJ(String key) {
                Intrinsics.checkNotNullParameter(key, "key");
                this.LIZ.remove(key);
            }

            @Override // X.InterfaceC902130ZKm
            public final void LIZ(String key, Object value) {
                Intrinsics.checkNotNullParameter(key, "key");
                Intrinsics.checkNotNullParameter(value, "value");
                this.LIZ.put(key, value);
            }
        };
        this.enableShare = config.LIZLLL;
        this.streamControlManager = new StreamControlManager(this);
        this.mVrStreamManager$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 404));
        this.mVrEffectManager$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 403));
        if (((C906880Zb9) livePlayerService.getConfig(C906880Zb9.class)).LJFF()) {
            newPlayerTrafficMonitor = new NewPlayerTrafficMonitor(new WeakReference(this));
        } else {
            newPlayerTrafficMonitor = null;
        }
        this.mNewPlayerTrafficMonitor = newPlayerTrafficMonitor;
        ILivePlayerHostService iLivePlayerHostServiceHostService2 = livePlayerService.hostService();
        if (iLivePlayerHostServiceHostService2 != null) {
            bool = (Boolean) iLivePlayerHostServiceHostService2.getSettingsValueForKey("live_player_sei_json_optimize", Boolean.FALSE);
        } else {
            bool = null;
        }
        this.seiJsonOptimizeEnable = bool;
        ILivePlayerHostService iLivePlayerHostServiceHostService3 = livePlayerService.hostService();
        if (iLivePlayerHostServiceHostService3 != null) {
            bool2 = (Boolean) iLivePlayerHostServiceHostService3.getSettingsValueForKey("live_player_sei_cache_optimize", Boolean.FALSE);
        } else {
            bool2 = null;
        }
        this.seiCacheOptimizeEnable = bool2;
        ILivePlayerHostService iLivePlayerHostServiceHostService4 = livePlayerService.hostService();
        if (iLivePlayerHostServiceHostService4 != null) {
            bool3 = (Boolean) iLivePlayerHostServiceHostService4.getSettingsValueForKey("live_player_sei_redundant_check_optimize", Boolean.FALSE);
        } else {
            bool3 = null;
        }
        this.seiRedundantOptimizeEnable = bool3;
        if (((C907160Zbb) livePlayerService.getConfig(C907160Zbb.class)).LIZLLL()) {
            backGroundStreamCheckMonitor = new BackGroundStreamCheckMonitor(new WeakReference(this));
        } else {
            backGroundStreamCheckMonitor = null;
        }
        this.mBackGroundStreamCheckMonitor = backGroundStreamCheckMonitor;
        this.extraSurfaces = new LinkedHashMap();
        if (((PlayerFeatureConfig) livePlayerService.getConfig(PlayerFeatureConfig.class)).getEnableABRControl()) {
            c0zyv = new C0ZYV(this);
        } else {
            c0zyv = null;
        }
        this.abrControl = c0zyv;
        if (((C905620ZXx) livePlayerService.getConfig(C905620ZXx.class)).LIZIZ()) {
            surfaceControlRenderManager = new SurfaceControlRenderManager(new WeakReference(this));
        } else {
            surfaceControlRenderManager = null;
        }
        this.surfaceControlRenderManager = surfaceControlRenderManager;
        if (((C0ZYT) livePlayerService.getConfig(C0ZYT.class)).LIZIZ()) {
            activityLeakChecker = new ActivityLeakChecker(new WeakReference(this));
        } else {
            activityLeakChecker = null;
        }
        this.activityLeakChecker = activityLeakChecker;
        this.onMixedAudioListener = new CopyOnWriteArrayList<>();
        if (((C0ZYL) livePlayerService.getConfig(C0ZYL.class)).LIZ()) {
            c905540ZXp = new C905540ZXp(new WeakReference(this));
        } else {
            c905540ZXp = null;
        }
        this.abnormalMuteChecker = c905540ZXp;
        if (c905610ZXw != null) {
            c905610ZXw.LIZLLL("init");
        }
        livePlayerStateMachine.LIZIZ = null;
        if (livePlayerSpmLogger != null) {
            livePlayerSpmLogger.logLifeCycle("create player client", null, true);
            livePlayerSpmLogger.logCallStack("player create");
        }
        if (c905720ZYh != null) {
            C905730ZYi c905730ZYi = c905720ZYh.LJ;
            if (c905730ZYi != null) {
                if (((PlayerMonitorConfig) livePlayerService.getConfig(PlayerMonitorConfig.class)).getMonitorListenersOpt()) {
                    c905730ZYi.a.getEventController().addEventListener(c905730ZYi, false);
                } else {
                    IRoomEventHub eventHub3 = c905730ZYi.a.getEventHub();
                    eventHub3.getStartPullStream().observeForever(c905730ZYi.f);
                    eventHub3.getStopped().observeForever(c905730ZYi.g);
                    eventHub3.getReleased().observeForever(c905730ZYi.h);
                }
            }
            LivePlayerExceptionLogger livePlayerExceptionLogger = c905720ZYh.LIZLLL;
            if (livePlayerExceptionLogger != null) {
                livePlayerExceptionLogger.LIZJ();
            }
            LivePlayerAppLogger livePlayerAppLogger = c905720ZYh.LIZ;
            if (livePlayerAppLogger != null) {
                if (((PlayerMonitorConfig) livePlayerService.getConfig(PlayerMonitorConfig.class)).getMonitorListenersOpt()) {
                    livePlayerAppLogger.a.getEventController().addEventListener(livePlayerAppLogger, false);
                } else {
                    IRoomEventHub eventHub4 = livePlayerAppLogger.a.getEventHub();
                    eventHub4.getStartPullStream().observeForever(livePlayerAppLogger.h);
                    eventHub4.getStopped().observeForever(livePlayerAppLogger.f);
                    eventHub4.getReleased().observeForever(livePlayerAppLogger.g);
                }
            }
            c905720ZYh.LJFF.init();
        }
        if (newPlayerTrafficMonitor != null) {
            newPlayerTrafficMonitor.LJII();
        }
        if (backGroundStreamCheckMonitor != null) {
            backGroundStreamCheckMonitor.LIZ();
        }
        if (c905530ZXo != null && (livePlayerClient = c905530ZXo.LIZIZ.get()) != null && (eventHub = livePlayerClient.getEventHub()) != null) {
            eventHub.getStopped().observeForever(c905530ZXo.LIZJ);
            eventHub.getReleased().observeForever(c905530ZXo.LIZLLL);
        }
        ILivePlayerHostService iLivePlayerHostServiceHostService5 = livePlayerService.hostService();
        if (iLivePlayerHostServiceHostService5 != null && (business = iLivePlayerHostServiceHostService5.getBusiness()) != null) {
            for (Map.Entry entry : business.entrySet()) {
                C0ZY4 c0zy4 = this.businessManager;
                Object type = entry.getKey();
                C07W2 business2 = (C07W2) entry.getValue();
                c0zy4.getClass();
                Intrinsics.checkNotNullParameter(type, "type");
                Intrinsics.checkNotNullParameter(business2, "business");
                c0zy4.LIZIZ.put(type, business2);
                business2.LIZ(c0zy4.LIZ);
            }
        } else {
            new ALambdaS853S0100000_22(this, 401);
        }
        Iterator<ILivePlayerEventObserver> it = LivePlayerService.INSTANCE.getEventObserver().iterator();
        while (it.hasNext()) {
            it.next().LIZJ(this);
        }
        PlayerTimer playerTimer2 = this.playerTimer;
        if (playerTimer2 != null) {
            playerTimer2.a.addEventListener(playerTimer2, false);
        }
        C905610ZXw c905610ZXw2 = this.costTracer;
        if (c905610ZXw2 != null) {
            c905610ZXw2.LIZIZ("init");
        }
        LivePlayerService livePlayerService2 = LivePlayerService.INSTANCE;
        if (((PlayerPrePrepareConfig) livePlayerService2.getConfig(PlayerPrePrepareConfig.class)).getPreCreateLivePlayer()) {
            C905480ZXj c905480ZXj3 = this.playerContext;
            LivePlayerBuilder livePlayerBuilder2 = c905480ZXj3.b;
            c905480ZXj3.LIZLLL(livePlayerBuilder2 != null ? new TTLivePlayer(livePlayerBuilder2, livePlayerBuilder2.LJIIIZ, livePlayerBuilder2.LIZIZ) : null);
        }
        C0ZZ2.LIZ(hashCode(), "client-init");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LivePlayerClient init ");
        sb.append(this.spmLogger);
        sb.append(", ");
        sb.append(this.livePlayerOuterLogger);
        sb.append(", ");
        sb.append(((PlayerMonitorConfig) livePlayerService2.getConfig(PlayerMonitorConfig.class)).getEnableOuterLogger());
        sb.append(", ");
        sb.append(((PlayerMonitorConfig) livePlayerService2.getConfig(PlayerMonitorConfig.class)).getEnableSpmLoggerLogger());
        C0ZZ2.LJI(StringBuilderCache.release(sb));
        this.fadeAudioController = new C907750ZcY(this);
        final C905540ZXp c905540ZXp2 = this.abnormalMuteChecker;
        if (c905540ZXp2 != null) {
            c905540ZXp2.LIZIZ = ((C0ZYL) livePlayerService2.getConfig(C0ZYL.class)).LIZJ();
            final LivePlayerClient livePlayerClient2 = c905540ZXp2.LIZ.get();
            if (livePlayerClient2 != null) {
                livePlayerClient2.addEventListener(new C0ZY7() { // from class: X.0ZXu
                    @Override // X.C0ZY7, X.InterfaceC905580ZXt
                    public final void LJFF() {
                        c905540ZXp2.LIZIZ();
                    }

                    @Override // X.C0ZY7, X.InterfaceC905580ZXt
                    public final void onRelease() {
                        c905540ZXp2.LIZIZ();
                        C905540ZXp c905540ZXp3 = c905540ZXp2;
                        c905540ZXp3.LIZJ = 0;
                        c905540ZXp3.LIZLLL = 0;
                    }

                    @Override // X.C0ZY7, X.InterfaceC905580ZXt
                    public final void onStop() {
                        c905540ZXp2.LIZIZ();
                        C905540ZXp c905540ZXp3 = c905540ZXp2;
                        c905540ZXp3.LIZJ = 0;
                        c905540ZXp3.LIZLLL = 0;
                    }

                    @Override // X.C0ZY7, X.InterfaceC905580ZXt
                    public final void LJ() {
                        if (!c905540ZXp2.LJ.isEmpty()) {
                            c905540ZXp2.LIZJ();
                        }
                    }

                    @Override // X.C0ZY7, X.InterfaceC905580ZXt
                    public final String onMuteIssueWarning() {
                        final C905540ZXp c905540ZXp3 = c905540ZXp2;
                        final LivePlayerClient livePlayerClient3 = c905540ZXp3.LIZ.get();
                        if (livePlayerClient3 != null) {
                            C903550ZPy.LJ(0L, false, false, new Function0<Unit>() { // from class: com.bytedance.android.livesdk.player.monitor.AbnormalMuteChecker$onMuteIssueWarning$1$1
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                public /* bridge */ /* synthetic */ Unit invoke() {
                                    String strLIZ;
                                    boolean z;
                                    C905530ZXo featureManager;
                                    Integer num;
                                    C903530ZPw c903530ZPwContext;
                                    C0ZP4 c0zp4;
                                    LivePlayerClient livePlayerClient4 = c905540ZXp3.LIZ.get();
                                    if (livePlayerClient4 == null || (c903530ZPwContext = livePlayerClient4.context()) == null || (c0zp4 = c903530ZPwContext.LIZJ) == null || (strLIZ = c0zp4.LIZ()) == null) {
                                        strLIZ = "";
                                    }
                                    Map<String, Integer> mapLIZIZ = ((C0ZYL) LivePlayerService.INSTANCE.getConfig(C0ZYL.class)).LIZIZ();
                                    if (mapLIZIZ != null && (num = mapLIZIZ.get(strLIZ)) != null && num.intValue() == 1) {
                                        z = true;
                                    } else {
                                        z = false;
                                    }
                                    C905540ZXp c905540ZXp4 = c905540ZXp3;
                                    Map<Function0<Pair<Integer, String>>, Boolean> map = c905540ZXp4.LJ;
                                    LivePlayerClient livePlayerClient5 = livePlayerClient3;
                                    Iterator it2 = ((LinkedHashMap) map).entrySet().iterator();
                                    while (it2.hasNext()) {
                                        Pair pair = (Pair) ((Function0) ((Map.Entry) it2.next()).getKey()).invoke();
                                        if (((Number) pair.getFirst()).intValue() == 1) {
                                            if (z) {
                                                livePlayerClient5.unmute("AbnormalMuteChecker.onMuteIssueWarning");
                                                c905540ZXp4.LIZ(1);
                                                C905530ZXo featureManager2 = livePlayerClient5.getFeatureManager();
                                                if (featureManager2 != null) {
                                                    IPlayerFeature.Companion companion = IPlayerFeature.LIZ;
                                                    int i = c905540ZXp4.LIZJ;
                                                    c905540ZXp4.LIZJ = i + 1;
                                                    IPlayerFeature<Integer> feature = companion.featureIntValue("abnormal_mute_recover", 0, i);
                                                    Intrinsics.checkNotNullParameter(feature, "feature");
                                                    featureManager2.LIZ.add(feature);
                                                }
                                            } else if (c905540ZXp4.LIZLLL == 0) {
                                                c905540ZXp4.LIZ(0);
                                                c905540ZXp4.LIZLLL = 1;
                                            }
                                        } else if (((Number) pair.getFirst()).intValue() == 0 && (featureManager = livePlayerClient5.getFeatureManager()) != null) {
                                            IPlayerFeature.Companion companion2 = IPlayerFeature.LIZ;
                                            Object value = pair.getSecond();
                                            companion2.getClass();
                                            Intrinsics.checkNotNullParameter(value, "value");
                                            featureManager.LIZ.add(new C0ZYH("no_abnormal_mute_msg", 0, value));
                                        }
                                    }
                                    return Unit.INSTANCE;
                                }
                            }, 7);
                            return null;
                        }
                        return null;
                    }

                    @Override // X.C0ZY7, X.InterfaceC905580ZXt
                    public final void onFirstFrame() {
                        if (livePlayerClient2.getHasFirstFrame() && livePlayerClient2.isMute() && (!c905540ZXp2.LJ.isEmpty())) {
                            c905540ZXp2.LIZJ();
                        }
                    }
                }, false);
            }
        }
        this.videoSize = TuplesKt.to(0, 0);
        this.srControl$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 410));
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient
    public void cropSurfaceOrSurfaceHolder(float f, float f2, float f3, float f4, int i) {
        ITTLivePlayer iTTLivePlayer = this.playerContext.f2671m;
        if (iTTLivePlayer != null) {
            iTTLivePlayer.cropSurfaceOrSurfaceHolder(f, f2, f3, f4, i);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void log$default(LivePlayerClient livePlayerClient, String str, HashMap map, boolean z, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                map = null;
            }
            if ((i & 4) != 0) {
                z = true;
            }
            livePlayerClient.log(str, map, z);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: log");
    }

    @Override // com.bytedance.android.live.player.api.ILivePlayerControl
    public void unmuteWithFade(boolean z, float f, float f2, int i, String str, boolean z2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unmuteWithFade(");
        sb.append(z);
        sb.append(", ");
        sb.append(f);
        sb.append(", ");
        sb.append(f2);
        sb.append(", ");
        sb.append(i);
        sb.append(", ");
        sb.append(z2);
        sb.append(')');
        ALog.i("FadeAudio", StringBuilderCache.release(sb));
        if (z && isMute()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("unmute() hasFirstFrame = ");
            sb2.append(getHasFirstFrame());
            ALog.i("FadeAudio", StringBuilderCache.release(sb2));
            C907750ZcY c907750ZcY = this.fadeAudioController;
            if (c907750ZcY != null) {
                c907750ZcY.LIZ(z2, f, f2, i, str, getHasFirstFrame());
            }
        }
        unmute("unmuteWithFade");
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient, com.bytedance.android.livesdkapi.roomplayer.ILivePlayerVRController
    public void onHeadPoseUpdate(float f, float f2, float f3, float f4, float f5, float f6, float f7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onHeadPoseUpdate: quatX: ");
        sb.append(f);
        sb.append(", quatY: ");
        sb.append(f2);
        sb.append(", quatZ: ");
        sb.append(f3);
        sb.append(", quatW: ");
        sb.append(f4);
        sb.append(", posX: ");
        sb.append(f5);
        sb.append(", posY: ");
        sb.append(f6);
        sb.append(", posZ: ");
        sb.append(f7);
        log$default(this, StringBuilderCache.release(sb), null, false, 6, null);
        ILivePlayerVRController iLivePlayerVRController = this.vrController;
        if (iLivePlayerVRController != null) {
            iLivePlayerVRController.onHeadPoseUpdate(f, f2, f3, f4, f5, f6, f7);
        }
    }
}
