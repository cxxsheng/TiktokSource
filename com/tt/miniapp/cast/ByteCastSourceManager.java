package com.tt.miniapp.cast;

import android.app.Activity;
import android.app.Application;
import android.text.TextUtils;
import android.view.View;
import android.webkit.WebView;
import com.GlobalProxyLancet;
import com.byted.cast.common.api.IBrowseListener;
import com.byted.cast.common.api.IMonitor;
import com.byted.cast.common.api.PlayerInfo;
import com.byted.cast.common.bean.DramaBean;
import com.byted.cast.common.config.Config;
import com.byted.cast.common.config.IInitListener;
import com.byted.cast.common.source.IPlayerListener;
import com.byted.cast.common.source.ServiceInfo;
import com.byted.mgl.merge.local.BuildConfig;
import com.bytedance.bdp.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.host.HostInfoService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpInfoService;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.cast.source.PlayerController;
import com.ss.cast.source.api.ByteCastSource;
import com.tt.miniapp.cast.CastInfo;
import com.tt.miniapp.component.Event;
import com.tt.miniapp.component.nativeview.NativeComponentService;
import com.tt.miniapp.component.nativeview.api.VideoModelWrap;
import com.tt.miniapp.component.nativeview.liveplayer.BaseLivePlayer;
import com.tt.miniapp.component.nativeview.video.NativeVideoView;
import com.tt.miniapp.component.nativeview.video.VideoEvents;
import com.tt.miniapp.component.nativeview.video.VideoView;
import com.tt.miniapp.component.webcomponent.webVideo.WebVideoEventPublisher;
import com.tt.miniapp.component.webcomponent.webVideo.WebVideoEvents;
import com.tt.miniapp.event.Event;
import com.tt.miniapp.page.MiniAppViewService;
import com.tt.miniapp.util.VideoFullScreenHelper;
import com.tt.miniapp.video.patchad.PatchAdVideoView;
import com.tt.miniapp.view.webcore.NestWebView;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.Formatter;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS320S0300000_47;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public final class ByteCastSourceManager {
    public static ByteCastSource mByteCast;
    public static Set<WeakReference<IOnCastError>> mCastErrorListener;
    public static CastInfo mCastInfo;
    public static Set<WeakReference<IOnCastConnectionStatusChanged>> mConnStatusChangedListener;
    public static long mCurProgress;
    public static boolean mHasBound;
    public static boolean mNeedReleaseSource;
    public static boolean mPauseAfterSeek;
    public static PlayerController mPlayerController;
    public static final ByteCastSourceManager INSTANCE = new ByteCastSourceManager();
    public static CastPlayingState mPlayingState = CastPlayingState.INIT;
    public static long mStartProgress = -1;
    public static long mSeekProgress = -1;
    public static float mCurVolume = -1.0f;
    public static int mCurConnectState = 10001;
    public static IPlayerListener mCastPlayCallback = new IPlayerListener() { // from class: com.tt.miniapp.cast.ByteCastSourceManager$mCastPlayCallback$1
        public boolean setStartProgress;

        @Override // com.byted.cast.common.source.IPlayerListener
        public void onDramaId(ServiceInfo serviceInfo, String str) {
        }

        @Override // com.byted.cast.common.source.IPlayerListener
        public void onDramaList(ServiceInfo serviceInfo, DramaBean[] dramaBeanArr) {
        }

        @Override // com.byted.cast.common.source.IPlayerListener
        public final /* synthetic */ void onError(int i, String str) {
            IPlayerListener.CC.$default$onError(this, i, str);
        }

        @Override // com.byted.cast.common.source.IPlayerListener
        public final /* synthetic */ void onError(ServiceInfo serviceInfo, int i, String str) {
            IPlayerListener.CC.$default$onError(this, serviceInfo, i, str);
        }

        @Override // com.byted.cast.common.source.IPlayerListener
        public final /* synthetic */ void onInfo(int i, int i2, String str) {
            IPlayerListener.CC.$default$onInfo(this, i, i2, str);
        }

        @Override // com.byted.cast.common.source.IPlayerListener
        public final /* synthetic */ void onPlayCommandSuccess() {
            IPlayerListener.CC.$default$onPlayCommandSuccess(this);
        }

        @Override // com.byted.cast.common.source.IPlayerListener
        public void onCompletion() {
            BdpLogger.d("ByteCastSourceManager", "-------------->>>>>>>>>>>>> onCompletion");
            ByteCastSourceManager byteCastSourceManager = ByteCastSourceManager.INSTANCE;
            byteCastSourceManager.setPlayingState(CastPlayingState.COMPLETION);
            byteCastSourceManager.setCurProgress(0L);
        }

        @Override // com.byted.cast.common.source.IPlayerListener
        public void onLoading() {
            BdpLogger.d("ByteCastSourceManager", "-------------->>>>>>>>>>>>> onLoading");
            Set<WeakReference<IOnCastConnectionStatusChanged>> set = ByteCastSourceManager.mConnStatusChangedListener;
            if (set != null) {
                Iterator<T> it = set.iterator();
                while (it.hasNext()) {
                    IOnCastConnectionStatusChanged iOnCastConnectionStatusChanged = (IOnCastConnectionStatusChanged) ((Reference) it.next()).get();
                    if (iOnCastConnectionStatusChanged != null) {
                        iOnCastConnectionStatusChanged.onLoading();
                    }
                }
            }
        }

        @Override // com.byted.cast.common.source.IPlayerListener
        public void onPause() {
            BdpLogger.d("ByteCastSourceManager", "-------------->>>>>>>>>>>>> onPause");
            ByteCastSourceManager.INSTANCE.setPlayingState(CastPlayingState.PAUSE);
            Set<WeakReference<IOnCastConnectionStatusChanged>> set = ByteCastSourceManager.mConnStatusChangedListener;
            if (set != null) {
                Iterator<T> it = set.iterator();
                while (it.hasNext()) {
                    IOnCastConnectionStatusChanged iOnCastConnectionStatusChanged = (IOnCastConnectionStatusChanged) ((Reference) it.next()).get();
                    if (iOnCastConnectionStatusChanged != null) {
                        iOnCastConnectionStatusChanged.onPause();
                    }
                }
            }
        }

        @Override // com.byted.cast.common.source.IPlayerListener
        public void onStart() {
            Integer numValueOf;
            Object[] objArr = new Object[1];
            StringBuilder sb = StringBuilderCache.get();
            sb.append("-------------->>>>>>>>>>>>> onStart, mConnListener = ");
            Set<WeakReference<IOnCastConnectionStatusChanged>> set = ByteCastSourceManager.mConnStatusChangedListener;
            if (set != null) {
                numValueOf = Integer.valueOf(set.size());
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            objArr[0] = StringBuilderCache.release(sb);
            BdpLogger.d("ByteCastSourceManager", objArr);
            ByteCastSourceManager byteCastSourceManager = ByteCastSourceManager.INSTANCE;
            byteCastSourceManager.setPlayingState(CastPlayingState.PLAYING);
            byteCastSourceManager.setCurConnectState(10005);
            this.setStartProgress = true;
            Set<WeakReference<IOnCastConnectionStatusChanged>> set2 = ByteCastSourceManager.mConnStatusChangedListener;
            if (set2 != null) {
                Iterator<T> it = set2.iterator();
                while (it.hasNext()) {
                    IOnCastConnectionStatusChanged iOnCastConnectionStatusChanged = (IOnCastConnectionStatusChanged) ((Reference) it.next()).get();
                    if (iOnCastConnectionStatusChanged != null) {
                        iOnCastConnectionStatusChanged.onStart();
                    }
                }
            }
        }

        @Override // com.byted.cast.common.source.IPlayerListener
        public void onStop() {
            BdpLogger.d("ByteCastSourceManager", "-------------->>>>>>>>>>>>> onStop");
            if (ByteCastSourceManager.mNeedReleaseSource) {
                ByteCastSourceManager.INSTANCE.release();
            } else {
                ByteCastSourceManager.INSTANCE.setCurProgress(0L);
                Set<WeakReference<IOnCastConnectionStatusChanged>> set = ByteCastSourceManager.mConnStatusChangedListener;
                if (set != null) {
                    Iterator<T> it = set.iterator();
                    while (it.hasNext()) {
                        IOnCastConnectionStatusChanged iOnCastConnectionStatusChanged = (IOnCastConnectionStatusChanged) ((Reference) it.next()).get();
                        if (iOnCastConnectionStatusChanged != null) {
                            iOnCastConnectionStatusChanged.onCompletion();
                        }
                    }
                }
            }
            ByteCastSourceManager.INSTANCE.setPlayingState(CastPlayingState.STOPPED);
            Set<WeakReference<IOnCastConnectionStatusChanged>> set2 = ByteCastSourceManager.mConnStatusChangedListener;
            if (set2 != null) {
                Iterator<T> it2 = set2.iterator();
                while (it2.hasNext()) {
                    IOnCastConnectionStatusChanged iOnCastConnectionStatusChanged2 = (IOnCastConnectionStatusChanged) ((Reference) it2.next()).get();
                    if (iOnCastConnectionStatusChanged2 != null) {
                        iOnCastConnectionStatusChanged2.onStop();
                    }
                }
            }
        }

        @Override // com.byted.cast.common.source.IPlayerListener
        public void onSeekComplete(long j) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("-------------->>>>>>>>>>>>> onSeekComplete, position = ");
            sb.append(j);
            BdpLogger.d("ByteCastSourceManager", StringBuilderCache.release(sb));
        }

        @Override // com.byted.cast.common.source.IPlayerListener
        public void onVolumeChanged(float f) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("-------------->>>>>>>>>>>>> onVolumeChanged, volume percent = ");
            sb.append(f);
            BdpLogger.d("ByteCastSourceManager", StringBuilderCache.release(sb));
            ByteCastSourceManager.INSTANCE.setCurVolume(f);
        }

        @Override // com.byted.cast.common.source.IPlayerListener
        public void onError(int i, int i2) {
            ByteCastSourceManager.INSTANCE.onCastError(i, i2);
        }

        @Override // com.byted.cast.common.source.IPlayerListener
        public void onInfo(int i, int i2) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("-------------->>>>>>>>>>>>> onInfo, what = ");
            sb.append(i);
            BdpLogger.d("ByteCastSourceManager", StringBuilderCache.release(sb));
        }

        @Override // com.byted.cast.common.source.IPlayerListener
        public void onPositionUpdate(long j, long j2) {
            long j3;
            CastInfo castInfo;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("-------------->>>>>>>>>>>>> onPositionUpdate, duration = ");
            sb.append(j);
            sb.append(", position = ");
            sb.append(j2);
            sb.append(", mSeekProgress = ");
            sb.append(ByteCastSourceManager.mSeekProgress);
            BdpLogger.d("ByteCastSourceManager", StringBuilderCache.release(sb));
            if (j != 0 && ((castInfo = ByteCastSourceManager.mCastInfo) == null || castInfo.totalDuration() != j)) {
                CastInfo.Builder builderClone2Builder = CastInfo.Companion.clone2Builder(ByteCastSourceManager.mCastInfo);
                builderClone2Builder.setTotalDuration(j);
                ByteCastSourceManager.updateCastInfo$default(ByteCastSourceManager.INSTANCE, builderClone2Builder.build(), false, 2, null);
            }
            long j4 = 1000;
            long j5 = j2 / j4;
            long j6 = ByteCastSourceManager.mSeekProgress;
            long j7 = j6 / j4;
            if (j6 >= 0 && (j5 == j7 || j5 + 1 == j7)) {
                ByteCastSourceManager byteCastSourceManager = ByteCastSourceManager.INSTANCE;
                if (byteCastSourceManager.isSeeking()) {
                    ByteCastSourceManager.mSeekProgress = -1L;
                    byteCastSourceManager.setPlayingState(CastPlayingState.PLAYING);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("-------------->>>>>>>>>>>>> onSeekComplete, isSeeking = ");
                    sb2.append(byteCastSourceManager.isSeeking());
                    BdpLogger.d("ByteCastSourceManager", StringBuilderCache.release(sb2));
                    Set<WeakReference<IOnCastConnectionStatusChanged>> set = ByteCastSourceManager.mConnStatusChangedListener;
                    if (set != null) {
                        Iterator<T> it = set.iterator();
                        while (it.hasNext()) {
                            IOnCastConnectionStatusChanged iOnCastConnectionStatusChanged = (IOnCastConnectionStatusChanged) ((Reference) it.next()).get();
                            if (iOnCastConnectionStatusChanged != null) {
                                CastInfo castInfo2 = ByteCastSourceManager.mCastInfo;
                                if (castInfo2 != null) {
                                    j3 = castInfo2.totalDuration();
                                } else {
                                    j3 = 0;
                                }
                                iOnCastConnectionStatusChanged.onSeekComplete(j2, j3);
                            }
                        }
                    }
                    if (ByteCastSourceManager.mPauseAfterSeek) {
                        ByteCastSourceManager.mPauseAfterSeek = false;
                        ByteCastSourceManager.pause();
                    }
                }
            }
            if (this.setStartProgress && j2 >= 1000) {
                this.setStartProgress = false;
                long j8 = ByteCastSourceManager.mStartProgress;
                if (j8 >= 0) {
                    ByteCastSourceManager.seekTo(j8, false);
                    ByteCastSourceManager.mStartProgress = -1L;
                }
            }
            ByteCastSourceManager byteCastSourceManager2 = ByteCastSourceManager.INSTANCE;
            if (byteCastSourceManager2.isSeeking()) {
                return;
            }
            if (j == 0) {
                byteCastSourceManager2.setCurProgress(0L);
            } else {
                byteCastSourceManager2.setCurProgress(j2);
            }
        }
    };

    /* renamed from: com.tt.miniapp.cast.ByteCastSourceManager$showCastDeviceDialog$1, reason: invalid class name and case insensitive filesystem */
    public static final class C2434491 extends SimpleCastDialogStateChangedListener {
        public final /* synthetic */ Activity $activityContext;
        public final /* synthetic */ BdpAppContext $bdpContext;
        public final /* synthetic */ CastInfo.Builder $castInfoBuilder;
        public final /* synthetic */ boolean $isFullScreen;
        public final /* synthetic */ IOnCastDevicesDialogStateChangedListener $onCastDialogStateChanged;
        public final /* synthetic */ IOnCastError $onCastErrorListener;
        public final /* synthetic */ IOnCastConnectionStatusChanged $onCastStateChanged;
        public boolean isDeviceSelected;
        public boolean isDismissEventDelayed;

        public final boolean isDeviceSelected() {
            return this.isDeviceSelected;
        }

        public final boolean isDismissEventDelayed() {
            return this.isDismissEventDelayed;
        }

        @Override // com.tt.miniapp.cast.SimpleCastDialogStateChangedListener, com.tt.miniapp.cast.IOnCastDialogStateChangedListener
        public void onCastDialogShow() {
            this.isDeviceSelected = false;
            IOnCastDevicesDialogStateChangedListener iOnCastDevicesDialogStateChangedListener = this.$onCastDialogStateChanged;
            if (iOnCastDevicesDialogStateChangedListener != null) {
                iOnCastDevicesDialogStateChangedListener.onDialogShow();
            }
        }

        @Override // com.tt.miniapp.cast.SimpleCastDialogStateChangedListener, com.tt.miniapp.cast.IOnCastDialogStateChangedListener
        public void onCastDialogDismiss() {
            if (!this.isDismissEventDelayed) {
                IOnCastDevicesDialogStateChangedListener iOnCastDevicesDialogStateChangedListener = this.$onCastDialogStateChanged;
                if (iOnCastDevicesDialogStateChangedListener != null) {
                    iOnCastDevicesDialogStateChangedListener.onDialogDismiss(this.isDeviceSelected);
                }
                if (!this.isDeviceSelected) {
                    ByteCastSourceManager.INSTANCE.removeOnErrorListener(this.$onCastErrorListener);
                }
            }
        }

        @Override // com.tt.miniapp.cast.SimpleCastDialogStateChangedListener, com.tt.miniapp.cast.IOnCastDialogStateChangedListener
        public void onCastGuideBtnClicked() throws JSONException {
            Event onVideoFullScreenDivChange;
            String str;
            this.isDismissEventDelayed = true;
            if (this.$isFullScreen) {
                CastInfo castInfoBuild = this.$castInfoBuilder.build();
                if (castInfoBuild.isNativeVideoType()) {
                    Integer intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(castInfoBuild.videoComponentID());
                    if (intOrNull != null) {
                        View componentView = ((NativeComponentService) this.$bdpContext.getService(NativeComponentService.class)).getComponentView(intOrNull.intValue());
                        if (componentView instanceof NativeVideoView) {
                            ((PatchAdVideoView) componentView).getVideoController().interceptFullScreen(false, VideoEvents.OnVideoLogicEvent.Action.EXIT_FULLSCREEN_BY_LOGIC);
                        } else if (componentView instanceof BaseLivePlayer) {
                            ((BaseLivePlayer) componentView).exitFullScreen(null);
                        }
                    } else {
                        return;
                    }
                } else {
                    WebView currentWebView = ((MiniAppStatusService) this.$bdpContext.getService(MiniAppStatusService.class)).getCurrentWebView();
                    if (currentWebView instanceof NestWebView) {
                        VideoFullScreenHelper videoFullScreenHelper = ((NestWebView) currentWebView).getVideoFullScreenHelper();
                        if (videoFullScreenHelper != null) {
                            videoFullScreenHelper.exitFullScreen(this.$activityContext);
                        }
                        if (castInfoBuild.isH5LivePlayer()) {
                            onVideoFullScreenDivChange = new WebVideoEvents.OnLivePlayerFullScreenDivChange(true ^ this.$isFullScreen, null);
                            str = "livePlayerId";
                        } else {
                            onVideoFullScreenDivChange = new WebVideoEvents.OnVideoFullScreenDivChange(true ^ this.$isFullScreen);
                            str = "videoId";
                        }
                        JSONObject json = onVideoFullScreenDivChange.toJson(new JSONObject());
                        json.put(str, castInfoBuild.videoComponentID());
                        WebVideoEventPublisher webVideoEventPublisher = new WebVideoEventPublisher(this.$bdpContext);
                        String name = onVideoFullScreenDivChange.getName();
                        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(json);
                        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "json.toString()");
                        webVideoEventPublisher.publishEventToWebView(name, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                    }
                }
            }
            ((MiniAppViewService) this.$bdpContext.getService(MiniAppViewService.class)).getViewWindowRoot().navigateToMenuItemView(new CastGuidingPage(this.$bdpContext, new ALambdaS320S0300000_47(this, this.$onCastDialogStateChanged, this.$onCastErrorListener, 22)));
        }

        public final void setDeviceSelected(boolean z) {
            this.isDeviceSelected = z;
        }

        public final void setDismissEventDelayed(boolean z) {
            this.isDismissEventDelayed = z;
        }

        @Override // com.tt.miniapp.cast.SimpleCastDialogStateChangedListener, com.tt.miniapp.cast.IOnCastDialogStateChangedListener
        public void onCastDeviceSelected(ServiceInfo serviceInfo) {
            ByteCastSourceManager.addOnConnStatusChangedListener(this.$onCastStateChanged);
            CastInfo.Builder builder = this.$castInfoBuilder;
            builder.setServiceInfo(serviceInfo);
            CastInfo castInfoBuild = builder.build();
            ByteCastSourceManager byteCastSourceManager = ByteCastSourceManager.INSTANCE;
            byteCastSourceManager.registerCastInfo(castInfoBuild);
            byteCastSourceManager.resetState();
            IOnCastDevicesDialogStateChangedListener iOnCastDevicesDialogStateChangedListener = this.$onCastDialogStateChanged;
            if (iOnCastDevicesDialogStateChangedListener != null) {
                iOnCastDevicesDialogStateChangedListener.onCastDevicesSelected(castInfoBuild);
            }
            this.isDeviceSelected = true;
        }

        @Override // com.tt.miniapp.cast.SimpleCastDialogStateChangedListener, com.tt.miniapp.cast.IOnCastDialogStateChangedListener
        public void onCastError(int i, String errorMsg) {
            Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onCastError: code = ");
            sb.append(i);
            sb.append(", msg = ");
            sb.append(errorMsg);
            BdpLogger.e("ByteCastSourceManager", StringBuilderCache.release(sb));
            Set<WeakReference<IOnCastError>> set = ByteCastSourceManager.mCastErrorListener;
            if (set != null) {
                for (Reference reference : set) {
                    String formatMsg = ByteCastSourceManager.INSTANCE.getFormatMsg(i, errorMsg);
                    IOnCastError iOnCastError = (IOnCastError) reference.get();
                    if (iOnCastError != null) {
                        iOnCastError.onError(10401, 91, formatMsg);
                    }
                }
            }
        }

        public C2434491(IOnCastDevicesDialogStateChangedListener iOnCastDevicesDialogStateChangedListener, IOnCastConnectionStatusChanged iOnCastConnectionStatusChanged, CastInfo.Builder builder, IOnCastError iOnCastError, boolean z, BdpAppContext bdpAppContext, Activity activity) {
            this.$onCastDialogStateChanged = iOnCastDevicesDialogStateChangedListener;
            this.$onCastStateChanged = iOnCastConnectionStatusChanged;
            this.$castInfoBuilder = builder;
            this.$onCastErrorListener = iOnCastError;
            this.$isFullScreen = z;
            this.$bdpContext = bdpAppContext;
            this.$activityContext = activity;
        }
    }

    @JvmStatic
    public static final CastInfo getCastInfo() {
        return mCastInfo;
    }

    @JvmStatic
    public static final long getCastPlayingProgress() {
        return mCurProgress;
    }

    public final int getCurConnState() {
        return mCurConnectState;
    }

    @JvmStatic
    public static final void addVolume() throws JSONException {
        PlayerController playerController = mPlayerController;
        if (playerController != null) {
            playerController.addVolume();
        }
    }

    @JvmStatic
    public static final void startBrowse() {
        ByteCastSource byteCastSource = mByteCast;
        if (byteCastSource != null) {
            byteCastSource.startBrowse();
        }
    }

    @JvmStatic
    public static final void stopBrowse() {
        ByteCastSource byteCastSource = mByteCast;
        if (byteCastSource != null) {
            byteCastSource.stopBrowse();
        }
    }

    @JvmStatic
    public static final void subVolume() throws JSONException {
        PlayerController playerController = mPlayerController;
        if (playerController != null) {
            playerController.subVolume();
        }
    }

    @JvmStatic
    public static final void deInitSdk() {
        ByteCastSource byteCastSource = mByteCast;
        if (byteCastSource != null) {
            byteCastSource.deInit();
        }
        mHasBound = false;
    }

    private final boolean isCastConnected() {
        if (mCurConnectState >= 10004) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean isPause() {
        if (mPlayingState == CastPlayingState.PAUSE) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final boolean isStop() {
        if (mPlayingState == CastPlayingState.STOPPED) {
            return true;
        }
        return false;
    }

    private final void releaseByteCastSource() {
        deInitSdk();
        stopBrowse();
        setCurConnectState(10001);
    }

    @JvmStatic
    public static final void stop() throws JSONException {
        PlayerController playerController;
        if (!isStop() && (playerController = mPlayerController) != null) {
            playerController.stop();
        }
    }

    public final boolean isSeeking() {
        if (mPlayingState == CastPlayingState.SEEKING) {
            return true;
        }
        return false;
    }

    public final void release() {
        removePlayerListener(mCastPlayCallback);
        releaseByteCastSource();
        mNeedReleaseSource = false;
    }

    @JvmStatic
    public static final void exit() {
        if (mCurConnectState != 10001) {
            mNeedReleaseSource = true;
            ByteCastSourceManager byteCastSourceManager = INSTANCE;
            byteCastSourceManager.setCurConnectState(BuildConfig.VERSION_CODE);
            byteCastSourceManager.unRegisterCastInfoAndListener();
        }
        PlayerController playerController = mPlayerController;
        if (playerController != null) {
            playerController.stop();
        }
    }

    @JvmStatic
    public static final String getCastPlayingDeviceName() {
        ServiceInfo serviceInfo;
        String str;
        CastInfo castInfo = mCastInfo;
        if (castInfo == null || (serviceInfo = castInfo.serviceInfo()) == null || (str = serviceInfo.name) == null) {
            return "";
        }
        return str;
    }

    @JvmStatic
    public static final boolean isPlaying() {
        if (mPlayingState != CastPlayingState.PLAYING && !INSTANCE.isSeeking()) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final void resume() {
        if (isStop()) {
            play(0L);
            return;
        }
        PlayerController playerController = mPlayerController;
        if (playerController == null) {
            return;
        }
        playerController.resume();
    }

    private final void unRegisterCastInfoAndListener() {
        updateCastInfo(null, false);
        resetState();
        Set<WeakReference<IOnCastConnectionStatusChanged>> set = mConnStatusChangedListener;
        if (set != null) {
            set.clear();
        }
        Set<WeakReference<IOnCastError>> set2 = mCastErrorListener;
        if (set2 != null) {
            set2.clear();
        }
        mConnStatusChangedListener = null;
    }

    public final void resetState() {
        setPlayingState(CastPlayingState.INIT);
        mStartProgress = -1L;
        mCurProgress = 0L;
        mSeekProgress = -1L;
        mPauseAfterSeek = false;
        mNeedReleaseSource = false;
        setCurVolume(-1.0f);
    }

    @JvmStatic
    public static final void pause() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("pause, isPlaying = ");
        sb.append(isPlaying());
        BdpLogger.i("ByteCastSourceManager", StringBuilderCache.release(sb));
        PlayerController playerController = mPlayerController;
        if (playerController != null) {
            playerController.pause();
        }
    }

    @JvmStatic
    public static final void play() {
        CastInfo castInfo = mCastInfo;
        if (castInfo != null) {
            String strVideoUrl = castInfo.videoUrl();
            ServiceInfo serviceInfo = castInfo.serviceInfo();
            int iMediaType = castInfo.mediaType();
            boolean zIsLocalFile = castInfo.isLocalFile();
            if (serviceInfo != null && strVideoUrl != null && strVideoUrl.length() != 0) {
                INSTANCE.play(serviceInfo, strVideoUrl, iMediaType, zIsLocalFile);
                mStartProgress = castInfo.startCastProgress();
            } else {
                BdpLogger.e("ByteCastSourceManager", "cast play failed: serviceInfo or videoUrl unspecified.");
            }
        }
    }

    @JvmStatic
    public static final void seekTo(long j) {
        seekTo(j, false);
    }

    @JvmStatic
    public static final void setBrowseResultListener(IBrowseListener iBrowseListener) {
        ByteCastSource byteCastSource = mByteCast;
        if (byteCastSource != null) {
            byteCastSource.setBrowseResultListener(iBrowseListener);
        }
    }

    @JvmStatic
    public static final void setVolume(int i) throws JSONException {
        PlayerController playerController = mPlayerController;
        if (playerController != null) {
            playerController.setVolume(i);
        }
    }

    @JvmStatic
    public static final void addPlayerListener(IPlayerListener iPlayerListener) {
        PlayerController playerController;
        if (iPlayerListener != null && (playerController = mPlayerController) != null) {
            playerController.addPlayerListener(iPlayerListener);
        }
    }

    @JvmStatic
    public static final boolean isCastReady(int i) {
        return isCastReady(String.valueOf(i));
    }

    private final void removePlayerListener(IPlayerListener iPlayerListener) {
        PlayerController playerController;
        if (iPlayerListener != null && (playerController = mPlayerController) != null) {
            playerController.removePlayerListener(iPlayerListener);
        }
    }

    @JvmStatic
    public static final boolean isUrlCasting(String str) {
        String strVideoUrl;
        if (str == null || str.length() == 0) {
            return false;
        }
        CastInfo castInfo = mCastInfo;
        if (castInfo != null) {
            strVideoUrl = castInfo.videoUrl();
        } else {
            strVideoUrl = null;
        }
        if (!Intrinsics.areEqual(str, strVideoUrl)) {
            return false;
        }
        return true;
    }

    public final void removeOnConnStatusChangedListener(IOnCastConnectionStatusChanged iOnCastConnectionStatusChanged) {
        Set<WeakReference<IOnCastConnectionStatusChanged>> set;
        WeakReference weakReferenceRefContains;
        Set<WeakReference<IOnCastConnectionStatusChanged>> set2;
        if (iOnCastConnectionStatusChanged != null && (set = mConnStatusChangedListener) != null && (weakReferenceRefContains = refContains(set, iOnCastConnectionStatusChanged)) != null && (set2 = mConnStatusChangedListener) != null) {
            set2.remove(weakReferenceRefContains);
        }
    }

    public final void removeOnErrorListener(IOnCastError iOnCastError) {
        WeakReference weakReferenceRefContains;
        Set<WeakReference<IOnCastError>> set;
        Set<WeakReference<IOnCastError>> set2 = mCastErrorListener;
        if (set2 != null && (weakReferenceRefContains = refContains(set2, iOnCastError)) != null && (set = mCastErrorListener) != null) {
            set.remove(weakReferenceRefContains);
        }
    }

    @JvmStatic
    public static final void addOnCastErrorListener(IOnCastError iOnCastError) {
        Set<WeakReference<IOnCastError>> set;
        if (mCastErrorListener == null) {
            mCastErrorListener = new HashSet();
        }
        Set<WeakReference<IOnCastError>> set2 = mCastErrorListener;
        if ((set2 == null || INSTANCE.refContains(set2, iOnCastError) == null) && (set = mCastErrorListener) != null) {
            set.add(new WeakReference<>(iOnCastError));
        }
    }

    @JvmStatic
    public static final void addOnConnStatusChangedListener(IOnCastConnectionStatusChanged iOnCastConnectionStatusChanged) {
        Set<WeakReference<IOnCastConnectionStatusChanged>> set;
        if (mConnStatusChangedListener == null) {
            mConnStatusChangedListener = new HashSet();
        }
        Set<WeakReference<IOnCastConnectionStatusChanged>> set2 = mConnStatusChangedListener;
        if ((set2 == null || INSTANCE.refContains(set2, iOnCastConnectionStatusChanged) == null) && (set = mConnStatusChangedListener) != null) {
            set.add(new WeakReference<>(iOnCastConnectionStatusChanged));
        }
    }

    @JvmStatic
    public static final boolean isCastReady(String componentID) {
        String strVideoComponentID;
        Intrinsics.checkNotNullParameter(componentID, "componentID");
        if (mCurConnectState < 10004 || componentID.length() <= 0) {
            return false;
        }
        CastInfo castInfo = mCastInfo;
        if (castInfo != null) {
            strVideoComponentID = castInfo.videoComponentID();
        } else {
            strVideoComponentID = null;
        }
        if (!Intrinsics.areEqual(componentID, strVideoComponentID)) {
            return false;
        }
        return true;
    }

    @JvmStatic
    public static final void play(long j) {
        CastInfo castInfo;
        if (!isPlaying() && (castInfo = mCastInfo) != null) {
            String strVideoUrl = castInfo.videoUrl();
            ServiceInfo serviceInfo = castInfo.serviceInfo();
            int iMediaType = castInfo.mediaType();
            boolean zIsLocalFile = castInfo.isLocalFile();
            if (serviceInfo != null && strVideoUrl != null && strVideoUrl.length() != 0) {
                INSTANCE.play(serviceInfo, strVideoUrl, iMediaType, zIsLocalFile);
                mStartProgress = j;
            } else {
                BdpLogger.e("ByteCastSourceManager", "cast play failed: serviceInfo or videoUrl unspecified.");
            }
        }
    }

    public final void setCurProgress(long j) {
        long j2;
        if (mCurProgress != j) {
            mCurProgress = j;
            Set<WeakReference<IOnCastConnectionStatusChanged>> set = mConnStatusChangedListener;
            if (set != null) {
                Iterator<T> it = set.iterator();
                while (it.hasNext()) {
                    IOnCastConnectionStatusChanged iOnCastConnectionStatusChanged = (IOnCastConnectionStatusChanged) ((Reference) it.next()).get();
                    if (iOnCastConnectionStatusChanged != null) {
                        long j3 = mCurProgress;
                        CastInfo castInfo = mCastInfo;
                        if (castInfo != null) {
                            j2 = castInfo.totalDuration();
                        } else {
                            j2 = 0;
                        }
                        iOnCastConnectionStatusChanged.onCastProgressChanged(j3, j2);
                    }
                }
            }
        }
    }

    public final void setCurVolume(float f) {
        if (mCurVolume != f) {
            mCurVolume = f;
            Set<WeakReference<IOnCastConnectionStatusChanged>> set = mConnStatusChangedListener;
            if (set != null) {
                Iterator<T> it = set.iterator();
                while (it.hasNext()) {
                    IOnCastConnectionStatusChanged iOnCastConnectionStatusChanged = (IOnCastConnectionStatusChanged) ((Reference) it.next()).get();
                    if (iOnCastConnectionStatusChanged != null) {
                        iOnCastConnectionStatusChanged.onVolumeChanged(mCurVolume);
                    }
                }
            }
        }
    }

    public final void setPlayingState(CastPlayingState castPlayingState) {
        boolean z;
        if (mPlayingState != castPlayingState) {
            mPlayingState = castPlayingState;
            if (castPlayingState == CastPlayingState.SEEKING) {
                return;
            }
            if (castPlayingState == CastPlayingState.PLAYING) {
                z = true;
            } else {
                z = false;
            }
            Set<WeakReference<IOnCastConnectionStatusChanged>> set = mConnStatusChangedListener;
            if (set != null) {
                Iterator<T> it = set.iterator();
                while (it.hasNext()) {
                    IOnCastConnectionStatusChanged iOnCastConnectionStatusChanged = (IOnCastConnectionStatusChanged) ((Reference) it.next()).get();
                    if (iOnCastConnectionStatusChanged != null) {
                        iOnCastConnectionStatusChanged.onPlayStateChanged(z);
                    }
                }
            }
        }
    }

    private final void initSdk(final BdpAppContext bdpAppContext) {
        if (!mHasBound) {
            mByteCast = new ByteCastSource();
            Application applicationContext = bdpAppContext.getApplicationContext();
            String str = "";
            String deviceId = ((BdpInfoService) BdpManager.getInst().getService(BdpInfoService.class)).getHostInfo().getDeviceId("");
            String appId = ((HostInfoService) bdpAppContext.getService(HostInfoService.class)).getRegularHostAppInfo().getAppId();
            if (appId != null) {
                str = appId;
            }
            Config.Builder builder = new Config.Builder();
            builder.setAppId(str);
            builder.setLocalProtocols("BDLink,BDDLNA");
            builder.setDeviceId(deviceId);
            builder.enableDebug(BdpManager.getInst().isDebugMode());
            builder.setProjectId("124de749-98f2-4f8f-a479-efbe58a556f6");
            builder.setMonitor(new IMonitor() { // from class: com.tt.miniapp.cast.ByteCastSourceManager$initSdk$castConfig$1
                @Override // com.byted.cast.common.api.IMonitor
                public void onAppLogEvent(String str2, JSONObject jSONObject) {
                    Iterator<String> itKeys;
                    if (str2 == null) {
                        str2 = "byte_cast_monitor";
                    }
                    Event.Builder builder2 = com.tt.miniapp.event.Event.builder(str2, bdpAppContext, null, null);
                    if (jSONObject != null && (itKeys = jSONObject.keys()) != null) {
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            builder2.kv(next, jSONObject.get(next));
                        }
                    }
                    builder2.flush();
                }
            });
            Config configBuild = builder.build();
            ByteCastSource byteCastSource = mByteCast;
            if (byteCastSource != null) {
                byteCastSource.init(applicationContext, configBuild, new IInitListener() { // from class: com.tt.miniapp.cast.ByteCastSourceManager.initSdk.1
                    @Override // com.byted.cast.common.config.IInitListener
                    public final /* synthetic */ void onError(int i, String str2) {
                        IInitListener.CC.$default$onError(this, i, str2);
                    }

                    @Override // com.byted.cast.common.config.IInitListener
                    public void onSuccess() {
                        PlayerController playerController;
                        BdpLogger.i("ByteCastSourceManager", "byte cast sdk init success.");
                        ByteCastSource byteCastSource2 = ByteCastSourceManager.mByteCast;
                        if (byteCastSource2 != null) {
                            playerController = byteCastSource2.getPlayerController();
                        } else {
                            playerController = null;
                        }
                        ByteCastSourceManager.mPlayerController = playerController;
                        ByteCastSourceManager.addPlayerListener(ByteCastSourceManager.mCastPlayCallback);
                    }

                    @Override // com.byted.cast.common.config.IInitListener
                    public void onFail(int i, String str2, Exception exc) {
                        BdpLogger.i("ByteCastSourceManager", "byte cast sdk init failed");
                        ByteCastSourceManager byteCastSourceManager = ByteCastSourceManager.INSTANCE;
                        if (str2 == null) {
                            str2 = "Bind SDK failed";
                        }
                        String formatMsg = byteCastSourceManager.getFormatMsg(i, str2);
                        Set<WeakReference<IOnCastError>> set = ByteCastSourceManager.mCastErrorListener;
                        if (set != null) {
                            Iterator<T> it = set.iterator();
                            while (it.hasNext()) {
                                IOnCastError iOnCastError = (IOnCastError) ((Reference) it.next()).get();
                                if (iOnCastError != null) {
                                    iOnCastError.onError(10401, 61, formatMsg);
                                }
                            }
                        }
                    }
                });
            }
            mHasBound = true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x003a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void registerCastInfo(com.tt.miniapp.cast.CastInfo r5) {
        /*
            r4 = this;
            r3 = 0
            if (r5 == 0) goto L38
            java.lang.String r1 = r5.videoComponentID()
        L7:
            r2 = 0
            if (r1 == 0) goto L3a
            com.tt.miniapp.cast.CastInfo r0 = com.tt.miniapp.cast.ByteCastSourceManager.mCastInfo
            if (r0 == 0) goto L12
            java.lang.String r3 = r0.videoComponentID()
        L12:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r0 != 0) goto L3a
            java.util.Set<java.lang.ref.WeakReference<com.tt.miniapp.cast.IOnCastConnectionStatusChanged>> r0 = com.tt.miniapp.cast.ByteCastSourceManager.mConnStatusChangedListener
            if (r0 == 0) goto L3e
            java.util.Iterator r1 = r0.iterator()
        L20:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L3e
            java.lang.Object r0 = r1.next()
            java.lang.ref.Reference r0 = (java.lang.ref.Reference) r0
            java.lang.Object r0 = r0.get()
            com.tt.miniapp.cast.IOnCastConnectionStatusChanged r0 = (com.tt.miniapp.cast.IOnCastConnectionStatusChanged) r0
            if (r0 == 0) goto L20
            r0.onOtherCastConnectBuilt(r5)
            goto L20
        L38:
            r1 = r3
            goto L7
        L3a:
            r4.updateCastInfo(r5, r2)
            goto L4f
        L3e:
            java.util.Set<java.lang.ref.WeakReference<com.tt.miniapp.cast.IOnCastConnectionStatusChanged>> r0 = com.tt.miniapp.cast.ByteCastSourceManager.mConnStatusChangedListener
            if (r0 == 0) goto L45
            r0.clear()
        L45:
            java.util.Set<java.lang.ref.WeakReference<com.tt.miniapp.cast.IOnCastError>> r0 = com.tt.miniapp.cast.ByteCastSourceManager.mCastErrorListener
            if (r0 == 0) goto L4c
            r0.clear()
        L4c:
            r4.updateCastInfo(r5, r2)
        L4f:
            r0 = 10003(0x2713, float:1.4017E-41)
            r4.setCurConnectState(r0)
            r0 = 10004(0x2714, float:1.4019E-41)
            r4.setCurConnectState(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.cast.ByteCastSourceManager.registerCastInfo(com.tt.miniapp.cast.CastInfo):void");
    }

    public final void setCurConnectState(int i) {
        if (mCurConnectState != i) {
            mCurConnectState = i;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("--------->>>>>>>>>>> onConnectionStateChanged = ");
            sb.append(mCurConnectState);
            BdpLogger.d("ByteCastSourceManager", StringBuilderCache.release(sb));
            Set<WeakReference<IOnCastConnectionStatusChanged>> set = mConnStatusChangedListener;
            if (set != null) {
                Iterator<T> it = set.iterator();
                while (it.hasNext()) {
                    IOnCastConnectionStatusChanged iOnCastConnectionStatusChanged = (IOnCastConnectionStatusChanged) ((Reference) it.next()).get();
                    if (iOnCastConnectionStatusChanged != null) {
                        iOnCastConnectionStatusChanged.onConnectionStateChanged(mCurConnectState);
                    }
                }
            }
        }
    }

    private final <T> WeakReference<T> refContains(Set<WeakReference<T>> set, T t2) {
        for (WeakReference<T> weakReference : set) {
            if (Intrinsics.areEqual(weakReference.get(), t2)) {
                return weakReference;
            }
        }
        return null;
    }

    @JvmStatic
    public static final boolean checkVideoUrlValid(VideoModelWrap videoModelWrap, VideoView.EventSubscriber eventSubscriber) {
        if (videoModelWrap == null) {
            return false;
        }
        if (TextUtils.isEmpty(videoModelWrap.xToutiaoVideoModel) && TextUtils.isEmpty(videoModelWrap.xToutiaoVid)) {
            if (TextUtils.isEmpty(videoModelWrap.src)) {
                return false;
            }
            return true;
        }
        if (eventSubscriber != null) {
            eventSubscriber.onEvent(new VideoEvents.OnVideoError("screen cast is not support for vid or vmodel mode", 22, "F"));
        }
        return false;
    }

    @JvmStatic
    public static final void seekTo(long j, boolean z) {
        mSeekProgress = j;
        mPauseAfterSeek = z;
        if (isPlaying()) {
            INSTANCE.setPlayingState(CastPlayingState.SEEKING);
            PlayerController playerController = mPlayerController;
            if (playerController != null) {
                playerController.seekTo(j, 1);
                return;
            }
            return;
        }
        if (isPause()) {
            INSTANCE.setPlayingState(CastPlayingState.SEEKING);
            PlayerController playerController2 = mPlayerController;
            if (playerController2 != null) {
                playerController2.seekTo(j, 1);
            }
            resume();
            return;
        }
        play(j);
    }

    private final void updateCastInfo(CastInfo castInfo, boolean z) {
        Set<WeakReference<IOnCastConnectionStatusChanged>> set;
        if (!Intrinsics.areEqual(mCastInfo, castInfo)) {
            mCastInfo = castInfo;
            if (z && (set = mConnStatusChangedListener) != null) {
                Iterator<T> it = set.iterator();
                while (it.hasNext()) {
                    IOnCastConnectionStatusChanged iOnCastConnectionStatusChanged = (IOnCastConnectionStatusChanged) ((Reference) it.next()).get();
                    if (iOnCastConnectionStatusChanged != null) {
                        iOnCastConnectionStatusChanged.onCastInfoUpdate(castInfo);
                    }
                }
            }
        }
    }

    public final String getFormatMsg(int i, String str) {
        String string = new Formatter().format("screen cast internal error - code:%s msg:%s", Integer.valueOf(i), str).toString();
        Intrinsics.checkNotNullExpressionValue(string, "Formatter().format(\n    …rMsg\n        ).toString()");
        return string;
    }

    public final void onCastError(int i, int i2) {
        String strRelease;
        switch (i) {
            case 210010:
            case 210012:
            case 210040:
                strRelease = "play error";
                break;
            case 210020:
                strRelease = "pause error";
                break;
            case 210030:
                strRelease = "stop error";
                break;
            case 210070:
                strRelease = "seek error";
                break;
            default:
                StringBuilder sb = StringBuilderCache.get();
                sb.append("unknown error, ");
                sb.append(i2);
                strRelease = StringBuilderCache.release(sb);
                break;
        }
        String formatMsg = getFormatMsg(i, strRelease);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onCastError: what = ");
        sb2.append(i);
        sb2.append(", extra = ");
        sb2.append(i2);
        sb2.append(", msg = ");
        sb2.append(formatMsg);
        BdpLogger.e("ByteCastSourceManager", StringBuilderCache.release(sb2));
        Set<WeakReference<IOnCastError>> set = mCastErrorListener;
        if (set != null) {
            Iterator<T> it = set.iterator();
            while (it.hasNext()) {
                IOnCastError iOnCastError = (IOnCastError) ((Reference) it.next()).get();
                if (iOnCastError != null) {
                    iOnCastError.onError(10401, 91, formatMsg);
                }
            }
        }
    }

    @JvmStatic
    public static final void updateCastUrlAndPlay(String str, Long l, Long l2) {
        long jLongValue;
        if (str != null && str.length() != 0 && mCastInfo != null) {
            long jLongValue2 = 0;
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = 0;
            }
            if (l2 != null) {
                jLongValue2 = l2.longValue();
            }
            CastInfo.Builder builderClone2Builder = CastInfo.Companion.clone2Builder(mCastInfo);
            builderClone2Builder.setVideoUrl(str);
            builderClone2Builder.setStartCastProgress(jLongValue);
            builderClone2Builder.setTotalDuration(jLongValue2);
            updateCastInfo$default(INSTANCE, builderClone2Builder.build(), false, 2, null);
            play();
        }
    }

    @JvmStatic
    public static final void showCastDeviceDialog(BdpAppContext bdpContext, boolean z, CastInfo.Builder castInfoBuilder) {
        Intrinsics.checkNotNullParameter(bdpContext, "bdpContext");
        Intrinsics.checkNotNullParameter(castInfoBuilder, "castInfoBuilder");
        showCastDeviceDialog(bdpContext, z, castInfoBuilder, false, null, null, null);
    }

    private final void play(ServiceInfo serviceInfo, String str, int i, boolean z) throws JSONException {
        PlayerInfo playerInfo = new PlayerInfo();
        playerInfo.setServiceInfo(serviceInfo);
        playerInfo.setUrl(str);
        playerInfo.setType(i);
        PlayerController playerController = mPlayerController;
        if (playerController != null) {
            playerController.play(playerInfo);
        }
    }

    @JvmStatic
    public static final void showCastDeviceDialog(BdpAppContext bdpContext, boolean z, CastInfo.Builder castInfoBuilder, boolean z2) {
        Intrinsics.checkNotNullParameter(bdpContext, "bdpContext");
        Intrinsics.checkNotNullParameter(castInfoBuilder, "castInfoBuilder");
        showCastDeviceDialog(bdpContext, z, castInfoBuilder, z2, null, null, null);
    }

    public static /* synthetic */ void updateCastInfo$default(ByteCastSourceManager byteCastSourceManager, CastInfo castInfo, boolean z, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        byteCastSourceManager.updateCastInfo(castInfo, z);
    }

    @JvmStatic
    public static final void showCastDeviceDialog(BdpAppContext bdpContext, boolean z, CastInfo.Builder castInfoBuilder, boolean z2, IOnCastDevicesDialogStateChangedListener iOnCastDevicesDialogStateChangedListener) {
        Intrinsics.checkNotNullParameter(bdpContext, "bdpContext");
        Intrinsics.checkNotNullParameter(castInfoBuilder, "castInfoBuilder");
        showCastDeviceDialog(bdpContext, z, castInfoBuilder, z2, iOnCastDevicesDialogStateChangedListener, null, null);
    }

    @JvmStatic
    public static final void showCastDeviceDialog(BdpAppContext bdpContext, boolean z, CastInfo.Builder castInfoBuilder, boolean z2, IOnCastDevicesDialogStateChangedListener iOnCastDevicesDialogStateChangedListener, IOnCastError iOnCastError) {
        Intrinsics.checkNotNullParameter(bdpContext, "bdpContext");
        Intrinsics.checkNotNullParameter(castInfoBuilder, "castInfoBuilder");
        showCastDeviceDialog(bdpContext, z, castInfoBuilder, z2, iOnCastDevicesDialogStateChangedListener, iOnCastError, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0044  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void showCastDeviceDialog(com.bytedance.bdp.appbase.context.BdpAppContext r8, boolean r9, com.tt.miniapp.cast.CastInfo.Builder r10, boolean r11, com.tt.miniapp.cast.IOnCastDevicesDialogStateChangedListener r12, com.tt.miniapp.cast.IOnCastError r13, com.tt.miniapp.cast.IOnCastConnectionStatusChanged r14) {
        /*
            java.lang.String r0 = "bdpContext"
            r7 = r8
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "castInfoBuilder"
            r4 = r10
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            android.app.Activity r8 = r7.getCurrentActivity()
            if (r8 != 0) goto L13
            return
        L13:
            r5 = r13
            addOnCastErrorListener(r5)
            boolean r0 = com.tt.miniapp.cast.ByteCastSourceManager.mHasBound
            if (r0 == 0) goto L1e
            deInitSdk()
        L1e:
            com.tt.miniapp.cast.ByteCastSourceManager r0 = com.tt.miniapp.cast.ByteCastSourceManager.INSTANCE
            r0.initSdk(r7)
            int r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation(r8)
            r1 = 0
            if (r2 == 0) goto L30
            r0 = 1
            if (r2 == r0) goto L44
            switch(r2) {
                case 7: goto L44;
                case 8: goto L30;
                case 9: goto L44;
                default: goto L30;
            }
        L30:
            com.tt.miniapp.cast.CastDevicesDialog r0 = new com.tt.miniapp.cast.CastDevicesDialog
            r0.<init>(r8, r1, r11)
            com.tt.miniapp.cast.ByteCastSourceManager$showCastDeviceDialog$1 r1 = new com.tt.miniapp.cast.ByteCastSourceManager$showCastDeviceDialog$1
            r3 = r14
            r2 = r12
            r6 = r9
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)
            r0.setOnCastDialogStateChangeListener(r1)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(r0)
            return
        L44:
            r1 = 1
            goto L30
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.cast.ByteCastSourceManager.showCastDeviceDialog(com.bytedance.bdp.appbase.context.BdpAppContext, boolean, com.tt.miniapp.cast.CastInfo$Builder, boolean, com.tt.miniapp.cast.IOnCastDevicesDialogStateChangedListener, com.tt.miniapp.cast.IOnCastError, com.tt.miniapp.cast.IOnCastConnectionStatusChanged):void");
    }
}
