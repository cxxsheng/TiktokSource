package com.ss.android.videoshop.controller;

import X.C02GL;
import X.C0IM8;
import X.C0IPA;
import X.C1232900i4z;
import X.C1363140lT3;
import X.C1HSJ;
import X.C1HSL;
import X.C2330251G3g;
import X.C2351041Gtn;
import X.C2362191HSc;
import X.C2362271HSk;
import X.C2362311HSo;
import X.C2362331HSq;
import X.C2362381HSv;
import X.C469690INg;
import X.InterfaceC2362341HSr;
import X.InterfaceC2362351HSs;
import X.InterfaceC469440IMh;
import android.graphics.Bitmap;
import android.os.Message;
import android.text.TextUtils;
import android.util.Pair;
import android.util.SparseArray;
import android.view.Surface;
import android.view.SurfaceHolder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.videoshop.api.IPlayUrlConstructor;
import com.ss.android.videoshop.api.IVideoContext;
import com.ss.android.videoshop.api.IVideoEngineFactory;
import com.ss.android.videoshop.api.IVideoPlayListener;
import com.ss.android.videoshop.api.VideoShop;
import com.ss.android.videoshop.api.VideoStateInquirer;
import com.ss.android.videoshop.controller.AsyncVideoMsg;
import com.ss.android.videoshop.controller.VideoController;
import com.ss.android.videoshop.entity.PlayEntity;
import com.ss.android.videoshop.log.VideoTraceState;
import com.ss.android.videoshop.log.VideoTracer;
import com.ss.android.videoshop.log.tracer.LogTracer;
import com.ss.android.videoshop.log.tracer.PathID;
import com.ss.android.videoshop.settings.PlaySettings;
import com.ss.android.videoshop.utils.GlobalHandler;
import com.ss.texturerender.VideoSurface;
import com.ss.ttm.player.PlaybackParams;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.SeekCompletionListener;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.VideoEngineInfoListener;
import com.ss.ttvideoengine.VideoEngineInfos;
import com.ss.ttvideoengine.VideoInfoListener;
import com.ss.ttvideoengine.model.VideoInfo;
import com.ss.ttvideoengine.model.VideoModel;
import com.ss.ttvideoengine.model.VideoRef;
import com.ss.ttvideoengine.net.TTVNetClient;
import com.ss.ttvideoengine.utils.Error;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;

/* loaded from: classes48.dex */
public class VideoController extends C2351041Gtn implements C1HSJ, VideoInfoListener, VideoEngineInfoListener, InterfaceC469440IMh {
    public boolean asyncPosition;
    public boolean asyncRelease;
    public boolean autoQuality;
    public Resolution autoResolution;
    public int bufferCount;
    public int earDurationForLastLoop;
    public Error error;
    public boolean forceUseLitePlayer;
    public WeakHandler handler;
    public boolean loop;
    public int loopEarStayDuration;
    public int loopWatchedDuration;
    public SeekCompletionListener mSeekCompletionListener;
    public SurfaceHolder mSurfaceHolder;
    public VideoModel mVideoModel;
    public int mVideoViewType;
    public boolean mute;
    public boolean onErrorReceived;
    public C1232900i4z pendingActionManager;
    public boolean playCalled;
    public boolean playCompleted;
    public PlayEntity playEntity;
    public int playStartType;
    public PlaybackParams playbackParams;
    public int playerType;
    public boolean prepareCalled;
    public boolean prepared;
    public boolean preparing2Play;
    public int renderMode;
    public boolean renderStarted;
    public Resolution resolution;
    public int resolutionCount;
    public boolean seekToEnd;
    public boolean shouldMarkPushTime;
    public long startPlayPosition;
    public List<VideoInfo> supportedVideoInfoList;
    public Surface surface;
    public Resolution targetResolution;
    public boolean tryToInterceptPlay;
    public TTVNetClient ttvNetClient;
    public IVideoContext videoContext;
    public TTVideoEngine videoEngine;
    public IVideoEngineFactory videoEngineFactory;
    public SparseArray<VideoInfo> videoInfos;
    public InterfaceC2362341HSr videoPlayConfiger;
    public IVideoPlayListener videoPlayListener;
    public C1HSL videoStateInquirer;
    public int watchedDurationForLastLoop;
    public boolean rememberVideoPosition = true;
    public boolean canCountBuffer = true;
    public boolean releaseEngineEnabled = true;
    public String currentQualityDesc = "";
    public C2362311HSo dataSource = new C2362311HSo();
    public Map<String, VideoEngineInfos> videoEngineInfoMap = new HashMap();
    public C2362331HSq weakMaskInfo = new C0IM8(this) { // from class: X.1HSq
        public final WeakReference<VideoController> LIZ;

        {
            this.LIZ = new WeakReference<>(this);
        }

        @Override // X.C0IM8
        public final void LIZIZ(int i, int i2, String str) {
            VideoController videoController;
            WeakReference<VideoController> weakReference = this.LIZ;
            if (weakReference != null && (videoController = weakReference.get()) != null) {
                videoController.handleMaskInfoCallback(i, i2, str);
            }
        }
    };
    public C1363140lT3 mExternalSubtitlesInfo = new C1363140lT3(this);
    public long enginePoolsStartPos = -1;
    public boolean mVideoMethodOpt = false;
    public int mLastProgressUpdatePosition = 0;
    public boolean mStopToPlay = false;
    public Runnable playRunnable = new Runnable() { // from class: X.1HST
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            if (this.a.mVideoMethodOpt) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("playRunnable videoEngine:");
                sb.append(this.a.videoEngine);
                sb.append(", vid:");
                sb.append(this.a.playEntity.getVideoId());
                sb.append(", hashCode:");
                sb.append(this.a.hashCode());
                sb.append(", title:");
                sb.append(this.a.playEntity.getTitle());
                StringBuilderCache.release(sb);
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("playRunnable videoEngine:");
                sb2.append(this.a.videoEngine);
                sb2.append(", vid:");
                sb2.append(this.a.playEntity.getVideoId());
                sb2.append(", hashCode:");
                sb2.append(this.a.hashCode());
                sb2.append(", thread:");
                sb2.append(ThreadMethodProxy.currentThread());
                sb2.append(" title:");
                sb2.append(this.a.playEntity.getTitle());
                StringBuilderCache.release(sb2);
            }
            this.a.setEngineParamsAndPlay();
        }
    };
    public WeakHandler.IHandler handlerListener = new WeakHandler.IHandler() { // from class: X.1HSO
        @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
        public final void handleMsg(Message message) {
            int progressUpdateInterval;
            PlayEntity playEntity;
            boolean z = true;
            if (C1CE8.LIZ[AsyncVideoMsg.getMsg(message.what).ordinal()] == 1) {
                PlaySettings playSettings = this.a.getPlaySettings();
                if (playSettings != null && playSettings.getProgressUpdateInterval() > 0) {
                    progressUpdateInterval = playSettings.getProgressUpdateInterval();
                } else {
                    progressUpdateInterval = LivePhotoEditExperiments.DEFAULT;
                }
                if (this.a.videoEngine != null) {
                    Object obj = message.obj;
                    if (obj == null || !((Boolean) obj).booleanValue()) {
                        z = false;
                    }
                    int currentPosition = this.a.getCurrentPosition();
                    int duration = this.a.videoEngine.getDuration();
                    if (currentPosition >= duration) {
                        currentPosition = duration;
                    }
                    if (duration > 0 && (!z || currentPosition < progressUpdateInterval)) {
                        VideoController videoController = this.a;
                        if (videoController.videoPlayListener != null && !videoController.filterProgressUpdate(currentPosition)) {
                            VideoController videoController2 = this.a;
                            videoController2.videoPlayListener.onProgressUpdate(videoController2.videoStateInquirer, videoController2.playEntity, currentPosition, duration);
                        }
                    }
                    VideoController videoController3 = this.a;
                    if (!videoController3.playCompleted && currentPosition > 0 && (playEntity = videoController3.playEntity) != null && !TextUtils.isEmpty(playEntity.getVideoId())) {
                        C02GL.LIZIZ(currentPosition, this.a.playEntity.getVideoId(), this.a.shouldMarkPushTime);
                    }
                }
                if (!this.a.isVideoPlayCompleted() && this.a.isPlaying()) {
                    this.a.handler.sendMessageDelayed(this.a.handler.obtainMessage(AsyncVideoMsg.UPDATE_PROGRESS.getWhat()), progressUpdateInterval);
                }
            }
        }
    };

    private int getVideoSegmentFormatFlag(boolean z) {
        return z ? 2 : 4;
    }

    @Override // X.C1HSJ
    public List<VideoInfo> getAllVideoInfoList() {
        return this.supportedVideoInfoList;
    }

    @Override // X.C1HSJ
    public PlayEntity getPlayEntity() {
        return this.playEntity;
    }

    @Override // X.C1HSJ
    public int getPlayStartType() {
        return this.playStartType;
    }

    @Override // X.C1HSJ
    public PlaybackParams getPlaybackParams() {
        return this.playbackParams;
    }

    @Override // X.C1HSJ
    public Resolution getResolution() {
        return this.resolution;
    }

    @Override // X.C1HSJ
    public int getResolutionCount() {
        return this.resolutionCount;
    }

    @Override // X.C1HSJ
    public long getStartPlayPosition() {
        return this.startPlayPosition;
    }

    @Override // X.C1HSJ
    public TTVideoEngine getVideoEngine() {
        return this.videoEngine;
    }

    @Override // X.C1HSJ
    public SparseArray<VideoInfo> getVideoInfos() {
        return this.videoInfos;
    }

    @Override // X.C1HSJ
    public VideoModel getVideoModel() {
        return this.mVideoModel;
    }

    @Override // X.C1HSJ
    public VideoStateInquirer getVideoStateInquirer() {
        return this.videoStateInquirer;
    }

    @Override // X.C1HSJ
    public boolean isCurrentAutoQuality() {
        return this.autoQuality;
    }

    @Override // X.C1HSJ
    public boolean isLoop() {
        return this.loop;
    }

    @Override // X.C1HSJ
    public boolean isPlayed() {
        return this.playCalled;
    }

    @Override // X.C1HSJ
    public boolean isPrepared() {
        return this.prepared;
    }

    @Override // X.C1HSJ
    public boolean isReleaseEngineEnabled() {
        return this.releaseEngineEnabled;
    }

    @Override // X.C1HSJ
    public boolean isRenderStarted() {
        return this.renderStarted;
    }

    public boolean isTryToInterceptPlay() {
        return this.tryToInterceptPlay;
    }

    @Override // X.C1HSJ
    public int getCurrentPosition() {
        return getCurrentPosition(this.asyncPosition);
    }

    @Override // X.C1HSJ
    public boolean isReleased() {
        if (this.videoEngine == null) {
            return true;
        }
        return false;
    }

    @Override // X.C1HSJ
    public boolean isSupportRealAbr() {
        return isSupportRealAbr(this.mVideoModel);
    }

    private void onBufferEnd() {
        IVideoPlayListener iVideoPlayListener = this.videoPlayListener;
        if (iVideoPlayListener != null) {
            iVideoPlayListener.onBufferEnd(this.videoStateInquirer, this.playEntity);
        }
    }

    private void pauseProgressUpdate() {
        WeakHandler weakHandler = this.handler;
        if (weakHandler != null) {
            QmiHandler.removeMessages2(weakHandler, AsyncVideoMsg.UPDATE_PROGRESS.getWhat());
        }
    }

    @Override // X.C1HSJ
    public void clearSurfaceIfUseSurfaceView() {
        TTVideoEngine tTVideoEngine = this.videoEngine;
        if (tTVideoEngine != null) {
            tTVideoEngine.setSurfaceSync(null);
        }
    }

    @Override // X.C1HSJ
    public int getDuration() {
        TTVideoEngine tTVideoEngine = this.videoEngine;
        if (tTVideoEngine != null) {
            return tTVideoEngine.getDuration();
        }
        return 0;
    }

    @Override // X.C1HSJ
    public int getEarDurationForLastLoop() {
        if (this.videoEngine != null) {
            return this.earDurationForLastLoop;
        }
        return 0;
    }

    @Override // X.C1HSJ
    public float getMaxVolume() {
        TTVideoEngine tTVideoEngine = this.videoEngine;
        if (tTVideoEngine != null) {
            return tTVideoEngine.getMaxVolume();
        }
        return 0.0f;
    }

    public PlaySettings getPlaySettings() {
        PlayEntity playEntity = this.playEntity;
        if (playEntity != null) {
            return playEntity.getPlaySettings();
        }
        return null;
    }

    @Override // X.C1HSJ
    public float getVolume() {
        TTVideoEngine tTVideoEngine = this.videoEngine;
        if (tTVideoEngine != null) {
            return tTVideoEngine.getVolume();
        }
        return 0.0f;
    }

    @Override // X.C1HSJ
    public int getWatchedDuration() {
        TTVideoEngine tTVideoEngine = this.videoEngine;
        if (tTVideoEngine != null) {
            return tTVideoEngine.getWatchedDuration();
        }
        return 0;
    }

    @Override // X.C1HSJ
    public int getWatchedDurationForLastLoop() {
        if (this.videoEngine != null) {
            return this.watchedDurationForLastLoop;
        }
        return 0;
    }

    @Override // X.C1HSJ
    public boolean isDashSource() {
        TTVideoEngine tTVideoEngine = this.videoEngine;
        if (tTVideoEngine != null && tTVideoEngine.isDashSource()) {
            return true;
        }
        return false;
    }

    @Override // X.C1HSJ
    public boolean isError() {
        TTVideoEngine tTVideoEngine = this.videoEngine;
        if (tTVideoEngine == null || tTVideoEngine.getPlaybackState() != 3) {
            return false;
        }
        return true;
    }

    @Override // X.C1HSJ
    public boolean isLoading() {
        TTVideoEngine tTVideoEngine = this.videoEngine;
        if (tTVideoEngine != null && tTVideoEngine.getLoadState() == 2) {
            return true;
        }
        return false;
    }

    @Override // X.C1HSJ
    public boolean isPaused() {
        TTVideoEngine tTVideoEngine = this.videoEngine;
        if (tTVideoEngine == null || tTVideoEngine.getPlaybackState() != 2) {
            return false;
        }
        return true;
    }

    @Override // X.C1HSJ
    public boolean isPlayUsedSR() {
        TTVideoEngine tTVideoEngine = this.videoEngine;
        if (tTVideoEngine != null) {
            return tTVideoEngine.isplaybackUsedSR();
        }
        return false;
    }

    @Override // X.C1HSJ
    public boolean isPlaying() {
        TTVideoEngine tTVideoEngine = this.videoEngine;
        if (tTVideoEngine == null || tTVideoEngine.getPlaybackState() != 1) {
            return false;
        }
        return true;
    }

    @Override // X.C1HSJ
    public boolean isShouldPlay() {
        TTVideoEngine tTVideoEngine = this.videoEngine;
        if (tTVideoEngine != null && tTVideoEngine.isShouldPlay()) {
            return true;
        }
        return false;
    }

    @Override // X.C1HSJ
    public boolean isStarted() {
        TTVideoEngine tTVideoEngine = this.videoEngine;
        if (tTVideoEngine != null) {
            return tTVideoEngine.isStarted();
        }
        return false;
    }

    @Override // X.C1HSJ
    public boolean isSystemPlayer() {
        TTVideoEngine tTVideoEngine = this.videoEngine;
        if (tTVideoEngine != null && tTVideoEngine.isSystemPlayer()) {
            return true;
        }
        return false;
    }

    @Override // X.C1HSJ
    public boolean isUseSurfaceView() {
        int i = this.mVideoViewType;
        if (i == 1 || i == 2) {
            return true;
        }
        return false;
    }

    @Override // X.C1HSJ
    public boolean isVideoPlayCompleted() {
        if (this.videoEngine != null && this.playCompleted) {
            return true;
        }
        return false;
    }

    @Override // X.C1HSJ
    public void resumeProgressUpdate() {
        WeakHandler weakHandler = this.handler;
        if (weakHandler != null) {
            weakHandler.sendEmptyMessage(AsyncVideoMsg.UPDATE_PROGRESS.getWhat());
        }
    }

    private void clearSurfaceOrSurfaceHolder() {
        int i = this.mVideoViewType;
        if (i != 0 && i != 2) {
            this.videoEngine.setSurfaceHolder(null);
        } else {
            this.videoEngine.setSurface(null);
        }
    }

    private void init() {
        this.videoStateInquirer = new C1HSL(this, this.videoContext);
        this.videoEngineFactory = new C2362381HSv();
        this.videoPlayConfiger = new C2362271HSk();
        this.pendingActionManager = new C1232900i4z();
    }

    private void setSurfaceOrSurfaceHolder() {
        int i = this.mVideoViewType;
        if (i == 0) {
            this.videoEngine.setSurface(this.surface);
        } else if (i == 2) {
            this.videoEngine.setSurfaceSync(this.surface);
        } else {
            this.videoEngine.setSurfaceHolder(this.mSurfaceHolder);
        }
    }

    @Override // X.C1HSJ
    public Bitmap captureVideoCurrentFrame() {
        TTVideoEngine tTVideoEngine;
        if (!isReleased() && (tTVideoEngine = this.videoEngine) != null) {
            return tTVideoEngine.saveFrame();
        }
        return null;
    }

    @Override // X.C1HSJ
    public Resolution getAutoResolution() {
        Resolution currentResolution;
        TTVideoEngine tTVideoEngine = this.videoEngine;
        if (tTVideoEngine != null && (currentResolution = tTVideoEngine.getCurrentResolution()) != null && this.autoResolution != currentResolution) {
            this.autoResolution = currentResolution;
        }
        return this.autoResolution;
    }

    private void onBufferStart() {
        IVideoPlayListener iVideoPlayListener = this.videoPlayListener;
        if (iVideoPlayListener != null) {
            iVideoPlayListener.onBufferStart(this.videoStateInquirer, this.playEntity);
        }
        if (this.canCountBuffer) {
            this.bufferCount++;
        } else {
            this.canCountBuffer = true;
        }
        IVideoPlayListener iVideoPlayListener2 = this.videoPlayListener;
        if (iVideoPlayListener2 != null) {
            iVideoPlayListener2.onBufferCount(this.videoStateInquirer, this.playEntity, this.bufferCount);
        }
    }

    public void cleanVideoEngine() {
        TTVideoEngine tTVideoEngine = this.videoEngine;
        if (tTVideoEngine != null) {
            tTVideoEngine.setNetworkClient(null);
            this.videoEngine.setVideoEngineSimpleCallback(null);
            this.videoEngine.setVideoInfoListener(null);
            this.videoEngine.setMaskInfoListener(null);
            this.videoEngine.setSubInfoCallBack(null);
        }
        TTVideoEngine tTVideoEngine2 = this.videoEngine;
        if (tTVideoEngine2 != null) {
            TTVNetClient tTVNetClient = this.ttvNetClient;
            if (tTVNetClient != null) {
                tTVideoEngine2.setNetworkClient(tTVNetClient);
            }
            this.videoEngine.setVideoEngineSimpleCallback(this);
            this.videoEngine.setVideoInfoListener(this);
        }
        this.videoEngine = null;
    }

    @Override // X.C1HSJ
    public C2362191HSc fetchVideoSnapshotInfo() {
        C2362191HSc c2362191HSc = new C2362191HSc();
        c2362191HSc.LIZ = this.videoEngine;
        c2362191HSc.LIZIZ = this.playCompleted;
        c2362191HSc.LIZJ = this.playEntity;
        Resolution resolution = this.resolution;
        c2362191HSc.LIZLLL = resolution;
        c2362191HSc.LJ = this.resolutionCount;
        c2362191HSc.LJFF = this.playbackParams;
        SparseArray<VideoInfo> sparseArray = this.videoInfos;
        c2362191HSc.LJI = sparseArray;
        if (sparseArray != null && resolution != null) {
            sparseArray.get(resolution.getIndex());
        }
        c2362191HSc.LJII = this.loop;
        c2362191HSc.LJIIJ = this.asyncRelease;
        return c2362191HSc;
    }

    @Override // X.C1HSJ
    public String getCurrentQualityDesc() {
        TTVideoEngine tTVideoEngine;
        TTVideoEngine tTVideoEngine2 = this.videoEngine;
        if (tTVideoEngine2 != null && !TextUtils.isEmpty(tTVideoEngine2.getCurrentQualityDesc())) {
            return this.videoEngine.getCurrentQualityDesc();
        }
        if (TextUtils.isEmpty(this.currentQualityDesc) && (tTVideoEngine = this.videoEngine) != null && tTVideoEngine.getCurrentResolution() != null && this.mVideoModel != null) {
            this.currentQualityDesc = (String) ((ConcurrentHashMap) C469690INg.LIZ).get(this.videoEngine.getCurrentResolution());
        }
        return this.currentQualityDesc;
    }

    private List<String> geRealSupportedQualityInfos() {
        String[] strArrSupportedQualityInfos;
        TTVideoEngine tTVideoEngine = this.videoEngine;
        if (tTVideoEngine != null && (strArrSupportedQualityInfos = tTVideoEngine.supportedQualityInfos()) != null && strArrSupportedQualityInfos.length > 0 && (strArrSupportedQualityInfos.length != 1 || !TextUtils.isEmpty(strArrSupportedQualityInfos[0]))) {
            return Arrays.asList(strArrSupportedQualityInfos);
        }
        ArrayList arrayList = new ArrayList();
        VideoModel videoModel = this.mVideoModel;
        if (videoModel != null && videoModel.getVideoInfoList() != null) {
            for (VideoInfo videoInfo : this.mVideoModel.getVideoInfoList()) {
                if (videoInfo != null) {
                    String valueStr = videoInfo.getValueStr(32);
                    if (!TextUtils.isEmpty(valueStr)) {
                        arrayList.add(valueStr);
                    }
                }
            }
        }
        return arrayList;
    }

    private void releaseEngineWhenErr() {
        Error error;
        int i;
        if (this.onErrorReceived) {
            if (this.videoEngine != null && (error = this.error) != null && (i = error.internalCode) != 10408 && i != 50401) {
                LogTracer.INS.addTrace(this.playEntity, C2330251G3g.LIZIZ("VCErrRelease", PathID.PLAY, 0));
                IVideoEngineFactory iVideoEngineFactory = this.videoEngineFactory;
                if (iVideoEngineFactory instanceof InterfaceC2362351HSs) {
                    ((InterfaceC2362351HSs) iVideoEngineFactory).LIZIZ();
                }
                if (this.asyncRelease) {
                    this.videoEngine.releaseAsync();
                } else {
                    this.videoEngine.release();
                }
                clearVideoEngineListeners(this.videoEngine);
                this.videoEngine = null;
                VideoTracer.INS.trace(this.playEntity, VideoTraceState.CONTROLLER_RELEASE_ENGINE_WHEN_ERR, null, this.error, this.videoStateInquirer);
            }
            this.error = null;
        }
    }

    @Override // X.C1HSJ
    public void pause() {
        String videoId;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("pause_video vid:");
        PlayEntity playEntity = this.playEntity;
        String title = "entity null";
        if (playEntity == null) {
            videoId = "entity null";
        } else {
            videoId = playEntity.getVideoId();
        }
        sb.append(videoId);
        sb.append(" hashCode:");
        sb.append(hashCode());
        sb.append(" title:");
        PlayEntity playEntity2 = this.playEntity;
        if (playEntity2 != null) {
            title = playEntity2.getTitle();
        }
        sb.append(title);
        StringBuilderCache.release(sb);
        VideoTracer.INS.trace(this.playEntity, VideoTraceState.CONTROLLER_PAUSE, null, null, this.videoStateInquirer);
        LogTracer.INS.addTrace(this.playEntity, C2330251G3g.LIZIZ("VCPause", PathID.PLAY, 6));
        TTVideoEngine tTVideoEngine = this.videoEngine;
        if (tTVideoEngine != null) {
            tTVideoEngine.pause();
        }
        pauseProgressUpdate();
        this.pendingActionManager.LIZ();
    }

    public void setEngineParamsAndPlay() {
        VideoTracer.INS.trace(this.playEntity, VideoTraceState.CONTROLLER_SET_PARAMS_AND_PLAY, null, null, this.videoStateInquirer);
        setEngineParams();
        IVideoPlayListener iVideoPlayListener = this.videoPlayListener;
        if (iVideoPlayListener != null && !this.preparing2Play) {
            if (this.onErrorReceived) {
                iVideoPlayListener.onVideoRetry(this.videoStateInquirer, this.playEntity);
            } else if (isVideoPlayCompleted()) {
                this.videoPlayListener.onVideoReplay(this.videoStateInquirer, this.playEntity);
            }
        }
        setSurfaceOrSurfaceHolder();
        this.enginePoolsStartPos = -1L;
        this.onErrorReceived = false;
        doPlay();
    }

    @Override // X.C1HSJ
    public List<String> supportedQualityInfos() {
        String[] strArrSupportedQualityInfos;
        TTVideoEngine tTVideoEngine = this.videoEngine;
        if (tTVideoEngine != null && (strArrSupportedQualityInfos = tTVideoEngine.supportedQualityInfos()) != null && strArrSupportedQualityInfos.length > 0 && (strArrSupportedQualityInfos.length != 1 || !TextUtils.isEmpty(strArrSupportedQualityInfos[0]))) {
            return Arrays.asList(strArrSupportedQualityInfos);
        }
        ArrayList arrayList = new ArrayList();
        VideoModel videoModel = this.mVideoModel;
        if (videoModel != null && videoModel.getVideoInfoList() != null) {
            for (VideoInfo videoInfo : this.mVideoModel.getVideoInfoList()) {
                if (videoInfo != null) {
                    String valueStr = videoInfo.getValueStr(32);
                    if (!TextUtils.isEmpty(valueStr)) {
                        arrayList.add(valueStr);
                    } else {
                        String str = (String) ((ConcurrentHashMap) C469690INg.LIZ).get(videoInfo.getResolution());
                        if (!TextUtils.isEmpty(str) && !arrayList.contains(str)) {
                            arrayList.add(str);
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.1HSq] */
    public VideoController() {
        WeakHandler weakHandler = new WeakHandler(this.handlerListener);
        QmiHandler.setName2(weakHandler, "VideoController_<init>_handler");
        this.handler = weakHandler;
        this.mSeekCompletionListener = new SeekCompletionListener() { // from class: X.1HT1
            @Override // com.ss.ttvideoengine.SeekCompletionListener
            public final void onCompletion(boolean z) {
                this.a.onSeekComplete(z);
            }
        };
        init();
    }

    @Override // X.C1HSJ
    public VideoInfo getCurrentVideoInfo() {
        TTVideoEngine tTVideoEngine = this.videoEngine;
        if (tTVideoEngine != null && !TextUtils.isEmpty(tTVideoEngine.getCurrentQualityDesc()) && this.supportedVideoInfoList != null) {
            String currentQualityDesc = this.videoEngine.getCurrentQualityDesc();
            for (VideoInfo videoInfo : this.supportedVideoInfoList) {
                if (currentQualityDesc.equals(videoInfo.getValueStr(32))) {
                    return videoInfo;
                }
            }
        }
        Resolution resolution = getResolution();
        if (resolution == Resolution.Auto) {
            resolution = getAutoResolution();
        }
        if (this.videoInfos != null && resolution != null) {
            for (int i = 0; i < this.videoInfos.size(); i++) {
                VideoInfo videoInfoValueAt = this.videoInfos.valueAt(i);
                if (videoInfoValueAt != null && videoInfoValueAt.getResolution() == resolution && videoInfoValueAt.getMediatype() == VideoRef.TYPE_VIDEO) {
                    return videoInfoValueAt;
                }
            }
            for (int i2 = 0; i2 < this.videoInfos.size(); i2++) {
                VideoInfo videoInfoValueAt2 = this.videoInfos.valueAt(i2);
                if (videoInfoValueAt2 != null && videoInfoValueAt2.getResolution() == resolution) {
                    return videoInfoValueAt2;
                }
            }
            return null;
        }
        return null;
    }

    @Override // X.C1HSJ
    public void prepare() {
        if (this.playEntity != null && !this.playCalled && !this.prepareCalled) {
            if (this.mVideoMethodOpt) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("prepare videoEngine:");
                sb.append(this.videoEngine);
                sb.append(", vid:");
                sb.append(this.playEntity.getVideoId());
                sb.append(", hashCode:");
                sb.append(hashCode());
                sb.append(", title:");
                sb.append(this.playEntity.getTitle());
                StringBuilderCache.release(sb);
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("prepare videoEngine:");
                sb2.append(this.videoEngine);
                sb2.append(", vid:");
                sb2.append(this.playEntity.getVideoId());
                sb2.append(", hashCode:");
                sb2.append(hashCode());
                sb2.append(", thread:");
                sb2.append(ThreadMethodProxy.currentThread());
                sb2.append(" title:");
                sb2.append(this.playEntity.getTitle());
                StringBuilderCache.release(sb2);
            }
            VideoTracer videoTracer = VideoTracer.INS;
            videoTracer.trace(this.playEntity, VideoTraceState.CONTROLLER_PREPARE, null, null, this.videoStateInquirer);
            releaseEngineWhenErr();
            if (this.videoEngine == null) {
                resetEngine(true);
                setEngineSource(1);
            }
            setEngineParams();
            int i = this.mVideoViewType;
            if (i == 0) {
                this.videoEngine.setSurface(this.surface);
            } else if (i == 2) {
                this.videoEngine.setSurfaceSync(this.surface);
            } else {
                this.videoEngine.setSurfaceHolder(null);
            }
            this.enginePoolsStartPos = -1L;
            this.onErrorReceived = false;
            if (this.videoEngine != null) {
                LogTracer.INS.addTrace(this.playEntity, C2330251G3g.LIZIZ("VCPrepare", PathID.PLAY, 6));
                this.prepareCalled = true;
                this.videoEngine.prepare();
                videoTracer.trace(this.playEntity, VideoTraceState.CONTROLLER_ENGINE_PREPARE, null, null, this.videoStateInquirer);
            }
        }
    }

    private void doPlay() {
        String str;
        InterfaceC2362341HSr interfaceC2362341HSr;
        if (this.videoEngine != null) {
            try {
                if (this.tryToInterceptPlay && ((this.videoInfos != null || this.supportedVideoInfoList != null) && (interfaceC2362341HSr = this.videoPlayConfiger) != null && interfaceC2362341HSr.interceptPlay(NetworkUtils.getNetworkTypeFast(VideoShop.getAppContext())))) {
                    VideoTracer.INS.trace(this.playEntity, VideoTraceState.CONTROLLER_INTERCEPT_DO_PLAY, null, null, this.videoStateInquirer);
                    return;
                }
                if (isVideoPlayCompleted()) {
                    this.playStartType = 3;
                    str = "replay";
                } else if (isPaused()) {
                    this.playStartType = 2;
                    str = "pause2play";
                } else if (this.preparing2Play) {
                    this.playStartType = 5;
                    str = "preparing2play";
                } else if (this.prepared) {
                    this.playStartType = 4;
                    str = "prepared2play";
                } else if (this.mStopToPlay) {
                    this.playStartType = 6;
                    str = "stop2play";
                } else {
                    this.playStartType = 1;
                    str = "release2play";
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("doPlay mute:");
                sb.append(this.mute);
                StringBuilderCache.release(sb);
                this.videoEngine.setIsMute(this.mute);
                setRenderMode(this.renderMode);
                this.videoEngine.setLooping(this.loop);
                this.playCompleted = false;
                if (!this.mVideoMethodOpt) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("play volume:");
                    sb2.append(this.videoEngine.getVolume());
                    sb2.append(" max volume:");
                    sb2.append(this.videoEngine.getMaxVolume());
                    StringBuilderCache.release(sb2);
                }
                if (this.prepareCalled) {
                    this.videoEngine.setIntOption(100, 1);
                }
                C2330251G3g c2330251G3gLIZIZ = C2330251G3g.LIZIZ("EnginePlay", PathID.PLAY, 6);
                if (c2330251G3gLIZIZ != null) {
                    c2330251G3gLIZIZ.LIZ("type", str);
                    LogTracer.INS.addTrace(this.playEntity, c2330251G3gLIZIZ);
                }
                this.videoEngine.play();
                IVideoPlayListener iVideoPlayListener = this.videoPlayListener;
                if (iVideoPlayListener != null && !this.preparing2Play) {
                    iVideoPlayListener.onEnginePlayStart(this.videoStateInquirer, this.playEntity, this.playStartType);
                }
                VideoTracer.INS.trace(this.playEntity, VideoTraceState.CONTROLLER_DO_ENGINE_PLAY, null, null, this.videoStateInquirer);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.videoshop.con2.VideoController", "dopl", "java/lang/Exception", ProfileManager.VERSION);
                Logger.throwException(e);
            }
        }
    }

    private void setEngineParams() {
        LogTracer.INS.addTrace(this.playEntity, C2330251G3g.LIZIZ("VCSetEngineParams", PathID.PLAY, 0));
        if (this.mVideoMethodOpt) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("videoEngine setPlayAPIVersion. videoEngine:");
            sb.append(this.videoEngine);
            sb.append(", vid:");
            sb.append(this.playEntity.getVideoId());
            sb.append(", hashCode:");
            sb.append(hashCode());
            StringBuilderCache.release(sb);
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("videoEngine setPlayAPIVersion. videoEngine:");
            sb2.append(this.videoEngine);
            sb2.append(", vid:");
            sb2.append(this.playEntity.getVideoId());
            sb2.append(", hashCode:");
            sb2.append(hashCode());
            sb2.append(", thread:");
            sb2.append(ThreadMethodProxy.currentThread());
            StringBuilderCache.release(sb2);
        }
        if (this.playEntity.getPlayApiVersion() == 2) {
            this.videoEngine.setPlayAPIVersion(2, this.playEntity.getPlayAuthToken());
        } else if (!TextUtils.isEmpty(this.playEntity.getAuthorization())) {
            this.videoEngine.setPlayAPIVersion(1, this.playEntity.getAuthorization());
        } else {
            this.videoEngine.setPlayAPIVersion(0, "");
        }
        if (TextUtils.isEmpty(this.playEntity.getTag())) {
            this.videoEngine.setTag("");
        } else {
            this.videoEngine.setTag(this.playEntity.getTag());
        }
        if (TextUtils.isEmpty(this.playEntity.getSubTag())) {
            this.videoEngine.setSubTag("");
        } else {
            this.videoEngine.setSubTag(this.playEntity.getSubTag());
        }
        if (this.playEntity.getDataSource() != null) {
            this.videoEngine.setDataSource(this.playEntity.getDataSource());
        } else {
            this.videoEngine.setDataSource(this.dataSource);
        }
        if (!TextUtils.isEmpty(this.playEntity.getEnCodedKey())) {
            this.videoEngine.setEncodedKey(this.playEntity.getEnCodedKey());
        } else {
            this.videoEngine.setEncodedKey("");
        }
        if (!TextUtils.isEmpty(this.playEntity.getDecryptionKey())) {
            this.videoEngine.setDecryptionKey(this.playEntity.getDecryptionKey());
        } else {
            this.videoEngine.setDecryptionKey("");
        }
        PlaybackParams playbackParams = this.playbackParams;
        if (playbackParams != null) {
            this.videoEngine.setPlaybackParams(playbackParams);
        }
    }

    @Override // X.C1HSJ
    public void release() throws JSONException {
        PlayEntity playEntity;
        if (isReleased()) {
            return;
        }
        this.pendingActionManager.LIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("releaseEngineEnabled:");
        sb.append(this.releaseEngineEnabled);
        sb.append(", asyncRelease:");
        sb.append(this.asyncRelease);
        sb.append(", vid:");
        sb.append(this.playEntity.getVideoId());
        sb.append(" title:");
        sb.append(this.playEntity.getTitle());
        StringBuilderCache.release(sb);
        VideoTracer.INS.trace(this.playEntity, VideoTraceState.CONTROLLER_RELEASE, null, null, this.videoStateInquirer);
        TTVideoEngine tTVideoEngine = this.videoEngine;
        if (tTVideoEngine != null) {
            int intOption = tTVideoEngine.getIntOption(83) + this.videoEngine.getIntOption(84);
            this.watchedDurationForLastLoop = this.videoEngine.getWatchedDuration() - this.loopWatchedDuration;
            this.earDurationForLastLoop = intOption - this.loopEarStayDuration;
        }
        IVideoPlayListener iVideoPlayListener = this.videoPlayListener;
        if (iVideoPlayListener != null) {
            iVideoPlayListener.onVideoPreRelease(this.videoStateInquirer, this.playEntity);
        }
        pauseProgressUpdate();
        if (!this.playCompleted) {
            long currentPosition = getCurrentPosition();
            if (currentPosition > 0 && (playEntity = this.playEntity) != null && !TextUtils.isEmpty(playEntity.getVideoId())) {
                C02GL.LIZIZ(currentPosition, this.playEntity.getVideoId(), this.shouldMarkPushTime);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Release Vid:");
                sb2.append(this.playEntity.getVideoId());
                sb2.append(" Push Pos:");
                sb2.append(currentPosition);
                StringBuilderCache.release(sb2);
            }
        }
        this.prepared = false;
        this.playCompleted = false;
        Object obj = null;
        this.resolution = null;
        this.loopWatchedDuration = 0;
        this.watchedDurationForLastLoop = 0;
        this.loopEarStayDuration = 0;
        this.earDurationForLastLoop = 0;
        this.enginePoolsStartPos = -1L;
        this.videoInfos = null;
        this.supportedVideoInfoList = null;
        this.onErrorReceived = false;
        this.error = null;
        this.autoResolution = null;
        this.renderStarted = false;
        this.mVideoModel = null;
        this.resolutionCount = 0;
        this.playbackParams = null;
        this.videoEngineInfoMap.clear();
        this.playCalled = false;
        this.prepareCalled = false;
        this.preparing2Play = false;
        this.currentQualityDesc = "";
        TTVideoEngine tTVideoEngine2 = this.videoEngine;
        if (tTVideoEngine2 != null && this.releaseEngineEnabled) {
            clearSurfaceOrSurfaceHolder();
            IVideoEngineFactory iVideoEngineFactory = this.videoEngineFactory;
            if (iVideoEngineFactory instanceof InterfaceC2362351HSs) {
                ((InterfaceC2362351HSs) iVideoEngineFactory).LIZIZ();
            }
            if (this.asyncRelease) {
                tTVideoEngine2.releaseAsync();
            } else {
                tTVideoEngine2.release();
            }
            clearVideoEngineListeners(tTVideoEngine2);
        }
        this.videoEngine = null;
        IVideoPlayListener iVideoPlayListener2 = this.videoPlayListener;
        if (iVideoPlayListener2 != null) {
            iVideoPlayListener2.onVideoReleased(this.videoStateInquirer, this.playEntity);
        }
        C2330251G3g c2330251G3gLIZIZ = C2330251G3g.LIZIZ("VCRelease", PathID.PLAY, 6);
        if (c2330251G3gLIZIZ != null) {
            PlayEntity playEntity2 = this.playEntity;
            if (playEntity2 != null) {
                try {
                    Map map = (Map) playEntity2.getBusinessModel(Map.class);
                    if (map != null) {
                        obj = map.get("release_reason");
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.videoshop.ut.vid67", "gbusi", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
            if (obj instanceof String) {
                c2330251G3gLIZIZ.LIZ(MiPushCommandMessage.KEY_REASON, (String) obj);
            }
            LogTracer.INS.addTrace(this.playEntity, c2330251G3gLIZIZ);
        }
        LogTracer.INS.getTracesJson(this.playEntity);
    }

    @Override // X.C1HSJ
    public void play() {
        boolean z;
        IVideoPlayListener iVideoPlayListener;
        boolean zInterceptPlayWhenVideoInfoReady;
        InterfaceC2362341HSr interfaceC2362341HSr;
        VideoModel videoModel;
        if (this.playEntity == null) {
            return;
        }
        if (this.mVideoMethodOpt) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("play videoEngine:");
            sb.append(this.videoEngine);
            sb.append(", vid:");
            sb.append(this.playEntity.getVideoId());
            sb.append(", hashCode:");
            sb.append(hashCode());
            sb.append(", title:");
            sb.append(this.playEntity.getTitle());
            StringBuilderCache.release(sb);
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("play videoEngine:");
            sb2.append(this.videoEngine);
            sb2.append(", vid:");
            sb2.append(this.playEntity.getVideoId());
            sb2.append(", hashCode:");
            sb2.append(hashCode());
            sb2.append(", thread:");
            sb2.append(ThreadMethodProxy.currentThread());
            sb2.append(" title:");
            sb2.append(this.playEntity.getTitle());
            StringBuilderCache.release(sb2);
        }
        VideoTracer videoTracer = VideoTracer.INS;
        videoTracer.trace(this.playEntity, VideoTraceState.CONTROLLER_PLAY, null, null, this.videoStateInquirer);
        this.bufferCount = 0;
        releaseEngineWhenErr();
        if (this.videoEngine == null) {
            resetEngine(false);
            z = true;
        } else {
            z = false;
        }
        C2330251G3g c2330251G3gLIZIZ = C2330251G3g.LIZIZ("VCPlay", PathID.PLAY, 6);
        if (c2330251G3gLIZIZ != null) {
            LogTracer.INS.addTrace(this.playEntity, c2330251G3gLIZIZ);
        }
        if (z) {
            if (c2330251G3gLIZIZ != null) {
                c2330251G3gLIZIZ.LIZ("type", "init");
            }
            boolean engineSource = setEngineSource(0);
            IVideoPlayListener iVideoPlayListener2 = this.videoPlayListener;
            if (iVideoPlayListener2 != null) {
                iVideoPlayListener2.onEngineInitPlay(this.videoStateInquirer, this.playEntity);
            }
            if (!engineSource) {
                setEngineParamsAndPlay();
            } else {
                videoTracer.trace(this.playEntity, VideoTraceState.CONTROLLER_INTERCEPT_INIT_PLAY, null, null, this.videoStateInquirer);
            }
        } else if (this.prepareCalled) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("prepareCalled play:");
            sb3.append(this.playEntity.getVideoId());
            sb3.append(" title:");
            sb3.append(this.playEntity.getTitle());
            StringBuilderCache.release(sb3);
            if (!this.playCalled) {
                if (this.tryToInterceptPlay && (interfaceC2362341HSr = this.videoPlayConfiger) != null && (videoModel = this.mVideoModel) != null) {
                    zInterceptPlayWhenVideoInfoReady = interfaceC2362341HSr.interceptPlayWhenVideoInfoReady(videoModel.getVideoRef());
                } else {
                    zInterceptPlayWhenVideoInfoReady = false;
                }
                IVideoPlayListener iVideoPlayListener3 = this.videoPlayListener;
                if (iVideoPlayListener3 != null) {
                    iVideoPlayListener3.onFetchVideoModel(this.videoStateInquirer, this.playEntity, zInterceptPlayWhenVideoInfoReady);
                    this.videoPlayListener.onEngineInitPlay(this.videoStateInquirer, this.playEntity);
                }
                if (zInterceptPlayWhenVideoInfoReady) {
                    this.playCalled = true;
                    videoTracer.trace(this.playEntity, VideoTraceState.CONTROLLER_INTERCEPT_PREPARE_PLAY, null, null, this.videoStateInquirer);
                    return;
                }
            }
            if (this.prepared) {
                if (c2330251G3gLIZIZ != null) {
                    c2330251G3gLIZIZ.LIZ("type", "prepared");
                }
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("prepared play:");
                sb4.append(this.playEntity.getVideoId());
                sb4.append(" title:");
                sb4.append(this.playEntity.getTitle());
                StringBuilderCache.release(sb4);
                this.preparing2Play = false;
                setEngineParamsAndPlay();
                if (!this.playCalled && (iVideoPlayListener = this.videoPlayListener) != null) {
                    iVideoPlayListener.onPrepared(this.videoStateInquirer, this.playEntity);
                }
            } else {
                if (c2330251G3gLIZIZ != null) {
                    c2330251G3gLIZIZ.LIZ("type", "preparing");
                }
                this.preparing2Play = true;
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("preparing play:");
                sb5.append(this.playEntity.getVideoId());
                sb5.append(" title:");
                sb5.append(this.playEntity.getTitle());
                StringBuilderCache.release(sb5);
                IVideoPlayListener iVideoPlayListener4 = this.videoPlayListener;
                if (iVideoPlayListener4 != null) {
                    if (this.onErrorReceived) {
                        iVideoPlayListener4.onVideoRetry(this.videoStateInquirer, this.playEntity);
                    } else if (isVideoPlayCompleted()) {
                        this.videoPlayListener.onVideoReplay(this.videoStateInquirer, this.playEntity);
                    }
                }
                this.playStartType = 5;
                IVideoPlayListener iVideoPlayListener5 = this.videoPlayListener;
                if (iVideoPlayListener5 != null) {
                    iVideoPlayListener5.onEnginePlayStart(this.videoStateInquirer, this.playEntity, 5);
                }
                this.playRunnable.run();
            }
        } else {
            if (c2330251G3gLIZIZ != null) {
                c2330251G3gLIZIZ.LIZ("type", "paused");
            }
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("pause play:");
            sb6.append(this.playEntity.getVideoId());
            sb6.append(" title:");
            sb6.append(this.playEntity.getTitle());
            StringBuilderCache.release(sb6);
            setEngineParamsAndPlay();
        }
        this.playCalled = true;
    }

    @Override // X.C1HSJ
    public void setAsyncPosition(boolean z) {
        this.asyncPosition = z;
    }

    @Override // X.C1HSJ
    public void setAsyncRelease(boolean z) {
        this.asyncRelease = z;
    }

    public void setForceUseLitePlayer(boolean z) {
        this.forceUseLitePlayer = z;
    }

    public void setPlayerType(int i) {
        this.playerType = i;
    }

    @Override // X.C1HSJ
    public void setReleaseEngineEnabled(boolean z) {
        this.releaseEngineEnabled = z;
    }

    @Override // X.C1HSJ
    public void setRememberVideoPosition(boolean z) {
        this.rememberVideoPosition = z;
    }

    public void setShouldMarkPushTime(boolean z) {
        this.shouldMarkPushTime = z;
    }

    @Override // X.C1HSJ
    public void setTryToInterceptPlay(boolean z) {
        this.tryToInterceptPlay = z;
    }

    @Override // X.C1HSJ
    public void setTtvNetClient(TTVNetClient tTVNetClient) {
        this.ttvNetClient = tTVNetClient;
    }

    @Override // X.C1HSJ
    public void setVideoMethodOpt(boolean z) {
        this.mVideoMethodOpt = z;
    }

    @Override // X.C1HSJ
    public void setVideoPlayConfiger(InterfaceC2362341HSr interfaceC2362341HSr) {
        this.videoPlayConfiger = interfaceC2362341HSr;
    }

    @Override // X.C1HSJ
    public void setVideoPlayListener(IVideoPlayListener iVideoPlayListener) {
        this.videoPlayListener = iVideoPlayListener;
    }

    @Override // X.C1HSJ
    public void setVideoViewType(int i) {
        this.mVideoViewType = i;
    }

    @Override // X.C1HSJ
    public void setPlayEntity(PlayEntity playEntity) {
        this.playEntity = playEntity;
        this.dataSource.LIZIZ = playEntity;
    }

    @Override // X.C1HSJ
    public void setPlayUrlConstructor(IPlayUrlConstructor iPlayUrlConstructor) {
        if (iPlayUrlConstructor != null) {
            this.dataSource.LIZ = iPlayUrlConstructor;
        }
    }

    @Override // X.C1HSJ
    public void setStartTime(int i) {
        TTVideoEngine tTVideoEngine = this.videoEngine;
        if (tTVideoEngine != null) {
            tTVideoEngine.setStartTime(i);
        }
    }

    @Override // X.C1HSJ
    public void setVideoEngineFactory(IVideoEngineFactory iVideoEngineFactory) {
        if (iVideoEngineFactory != null) {
            this.videoEngineFactory = iVideoEngineFactory;
        }
    }

    private boolean isSupportRealAbr(VideoModel videoModel) {
        if (!isDashSource() && !isSupportSeamlessSwitch(videoModel)) {
            return false;
        }
        return true;
    }

    @Override // X.C1HSJ
    public void openTextureRenderSR(boolean z) {
        TTVideoEngine tTVideoEngine = this.videoEngine;
        if (tTVideoEngine != null) {
            tTVideoEngine.openTextureSR(true, z);
        }
    }

    @Override // X.C1HSJ
    public void setLoop(boolean z) {
        this.loop = z;
        TTVideoEngine tTVideoEngine = this.videoEngine;
        if (tTVideoEngine != null) {
            tTVideoEngine.setLooping(z);
        }
    }

    @Override // X.C1HSJ
    public void setPlaybackParams(PlaybackParams playbackParams) {
        this.playbackParams = playbackParams;
        TTVideoEngine tTVideoEngine = this.videoEngine;
        if (tTVideoEngine != null && playbackParams != null) {
            tTVideoEngine.setPlaybackParams(playbackParams);
        }
    }

    @Override // X.C1HSJ
    public void setRenderMode(int i) {
        this.renderMode = i;
        TTVideoEngine tTVideoEngine = this.videoEngine;
        if (tTVideoEngine != null) {
            tTVideoEngine.setIntOption(4, i);
        }
    }

    private void clearVideoEngineListeners(TTVideoEngine tTVideoEngine) {
        if (tTVideoEngine != null) {
            tTVideoEngine.setVideoEngineSimpleCallback(null);
            tTVideoEngine.setVideoInfoListener(null);
            tTVideoEngine.setStreamInfoListener(null);
            tTVideoEngine.setVideoEngineInfoListener(null);
            tTVideoEngine.setABRListener(null);
            tTVideoEngine.setMaskInfoListener(null);
            tTVideoEngine.setSubInfoCallBack(null);
        }
    }

    private void updateVideoClarityInfo(VideoRef videoRef) {
        SparseArray<VideoInfo> sparseArrayLIZJ = C0IPA.LIZJ(videoRef);
        int i = 0;
        for (int size = sparseArrayLIZJ.size() - 1; size >= 0; size--) {
            if (sparseArrayLIZJ.valueAt(size) != null) {
                i++;
            }
        }
        this.resolutionCount = i;
    }

    @Override // X.C1HSJ
    public int getCurrentPosition(boolean z) {
        if (z && this.asyncPosition) {
            TTVideoEngine tTVideoEngine = this.videoEngine;
            if (tTVideoEngine == null) {
                return 0;
            }
            return tTVideoEngine.getCurrentPlaybackTimeAsync();
        }
        TTVideoEngine tTVideoEngine2 = this.videoEngine;
        if (tTVideoEngine2 == null) {
            return 0;
        }
        return tTVideoEngine2.getCurrentPlaybackTime();
    }

    @Override // X.C1HSJ
    public Object getEngineLongOptionValue(int i) {
        TTVideoEngine tTVideoEngine = this.videoEngine;
        if (tTVideoEngine != null) {
            try {
                return Long.valueOf(tTVideoEngine.getLongOption(i));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.videoshop.con2.VideoController", "getEngineLongOptionValue", "java/lang/Exception", ProfileManager.VERSION);
                return null;
            }
        }
        return null;
    }

    @Override // X.C1HSJ
    public VideoEngineInfos getVideoEngineInfos(String str) {
        if (!TextUtils.isEmpty(str)) {
            return this.videoEngineInfoMap.get(str);
        }
        return null;
    }

    @Override // X.C1HSJ
    public void setMute(boolean z) {
        this.mute = z;
        if (this.videoEngine != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setMute:");
            sb.append(z);
            StringBuilderCache.release(sb);
            this.videoEngine.setIsMute(z);
        }
    }

    @Override // X.C1HSJ
    public void setSurface(Surface surface) {
        if (this.surface != surface) {
            this.surface = surface;
            TTVideoEngine tTVideoEngine = this.videoEngine;
            if (tTVideoEngine != null) {
                int i = this.mVideoViewType;
                if (i == 0) {
                    tTVideoEngine.setSurface(surface);
                } else {
                    if (i != 2) {
                        return;
                    }
                    tTVideoEngine.setSurfaceSync(surface);
                }
            }
        }
    }

    private VideoEngineInfos copyVideoEngineInfo(VideoEngineInfos videoEngineInfos) {
        VideoEngineInfos videoEngineInfos2 = new VideoEngineInfos();
        videoEngineInfos2.setKey(videoEngineInfos.getKey());
        videoEngineInfos2.setUrlInfos(videoEngineInfos.getUrlInfos());
        videoEngineInfos2.setObject(videoEngineInfos.getObject());
        videoEngineInfos2.setUsingMDLHitCacheSize(videoEngineInfos.getUsingMDLHitCacheSize());
        String usingMDLPlayTaskKey = videoEngineInfos.getUsingMDLPlayTaskKey();
        if (!TextUtils.isEmpty(usingMDLPlayTaskKey)) {
            videoEngineInfos2.setUsingMDLPlayTaskKey(usingMDLPlayTaskKey);
        }
        return videoEngineInfos2;
    }

    private List<VideoInfo> getSupportedVideoInfoList(VideoRef videoRef) {
        ArrayList arrayList = new ArrayList();
        if (videoRef != null && videoRef.getVideoInfoList() != null) {
            for (VideoInfo videoInfo : videoRef.getVideoInfoList()) {
                if (!TextUtils.isEmpty(videoInfo.getValueStr(7))) {
                    arrayList.add(videoInfo);
                }
            }
        }
        return arrayList;
    }

    private String getVideoInfoLog(VideoInfo videoInfo) {
        if (videoInfo == null) {
            return null;
        }
        return videoInfo.getValueStr(8) + ", size:" + videoInfo.getValueInt(1) + "*" + videoInfo.getValueInt(2) + ", definition:" + videoInfo.getValueStr(7);
    }

    private void resetEngine(boolean z) {
        this.loopWatchedDuration = 0;
        this.watchedDurationForLastLoop = 0;
        this.loopEarStayDuration = 0;
        this.earDurationForLastLoop = 0;
        this.playCompleted = false;
        this.onErrorReceived = false;
        this.renderStarted = false;
        this.autoResolution = null;
        this.resolution = null;
        this.resolutionCount = 0;
        this.videoEngineInfoMap.clear();
        this.prepared = false;
        createVideoEngine(z);
    }

    private void updateVideoSize(VideoRef videoRef) {
        if (this.videoPlayListener != null && videoRef != null) {
            for (Resolution resolution : Resolution.getAllResolutions()) {
                VideoInfo videoInfo = videoRef.getVideoInfo(resolution, null);
                if (videoInfo != null) {
                    int valueInt = videoInfo.getValueInt(1);
                    if (videoInfo.getValueInt(2) > 0 && valueInt > 0) {
                        this.videoPlayListener.onUpdateVideoSize(videoInfo);
                        return;
                    }
                }
            }
        }
    }

    public boolean filterProgressUpdate(int i) {
        PlaySettings playSettings;
        int progressUpdateFilterInterval;
        boolean z = false;
        if (i <= 0 || (playSettings = getPlaySettings()) == null || playSettings.getProgressUpdateFilterInterval() <= 0 || (progressUpdateFilterInterval = playSettings.getProgressUpdateFilterInterval()) <= 0) {
            return false;
        }
        int i2 = i - (i % progressUpdateFilterInterval);
        int i3 = progressUpdateFilterInterval + i2;
        int i4 = this.mLastProgressUpdatePosition;
        if (i4 >= i2 && i4 < i3) {
            z = true;
        }
        this.mLastProgressUpdatePosition = i;
        return z;
    }

    @Override // X.C1HSJ
    public Resolution getTargetResolutionByQuality(String str) {
        if (TextUtils.isEmpty(str)) {
            return Resolution.Standard;
        }
        for (Map.Entry entry : ((ConcurrentHashMap) C469690INg.LIZ).entrySet()) {
            if (entry != null && str.equals(entry.getValue())) {
                return (Resolution) entry.getKey();
            }
        }
        return Resolution.Standard;
    }

    public boolean isSupportSeamlessSwitch(VideoModel videoModel) {
        if (videoModel == null) {
            return false;
        }
        if (videoModel.isDashSource()) {
            return true;
        }
        if (!videoModel.isMp4Source()) {
            return false;
        }
        boolean zIsSupportBash = videoModel.isSupportBash();
        if (((getVideoSegmentFormatFlag(false) >> 2) & 1) != 1 || !zIsSupportBash) {
            return false;
        }
        return true;
    }

    @Override // X.C2351041Gtn, com.ss.ttvideoengine.VideoEngineCallback
    public void onPrepare(TTVideoEngine tTVideoEngine) {
        LogTracer.INS.addTrace(this.playEntity, C2330251G3g.LIZIZ("VCOnPrepare", PathID.PLAY, 3));
        VideoTracer.INS.trace(this.playEntity, VideoTraceState.CONTROLLER_ON_PREPARE, null, null, this.videoStateInquirer);
        IVideoPlayListener iVideoPlayListener = this.videoPlayListener;
        if (iVideoPlayListener != null) {
            iVideoPlayListener.onPrepare(this.videoStateInquirer, this.playEntity);
        }
    }

    @Override // X.C1HSJ
    public void resumeVideoSnapshotInfo(C2362191HSc c2362191HSc) {
        if (c2362191HSc == null) {
            return;
        }
        setVideoEngine(c2362191HSc.LIZ);
        this.playCompleted = c2362191HSc.LIZIZ;
        PlayEntity playEntity = c2362191HSc.LIZJ;
        this.playEntity = playEntity;
        this.resolution = c2362191HSc.LIZLLL;
        this.resolutionCount = c2362191HSc.LJ;
        this.playbackParams = c2362191HSc.LJFF;
        this.videoInfos = c2362191HSc.LJI;
        this.loop = c2362191HSc.LJII;
        this.asyncRelease = c2362191HSc.LJIIJ;
        this.dataSource.LIZIZ = playEntity;
    }

    @Override // X.C1HSJ
    public void setSurfaceHolder(SurfaceHolder surfaceHolder) {
        if (this.mSurfaceHolder != surfaceHolder) {
            this.mSurfaceHolder = surfaceHolder;
            TTVideoEngine tTVideoEngine = this.videoEngine;
            if (tTVideoEngine != null) {
                if (this.prepareCalled && !this.playCalled) {
                    tTVideoEngine.setSurfaceHolderSync(surfaceHolder);
                    VideoSurface textureSurface = this.videoEngine.getTextureSurface();
                    if (textureSurface != null) {
                        textureSurface.setIntOption(25, 1);
                        return;
                    }
                    return;
                }
                tTVideoEngine.setSurfaceHolder(surfaceHolder);
            }
        }
    }

    @Override // X.C1HSJ
    public void setVideoEngine(TTVideoEngine tTVideoEngine) {
        TTVideoEngine tTVideoEngine2 = this.videoEngine;
        if (tTVideoEngine2 != null) {
            tTVideoEngine2.setNetworkClient(null);
            this.videoEngine.setVideoEngineSimpleCallback(null);
            this.videoEngine.setVideoInfoListener(null);
            this.videoEngine.setMaskInfoListener(null);
            this.videoEngine.setSubInfoCallBack(null);
        }
        this.videoEngine = tTVideoEngine;
        if (tTVideoEngine != null) {
            TTVNetClient tTVNetClient = this.ttvNetClient;
            if (tTVNetClient != null) {
                tTVideoEngine.setNetworkClient(tTVNetClient);
            }
            this.videoEngine.setVideoEngineSimpleCallback(this);
            this.videoEngine.setVideoInfoListener(this);
            this.videoEngine.setMaskInfoListener(this.weakMaskInfo);
            this.videoEngine.setSubInfoCallBack(this.mExternalSubtitlesInfo);
        }
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.1HSq] */
    public VideoController(IVideoContext iVideoContext) {
        WeakHandler weakHandler = new WeakHandler(this.handlerListener);
        QmiHandler.setName2(weakHandler, "VideoController_<init>_handler");
        this.handler = weakHandler;
        this.mSeekCompletionListener = new SeekCompletionListener() { // from class: X.1HT1
            @Override // com.ss.ttvideoengine.SeekCompletionListener
            public final void onCompletion(boolean z) {
                this.a.onSeekComplete(z);
            }
        };
        this.videoContext = iVideoContext;
        init();
    }

    private String composeVideoInfosLog(SparseArray<VideoInfo> sparseArray) {
        if (sparseArray == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            VideoInfo videoInfoValueAt = sparseArray.valueAt(i);
            if (videoInfoValueAt != null) {
                sb.append("[(res:");
                String valueStr = videoInfoValueAt.getValueStr(7);
                String valueStr2 = videoInfoValueAt.getValueStr(32);
                int valueInt = videoInfoValueAt.getValueInt(3);
                sb.append(valueStr);
                sb.append("),(quality:");
                sb.append(valueStr2);
                sb.append("),(br:");
                sb.append(valueInt);
                sb.append(")],");
            }
        }
        if (sb.length() >= 1) {
            sb.deleteCharAt(sb.length() - 1);
        }
        return sb.toString();
    }

    private void updateStartPlayPosition(long j) {
        if (j > 0) {
            if (this.prepared) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("updateStartPlayPosition videoEngine.seekTo:");
                sb.append(j);
                sb.append(" vid:");
                sb.append(this.playEntity.getVideoId());
                StringBuilderCache.release(sb);
                seekTo(j);
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("videoEngine.setStartTime:");
                sb2.append(j);
                sb2.append(" vid:");
                sb2.append(this.playEntity.getVideoId());
                StringBuilderCache.release(sb2);
                this.videoEngine.setStartTime((int) j);
            }
            this.startPlayPosition = j;
            return;
        }
        this.startPlayPosition = 0L;
    }

    @Override // X.C2351041Gtn, com.ss.ttvideoengine.VideoEngineCallback
    public void onError(Error error) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onError:");
        sb.append(error.description);
        sb.append(" errorCode:");
        sb.append(error.code);
        sb.append(" internalCode:");
        sb.append(error.internalCode);
        String strRelease = StringBuilderCache.release(sb);
        C2330251G3g c2330251G3gLIZIZ = C2330251G3g.LIZIZ("VCOnError", PathID.PLAY, 6);
        if (c2330251G3gLIZIZ != null) {
            c2330251G3gLIZIZ.LIZ("err", strRelease);
            LogTracer.INS.addTrace(this.playEntity, c2330251G3gLIZIZ);
        }
        VideoTracer.INS.trace(this.playEntity, VideoTraceState.CONTROLLER_ON_ERROR, strRelease, error, this.videoStateInquirer);
        this.loopWatchedDuration = 0;
        this.loopEarStayDuration = 0;
        this.onErrorReceived = true;
        this.prepareCalled = false;
        this.playCalled = false;
        this.prepared = false;
        this.preparing2Play = false;
        this.error = error;
        IVideoPlayListener iVideoPlayListener = this.videoPlayListener;
        if (iVideoPlayListener != null) {
            iVideoPlayListener.onError(this.videoStateInquirer, this.playEntity, error);
        }
    }

    @Override // X.C2351041Gtn, com.ss.ttvideoengine.VideoEngineCallback
    public void onPrepared(TTVideoEngine tTVideoEngine) {
        LogTracer.INS.addTrace(this.playEntity, C2330251G3g.LIZIZ("VCOnPrepared", PathID.PLAY, 6));
        this.prepared = true;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPrepared:");
        sb.append(this.playEntity.getVideoId());
        sb.append(" title:");
        sb.append(this.playEntity.getTitle());
        sb.append(" hashCode:");
        sb.append(hashCode());
        StringBuilderCache.release(sb);
        VideoTracer.INS.trace(this.playEntity, VideoTraceState.CONTROLLER_ON_PREPARED, null, null, this.videoStateInquirer);
        IVideoPlayListener iVideoPlayListener = this.videoPlayListener;
        if (iVideoPlayListener != null) {
            iVideoPlayListener.onPrepared(this.videoStateInquirer, this.playEntity);
        }
        this.pendingActionManager.LIZIZ();
    }

    @Override // X.C2351041Gtn, com.ss.ttvideoengine.VideoEngineCallback
    public void onRenderStart(TTVideoEngine tTVideoEngine) {
        LogTracer.INS.addTrace(this.playEntity, C2330251G3g.LIZIZ("VCOnRenderStart", PathID.PLAY, 6));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onRenderStart:");
        sb.append(this.playEntity.getVideoId());
        sb.append(" title:");
        sb.append(this.playEntity.getTitle());
        sb.append(" hashCode:");
        sb.append(hashCode());
        StringBuilderCache.release(sb);
        VideoTracer videoTracer = VideoTracer.INS;
        videoTracer.trace(this.playEntity, VideoTraceState.CONTROLLER_ON_RENDER_START, null, null, this.videoStateInquirer);
        if (!this.mVideoMethodOpt) {
            videoTracer.updateVolume(this.playEntity, getMaxVolume(), getVolume());
        }
        this.renderStarted = true;
        IVideoPlayListener iVideoPlayListener = this.videoPlayListener;
        if (iVideoPlayListener != null) {
            iVideoPlayListener.onPreRenderStart(this.videoStateInquirer, this.playEntity);
            this.videoPlayListener.onRenderStart(this.videoStateInquirer, this.playEntity);
        }
    }

    public void onSeekComplete(boolean z) {
        String str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("seek_complete:");
        if (z) {
            str = "done";
        } else {
            str = "fail";
        }
        sb.append(str);
        StringBuilderCache.release(sb);
        VideoTracer.INS.trace(this.playEntity, VideoTraceState.CONTROLLER_SEEK_COMPLETE, null, null, this.videoStateInquirer);
        LogTracer.INS.addTrace(this.playEntity, C2330251G3g.LIZIZ("VCOnSeekComplete", PathID.SEEK, 6));
        if (!isVideoPlayCompleted() && isPlaying() && (!this.seekToEnd || this.loop)) {
            resumeProgressUpdate();
        }
        IVideoPlayListener iVideoPlayListener = this.videoPlayListener;
        if (iVideoPlayListener != null) {
            iVideoPlayListener.onVideoSeekComplete(this.videoStateInquirer, this.playEntity, z);
        }
    }

    @Override // com.ss.ttvideoengine.VideoEngineInfoListener
    public void onVideoEngineInfos(VideoEngineInfos videoEngineInfos) {
        boolean z;
        if (videoEngineInfos == null) {
            return;
        }
        VideoEngineInfos videoEngineInfosCopyVideoEngineInfo = copyVideoEngineInfo(videoEngineInfos);
        this.videoEngineInfoMap.put(videoEngineInfosCopyVideoEngineInfo.getKey(), videoEngineInfosCopyVideoEngineInfo);
        IVideoPlayListener iVideoPlayListener = this.videoPlayListener;
        if (iVideoPlayListener != null) {
            iVideoPlayListener.onVideoEngineInfos(this.videoStateInquirer, this.playEntity, videoEngineInfosCopyVideoEngineInfo);
        }
        if (videoEngineInfosCopyVideoEngineInfo.getKey().equals("renderSeekComplete") && this.videoPlayListener != null) {
            if ((videoEngineInfosCopyVideoEngineInfo.getObject() instanceof Integer) && ((Integer) videoEngineInfosCopyVideoEngineInfo.getObject()).intValue() > 0) {
                z = true;
            } else {
                z = false;
            }
            this.videoPlayListener.onRenderSeekComplete(this.videoStateInquirer, this.playEntity, z);
        }
    }

    @Override // X.C2351041Gtn, com.ss.ttvideoengine.VideoEngineCallback
    public void onVideoStatusException(int i) {
        C2330251G3g c2330251G3gLIZIZ = C2330251G3g.LIZIZ("VCOnVideoStatusException", PathID.PLAY, 6);
        if (c2330251G3gLIZIZ != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("");
            sb.append(i);
            c2330251G3gLIZIZ.LIZ("status", StringBuilderCache.release(sb));
            LogTracer.INS.addTrace(this.playEntity, c2330251G3gLIZIZ);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onVideoStatusException:");
        sb2.append(i);
        StringBuilderCache.release(sb2);
        VideoTracer videoTracer = VideoTracer.INS;
        PlayEntity playEntity = this.playEntity;
        VideoTraceState videoTraceState = VideoTraceState.CONTROLLER_ON_STATUS_EXCEPTION;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("");
        sb3.append(i);
        videoTracer.trace(playEntity, videoTraceState, StringBuilderCache.release(sb3), Integer.valueOf(i), this.videoStateInquirer);
        IVideoPlayListener iVideoPlayListener = this.videoPlayListener;
        if (iVideoPlayListener != null) {
            iVideoPlayListener.onVideoStatusException(this.videoStateInquirer, this.playEntity, i);
        }
    }

    @Override // X.C1HSJ
    public void seekTo(long j) {
        String strRelease;
        boolean z;
        IVideoPlayListener iVideoPlayListener = this.videoPlayListener;
        if (iVideoPlayListener != null) {
            iVideoPlayListener.onPreVideoSeek(this.videoStateInquirer, this.playEntity, j);
        }
        if (this.videoEngine != null) {
            if (j >= r0.getDuration()) {
                z = true;
            } else {
                z = false;
            }
            this.seekToEnd = z;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("seek:");
        if (this.seekToEnd) {
            strRelease = "end";
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("");
            sb2.append(j);
            strRelease = StringBuilderCache.release(sb2);
        }
        sb.append(strRelease);
        StringBuilderCache.release(sb);
        if (this.videoEngine == null) {
            return;
        }
        VideoTracer.INS.trace(this.playEntity, VideoTraceState.CONTROLLER_SEEK, null, null, this.videoStateInquirer);
        LogTracer.INS.addTrace(this.playEntity, C2330251G3g.LIZIZ("VCSeekTo", PathID.SEEK, 6));
        this.canCountBuffer = false;
        pauseProgressUpdate();
        this.videoEngine.seekTo((int) j, this.mSeekCompletionListener);
        IVideoPlayListener iVideoPlayListener2 = this.videoPlayListener;
        if (iVideoPlayListener2 != null) {
            iVideoPlayListener2.onVideoSeekStart(this.videoStateInquirer, this.playEntity, j);
        }
    }

    private void createVideoEngine(boolean z) {
        boolean z2 = this.videoEngineFactory instanceof InterfaceC2362351HSs;
        if (this.videoEngine != null) {
            clearSurfaceOrSurfaceHolder();
            if (z2) {
                ((InterfaceC2362351HSs) this.videoEngineFactory).LIZIZ();
            }
            if (this.asyncRelease) {
                this.videoEngine.releaseAsync();
            } else {
                this.videoEngine.release();
            }
            clearVideoEngineListeners(this.videoEngine);
        }
        LogTracer.INS.addTrace(this.playEntity, C2330251G3g.LIZIZ("CreateEngine", PathID.PLAY, 0));
        if (z2) {
            InterfaceC2362351HSs interfaceC2362351HSs = (InterfaceC2362351HSs) this.videoEngineFactory;
            if (interfaceC2362351HSs.LIZIZ() != -1) {
                VideoShop.getAppContext();
                interfaceC2362351HSs.LIZJ();
                interfaceC2362351HSs.LIZ();
                interfaceC2362351HSs.LIZIZ();
            }
            this.mStopToPlay = false;
            new TTVideoEngine(VideoShop.getAppContext(), interfaceC2362351HSs.LIZJ(), interfaceC2362351HSs.LIZ());
            InterfaceC2362351HSs interfaceC2362351HSs2 = (InterfaceC2362351HSs) this.videoEngineFactory;
            VideoShop.getAppContext();
            this.videoEngine = interfaceC2362351HSs2.initVideoEngine();
        } else {
            this.videoEngine = this.videoEngineFactory.newVideoEngine(VideoShop.getAppContext(), this.playerType, this.playEntity, this.videoContext);
        }
        TTVideoEngine tTVideoEngine = this.videoEngine;
        if (tTVideoEngine != null) {
            TTVNetClient tTVNetClient = this.ttvNetClient;
            if (tTVNetClient != null) {
                tTVideoEngine.setNetworkClient(tTVNetClient);
            }
            this.videoEngine.setVideoEngineSimpleCallback(this);
            this.videoEngine.setMaskInfoListener(this.weakMaskInfo);
            this.videoEngine.setSubInfoCallBack(this.mExternalSubtitlesInfo);
            this.videoEngine.setVideoInfoListener(this);
            this.videoEngine.setStreamInfoListener(this);
            this.videoEngine.setVideoEngineInfoListener(this);
            VideoTracer.INS.trace(this.playEntity, VideoTraceState.CONTROLLER_CREATE_ENGINE, null, null, this.videoStateInquirer);
            return;
        }
        throw new NullPointerException("video engine can't be null");
    }

    @Override // X.C2351041Gtn, com.ss.ttvideoengine.VideoEngineCallback
    public void onCompletion(TTVideoEngine tTVideoEngine) {
        String videoId;
        this.playCompleted = true;
        this.onErrorReceived = false;
        this.error = null;
        if (!this.loop) {
            pauseProgressUpdate();
        }
        int intOption = this.videoEngine.getIntOption(83) + this.videoEngine.getIntOption(84);
        this.watchedDurationForLastLoop = tTVideoEngine.getWatchedDuration() - this.loopWatchedDuration;
        this.earDurationForLastLoop = intOption - this.loopEarStayDuration;
        if (this.loop) {
            this.loopWatchedDuration = tTVideoEngine.getWatchedDuration();
            this.loopEarStayDuration = intOption;
        } else {
            this.loopWatchedDuration = 0;
            this.loopEarStayDuration = 0;
        }
        PlayEntity playEntity = this.playEntity;
        if (playEntity != null && !TextUtils.isEmpty(playEntity.getVideoId()) && (videoId = this.playEntity.getVideoId()) != null) {
            LinkedHashMap<String, Pair<Long, Long>> linkedHashMap = C02GL.LIZ;
            synchronized (linkedHashMap) {
                linkedHashMap.remove(videoId);
            }
            LinkedHashMap<String, Boolean> linkedHashMap2 = C02GL.LIZIZ;
            synchronized (linkedHashMap2) {
                linkedHashMap2.remove(videoId);
            }
        }
        this.enginePoolsStartPos = -1L;
        IVideoPlayListener iVideoPlayListener = this.videoPlayListener;
        if (iVideoPlayListener != null) {
            iVideoPlayListener.onVideoPreCompleted(this.videoStateInquirer, this.playEntity);
            this.videoPlayListener.onVideoCompleted(this.videoStateInquirer, this.playEntity);
            if (this.loop) {
                this.videoPlayListener.onVideoReplay(this.videoStateInquirer, this.playEntity);
                this.playCompleted = false;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x009e A[PHI: r3
      0x009e: PHI (r3v4 com.ss.ttvideoengine.model.VideoInfo) = 
      (r3v1 com.ss.ttvideoengine.model.VideoInfo)
      (r3v2 com.ss.ttvideoengine.model.VideoInfo)
      (r3v5 com.ss.ttvideoengine.model.VideoInfo)
     binds: [B:12:0x0048, B:14:0x0050, B:10:0x0040] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00cb  */
    @Override // com.ss.ttvideoengine.VideoInfoListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onFetchedVideoInfo(com.ss.ttvideoengine.model.VideoModel r12) {
        /*
            Method dump skipped, instructions count: 293
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.videoshop.controller.VideoController.onFetchedVideoInfo(com.ss.ttvideoengine.model.VideoModel):boolean");
    }

    private boolean setEngineSource(int i) {
        String str;
        C2330251G3g c2330251G3gLIZIZ = C2330251G3g.LIZIZ("VCSetEngineSource", PathID.PLAY, 6);
        LogTracer.INS.addTrace(this.playEntity, c2330251G3gLIZIZ);
        if (i == 1) {
            str = "try_prepare";
        } else {
            str = "try_play";
        }
        TTVideoEngine.setForceUseLitePlayer(this.forceUseLitePlayer);
        boolean zOnFetchedVideoInfo = false;
        if (this.playEntity.getDirectUrlUseDataLoader() != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append("_direct_url_use_data_loader");
            StringBuilderCache.release(sb);
            if (c2330251G3gLIZIZ != null) {
                c2330251G3gLIZIZ.LIZ("source", "DirectUrlUseDataLoader");
            }
            Resolution resolution = this.resolution;
            if (resolution != null) {
                setResolution(resolution, false);
            } else {
                setResolution(this.playEntity.getDefinition(), false);
            }
            this.videoEngine.setDirectUrlUseDataLoader(this.playEntity.getDirectUrlUseDataLoader(), this.playEntity.getPreloadTaskKey());
        } else if (this.playEntity.getVideoModel() != null) {
            if (c2330251G3gLIZIZ != null) {
                c2330251G3gLIZIZ.LIZ("source", "VideoModel");
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(str);
            sb2.append("_cache_video_model vid:");
            sb2.append(this.playEntity.getVideoId());
            sb2.append(" title:");
            sb2.append(this.playEntity.getTitle());
            StringBuilderCache.release(sb2);
            this.videoEngine.setVideoModel(this.playEntity.getVideoModel());
            zOnFetchedVideoInfo = onFetchedVideoInfo(this.playEntity.getVideoModel());
        } else if (!TextUtils.isEmpty(this.playEntity.getLocalUrl())) {
            if (c2330251G3gLIZIZ != null) {
                c2330251G3gLIZIZ.LIZ("source", "LocalUrl");
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(str);
            sb3.append("_local_url:");
            sb3.append(this.playEntity.getLocalUrl());
            StringBuilderCache.release(sb3);
            Resolution resolution2 = this.resolution;
            if (resolution2 != null) {
                setResolution(resolution2, false);
            } else {
                setResolution(this.playEntity.getDefinition(), false);
            }
            this.videoEngine.setLocalURL(this.playEntity.getLocalUrl());
        } else if (!TextUtils.isEmpty(this.playEntity.getVideoUrl())) {
            if (c2330251G3gLIZIZ != null) {
                c2330251G3gLIZIZ.LIZ("source", "VideoUrl");
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append(str);
            sb4.append("_direct_url:");
            sb4.append(this.playEntity.getVideoUrl());
            StringBuilderCache.release(sb4);
            Resolution resolution3 = this.resolution;
            if (resolution3 != null) {
                setResolution(resolution3, false);
            } else {
                setResolution(this.playEntity.getDefinition(), false);
            }
            this.videoEngine.setDirectURL(this.playEntity.getVideoUrl());
            if (this.playEntity.getCustomHeaders() != null) {
                for (Map.Entry<String, String> entry : this.playEntity.getCustomHeaders().entrySet()) {
                    this.videoEngine.setCustomHeader(entry.getKey(), entry.getValue());
                }
            }
        } else {
            this.playEntity.getLocalVideoSource();
            if (!TextUtils.isEmpty(this.playEntity.getMusicUrl())) {
                if (c2330251G3gLIZIZ != null) {
                    c2330251G3gLIZIZ.LIZ("source", "MusicUrl");
                }
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append(str);
                sb5.append("_music_url:");
                sb5.append(this.playEntity.getMusicUrl());
                StringBuilderCache.release(sb5);
                Resolution resolution4 = this.resolution;
                if (resolution4 != null) {
                    setResolution(resolution4, false);
                } else {
                    setResolution(this.playEntity.getDefinition(), false);
                }
                this.videoEngine.setDirectURL(this.playEntity.getMusicUrl());
            } else if (!TextUtils.isEmpty(this.playEntity.getMusicPath())) {
                if (c2330251G3gLIZIZ != null) {
                    c2330251G3gLIZIZ.LIZ("source", "MusicPath");
                }
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append(str);
                sb6.append("_music_path:");
                sb6.append(this.playEntity.getMusicPath());
                StringBuilderCache.release(sb6);
                Resolution resolution5 = this.resolution;
                if (resolution5 != null) {
                    setResolution(resolution5, false);
                } else {
                    setResolution(this.playEntity.getDefinition(), false);
                }
                this.videoEngine.setLocalURL(this.playEntity.getMusicPath());
            } else {
                if (c2330251G3gLIZIZ != null) {
                    c2330251G3gLIZIZ.LIZ("source", "vid");
                }
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append(str);
                sb7.append("_vid:");
                sb7.append(this.playEntity.getVideoId());
                sb7.append(" title:");
                sb7.append(this.playEntity.getTitle());
                StringBuilderCache.release(sb7);
                this.videoEngine.setVideoID(this.playEntity.getVideoId());
                Resolution resolution6 = this.resolution;
                if (resolution6 != null) {
                    setResolution(resolution6, false);
                } else {
                    setResolution(this.playEntity.getDefinition(), false);
                }
            }
        }
        long j = this.enginePoolsStartPos;
        long startPosition = 0;
        if (j > 0) {
            updateStartPlayPosition(j);
            return zOnFetchedVideoInfo;
        }
        if (this.rememberVideoPosition) {
            Long lLIZJ = C02GL.LIZJ(this.playEntity.getVideoId(), this.shouldMarkPushTime);
            if (lLIZJ != null) {
                startPosition = lLIZJ.longValue();
            }
        } else {
            startPosition = this.playEntity.getStartPosition();
        }
        updateStartPlayPosition(startPosition);
        return zOnFetchedVideoInfo;
    }

    @Override // X.C1HSJ
    public void setResolution(Resolution resolution, boolean z) {
        setResolution(resolution, z, true);
    }

    private void setResolution(String str, boolean z) {
        setResolution(str, z, true);
    }

    public void handleSubPathInfo(String str, Error error) {
        IVideoPlayListener iVideoPlayListener = this.videoPlayListener;
        if (iVideoPlayListener != null) {
            iVideoPlayListener.onExternalSubtitlesPathInfoCallback(this.videoStateInquirer, this.playEntity, str, error);
        }
    }

    public void handleSubSwitchCompleted(int i, int i2) {
        IVideoPlayListener iVideoPlayListener = this.videoPlayListener;
        if (iVideoPlayListener != null) {
            iVideoPlayListener.onSubSwitchCompletedCallback(this.videoStateInquirer, this.playEntity, i, i2);
        }
    }

    @Override // X.C2351041Gtn, com.ss.ttvideoengine.VideoEngineCallback
    public void onBufferingUpdate(TTVideoEngine tTVideoEngine, int i) {
        IVideoPlayListener iVideoPlayListener = this.videoPlayListener;
        if (iVideoPlayListener != null) {
            iVideoPlayListener.onBufferingUpdate(this.videoStateInquirer, this.playEntity, i);
        }
    }

    @Override // X.C2351041Gtn, com.ss.ttvideoengine.VideoEngineCallback
    public void onFrameDraw(final int i, final Map map) {
        super.onFrameDraw(i, map);
        GlobalHandler.getMainHandler().post(new Runnable() { // from class: X.1HSh
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                VideoController videoController = this.c;
                IVideoPlayListener iVideoPlayListener = videoController.videoPlayListener;
                if (iVideoPlayListener != null) {
                    iVideoPlayListener.onFrameDraw(videoController.videoStateInquirer, videoController.playEntity, i, map);
                }
            }
        });
    }

    @Override // X.C1HSJ
    public void setEngineOption(int i, Object obj) {
        TTVideoEngine tTVideoEngine = this.videoEngine;
        if (tTVideoEngine != null) {
            if (obj instanceof Integer) {
                tTVideoEngine.setIntOption(i, ((Integer) obj).intValue());
            } else if (obj instanceof Long) {
                tTVideoEngine.setLongOption(i, ((Long) obj).longValue());
            } else {
                if (!(obj instanceof String)) {
                    return;
                }
                tTVideoEngine.setStringOption(i, (String) obj);
            }
        }
    }

    public void setResolution(int i, boolean z) {
        Resolution resolution;
        Resolution[] resolutionArrValues = Resolution.values();
        int length = resolutionArrValues.length;
        int i2 = 0;
        while (true) {
            if (i2 < length) {
                resolution = resolutionArrValues[i2];
                if (i == resolution.getIndex()) {
                    break;
                } else {
                    i2++;
                }
            } else {
                resolution = null;
                break;
            }
        }
        setResolution(resolution, z);
    }

    @Override // X.C1HSJ
    public void setVolume(float f, float f2) {
        if (this.videoEngine != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setVolume left:");
            sb.append(f);
            sb.append(" right:");
            sb.append(f2);
            StringBuilderCache.release(sb);
            this.videoEngine.setVolume(f, f2);
            if (!this.mVideoMethodOpt) {
                VideoTracer.INS.updateVolume(this.playEntity, getMaxVolume(), f);
            }
        }
    }

    private String composeSelectedVideoInfoLog(VideoModel videoModel, VideoInfo videoInfo) {
        if (videoInfo == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        if (isSupportRealAbr(videoModel) && videoInfo.getResolution() == Resolution.Auto) {
            sb.append("[res:Auto]");
        } else {
            sb.append("[(res:");
            String valueStr = videoInfo.getValueStr(7);
            String valueStr2 = videoInfo.getValueStr(32);
            int valueInt = videoInfo.getValueInt(3);
            sb.append(valueStr);
            sb.append("),(quality:");
            sb.append(valueStr2);
            sb.append("),(br:");
            sb.append(valueInt);
            sb.append(")]");
        }
        return sb.toString();
    }

    @Override // X.C2351041Gtn, com.ss.ttvideoengine.VideoEngineCallback
    public void onLoadStateChanged(TTVideoEngine tTVideoEngine, int i) {
        String str;
        C2330251G3g c2330251G3gLIZIZ = C2330251G3g.LIZIZ("OnLoadStateChanged", PathID.PLAY, 3);
        LogTracer.INS.addTrace(this.playEntity, c2330251G3gLIZIZ);
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    str = "";
                } else {
                    VideoTracer.INS.trace(this.playEntity, VideoTraceState.CONTROLLER_LOAD_STATE_ERROR, null, null, this.videoStateInquirer);
                    str = "error";
                }
            } else {
                onBufferStart();
                VideoTracer.INS.trace(this.playEntity, VideoTraceState.CONTROLLER_LOAD_STATE_STALLED, null, null, this.videoStateInquirer);
                str = "stalled";
            }
        } else {
            onBufferEnd();
            VideoTracer.INS.trace(this.playEntity, VideoTraceState.CONTROLLER_LOAD_STATE_PLAYABLE, null, null, this.videoStateInquirer);
            str = "playable";
        }
        if (c2330251G3gLIZIZ != null) {
            c2330251G3gLIZIZ.LIZ("state", str);
        }
        IVideoPlayListener iVideoPlayListener = this.videoPlayListener;
        if (iVideoPlayListener != null) {
            iVideoPlayListener.onLoadStateChanged(this.videoStateInquirer, this.playEntity, i);
        }
    }

    @Override // X.C2351041Gtn, com.ss.ttvideoengine.VideoEngineCallback
    public void onStreamChanged(TTVideoEngine tTVideoEngine, int i) {
        Resolution resolution;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onStreamChanged type:");
        sb.append(i);
        StringBuilderCache.release(sb);
        C2330251G3g c2330251G3gLIZIZ = C2330251G3g.LIZIZ("VCOnStreamChanged", PathID.PLAY, 3);
        if (c2330251G3gLIZIZ != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("");
            sb2.append(i);
            c2330251G3gLIZIZ.LIZ("type", StringBuilderCache.release(sb2));
            LogTracer.INS.addTrace(this.playEntity, c2330251G3gLIZIZ);
        }
        if (i == 0 && (resolution = this.targetResolution) != null) {
            this.resolution = resolution;
            this.targetResolution = null;
        }
        IVideoPlayListener iVideoPlayListener = this.videoPlayListener;
        if (iVideoPlayListener != null) {
            iVideoPlayListener.onStreamChanged(this.videoStateInquirer, this.playEntity, i);
        }
    }

    @Override // X.C2351041Gtn, com.ss.ttvideoengine.VideoEngineCallback
    public void onVideoStreamBitrateChanged(Resolution resolution, int i) {
        C2330251G3g c2330251G3gLIZIZ = C2330251G3g.LIZIZ("VCOnBitrateChanged", PathID.PLAY, 3);
        if (c2330251G3gLIZIZ != null) {
            if (resolution != null) {
                c2330251G3gLIZIZ.LIZ("resolution", resolution.toString());
            }
            LogTracer.INS.addTrace(this.playEntity, c2330251G3gLIZIZ);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onVideoStreamBitrateChanged resolution:");
        sb.append(resolution.toString());
        StringBuilderCache.release(sb);
        this.autoResolution = resolution;
        Resolution resolution2 = this.targetResolution;
        if (resolution2 != null) {
            this.resolution = resolution2;
            this.targetResolution = null;
        }
        IVideoPlayListener iVideoPlayListener = this.videoPlayListener;
        if (iVideoPlayListener != null) {
            iVideoPlayListener.onVideoStreamBitrateChanged(this.videoStateInquirer, this.playEntity, resolution, i);
        }
    }

    @Override // X.C2351041Gtn, com.ss.ttvideoengine.VideoEngineCallback
    public void onPlaybackStateChanged(TTVideoEngine tTVideoEngine, int i) {
        String str;
        C2330251G3g c2330251G3gLIZIZ = C2330251G3g.LIZIZ("PlayStateChanged", PathID.PLAY, 3);
        LogTracer.INS.addTrace(this.playEntity, c2330251G3gLIZIZ);
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        str = "";
                    } else {
                        pauseProgressUpdate();
                        VideoTracer.INS.trace(this.playEntity, VideoTraceState.CONTROLLER_PLAY_STATE_ERROR, null, null, this.videoStateInquirer);
                        str = "error";
                    }
                } else {
                    IVideoPlayListener iVideoPlayListener = this.videoPlayListener;
                    if (iVideoPlayListener != null) {
                        iVideoPlayListener.onVideoPause(this.videoStateInquirer, this.playEntity);
                    }
                    VideoTracer.INS.trace(this.playEntity, VideoTraceState.CONTROLLER_PLAY_STATE_PAUSED, null, null, this.videoStateInquirer);
                    str = "paused";
                }
            } else {
                resumeProgressUpdate();
                IVideoPlayListener iVideoPlayListener2 = this.videoPlayListener;
                if (iVideoPlayListener2 != null) {
                    iVideoPlayListener2.onVideoPlay(this.videoStateInquirer, this.playEntity);
                }
                VideoTracer.INS.trace(this.playEntity, VideoTraceState.CONTROLLER_PLAY_STATE_PLAYING, null, null, this.videoStateInquirer);
                str = "playing";
            }
        } else {
            VideoTracer.INS.trace(this.playEntity, VideoTraceState.CONTROLLER_PLAY_STATE_STOPPED, null, null, this.videoStateInquirer);
            str = "stopped";
        }
        if (c2330251G3gLIZIZ != null) {
            c2330251G3gLIZIZ.LIZ("state", str);
        }
        IVideoPlayListener iVideoPlayListener3 = this.videoPlayListener;
        if (iVideoPlayListener3 != null) {
            iVideoPlayListener3.onPlaybackStateChanged(this.videoStateInquirer, this.playEntity, i);
        }
    }

    public void handleMaskInfoCallback(int i, int i2, String str) {
        IVideoPlayListener iVideoPlayListener = this.videoPlayListener;
        if (iVideoPlayListener != null) {
            iVideoPlayListener.onBarrageMaskCallback(this.videoStateInquirer, this.playEntity, i2, str);
        }
    }

    public void handleSubInfoCallback(int i, int i2, String str) {
        IVideoPlayListener iVideoPlayListener = this.videoPlayListener;
        if (iVideoPlayListener != null) {
            iVideoPlayListener.onExternalSubtitlesCallback(this.videoStateInquirer, this.playEntity, i2, str);
        }
    }

    @Override // X.C2351041Gtn, com.ss.ttvideoengine.VideoEngineCallback
    public void onVideoSizeChanged(TTVideoEngine tTVideoEngine, int i, int i2) {
        IVideoPlayListener iVideoPlayListener = this.videoPlayListener;
        if (iVideoPlayListener != null) {
            iVideoPlayListener.onVideoSizeChanged(this.videoStateInquirer, this.playEntity, i, i2);
        }
    }

    private void setResolution(String str, boolean z, boolean z2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        setResolution(C0IPA.LIZ(str), z, z2);
    }

    private void setResolution(Resolution resolution, boolean z, boolean z2) {
        boolean z3;
        String title;
        if (resolution == null) {
            return;
        }
        boolean z4 = false;
        if (this.resolution != resolution) {
            C2330251G3g c2330251G3gLIZIZ = C2330251G3g.LIZIZ("SetResolution", PathID.PLAY, 6);
            if (c2330251G3gLIZIZ != null) {
                c2330251G3gLIZIZ.LIZ("resolution", resolution.toString());
                LogTracer.INS.addTrace(this.playEntity, c2330251G3gLIZIZ);
            }
            z3 = true;
        } else {
            z3 = false;
        }
        this.targetResolution = resolution;
        if (this.resolution == null) {
            this.resolution = resolution;
        }
        Resolution resolution2 = Resolution.Auto;
        if (resolution == resolution2) {
            this.resolution = resolution2;
        } else if (this.resolution == resolution2 && resolution == this.autoResolution) {
            this.resolution = resolution;
        }
        IVideoPlayListener iVideoPlayListener = this.videoPlayListener;
        if (iVideoPlayListener != null && z3) {
            iVideoPlayListener.onResolutionChanged(this.videoStateInquirer, this.playEntity, resolution, z);
        }
        TTVideoEngine tTVideoEngine = this.videoEngine;
        if (tTVideoEngine != null) {
            if (resolution == resolution2) {
                if (z2) {
                    tTVideoEngine.setIntOption(29, 1);
                }
            } else if (z2) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("setResolution:");
                sb.append(resolution);
                sb.append(" title:");
                PlayEntity playEntity = this.playEntity;
                if (playEntity == null) {
                    title = "entity null";
                } else {
                    title = playEntity.getTitle();
                }
                sb.append(title);
                StringBuilderCache.release(sb);
                this.videoEngine.configResolution(resolution);
            }
            if (resolution == resolution2) {
                z4 = true;
            }
            this.autoQuality = z4;
            if (this.prepareCalled && !this.renderStarted) {
                this.resolution = resolution;
            }
        }
    }

    @Override // X.C1HSJ
    public void configResolutionByQuality(boolean z, String str, boolean z2, boolean z3, String str2) {
        boolean z4;
        if (this.videoEngine != null) {
            if (z2 && !isDashSource() && !isSupportSeamlessSwitch(this.mVideoModel)) {
                return;
            }
            boolean z5 = this.autoQuality;
            String currentQualityDesc = getCurrentQualityDesc();
            if (z5 != z2 || (!TextUtils.isEmpty(str) && !str.equals(currentQualityDesc))) {
                z4 = true;
            } else {
                z4 = false;
            }
            if (!z && this.videoPlayListener != null && ((z3 || !TextUtils.isEmpty(str)) && z4)) {
                this.videoPlayListener.onResolutionChangedByQuality(this.videoStateInquirer, this.playEntity, str, z2, z3);
            }
            this.autoQuality = z2;
            if (z2) {
                this.videoEngine.setIntOption(29, 1);
                return;
            }
            if (TextUtils.isEmpty(str)) {
                return;
            }
            List<String> listGeRealSupportedQualityInfos = geRealSupportedQualityInfos();
            if (listGeRealSupportedQualityInfos == null || listGeRealSupportedQualityInfos.size() == 0 || (listGeRealSupportedQualityInfos.size() == 1 && TextUtils.isEmpty(listGeRealSupportedQualityInfos.get(0)))) {
                for (Map.Entry entry : ((ConcurrentHashMap) C469690INg.LIZ).entrySet()) {
                    if (entry != null && str.equals(entry.getValue())) {
                        Resolution resolution = (Resolution) entry.getKey();
                        if (resolution == null) {
                            return;
                        }
                        this.currentQualityDesc = str;
                        this.videoEngine.configResolution(resolution);
                        return;
                    }
                }
                return;
            }
            this.currentQualityDesc = str;
            HashMap map = new HashMap();
            map.put(32, str);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("configResolutionByQuality:");
            sb.append(str);
            StringBuilderCache.release(sb);
            this.videoEngine.configParams(getTargetResolutionByQuality(str), map);
        }
    }
}
