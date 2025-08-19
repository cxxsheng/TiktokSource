package com.tt.miniapp.component.nativeview.liveplayer.core.controller;

import android.graphics.SurfaceTexture;
import android.text.TextUtils;
import android.view.Surface;
import android.view.TextureView;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.service.protocol.media.MediaService;
import com.bytedance.bdp.appbase.service.protocol.media.entity.BDPAudioFocusRequest;
import com.bytedance.bdp.serviceapi.hostimpl.liveplayer.ITTLivePlayer;
import com.bytedance.bdp.serviceapi.hostimpl.liveplayer.listener.ITTLivePlayerListener;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.cast.ByteCastSourceManager;
import com.tt.miniapp.cast.CastInfo;
import com.tt.miniapp.cast.IOnCastError;
import com.tt.miniapp.cast.SimpleOnConnStatusChanged;
import com.tt.miniapp.component.nativeview.liveplayer.bean.LivePlayerModel;
import com.tt.miniapp.component.nativeview.liveplayer.context.ILivePlayerController;
import com.tt.miniapp.component.nativeview.liveplayer.core.base.BaseLivePlayerPluginHost;
import com.tt.miniapp.component.nativeview.liveplayer.core.event.LivePlayerFEAction;
import com.tt.miniapp.component.nativeview.liveplayer.core.event.LivePlayerFEEvents;
import com.tt.miniapp.component.nativeview.liveplayer.core.event.mp.LivePlayerMpEvent;
import com.tt.miniapp.component.nativeview.liveplayer.core.event.mp.LivePlayerMpLogger;
import com.tt.miniapp.component.nativeview.liveplayer.core.widget.LivePlayerTextureView;
import com.tt.miniapp.manager.NetStateManager;
import com.tt.miniapp.service.audiocross.BdpAudioCrossConfig;
import com.tt.miniapphost.monitor.AppBrandMonitor;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public abstract class BaseLivePlayerController extends BaseLivePlayerPluginHost implements ILivePlayerController, TextureView.SurfaceTextureListener, BDPAudioFocusRequest.OnAudioFocusChangedListener, ITTLivePlayerListener, NetStateManager.NetStateChangeListener {
    public BDPAudioFocusRequest mAudioFocusRequest;
    public final Object mAudioLock;
    public ILivePlayerCallback mCallbackForOut;
    public SimpleOnConnStatusChanged mCastConnStatusChanged;
    public IOnCastError mCastError;
    public ITTLivePlayer.DisplayMode mDisplayMode;
    public boolean mFullScreen;
    public final Lazy mLivePlayerEngine$delegate;
    public LivePlayerTextureView mLivePlayerTextureView;
    public MediaService mMediaServer;
    public final MiniAppContext mMiniAppContext;
    public LivePlayerModel mModel;
    public final LivePlayerMpLogger mMpLogger;
    public NetStateManager.NetworkType mNetworkStatus;
    public boolean mPlaying;
    public String mPlayingUrl;
    public boolean mResumePlayOnFocusGain;
    public boolean mResumeWhenNetworkAvailable;
    public SurfaceTexture mSurface;

    /* loaded from: classes30.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[BDPAudioFocusRequest.FocusType.values().length];
            try {
                iArr[BDPAudioFocusRequest.FocusType.GAIN.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.com3.na.liv16.co.con2.BaseLivePlayerController$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[BDPAudioFocusRequest.FocusType.GAIN_TRANSIENT.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.tt.m.com3.na.liv16.co.con2.BaseLivePlayerController$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[BDPAudioFocusRequest.FocusType.LOSS.ordinal()] = 3;
            } catch (NoSuchFieldError e3) {
                CatcherTrace.reportThrowable(e3, "c.tt.m.com3.na.liv16.co.con2.BaseLivePlayerController$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[BDPAudioFocusRequest.FocusType.LOSS_TRANSIENT.ordinal()] = 4;
            } catch (NoSuchFieldError e4) {
                CatcherTrace.reportThrowable(e4, "c.tt.m.com3.na.liv16.co.con2.BaseLivePlayerController$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[BDPAudioFocusRequest.FocusType.FOCUS_LOSS_TRANSIENT_CAN_DUCK.ordinal()] = 5;
            } catch (NoSuchFieldError e5) {
                CatcherTrace.reportThrowable(e5, "c.tt.m.com3.na.liv16.co.con2.BaseLivePlayerController$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[ITTLivePlayer.PlayerState.values().length];
            try {
                iArr2[ITTLivePlayer.PlayerState.PLAYING.ordinal()] = 1;
            } catch (NoSuchFieldError e6) {
                CatcherTrace.reportThrowable(e6, "c.tt.m.com3.na.liv16.co.con2.BaseLivePlayerController$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr2[ITTLivePlayer.PlayerState.STALLING.ordinal()] = 2;
            } catch (NoSuchFieldError e7) {
                CatcherTrace.reportThrowable(e7, "c.tt.m.com3.na.liv16.co.con2.BaseLivePlayerController$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr2[ITTLivePlayer.PlayerState.FETCHING.ordinal()] = 3;
            } catch (NoSuchFieldError e8) {
                CatcherTrace.reportThrowable(e8, "c.tt.m.com3.na.liv16.co.con2.BaseLivePlayerController$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr2[ITTLivePlayer.PlayerState.STOPPED.ordinal()] = 4;
            } catch (NoSuchFieldError e9) {
                CatcherTrace.reportThrowable(e9, "c.tt.m.com3.na.liv16.co.con2.BaseLivePlayerController$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.liveplayer.listener.ITTLivePlayerListener
    public void onFirstFrame(boolean z) {
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.liveplayer.listener.ITTLivePlayerListener
    public void onLivePlayerPrepared() {
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.liveplayer.listener.ITTLivePlayerListener
    public void onResolutionDegrade(String str) {
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.liveplayer.listener.ITTLivePlayerListener
    public void onSeiUpdate(String str) {
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.liveplayer.listener.ITTLivePlayerListener
    public void onStallEnd() {
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.liveplayer.listener.ITTLivePlayerListener
    public void onStallStart() {
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureUpdated(SurfaceTexture surface) {
        Intrinsics.checkNotNullParameter(surface, "surface");
    }

    public final boolean getMFullScreen() {
        return this.mFullScreen;
    }

    public final MediaService getMMediaServer() {
        return this.mMediaServer;
    }

    public final MiniAppContext getMMiniAppContext() {
        return this.mMiniAppContext;
    }

    public final LivePlayerMpLogger getMMpLogger() {
        return this.mMpLogger;
    }

    public final LivePlayerMpLogger getMpLogger() {
        return this.mMpLogger;
    }

    @Override // com.tt.miniapp.component.nativeview.liveplayer.context.ILivePlayerController
    public String getPlayUrl() {
        return this.mPlayingUrl;
    }

    @Override // com.tt.miniapp.component.nativeview.liveplayer.context.ILivePlayerController
    public boolean isFullScreen() {
        return this.mFullScreen;
    }

    @Override // com.tt.miniapp.component.nativeview.liveplayer.context.ILivePlayerController
    public boolean isPlaying() {
        return this.mPlaying;
    }

    private final ITTLivePlayer getMLivePlayerEngine() {
        return (ITTLivePlayer) this.mLivePlayerEngine$delegate.getValue();
    }

    public final Integer getComponentID() {
        LivePlayerModel livePlayerModel = this.mModel;
        if (livePlayerModel != null) {
            return Integer.valueOf(livePlayerModel.mComponentId);
        }
        return null;
    }

    public final boolean isAdComponent() {
        LivePlayerModel livePlayerModel = this.mModel;
        if (livePlayerModel != null) {
            return livePlayerModel.isAdComponent;
        }
        return false;
    }

    public final boolean needTrackAudioFocus() {
        if (isAdComponent() && BdpAudioCrossConfig.INSTANCE.enableMpIdAdOpt(this.mMiniAppContext.getAppInfo().getAppId())) {
            return false;
        }
        return true;
    }

    public void release() {
        MediaService mediaService;
        SurfaceTexture surfaceTexture = this.mSurface;
        if (surfaceTexture != null) {
            surfaceTexture.release();
        }
        getMLivePlayerEngine().release();
        if (needTrackAudioFocus() && (mediaService = this.mMediaServer) != null) {
            mediaService.abandonAudioFocus(this.mAudioFocusRequest);
        }
        this.mFullScreen = false;
        this.mPlaying = false;
        this.mModel = null;
        this.mMediaServer = null;
        this.mAudioFocusRequest = null;
        this.mDisplayMode = null;
        this.mResumePlayOnFocusGain = false;
        this.mNetworkStatus = null;
        this.mResumeWhenNetworkAvailable = false;
        this.mCastConnStatusChanged = null;
        this.mCastError = null;
        this.mCallbackForOut = null;
        NetStateManager.getInst().unregisterNetStateChangeReceiver(this);
    }

    public void exitFullScreen(LivePlayerFEAction livePlayerFEAction) {
        this.mFullScreen = false;
    }

    public final void setLivePlayerCallback(ILivePlayerCallback iLivePlayerCallback) {
        this.mCallbackForOut = iLivePlayerCallback;
    }

    public final void setMFullScreen(boolean z) {
        this.mFullScreen = z;
    }

    public final void setMMediaServer(MediaService mediaService) {
        this.mMediaServer = mediaService;
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.liveplayer.listener.ITTLivePlayerListener
    public void onMonitorLog(JSONObject jSONObject) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onMonitorLog data:");
        sb.append(jSONObject);
        BdpLogger.i("BaseLivePlayerController", StringBuilderCache.release(sb));
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public boolean onSurfaceTextureDestroyed(SurfaceTexture surface) {
        Intrinsics.checkNotNullParameter(surface, "surface");
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d("BaseLivePlayerController", "onSurfaceTextureDestroyed");
        }
        LivePlayerTextureView livePlayerTextureView = this.mLivePlayerTextureView;
        if (livePlayerTextureView != null) {
            livePlayerTextureView.setKeepScreenOn(false);
        }
        return true;
    }

    @Override // com.tt.miniapp.component.nativeview.liveplayer.context.ILivePlayerController
    public void setLivePlayerView(LivePlayerTextureView livePlayer) {
        Intrinsics.checkNotNullParameter(livePlayer, "livePlayer");
        this.mLivePlayerTextureView = livePlayer;
        livePlayer.setSurfaceTextureListener(this);
        setDisplayMode(new ITTLivePlayer.DisplayMode(ITTLivePlayer.ObjectFit.CONTAIN, ITTLivePlayer.Orientation.VERTICAL));
    }

    @Override // com.tt.miniapp.manager.NetStateManager.NetStateChangeListener
    public void onNetStateChange(NetStateManager.NetworkType newNetworkType) {
        boolean zIsPlaying;
        Intrinsics.checkNotNullParameter(newNetworkType, "newNetworkType");
        if (newNetworkType.isAvailable() && this.mResumeWhenNetworkAvailable) {
            play(LivePlayerFEAction.PLAY_BY_NET_WORK_ENABLE);
            zIsPlaying = false;
        } else {
            zIsPlaying = getMLivePlayerEngine().isPlaying();
        }
        this.mResumeWhenNetworkAvailable = zIsPlaying;
    }

    public void pause(LivePlayerFEAction livePlayerFEAction) {
        int i;
        MediaService mediaService;
        LivePlayerModel livePlayerModel = this.mModel;
        if (livePlayerModel != null) {
            i = livePlayerModel.mComponentId;
        } else {
            i = -1;
        }
        if (ByteCastSourceManager.isCastReady(i)) {
            ByteCastSourceManager.pause();
            return;
        }
        if (needTrackAudioFocus() && (mediaService = this.mMediaServer) != null) {
            mediaService.abandonAudioFocus(this.mAudioFocusRequest);
        }
        getMLivePlayerEngine().pause();
    }

    @Override // com.tt.miniapp.component.nativeview.liveplayer.context.ILivePlayerController
    public void setDisplayMode(ITTLivePlayer.DisplayMode displayMode) {
        Intrinsics.checkNotNullParameter(displayMode, "displayMode");
        ITTLivePlayer.DisplayMode displayMode2 = this.mDisplayMode;
        if (displayMode2 == null) {
            this.mDisplayMode = displayMode;
        } else {
            ITTLivePlayer.Orientation displayOrientation = null;
            if (displayMode2.getObjectFit() == displayMode.getObjectFit()) {
                ITTLivePlayer.DisplayMode displayMode3 = this.mDisplayMode;
                if (displayMode3 != null) {
                    displayOrientation = displayMode3.getDisplayOrientation();
                }
                if (displayOrientation == displayMode.getDisplayOrientation()) {
                    return;
                }
            }
        }
        LivePlayerTextureView livePlayerTextureView = this.mLivePlayerTextureView;
        if (livePlayerTextureView != null) {
            livePlayerTextureView.updateDisplayMode(displayMode);
        }
        this.mDisplayMode = displayMode;
    }

    public void stop(LivePlayerFEAction livePlayerFEAction) {
        int i;
        MediaService mediaService;
        LivePlayerModel livePlayerModel = this.mModel;
        if (livePlayerModel != null) {
            i = livePlayerModel.mComponentId;
        } else {
            i = -1;
        }
        if (ByteCastSourceManager.isCastReady(i)) {
            ByteCastSourceManager.pause();
            return;
        }
        if (needTrackAudioFocus() && (mediaService = this.mMediaServer) != null) {
            mediaService.abandonAudioFocus(this.mAudioFocusRequest);
        }
        getMLivePlayerEngine().stop();
    }

    public BaseLivePlayerController(MiniAppContext mMiniAppContext) {
        Intrinsics.checkNotNullParameter(mMiniAppContext, "mMiniAppContext");
        this.mMiniAppContext = mMiniAppContext;
        this.mPlayingUrl = "";
        this.mMpLogger = new LivePlayerMpLogger(this.mMiniAppContext);
        this.mLivePlayerEngine$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 411));
        this.mAudioLock = new Object();
        this.mCastError = new IOnCastError() { // from class: com.tt.miniapp.component.nativeview.liveplayer.core.controller.BaseLivePlayerController$mCastError$1
            @Override // com.tt.miniapp.cast.IOnCastError
            public void onError(int i, int i2, String msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                this.this$0.dispatchFEEvent(new LivePlayerFEEvents.OnLivePlayerError(Integer.valueOf(i), i2, "F", msg));
                LivePlayerMpEvent.MpParamsBuilder mpParamsBuilder = new LivePlayerMpEvent.MpParamsBuilder();
                mpParamsBuilder.errCode(i);
                mpParamsBuilder.errMsg(msg);
                mpParamsBuilder.errorType("F");
                mpParamsBuilder.errorCode(i2);
                this.this$0.getMMpLogger().onCastError(new LivePlayerMpEvent("mp_live_player_casting_error", mpParamsBuilder.build()));
            }
        };
        this.mCastConnStatusChanged = new SimpleOnConnStatusChanged() { // from class: com.tt.miniapp.component.nativeview.liveplayer.core.controller.BaseLivePlayerController$mCastConnStatusChanged$1
            @Override // com.tt.miniapp.cast.SimpleOnConnStatusChanged, com.tt.miniapp.cast.IOnCastConnectionStatusChanged
            public void onOtherCastConnectBuilt(CastInfo newCastInfo) {
                Intrinsics.checkNotNullParameter(newCastInfo, "newCastInfo");
            }

            @Override // com.tt.miniapp.cast.SimpleOnConnStatusChanged, com.tt.miniapp.cast.IOnCastConnectionStatusChanged
            public void onCompletion() {
                this.this$0.onPlayStateChanged(ITTLivePlayer.PlayerState.COMPLETED);
            }

            @Override // com.tt.miniapp.cast.SimpleOnConnStatusChanged, com.tt.miniapp.cast.IOnCastConnectionStatusChanged
            public void onLoading() {
                this.this$0.onPlayStateChanged(ITTLivePlayer.PlayerState.FETCHING);
            }

            @Override // com.tt.miniapp.cast.SimpleOnConnStatusChanged, com.tt.miniapp.cast.IOnCastConnectionStatusChanged
            public void onStart() {
                this.this$0.onPlayStateChanged(ITTLivePlayer.PlayerState.PLAYING);
            }

            @Override // com.tt.miniapp.cast.SimpleOnConnStatusChanged, com.tt.miniapp.cast.IOnCastConnectionStatusChanged
            public void onCastInfoUpdate(CastInfo castInfo) {
                String strVideoUrl;
                LivePlayerModel livePlayerModel;
                if (castInfo != null) {
                    strVideoUrl = castInfo.videoUrl();
                } else {
                    strVideoUrl = null;
                }
                if (!Intrinsics.areEqual(this.this$0.mPlayingUrl, strVideoUrl) && (livePlayerModel = this.this$0.mModel) != null) {
                    BaseLivePlayerController baseLivePlayerController = this.this$0;
                    livePlayerModel.autoplay = true;
                    livePlayerModel.src = strVideoUrl;
                    baseLivePlayerController.updateLivePlayerAndShowState(livePlayerModel);
                }
            }

            @Override // com.tt.miniapp.cast.SimpleOnConnStatusChanged, com.tt.miniapp.cast.IOnCastConnectionStatusChanged
            public void onCastProgressChanged(long j, long j2) {
                this.this$0.dispatchFEEvent(new LivePlayerFEEvents.OnLivePayerStateChanged(2005));
            }
        };
        getMLivePlayerEngine().setListener(this);
        this.mMediaServer = (MediaService) mMiniAppContext.getService(MediaService.class);
        NetStateManager.getInst().registerNetStateChangeReceiver(this);
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.media.entity.BDPAudioFocusRequest.OnAudioFocusChangedListener
    public void onAudioFocusChanged(String state) {
        int i;
        Intrinsics.checkNotNullParameter(state, "state");
        BDPAudioFocusRequest.FocusType focusTypeConvertToFocusTypeByValue = BDPAudioFocusRequest.Companion.convertToFocusTypeByValue(state);
        if (focusTypeConvertToFocusTypeByValue == null) {
            i = -1;
        } else {
            i = WhenMappings.$EnumSwitchMapping$0[focusTypeConvertToFocusTypeByValue.ordinal()];
        }
        if (i != 1 && i != 2) {
            if (i != 3) {
                if (i != 4 && i != 5) {
                    BdpLogger.i("BaseLivePlayerController", "onAudioFocusChanged  unexpected state", state);
                    return;
                }
                synchronized (this.mAudioLock) {
                    this.mResumePlayOnFocusGain = getMLivePlayerEngine().isPlaying();
                }
                getMLivePlayerEngine().stop();
                return;
            }
            synchronized (this.mAudioLock) {
                this.mResumePlayOnFocusGain = false;
            }
            MediaService mediaService = this.mMediaServer;
            if (mediaService != null) {
                mediaService.abandonAudioFocus(this.mAudioFocusRequest);
            }
            getMLivePlayerEngine().stop();
            return;
        }
        if (!this.mResumePlayOnFocusGain) {
            return;
        }
        synchronized (this.mAudioLock) {
            this.mResumePlayOnFocusGain = false;
        }
        getMLivePlayerEngine().play();
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.liveplayer.listener.ITTLivePlayerListener
    public void onPlayStateChanged(ITTLivePlayer.PlayerState state) {
        boolean z;
        ILivePlayerCallback iLivePlayerCallback;
        Intrinsics.checkNotNullParameter(state, "state");
        if (state == ITTLivePlayer.PlayerState.PLAYING) {
            z = true;
        } else {
            z = false;
        }
        this.mPlaying = z;
        int i = WhenMappings.$EnumSwitchMapping$1[state.ordinal()];
        if (i != 1) {
            if (i != 2 && i != 3) {
                if (i == 4 && (iLivePlayerCallback = this.mCallbackForOut) != null) {
                    iLivePlayerCallback.onStopped();
                }
            } else {
                ILivePlayerCallback iLivePlayerCallback2 = this.mCallbackForOut;
                if (iLivePlayerCallback2 != null) {
                    iLivePlayerCallback2.onLoading(getPlayUrl());
                }
            }
        } else {
            ILivePlayerCallback iLivePlayerCallback3 = this.mCallbackForOut;
            if (iLivePlayerCallback3 != null) {
                iLivePlayerCallback3.onStart();
            }
        }
        BdpLogger.i("BaseLivePlayerController", "onPlayStateChanged:", state);
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.liveplayer.listener.ITTLivePlayerListener
    public void onError(ITTLivePlayer.LiveError error) throws JSONException {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(error, "error");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onError, errCode = ");
        sb.append(error.getCode());
        sb.append(", errMsg = ");
        sb.append(error.getMessage());
        BdpLogger.i("BaseLivePlayerController", StringBuilderCache.release(sb));
        MiniAppContext miniAppContext = this.mMiniAppContext;
        int code = error.getCode();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("url", this.mPlayingUrl);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(error.getMessage());
        sb2.append(", info = ");
        sb2.append(error.getInfo());
        jSONObject.put("errorMsg", StringBuilderCache.release(sb2));
        NetStateManager.NetworkType networkType = this.mNetworkStatus;
        if (networkType != null) {
            numValueOf = Integer.valueOf(networkType.getValue());
        } else {
            numValueOf = null;
        }
        jSONObject.put("networkStatus", numValueOf);
        AppBrandMonitor.statusRate(miniAppContext, null, null, "mp_live_player_error", code, jSONObject);
        ILivePlayerCallback iLivePlayerCallback = this.mCallbackForOut;
        if (iLivePlayerCallback != null) {
            int code2 = error.getCode();
            String message = error.getMessage();
            if (message == null && (message = error.getInfo()) == null) {
                message = "empty error";
            }
            iLivePlayerCallback.onError(code2, message, getPlayUrl());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void play(com.tt.miniapp.component.nativeview.liveplayer.core.event.LivePlayerFEAction r9) {
        /*
            r8 = this;
            com.tt.miniapp.component.nativeview.liveplayer.bean.LivePlayerModel r0 = r8.mModel
            if (r0 == 0) goto L29
            int r0 = r0.mComponentId
        L6:
            boolean r0 = com.tt.miniapp.cast.ByteCastSourceManager.isCastReady(r0)
            if (r0 == 0) goto L2f
            com.tt.miniapp.cast.SimpleOnConnStatusChanged r0 = r8.mCastConnStatusChanged
            com.tt.miniapp.cast.ByteCastSourceManager.addOnConnStatusChangedListener(r0)
            java.lang.String r0 = r8.mPlayingUrl
            boolean r0 = com.tt.miniapp.cast.ByteCastSourceManager.isUrlCasting(r0)
            if (r0 != 0) goto L2b
            java.lang.String r4 = r8.mPlayingUrl
            r2 = 0
            java.lang.Long r1 = java.lang.Long.valueOf(r2)
            java.lang.Long r0 = java.lang.Long.valueOf(r2)
            com.tt.miniapp.cast.ByteCastSourceManager.updateCastUrlAndPlay(r4, r1, r0)
            return
        L29:
            r0 = -1
            goto L6
        L2b:
            com.tt.miniapp.cast.ByteCastSourceManager.play()
            return
        L2f:
            com.bytedance.bdp.appbase.service.protocol.media.entity.BDPAudioFocusRequest r0 = r8.mAudioFocusRequest
            r3 = 0
            if (r0 != 0) goto L64
            com.bytedance.bdp.appbase.service.protocol.media.entity.BDPAudioFocusRequest$Companion r1 = com.bytedance.bdp.appbase.service.protocol.media.entity.BDPAudioFocusRequest.Companion
            com.tt.miniapp.component.nativeview.liveplayer.bean.LivePlayerModel r0 = r8.mModel
            if (r0 == 0) goto L99
            java.lang.String r0 = r0.shareMode
        L3c:
            com.bytedance.bdp.appbase.service.protocol.media.entity.BDPAudioFocusRequest$ShareMode r7 = r1.convertToShareMode(r0)
            com.bytedance.bdp.appbase.service.protocol.media.entity.BDPAudioFocusRequest r6 = new com.bytedance.bdp.appbase.service.protocol.media.entity.BDPAudioFocusRequest
            com.bytedance.bdp.appbase.service.protocol.media.entity.BDPAudioFocusRequest$FocusType r5 = com.bytedance.bdp.appbase.service.protocol.media.entity.BDPAudioFocusRequest.FocusType.GAIN_TRANSIENT
            com.bytedance.bdp.appbase.service.protocol.media.entity.BDPAudioFocusRequest$Usage r4 = com.bytedance.bdp.appbase.service.protocol.media.entity.BDPAudioFocusRequest.Usage.USAGE_MEDIA
            com.bytedance.bdp.appbase.service.protocol.media.entity.BDPAudioFocusRequest$ShareMode r0 = com.bytedance.bdp.appbase.service.protocol.media.entity.BDPAudioFocusRequest.ShareMode.DEFAULT
            if (r7 == r0) goto L5d
            com.tt.miniapp.service.audiocross.BdpAudioCrossConfig r2 = com.tt.miniapp.service.audiocross.BdpAudioCrossConfig.INSTANCE
            com.tt.miniapp.base.MiniAppContext r0 = r8.mMiniAppContext
            android.app.Application r1 = r0.getApplicationContext()
            java.lang.String r0 = "mMiniAppContext.applicationContext"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            boolean r0 = r2.shareModeEffect(r1)
            if (r0 != 0) goto L5f
        L5d:
            com.bytedance.bdp.appbase.service.protocol.media.entity.BDPAudioFocusRequest$ShareMode r7 = com.bytedance.bdp.appbase.service.protocol.media.entity.BDPAudioFocusRequest.ShareMode.SHARE
        L5f:
            r6.<init>(r5, r4, r7, r8)
            r8.mAudioFocusRequest = r6
        L64:
            boolean r0 = r8.needTrackAudioFocus()
            if (r0 == 0) goto L88
            com.bytedance.bdp.appbase.service.protocol.media.MediaService r1 = r8.mMediaServer
            if (r1 == 0) goto L74
            com.bytedance.bdp.appbase.service.protocol.media.entity.BDPAudioFocusRequest r0 = r8.mAudioFocusRequest
            com.bytedance.bdp.appbase.service.protocol.media.entity.BDPAudioFocusRequest$Result r3 = r1.acquireAudioFocus(r0)
        L74:
            com.bytedance.bdp.appbase.service.protocol.media.entity.BDPAudioFocusRequest$Result r0 = com.bytedance.bdp.appbase.service.protocol.media.entity.BDPAudioFocusRequest.Result.FOCUS_REQUEST_GRANTED
            if (r3 == r0) goto L88
            r0 = 2
            java.lang.Object[] r2 = new java.lang.Object[r0]
            r1 = 0
            java.lang.String r0 = "acquireAudioFocus fail"
            r2[r1] = r0
            r0 = 1
            r2[r0] = r3
            java.lang.String r0 = "BaseLivePlayerController"
            com.bytedance.bdp.appbase.base.log.BdpLogger.e(r0, r2)
        L88:
            com.bytedance.bdp.serviceapi.hostimpl.liveplayer.ITTLivePlayer r0 = r8.getMLivePlayerEngine()
            r0.play()
            com.tt.miniapp.component.nativeview.liveplayer.core.event.mp.LivePlayerMpLogger r1 = r8.mMpLogger
            java.lang.String r0 = r8.getPlayUrl()
            r1.onPlay(r0)
            return
        L99:
            r0 = r3
            goto L3c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.component.nativeview.liveplayer.core.controller.BaseLivePlayerController.play(com.tt.miniapp.component.nativeview.liveplayer.core.event.LivePlayerFEAction):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00a1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void updateLivePlayerAndShowState(com.tt.miniapp.component.nativeview.liveplayer.bean.LivePlayerModel r8) {
        /*
            r7 = this;
            java.lang.String r0 = "model"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            com.tt.miniapp.component.nativeview.liveplayer.bean.LivePlayerModel r0 = r7.mModel
            r5 = 0
            if (r0 != 0) goto L13
            r7.mModel = r8
            com.tt.miniapp.component.nativeview.liveplayer.core.event.mp.LivePlayerMpLogger r1 = r7.mMpLogger
            boolean r0 = r8.isAdComponent
            r1.setAdComponent(r0)
        L13:
            boolean r0 = r8.hasObjectFit
            if (r0 == 0) goto L3b
            boolean r0 = r8.hasOrientation
            if (r0 == 0) goto L3b
            com.tt.miniapp.component.nativeview.liveplayer.util.LivePlayerUtil r3 = com.tt.miniapp.component.nativeview.liveplayer.util.LivePlayerUtil.INSTANCE
            java.lang.String r1 = r8.objectFit
            java.lang.String r0 = "model.objectFit"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            com.bytedance.bdp.serviceapi.hostimpl.liveplayer.ITTLivePlayer$ObjectFit r2 = r3.convertObjectFit(r1)
            java.lang.String r1 = r8.orientation
            java.lang.String r0 = "model.orientation"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            com.bytedance.bdp.serviceapi.hostimpl.liveplayer.ITTLivePlayer$Orientation r1 = r3.convertDisplayOrientation(r1)
            com.bytedance.bdp.serviceapi.hostimpl.liveplayer.ITTLivePlayer$DisplayMode r0 = new com.bytedance.bdp.serviceapi.hostimpl.liveplayer.ITTLivePlayer$DisplayMode
            r0.<init>(r2, r1)
            r7.setDisplayMode(r0)
        L3b:
            boolean r0 = r8.hasSrc
            r2 = 0
            if (r0 == 0) goto La6
            boolean r0 = r8.hasAutoplay
            if (r0 == 0) goto Lbd
            boolean r4 = r8.autoplay
        L46:
            java.lang.String r3 = r8.src
            com.bytedance.bdp.serviceapi.defaults.network.BdpNetHeaders$Builder r6 = new com.bytedance.bdp.serviceapi.defaults.network.BdpNetHeaders$Builder
            r6.<init>()
            com.tt.miniapp.base.MiniAppContext r1 = r7.mMiniAppContext
            java.lang.String r0 = "url"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
            java.lang.String r1 = com.bytedance.bdp.app.miniapp.business.net.impl.CpRequestHelper.LIZ(r1, r3)
            java.lang.String r0 = "Cookie"
            r6.addHeaderIfNotNull(r0, r1)
            com.tt.miniapp.base.MiniAppContext r0 = r7.mMiniAppContext
            java.lang.String r1 = com.bytedance.bdp.app.miniapp.business.net.impl.CpRequestHelper.buildRequestUserAgent(r0)
            java.lang.String r0 = "User-Agent"
            r6.addHeader(r0, r1)
            com.tt.miniapp.base.MiniAppContext r1 = r7.mMiniAppContext
            java.lang.Class<com.bytedance.bdp.app.miniapp.pkg.base.AbsPkgSource> r0 = com.bytedance.bdp.app.miniapp.pkg.base.AbsPkgSource.class
            com.bytedance.bdp.appbase.context.service.ContextService r0 = r1.getService(r0)
            com.bytedance.bdp.app.miniapp.pkg.base.AbsPkgSource r0 = (com.bytedance.bdp.app.miniapp.pkg.base.AbsPkgSource) r0
            com.bytedance.bdp.app.miniapp.pkg.config.AppConfig r0 = r0.getAppConfigCache()
            if (r0 == 0) goto L88
            com.bytedance.bdp.app.miniapp.pkg.config.RefererPolicy r1 = r0.LIZJ()
            if (r1 == 0) goto L88
            kotlin.Lazy<org.json.JSONObject> r0 = com.bytedance.bdp.app.miniapp.pkg.config.RefererPolicy.LJIIIIZZ
            java.lang.String r0 = "livePlayer"
            boolean r0 = r1.LIZIZ(r0, r3, r2)
            if (r0 == 0) goto L93
        L88:
            com.tt.miniapp.base.MiniAppContext r0 = r7.mMiniAppContext
            java.lang.String r1 = com.bytedance.bdp.app.miniapp.business.net.impl.CpRequestHelper.buildRequestReferer(r0)
            java.lang.String r0 = "referer"
            r6.addHeader(r0, r1)
        L93:
            com.bytedance.bdp.serviceapi.defaults.network.BdpNetHeaders r1 = r6.build()
            r0 = 1
            java.util.Map r0 = r1.toMap(r5, r0)
            r7.setPlayUrl(r3, r0)
            if (r4 == 0) goto La6
            com.tt.miniapp.component.nativeview.liveplayer.core.event.LivePlayerFEAction r0 = com.tt.miniapp.component.nativeview.liveplayer.core.event.LivePlayerFEAction.PLAY_BY_AUTO
            r7.play(r0)
        La6:
            boolean r0 = r8.hasMuted
            if (r0 == 0) goto Laf
            boolean r0 = r8.muted
            r7.setMuted(r0, r2)
        Laf:
            r7.mModel = r8
            boolean r0 = r8.hasMuted
            if (r0 == 0) goto Lbc
            com.tt.miniapp.component.nativeview.liveplayer.core.controller.ILivePlayerCallback r0 = r7.mCallbackForOut
            if (r0 == 0) goto Lbc
            r0.onMuteChange()
        Lbc:
            return
        Lbd:
            com.tt.miniapp.component.nativeview.liveplayer.bean.LivePlayerModel r0 = r7.mModel
            if (r0 == 0) goto Lc4
            boolean r4 = r0.autoplay
            goto L46
        Lc4:
            r4 = 0
            goto L46
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.component.nativeview.liveplayer.core.controller.BaseLivePlayerController.updateLivePlayerAndShowState(com.tt.miniapp.component.nativeview.liveplayer.bean.LivePlayerModel):void");
    }

    public void enterFullScreen(int i, LivePlayerFEAction livePlayerFEAction) {
        this.mFullScreen = true;
    }

    public void setMuted(boolean z, LivePlayerFEAction livePlayerFEAction) {
        getMLivePlayerEngine().muted(z);
    }

    public void setPlayUrl(String url, Map<String, String> headers) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(headers, "headers");
        setPlayUrl(url, headers, null);
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.liveplayer.listener.ITTLivePlayerListener
    public void onVideoSizeChanged(int i, int i2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onVideoSizeChanged videoWidth:");
        sb.append(i);
        sb.append(" videoHeight:");
        sb.append(i2);
        BdpLogger.i("BaseLivePlayerController", StringBuilderCache.release(sb));
        LivePlayerTextureView livePlayerTextureView = this.mLivePlayerTextureView;
        if (livePlayerTextureView != null) {
            livePlayerTextureView.onVideoSizeChanged(i, i2);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureSizeChanged(SurfaceTexture surface, int i, int i2) {
        Intrinsics.checkNotNullParameter(surface, "surface");
        if (DebugUtil.DEBUGLOG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onSurfaceTextureSizeChanged width:");
            sb.append(i);
            sb.append(" height:");
            sb.append(i2);
            BdpLogger.d("BaseLivePlayerController", StringBuilderCache.release(sb));
        }
        getMLivePlayerEngine().setSurface(new Surface(surface));
    }

    public void setPlayUrl(String url, Map<String, String> headers, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(headers, "headers");
        if (!TextUtils.equals(this.mPlayingUrl, url)) {
            if (!TextUtils.isEmpty(this.mPlayingUrl)) {
                getMLivePlayerEngine().reset();
            }
            this.mPlayingUrl = url;
            getMLivePlayerEngine().setDataSource(this.mPlayingUrl, headers, jSONObject);
        }
    }

    @Override // android.view.TextureView.SurfaceTextureListener
    public void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i, int i2) {
        Intrinsics.checkNotNullParameter(surfaceTexture, "surfaceTexture");
        if (DebugUtil.DEBUGLOG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onSurfaceTextureAvailable width:");
            sb.append(i);
            sb.append(" height:");
            sb.append(i2);
            BdpLogger.d("BaseLivePlayerController", StringBuilderCache.release(sb));
        }
        LivePlayerTextureView livePlayerTextureView = this.mLivePlayerTextureView;
        if (livePlayerTextureView != null) {
            livePlayerTextureView.setKeepScreenOn(true);
        }
        this.mSurface = surfaceTexture;
        getMLivePlayerEngine().setSurface(new Surface(surfaceTexture));
    }
}
