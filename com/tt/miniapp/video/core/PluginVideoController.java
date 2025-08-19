package com.tt.miniapp.video.core;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.util.ResUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.model.VideoRef;
import com.ss.ttvideoengine.utils.Error;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.cast.ByteCastSourceManager;
import com.tt.miniapp.cast.CastInfo;
import com.tt.miniapp.cast.IOnCastError;
import com.tt.miniapp.cast.SimpleCastManagerDialogStateChangedListener;
import com.tt.miniapp.cast.SimpleOnConnStatusChanged;
import com.tt.miniapp.component.nativeview.api.VideoModelWrap;
import com.tt.miniapp.component.nativeview.video.VideoEvents;
import com.tt.miniapp.video.base.TTBaseVideoController;
import com.tt.miniapp.video.callback.IVideoFullScreen;
import com.tt.miniapp.video.event.BaseVideoEventUploader;
import com.tt.miniapp.video.event.IVideoEventUploader;
import com.tt.miniapp.video.plugin.base.IVideoPlugin;
import com.tt.miniapp.video.plugin.base.IVideoPluginCommand;
import com.tt.miniapp.video.plugin.event.VideoCommonEvent;
import com.tt.miniapp.video.plugin.feature.cast.CastMaskPlugin;
import com.tt.miniapp.video.plugin.feature.toolbar.v2.VideoResolutionHelper;
import com.tt.miniapp.video.report.VideoReportLogic;
import com.tt.miniapp.video.transaction.SingleTransactionManager;
import com.tt.miniapp.video.view.widget.VideoTextureView;
import java.lang.ref.WeakReference;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONException;

/* loaded from: classes43.dex */
public class PluginVideoController extends TTBaseVideoController implements IVideoFullScreen {
    public String TAG;
    public WeakReference<Context> mContextRef;
    public boolean mInScreen;
    public PluginMediaViewLayout mMediaViewLayout;
    public final SimpleOnConnStatusChanged onCastConnStatusChangedListener;
    public final IOnCastError onCastError;

    public void interceptFullScreen(boolean z, VideoEvents.OnVideoLogicEvent.Action action) {
    }

    public void onLeaveScreen() {
    }

    @Override // com.tt.miniapp.video.plugin.base.IVideoPluginHost
    public MiniAppContext getHostMiniAppContext() {
        return getAppContext();
    }

    @Override // com.tt.miniapp.video.plugin.base.IVideoPluginHost
    public VideoGestureSupportViewGroup getPluginMainContainer() {
        PluginMediaViewLayout pluginMediaViewLayout = this.mMediaViewLayout;
        if (pluginMediaViewLayout != null) {
            return pluginMediaViewLayout.getPluginMainContainer();
        }
        return null;
    }

    public VideoTextureView getRenderView() {
        PluginMediaViewLayout pluginMediaViewLayout = this.mMediaViewLayout;
        if (pluginMediaViewLayout != null) {
            return pluginMediaViewLayout.getVideoView().getRenderView();
        }
        return null;
    }

    public void hideLoading() {
        notifyVideoPluginEvent(new VideoCommonEvent(115));
    }

    public boolean isContextValid() {
        WeakReference<Context> weakReference = this.mContextRef;
        if (weakReference != null && weakReference.get() != null) {
            return true;
        }
        return false;
    }

    public boolean onBackPressed() {
        return notifyVideoPluginEvent(new VideoCommonEvent(601));
    }

    @Override // com.tt.miniapp.video.base.TTBaseVideoController
    public void onBufferEnd() {
        super.onBufferEnd();
        notifyVideoPluginEvent(new VideoCommonEvent(107));
    }

    @Override // com.tt.miniapp.video.base.TTBaseVideoController
    public void onBufferStart() {
        super.onBufferStart();
        notifyVideoPluginEvent(new VideoCommonEvent(105));
    }

    public void onEnterScreen() {
        if (this.mInScreen) {
            return;
        }
        this.mInScreen = true;
    }

    @Override // com.tt.miniapp.video.base.TTBaseVideoController, com.tt.miniapp.video.base.ITTVideoController
    public void releaseMedia() {
        super.releaseMedia();
        notifyVideoPluginEvent(new VideoCommonEvent(101));
    }

    public void showLoading() {
        notifyVideoPluginEvent(new VideoCommonEvent(114));
    }

    @Override // com.tt.miniapp.video.plugin.base.IVideoPluginHost
    public Context getContext() {
        if (!isContextValid()) {
            return null;
        }
        return this.mContextRef.get();
    }

    public void showCastDevicesDialog() {
        long j;
        getEventsSubscriber().onEvent(new VideoEvents.OnVideoLogicEvent(VideoEvents.OnVideoLogicEvent.Action.SHOW_CAST_DEVICES_DIALOG_BY_UI_CONTROLS));
        VideoModelWrap videoModelWrap = this.mPlayerEntity;
        if (videoModelWrap == null || !ByteCastSourceManager.checkVideoUrlValid(videoModelWrap, getEventsSubscriber())) {
            return;
        }
        final boolean zIsVideoPlaying = isVideoPlaying();
        if (this.mCurrent != this.mDuration && !isComplete()) {
            j = this.mCurrent;
        } else {
            j = 0;
        }
        CastInfo.Builder builder = new CastInfo.Builder();
        builder.setCastVideoType(-101);
        builder.setMediaType(0);
        builder.setIsLocalFile(false);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.mPlayerEntity.videoComponentId);
        sb.append("");
        builder.setVideoComponentID(StringBuilderCache.release(sb));
        builder.setVideoUrl(this.mPlayerEntity.src);
        builder.setStartCastProgress(j);
        builder.setTotalDuration(this.mDuration);
        final boolean zIsFullScreen = isFullScreen();
        ByteCastSourceManager.showCastDeviceDialog(getAppContext(), zIsFullScreen, builder, true, new SimpleCastManagerDialogStateChangedListener() { // from class: com.tt.miniapp.video.core.PluginVideoController.4
            @Override // com.tt.miniapp.cast.SimpleCastManagerDialogStateChangedListener, com.tt.miniapp.cast.IOnCastDevicesDialogStateChangedListener
            public void onDialogShow() {
                PluginVideoController.this.reportCastStart();
                PluginVideoController.this.execCommand(2020);
            }

            @Override // com.tt.miniapp.cast.SimpleCastManagerDialogStateChangedListener, com.tt.miniapp.cast.IOnCastDevicesDialogStateChangedListener
            public void onDialogDismiss(boolean z) {
                if (!z && zIsVideoPlaying) {
                    PluginVideoController.this.execCommand(2019);
                }
            }

            @Override // com.tt.miniapp.cast.SimpleCastManagerDialogStateChangedListener, com.tt.miniapp.cast.IOnCastDevicesDialogStateChangedListener
            public void onCastDevicesSelected(CastInfo castInfo) {
                IVideoPlugin iVideoPluginFindPlugin = PluginVideoController.this.findPlugin(212);
                if (iVideoPluginFindPlugin != null) {
                    PluginVideoController.this.removePlugin(iVideoPluginFindPlugin);
                }
                CastMaskPlugin castMaskPlugin = new CastMaskPlugin(zIsFullScreen);
                PluginVideoController.this.addPlugin(castMaskPlugin);
                castMaskPlugin.initView(castInfo, zIsVideoPlaying, PluginVideoController.this.mPlayerEntity);
                PluginVideoController.this.execCommand(2019);
            }
        }, this.onCastError, this.onCastConnStatusChangedListener);
    }

    @Override // com.tt.miniapp.video.base.TTBaseVideoController
    public IVideoEventUploader createEventUploader(MiniAppContext miniAppContext) {
        return new BaseVideoEventUploader(miniAppContext) { // from class: com.tt.miniapp.video.core.PluginVideoController.3
            @Override // com.tt.miniapp.video.event.BaseVideoEventUploader
            public String type() {
                return "native";
            }
        };
    }

    @Override // com.tt.miniapp.video.base.TTBaseVideoController, com.ss.ttvideoengine.VideoEngineCallback
    public void onRenderStart(TTVideoEngine tTVideoEngine) {
        super.onRenderStart(tTVideoEngine);
        notifyVideoPluginEvent(new VideoCommonEvent(109));
    }

    @Override // com.tt.miniapp.video.base.TTBaseVideoController, com.tt.miniapp.video.base.ITTVideoController
    public void stopVideo(VideoEvents.OnVideoLogicEvent.Action action) {
        super.stopVideo(action);
        notifyVideoPluginEvent(new VideoCommonEvent(113));
    }

    public PluginVideoController(MiniAppContext miniAppContext) {
        super(miniAppContext);
        this.TAG = "video_PluginVideoController";
        this.onCastError = new IOnCastError() { // from class: com.tt.miniapp.video.core.PluginVideoController.1
            @Override // com.tt.miniapp.cast.IOnCastError
            public void onError(int i, int i2, String str) {
                int iHashCode;
                String format;
                PluginVideoController.this.getEventsSubscriber().onEvent(new VideoEvents.OnVideoError(str, 50, "F"));
                PluginVideoController pluginVideoController = PluginVideoController.this;
                IVideoEventUploader iVideoEventUploader = pluginVideoController.mEventUploader;
                if (iVideoEventUploader != null) {
                    VideoModelWrap videoModelWrap = pluginVideoController.mPlayerEntity;
                    Error error = new Error(str, i, i2);
                    TTVideoEngine tTVideoEngine = PluginVideoController.this.mVideoEngine;
                    if (tTVideoEngine != null) {
                        iHashCode = tTVideoEngine.hashCode();
                    } else {
                        iHashCode = 0;
                    }
                    boolean cached = PluginVideoController.this.mVideoReportLogic.getCached();
                    long cacheSize = PluginVideoController.this.mVideoReportLogic.getCacheSize();
                    if (VideoReportLogic.Companion.getUseEngineFileFormat()) {
                        format = PluginVideoController.this.getContainerFormat().getFormat();
                    } else {
                        format = "";
                    }
                    iVideoEventUploader.onError(videoModelWrap, error, iHashCode, cached, cacheSize, format);
                }
                PluginVideoController.this.reportCastError(i2);
            }
        };
        this.onCastConnStatusChangedListener = new SimpleOnConnStatusChanged() { // from class: com.tt.miniapp.video.core.PluginVideoController.2
            @Override // com.tt.miniapp.cast.SimpleOnConnStatusChanged, com.tt.miniapp.cast.IOnCastConnectionStatusChanged
            public void onCompletion() {
                PluginVideoController.this.getEventsSubscriber().onEvent(new VideoEvents.OnVideoEnded());
            }

            @Override // com.tt.miniapp.cast.SimpleOnConnStatusChanged, com.tt.miniapp.cast.IOnCastConnectionStatusChanged
            public void onPause() {
                PluginVideoController.this.getEventsSubscriber().onEvent(new VideoEvents.OnVideoPause());
            }

            @Override // com.tt.miniapp.cast.SimpleOnConnStatusChanged, com.tt.miniapp.cast.IOnCastConnectionStatusChanged
            public void onStart() {
                PluginVideoController.this.getEventsSubscriber().onEvent(new VideoEvents.OnVideoPlay(PluginVideoController.this.mVideoReportLogic));
            }

            @Override // com.tt.miniapp.cast.SimpleOnConnStatusChanged, com.tt.miniapp.cast.IOnCastConnectionStatusChanged
            public void onCastInfoUpdate(CastInfo castInfo) throws JSONException {
                VideoModelWrap videoModelWrap;
                if (castInfo == null) {
                    return;
                }
                String strVideoUrl = castInfo.videoUrl();
                if (TextUtils.isEmpty(strVideoUrl)) {
                    return;
                }
                String str = PluginVideoController.this.mPlayingVideoUrl;
                if ((str != null && str.equals(strVideoUrl)) || (videoModelWrap = PluginVideoController.this.mPlayerEntity) == null) {
                    return;
                }
                VideoModelWrap videoModelWrap2 = (VideoModelWrap) videoModelWrap.clone();
                videoModelWrap2.src = strVideoUrl;
                videoModelWrap2.autoplay = false;
                PluginVideoController.this.play(videoModelWrap2);
            }

            @Override // com.tt.miniapp.cast.SimpleOnConnStatusChanged, com.tt.miniapp.cast.IOnCastConnectionStatusChanged
            public void onSeekComplete(long j, long j2) {
                PluginVideoController.this.publishSeekCompleteEvent(j);
            }

            @Override // com.tt.miniapp.cast.SimpleOnConnStatusChanged, com.tt.miniapp.cast.IOnCastConnectionStatusChanged
            public void onCastProgressChanged(long j, long j2) {
                PluginVideoController.this.getEventsSubscriber().onEvent(new VideoEvents.OnVideoTimeUpdate((int) j, (int) j2));
            }
        };
    }

    @Override // com.tt.miniapp.video.base.TTBaseVideoController
    public void applyTagPrefix(String str) {
        super.applyTagPrefix(str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("PluginVideoController");
        this.TAG = StringBuilderCache.release(sb);
    }

    @Override // com.tt.miniapp.video.base.TTBaseVideoController, com.ss.ttvideoengine.VideoEngineCallback
    public void onError(Error error) {
        int i;
        String str;
        super.onError(error);
        SingleTransactionManager singleTransaction = SingleTransactionManager.Companion.getSingleTransaction();
        if (error != null) {
            i = error.code;
            str = error.description;
        } else {
            i = 0;
            str = null;
        }
        if (singleTransaction != null && singleTransaction.rollback(i, str)) {
            return;
        }
        notifyVideoPluginEvent(new VideoCommonEvent(110));
    }

    @Override // com.tt.miniapp.video.base.TTBaseVideoController, com.ss.ttvideoengine.VideoEngineCallback
    public void onPrepare(TTVideoEngine tTVideoEngine) {
        super.onPrepare(tTVideoEngine);
        notifyVideoPluginEvent(new VideoCommonEvent(100));
        VideoModelWrap videoModelWrap = this.mPlayerEntity;
        if (videoModelWrap != null) {
            if (!videoModelWrap.needSkipPosterOnceForLoop) {
                if (this.mShouldShowPosterWhenPrepare) {
                    Bundle bundle = new Bundle();
                    bundle.putString("poster", this.mPlayerEntity.poster);
                    notifyVideoPluginEvent(new VideoCommonEvent(208, bundle));
                    this.mShouldShowPosterWhenPrepare = false;
                    return;
                }
                return;
            }
            videoModelWrap.needSkipPosterOnceForLoop = false;
        }
    }

    @Override // com.tt.miniapp.video.base.TTBaseVideoController, com.ss.ttvideoengine.VideoEngineCallback
    public void onPrepared(TTVideoEngine tTVideoEngine) {
        super.onPrepared(tTVideoEngine);
        VideoCommonEvent videoCommonEvent = new VideoCommonEvent(108);
        if (this.mVideoEngine != null) {
            Bundle bundle = new Bundle();
            bundle.putInt("duration", innerGetDuration());
            videoCommonEvent.setArgs(bundle);
        }
        notifyVideoPluginEvent(videoCommonEvent);
    }

    @Override // com.tt.miniapp.video.base.TTBaseVideoController, com.ss.ttvideoengine.VideoEngineCallback
    public void onCompletion(TTVideoEngine tTVideoEngine) {
        super.onCompletion(tTVideoEngine);
        if (isVideoPlaybackCompleted() || this.mLastPlayCallIsPause) {
            VideoCommonEvent videoCommonEvent = new VideoCommonEvent(208);
            if (this.mPlayerEntity != null) {
                Bundle bundle = new Bundle();
                bundle.putString("poster", this.mPlayerEntity.poster);
                videoCommonEvent.setArgs(bundle);
            }
            notifyVideoPluginEvent(videoCommonEvent);
            VideoCommonEvent videoCommonEvent2 = new VideoCommonEvent(102);
            if (this.mVideoEngine != null) {
                Bundle bundle2 = new Bundle();
                bundle2.putInt("duration", innerGetDuration());
                videoCommonEvent2.setArgs(bundle2);
            }
            notifyVideoPluginEvent(videoCommonEvent2);
        }
    }

    private void changeResolution(Object obj) {
        final boolean z;
        SingleTransactionManager.Companion companion = SingleTransactionManager.Companion;
        if (companion.getSingleTransaction() != null) {
            BdpLogger.w(this.TAG, "changeResolution, SingleTransactionManager is not null, ignore", companion.getSingleTransaction());
            return;
        }
        Object[] objArr = (Object[]) obj;
        Object obj2 = objArr[0];
        final Resolution resolution = (Resolution) objArr[1];
        VideoResolutionHelper.ResolutionInfo[] resolutionInfoArr = (VideoResolutionHelper.ResolutionInfo[]) objArr[2];
        Resolution resolutionFixResolution = VideoResolutionHelper.fixResolution(resolution, resolutionInfoArr);
        final TTVideoEngine tTVideoEngine = this.mVideoEngine;
        if (resolutionInfoArr != null && resolutionInfoArr.length > 0 && TextUtils.isEmpty(resolutionInfoArr[0].url)) {
            z = true;
        } else {
            z = false;
        }
        String str = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("changeResolution, oldResolution = ");
        sb.append(obj2);
        sb.append(", newResolution = ");
        sb.append(resolution);
        sb.append(", fixedNewResolution = ");
        sb.append(resolutionFixResolution);
        sb.append(", isEncryptedVideo = ");
        sb.append(z);
        sb.append(", supportedResolutionInfoArray = ");
        sb.append(resolutionInfoArr);
        sb.append(", videoEngine = ");
        sb.append(tTVideoEngine);
        BdpLogger.i(str, StringBuilderCache.release(sb));
        companion.obtainTransaction(new SingleTransactionManager.Transaction() { // from class: com.tt.miniapp.video.core.PluginVideoController.5
            public Resolution mCurrentResolution;

            @Override // com.tt.miniapp.video.transaction.SingleTransactionManager.Transaction
            public void complete() {
                BdpLogger.i(PluginVideoController.this.TAG, "changeResolution, complete");
                PluginVideoController.this.notifyResolutionChanged(resolution, null);
                PluginVideoController.this.getEventsSubscriber().onEvent(new VideoEvents.OnVideoDefinitionChange(resolution.toString(VideoRef.TYPE_VIDEO).toUpperCase(Locale.getDefault()), "user"));
            }

            @Override // com.tt.miniapp.video.transaction.SingleTransactionManager.Transaction
            public void start() throws JSONException {
                Resolution resolution2;
                BdpLogger.i(PluginVideoController.this.TAG, "changeResolution, start");
                if (this.mCurrentResolution == null) {
                    resolution2 = PluginVideoController.this.mPlayerEntity.currentResolution;
                } else {
                    resolution2 = null;
                }
                this.mCurrentResolution = resolution2;
                if (z) {
                    tTVideoEngine.configResolution(resolution);
                    return;
                }
                PluginVideoController pluginVideoController = PluginVideoController.this;
                VideoModelWrap videoModelWrap = pluginVideoController.mPlayerEntity;
                if (videoModelWrap == null) {
                    return;
                }
                videoModelWrap.currentResolution = resolution;
                pluginVideoController.changeResolution();
            }

            @Override // com.tt.miniapp.video.transaction.SingleTransactionManager.Transaction
            public boolean rollback(int i, String str2) throws JSONException {
                String str3 = String.format(ResUtils.getString(R.string.__res_0x7f115b4d), Integer.valueOf(i));
                String str4 = PluginVideoController.this.TAG;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("changeResolution, rollback, hint = ");
                sb2.append(str3);
                BdpLogger.i(str4, StringBuilderCache.release(sb2));
                if (PluginVideoController.this.getContext() != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(PluginVideoController.this.getContext(), str3, 0));
                }
                PluginVideoController pluginVideoController = PluginVideoController.this;
                VideoModelWrap videoModelWrap = pluginVideoController.mPlayerEntity;
                if (videoModelWrap != null) {
                    videoModelWrap.currentResolution = this.mCurrentResolution;
                    pluginVideoController.changeResolution();
                }
                return true;
            }
        }).start();
    }

    @Override // com.tt.miniapp.video.plugin.base.BaseVideoPluginHost, com.tt.miniapp.video.plugin.base.IVideoPluginHost
    public void execCommand(int i) throws JSONException {
        if (i != 1002) {
            if (i != 1004) {
                if (i != 2007) {
                    if (i != 2008) {
                        if (i != 4001) {
                            if (i != 4002) {
                                switch (i) {
                                    case 2013:
                                        retry();
                                        break;
                                    case 2014:
                                        setIsMute(true, VideoEvents.OnVideoLogicEvent.Action.SET_MUTE_BY_UI_CONTROLS);
                                        break;
                                    case 2015:
                                        setIsMute(false, VideoEvents.OnVideoLogicEvent.Action.SET_MUTE_BY_UI_CONTROLS);
                                        break;
                                    default:
                                        switch (i) {
                                            case 2018:
                                                showCastDevicesDialog();
                                                break;
                                            case 2019:
                                                startVideo(VideoEvents.OnVideoLogicEvent.Action.START_BY_CAST_DIALOG_CLOSE);
                                                break;
                                            case 2020:
                                                pauseVideo(VideoEvents.OnVideoLogicEvent.Action.PAUSE_BY_CAST_DIALOG_SHOW);
                                                break;
                                        }
                                }
                            } else {
                                getEventsSubscriber().onEvent(new VideoEvents.OnVideoControlsToggle(false));
                            }
                        } else {
                            getEventsSubscriber().onEvent(new VideoEvents.OnVideoControlsToggle(true));
                        }
                    } else {
                        pauseVideo(VideoEvents.OnVideoLogicEvent.Action.PAUSE_BY_UI_CONTROLS_OR_GESTURE);
                    }
                } else {
                    startVideo(VideoEvents.OnVideoLogicEvent.Action.START_BY_UI_CONTROLS_OR_GESTURE);
                }
            } else if (isFullScreen() || isMediaKeepFullScreen()) {
                interceptFullScreen(false, VideoEvents.OnVideoLogicEvent.Action.EXIT_FULLSCREEN_BY_UI_CONTROLS);
            }
        } else {
            interceptFullScreen(!isFullScreen(), VideoEvents.OnVideoLogicEvent.Action.ENTER_FULLSCREEN_BY_UI_CONTROLS);
        }
        super.execCommand(i);
    }

    @Override // com.tt.miniapp.video.plugin.base.BaseVideoPluginHost, com.tt.miniapp.video.plugin.base.IVideoPluginHost
    public void execCommand(IVideoPluginCommand iVideoPluginCommand) {
        if (iVideoPluginCommand != null) {
            if (iVideoPluginCommand.getCommand() == 2009) {
                int i = Integer.parseInt(iVideoPluginCommand.getParams().toString());
                if (i >= 0) {
                    seekTo(i, null, VideoEvents.OnVideoLogicEvent.Action.SEEK_BY_UI_CONTROL_OR_GESTURE);
                }
            } else if (iVideoPluginCommand.getCommand() == 2016) {
                changePlaybackSpeed(((Float) iVideoPluginCommand.getParams()).floatValue(), true, false);
            } else if (iVideoPluginCommand.getCommand() == 2017) {
                changePlaybackSpeed(((Float) iVideoPluginCommand.getParams()).floatValue(), false, false);
            } else if (iVideoPluginCommand.getCommand() == 3006) {
                changeResolution(iVideoPluginCommand.getParams());
            } else if (iVideoPluginCommand.getCommand() == 5003) {
                JSONArray jSONArray = (JSONArray) iVideoPluginCommand.getParams();
                getEventsSubscriber().onEvent(new VideoEvents.OnVideoPlaybackRateListChange(jSONArray));
                getEventsSubscriber().onEvent(new VideoEvents.OnInternalVideoPlaybackRateListChange(jSONArray));
            }
        }
        super.execCommand(iVideoPluginCommand);
    }

    @Override // com.tt.miniapp.video.base.TTBaseVideoController, com.ss.ttvideoengine.VideoEngineCallback
    public void onBufferingUpdate(TTVideoEngine tTVideoEngine, int i) {
        super.onBufferingUpdate(tTVideoEngine, i);
        Bundle bundle = new Bundle();
        bundle.putInt("percent", i);
        notifyVideoPluginEvent(new VideoCommonEvent(106, bundle));
    }

    public void onFullScreen(boolean z, int i) {
        VideoCommonEvent videoCommonEvent = new VideoCommonEvent(202);
        Bundle bundle = new Bundle();
        bundle.putBoolean("fullscreen", z);
        bundle.putInt("orientation", i);
        videoCommonEvent.setArgs(bundle);
        notifyVideoPluginEvent(videoCommonEvent);
    }

    public void initMediaView(Context context, ViewGroup viewGroup) {
        this.mContextRef = new WeakReference<>(context);
        if (this.mMediaViewLayout == null) {
            this.mMediaViewLayout = new PluginMediaViewLayout(context);
        }
        setVideoView(this.mMediaViewLayout.getVideoView());
        getVideoView().setFullScreenCallback(this);
        notifyVideoPluginEvent(new VideoCommonEvent(CameraPositionSearchWaitTime.DEFAULT));
        viewGroup.addView(this.mMediaViewLayout, new ViewGroup.LayoutParams(-1, -1));
    }

    @Override // com.tt.miniapp.video.base.TTBaseVideoController, com.ss.ttvideoengine.VideoEngineCallback
    public void onPlaybackStateChanged(TTVideoEngine tTVideoEngine, int i) throws JSONException {
        super.onPlaybackStateChanged(tTVideoEngine, i);
        if (i == 1) {
            if (hasRenderStart() || !isNeedAutoPause()) {
                notifyVideoPluginEvent(new VideoCommonEvent(103));
                return;
            }
            return;
        }
        if (i != 2) {
            return;
        }
        notifyVideoPluginEvent(new VideoCommonEvent(104));
    }

    @Override // com.tt.miniapp.video.base.TTBaseVideoController
    public void onProgressAndTimeUpdate(int i, int i2) {
        super.onProgressAndTimeUpdate(i, i2);
        VideoCommonEvent videoCommonEvent = new VideoCommonEvent(111);
        Bundle bundle = new Bundle();
        bundle.putInt("duration", this.mDuration);
        bundle.putInt("position", this.mCurrent);
        videoCommonEvent.setArgs(bundle);
        notifyVideoPluginEvent(videoCommonEvent);
    }

    public void changePlaybackSpeed(float f, boolean z, boolean z2) {
        String str = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("changePlaybackRate, speed = ");
        sb.append(f);
        sb.append(" isUiControl = ");
        sb.append(z);
        BdpLogger.i(str, StringBuilderCache.release(sb));
        this.mPlaybackParams.setSpeed(f);
        TTVideoEngine tTVideoEngine = this.mVideoEngine;
        if (tTVideoEngine != null) {
            tTVideoEngine.setPlaybackParams(this.mPlaybackParams);
        }
        this.mSrHandler.onPlaybackRateChange(f);
        Bundle bundle = new Bundle();
        bundle.putFloat("speed", f);
        notifyVideoPluginEvent(new VideoCommonEvent(120, bundle));
        if (z2) {
            return;
        }
        if (z) {
            getEventsSubscriber().onEvent(new VideoEvents.OnVideoLogicEvent(VideoEvents.OnVideoLogicEvent.Action.SET_SPEED_BY_UI_CONTROLS));
        } else {
            getEventsSubscriber().onEvent(new VideoEvents.OnVideoLogicEvent(VideoEvents.OnVideoLogicEvent.Action.SET_SPEED_BY_OPERATE_CONTEXT));
        }
        getEventsSubscriber().onEvent(new VideoEvents.OnVideoPlaybackRate(f));
    }
}
