package com.tt.miniapp.video.base;

import X.C469020IKr;
import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.SurfaceTexture;
import android.os.Bundle;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Log;
import android.view.Surface;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import com.bytedance.bdp.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.service.protocol.forebackground.ForeBackgroundService;
import com.bytedance.bdp.appbase.service.protocol.media.MediaService;
import com.bytedance.bdp.appbase.service.protocol.media.entity.BDPAudioFocusRequest;
import com.bytedance.bdp.appbase.strategy.sensitive.NetInfoCollector;
import com.bytedance.bdp.appbase.ui.contextservice.BasicUiService;
import com.bytedance.bdp.appbase.util.ResUtils;
import com.bytedance.bdp.bdpbase.event.BdpPreloadTimelineUtil;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.ToastUtils;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.texturerender.VideoSurface;
import com.ss.ttm.player.PlaybackParams;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.SeekCompletionListener;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.VideoEngineCallback;
import com.ss.ttvideoengine.VideoEngineInfoListener;
import com.ss.ttvideoengine.VideoEngineInfos;
import com.ss.ttvideoengine.VideoInfoListener;
import com.ss.ttvideoengine.log.IVideoEventLogger;
import com.ss.ttvideoengine.model.VideoInfo;
import com.ss.ttvideoengine.model.VideoModel;
import com.ss.ttvideoengine.model.VideoRef;
import com.ss.ttvideoengine.utils.Error;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import com.ss.ttvideoengine.utils.TTVideoEngineLogListener;
import com.tt.miniapp.ad.context.AdContextService;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.cast.ByteCastSourceManager;
import com.tt.miniapp.component.nativeview.api.DefinitionEntity;
import com.tt.miniapp.component.nativeview.api.VideoModelWrap;
import com.tt.miniapp.component.nativeview.video.InsertVideoPlayerApiHandler;
import com.tt.miniapp.component.nativeview.video.VideoEvents;
import com.tt.miniapp.component.nativeview.video.VideoPlaybackRateInfo;
import com.tt.miniapp.report.pagetimeline.PageTimeline;
import com.tt.miniapp.report.pagetimeline.compoment.events.TEVideoCreateVideoEngineResult;
import com.tt.miniapp.report.pagetimeline.compoment.events.TEVideoCreateVideoEngineStart;
import com.tt.miniapp.report.pagetimeline.compoment.events.TEVideoOnPrepared;
import com.tt.miniapp.report.pagetimeline.compoment.events.TEVideoOnRenderStart;
import com.tt.miniapp.service.audiocross.BdpAudioCrossConfig;
import com.tt.miniapp.settings.data.MiniAppSettingsHelper;
import com.tt.miniapp.settings.data.SettingsDAO;
import com.tt.miniapp.settings.keys.Settings;
import com.tt.miniapp.util.WeakHandler;
import com.tt.miniapp.video.adapter.BVideoEngineListener;
import com.tt.miniapp.video.console.VideoConsole;
import com.tt.miniapp.video.event.IVideoEventUploader;
import com.tt.miniapp.video.event.TTVideoEngineEventReporter;
import com.tt.miniapp.video.event.VideoErrorCode2;
import com.tt.miniapp.video.mdl.TTVideoMDL;
import com.tt.miniapp.video.optimize.TTVideoOptimizeLogic;
import com.tt.miniapp.video.plugin.base.BaseVideoPluginHost;
import com.tt.miniapp.video.plugin.base.IVideoPluginEvent;
import com.tt.miniapp.video.plugin.event.VideoCommonEvent;
import com.tt.miniapp.video.plugin.feature.debug.VideoDebugPlugin;
import com.tt.miniapp.video.plugin.feature.toolbar.v2.VideoResolutionHelper;
import com.tt.miniapp.video.precreate.TTVideoPreCreateSurface;
import com.tt.miniapp.video.prerender.TTVideoPrerender;
import com.tt.miniapp.video.prerender.TTVideoPrerenderConfig;
import com.tt.miniapp.video.prerender.TTVideoPrerenderHistory;
import com.tt.miniapp.video.report.VideoReportLogic;
import com.tt.miniapp.video.report.VideoReporter;
import com.tt.miniapp.video.sr.VideoSrHandler;
import com.tt.miniapp.video.strategy.VideoStrategyCenter;
import com.tt.miniapp.video.strategy.module.impl.VideoSrStrategyModule;
import com.tt.miniapp.video.transaction.SingleTransactionManager;
import com.tt.miniapp.video.utils.VideoLogger;
import com.tt.miniapp.video.view.CoreVideoView;
import com.tt.miniapp.video.view.IVideoViewCallback;
import com.tt.miniapp.view.webcore.ComponentConfig;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Pair;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes43.dex */
public abstract class TTBaseVideoController extends BaseVideoPluginHost implements ITTVideoController, BVideoEngineListener, WeakHandler.IHandler, IVideoViewCallback, BDPAudioFocusRequest.OnAudioFocusChangedListener, VideoInfoListener {
    public static boolean sEnableSmartSeek;
    public boolean createFromPrerenderForScreen;
    public boolean hasRenderStarted;
    public boolean isAdComponent;
    public final MiniAppContext mAppContext;
    public BDPAudioFocusRequest mAudioRequest;
    public int mCurrent;
    public int mDuration;
    public VideoModel mEngineFetchedVideoModel;
    public final IVideoEventUploader mEventUploader;
    public boolean mExecutingActions;
    public WeakHandler mHandler;
    public boolean mIsComplete;
    public boolean mKeepFullScreen;
    public int mLoadState;
    public MediaService mMediaServiceInterface;
    public boolean mNeedAutoPause;
    public boolean mPausedByAudioFocusLoss;
    public boolean mPausedByDurationLimit;
    public LinkedList<Runnable> mPendingActions;
    public VideoEvents.OnVideoLogicEvent.Action mPendingSeekAction;
    public int mPlayTimes;
    public VideoModelWrap mPlayerEntity;
    public String mPlayingVideoUrl;
    public boolean mPreparedState;
    public final BroadcastReceiver mReceiver;
    public final SeekCompletionListener mSeekCompletionListener;
    public boolean mSeekToCompleteWhenPause;
    public VideoModelWrap mShowStateEntity;
    public final VideoSrHandler mSrHandler;
    public SurfaceTexture mSurface;
    public Surface mSurfaceCache;
    public final VideoConsole mVideoConsole;
    public TTVideoEngine mVideoEngine;
    public boolean mVideoEngineChanged;
    public SurfaceTexture mVideoEngineSurface;
    public final VideoReportLogic mVideoReportLogic;
    public boolean mVideoStateBugfix;
    public CoreVideoView mVideoView;
    public String TAG = "TTBaseVideoController";
    public PlaybackParams mPlaybackParams = new PlaybackParams();
    public boolean mLastPlayCallIsPause = false;
    public boolean mShouldShowPosterWhenPrepare = false;
    public int mSeekTime = -1;
    public int mPendingSeekToPositionForRetry = -1;
    public int mPendingSeekToPositionBeforeRender = -1;
    public boolean mIsSurfaceValid = false;
    public boolean mUsePreCreateSurface = false;
    public boolean mHasSetDisplay = false;
    public boolean mIsMute = false;
    public boolean mIsLooping = false;
    public boolean mIsPrepared = false;
    public int mActualViewWidth = 0;
    public int mActualViewHeight = 0;
    public int mActualNum = 1;
    public int mActualDen = 1;

    public abstract IVideoEventUploader createEventUploader(MiniAppContext miniAppContext);

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final /* synthetic */ String getEncryptedLocalTime() {
        return VideoEngineCallback.CC.$default$getEncryptedLocalTime(this);
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final /* synthetic */ void onABRPredictBitrate(int i, int i2) {
        VideoEngineCallback.CC.$default$onABRPredictBitrate(this, i, i2);
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final /* synthetic */ void onBufferEnd(int i) {
        VideoEngineCallback.CC.$default$onBufferEnd(this, i);
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final /* synthetic */ void onCurrentPlaybackTimeUpdate(TTVideoEngine tTVideoEngine, int i) {
        VideoEngineCallback.CC.$default$onCurrentPlaybackTimeUpdate(this, tTVideoEngine, i);
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final /* synthetic */ void onFirstAVSyncFrame(TTVideoEngine tTVideoEngine) {
        VideoEngineCallback.CC.$default$onFirstAVSyncFrame(this, tTVideoEngine);
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final /* synthetic */ void onFirstFrameAfterSurfaceChanged(TTVideoEngine tTVideoEngine) {
        VideoEngineCallback.CC.$default$onFirstFrameAfterSurfaceChanged(this, tTVideoEngine);
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final /* synthetic */ void onFrameAboutToBeRendered(TTVideoEngine tTVideoEngine, int i, long j, long j2, Map map) {
        VideoEngineCallback.CC.$default$onFrameAboutToBeRendered(this, tTVideoEngine, i, j, j2, map);
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final /* synthetic */ void onFrameDraw(int i, Map map) {
        VideoEngineCallback.CC.$default$onFrameDraw(this, i, map);
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final /* synthetic */ void onInfoIdChanged(int i) {
        VideoEngineCallback.CC.$default$onInfoIdChanged(this, i);
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final /* synthetic */ void onReadyForDisplay(TTVideoEngine tTVideoEngine) {
        VideoEngineCallback.CC.$default$onReadyForDisplay(this, tTVideoEngine);
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final /* synthetic */ void onRefreshSurface(TTVideoEngine tTVideoEngine) {
        VideoEngineCallback.CC.$default$onRefreshSurface(this, tTVideoEngine);
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final /* synthetic */ int onSetSurface(TTVideoEngine tTVideoEngine, VideoSurface videoSurface, Surface surface) {
        return VideoEngineCallback.CC.$default$onSetSurface(this, tTVideoEngine, videoSurface, surface);
    }

    @Override // com.tt.miniapp.video.adapter.BVideoEngineListener, com.ss.ttvideoengine.VideoEngineCallback
    public void onStreamChanged(TTVideoEngine tTVideoEngine, int i) {
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final /* synthetic */ void onVideoEngineAutoReleased(TTVideoEngine tTVideoEngine, int i) {
        VideoEngineCallback.CC.$default$onVideoEngineAutoReleased(this, tTVideoEngine, i);
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final /* synthetic */ void onVideoSecondFrame(TTVideoEngine tTVideoEngine) {
        VideoEngineCallback.CC.$default$onVideoSecondFrame(this, tTVideoEngine);
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final /* synthetic */ void onVideoStreamBitrateChanged(Resolution resolution, int i) {
        VideoEngineCallback.CC.$default$onVideoStreamBitrateChanged(this, resolution, i);
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public final /* synthetic */ void onVideoURLRouteFailed(Error error, String str) {
        VideoEngineCallback.CC.$default$onVideoURLRouteFailed(this, error, str);
    }

    public MiniAppContext getAppContext() {
        return this.mAppContext;
    }

    @Override // com.tt.miniapp.video.base.ITTVideoController
    public int getCurrentPosition() {
        return this.mCurrent;
    }

    @Override // com.tt.miniapp.video.base.ITTVideoController
    public int getDuration() {
        return this.mDuration;
    }

    public VideoModel getEngineFetchedVideoModel() {
        return this.mEngineFetchedVideoModel;
    }

    public VideoModelWrap getShowStateEntity() {
        return this.mShowStateEntity;
    }

    public int getVideoHeight() {
        return this.mActualViewHeight;
    }

    public VideoReportLogic getVideoReporter() {
        return this.mVideoReportLogic;
    }

    @Override // com.tt.miniapp.video.base.ITTVideoController
    public CoreVideoView getVideoView() {
        return this.mVideoView;
    }

    public int getVideoWidth() {
        return this.mActualViewWidth;
    }

    public boolean hasRenderStart() {
        return this.hasRenderStarted;
    }

    public boolean isComplete() {
        return this.mIsComplete;
    }

    public boolean isKeepFullScreen() {
        return this.mKeepFullScreen;
    }

    public boolean isNeedAutoPause() {
        return this.mNeedAutoPause;
    }

    @Override // com.tt.miniapp.video.base.ITTVideoController
    public boolean isVideoLooping() {
        return this.mIsLooping;
    }

    @Override // com.tt.miniapp.video.base.ITTVideoController
    public boolean isVideoPausedByAudioFocus() {
        return this.mPausedByAudioFocusLoss;
    }

    @Override // com.tt.miniapp.video.base.ITTVideoController
    public boolean usePreCreateSurface() {
        return this.mUsePreCreateSurface;
    }

    public static class ResolutionEntity {
        public Resolution defaultResolution;
        public boolean isSet;
        public VideoResolutionHelper.ResolutionInfo[] supportResolutions;

        public ResolutionEntity() {
        }
    }

    public String getConsoleMsg() {
        return this.mVideoConsole.toString();
    }

    @Override // com.tt.miniapp.video.base.ITTVideoController
    public boolean hasSurface() {
        if (this.mSurface != null) {
            return true;
        }
        return false;
    }

    public boolean isMute() {
        return this.mVideoEngine.isMute();
    }

    @Override // com.tt.miniapp.video.base.ITTVideoController
    public boolean isVideoReleased() {
        if (this.mVideoEngine == null) {
            return true;
        }
        return false;
    }

    public void onBufferStart() {
        this.mVideoConsole.setStatus("onBufferStart");
    }

    public void reportCastStart() {
        this.mVideoReportLogic.recordVideoCasting(this.mPlayerEntity);
    }

    public void restoreFromRoundRect() {
        CoreVideoView coreVideoView = this.mVideoView;
        if (coreVideoView != null) {
            coreVideoView.restoreFromRoundRect();
        }
    }

    public boolean supportSuperResolution() {
        return this.mSrHandler.isSupportVideoSr();
    }

    private void clearPendingActions() {
        LinkedList<Runnable> linkedList = this.mPendingActions;
        if (linkedList != null && !linkedList.isEmpty()) {
            this.mPendingActions.clear();
        }
    }

    private void replayVideo() throws JSONException {
        this.mCurrent = 0;
        VideoModelWrap videoModelWrap = this.mPlayerEntity;
        if (videoModelWrap != null) {
            videoModelWrap.needSkipPosterOnceForLoop = true;
            play(this.mPlayerEntity, true, false, true);
        }
    }

    public boolean enableSuperResolution() {
        VideoModelWrap videoModelWrap = this.mPlayerEntity;
        if (videoModelWrap != null && videoModelWrap.enableSuperResolution) {
            return true;
        }
        return false;
    }

    public AdContextService getAdContextService() {
        return (AdContextService) getAppContext().getService(AdContextService.class);
    }

    public float getFps() {
        TTVideoEngine tTVideoEngine = this.mVideoEngine;
        if (tTVideoEngine == null) {
            return 0.0f;
        }
        return tTVideoEngine.getFloatOption(70);
    }

    @Override // com.tt.miniapp.video.base.ITTVideoController
    public int getPlayDuration() {
        TTVideoEngine tTVideoEngine = this.mVideoEngine;
        if (tTVideoEngine != null) {
            return tTVideoEngine.getWatchedDuration();
        }
        return 0;
    }

    public boolean isAutoPlay() {
        VideoModelWrap videoModelWrap = this.mPlayerEntity;
        if (videoModelWrap != null && videoModelWrap.autoplay) {
            return true;
        }
        return false;
    }

    @Override // com.tt.miniapp.video.base.ITTVideoController
    public boolean isFullScreen() {
        return getVideoView().isFullScreen();
    }

    public boolean isShouldPlay() {
        TTVideoEngine tTVideoEngine = this.mVideoEngine;
        if (tTVideoEngine != null && tTVideoEngine.isShouldPlay()) {
            return true;
        }
        return false;
    }

    public void pauseProgressUpdate() {
        WeakHandler weakHandler = this.mHandler;
        if (weakHandler != null) {
            QmiHandler.removeMessages2(weakHandler, 101);
        }
    }

    public void resumeOtherMusicPlayer() {
        if (!needTrackAudioFocus()) {
            return;
        }
        this.mMediaServiceInterface.abandonAudioFocus(this.mAudioRequest);
    }

    private boolean blockNonSourceOrNot() {
        if (SettingsDAO.getJSONObject(this.mAppContext.getApplicationContext(), Settings.BDP_VIDEO_CONFIG).optInt("enable_block_non_source", 1) == 1) {
            return true;
        }
        return false;
    }

    private void clearResolution() {
        VideoModelWrap videoModelWrap = this.mPlayerEntity;
        if (videoModelWrap != null) {
            videoModelWrap.currentResolution = null;
        }
        notifyVideoPluginEvent(new VideoCommonEvent(702, null));
    }

    private boolean printIpAddress() {
        if (SettingsDAO.getJSONObject(this.mAppContext.getApplicationContext(), Settings.BDP_VIDEO_CONFIG).optInt("enable_print_ip_address", 1) == 1) {
            return true;
        }
        return false;
    }

    @Override // com.tt.miniapp.video.base.ITTVideoController
    public void changeResolution() throws JSONException {
        BdpLogger.i(this.TAG, "changeResolution");
        int i = this.mCurrent;
        if (i > 0) {
            this.mPendingSeekToPositionForRetry = i;
        }
        if (this.mPlayerEntity != null) {
            play(this.mPlayerEntity, true, true, false);
        }
    }

    @Override // com.tt.miniapp.video.base.ITTVideoController
    public String getVideoFormat() {
        TTVideoEngine tTVideoEngine = this.mVideoEngine;
        if (tTVideoEngine != null) {
            int intOption = tTVideoEngine.getIntOption(45);
            if (intOption != 0) {
                if (intOption != 1) {
                    return String.valueOf(intOption);
                }
                return "bytevc1";
            }
            return "h264";
        }
        return null;
    }

    public int innerGetDuration() {
        int i;
        int i2;
        VideoModelWrap videoModelWrap = this.mPlayerEntity;
        int duration = 0;
        if (videoModelWrap != null && videoModelWrap.hasDurationLimit && (i2 = videoModelWrap.durationLimit) != 0) {
            i = i2 * 1000;
        } else {
            i = 0;
        }
        TTVideoEngine tTVideoEngine = this.mVideoEngine;
        if (tTVideoEngine != null) {
            duration = tTVideoEngine.getDuration();
        }
        if (i > 0 && i <= duration) {
            return i;
        }
        return duration;
    }

    public boolean isMediaKeepFullScreen() {
        MediaService mediaService = (MediaService) this.mAppContext.getService(MediaService.class);
        if (mediaService.isGlobalFullScreen() && mediaService.isKeepFullScreenWhenRemoveVideo()) {
            return true;
        }
        return false;
    }

    @Override // com.tt.miniapp.video.base.ITTVideoController
    public boolean isVideoPaused() {
        TTVideoEngine tTVideoEngine = this.mVideoEngine;
        if (tTVideoEngine == null) {
            return false;
        }
        if ((!this.mVideoStateBugfix && !tTVideoEngine.isStarted()) || this.mVideoEngine.getPlaybackState() != 2) {
            return false;
        }
        return true;
    }

    @Override // com.tt.miniapp.video.base.ITTVideoController
    public boolean isVideoPlaybackCompleted() {
        TTVideoEngine tTVideoEngine = this.mVideoEngine;
        if (tTVideoEngine != null && tTVideoEngine.getPlaybackState() == 0 && this.mIsComplete) {
            return true;
        }
        return false;
    }

    @Override // com.tt.miniapp.video.base.ITTVideoController
    public boolean isVideoPlaying() {
        TTVideoEngine tTVideoEngine = this.mVideoEngine;
        if (tTVideoEngine == null) {
            return false;
        }
        if ((!this.mVideoStateBugfix && !tTVideoEngine.isStarted()) || this.mVideoEngine.getPlaybackState() != 1) {
            return false;
        }
        return true;
    }

    @Override // com.tt.miniapp.video.base.ITTVideoController
    public boolean isVideoStarted() {
        TTVideoEngine tTVideoEngine = this.mVideoEngine;
        if (tTVideoEngine == null || !tTVideoEngine.isStarted() || this.mVideoEngine.getPlaybackState() == 0 || this.mVideoEngine.getPlaybackState() == 3) {
            return false;
        }
        return true;
    }

    public boolean needTrackAudioFocus() {
        if (this.isAdComponent && BdpAudioCrossConfig.INSTANCE.enableMpIdAdOpt(this.mAppContext.getAppInfo().getAppId())) {
            return false;
        }
        return true;
    }

    public void onBufferEnd() {
        VideoLogger.i(this.TAG, "[PlayerCB] onBufferEnd");
        this.mVideoConsole.setStatus("onBufferEnd");
        this.mVideoReportLogic.recordVideoStuckEnd(this.mPlayerEntity);
    }

    public void reattachSurface() {
        if (getVideoView() != null) {
            getVideoView().setSurfaceViewVisible(8);
            getVideoView().setSurfaceViewVisible(0);
        }
    }

    public void reportLeave() {
        VideoReportLogic videoReportLogic = this.mVideoReportLogic;
        VideoReportLogic.EnumStatus enumStatus = VideoReportLogic.EnumStatus.LEAVE;
        videoReportLogic.recordVideoInitialResult(enumStatus);
        this.mVideoReportLogic.recordVideoSeekResult(enumStatus);
        this.mVideoReportLogic.recordVideoStuckEnd(this.mPlayerEntity);
        TTVideoPrerender.INSTANCE.setCurrentPlayerStarting(false);
    }

    public void resumeProgressUpdate() {
        WeakHandler weakHandler = this.mHandler;
        if (weakHandler != null && !QmiHandler.hasMessages2(weakHandler, 101)) {
            this.mHandler.sendEmptyMessage(101);
        }
    }

    @Override // com.tt.miniapp.video.base.ITTVideoController
    public void retry() throws JSONException {
        BdpLogger.i(this.TAG, "retry play");
        int i = this.mCurrent;
        if (i > 0) {
            this.mPendingSeekToPositionForRetry = i;
        }
        if (this.mPlayerEntity != null) {
            play(this.mPlayerEntity, true, false, false);
        }
    }

    public boolean useVideoHardDecode() {
        if (SettingsDAO.getJSONObject(this.mAppContext.getApplicationContext(), Settings.BDP_VIDEO_CONFIG).optInt("enable_hardware_decode", 1) == 1) {
            return true;
        }
        return false;
    }

    public static boolean enablePreferNearestSample() {
        JSONObject settingJson = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("bdp_video_stuck");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enablePreferNearestSample ");
        sb.append(settingJson);
        BdpLogger.i("TTBaseVideoController", StringBuilderCache.release(sb));
        if (settingJson != null && settingJson.optInt("enable_prefer_nearest_sample") == 1) {
            return true;
        }
        return false;
    }

    private void execPendingActions() {
        LinkedList<Runnable> linkedList;
        if (!this.mExecutingActions && (linkedList = this.mPendingActions) != null && !linkedList.isEmpty()) {
            this.mExecutingActions = true;
            LinkedList linkedList2 = new LinkedList(this.mPendingActions);
            while (true) {
                Runnable runnable = (Runnable) linkedList2.poll();
                if (runnable != null) {
                    runnable.run();
                } else {
                    this.mPendingActions.clear();
                    this.mExecutingActions = false;
                    return;
                }
            }
        }
    }

    public static int getCacheSize() {
        JSONObject settingJson = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("miniapp_video_config");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getCacheSize ");
        sb.append(settingJson);
        BdpLogger.i("TTBaseVideoController", StringBuilderCache.release(sb));
        if (settingJson == null) {
            return -1;
        }
        return settingJson.optInt("player_option_cache", -1);
    }

    private void initmAudioRequestShareMode() {
        BDPAudioFocusRequest.ShareMode shareModeConvertToShareMode = BDPAudioFocusRequest.Companion.convertToShareMode(this.mPlayerEntity.shareMode);
        if (shareModeConvertToShareMode != BDPAudioFocusRequest.ShareMode.DEFAULT && BdpAudioCrossConfig.INSTANCE.shareModeEffect(getContext())) {
            this.mAudioRequest = new BDPAudioFocusRequest(BDPAudioFocusRequest.FocusType.GAIN_TRANSIENT, BDPAudioFocusRequest.Usage.USAGE_MEDIA, shareModeConvertToShareMode, this);
        }
    }

    @Override // com.tt.miniapp.video.base.ITTVideoController
    public VideoReportLogic.VideoFormat getContainerFormat() {
        C469020IKr videoFormatInfo;
        VideoReportLogic.VideoFormat videoFormat = VideoReportLogic.VideoFormat.OTHER;
        TTVideoEngine tTVideoEngine = this.mVideoEngine;
        if (tTVideoEngine != null && (videoFormatInfo = tTVideoEngine.getVideoFormatInfo()) != null) {
            String str = videoFormatInfo.LIZ;
            VideoReportLogic.Companion companion = VideoReportLogic.Companion;
            if (companion.getMp4FormatDecoder().equals(str)) {
                return VideoReportLogic.VideoFormat.MP4;
            }
            if (!companion.getM3u8FormatDecoder().equals(str)) {
                return videoFormat;
            }
            return VideoReportLogic.VideoFormat.M3U8;
        }
        return videoFormat;
    }

    public boolean isLocalVideoOK() {
        String str;
        VideoModelWrap videoModelWrap = this.mPlayerEntity;
        if (videoModelWrap != null && !TextUtils.isEmpty(videoModelWrap.src)) {
            str = this.mPlayerEntity.src;
        } else {
            str = null;
        }
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        File file = new File(str);
        if (file.exists() && file.canRead()) {
            return true;
        }
        return false;
    }

    public void pauseOtherMusicPlayer() {
        this.mPausedByAudioFocusLoss = false;
        if (((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication() == null || !needTrackAudioFocus()) {
            return;
        }
        BdpLogger.i(this.TAG, "acquire audio focus, result: ", this.mMediaServiceInterface.acquireAudioFocus(this.mAudioRequest));
    }

    @Override // com.tt.miniapp.video.view.IVideoViewCallback
    public void textureViewPreDestroyed() {
        VideoLogger.i(this.TAG, "[ComponentCB] textureViewPreDestroyed, engine:", this.mVideoEngine, "surface:", this.mSurface);
        this.mIsSurfaceValid = false;
        this.mSurface = null;
        TTVideoEngine tTVideoEngine = this.mVideoEngine;
        if (tTVideoEngine == null) {
            return;
        }
        this.mVideoEngineSurface = null;
        tTVideoEngine.setSurface(null);
    }

    private boolean isVideoSourceEmpty() {
        JSONArray jSONArray;
        VideoModelWrap videoModelWrap = this.mPlayerEntity;
        if (videoModelWrap == null) {
            return true;
        }
        if (TextUtils.isEmpty(videoModelWrap.src) && TextUtils.isEmpty(this.mPlayerEntity.xToutiaoVid) && TextUtils.isEmpty(this.mPlayerEntity.xToutiaoEncryptToken) && TextUtils.isEmpty(this.mPlayerEntity.xToutiaoToken) && TextUtils.isEmpty(this.mPlayerEntity.xToutiaoAuthToken) && TextUtils.isEmpty(this.mPlayerEntity.xToutiaoFetcher) && TextUtils.isEmpty(this.mPlayerEntity.xToutiaoVideoModel)) {
            DefinitionEntity definitionEntity = this.mPlayerEntity.definition;
            if (definitionEntity == null || ((jSONArray = definitionEntity.list) != null && jSONArray.length() == 0)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.tt.miniapp.video.base.ITTVideoController
    public void releaseMedia() {
        BdpLogger.i(this.TAG, "releaseMedia");
        VideoModelWrap videoModelWrap = this.mPlayerEntity;
        if (videoModelWrap != null) {
            String str = NetInfoCollector.LIZ;
            NetInfoCollector.LIZ(NetInfoCollector.NetType.VIDEO, videoModelWrap.src, String.valueOf(this.mDuration));
        }
        TTVideoEngine tTVideoEngine = this.mVideoEngine;
        if (tTVideoEngine != null) {
            tTVideoEngine.releaseAsync();
            this.mVideoEngine = null;
            this.mVideoEngineChanged = true;
        }
        resumeOtherMusicPlayer();
        clearPendingActions();
        pauseProgressUpdate();
        reportLeave();
        this.mIsComplete = false;
        this.mPausedByAudioFocusLoss = false;
        this.mPendingSeekToPositionForRetry = -1;
        this.mPendingSeekToPositionBeforeRender = -1;
        this.mPlayerEntity = null;
        this.mPlayTimes = 0;
        LocalBroadcastManager.getInstance(this.mAppContext.getApplicationContext()).unregisterReceiver(this.mReceiver);
    }

    public void createVideoEngine() {
        String str;
        MiniAppContext miniAppContext;
        String curRouteId;
        String str2;
        Surface surface;
        MiniAppContext miniAppContext2;
        String curRouteId2;
        final VideoModelWrap videoModelWrap = this.mPlayerEntity;
        VideoLogger.i(this.TAG, "[CreateVideoEngine] video engine:", this.mVideoEngine, "surfaceTexture:", this.mSurface, "surface:", this.mSurfaceCache);
        if (this.mVideoEngine != null) {
            clearPendingActions();
            if (!ComponentConfig.Companion.getRollbackVideoSurfaceFix()) {
                this.mVideoEngine.setSurface(null);
            }
            this.mVideoEngine.releaseAsync();
        }
        if (this.mVideoEngine != null) {
            this.mVideoEngineChanged = true;
        }
        if (videoModelWrap != null) {
            str = videoModelWrap.videoId;
        } else {
            str = null;
        }
        if (this.mPlayerEntity != null && (miniAppContext2 = this.mAppContext) != null && miniAppContext2.getService(PageTimeline.class) != null) {
            PageTimeline pageTimeline = (PageTimeline) this.mAppContext.getService(PageTimeline.class);
            String str3 = videoModelWrap.routeId;
            if (str3 != null && !str3.isEmpty()) {
                curRouteId2 = videoModelWrap.routeId;
            } else {
                curRouteId2 = ((PageTimeline) this.mAppContext.getService(PageTimeline.class)).getCurRouteId();
            }
            pageTimeline.collectCompInfo(new TEVideoCreateVideoEngineStart(curRouteId2, this.mPlayerEntity), false);
        }
        Pair<TTVideoEngine, Boolean> pairCreateVideoEngineInternal = createVideoEngineInternal(getAppContext(), str, videoModelWrap);
        this.mVideoEngine = pairCreateVideoEngineInternal.getFirst();
        this.mPlayTimes = 0;
        ((VideoSrStrategyModule) VideoStrategyCenter.INSTANCE.getModule(VideoSrStrategyModule.class)).addVideoCount();
        if (enableMdlHls(this.mAppContext.getAppInfo().getAppId())) {
            this.mVideoEngine.setIntOption(803, 1);
        }
        TTVideoEngineLog.turnOn(1, 1);
        this.mVideoEngine.setIntOption(320, 1);
        if (!useVideoHardDecode()) {
            this.mVideoEngine.setIntOption(183, 0);
        }
        if (MiniAppSettingsHelper.getSettingsNonNull((Enum<?>[]) new Enum[]{Settings.BDP_VIDEO_PLAYER_SETTINGS}).optBoolean("enable_h266_decode_opt", true)) {
            this.mVideoEngine.setIntOption(591, 1);
        }
        this.mVideoEngine.setPlaybackParams(this.mPlaybackParams);
        if (this.mSurface != null) {
            if (!ComponentConfig.Companion.getRollbackVideoSurfaceFix() && (surface = this.mSurfaceCache) != null) {
                surface.release();
                this.mSurfaceCache = null;
            }
            setSurface(this.mSurface);
        }
        this.mEngineFetchedVideoModel = null;
        this.mVideoEngine.setVideoEngineCallback(this);
        this.mVideoEngine.setVideoInfoListener(this);
        this.mVideoReportLogic.setVideoHash(this.mVideoEngine.hashCode());
        this.mVideoEngine.setVideoEngineInfoListener(new VideoEngineInfoListener() { // from class: com.tt.miniapp.video.base.TTBaseVideoController.8
            @Override // com.ss.ttvideoengine.VideoEngineInfoListener
            public void onVideoEngineInfos(VideoEngineInfos videoEngineInfos) {
                String str4;
                String str5;
                if (videoEngineInfos == null) {
                    return;
                }
                if (videoEngineInfos.getKey().equals("renderSeekComplete")) {
                    TTBaseVideoController.this.mVideoReportLogic.recordVideoSeekResult(VideoReportLogic.EnumStatus.SUCCESS);
                    if (DebugUtil.debug()) {
                        ToastUtils toastUtils = ToastUtils.INSTANCE;
                        Application applicationContext = TTBaseVideoController.this.getAppContext().getApplicationContext();
                        if (TTBaseVideoController.sEnableSmartSeek) {
                            str5 = "已完成智能seek";
                        } else {
                            str5 = "已完成精准seek";
                        }
                        toastUtils.showToast(applicationContext, str5, 0);
                    }
                }
                if (videoEngineInfos.getKey().equals("outsyncEndInfos") || videoEngineInfos.getKey().equals("noRenderStartInfos")) {
                    VideoLogger.e(TTBaseVideoController.this.TAG, videoModelWrap, "[onVideoEngineInfos] audio and video are out of sync, key:", videoEngineInfos.getKey());
                    TTBaseVideoController tTBaseVideoController = TTBaseVideoController.this;
                    tTBaseVideoController.mVideoReportLogic.recordVideoVolumePictureError(tTBaseVideoController.mPlayerEntity, videoEngineInfos);
                }
                if (videoEngineInfos.getKey().equals("mdlhitcachesize")) {
                    String usingMDLPlayTaskKey = videoEngineInfos.getUsingMDLPlayTaskKey();
                    long usingMDLHitCacheSize = videoEngineInfos.getUsingMDLHitCacheSize();
                    TTBaseVideoController.this.mVideoReportLogic.recordCacheSize(usingMDLHitCacheSize / 1024);
                    if (DebugUtil.isLocalTest()) {
                        TTBaseVideoController tTBaseVideoController2 = TTBaseVideoController.this;
                        if (usingMDLHitCacheSize > 0) {
                            str4 = "preloaded";
                        } else {
                            str4 = "no preload";
                        }
                        VideoDebugPlugin.notifyDebugInfoChanged(tTBaseVideoController2, 5, "preload_info", str4);
                        VideoDebugPlugin.notifyDebugInfoChanged(TTBaseVideoController.this, 5, "hit_cache_size(b)", String.valueOf(usingMDLHitCacheSize));
                    }
                    long cacheFileSize = TTVideoEngine.getCacheFileSize(usingMDLPlayTaskKey);
                    if (DebugUtil.DEBUGLOG) {
                        VideoLogger.d(TTBaseVideoController.this.TAG, "[OnVideoEngineInfos] hit cache, key:", usingMDLPlayTaskKey, ",size:", Long.valueOf(usingMDLHitCacheSize), ",cacheSize:", Long.valueOf(cacheFileSize));
                    }
                }
            }
        });
        if (DebugUtil.debug()) {
            TTVideoEngineLog.turnOn(1, 1);
        }
        if (this.mPlayerEntity != null && (miniAppContext = this.mAppContext) != null && miniAppContext.getService(PageTimeline.class) != null) {
            PageTimeline pageTimeline2 = (PageTimeline) this.mAppContext.getService(PageTimeline.class);
            String str4 = this.mPlayerEntity.routeId;
            if (str4 != null && !str4.isEmpty()) {
                curRouteId = this.mPlayerEntity.routeId;
            } else {
                curRouteId = ((PageTimeline) this.mAppContext.getService(PageTimeline.class)).getCurRouteId();
            }
            VideoModelWrap videoModelWrap2 = this.mPlayerEntity;
            boolean zBooleanValue = pairCreateVideoEngineInternal.getSecond().booleanValue();
            if (this.mVideoEngine == null) {
                str2 = "success";
            } else {
                str2 = "fail";
            }
            pageTimeline2.collectCompInfo(new TEVideoCreateVideoEngineResult(curRouteId, videoModelWrap2, zBooleanValue, str2), false);
        }
    }

    public void setKeepFullScreen(boolean z) {
        this.mKeepFullScreen = z;
    }

    @Override // com.tt.miniapp.video.base.ITTVideoController
    public void setLooping(boolean z) {
        this.mIsLooping = z;
    }

    @Override // com.tt.miniapp.video.base.ITTVideoController
    public void setUsePreCreateSurface(boolean z) {
        this.mUsePreCreateSurface = z;
    }

    /* loaded from: classes3.dex */
    public class StopLossBroadCaseReceiver extends BroadcastReceiver {
        public AsyncContext _async_context;

        public void com_tt_miniapp_video_base_TTBaseVideoController$StopLossBroadCaseReceiver_fork_by_transmit_onReceive(Context context, Intent intent) {
            com_tt_miniapp_video_base_TTBaseVideoController$StopLossBroadCaseReceiver_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(this, context, intent);
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
            try {
                com_tt_miniapp_video_base_TTBaseVideoController$StopLossBroadCaseReceiver_fork_by_transmit_onReceive(context, intent);
            } finally {
                CallbackContextCarrier.restore(zReplay);
            }
        }

        public StopLossBroadCaseReceiver() {
        }

        public void com_tt_miniapp_video_base_TTBaseVideoController$StopLossBroadCaseReceiver__onReceive$___twin___(Context context, Intent intent) {
            if (intent != null && TextUtils.equals(intent.getAction(), "action_stop_loss") && intent.getBooleanExtra("stop", false) && TextUtils.equals(intent.getPackage(), TTBaseVideoController.this.mAppContext.getApplicationContext().getPackageName())) {
                if (DebugUtil.DEBUGLOG) {
                    BdpLogger.d(TTBaseVideoController.this.TAG, "onReceive, stop loss, pause video");
                }
                TTBaseVideoController.this.pauseVideo(VideoEvents.OnVideoLogicEvent.Action.PAUSE_BY_BG_PLAY_CLOSE);
            }
        }

        public static void com_tt_miniapp_video_base_TTBaseVideoController$StopLossBroadCaseReceiver_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(StopLossBroadCaseReceiver stopLossBroadCaseReceiver, Context context, Intent intent) {
            AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
            LocationManagerLancet.dealWithLocationEnableChanged(intent);
            com_tt_miniapp_video_base_TTBaseVideoController$StopLossBroadCaseReceiver_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_onBroadcastReceiverReceive(stopLossBroadCaseReceiver, context, intent);
        }

        public static void com_tt_miniapp_video_base_TTBaseVideoController$StopLossBroadCaseReceiver_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_onBroadcastReceiverReceive(StopLossBroadCaseReceiver stopLossBroadCaseReceiver, Context context, Intent intent) {
            if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                PlayerJatoHelper.onReceiverReceive();
            }
            stopLossBroadCaseReceiver.com_tt_miniapp_video_base_TTBaseVideoController$StopLossBroadCaseReceiver__onReceive$___twin___(context, intent);
        }
    }

    public static void setVideoLayout(TTVideoEngine tTVideoEngine) {
        tTVideoEngine.setIntOption(4, 1);
    }

    private void startVideo(VideoEvents.OnVideoLogicEvent onVideoLogicEvent) {
        startVideo(true, onVideoLogicEvent);
    }

    @Override // com.tt.miniapp.video.base.ITTVideoController
    public void play(VideoModelWrap videoModelWrap) throws JSONException {
        play(videoModelWrap, false, false, false);
    }

    public void setRoundRect(float f) {
        CoreVideoView coreVideoView = this.mVideoView;
        if (coreVideoView != null) {
            coreVideoView.setRoundRect(f);
        }
    }

    @Override // com.tt.miniapp.video.base.ITTVideoController
    public void setVideoView(CoreVideoView coreVideoView) {
        this.mVideoView = coreVideoView;
        if (coreVideoView != null) {
            coreVideoView.setVideoViewCallback(this);
        }
    }

    @Override // com.tt.miniapp.video.base.ITTVideoController
    public void updateControlShowState(boolean z) {
        VideoModelWrap videoModelWrap = this.mPlayerEntity;
        if (videoModelWrap != null) {
            videoModelWrap.controls = z;
        }
    }

    public void execAction(Runnable runnable) {
        if (runnable == null) {
            return;
        }
        if (this.mIsSurfaceValid) {
            runnable.run();
        } else {
            enqueueAction(runnable);
        }
    }

    public void publishSeekCompleteEvent(long j) {
        getEventsSubscriber().onEvent(new VideoEvents.OnVideoSeekComplete(j));
    }

    public void reportCastError(int i) {
        this.mVideoReportLogic.recordVideoCastingError(this.mPlayerEntity, VideoErrorCode2.Companion.getNewErrorInfoByErrorCode(i));
    }

    @Override // com.tt.miniapp.video.base.ITTVideoController
    public void startVideo(VideoEvents.OnVideoLogicEvent.Action action) {
        startVideo(new VideoEvents.OnVideoLogicEvent(action));
    }

    private void enqueueAction(Runnable runnable) {
        if (this.mPendingActions == null) {
            this.mPendingActions = new LinkedList<>();
        }
        this.mPendingActions.offer(runnable);
    }

    public static boolean printTTVideoEngineLog(Context context) {
        if (SettingsDAO.getJSONObject(context, Settings.BDP_VIDEO_ENGINE_CONFIG).optInt("enable_print_log", 1) == 1) {
            return true;
        }
        return false;
    }

    public void applyTagPrefix(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("TTBaseVideoController");
        this.TAG = StringBuilderCache.release(sb);
        this.mVideoReportLogic.applyTagPrefix(str);
    }

    public void exitFullScreen(VideoEvents.OnVideoLogicEvent.Action action) {
        if (getVideoView() != null) {
            getEventsSubscriber().onEvent(new VideoEvents.OnVideoLogicEvent(action));
            getVideoView().exitFullScreen();
        }
    }

    public void onCompletion(TTVideoEngine tTVideoEngine) throws JSONException {
        VideoLogger.i(this.TAG, "[PlayerCB] onCompletion");
        if (this.mIsLooping) {
            if (this.mSeekToCompleteWhenPause) {
                this.mSeekToCompleteWhenPause = false;
                return;
            } else {
                replayVideo();
                return;
            }
        }
        this.mIsComplete = true;
    }

    public void onInit(VideoModelWrap videoModelWrap) {
        VideoReportLogic videoReporter = getVideoReporter();
        videoReporter.getNaVideoInfo().initialStartTs.compareAndSet(0L, System.currentTimeMillis());
        boolean z = videoModelWrap.isAdComponent;
        this.isAdComponent = z;
        videoReporter.setAdComponent(z);
    }

    public void setKeepScreenOn(boolean z) {
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d(this.TAG, "setKeepScreenOn");
        }
        if (getVideoView() != null) {
            getVideoView().keepScreenOn(z);
        }
    }

    @Override // com.tt.miniapp.video.base.ITTVideoController
    public void stopVideo(VideoEvents.OnVideoLogicEvent.Action action) {
        VideoModelWrap videoModelWrap = this.mPlayerEntity;
        if (videoModelWrap != null && ByteCastSourceManager.isCastReady(videoModelWrap.videoComponentId)) {
            ByteCastSourceManager.seekTo(0L);
        } else {
            stopVideo(new VideoEvents.OnVideoLogicEvent(action));
        }
    }

    private boolean needBlockPlay(VideoEvents.OnVideoLogicEvent onVideoLogicEvent) {
        if (((ForeBackgroundService) this.mAppContext.getService(ForeBackgroundService.class)).isBackground() && onVideoLogicEvent.getAction() != VideoEvents.OnVideoLogicEvent.Action.START_BY_FLOAT_WINDOW && onVideoLogicEvent.getAction() != VideoEvents.OnVideoLogicEvent.Action.START_BY_UI_CONTROLS_OR_GESTURE) {
            return true;
        }
        return false;
    }

    private void stopVideo(VideoEvents.OnVideoLogicEvent onVideoLogicEvent) {
        getEventsSubscriber().onEvent(onVideoLogicEvent);
        VideoLogger.i(this.TAG, "stop video");
        clearPendingActions();
        TTVideoEngine tTVideoEngine = this.mVideoEngine;
        if (tTVideoEngine != null) {
            tTVideoEngine.stop();
        }
        this.mVideoReportLogic.recordVideoInitialResult(VideoReportLogic.EnumStatus.STOP, (VideoErrorCode2.ErrorInfo) null);
        this.mVideoReportLogic.cancelVideoSeek();
        seekTo(0, Boolean.TRUE, VideoEvents.OnVideoLogicEvent.Action.SEEK_BY_STOP);
    }

    @Override // com.tt.miniapp.util.WeakHandler.IHandler
    public void handleMsg(Message message) {
        if (message.what == 101) {
            TTVideoEngine tTVideoEngine = this.mVideoEngine;
            if (tTVideoEngine != null) {
                int currentPlaybackTime = tTVideoEngine.getCurrentPlaybackTime();
                int iInnerGetDuration = innerGetDuration();
                this.mCurrent = currentPlaybackTime;
                this.mDuration = iInnerGetDuration;
                if (iInnerGetDuration > 0) {
                    onProgressAndTimeUpdate(currentPlaybackTime, iInnerGetDuration);
                    if (currentPlaybackTime >= iInnerGetDuration) {
                        this.mPausedByDurationLimit = true;
                        this.mVideoEngine.stop();
                    }
                }
            }
            if (isVideoPlaying()) {
                this.mHandler.sendMessageDelayed(this.mHandler.obtainMessage(101), 250L);
            }
        }
    }

    public int innerGetBufferingUpdatePercent(int i) {
        TTVideoEngine tTVideoEngine;
        VideoModelWrap videoModelWrap = this.mPlayerEntity;
        if (videoModelWrap != null && videoModelWrap.hasDurationLimit && videoModelWrap.durationLimit != 0 && (tTVideoEngine = this.mVideoEngine) != null) {
            int duration = tTVideoEngine.getDuration() * i;
            i = 100;
            int i2 = ((duration / 100) * 100) / this.mPlayerEntity.durationLimit;
            if (i2 <= 100) {
                return i2;
            }
        }
        return i;
    }

    @Override // com.tt.miniapp.video.plugin.base.BaseVideoPluginHost, com.tt.miniapp.video.plugin.base.IVideoPluginHost
    public boolean notifyVideoPluginEvent(IVideoPluginEvent iVideoPluginEvent) {
        VideoLogger.i(this.TAG, "[notifyVideoPluginEvent] event type:", Integer.valueOf(iVideoPluginEvent.getType()), "args:", iVideoPluginEvent.getArgs());
        return super.notifyVideoPluginEvent(iVideoPluginEvent);
    }

    @Override // com.ss.ttvideoengine.VideoInfoListener
    public boolean onFetchedVideoInfo(VideoModel videoModel) {
        Resolution currentResolution;
        if (DebugUtil.DEBUGLOG) {
            BdpLogger.d(this.TAG, "onFetchedVideoInfo");
        }
        this.mEngineFetchedVideoModel = videoModel;
        SingleTransactionManager singleTransaction = SingleTransactionManager.Companion.getSingleTransaction();
        if (singleTransaction != null) {
            Object[] objArr = new Object[2];
            TTVideoEngine tTVideoEngine = this.mVideoEngine;
            Resolution[] supportResolutions = null;
            if (tTVideoEngine != null) {
                currentResolution = tTVideoEngine.getCurrentResolution();
            } else {
                currentResolution = null;
            }
            objArr[0] = currentResolution;
            if (videoModel != null) {
                supportResolutions = videoModel.getSupportResolutions();
            }
            objArr[1] = supportResolutions;
            singleTransaction.execCommand(objArr);
        }
        return false;
    }

    public void onPrepare(TTVideoEngine tTVideoEngine) {
        TTVideoEngine tTVideoEngine2;
        VideoLogger.i(this.TAG, "[PlayerCB] onPrepare");
        this.mVideoConsole.setStatus("onPrepare");
        this.hasRenderStarted = false;
        this.mIsComplete = false;
        this.mActualNum = 1;
        this.mActualDen = 1;
        if (this.mNeedAutoPause && (tTVideoEngine2 = this.mVideoEngine) != null) {
            tTVideoEngine2.setIsMute(true);
        }
    }

    public void onSeekComplete(boolean z) {
        String str = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[PlayerCB] onSeekCompletion, success:");
        sb.append(z);
        VideoLogger.i(str, StringBuilderCache.release(sb));
        if (isVideoStarted()) {
            this.mHandler.sendMessageDelayed(this.mHandler.obtainMessage(101), 250L);
        }
    }

    @Override // com.tt.miniapp.video.base.ITTVideoController
    public void pauseVideo(VideoEvents.OnVideoLogicEvent.Action action) {
        VideoModelWrap videoModelWrap;
        if (action != null && action == VideoEvents.OnVideoLogicEvent.Action.PAUSE_BY_PAGE && (videoModelWrap = this.mPlayerEntity) != null && (videoModelWrap.prerender || videoModelWrap.preRenderMode)) {
            BdpLogger.i(this.TAG, "pauseVideo, ignore");
        }
        VideoModelWrap videoModelWrap2 = this.mPlayerEntity;
        if (videoModelWrap2 != null && ByteCastSourceManager.isCastReady(videoModelWrap2.videoComponentId)) {
            ByteCastSourceManager.pause();
        } else {
            pauseVideo(new VideoEvents.OnVideoLogicEvent(action));
        }
    }

    @Override // com.tt.miniapp.video.view.IVideoViewCallback
    public void textureViewPreCreated(SurfaceTexture surfaceTexture) {
        VideoLogger.i(this.TAG, "[ComponentCB] textureViewPreCreated, engine:", this.mVideoEngine, "surface:", surfaceTexture);
        this.mIsSurfaceValid = true;
        this.mSurface = surfaceTexture;
        if (this.mVideoEngine == null) {
            return;
        }
        setSurface(surfaceTexture);
        execPendingActions();
    }

    private void pauseVideo(VideoEvents.OnVideoLogicEvent onVideoLogicEvent) {
        boolean z;
        getEventsSubscriber().onEvent(onVideoLogicEvent);
        clearPendingActions();
        TTVideoEngine tTVideoEngine = this.mVideoEngine;
        if (tTVideoEngine != null && tTVideoEngine.isStarted()) {
            z = true;
        } else {
            z = false;
        }
        String str = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("pauseVideo, isStarted = ");
        sb.append(z);
        BdpLogger.i(str, StringBuilderCache.release(sb));
        TTVideoEngine tTVideoEngine2 = this.mVideoEngine;
        if (tTVideoEngine2 != null && (this.mVideoStateBugfix || z)) {
            tTVideoEngine2.pause();
        }
        this.mLastPlayCallIsPause = true;
        this.mVideoReportLogic.cancelVideoSeek();
    }

    public void doPrepare(int i) {
        VideoLogger.i(this.TAG, "[DoPrepare] mIsPrepared:", Boolean.valueOf(this.mIsPrepared), "mIsSurfaceValid:", Boolean.valueOf(this.mIsSurfaceValid));
        TTVideoEngine tTVideoEngine = this.mVideoEngine;
        if (!this.mIsPrepared && tTVideoEngine != null) {
            this.mIsPrepared = true;
            tTVideoEngine.setIntOption(100, 0);
            this.mVideoEngine.setAutoRangeRead(2, i);
            if (this.mIsSurfaceValid) {
                tTVideoEngine.prepare();
                return;
            }
            tTVideoEngine.setIntOption(371, 1);
            tTVideoEngine.setIntOption(984, 1);
            tTVideoEngine.setIntOption(42700, 1);
            tTVideoEngine.prepare();
        }
    }

    @Override // com.bytedance.bdp.appbase.service.protocol.media.entity.BDPAudioFocusRequest.OnAudioFocusChangedListener
    public void onAudioFocusChanged(String str) {
        BDPAudioFocusRequest.FocusType focusTypeConvertToFocusTypeByValue = BDPAudioFocusRequest.Companion.convertToFocusTypeByValue(str);
        if (focusTypeConvertToFocusTypeByValue == BDPAudioFocusRequest.FocusType.LOSS_TRANSIENT || focusTypeConvertToFocusTypeByValue == BDPAudioFocusRequest.FocusType.LOSS) {
            if (this.mVideoStateBugfix || isVideoPlaying()) {
                BdpLogger.i(this.TAG, "onAudioFocusChanged, state = ", focusTypeConvertToFocusTypeByValue.name(), "pause video");
                this.mPausedByAudioFocusLoss = isVideoPlaying();
                if (this.mVideoEngine != null) {
                    pauseVideo(VideoEvents.OnVideoLogicEvent.Action.PAUSE_BY_LOSS_AUDIO_FOCUS);
                }
            }
        }
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public void onVideoStatusException(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onVideoStatusException");
        sb.append(i);
        String strRelease = StringBuilderCache.release(sb);
        ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();
        BdpLogger.e(this.TAG, strRelease);
        if (i != 3 && i != 4 && i != 20 && i != 30) {
            if (i != 40) {
                if (i != 1000) {
                    if (i != 1002) {
                        return;
                    }
                }
            }
            ((BasicUiService) getAppContext().getService(BasicUiService.class)).showToast(ResUtils.getString(R.string.__res_0x7f115b3e));
            releaseMedia();
            return;
        }
        ((BasicUiService) getAppContext().getService(BasicUiService.class)).showToast(ResUtils.getString(R.string.__res_0x7f115b3f));
        releaseMedia();
    }

    public void textureViewCreated(SurfaceTexture surfaceTexture) {
        VideoLogger.i(this.TAG, "[ComponentCB] textureViewCreated, engine:", this.mVideoEngine, "surface:", surfaceTexture);
        this.mIsSurfaceValid = true;
        this.mSurface = surfaceTexture;
        if ((ComponentConfig.Companion.getRollbackVideoBindSurfaceFix() && this.mHasSetDisplay) || this.mVideoEngine == null) {
            return;
        }
        setSurface(surfaceTexture);
        VideoReporter.reportSurfaceStep("notifyPlayer", "", "", this.mAppContext);
        this.mHasSetDisplay = true;
        execPendingActions();
    }

    public void textureViewDestroyed(SurfaceTexture surfaceTexture) {
        SurfaceTexture surfaceTexture2;
        VideoLogger.i(this.TAG, "[ComponentCB] textureViewDestroyed, engine:", this.mVideoEngine, "surface:", this.mSurface);
        if (!ComponentConfig.Companion.getRollbackVideoSwitchSurfaceFix() && (surfaceTexture2 = this.mSurface) != surfaceTexture) {
            VideoLogger.i(this.TAG, "[ComponentCB] textureViewDestroyed, not same surface, current:", surfaceTexture2, "param:", surfaceTexture);
            return;
        }
        this.mIsSurfaceValid = false;
        this.mSurface = null;
        setKeepScreenOn(false);
        this.mHasSetDisplay = false;
    }

    public void updateShowState(VideoModelWrap videoModelWrap) {
        this.mShowStateEntity = videoModelWrap;
        CoreVideoView videoView = getVideoView();
        if (videoView != null) {
            videoView.setObjectFit(videoModelWrap.objectFit);
        } else {
            BdpLogger.e(this.TAG, "updateShowStateError coreVideoView == null");
        }
        Bundle bundle = new Bundle();
        bundle.putSerializable("showState", videoModelWrap);
        bundle.putString(Constants.APP_ID, getAppContext().getAppInfo().getAppId());
        notifyVideoPluginEvent(new VideoCommonEvent(203, bundle));
        VideoPlaybackRateInfo.INSTANCE.save(videoModelWrap.videoId, videoModelWrap.playbackRateList);
    }

    public TTBaseVideoController(MiniAppContext miniAppContext) {
        WeakHandler weakHandler = new WeakHandler(this);
        QmiHandler.setName2(weakHandler, "TTBaseVideoController_<init>_mHandler");
        this.mHandler = weakHandler;
        this.mLoadState = 0;
        this.hasRenderStarted = false;
        this.mPreparedState = false;
        this.mVideoStateBugfix = false;
        this.mPlayTimes = 0;
        this.createFromPrerenderForScreen = false;
        this.mKeepFullScreen = false;
        this.isAdComponent = false;
        this.mAudioRequest = new BDPAudioFocusRequest(BDPAudioFocusRequest.FocusType.GAIN_TRANSIENT, BDPAudioFocusRequest.Usage.USAGE_MEDIA, BDPAudioFocusRequest.ShareMode.SHARE, this);
        this.mSeekCompletionListener = new SeekCompletionListener() { // from class: com.tt.miniapp.video.base.TTBaseVideoController.1
            @Override // com.ss.ttvideoengine.SeekCompletionListener
            public void onCompletion(boolean z) {
                TTBaseVideoController.this.publishSeekCompleteEvent(r2.mSeekTime);
                TTBaseVideoController tTBaseVideoController = TTBaseVideoController.this;
                tTBaseVideoController.mSeekTime = -1;
                tTBaseVideoController.onSeekComplete(z);
            }
        };
        this.mAppContext = miniAppContext;
        this.mEventUploader = createEventUploader(miniAppContext);
        VideoReportLogic videoReportLogic = new VideoReportLogic(miniAppContext, this);
        this.mVideoReportLogic = videoReportLogic;
        this.mSrHandler = new VideoSrHandler(miniAppContext, this, videoReportLogic);
        this.mMediaServiceInterface = (MediaService) getAppContext().getService(MediaService.class);
        this.mVideoConsole = new VideoConsole();
        this.mVideoStateBugfix = ComponentConfig.Companion.getVideoStateBugfix();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("action_stop_loss");
        StopLossBroadCaseReceiver stopLossBroadCaseReceiver = new StopLossBroadCaseReceiver();
        this.mReceiver = stopLossBroadCaseReceiver;
        LocalBroadcastManager.getInstance(miniAppContext.getApplicationContext()).registerReceiver(stopLossBroadCaseReceiver, intentFilter);
    }

    public static boolean enableMdlHls(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        JSONObject settingJson = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("enable_preload_hls");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enableMdlHls ");
        sb.append(settingJson);
        sb.append(", appId = ");
        sb.append(str);
        BdpLogger.i("TTBaseVideoController", StringBuilderCache.release(sb));
        try {
            JSONArray jSONArrayOptJSONArray = MiniAppSettingsHelper.getSettingsNonNull((Enum<?>[]) new Enum[]{Settings.BDP_VIDEO_PLAYER_SETTINGS}).optJSONArray("hls_mdl_black_list_mp_id");
            if (jSONArrayOptJSONArray != null) {
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    if (str.equals(jSONArrayOptJSONArray.get(i))) {
                        BdpLogger.i("TTBaseVideoController", "enableMdlHls blocked");
                        return false;
                    }
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.m.vi.ba.ttb", "enableMdlHls", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (settingJson == null || settingJson.optInt("enable") != 1) {
            return false;
        }
        return true;
    }

    public void doPlay(VideoEvents.OnVideoLogicEvent onVideoLogicEvent) {
        VideoLogger.i(this.TAG, "[DoPlay] engine:", this.mVideoEngine, "event:", onVideoLogicEvent.getAction());
        if (this.mVideoEngine != null) {
            try {
                this.mLastPlayCallIsPause = false;
                if (!needBlockPlay(onVideoLogicEvent)) {
                    if (blockNonSourceOrNot() && isVideoSourceEmpty()) {
                        return;
                    }
                    this.mVideoEngine.setIntOption(100, 1);
                    this.mVideoEngine.play();
                    VideoLogger.i(this.TAG, "[DoPlay] engine:", this.mVideoEngine, "real play");
                    VideoReporter.reportSurfaceStep("doPlay", "", String.valueOf(this.mPlayTimes), this.mAppContext);
                    return;
                }
                this.mVideoReportLogic.recordVideoInitialResult(VideoReportLogic.EnumStatus.FAIL, VideoErrorCode2.Companion.getNewErrorInfoByErrorCode(52));
                TTVideoPrerender.INSTANCE.setCurrentPlayerStarting(false);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.m.vi.ba.ttb", "dopl", "java/lang/Exception", ProfileManager.VERSION);
                BdpLogger.e(this.TAG, e);
                VideoReportLogic videoReportLogic = this.mVideoReportLogic;
                VideoReportLogic.EnumStatus enumStatus = VideoReportLogic.EnumStatus.FAIL;
                VideoErrorCode2.Companion companion = VideoErrorCode2.Companion;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Play exception: ");
                sb.append(Log.getStackTraceString(e));
                videoReportLogic.recordVideoInitialResult(enumStatus, companion.getNewErrorInfoByErrorCode(53, StringBuilderCache.release(sb)));
                TTVideoPrerender.INSTANCE.setCurrentPlayerStarting(false);
            }
        }
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public void onAVBadInterlaced(Map map) {
        String format;
        int iHashCode = 0;
        VideoLogger.i(this.TAG, "[PlayerCB] onAVBadInterlaced");
        StringBuilder sb = new StringBuilder();
        if (map != null) {
            for (Object obj : map.keySet()) {
                sb.append(obj);
                sb.append(Constants.COLON_SEPARATOR);
                sb.append(map.get(obj));
                sb.append(" ");
            }
        }
        this.mVideoConsole.setAvBadInterlaced(true);
        String string = sb.toString();
        String str = this.TAG;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onAVBadInterlaced, ");
        sb2.append(string);
        BdpLogger.i(str, StringBuilderCache.release(sb2));
        IVideoEventUploader iVideoEventUploader = this.mEventUploader;
        VideoModelWrap videoModelWrap = this.mPlayerEntity;
        Error error = new Error("onAVBadInterlaced", 60, string);
        TTVideoEngine tTVideoEngine = this.mVideoEngine;
        if (tTVideoEngine != null) {
            iHashCode = tTVideoEngine.hashCode();
        }
        boolean cached = this.mVideoReportLogic.getCached();
        long cacheSize = this.mVideoReportLogic.getCacheSize();
        if (VideoReportLogic.Companion.getUseEngineFileFormat()) {
            format = getContainerFormat().getFormat();
        } else {
            format = "";
        }
        iVideoEventUploader.onError(videoModelWrap, error, iHashCode, cached, cacheSize, format);
    }

    public void onError(Error error) {
        int i;
        String string;
        int i2;
        String string2;
        int iHashCode;
        int i3;
        String string3;
        int i4;
        String str = this.TAG;
        Object[] objArr = new Object[2];
        objArr[0] = "[PlayerCB] onError, code:";
        StringBuilder sb = StringBuilderCache.get();
        if (error != null) {
            i = error.code;
        } else {
            i = 0;
        }
        sb.append(i);
        sb.append("msg:");
        String format = "";
        if (error == null) {
            string = "";
        } else {
            string = error.toString();
        }
        sb.append(string);
        objArr[1] = StringBuilderCache.release(sb);
        VideoLogger.i(str, objArr);
        VideoConsole videoConsole = this.mVideoConsole;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onError(code=");
        if (error != null) {
            i2 = error.code;
        } else {
            i2 = 0;
        }
        sb2.append(i2);
        sb2.append(", msg=");
        String string4 = null;
        if (error != null) {
            string2 = error.toString();
        } else {
            string2 = null;
        }
        sb2.append(string2);
        sb2.append(")");
        videoConsole.setStatus(StringBuilderCache.release(sb2));
        IVideoEventUploader iVideoEventUploader = this.mEventUploader;
        VideoModelWrap videoModelWrap = this.mPlayerEntity;
        TTVideoEngine tTVideoEngine = this.mVideoEngine;
        if (tTVideoEngine != null) {
            iHashCode = tTVideoEngine.hashCode();
        } else {
            iHashCode = 0;
        }
        boolean cached = this.mVideoReportLogic.getCached();
        long cacheSize = this.mVideoReportLogic.getCacheSize();
        if (VideoReportLogic.Companion.getUseEngineFileFormat()) {
            format = getContainerFormat().getFormat();
        }
        iVideoEventUploader.onError(videoModelWrap, error, iHashCode, cached, cacheSize, format);
        setKeepScreenOn(false);
        if (!blockNonSourceOrNot() || !isVideoSourceEmpty()) {
            VideoReportLogic videoReportLogic = this.mVideoReportLogic;
            VideoReportLogic.EnumStatus enumStatus = VideoReportLogic.EnumStatus.FAIL;
            if (error != null) {
                i3 = error.code;
                string3 = error.toString();
            } else {
                i3 = 0;
                string3 = null;
            }
            videoReportLogic.recordVideoInitialResult(enumStatus, i3, string3);
            VideoReportLogic videoReportLogic2 = this.mVideoReportLogic;
            if (error != null) {
                i4 = error.code;
                string4 = error.toString();
            } else {
                i4 = 0;
            }
            videoReportLogic2.recordVideoSeekResult(enumStatus, i4, string4);
        }
        TTVideoPrerender tTVideoPrerender = TTVideoPrerender.INSTANCE;
        tTVideoPrerender.setCurrentPlayerStarting(false);
        tTVideoPrerender.onError(getAppContext(), this.mPlayerEntity);
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public void onPrepared(TTVideoEngine tTVideoEngine) {
        MiniAppContext miniAppContext;
        String curRouteId;
        VideoLogger.i(this.TAG, "[PlayerCB] onPrepared");
        this.mVideoConsole.setStatus("onPrepared");
        this.mEventUploader.onPrepared();
        this.mIsComplete = false;
        this.mPreparedState = true;
        TTVideoPrerender tTVideoPrerender = TTVideoPrerender.INSTANCE;
        tTVideoPrerender.setCurrentPlayerStarting(false);
        tTVideoPrerender.prepared(getAppContext(), this.mPlayerEntity);
        VideoModelWrap videoModelWrap = this.mPlayerEntity;
        if (videoModelWrap != null && (videoModelWrap.prerender || videoModelWrap.preRenderMode)) {
            this.mVideoReportLogic.recordVideoInitialResult(VideoReportLogic.EnumStatus.SUCCESS);
            if (this.mPlayerEntity.preRenderMode) {
                getEventsSubscriber().onEvent(new VideoEvents.OnVideoPrepared());
            }
        }
        if (this.mPlayerEntity != null && (miniAppContext = this.mAppContext) != null && miniAppContext.getService(PageTimeline.class) != null) {
            PageTimeline pageTimeline = (PageTimeline) this.mAppContext.getService(PageTimeline.class);
            String str = this.mPlayerEntity.routeId;
            if (str != null && !str.isEmpty()) {
                curRouteId = this.mPlayerEntity.routeId;
            } else {
                curRouteId = ((PageTimeline) this.mAppContext.getService(PageTimeline.class)).getCurRouteId();
            }
            pageTimeline.collectCompInfo(new TEVideoOnPrepared(curRouteId, this.mPlayerEntity), false);
        }
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public void onRenderStart(TTVideoEngine tTVideoEngine) {
        MiniAppContext miniAppContext;
        String curRouteId;
        Resolution currentResolution;
        VideoLogger.i(this.TAG, "[PlayerCB] onRenderStart");
        long jCurrentTimeMillis = System.currentTimeMillis();
        getEventsSubscriber().onEvent(new VideoEvents.OnVideoFirstFrame(jCurrentTimeMillis));
        this.mVideoReportLogic.getNaVideoInfo().firstFrameTs.compareAndSet(0L, jCurrentTimeMillis);
        this.hasRenderStarted = true;
        int i = this.mPendingSeekToPositionBeforeRender;
        Resolution[] supportResolutions = null;
        if (i != -1) {
            seekTo(i, null, this.mPendingSeekAction);
            this.mPendingSeekToPositionBeforeRender = -1;
        }
        this.mIsComplete = false;
        if (this.mNeedAutoPause) {
            pauseVideo(VideoEvents.OnVideoLogicEvent.Action.PAUSE_BY_RENDER_START_CALLBACK);
        }
        if (tTVideoEngine != null) {
            this.mVideoConsole.setBitRate(tTVideoEngine.getLongOption(60));
            this.mVideoReportLogic.setBitrate(tTVideoEngine.getLongOption(60));
        }
        CoreVideoView coreVideoView = this.mVideoView;
        if (coreVideoView != null) {
            coreVideoView.setBlackForegroundOverlayVisibility(false);
        }
        VideoModelWrap videoModelWrap = this.mPlayerEntity;
        if (videoModelWrap != null) {
            this.mSrHandler.onRenderStart(videoModelWrap, this.mPlaybackParams, this.mActualViewWidth, this.mActualViewHeight);
        }
        SingleTransactionManager singleTransaction = SingleTransactionManager.Companion.getSingleTransaction();
        if (singleTransaction != null) {
            Object[] objArr = new Object[2];
            TTVideoEngine tTVideoEngine2 = this.mVideoEngine;
            if (tTVideoEngine2 != null) {
                currentResolution = tTVideoEngine2.getCurrentResolution();
            } else {
                currentResolution = null;
            }
            objArr[0] = currentResolution;
            VideoModel videoModel = this.mEngineFetchedVideoModel;
            if (videoModel != null) {
                supportResolutions = videoModel.getSupportResolutions();
            }
            objArr[1] = supportResolutions;
            singleTransaction.execCommand(objArr);
            singleTransaction.complete();
        }
        this.mVideoReportLogic.recordVideoInitialResult(VideoReportLogic.EnumStatus.SUCCESS);
        if (this.mPlayerEntity != null && (miniAppContext = this.mAppContext) != null && miniAppContext.getService(PageTimeline.class) != null) {
            PageTimeline pageTimeline = (PageTimeline) this.mAppContext.getService(PageTimeline.class);
            String str = this.mPlayerEntity.routeId;
            if (str != null && !str.isEmpty()) {
                curRouteId = this.mPlayerEntity.routeId;
            } else {
                curRouteId = ((PageTimeline) this.mAppContext.getService(PageTimeline.class)).getCurRouteId();
            }
            pageTimeline.collectCompInfo(new TEVideoOnRenderStart(curRouteId, this.mPlayerEntity), false);
        }
        VideoReporter.reportSurfaceStep("renderStart", "", String.valueOf(this.mPlayTimes), this.mAppContext);
    }

    private void setSurface(SurfaceTexture surfaceTexture) {
        TTVideoEngine tTVideoEngine;
        boolean z;
        Surface surface;
        ComponentConfig.Companion companion = ComponentConfig.Companion;
        boolean z2 = true;
        if (!companion.getRollbackVideoSurfaceFix()) {
            if (companion.getRollbackVideoStuckFix()) {
                if (this.mVideoEngine != null) {
                    Surface surface2 = new Surface(surfaceTexture);
                    this.mSurfaceCache = surface2;
                    String str = this.TAG;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("setSurface, ");
                    sb.append(surface2);
                    sb.append(", isValid = ");
                    sb.append(surface2.isValid());
                    BdpLogger.i(str, StringBuilderCache.release(sb));
                    this.mVideoEngine.setSurface(surface2);
                    return;
                }
                return;
            }
            if (surfaceTexture != null && surfaceTexture != this.mVideoEngineSurface) {
                z = true;
            } else {
                z = false;
            }
            boolean z3 = this.mVideoEngineChanged;
            String str2 = this.TAG;
            Object[] objArr = new Object[6];
            objArr[0] = "[SetSurface] surfaceChanged:";
            objArr[1] = Boolean.valueOf(z);
            objArr[2] = "current surface:";
            Object obj = this.mSurfaceCache;
            if (obj == null) {
                obj = "null";
            }
            objArr[3] = obj;
            objArr[4] = "videoEngineChanged:";
            objArr[5] = Boolean.valueOf(z3);
            VideoLogger.i(str2, objArr);
            if ((!z && !z3) || this.mVideoEngine == null) {
                return;
            }
            this.mVideoEngineChanged = false;
            this.mVideoEngineSurface = surfaceTexture;
            if (!companion.getRollbackVideoSwitchSurfaceFix() && (surface = this.mSurfaceCache) != null) {
                VideoLogger.i(this.TAG, "[SetSurface] release prev surface:", surface);
                this.mSurfaceCache.release();
                this.mSurfaceCache = null;
            }
            Surface surface3 = new Surface(surfaceTexture);
            this.mSurfaceCache = surface3;
            VideoLogger.i(this.TAG, "[SetSurface] surface:", surface3, "isValid:", Boolean.valueOf(surface3.isValid()));
            this.mVideoEngine.setSurface(surface3);
            return;
        }
        if (companion.getRollbackVideoStuckFix()) {
            TTVideoEngine tTVideoEngine2 = this.mVideoEngine;
            if (tTVideoEngine2 != null) {
                tTVideoEngine2.setSurface(new Surface(surfaceTexture));
                return;
            }
            return;
        }
        if (surfaceTexture == null || surfaceTexture == this.mVideoEngineSurface) {
            z2 = false;
        }
        boolean z4 = this.mVideoEngineChanged;
        if ((!z2 && !z4) || (tTVideoEngine = this.mVideoEngine) == null) {
            return;
        }
        this.mVideoEngineChanged = false;
        this.mVideoEngineSurface = surfaceTexture;
        tTVideoEngine.setSurface(new Surface(surfaceTexture));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void notifyResolutionChanged(Resolution resolution, VideoResolutionHelper.ResolutionInfo[] resolutionInfoArr) {
        Bundle bundle = new Bundle();
        VideoModelWrap videoModelWrap = this.mPlayerEntity;
        if (videoModelWrap != null) {
            videoModelWrap.currentResolution = resolution;
        }
        bundle.putSerializable("resolution", resolution);
        bundle.putSerializable("supported_resolutions", resolutionInfoArr);
        notifyVideoPluginEvent(new VideoCommonEvent(701, bundle));
    }

    public void onBufferingUpdate(TTVideoEngine tTVideoEngine, int i) {
        VideoLogger.i(this.TAG, "[PlayerCB] onBufferingUpdate, percent:", Integer.valueOf(i));
    }

    public void onProgressAndTimeUpdate(int i, int i2) {
        TTVideoEngine tTVideoEngine;
        if (i2 > 30000 && i > 0 && i > i2 / 2 && (tTVideoEngine = this.mVideoEngine) != null) {
            TTVideoOptimizeLogic.INSTANCE.saveCodecName(tTVideoEngine);
        }
    }

    public void onVideoUrlChanged(String str, String str2) {
        this.mVideoReportLogic.getNaVideoInfo().srcChangeTs.compareAndSet(0L, System.currentTimeMillis());
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public void onLoadStateChanged(TTVideoEngine tTVideoEngine, int i) {
        VideoLogger.i(this.TAG, "[PlayerCB] onLoadStateChanged, current load state:", Integer.valueOf(i));
        this.mLoadState = tTVideoEngine.getLoadState();
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    BdpLogger.i(this.TAG, "load error");
                    return;
                }
                return;
            }
            onBufferStart();
            return;
        }
        onBufferEnd();
    }

    private void recordVideoInitial(boolean z, boolean z2) {
        VideoReportLogic.EnumInitialScene enumInitialScene;
        if (z) {
            if (z2) {
                enumInitialScene = VideoReportLogic.EnumInitialScene.DEFINITION;
            } else {
                enumInitialScene = VideoReportLogic.EnumInitialScene.RETRY;
            }
        } else {
            enumInitialScene = VideoReportLogic.EnumInitialScene.SOURCE;
        }
        this.mVideoReportLogic.recordVideoInitial(this.mPlayerEntity, enumInitialScene, this.createFromPrerenderForScreen, this.mPreparedState);
        this.mVideoConsole.setBitRate(0L);
        this.mVideoReportLogic.setBitrate(0L);
        this.mVideoConsole.setAvBadInterlaced(false);
        this.mVideoConsole.setRenderType(this.mVideoReportLogic.getRenderType());
        VideoModelWrap videoModelWrap = this.mPlayerEntity;
        if (videoModelWrap != null && (videoModelWrap.prerender || videoModelWrap.preRenderMode)) {
            this.mVideoConsole.setPrerenderTask(true);
        } else {
            this.mVideoConsole.setPrerenderTask(false);
            TTVideoPrerenderHistory.INSTANCE.stop(this.mAppContext.getUniqueId());
        }
        VideoModelWrap videoModelWrap2 = this.mPlayerEntity;
        if (videoModelWrap2 != null) {
            videoModelWrap2.usePrerender = false;
            videoModelWrap2.prerenderStatus = 0;
        }
    }

    public void onPlaybackStateChanged(TTVideoEngine tTVideoEngine, int i) throws JSONException {
        VideoLogger.i(this.TAG, "[PlayerCB] onPlaybackStateChanged, current playback state:", Integer.valueOf(i));
        this.mVideoConsole.setPlaybackState(i);
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        return;
                    }
                } else {
                    this.mIsComplete = false;
                }
            } else {
                pauseOtherMusicPlayer();
                resumeProgressUpdate();
                setKeepScreenOn(true);
                this.mIsComplete = false;
                return;
            }
        }
        if (this.mPausedByDurationLimit) {
            this.mPausedByDurationLimit = false;
            TTVideoEngine tTVideoEngine2 = this.mVideoEngine;
            if (tTVideoEngine2 != null) {
                onCompletion(tTVideoEngine2);
            }
        }
        resumeOtherMusicPlayer();
        pauseProgressUpdate();
        clearPendingActions();
        setKeepScreenOn(false);
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public void onSARChanged(int i, int i2) {
        String str;
        VideoModelWrap videoModelWrap = this.mPlayerEntity;
        if (videoModelWrap != null) {
            str = videoModelWrap.videoId;
        } else {
            str = null;
        }
        VideoLogger.i(this.TAG, "[PlayerCB] onSARChanged, videoId:", str, "num:", Integer.valueOf(i), "den:", Integer.valueOf(i2));
        if (i > 0 && i2 > 0) {
            this.mActualNum = i;
            this.mActualDen = i2;
            if (this.mActualViewWidth > 0 && this.mActualViewHeight > 0) {
                getEventsSubscriber().onEvent(new VideoEvents.OnVideoSizeChanged(str, this.mActualViewWidth, this.mActualViewHeight, i, i2));
            }
        }
    }

    @Override // com.tt.miniapp.video.base.ITTVideoController
    public void setIsMute(boolean z, VideoEvents.OnVideoLogicEvent.Action action) {
        String str = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setIsMute = ");
        sb.append(z);
        BdpLogger.i(str, StringBuilderCache.release(sb));
        this.mIsMute = z;
        if (this.mVideoEngine != null) {
            getEventsSubscriber().onEvent(new VideoEvents.OnVideoLogicEvent(action));
            if (!this.mNeedAutoPause) {
                this.mVideoEngine.setIsMute(this.mIsMute);
            }
            getEventsSubscriber().onEvent(new VideoEvents.OnVideoMute(z));
        }
    }

    public static TTVideoEngine createVideoEngineCommon(Context context, String str) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        HashMap map = new HashMap();
        boolean videoAsync = ComponentConfig.Companion.getVideoAsync();
        if (videoAsync) {
            map.put("enable_looper", Boolean.TRUE);
        }
        TTVideoEngine tTVideoEngine = new TTVideoEngine(context, 0, map);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("createVideoEngineCommon async: ");
        sb.append(videoAsync);
        sb.append(" videoEngine:");
        sb.append(tTVideoEngine);
        Object[] objArr = {StringBuilderCache.release(sb)};
        final String str2 = "TTBaseVideoController";
        BdpLogger.i("TTBaseVideoController", objArr);
        TTVideoEngineLog.turnOn(2, 1);
        if (printTTVideoEngineLog(context)) {
            TTVideoEngineLog.setListener(new TTVideoEngineLogListener() { // from class: com.tt.miniapp.video.base.TTBaseVideoController.9
                @Override // com.ss.ttvideoengine.utils.TTVideoEngineLogListener
                public void consoleLog(String str3) {
                    String str4 = str2;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("consoleLog:");
                    sb2.append(str3);
                    BdpLogger.i(str4, StringBuilderCache.release(sb2));
                }
            });
            tTVideoEngine.setIntOption(472, 1);
        }
        tTVideoEngine.setIntOption(110, 1);
        tTVideoEngine.setIntOption(509, 1);
        tTVideoEngine.setIntOption(20, 0);
        tTVideoEngine.setIntOption(515, 1);
        tTVideoEngine.setIntOption(705, 1);
        if (enablePreferNearestSample()) {
            tTVideoEngine.setIntOption(203, 1);
        }
        if (getCacheSize() > 0) {
            tTVideoEngine.setCacheControlEnabled(true);
            tTVideoEngine.setIntOption(0, 120);
        }
        BdpPreloadTimelineUtil.videoEngineCreatedSuc(str, SystemClock.elapsedRealtime() - jElapsedRealtime);
        return tTVideoEngine;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private com.tt.miniapp.video.plugin.feature.toolbar.v2.VideoResolutionHelper.ResolutionInfo findBestResolution(com.tt.miniapp.component.nativeview.api.VideoModelWrap r16, long r17) throws org.json.JSONException {
        /*
            r15 = this;
            r10 = r16
            com.tt.miniapp.component.nativeview.api.DefinitionEntity r0 = r10.definition
            org.json.JSONObject r0 = r0.toJSONObject()
            java.lang.String r2 = "reuse_preload_selection"
            r1 = 3
            r6 = 0
            r5 = 1
            if (r0 == 0) goto L49
            com.tt.miniapp.video.preload.PreloadVideoTask r3 = com.tt.miniapp.video.preload.TTVideoPreloadHelper.findDefinitionPreloadVideoTask(r0)
            if (r3 == 0) goto L49
            com.tt.miniapp.video.plugin.feature.toolbar.v2.VideoResolutionHelper$ResolutionInfo r0 = r3.getSelectedResolution()
            if (r0 == 0) goto L49
            com.tt.miniapp.video.plugin.feature.toolbar.v2.VideoResolutionHelper$ResolutionInfo r11 = r3.getSelectedResolution()
            r3.markHasReusedSelectionResult()
            com.tt.miniapp.video.plugin.feature.debug.VideoSelectionInfoCollector r8 = r3.getSelectionInfoCollector()
            if (r8 == 0) goto L2f
            java.util.HashMap r0 = r8.getGroupToDebugItems()
            com.tt.miniapp.video.plugin.feature.debug.VideoDebugPlugin.notifyDebugInfoChanged(r15, r0)
        L2f:
            java.lang.String r0 = "1"
            com.tt.miniapp.video.plugin.feature.debug.VideoDebugPlugin.notifyDebugInfoChanged(r15, r1, r2, r0)
            com.tt.miniapp.component.nativeview.api.DefinitionEntity r0 = r10.definition
            com.tt.miniapp.video.plugin.feature.debug.VideoDebugPlugin.notifyResolutionDebugInfoChanged(r15, r0, r11)
            java.lang.String r4 = r15.TAG
            r0 = 2
            java.lang.Object[] r3 = new java.lang.Object[r0]
            java.lang.String r0 = "[Selection] video has preloaded, reuse selection result:"
            r3[r6] = r0
            r3[r5] = r11
            com.tt.miniapp.video.utils.VideoLogger.i(r4, r3)
            if (r11 != 0) goto L81
        L49:
            java.lang.String r4 = r15.TAG
            java.lang.Object[] r3 = new java.lang.Object[r5]
            java.lang.String r0 = "[Selection][Adaptive] video has not preloaded, do selection"
            r3[r6] = r0
            com.tt.miniapp.video.utils.VideoLogger.i(r4, r3)
            com.tt.miniapp.video.plugin.feature.debug.VideoSelectionInfoCollector r8 = new com.tt.miniapp.video.plugin.feature.debug.VideoSelectionInfoCollector
            r8.<init>()
            com.tt.miniapp.video.strategy.VideoStrategyCenter r3 = com.tt.miniapp.video.strategy.VideoStrategyCenter.INSTANCE
            java.lang.Class<com.tt.miniapp.video.strategy.module.impl.VideoSelectionStrategyModule> r0 = com.tt.miniapp.video.strategy.module.impl.VideoSelectionStrategyModule.class
            com.tt.miniapp.video.strategy.module.IVideoStrategyModule r3 = r3.getModule(r0)
            com.tt.miniapp.video.strategy.module.impl.VideoSelectionStrategyModule r3 = (com.tt.miniapp.video.strategy.module.impl.VideoSelectionStrategyModule) r3
            com.tt.miniapp.base.MiniAppContext r4 = r15.getAppContext()
            java.lang.String r5 = r10.videoId
            com.tt.miniapp.component.nativeview.api.DefinitionEntity r6 = r10.definition
            r7 = 0
            com.tt.miniapp.video.plugin.feature.toolbar.v2.VideoResolutionHelper$ResolutionInfo r11 = r3.findBestDefinition(r4, r5, r6, r7, r8)
            java.util.HashMap r0 = r8.getGroupToDebugItems()
            com.tt.miniapp.video.plugin.feature.debug.VideoDebugPlugin.notifyDebugInfoChanged(r15, r0)
            java.lang.String r0 = "0"
            com.tt.miniapp.video.plugin.feature.debug.VideoDebugPlugin.notifyDebugInfoChanged(r15, r1, r2, r0)
            com.tt.miniapp.component.nativeview.api.DefinitionEntity r0 = r10.definition
            com.tt.miniapp.video.plugin.feature.debug.VideoDebugPlugin.notifyResolutionDebugInfoChanged(r15, r0, r11)
        L81:
            if (r11 == 0) goto L8f
            com.tt.miniapp.video.report.VideoReportLogic r9 = r15.mVideoReportLogic
            long r13 = android.os.SystemClock.uptimeMillis()
            long r13 = r13 - r17
            r12 = r8
            r9.reportVideoSelectionResult(r10, r11, r12, r13)
        L8f:
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.video.base.TTBaseVideoController.findBestResolution(com.tt.miniapp.component.nativeview.api.VideoModelWrap, long):com.tt.miniapp.video.plugin.feature.toolbar.v2.VideoResolutionHelper$ResolutionInfo");
    }

    private void startVideo(boolean z, final VideoEvents.OnVideoLogicEvent onVideoLogicEvent) {
        boolean z2;
        int i;
        VideoModelWrap videoModelWrap = this.mPlayerEntity;
        if (videoModelWrap != null && ByteCastSourceManager.isCastReady(videoModelWrap.videoComponentId)) {
            BdpLogger.i(this.TAG, "startVideo: cast is ready");
            if (!ByteCastSourceManager.isUrlCasting(this.mPlayingVideoUrl)) {
                if (this.mVideoEngine != null) {
                    ByteCastSourceManager.updateCastUrlAndPlay(this.mPlayingVideoUrl, 0L, Long.valueOf(innerGetDuration()));
                    return;
                }
                return;
            } else if (ByteCastSourceManager.isPause()) {
                ByteCastSourceManager.resume();
                return;
            } else {
                if (ByteCastSourceManager.isPlaying()) {
                    return;
                }
                ByteCastSourceManager.play();
                return;
            }
        }
        getEventsSubscriber().onEvent(onVideoLogicEvent);
        if (z) {
            this.mNeedAutoPause = false;
        }
        setIsMute(this.mIsMute, VideoEvents.OnVideoLogicEvent.Action.SET_MUTE_BY_RECOVER_AFTER_PREPARE_COVER);
        TTVideoEngine tTVideoEngine = this.mVideoEngine;
        if (tTVideoEngine != null && (i = this.mPendingSeekToPositionForRetry) > 0) {
            tTVideoEngine.setStartTime(i);
        }
        this.mIsComplete = false;
        final int i2 = 409600;
        if (!this.mIsSurfaceValid) {
            VideoLogger.i(this.TAG, "[StartVideo][SurfaceInvalid] start video internal");
            VideoModelWrap videoModelWrap2 = this.mPlayerEntity;
            if (videoModelWrap2 != null && (videoModelWrap2.prerender || videoModelWrap2.preRenderMode)) {
                int i3 = videoModelWrap2.size;
                if (i3 > 0) {
                    i2 = i3;
                }
                String str = this.TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("mode: ");
                sb.append(videoModelWrap2.preRenderMode);
                VideoLogger.i(str, "[StartVideo][SurfaceInvalid] prepare prerender video, size:", Integer.valueOf(i2), StringBuilderCache.release(sb));
                if (videoModelWrap2.preRenderMode) {
                    this.createFromPrerenderForScreen = true;
                    TTVideoPrerender.INSTANCE.destroyPrerenderVideoComponent();
                    execAction(new Runnable() { // from class: com.tt.miniapp.video.base.TTBaseVideoController.4
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            TTBaseVideoController.this.doPrepare(i2);
                        }
                    });
                } else {
                    TTVideoPreCreateSurface tTVideoPreCreateSurface = TTVideoPreCreateSurface.INSTANCE;
                    if (tTVideoPreCreateSurface.isEnable() && !tTVideoPreCreateSurface.isSkipWaitSurface()) {
                        final int iPostMain = BdpPool.postMain(TTVideoPrerenderConfig.INSTANCE.getBean().getMaxSurfaceCreationWaitTimeMs(), new Runnable() { // from class: com.tt.miniapp.video.base.TTBaseVideoController.5
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public void run() {
                                TTBaseVideoController.this.doPrepare(i2);
                            }
                        });
                        execAction(new Runnable() { // from class: com.tt.miniapp.video.base.TTBaseVideoController.6
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public void run() {
                                BdpPool.cancelTask(iPostMain);
                                TTBaseVideoController.this.doPrepare(i2);
                            }
                        });
                    } else {
                        doPrepare(i2);
                    }
                }
            } else {
                VideoLogger.i(this.TAG, "[StartVideo][SurfaceInvalid] start normal video");
                int i4 = this.mPlayTimes + 1;
                this.mPlayTimes = i4;
                VideoReporter.reportSurfaceStep("startPlay", "waitingSurface", String.valueOf(i4), this.mAppContext);
                reattachSurface();
                final int iStartSurfaceTimeRunnable = this.mVideoReportLogic.startSurfaceTimeRunnable();
                final long jElapsedRealtime = SystemClock.elapsedRealtime();
                execAction(new Runnable() { // from class: com.tt.miniapp.video.base.TTBaseVideoController.7
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() {
                        BdpPool.cancelTask(iStartSurfaceTimeRunnable);
                        TTBaseVideoController.this.mVideoReportLogic.setDurationWaitingSurface(SystemClock.elapsedRealtime() - jElapsedRealtime);
                        TTBaseVideoController.this.doPlay(onVideoLogicEvent);
                    }
                });
            }
        } else {
            VideoLogger.i(this.TAG, "[StartVideo][SurfaceValid] start video internal");
            if (this.mVideoEngine != null) {
                SurfaceTexture surfaceTexture = this.mSurface;
                if (surfaceTexture != null) {
                    setSurface(surfaceTexture);
                }
                VideoModelWrap videoModelWrap3 = this.mPlayerEntity;
                if (videoModelWrap3 != null && (videoModelWrap3.prerender || videoModelWrap3.preRenderMode)) {
                    int i5 = videoModelWrap3.size;
                    if (i5 > 0) {
                        i2 = i5;
                    }
                    VideoLogger.i(this.TAG, "[StartVideo][SurfaceValid] prepare prerender video, size:", Integer.valueOf(i2), "mode:", Boolean.valueOf(videoModelWrap3.preRenderMode));
                    doPrepare(i2);
                } else {
                    VideoLogger.i(this.TAG, "[StartVideo][SurfaceValid] play normal video");
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("surfaceExist=");
                    if (this.mSurface != null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    sb2.append(z2);
                    String strRelease = StringBuilderCache.release(sb2);
                    int i6 = this.mPlayTimes + 1;
                    this.mPlayTimes = i6;
                    VideoReporter.reportSurfaceStep("startPlay", strRelease, String.valueOf(i6), this.mAppContext);
                    doPlay(onVideoLogicEvent);
                }
            }
        }
        this.mPendingSeekToPositionForRetry = -1;
        this.mSeekToCompleteWhenPause = false;
    }

    private boolean needRecreateVideoEngine(VideoModelWrap videoModelWrap, VideoModelWrap videoModelWrap2, boolean z) {
        if (!z && Objects.equals(videoModelWrap, videoModelWrap2)) {
            return false;
        }
        return true;
    }

    public void enterFullScreen(int i, VideoEvents.OnVideoLogicEvent.Action action, boolean z) {
        if (getVideoView() != null) {
            getEventsSubscriber().onEvent(new VideoEvents.OnVideoLogicEvent(action));
            getVideoView().enterFullScreen(i);
        }
    }

    private void notifyVideoDefaultSelectionInfo(VideoModelWrap videoModelWrap, VideoResolutionHelper.ResolutionInfo resolutionInfo, long j) {
        this.mVideoReportLogic.reportVideoSelectionResult(videoModelWrap, resolutionInfo, SystemClock.uptimeMillis() - j);
        if (!DebugUtil.isLocalTest()) {
            return;
        }
        VideoDebugPlugin.notifyDebugInfoChanged(this, 3, "default_strategy", ProfileManager.VERSION);
        if (videoModelWrap != null) {
            VideoDebugPlugin.notifyResolutionDebugInfoChanged(this, videoModelWrap.definition, resolutionInfo);
        }
    }

    @Override // com.ss.ttvideoengine.VideoEngineCallback
    public void onBufferStart(int i, int i2, int i3) {
        VideoLogger.i(this.TAG, "[PlayerCB] onBufferStart, reason:", Integer.valueOf(i), "afterFirstFrame:", Integer.valueOf(i2), "action:", Integer.valueOf(i3));
        this.mVideoReportLogic.recordVideoStuck(this.mPlayerEntity, i, i2, i3);
    }

    public void textureViewSizeChanged(SurfaceTexture surfaceTexture, int i, int i2) {
        VideoLogger.i(this.TAG, "[ComponentCB] textureViewSizeChanged, engine:", this.mVideoEngine, "surface:", this.mSurface, "width:", Integer.valueOf(i), "height:", Integer.valueOf(i2));
        if (this.mVideoEngine != null) {
            setSurface(surfaceTexture);
        }
        notifyVideoPluginEvent(new VideoCommonEvent(801));
    }

    public void onVideoSizeChanged(TTVideoEngine tTVideoEngine, int i, int i2) {
        String str;
        VideoRef videoRef;
        List<VideoInfo> list;
        VideoInfo videoInfo;
        int i3;
        int i4;
        int i5 = i;
        int i6 = i2;
        VideoModelWrap videoModelWrap = this.mPlayerEntity;
        if (videoModelWrap != null) {
            str = videoModelWrap.videoId;
        } else {
            str = null;
        }
        VideoLogger.i(this.TAG, "[PlayerCB] onVideoSizeChanged, videoId:", str, "width:", Integer.valueOf(i5), "height:", Integer.valueOf(i6));
        if (i5 > 0 && i6 > 0) {
            getEventsSubscriber().onEvent(new VideoEvents.OnVideoSizeChanged(str, i5, i6, this.mActualNum, this.mActualDen));
            VideoModel videoModel = this.mEngineFetchedVideoModel;
            if (videoModel != null && videoModel.getVideoRef() != null && (list = (videoRef = this.mEngineFetchedVideoModel.getVideoRef()).mVideoList) != null && list.size() > 0 && (i3 = (videoInfo = videoRef.mVideoList.get(0)).mVWidth) > 0 && (i4 = videoInfo.mVHeight) > 0) {
                double d = i5;
                double d2 = i6;
                double d3 = (i3 * 1.0d) / i4;
                if ((d * 1.0d) / d2 > d3) {
                    i6 = (int) (d / d3);
                } else {
                    i5 = (int) (d2 * d3);
                }
            }
            this.mActualViewWidth = i5;
            this.mActualViewHeight = i6;
            this.mVideoView.setVideoSize(i5, i6);
        }
    }

    @Override // com.tt.miniapp.video.base.ITTVideoController
    public void seekTo(int i, Boolean bool, VideoEvents.OnVideoLogicEvent.Action action) {
        boolean z;
        boolean zBooleanValue;
        LinkedList<Runnable> linkedList;
        VideoModelWrap videoModelWrap = this.mPlayerEntity;
        boolean z2 = false;
        if (videoModelWrap != null && ByteCastSourceManager.isCastReady(videoModelWrap.videoComponentId)) {
            long j = i;
            if (bool != null && bool.booleanValue()) {
                z2 = true;
            }
            ByteCastSourceManager.seekTo(j, z2);
            return;
        }
        getEventsSubscriber().onEvent(new VideoEvents.OnVideoLogicEvent(action));
        String str = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("seekTo: ");
        sb.append(i);
        BdpLogger.i(str, StringBuilderCache.release(sb));
        if (this.mVideoEngine == null) {
            return;
        }
        int iInnerGetDuration = innerGetDuration();
        if (iInnerGetDuration > 0) {
            if (i >= iInnerGetDuration) {
                this.mSeekToCompleteWhenPause = !isVideoPlaying();
            }
            if (!ComponentConfig.Companion.getRollbackVideoSeekFix() && (linkedList = this.mPendingActions) != null && !linkedList.isEmpty()) {
                z = true;
            } else {
                z = false;
            }
            if (bool == null) {
                if (!isVideoPlaying() && !isVideoPlaybackCompleted() && !z) {
                    zBooleanValue = true;
                } else {
                    zBooleanValue = false;
                }
            } else {
                zBooleanValue = bool.booleanValue();
            }
            if (!isVideoStarted()) {
                VideoEvents.OnVideoLogicEvent onVideoLogicEvent = new VideoEvents.OnVideoLogicEvent(VideoEvents.OnVideoLogicEvent.Action.START_BY_SEEK_COMPLETE);
                Bundle bundle = new Bundle();
                bundle.putBoolean("needPauseAfterSeek", zBooleanValue);
                onVideoLogicEvent.setData(bundle);
                startVideo(onVideoLogicEvent);
                if (zBooleanValue) {
                    pauseVideo(VideoEvents.OnVideoLogicEvent.Action.PAUSE_BY_SEEK_COMPLETE);
                }
            }
        }
        pauseProgressUpdate();
        if (VideoEvents.OnVideoLogicEvent.Action.SEEK_BY_OPERATE_CONTEXT.equals(action) || VideoEvents.OnVideoLogicEvent.Action.SEEK_BY_UI_CONTROL_OR_GESTURE.equals(action)) {
            z2 = true;
        }
        if (ComponentConfig.Companion.getVideoSeekDirtyReportBugfix()) {
            if (z2 && isVideoPlaying()) {
                this.mVideoReportLogic.recordVideoSeek(this.mPlayerEntity, i / 1000, action);
            }
        } else {
            this.mVideoReportLogic.recordVideoSeek(this.mPlayerEntity, i / 1000, action);
        }
        if (this.hasRenderStarted) {
            this.mSeekTime = i;
            this.mVideoEngine.seekTo(i, this.mSeekCompletionListener);
        } else {
            this.mPendingSeekAction = action;
            this.mPendingSeekToPositionBeforeRender = i;
            this.mVideoReportLogic.startRenderTimeRunnable();
        }
    }

    public static Pair<TTVideoEngine, Boolean> createVideoEngineInternal(BdpAppContext bdpAppContext, String str, VideoModelWrap videoModelWrap) {
        boolean z;
        String curRouteId;
        TTVideoEngineEventReporter.INSTANCE.init(bdpAppContext);
        TTVideoMDL.prepare(bdpAppContext, false, "TTBaseVideoController");
        Application applicationContext = bdpAppContext.getApplicationContext();
        Pair<TTVideoEngine, Boolean> orCreateVideoEngine = PreloadVideoMgr.INSTANCE.getOrCreateVideoEngine(applicationContext);
        TTVideoEngine first = orCreateVideoEngine.getFirst();
        JSONObject jSONObjectOptJSONObject = SettingsDAO.getJSONObject(applicationContext, Settings.BDP_VIDEO_CONFIG).optJSONObject("disable_video_seek_interrupt_appid");
        String appId = bdpAppContext.getAppInfo().getAppId();
        if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject.optBoolean(appId, false)) {
            BdpLogger.i("TTBaseVideoController", "disable seek interrupt");
            first.setIntOption(331, 0);
        }
        first.setIntOption(402, 1);
        TTVideoOptimizeLogic tTVideoOptimizeLogic = TTVideoOptimizeLogic.INSTANCE;
        tTVideoOptimizeLogic.openCodecPool(first);
        tTVideoOptimizeLogic.createAudioTraceEarly(first);
        tTVideoOptimizeLogic.optimizePts(first);
        tTVideoOptimizeLogic.initCodecName(first);
        tTVideoOptimizeLogic.applyCodecName(first);
        JSONObject settingJson = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("bdp_tma_video_experiment_1");
        if (settingJson != null && settingJson.optBoolean("enable_smart_seek", false)) {
            first.setIntOption(46000, settingJson.optInt("max_smart_seek_gap", Constants.ASSEMBLE_PUSH_RETRY_INTERVAL));
            first.setIntOption(596, 1);
            sEnableSmartSeek = true;
        } else {
            sEnableSmartSeek = false;
        }
        JSONObject settingJson2 = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("bdp_video_cache_config");
        JSONObject settingJson3 = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("bdp_video_cache_config_reversing_test");
        if (settingJson3 != null && settingJson3.optInt("open", 0) == 1) {
            BdpLogger.i("TTBaseVideoController", "createVideoEngineInternal: openReversingTest = true");
        } else if (settingJson2 != null && settingJson2.optInt("enable") == 1) {
            int currentWebViewId = ((MiniAppStatusService) bdpAppContext.getService(MiniAppStatusService.class)).getCurrentWebViewId();
            String str2 = InsertVideoPlayerApiHandler.Companion.getFirstVideoIdMap().get(Integer.valueOf(currentWebViewId));
            if (TextUtils.isEmpty(str2) || (!TextUtils.isEmpty(str2) && str2.equals(str))) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                if (settingJson2.optInt("first_video_enable") == 1) {
                    int iOptInt = settingJson2.optInt("first_video_default_stuck_buffer_size");
                    if (iOptInt > 0) {
                        first.setIntOption(118, iOptInt);
                    }
                    int iOptInt2 = settingJson2.optInt("first_video_max_stuck_buffer_size");
                    if (iOptInt2 > 0) {
                        first.setIntOption(202, iOptInt2);
                    }
                    if (settingJson2.optInt("first_video_notify_buffering_before_first_frame") == 1) {
                        first.setIntOption(322, 1);
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("cache config: first video, webviewId = ");
                    sb.append(currentWebViewId);
                    BdpLogger.i("TTBaseVideoController", StringBuilderCache.release(sb));
                }
            } else {
                int iOptInt3 = settingJson2.optInt("default_stuck_buffer_size");
                if (iOptInt3 > 0) {
                    first.setIntOption(118, iOptInt3);
                }
                int iOptInt4 = settingJson2.optInt("max_stuck_buffer_size");
                if (iOptInt4 > 0) {
                    first.setIntOption(202, iOptInt4);
                }
                if (settingJson2.optInt("notify_buffering_before_first_frame") == 1) {
                    first.setIntOption(322, 1);
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("cache config: other video, webviewId = ");
                sb2.append(currentWebViewId);
                BdpLogger.i("TTBaseVideoController", StringBuilderCache.release(sb2));
            }
        }
        setVideoLayout(first);
        first.setTag("miniapp");
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("miniapp_appid:");
        sb3.append(bdpAppContext.getAppInfo().getAppId());
        first.setSubTag(StringBuilderCache.release(sb3));
        if (videoModelWrap != null && bdpAppContext.getService(PageTimeline.class) != null) {
            IVideoEventLogger.VideoEventCustomInfo videoEventCustomInfo = IVideoEventLogger.VideoEventCustomInfo.VIDEOEVENT_CUSTOM_INFO_CUSTOM_PLAY_SESSION_ID;
            String str3 = videoModelWrap.routeId;
            if (str3 != null && !str3.isEmpty()) {
                curRouteId = videoModelWrap.routeId;
            } else {
                curRouteId = ((PageTimeline) bdpAppContext.getService(PageTimeline.class)).getCurRouteId();
            }
            first.setCustomInfo(videoEventCustomInfo, curRouteId);
        }
        return orCreateVideoEngine;
    }

    /* JADX WARN: Removed duplicated region for block: B:165:0x04be  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x04c9  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01cc  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0221  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void play(final com.tt.miniapp.component.nativeview.api.VideoModelWrap r27, boolean r28, boolean r29, boolean r30) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1992
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.video.base.TTBaseVideoController.play(com.tt.miniapp.component.nativeview.api.VideoModelWrap, boolean, boolean, boolean):void");
    }
}
