package com.ss.android.videoshop.controller;

import X.C02GL;
import X.C0IPA;
import X.C1HSI;
import X.C1HSJ;
import X.C1HSL;
import X.C1HSR;
import X.C1HSS;
import X.C2362191HSc;
import X.C2362261HSj;
import X.C2362271HSk;
import X.C2362291HSm;
import X.C2362301HSn;
import X.C2362321HSp;
import X.C2362381HSv;
import X.C469630INa;
import X.C469660INd;
import X.C469670INe;
import X.C469680INf;
import X.C469690INg;
import X.C469700INh;
import X.C470120IOx;
import X.InterfaceC2362341HSr;
import X.InterfaceC2362351HSs;
import X.InterfaceC2362361HSt;
import android.content.Context;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.Message;
import android.text.TextUtils;
import android.util.Pair;
import android.util.SparseArray;
import android.view.Surface;
import android.view.SurfaceHolder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.videoshop.api.IPlayUrlConstructor;
import com.ss.android.videoshop.api.IVideoContext;
import com.ss.android.videoshop.api.IVideoEngineFactory;
import com.ss.android.videoshop.api.IVideoPlayListener;
import com.ss.android.videoshop.api.VideoShop;
import com.ss.android.videoshop.api.VideoStateInquirer;
import com.ss.android.videoshop.controller.AsyncVideoMsg;
import com.ss.android.videoshop.controller.RefactorVideoController;
import com.ss.android.videoshop.entity.PlayEntity;
import com.ss.android.videoshop.log.VideoTraceState;
import com.ss.android.videoshop.log.VideoTracer;
import com.ss.android.videoshop.settings.PlaySettings;
import com.ss.android.videoshop.utils.GlobalHandler;
import com.ss.ttm.player.PlaybackParams;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.VideoEngineInfos;
import com.ss.ttvideoengine.model.VideoInfo;
import com.ss.ttvideoengine.model.VideoModel;
import com.ss.ttvideoengine.model.VideoRef;
import com.ss.ttvideoengine.net.TTVNetClient;
import com.ss.ttvideoengine.utils.Error;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes48.dex */
public class RefactorVideoController implements C1HSJ, C1HSR {
    public boolean asyncPosition;
    public boolean asyncRelease;
    public int bufferCount;
    public boolean canCountBuffer;
    public final WeakHandler controllerHandler;
    public C2362301HSn dataSource;
    public boolean forceUseLitePlayer;
    public final WeakHandler handler;
    public final WeakHandler.IHandler handlerListener;
    public boolean loop;
    public C469700INh mEngineCallback;
    public int mLastProgressUpdatePosition;
    public SurfaceHolder mSurfaceHolder;
    public C1HSI mTTVideoPlayer;
    public int mVideoViewType;
    public boolean mute;
    public PlayEntity playEntity;
    public PlaybackParams playbackParams;
    public int playerType;
    public boolean releaseEngineEnabled;
    public boolean rememberVideoPosition;
    public int renderMode;
    public boolean seekToEnd;
    public boolean shouldMarkPushTime;
    public Surface surface;
    public boolean tryToInterceptPlay;
    public TTVNetClient ttvNetClient;
    public IVideoContext videoContext;
    public IVideoEngineFactory videoEngineFactory;
    public C469670INe videoInfoBean;
    public C1HSS videoInfoQuery;
    public InterfaceC2362341HSr videoPlayConfiger;
    public IVideoPlayListener videoPlayListener;
    public C2362321HSp videoPlayStatusQuery;
    public C2362261HSj videoSourceInfo;
    public VideoStateInquirer videoStateInquirer;
    public WeakHandler.IHandler weakIHandler;

    public void cleanVideoEngine() {
    }

    @Override // X.C1HSJ
    public void setVideoMethodOpt(boolean z) {
    }

    public boolean asyncRelease() {
        return this.asyncRelease;
    }

    @Override // X.C1HSJ
    public PlayEntity getPlayEntity() {
        return this.playEntity;
    }

    @Override // X.C1HSJ
    public PlaybackParams getPlaybackParams() {
        return this.playbackParams;
    }

    @Override // X.C1HSR
    public C469670INe getVideoInfoBean() {
        return this.videoInfoBean;
    }

    public C1HSS getVideoInfoQuery() {
        return this.videoInfoQuery;
    }

    public C2362321HSp getVideoPlayStatusQuery() {
        return this.videoPlayStatusQuery;
    }

    @Override // X.C1HSR
    public C2362261HSj getVideoSourceInfo() {
        return this.videoSourceInfo;
    }

    @Override // X.C1HSJ
    public VideoStateInquirer getVideoStateInquirer() {
        return this.videoStateInquirer;
    }

    @Override // X.C1HSR
    public int getVideoViewType() {
        return this.mVideoViewType;
    }

    @Override // X.C1HSJ
    public boolean isReleaseEngineEnabled() {
        return this.releaseEngineEnabled;
    }

    public boolean isTryToInterceptPlay() {
        return this.tryToInterceptPlay;
    }

    public RefactorVideoController() {
        this(null);
    }

    @Override // X.C1HSJ
    public List<VideoInfo> getAllVideoInfoList() {
        return getVideoModelInfo().LIZJ;
    }

    @Override // X.C1HSJ
    public int getCurrentPosition() {
        return getCurrentPosition(this.asyncPosition);
    }

    @Override // X.C1HSJ
    public String getCurrentQualityDesc() {
        return this.videoInfoQuery.LIZ();
    }

    @Override // X.C1HSJ
    public int getEarDurationForLastLoop() {
        return this.videoInfoQuery.LJ;
    }

    @Override // X.C1HSJ
    public int getPlayStartType() {
        return this.videoPlayStatusQuery.LJII;
    }

    @Override // X.C1HSJ
    public int getResolutionCount() {
        return getVideoModelInfo().LIZLLL;
    }

    @Override // X.C1HSJ
    public long getStartPlayPosition() {
        return (int) this.videoInfoQuery.LJIIIIZZ;
    }

    @Override // X.C1HSJ
    public TTVideoEngine getVideoEngine() {
        return this.mTTVideoPlayer.LIZIZ;
    }

    @Override // X.C1HSJ
    public SparseArray<VideoInfo> getVideoInfos() {
        return getVideoModelInfo().LIZIZ;
    }

    @Override // X.C1HSJ
    public VideoModel getVideoModel() {
        return getVideoModelInfo().LIZ;
    }

    public C469680INf getVideoModelInfo() {
        return this.videoInfoBean.LIZ;
    }

    @Override // X.C1HSJ
    public int getWatchedDurationForLastLoop() {
        return this.videoInfoQuery.LIZJ;
    }

    @Override // X.C1HSJ
    public boolean isCurrentAutoQuality() {
        return this.videoInfoQuery.LJFF;
    }

    @Override // X.C1HSJ
    public boolean isLoop() {
        return this.videoInfoQuery.LIZIZ();
    }

    @Override // X.C1HSJ
    public boolean isPlayed() {
        return this.videoPlayStatusQuery.LIZLLL;
    }

    @Override // X.C1HSJ
    public boolean isPrepared() {
        return this.videoPlayStatusQuery.LIZJ;
    }

    @Override // X.C1HSJ
    public boolean isRenderStarted() {
        return this.videoPlayStatusQuery.LJ;
    }

    @Override // X.C1HSJ
    public boolean isVideoPlayCompleted() {
        return this.videoPlayStatusQuery.LIZ();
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
    public Bitmap captureVideoCurrentFrame() {
        TTVideoEngine tTVideoEngine = this.videoInfoQuery.LIZ;
        if (tTVideoEngine != null) {
            return tTVideoEngine.saveFrame();
        }
        return null;
    }

    @Override // X.C1HSJ
    public void clearSurfaceIfUseSurfaceView() {
        TTVideoEngine tTVideoEngine = this.mTTVideoPlayer.LIZIZ;
        if (tTVideoEngine != null) {
            tTVideoEngine.setSurfaceSync(null);
        }
    }

    @Override // X.C1HSJ
    public int getDuration() {
        TTVideoEngine tTVideoEngine = this.videoInfoQuery.LIZ;
        if (tTVideoEngine != null) {
            return tTVideoEngine.getDuration();
        }
        return 0;
    }

    @Override // X.C1HSJ
    public float getMaxVolume() {
        TTVideoEngine tTVideoEngine = this.videoInfoQuery.LIZ;
        if (tTVideoEngine != null) {
            return tTVideoEngine.getMaxVolume();
        }
        return 0.0f;
    }

    @Override // X.C1HSJ
    public float getVolume() {
        TTVideoEngine tTVideoEngine = this.videoInfoQuery.LIZ;
        if (tTVideoEngine != null) {
            return tTVideoEngine.getVolume();
        }
        return 0.0f;
    }

    @Override // X.C1HSJ
    public int getWatchedDuration() {
        TTVideoEngine tTVideoEngine = this.videoInfoQuery.LIZ;
        if (tTVideoEngine != null) {
            return tTVideoEngine.getWatchedDuration();
        }
        return 0;
    }

    @Override // X.C1HSJ
    public boolean isDashSource() {
        TTVideoEngine tTVideoEngine = this.videoInfoQuery.LIZ;
        if (tTVideoEngine != null && tTVideoEngine.isDashSource()) {
            return true;
        }
        return false;
    }

    @Override // X.C1HSJ
    public boolean isPlayUsedSR() {
        TTVideoEngine tTVideoEngine = this.videoInfoQuery.LIZ;
        if (tTVideoEngine != null && tTVideoEngine.isplaybackUsedSR()) {
            return true;
        }
        return false;
    }

    @Override // X.C1HSJ
    public boolean isPlaying() {
        TTVideoEngine tTVideoEngine = this.videoPlayStatusQuery.LIZ;
        if (tTVideoEngine != null && tTVideoEngine.getPlaybackState() == 1) {
            return true;
        }
        return false;
    }

    @Override // X.C1HSJ
    public boolean isReleased() {
        if (this.videoPlayStatusQuery.LIZ == null) {
            return true;
        }
        return false;
    }

    @Override // X.C1HSJ
    public boolean isShouldPlay() {
        TTVideoEngine tTVideoEngine = this.videoPlayStatusQuery.LIZ;
        if (tTVideoEngine != null && tTVideoEngine.isShouldPlay()) {
            return true;
        }
        return false;
    }

    @Override // X.C1HSJ
    public boolean isStarted() {
        TTVideoEngine tTVideoEngine = this.videoPlayStatusQuery.LIZ;
        if (tTVideoEngine != null && tTVideoEngine.isStarted()) {
            return true;
        }
        return false;
    }

    @Override // X.C1HSJ
    public boolean isSystemPlayer() {
        TTVideoEngine tTVideoEngine = this.videoInfoQuery.LIZ;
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

    @Override // X.C1HSR
    public boolean prepareCalledPlayNotCalled() {
        C2362321HSp c2362321HSp = this.videoPlayStatusQuery;
        if (c2362321HSp.LIZIZ && !c2362321HSp.LIZLLL) {
            return true;
        }
        return false;
    }

    @Override // X.C1HSR
    public void responseEngineInitPlay() {
        IVideoPlayListener iVideoPlayListener = this.videoPlayListener;
        if (iVideoPlayListener != null) {
            iVideoPlayListener.onEngineInitPlay(this.videoStateInquirer, this.playEntity);
        }
    }

    @Override // X.C1HSR
    public void responseOnVideoPause() {
        pauseProgressUpdate();
        IVideoPlayListener iVideoPlayListener = this.videoPlayListener;
        if (iVideoPlayListener != null) {
            iVideoPlayListener.onVideoPause(this.videoStateInquirer, this.playEntity);
        }
    }

    @Override // X.C1HSR
    public void responseOnVideoPlay() {
        resumeProgressUpdate();
        IVideoPlayListener iVideoPlayListener = this.videoPlayListener;
        if (iVideoPlayListener != null) {
            iVideoPlayListener.onVideoPlay(this.videoStateInquirer, this.playEntity);
        }
    }

    @Override // X.C1HSR
    public void responsePrepare() {
        IVideoPlayListener iVideoPlayListener = this.videoPlayListener;
        if (iVideoPlayListener != null) {
            iVideoPlayListener.onPrepare(this.videoStateInquirer, this.playEntity);
        }
    }

    @Override // X.C1HSR
    public void responsePrepared() {
        updatePlayStatus(3);
        IVideoPlayListener iVideoPlayListener = this.videoPlayListener;
        if (iVideoPlayListener != null) {
            iVideoPlayListener.onPrepared(this.videoStateInquirer, this.playEntity);
        }
    }

    @Override // X.C1HSJ
    public void resumeProgressUpdate() {
        WeakHandler weakHandler = this.handler;
        if (weakHandler != null) {
            weakHandler.sendEmptyMessage(AsyncVideoMsg.UPDATE_PROGRESS.getWhat());
        }
    }

    @Override // X.C1HSJ
    public Resolution getAutoResolution() {
        if (this.videoPlayStatusQuery.LIZ == null) {
            return this.videoInfoQuery.LJI;
        }
        TTVideoEngine tTVideoEngine = this.videoInfoQuery.LIZ;
        if (tTVideoEngine != null) {
            return tTVideoEngine.getCurrentResolution();
        }
        return null;
    }

    @Override // X.C1HSJ
    public Resolution getResolution() {
        C1HSS c1hss = this.videoInfoQuery;
        if (c1hss.LJFF) {
            return Resolution.Auto;
        }
        TTVideoEngine tTVideoEngine = c1hss.LIZ;
        if (tTVideoEngine != null) {
            return tTVideoEngine.getCurrentResolution();
        }
        return null;
    }

    @Override // X.C1HSJ
    public boolean isError() {
        TTVideoEngine tTVideoEngine = this.videoPlayStatusQuery.LIZ;
        if (tTVideoEngine != null && tTVideoEngine.getPlaybackState() == 3) {
            return true;
        }
        return false;
    }

    @Override // X.C1HSJ
    public boolean isLoading() {
        TTVideoEngine tTVideoEngine = this.videoPlayStatusQuery.LIZ;
        if (tTVideoEngine != null && tTVideoEngine.getLoadState() == 2) {
            return true;
        }
        return false;
    }

    @Override // X.C1HSJ
    public boolean isPaused() {
        TTVideoEngine tTVideoEngine = this.videoPlayStatusQuery.LIZ;
        if (tTVideoEngine != null && tTVideoEngine.getPlaybackState() == 2) {
            return true;
        }
        return false;
    }

    @Override // X.C1HSJ
    public boolean isSupportRealAbr() {
        if (!C470120IOx.LIZ(this.videoInfoBean.LIZ.LIZ) && !isDashSource()) {
            return false;
        }
        return true;
    }

    @Override // X.C1HSR
    public void responseRenderStart() {
        updatePlayStatus(4);
        IVideoPlayListener iVideoPlayListener = this.videoPlayListener;
        if (iVideoPlayListener != null) {
            iVideoPlayListener.onPreRenderStart(this.videoStateInquirer, this.playEntity);
            this.videoPlayListener.onRenderStart(this.videoStateInquirer, this.playEntity);
        }
    }

    public void responseSubtitlePathInfo() {
        String str;
        IVideoPlayListener iVideoPlayListener = this.videoPlayListener;
        if (iVideoPlayListener != null) {
            C469660INd c469660INd = this.videoInfoBean.LIZIZ;
            if (c469660INd != null) {
                str = c469660INd.LIZ;
            } else {
                str = null;
            }
            iVideoPlayListener.onExternalSubtitlesPathInfoCallback(this.videoStateInquirer, this.playEntity, str, null);
        }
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

    private void updateVideoSize() {
        List<VideoInfo> videoInfoList = getVideoModel().getVideoInfoList();
        if (this.videoPlayListener != null && videoInfoList != null) {
            for (VideoInfo videoInfo : videoInfoList) {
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

    @Override // X.C1HSR
    public void configPrepareToPlay() {
        if (this.videoPlayStatusQuery.LIZIZ) {
            if (this.surface != null && (getVideoViewType() == 0 || getVideoViewType() == 2)) {
                setSurface(this.surface);
            } else {
                SurfaceHolder surfaceHolder = this.mSurfaceHolder;
                if (surfaceHolder != null) {
                    setSurfaceHolder(surfaceHolder);
                }
            }
            this.mTTVideoPlayer.LIZIZ(100, 1);
        }
    }

    @Override // X.C1HSJ
    public C2362191HSc fetchVideoSnapshotInfo() {
        C2362191HSc c2362191HSc = new C2362191HSc();
        c2362191HSc.LIZ = this.mTTVideoPlayer.LIZIZ;
        c2362191HSc.LIZIZ = this.videoPlayStatusQuery.LIZ();
        c2362191HSc.LIZJ = this.playEntity;
        c2362191HSc.LIZLLL = this.videoInfoQuery.LJI;
        C469680INf c469680INf = this.videoInfoBean.LIZ;
        c2362191HSc.LJ = c469680INf.LIZLLL;
        c2362191HSc.LJFF = this.playbackParams;
        c2362191HSc.LJI = c469680INf.LIZIZ;
        getCurrentVideoInfo();
        c2362191HSc.LJII = this.videoInfoQuery.LIZIZ();
        c2362191HSc.LJIIJ = this.asyncRelease;
        return c2362191HSc;
    }

    @Override // X.C1HSR
    public void initVideoEngine() {
        TTVideoEngine tTVideoEngineNewVideoEngine;
        IVideoEngineFactory iVideoEngineFactory = this.videoEngineFactory;
        if (iVideoEngineFactory instanceof InterfaceC2362351HSs) {
            InterfaceC2362351HSs interfaceC2362351HSs = (InterfaceC2362351HSs) iVideoEngineFactory;
            tTVideoEngineNewVideoEngine = new TTVideoEngine(VideoShop.getAppContext(), interfaceC2362351HSs.LIZJ(), interfaceC2362351HSs.LIZ());
            InterfaceC2362351HSs interfaceC2362351HSs2 = (InterfaceC2362351HSs) this.videoEngineFactory;
            VideoShop.getAppContext();
            interfaceC2362351HSs2.initVideoEngine();
        } else {
            tTVideoEngineNewVideoEngine = iVideoEngineFactory.newVideoEngine(VideoShop.getAppContext(), this.playerType, this.playEntity, this.videoContext);
        }
        bindEngine(tTVideoEngineNewVideoEngine);
    }

    private void resetEngineAndData() {
        this.mTTVideoPlayer.LIZ(this.asyncRelease, true);
        this.mEngineCallback.LIZIZ();
        C1HSS c1hss = this.videoInfoQuery;
        c1hss.LIZ = null;
        c1hss.LIZIZ = 0;
        c1hss.LIZJ = 0;
        c1hss.LIZLLL = 0;
        c1hss.LJ = 0;
        c1hss.LJI = null;
        c1hss.LJII = null;
        c1hss.LJFF = false;
        c1hss.LJIIIIZZ = 0L;
        C2362321HSp c2362321HSp = this.videoPlayStatusQuery;
        c2362321HSp.LIZJ = false;
        c2362321HSp.LJ = false;
        c2362321HSp.LJFF = false;
        c2362321HSp.LIZLLL = false;
        c2362321HSp.LIZ = null;
        c2362321HSp.LJI = false;
        c2362321HSp.LIZIZ = false;
        c2362321HSp.LJII = 1;
        C469670INe c469670INe = this.videoInfoBean;
        C469680INf c469680INf = c469670INe.LIZ;
        c469680INf.LIZ = null;
        c469680INf.LIZLLL = 0;
        c469680INf.LIZIZ.clear();
        ((ArrayList) c469680INf.LIZJ).clear();
        c469670INe.LIZIZ = null;
        c469670INe.LIZJ = null;
        this.videoSourceInfo = null;
    }

    @Override // X.C1HSR
    public void doPrepare() {
        String str;
        updatePlayStatus(2);
        C1HSI c1hsi = this.mTTVideoPlayer;
        c1hsi.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("prepare_video vid:");
        C2362261HSj c2362261HSj = c1hsi.LIZJ;
        String str2 = "";
        if (c2362261HSj == null) {
            str = "";
        } else {
            str = c2362261HSj.LIZIZ;
        }
        sb.append(str);
        sb.append(" hashCode:");
        sb.append(c1hsi.hashCode());
        sb.append(" title:");
        C2362261HSj c2362261HSj2 = c1hsi.LIZJ;
        if (c2362261HSj2 != null) {
            str2 = c2362261HSj2.LJI;
        }
        sb.append(str2);
        StringBuilderCache.release(sb);
        TTVideoEngine tTVideoEngine = c1hsi.LIZIZ;
        if (tTVideoEngine != null) {
            tTVideoEngine.prepare();
        }
    }

    @Override // X.C1HSJ
    public VideoInfo getCurrentVideoInfo() {
        List<VideoInfo> list = getVideoModelInfo().LIZJ;
        if (list != null) {
            String currentQualityDesc = getCurrentQualityDesc();
            if (!TextUtils.isEmpty(currentQualityDesc)) {
                for (VideoInfo videoInfo : list) {
                    if (currentQualityDesc.equals(videoInfo.getValueStr(32))) {
                        return videoInfo;
                    }
                }
            }
            Resolution autoResolution = getAutoResolution();
            if (autoResolution != null) {
                for (VideoInfo videoInfo2 : list) {
                    if (videoInfo2 != null && videoInfo2.getResolution() == autoResolution) {
                        return videoInfo2;
                    }
                }
                return null;
            }
            return null;
        }
        return null;
    }

    @Override // X.C1HSJ
    public void pause() {
        String str;
        C1HSI c1hsi = this.mTTVideoPlayer;
        c1hsi.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("pause_video vid:");
        C2362261HSj c2362261HSj = c1hsi.LIZJ;
        String str2 = "";
        if (c2362261HSj == null) {
            str = "";
        } else {
            str = c2362261HSj.LIZIZ;
        }
        sb.append(str);
        sb.append(" hashCode:");
        sb.append(c1hsi.hashCode());
        sb.append(" title:");
        C2362261HSj c2362261HSj2 = c1hsi.LIZJ;
        if (c2362261HSj2 != null) {
            str2 = c2362261HSj2.LJI;
        }
        sb.append(str2);
        StringBuilderCache.release(sb);
        TTVideoEngine tTVideoEngine = c1hsi.LIZIZ;
        if (tTVideoEngine != null) {
            tTVideoEngine.pause();
        }
        pauseProgressUpdate();
    }

    @Override // X.C1HSR
    public void responseCompleted() {
        String videoId;
        updatePlayStatus(5);
        if (!this.videoInfoQuery.LIZIZ()) {
            pauseProgressUpdate();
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
        IVideoPlayListener iVideoPlayListener = this.videoPlayListener;
        if (iVideoPlayListener != null) {
            iVideoPlayListener.onVideoPreCompleted(this.videoStateInquirer, this.playEntity);
            this.videoPlayListener.onVideoCompleted(this.videoStateInquirer, this.playEntity);
            if (this.videoInfoQuery.LIZIZ()) {
                this.videoPlayListener.onVideoReplay(this.videoStateInquirer, this.playEntity);
                updatePlayStatus(6);
            }
        }
    }

    @Override // X.C1HSJ
    public List<String> supportedQualityInfos() {
        String[] strArrSupportedQualityInfos;
        C1HSS c1hss = this.videoInfoQuery;
        List<VideoInfo> list = this.videoInfoBean.LIZ.LIZJ;
        TTVideoEngine tTVideoEngine = c1hss.LIZ;
        if (tTVideoEngine != null && (strArrSupportedQualityInfos = tTVideoEngine.supportedQualityInfos()) != null && strArrSupportedQualityInfos.length > 0 && (strArrSupportedQualityInfos.length != 1 || !TextUtils.isEmpty(strArrSupportedQualityInfos[0]))) {
            return Arrays.asList(strArrSupportedQualityInfos);
        }
        ArrayList arrayList = new ArrayList();
        if (list == null) {
            return arrayList;
        }
        for (VideoInfo videoInfo : list) {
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
        return arrayList;
    }

    @Override // X.C1HSR
    public C2362261HSj buildVideoSourceInfo() {
        C2362291HSm c2362291HSm = new C2362291HSm();
        if (this.playEntity.getDirectUrlUseDataLoader() != null) {
            Pair<String, String> pair = new Pair<>(this.playEntity.getDirectUrlUseDataLoader(), this.playEntity.getPreloadTaskKey());
            c2362291HSm.LIZ = 5;
            c2362291HSm.LJFF = pair;
        } else if (this.playEntity.getVideoModel() != null) {
            c2362291HSm.LIZ = 2;
            c2362291HSm.LIZJ = this.playEntity.getVideoModel();
        } else if (!TextUtils.isEmpty(this.playEntity.getLocalUrl())) {
            c2362291HSm.LIZ = 3;
            c2362291HSm.LIZLLL = this.playEntity.getLocalUrl();
        } else if (!TextUtils.isEmpty(this.playEntity.getVideoUrl())) {
            c2362291HSm.LIZ = 4;
            c2362291HSm.LJ = this.playEntity.getVideoUrl();
        } else if (!TextUtils.isEmpty(this.playEntity.getMusicUrl())) {
            c2362291HSm.LIZ = 4;
            c2362291HSm.LJ = this.playEntity.getMusicUrl();
        } else if (!TextUtils.isEmpty(this.playEntity.getMusicPath())) {
            c2362291HSm.LIZ = 3;
            c2362291HSm.LIZLLL = this.playEntity.getMusicPath();
        } else {
            this.playEntity.getLocalVideoSource();
        }
        c2362291HSm.LIZIZ = this.playEntity.getVideoId();
        String title = this.playEntity.getTitle();
        C2362261HSj c2362261HSj = new C2362261HSj();
        c2362261HSj.LIZ = c2362291HSm.LIZ;
        c2362261HSj.LIZIZ = c2362291HSm.LIZIZ;
        c2362261HSj.LIZJ = c2362291HSm.LIZJ;
        c2362261HSj.LIZLLL = c2362291HSm.LIZLLL;
        c2362261HSj.LJ = c2362291HSm.LJ;
        c2362261HSj.LJFF = c2362291HSm.LJFF;
        c2362261HSj.LJI = title;
        this.videoSourceInfo = c2362261HSj;
        return c2362261HSj;
    }

    @Override // X.C1HSR
    public void doEnginePlay() {
        String str;
        InterfaceC2362341HSr interfaceC2362341HSr;
        updatePlayStatus(1);
        if (this.tryToInterceptPlay && ((getVideoModelInfo().LIZIZ != null || getVideoModelInfo().LIZJ != null) && (interfaceC2362341HSr = this.videoPlayConfiger) != null && interfaceC2362341HSr.interceptPlay(NetworkUtils.getNetworkTypeFast(VideoShop.getAppContext())))) {
            VideoTracer.INS.trace(this.playEntity, VideoTraceState.CONTROLLER_INTERCEPT_DO_PLAY, null, null, this.videoStateInquirer);
            return;
        }
        C1HSI c1hsi = this.mTTVideoPlayer;
        c1hsi.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("play_video vid:");
        C2362261HSj c2362261HSj = c1hsi.LIZJ;
        String str2 = "";
        if (c2362261HSj == null) {
            str = "";
        } else {
            str = c2362261HSj.LIZIZ;
        }
        sb.append(str);
        sb.append(" hashCode:");
        sb.append(c1hsi.hashCode());
        sb.append(" title:");
        C2362261HSj c2362261HSj2 = c1hsi.LIZJ;
        if (c2362261HSj2 != null) {
            str2 = c2362261HSj2.LJI;
        }
        sb.append(str2);
        StringBuilderCache.release(sb);
        TTVideoEngine tTVideoEngine = c1hsi.LIZIZ;
        if (tTVideoEngine != null) {
            tTVideoEngine.play();
        }
        IVideoPlayListener iVideoPlayListener = this.videoPlayListener;
        if (iVideoPlayListener != null) {
            iVideoPlayListener.onEnginePlayStart(this.videoStateInquirer, this.playEntity, getPlayStartType());
        }
        this.bufferCount = 0;
    }

    @Override // X.C1HSJ
    public void prepare() {
        if (this.playEntity == null) {
            return;
        }
        C2362321HSp c2362321HSp = this.videoPlayStatusQuery;
        if (!c2362321HSp.LIZJ && !c2362321HSp.LIZIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("prepare videoEngine:");
            sb.append(this.mTTVideoPlayer.LIZIZ);
            sb.append(", vid:");
            sb.append(this.playEntity.getVideoId());
            sb.append(", hashCode:");
            sb.append(hashCode());
            sb.append(", thread:");
            sb.append(ThreadMethodProxy.currentThread());
            sb.append(" title:");
            sb.append(this.playEntity.getTitle());
            StringBuilderCache.release(sb);
            resetEngineAndData();
            C1HSI c1hsi = this.mTTVideoPlayer;
            c1hsi.LIZ.initVideoEngine();
            C2362261HSj c2362261HSjBuildVideoSourceInfo = c1hsi.LIZ.buildVideoSourceInfo();
            c1hsi.LJFF(c2362261HSjBuildVideoSourceInfo);
            if (c2362261HSjBuildVideoSourceInfo.LIZ == 2) {
                c1hsi.LIZ.responseFetchedVideoModel(c2362261HSjBuildVideoSourceInfo.LIZJ);
            }
            c1hsi.LIZJ(c1hsi.LIZ.generateEngineParam(true));
            c1hsi.LIZ.doPrepare();
        }
    }

    @Override // X.C1HSJ
    public void release() {
        PlayEntity playEntity;
        if (isReleased()) {
            return;
        }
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
        updatePlayStatus(8);
        IVideoPlayListener iVideoPlayListener = this.videoPlayListener;
        if (iVideoPlayListener != null) {
            iVideoPlayListener.onVideoPreRelease(this.videoStateInquirer, this.playEntity);
        }
        pauseProgressUpdate();
        if (!this.videoPlayStatusQuery.LIZ()) {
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
        this.mTTVideoPlayer.LIZ(this.asyncRelease, this.releaseEngineEnabled);
        C2362321HSp c2362321HSp = this.videoPlayStatusQuery;
        c2362321HSp.LIZJ = false;
        c2362321HSp.LJ = false;
        c2362321HSp.LJFF = false;
        c2362321HSp.LIZLLL = false;
        c2362321HSp.LIZ = null;
        c2362321HSp.LJI = false;
        c2362321HSp.LIZIZ = false;
        c2362321HSp.LJII = 1;
        C1HSS c1hss = this.videoInfoQuery;
        c1hss.LIZ = null;
        c1hss.LIZIZ = 0;
        c1hss.LIZJ = 0;
        c1hss.LIZLLL = 0;
        c1hss.LJ = 0;
        c1hss.LJI = null;
        c1hss.LJII = null;
        c1hss.LJFF = false;
        c1hss.LJIIIIZZ = 0L;
        this.mEngineCallback.LIZIZ();
        C469670INe c469670INe = this.videoInfoBean;
        C469680INf c469680INf = c469670INe.LIZ;
        c469680INf.LIZ = null;
        c469680INf.LIZLLL = 0;
        c469680INf.LIZIZ.clear();
        ((ArrayList) c469680INf.LIZJ).clear();
        c469670INe.LIZIZ = null;
        c469670INe.LIZJ = null;
        IVideoPlayListener iVideoPlayListener2 = this.videoPlayListener;
        if (iVideoPlayListener2 != null) {
            iVideoPlayListener2.onVideoReleased(this.videoStateInquirer, this.playEntity);
        }
    }

    @Override // X.C1HSJ
    public void play() {
        if (this.playEntity == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("play videoEngine:");
        sb.append(this.mTTVideoPlayer.LIZIZ);
        sb.append(", vid:");
        sb.append(this.playEntity.getVideoId());
        sb.append(", hashCode:");
        sb.append(hashCode());
        sb.append(", title:");
        sb.append(this.playEntity.getTitle());
        StringBuilderCache.release(sb);
        if (this.videoPlayStatusQuery.LJI) {
            this.videoPlayListener.onVideoRetry(this.videoStateInquirer, this.playEntity);
            resetEngineAndData();
        }
        this.bufferCount = 0;
        C1HSI c1hsi = this.mTTVideoPlayer;
        c1hsi.getClass();
        if (c1hsi.LIZIZ == null) {
            c1hsi.LIZ.initVideoEngine();
            C2362261HSj c2362261HSjBuildVideoSourceInfo = c1hsi.LIZ.buildVideoSourceInfo();
            c1hsi.LJFF(c2362261HSjBuildVideoSourceInfo);
            c1hsi.LIZ.responseEngineInitPlay();
            c1hsi.LIZJ(c1hsi.LIZ.generateEngineParam(false));
            if (c2362261HSjBuildVideoSourceInfo.LIZ != 2 || !c1hsi.LIZ.responseFetchedVideoModel(c2362261HSjBuildVideoSourceInfo.LIZJ)) {
                c1hsi.LIZ.doEnginePlay();
                return;
            }
            return;
        }
        C2362321HSp c2362321HSp = this.videoPlayStatusQuery;
        if (c2362321HSp.LIZLLL) {
            if (c2362321HSp.LIZ()) {
                this.videoPlayListener.onVideoReplay(this.videoStateInquirer, this.playEntity);
            }
            doEnginePlay();
            return;
        }
        if (c2362321HSp.LIZIZ) {
            IVideoPlayListener iVideoPlayListener = this.videoPlayListener;
            if (iVideoPlayListener != null) {
                iVideoPlayListener.onFetchVideoModel(this.videoStateInquirer, this.playEntity, false);
                this.videoPlayListener.onEngineInitPlay(this.videoStateInquirer, this.playEntity);
            }
            if (this.videoPlayStatusQuery.LIZJ) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("prepared play:");
                sb2.append(this.playEntity.getVideoId());
                sb2.append(" title:");
                sb2.append(this.playEntity.getTitle());
                StringBuilderCache.release(sb2);
                C1HSI c1hsi2 = this.mTTVideoPlayer;
                c1hsi2.LIZ.configPrepareToPlay();
                c1hsi2.LIZ.doEnginePlay();
                IVideoPlayListener iVideoPlayListener2 = this.videoPlayListener;
                if (iVideoPlayListener2 != null) {
                    iVideoPlayListener2.onPrepared(this.videoStateInquirer, this.playEntity);
                    return;
                }
                return;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("preparing play:");
            sb3.append(this.playEntity.getVideoId());
            sb3.append(" title:");
            sb3.append(this.playEntity.getTitle());
            StringBuilderCache.release(sb3);
            if (this.videoPlayListener != null) {
                TTVideoEngine tTVideoEngine = this.videoPlayStatusQuery.LIZ;
                if (tTVideoEngine != null && tTVideoEngine.getPlaybackState() == 3) {
                    this.videoPlayListener.onVideoRetry(this.videoStateInquirer, this.playEntity);
                } else if (isVideoPlayCompleted()) {
                    this.videoPlayListener.onVideoReplay(this.videoStateInquirer, this.playEntity);
                }
            }
            C1HSI c1hsi3 = this.mTTVideoPlayer;
            c1hsi3.LIZ.configPrepareToPlay();
            c1hsi3.LIZ.doEnginePlay();
            return;
        }
        doEnginePlay();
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

    private void updatePlayStatus(int i) {
        updatePlayStatus(i, null);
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
    public void setSurface(Surface surface) {
        this.surface = surface;
        this.mTTVideoPlayer.LIZLLL(surface);
    }

    @Override // X.C1HSJ
    public void setSurfaceHolder(SurfaceHolder surfaceHolder) {
        this.mSurfaceHolder = surfaceHolder;
        this.mTTVideoPlayer.LJ(surfaceHolder);
    }

    @Override // X.C1HSJ
    public void setVideoEngineFactory(IVideoEngineFactory iVideoEngineFactory) {
        if (iVideoEngineFactory != null) {
            this.videoEngineFactory = iVideoEngineFactory;
        }
    }

    @Override // X.C1HSJ
    public Resolution getTargetResolutionByQuality(String str) {
        this.videoInfoBean.LIZ.getClass();
        return C469680INf.LIZ(str);
    }

    @Override // X.C1HSJ
    public void openTextureRenderSR(boolean z) {
        TTVideoEngine tTVideoEngine = this.mTTVideoPlayer.LIZIZ;
        if (tTVideoEngine != null) {
            tTVideoEngine.openTextureSR(true, z);
        }
    }

    @Override // X.C1HSR
    public void responseBufferingUpdate(int i) {
        IVideoPlayListener iVideoPlayListener = this.videoPlayListener;
        if (iVideoPlayListener != null) {
            iVideoPlayListener.onBufferingUpdate(this.videoStateInquirer, this.playEntity, i);
        }
    }

    @Override // X.C1HSR
    public void responseError(Error error) {
        updatePlayStatus(7, error);
        IVideoPlayListener iVideoPlayListener = this.videoPlayListener;
        if (iVideoPlayListener != null) {
            iVideoPlayListener.onError(this.videoStateInquirer, this.playEntity, error);
        }
    }

    @Override // X.C1HSR
    public void responsePlaybackStateChanged(int i) {
        IVideoPlayListener iVideoPlayListener = this.videoPlayListener;
        if (iVideoPlayListener != null) {
            iVideoPlayListener.onPlaybackStateChanged(this.videoStateInquirer, this.playEntity, i);
        }
    }

    @Override // X.C1HSR
    public void responseStreamChanged(int i) {
        IVideoPlayListener iVideoPlayListener = this.videoPlayListener;
        if (iVideoPlayListener != null) {
            iVideoPlayListener.onStreamChanged(this.videoStateInquirer, this.playEntity, i);
        }
    }

    @Override // X.C1HSR
    public void responseVideoStatusException(int i) {
        IVideoPlayListener iVideoPlayListener = this.videoPlayListener;
        if (iVideoPlayListener != null) {
            iVideoPlayListener.onVideoStatusException(this.videoStateInquirer, this.playEntity, i);
        }
    }

    @Override // X.C1HSJ
    public void setLoop(boolean z) {
        this.loop = z;
        TTVideoEngine tTVideoEngine = this.mTTVideoPlayer.LIZIZ;
        if (tTVideoEngine != null) {
            tTVideoEngine.setLooping(z);
        }
    }

    @Override // X.C1HSJ
    public void setPlaybackParams(PlaybackParams playbackParams) {
        this.playbackParams = playbackParams;
        TTVideoEngine tTVideoEngine = this.mTTVideoPlayer.LIZIZ;
        if (tTVideoEngine != null) {
            tTVideoEngine.setPlaybackParams(playbackParams);
        }
    }

    @Override // X.C1HSJ
    public void setRenderMode(int i) {
        this.renderMode = i;
        TTVideoEngine tTVideoEngine = this.mTTVideoPlayer.LIZIZ;
        if (tTVideoEngine != null) {
            tTVideoEngine.setIntOption(4, i);
        }
    }

    @Override // X.C1HSJ
    public void setStartTime(int i) {
        TTVideoEngine tTVideoEngine = this.mTTVideoPlayer.LIZIZ;
        if (tTVideoEngine != null) {
            tTVideoEngine.setStartTime(i);
        }
    }

    @Override // X.C1HSJ
    public void setVideoEngine(TTVideoEngine tTVideoEngine) {
        this.mEngineCallback.LIZIZ();
        this.mTTVideoPlayer.LIZIZ = tTVideoEngine;
        this.mEngineCallback.LIZ(tTVideoEngine);
    }

    private void bindEngine(TTVideoEngine tTVideoEngine) {
        this.mTTVideoPlayer.LIZIZ = tTVideoEngine;
        this.mEngineCallback.LIZ(tTVideoEngine);
        this.videoInfoQuery.LIZ = tTVideoEngine;
        this.videoPlayStatusQuery.LIZ = tTVideoEngine;
    }

    @Override // X.C1HSJ
    public int getCurrentPosition(boolean z) {
        if (z && this.asyncPosition) {
            TTVideoEngine tTVideoEngine = this.videoInfoQuery.LIZ;
            if (tTVideoEngine == null) {
                return 0;
            }
            return tTVideoEngine.getCurrentPlaybackTimeAsync();
        }
        TTVideoEngine tTVideoEngine2 = this.videoInfoQuery.LIZ;
        if (tTVideoEngine2 == null) {
            return 0;
        }
        return tTVideoEngine2.getCurrentPlaybackTime();
    }

    @Override // X.C1HSJ
    public Object getEngineLongOptionValue(int i) {
        TTVideoEngine tTVideoEngine = this.videoInfoQuery.LIZ;
        Long lValueOf = null;
        if (tTVideoEngine != null) {
            try {
                lValueOf = Long.valueOf(tTVideoEngine.getLongOption(i));
                return lValueOf;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.videoshop.con2.que1.VideoInfoQuery", "getEngineLongOptionValue", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return lValueOf;
    }

    @Override // X.C1HSJ
    public VideoEngineInfos getVideoEngineInfos(String str) {
        C469630INa c469630INa;
        Map<String, VideoEngineInfos> map;
        if (TextUtils.isEmpty(str) || (c469630INa = this.videoInfoBean.LIZJ) == null || (map = c469630INa.LIZ) == null) {
            return null;
        }
        return map.get(str);
    }

    public void responseBarrageMaskInfo(Bundle bundle) {
        if (this.videoPlayListener != null && bundle != null) {
            this.videoPlayListener.onBarrageMaskCallback(this.videoStateInquirer, this.playEntity, bundle.getInt("pts", 0), bundle.getString("info", ""));
        }
    }

    @Override // X.C1HSR
    public void responseLoadStateChanged(int i) {
        if (i == 1) {
            onBufferEnd();
        } else if (i == 2) {
            onBufferStart();
        }
        IVideoPlayListener iVideoPlayListener = this.videoPlayListener;
        if (iVideoPlayListener != null) {
            iVideoPlayListener.onLoadStateChanged(this.videoStateInquirer, this.playEntity, i);
        }
    }

    public void responseSubtitleInfoCallback(Bundle bundle) {
        if (this.videoPlayListener != null && bundle != null) {
            this.videoPlayListener.onExternalSubtitlesCallback(this.videoStateInquirer, this.playEntity, bundle.getInt("pts", 0), bundle.getString("info", ""));
        }
    }

    public void responseSubtitleSwitchComplete(Bundle bundle) {
        if (this.videoPlayListener != null && bundle != null) {
            this.videoPlayListener.onSubSwitchCompletedCallback(this.videoStateInquirer, this.playEntity, bundle.getInt("success", 0), bundle.getInt("subId", 0));
        }
    }

    @Override // X.C1HSJ
    public void setMute(boolean z) {
        this.mute = z;
        C1HSI c1hsi = this.mTTVideoPlayer;
        if (c1hsi.LIZIZ != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setMute:");
            sb.append(z);
            StringBuilderCache.release(sb);
            c1hsi.LIZIZ.setIsMute(z);
        }
    }

    private VideoInfo getFirstPlayVideoInfo(VideoModel videoModel) {
        if (this.videoPlayConfiger == null) {
            return null;
        }
        VideoRef videoRef = videoModel.getVideoRef();
        InterfaceC2362341HSr interfaceC2362341HSr = this.videoPlayConfiger;
        if (interfaceC2362341HSr instanceof InterfaceC2362361HSt) {
            InterfaceC2362361HSt interfaceC2362361HSt = (InterfaceC2362361HSt) interfaceC2362341HSr;
            VideoInfo videoInfoSelectVideoInfoToPlayV2 = interfaceC2362361HSt.selectVideoInfoToPlayV2(this.videoStateInquirer, videoModel, this.playEntity);
            interfaceC2362361HSt.onVideoInfoSelected(videoInfoSelectVideoInfoToPlayV2, this.videoStateInquirer, videoModel, this.playEntity);
            if (videoInfoSelectVideoInfoToPlayV2 != null) {
                return videoInfoSelectVideoInfoToPlayV2;
            }
        }
        VideoInfo videoInfoSelectVideoInfoToPlay = this.videoPlayConfiger.selectVideoInfoToPlay(videoModel);
        if (videoInfoSelectVideoInfoToPlay == null) {
            return this.videoPlayConfiger.selectVideoInfoToPlay(videoRef);
        }
        return videoInfoSelectVideoInfoToPlay;
    }

    public boolean filterProgressUpdate(int i) {
        PlayEntity playEntity;
        PlaySettings playSettings;
        int progressUpdateFilterInterval;
        boolean z = false;
        if (i <= 0 || (playEntity = this.playEntity) == null || (playSettings = playEntity.getPlaySettings()) == null || playSettings.getProgressUpdateFilterInterval() <= 0 || (progressUpdateFilterInterval = playSettings.getProgressUpdateFilterInterval()) <= 0) {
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

    @Override // X.C1HSR
    public void responseSeekComplete(boolean z) {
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
        if (isPlaying() && (!this.seekToEnd || this.videoInfoQuery.LIZIZ())) {
            resumeProgressUpdate();
        }
        IVideoPlayListener iVideoPlayListener = this.videoPlayListener;
        if (iVideoPlayListener != null) {
            iVideoPlayListener.onVideoSeekComplete(this.videoStateInquirer, this.playEntity, z);
        }
    }

    @Override // X.C1HSR
    public void responseVideoEngineInfos(VideoEngineInfos videoEngineInfos) {
        boolean z;
        IVideoPlayListener iVideoPlayListener = this.videoPlayListener;
        if (iVideoPlayListener != null) {
            iVideoPlayListener.onVideoEngineInfos(this.videoStateInquirer, this.playEntity, videoEngineInfos);
        }
        if (videoEngineInfos.getKey().equals("renderSeekComplete") && this.videoPlayListener != null) {
            if ((videoEngineInfos.getObject() instanceof Integer) && ((Integer) videoEngineInfos.getObject()).intValue() > 0) {
                z = true;
            } else {
                z = false;
            }
            this.videoPlayListener.onRenderSeekComplete(this.videoStateInquirer, this.playEntity, z);
        }
    }

    @Override // X.C1HSJ
    public void resumeVideoSnapshotInfo(C2362191HSc c2362191HSc) {
        if (c2362191HSc == null) {
            return;
        }
        setVideoEngine(c2362191HSc.LIZ);
        this.playEntity = c2362191HSc.LIZJ;
        C1HSS c1hss = this.videoInfoQuery;
        Resolution resolution = c2362191HSc.LIZLLL;
        c1hss.getClass();
        if (resolution == Resolution.Auto) {
            c1hss.LJFF = true;
        }
        c1hss.LJI = resolution;
        this.playbackParams = c2362191HSc.LJFF;
        this.loop = c2362191HSc.LJII;
        this.asyncRelease = c2362191HSc.LJIIJ;
        this.dataSource.LIZIZ = this.playEntity;
        C2362321HSp c2362321HSp = this.videoPlayStatusQuery;
        c2362321HSp.getClass();
        c2362321HSp.LJFF = c2362191HSc.LIZIZ;
        C469680INf c469680INf = this.videoInfoBean.LIZ;
        c469680INf.getClass();
        c469680INf.LIZIZ = c2362191HSc.LJI;
        c469680INf.LIZLLL = c2362191HSc.LJ;
    }

    @Override // X.C1HSJ
    public void seekTo(long j) {
        int duration;
        boolean z;
        String strRelease;
        IVideoPlayListener iVideoPlayListener = this.videoPlayListener;
        if (iVideoPlayListener != null) {
            iVideoPlayListener.onPreVideoSeek(this.videoStateInquirer, this.playEntity, j);
        }
        TTVideoEngine tTVideoEngine = this.videoInfoQuery.LIZ;
        if (tTVideoEngine != null) {
            duration = tTVideoEngine.getDuration();
        } else {
            duration = 0;
        }
        if (j >= duration) {
            z = true;
        } else {
            z = false;
        }
        this.seekToEnd = z;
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
        this.canCountBuffer = false;
        pauseProgressUpdate();
        C1HSI c1hsi = this.mTTVideoPlayer;
        long j2 = (int) j;
        TTVideoEngine tTVideoEngine2 = c1hsi.LIZIZ;
        if (tTVideoEngine2 != null) {
            tTVideoEngine2.seekTo((int) j2, c1hsi.LIZLLL);
        }
        IVideoPlayListener iVideoPlayListener2 = this.videoPlayListener;
        if (iVideoPlayListener2 != null) {
            iVideoPlayListener2.onVideoSeekStart(this.videoStateInquirer, this.playEntity, j);
        }
    }

    public RefactorVideoController(final IVideoContext iVideoContext) {
        this.rememberVideoPosition = true;
        this.canCountBuffer = true;
        this.releaseEngineEnabled = true;
        this.dataSource = new C2362301HSn();
        this.handlerListener = new WeakHandler.IHandler() { // from class: X.1HSN
            @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
            public final void handleMsg(Message message) {
                int progressUpdateInterval;
                TTVideoEngine tTVideoEngine;
                boolean z;
                int duration;
                PlayEntity playEntity;
                PlaySettings playSettings;
                if (C1CE7.LIZ[AsyncVideoMsg.getMsg(message.what).ordinal()] == 1) {
                    PlayEntity playEntity2 = this.a.playEntity;
                    if (playEntity2 != null && (playSettings = playEntity2.getPlaySettings()) != null && playSettings.getProgressUpdateInterval() > 0) {
                        progressUpdateInterval = playSettings.getProgressUpdateInterval();
                    } else {
                        progressUpdateInterval = LivePhotoEditExperiments.DEFAULT;
                    }
                    if (this.a.videoPlayStatusQuery.LIZ != null) {
                        Object obj = message.obj;
                        if (obj != null && ((Boolean) obj).booleanValue()) {
                            z = true;
                        } else {
                            z = false;
                        }
                        int currentPosition = this.a.getCurrentPosition();
                        TTVideoEngine tTVideoEngine2 = this.a.videoInfoQuery.LIZ;
                        if (tTVideoEngine2 != null) {
                            duration = tTVideoEngine2.getDuration();
                        } else {
                            duration = 0;
                        }
                        if (currentPosition >= duration) {
                            currentPosition = duration;
                        }
                        if (duration > 0 && (!z || currentPosition < progressUpdateInterval)) {
                            RefactorVideoController refactorVideoController = this.a;
                            if (refactorVideoController.videoPlayListener != null && !refactorVideoController.filterProgressUpdate(currentPosition)) {
                                RefactorVideoController refactorVideoController2 = this.a;
                                refactorVideoController2.videoPlayListener.onProgressUpdate(refactorVideoController2.videoStateInquirer, refactorVideoController2.playEntity, currentPosition, duration);
                            }
                        }
                        if (!this.a.videoPlayStatusQuery.LIZ() && currentPosition > 0 && (playEntity = this.a.playEntity) != null && !TextUtils.isEmpty(playEntity.getVideoId())) {
                            C02GL.LIZIZ(currentPosition, this.a.playEntity.getVideoId(), this.a.shouldMarkPushTime);
                        }
                    }
                    if (!this.a.videoPlayStatusQuery.LIZ() && (tTVideoEngine = this.a.videoPlayStatusQuery.LIZ) != null && tTVideoEngine.getPlaybackState() == 1) {
                        this.a.handler.sendMessageDelayed(this.a.handler.obtainMessage(AsyncVideoMsg.UPDATE_PROGRESS.getWhat()), progressUpdateInterval);
                    }
                }
            }
        };
        WeakHandler weakHandler = new WeakHandler(this.handlerListener);
        QmiHandler.setName2(weakHandler, "RefactorVideoController_<init>_handler");
        this.handler = weakHandler;
        this.weakIHandler = new WeakHandler.IHandler() { // from class: X.1HSi
            @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
            public final void handleMsg(Message message) {
                Map map;
                switch (message.what) {
                    case 1001:
                        Object obj = message.obj;
                        if (obj instanceof Map) {
                            map = (Map) obj;
                        } else {
                            map = null;
                        }
                        this.a.responseFrameDraw(message.arg1, map);
                        break;
                    case 1002:
                        this.a.responseBarrageMaskInfo(message.getData());
                        break;
                    case 1003:
                        this.a.responseSubtitlePathInfo();
                        break;
                    case 1004:
                        this.a.responseSubtitleInfoCallback(message.getData());
                        break;
                    case 1005:
                        this.a.responseSubtitleSwitchComplete(message.getData());
                        break;
                }
            }
        };
        WeakHandler weakHandler2 = new WeakHandler(GlobalHandler.getMainHandler().getLooper(), this.weakIHandler);
        QmiHandler.setName2(weakHandler2, "RefactorVideoController_<init>_controllerHandler");
        WeakHandler weakHandler3 = weakHandler2;
        this.controllerHandler = weakHandler3;
        this.videoContext = iVideoContext;
        C1HSI c1hsi = new C1HSI();
        this.mTTVideoPlayer = c1hsi;
        c1hsi.LIZ = this;
        this.videoStateInquirer = new VideoStateInquirer(iVideoContext, this) { // from class: X.1HSK
            public final C2362321HSp LIZ;
            public final C1HSS LIZIZ;
            public final IVideoContext LIZJ;
            public final RefactorVideoController LIZLLL;

            @Override // com.ss.android.videoshop.api.VideoStateInquirer
            public final IVideoContext getVideoContext() {
                return this.LIZJ;
            }

            @Override // com.ss.android.videoshop.api.VideoStateInquirer
            public final List<VideoInfo> getAllVideoInfoList() {
                return this.LIZLLL.getAllVideoInfoList();
            }

            @Override // com.ss.android.videoshop.api.VideoStateInquirer
            public final Resolution getAutoResolution() {
                return this.LIZLLL.getAutoResolution();
            }

            @Override // com.ss.android.videoshop.api.VideoStateInquirer
            public final VideoInfo getCurrentVideoInfo() {
                return this.LIZLLL.getCurrentVideoInfo();
            }

            @Override // com.ss.android.videoshop.api.VideoStateInquirer
            public final int getEarDurationForLastLoop() {
                return this.LIZLLL.getEarDurationForLastLoop();
            }

            @Override // com.ss.android.videoshop.api.VideoStateInquirer
            public final PlaybackParams getPlaybackParams() {
                return this.LIZLLL.getPlaybackParams();
            }

            @Override // com.ss.android.videoshop.api.VideoStateInquirer
            public final Resolution getResolution() {
                return this.LIZLLL.getResolution();
            }

            @Override // com.ss.android.videoshop.api.VideoStateInquirer
            public final int getResolutionCount() {
                return this.LIZLLL.getResolutionCount();
            }

            @Override // com.ss.android.videoshop.api.VideoStateInquirer
            public final long getStartPlayPosition() {
                return (int) this.LIZIZ.LJIIIIZZ;
            }

            @Override // com.ss.android.videoshop.api.VideoStateInquirer
            public final TTVideoEngine getVideoEngine() {
                return this.LIZLLL.getVideoEngine();
            }

            @Override // com.ss.android.videoshop.api.VideoStateInquirer
            public final SparseArray<VideoInfo> getVideoInfos() {
                return this.LIZLLL.getVideoInfos();
            }

            @Override // com.ss.android.videoshop.api.VideoStateInquirer
            public final VideoModel getVideoModel() {
                return this.LIZLLL.getVideoModel();
            }

            @Override // com.ss.android.videoshop.api.VideoStateInquirer
            public final int getWatchedDuration() {
                return this.LIZLLL.getWatchedDuration();
            }

            @Override // com.ss.android.videoshop.api.VideoStateInquirer
            public final int getWatchedDurationForLastLoop() {
                return this.LIZLLL.getWatchedDurationForLastLoop();
            }

            @Override // com.ss.android.videoshop.api.VideoStateInquirer
            public final boolean isReleaseEngineEnabled() {
                return this.LIZLLL.isReleaseEngineEnabled();
            }

            @Override // com.ss.android.videoshop.api.VideoStateInquirer
            public final boolean isSupportRealAbr() {
                return this.LIZLLL.isSupportRealAbr();
            }

            @Override // com.ss.android.videoshop.api.VideoStateInquirer
            public final boolean isUseSurfaceView() {
                return this.LIZLLL.isUseSurfaceView();
            }

            @Override // com.ss.android.videoshop.api.VideoStateInquirer
            public final List<String> supportedQualityInfoList() {
                return this.LIZLLL.supportedQualityInfos();
            }

            @Override // com.ss.android.videoshop.api.VideoStateInquirer
            public final Context getContext() {
                IVideoContext iVideoContext2 = this.LIZJ;
                if (iVideoContext2 != null) {
                    return iVideoContext2.getContext();
                }
                return null;
            }

            @Override // com.ss.android.videoshop.api.VideoStateInquirer
            public final int getCurrentPosition() {
                return this.LIZLLL.getCurrentPosition();
            }

            @Override // com.ss.android.videoshop.api.VideoStateInquirer
            public final String getCurrentQualityDesc() {
                C1HSS c1hss = this.LIZIZ;
                if (c1hss != null) {
                    return c1hss.LIZ();
                }
                return "";
            }

            @Override // com.ss.android.videoshop.api.VideoStateInquirer
            public final int getDuration() {
                TTVideoEngine tTVideoEngine;
                C1HSS c1hss = this.LIZIZ;
                if (c1hss == null || (tTVideoEngine = c1hss.LIZ) == null) {
                    return 0;
                }
                return tTVideoEngine.getDuration();
            }

            @Override // com.ss.android.videoshop.api.VideoStateInquirer
            public final float getMaxVolume() {
                TTVideoEngine tTVideoEngine;
                C1HSS c1hss = this.LIZIZ;
                if (c1hss == null || (tTVideoEngine = c1hss.LIZ) == null) {
                    return 0.0f;
                }
                return tTVideoEngine.getMaxVolume();
            }

            @Override // com.ss.android.videoshop.api.VideoStateInquirer
            public final int getPlayStartType() {
                C2362321HSp c2362321HSp = this.LIZ;
                if (c2362321HSp != null) {
                    return c2362321HSp.LJII;
                }
                return 1;
            }

            @Override // com.ss.android.videoshop.api.VideoStateInquirer
            public final float getVolume() {
                TTVideoEngine tTVideoEngine;
                C1HSS c1hss = this.LIZIZ;
                if (c1hss == null || (tTVideoEngine = c1hss.LIZ) == null) {
                    return 0.0f;
                }
                return tTVideoEngine.getVolume();
            }

            @Override // com.ss.android.videoshop.api.VideoStateInquirer
            public final boolean isCurrentAutoQuality() {
                C1HSS c1hss = this.LIZIZ;
                if (c1hss != null && c1hss.LJFF) {
                    return true;
                }
                return false;
            }

            @Override // com.ss.android.videoshop.api.VideoStateInquirer
            public final boolean isEnteringFullScreen() {
                IVideoContext iVideoContext2 = this.LIZJ;
                if (iVideoContext2 != null && iVideoContext2.isEnteringFullScreen()) {
                    return true;
                }
                return false;
            }

            @Override // com.ss.android.videoshop.api.VideoStateInquirer
            public final boolean isExitingFullScreen() {
                IVideoContext iVideoContext2 = this.LIZJ;
                if (iVideoContext2 != null && iVideoContext2.isExitingFullScreen()) {
                    return true;
                }
                return false;
            }

            @Override // com.ss.android.videoshop.api.VideoStateInquirer
            public final boolean isFullScreen() {
                IVideoContext iVideoContext2 = this.LIZJ;
                if (iVideoContext2 != null && iVideoContext2.isFullScreen()) {
                    return true;
                }
                return false;
            }

            @Override // com.ss.android.videoshop.api.VideoStateInquirer
            public final boolean isFullScreening() {
                IVideoContext iVideoContext2 = this.LIZJ;
                if (iVideoContext2 != null && iVideoContext2.isFullScreening()) {
                    return true;
                }
                return false;
            }

            @Override // com.ss.android.videoshop.api.VideoStateInquirer
            public final boolean isHalfScreen() {
                IVideoContext iVideoContext2 = this.LIZJ;
                if (iVideoContext2 != null && iVideoContext2.isHalfScreen()) {
                    return true;
                }
                return false;
            }

            @Override // com.ss.android.videoshop.api.VideoStateInquirer
            public final boolean isLoop() {
                C1HSS c1hss = this.LIZIZ;
                if (c1hss != null && c1hss.LIZIZ()) {
                    return true;
                }
                return false;
            }

            @Override // com.ss.android.videoshop.api.VideoStateInquirer
            public final boolean isPlayed() {
                C2362321HSp c2362321HSp = this.LIZ;
                if (c2362321HSp != null && c2362321HSp.LIZLLL) {
                    return true;
                }
                return false;
            }

            @Override // com.ss.android.videoshop.api.VideoStateInquirer
            public final boolean isPrepared() {
                C2362321HSp c2362321HSp = this.LIZ;
                if (c2362321HSp != null && c2362321HSp.LIZJ) {
                    return true;
                }
                return false;
            }

            @Override // com.ss.android.videoshop.api.VideoStateInquirer
            public final boolean isReleased() {
                C2362321HSp c2362321HSp = this.LIZ;
                if (c2362321HSp == null || c2362321HSp.LIZ != null) {
                    return false;
                }
                return true;
            }

            @Override // com.ss.android.videoshop.api.VideoStateInquirer
            public final boolean isRenderStarted() {
                C2362321HSp c2362321HSp = this.LIZ;
                if (c2362321HSp != null && c2362321HSp.LJ) {
                    return true;
                }
                return false;
            }

            @Override // com.ss.android.videoshop.api.VideoStateInquirer
            public final boolean isVideoPlayCompleted() {
                C2362321HSp c2362321HSp = this.LIZ;
                if (c2362321HSp != null && c2362321HSp.LIZ()) {
                    return true;
                }
                return false;
            }

            @Override // com.ss.android.videoshop.api.VideoStateInquirer
            public final boolean isDashSource() {
                TTVideoEngine tTVideoEngine;
                C1HSS c1hss = this.LIZIZ;
                if (c1hss == null || (tTVideoEngine = c1hss.LIZ) == null || !tTVideoEngine.isDashSource()) {
                    return false;
                }
                return true;
            }

            @Override // com.ss.android.videoshop.api.VideoStateInquirer
            public final boolean isError() {
                TTVideoEngine tTVideoEngine;
                C2362321HSp c2362321HSp = this.LIZ;
                if (c2362321HSp == null || (tTVideoEngine = c2362321HSp.LIZ) == null || tTVideoEngine.getPlaybackState() != 3) {
                    return false;
                }
                return true;
            }

            @Override // com.ss.android.videoshop.api.VideoStateInquirer
            public final boolean isLoading() {
                TTVideoEngine tTVideoEngine;
                C2362321HSp c2362321HSp = this.LIZ;
                if (c2362321HSp == null || (tTVideoEngine = c2362321HSp.LIZ) == null || tTVideoEngine.getLoadState() != 2) {
                    return false;
                }
                return true;
            }

            @Override // com.ss.android.videoshop.api.VideoStateInquirer
            public final boolean isOpenSR() {
                TTVideoEngine tTVideoEngine;
                C1HSS c1hss = this.LIZIZ;
                if (c1hss == null || (tTVideoEngine = c1hss.LIZ) == null || !tTVideoEngine.isplaybackUsedSR()) {
                    return false;
                }
                return true;
            }

            @Override // com.ss.android.videoshop.api.VideoStateInquirer
            public final boolean isPaused() {
                TTVideoEngine tTVideoEngine;
                C2362321HSp c2362321HSp = this.LIZ;
                if (c2362321HSp == null || (tTVideoEngine = c2362321HSp.LIZ) == null || tTVideoEngine.getPlaybackState() != 2) {
                    return false;
                }
                return true;
            }

            @Override // com.ss.android.videoshop.api.VideoStateInquirer
            public final boolean isPlaying() {
                TTVideoEngine tTVideoEngine;
                C2362321HSp c2362321HSp = this.LIZ;
                if (c2362321HSp == null || (tTVideoEngine = c2362321HSp.LIZ) == null || tTVideoEngine.getPlaybackState() != 1) {
                    return false;
                }
                return true;
            }

            @Override // com.ss.android.videoshop.api.VideoStateInquirer
            public final boolean isShouldPlay() {
                TTVideoEngine tTVideoEngine;
                C2362321HSp c2362321HSp = this.LIZ;
                if (c2362321HSp == null || (tTVideoEngine = c2362321HSp.LIZ) == null || !tTVideoEngine.isShouldPlay()) {
                    return false;
                }
                return true;
            }

            @Override // com.ss.android.videoshop.api.VideoStateInquirer
            public final boolean isStarted() {
                TTVideoEngine tTVideoEngine;
                C2362321HSp c2362321HSp = this.LIZ;
                if (c2362321HSp == null || (tTVideoEngine = c2362321HSp.LIZ) == null || !tTVideoEngine.isStarted()) {
                    return false;
                }
                return true;
            }

            @Override // com.ss.android.videoshop.api.VideoStateInquirer
            public final boolean isSystemPlayer() {
                TTVideoEngine tTVideoEngine;
                C1HSS c1hss = this.LIZIZ;
                if (c1hss == null || (tTVideoEngine = c1hss.LIZ) == null || !tTVideoEngine.isSystemPlayer()) {
                    return false;
                }
                return true;
            }

            @Override // com.ss.android.videoshop.api.VideoStateInquirer
            public final int getCurrentPosition(boolean z) {
                return this.LIZLLL.getCurrentPosition(z);
            }

            @Override // com.ss.android.videoshop.api.VideoStateInquirer
            public final Resolution getTargetResolutionByQuality(String str) {
                return this.LIZLLL.getTargetResolutionByQuality(str);
            }

            @Override // com.ss.android.videoshop.api.VideoStateInquirer
            public final VideoEngineInfos getVideoEngineInfos(String str) {
                return this.LIZLLL.getVideoEngineInfos(str);
            }

            @Override // com.ss.android.videoshop.api.VideoStateInquirer
            public final Object getEngineLongOptionValue(int i) {
                TTVideoEngine tTVideoEngine;
                C1HSS c1hss = this.LIZIZ;
                Long lValueOf = null;
                if (c1hss != null && (tTVideoEngine = c1hss.LIZ) != null) {
                    try {
                        lValueOf = Long.valueOf(tTVideoEngine.getLongOption(i));
                        return lValueOf;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.videoshop.con2.que1.VideoInfoQuery", "getEngineLongOptionValue", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
                return lValueOf;
            }

            {
                this.LIZJ = iVideoContext;
                this.LIZLLL = this;
                this.LIZ = this.getVideoPlayStatusQuery();
                this.LIZIZ = this.getVideoInfoQuery();
            }

            @Override // com.ss.android.videoshop.api.VideoStateInquirer
            public final Bitmap getBitmap(int i, int i2) {
                IVideoContext iVideoContext2 = this.LIZJ;
                if (iVideoContext2 != null) {
                    return iVideoContext2.getVideoFrame(i, i2);
                }
                return null;
            }

            @Override // com.ss.android.videoshop.api.VideoStateInquirer
            public final void getBitmap(C1HTI c1hti, int i, int i2) {
                IVideoContext iVideoContext2 = this.LIZJ;
                if (iVideoContext2 != null) {
                    iVideoContext2.getVideoFrame(c1hti, i, i2);
                } else {
                    c1hti.LIZ(null);
                }
            }

            @Override // com.ss.android.videoshop.api.VideoStateInquirer
            public final Bitmap getBitmapMax(int i, int i2, boolean z) {
                IVideoContext iVideoContext2 = this.LIZJ;
                if (iVideoContext2 != null) {
                    return iVideoContext2.getVideoFrameMax(i, i2, z);
                }
                return null;
            }

            @Override // com.ss.android.videoshop.api.VideoStateInquirer
            public final void getBitmapMax(C1HTI c1hti, int i, int i2, boolean z) {
                IVideoContext iVideoContext2 = this.LIZJ;
                if (iVideoContext2 != null) {
                    iVideoContext2.getVideoFrameMax(c1hti, i, i2, z);
                } else {
                    c1hti.LIZ(null);
                }
            }
        };
        this.videoPlayStatusQuery = new C2362321HSp();
        this.videoInfoQuery = new C1HSS();
        this.videoInfoBean = new C469670INe();
        C469700INh c469700INh = new C469700INh();
        this.mEngineCallback = c469700INh;
        c469700INh.LJI = this;
        c469700INh.LJII = weakHandler3;
        this.videoStateInquirer = new C1HSL(this, iVideoContext);
        this.videoEngineFactory = new C2362381HSv();
        this.videoPlayConfiger = new C2362271HSk();
    }

    @Override // X.C1HSR
    public boolean responseFetchedVideoModel(VideoModel videoModel) {
        String string;
        InterfaceC2362341HSr interfaceC2362341HSr;
        C469680INf c469680INf = this.videoInfoBean.LIZ;
        c469680INf.LIZ = videoModel;
        boolean zInterceptPlayWhenVideoInfoReady = false;
        if (videoModel != null) {
            VideoRef videoRef = videoModel.getVideoRef();
            c469680INf.LIZIZ = C0IPA.LIZJ(videoRef);
            ArrayList arrayList = new ArrayList();
            if (videoRef != null && videoRef.getVideoInfoList() != null) {
                for (VideoInfo videoInfo : videoRef.getVideoInfoList()) {
                    if (!TextUtils.isEmpty(videoInfo.getValueStr(7))) {
                        arrayList.add(videoInfo);
                    }
                }
            }
            c469680INf.LIZJ = arrayList;
            SparseArray<VideoInfo> sparseArrayLIZJ = C0IPA.LIZJ(videoRef);
            int i = 0;
            for (int size = sparseArrayLIZJ.size() - 1; size >= 0; size--) {
                if (sparseArrayLIZJ.valueAt(size) != null) {
                    i++;
                }
            }
            c469680INf.LIZLLL = i;
        }
        VideoInfo firstPlayVideoInfo = getFirstPlayVideoInfo(videoModel);
        if (firstPlayVideoInfo == null) {
            updateVideoSize();
        }
        setFistPlayResolution(firstPlayVideoInfo);
        if (this.tryToInterceptPlay && (interfaceC2362341HSr = this.videoPlayConfiger) != null) {
            zInterceptPlayWhenVideoInfoReady = interfaceC2362341HSr.interceptPlayWhenVideoInfoReady(videoModel.getVideoRef());
        }
        IVideoPlayListener iVideoPlayListener = this.videoPlayListener;
        if (iVideoPlayListener != null) {
            iVideoPlayListener.onFetchVideoModel(this.videoStateInquirer, this.playEntity, zInterceptPlayWhenVideoInfoReady);
        }
        if (VideoShop.isDebug()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Selected VideoInfo:");
            if (firstPlayVideoInfo == null) {
                string = null;
            } else {
                StringBuilder sb2 = new StringBuilder();
                if (C470120IOx.LIZ(videoModel) && firstPlayVideoInfo.getResolution() == Resolution.Auto) {
                    sb2.append("[res:Auto]");
                } else {
                    sb2.append("[(res:");
                    String valueStr = firstPlayVideoInfo.getValueStr(7);
                    String valueStr2 = firstPlayVideoInfo.getValueStr(32);
                    int valueInt = firstPlayVideoInfo.getValueInt(3);
                    sb2.append(valueStr);
                    sb2.append("),(quality:");
                    sb2.append(valueStr2);
                    sb2.append("),(br:");
                    sb2.append(valueInt);
                    sb2.append(")]");
                }
                string = sb2.toString();
            }
            sb.append(string);
            StringBuilderCache.release(sb);
        }
        return zInterceptPlayWhenVideoInfoReady;
    }

    public void setFistPlayResolution(VideoInfo videoInfo) {
        String str;
        PlayEntity playEntity;
        C1HSS c1hss;
        Resolution resolution;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("get_video_info:");
        if (videoInfo == null) {
            str = null;
        } else {
            str = videoInfo.getValueStr(8) + ", size:" + videoInfo.getValueInt(1) + "*" + videoInfo.getValueInt(2) + ", definition:" + videoInfo.getValueStr(7);
        }
        sb.append(str);
        StringBuilderCache.release(sb);
        if (videoInfo == null) {
            return;
        }
        if (C470120IOx.LIZ(getVideoModelInfo().LIZ)) {
            Resolution resolution2 = videoInfo.getResolution();
            Resolution resolution3 = Resolution.Auto;
            if (resolution2 == resolution3) {
                C1HSS c1hss2 = this.videoInfoQuery;
                c1hss2.getClass();
                c1hss2.LJFF = true;
                c1hss2.LJI = resolution3;
                setResolution(this.videoInfoQuery.LJI, false);
                return;
            }
        }
        C1HSS c1hss3 = this.videoInfoQuery;
        c1hss3.LJFF = false;
        Resolution resolution4 = videoInfo.getResolution();
        if (resolution4 == Resolution.Auto) {
            c1hss3.LJFF = true;
        }
        c1hss3.LJI = resolution4;
        this.videoInfoQuery.LJII = videoInfo.getValueStr(32);
        PlayEntity playEntity2 = this.playEntity;
        if (playEntity2 != null && playEntity2.isUseQualityToChooseVideoInfo() && TextUtils.isEmpty(this.videoInfoQuery.LJII) && (resolution = (c1hss = this.videoInfoQuery).LJI) != null) {
            c1hss.LJII = (String) ((ConcurrentHashMap) C469690INg.LIZ).get(resolution);
        }
        if (!TextUtils.isEmpty(this.videoInfoQuery.LJII) && (playEntity = this.playEntity) != null && playEntity.isUseQualityToChooseVideoInfo()) {
            configResolutionByQuality(true, this.videoInfoQuery.LJII, false, false, "");
        } else {
            setResolution(this.videoInfoQuery.LJI, false);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0046  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x0117  */
    @Override // X.C1HSR
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public X.C1HSW generateEngineParam(boolean r7) {
        /*
            Method dump skipped, instructions count: 293
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.videoshop.controller.RefactorVideoController.generateEngineParam(boolean):X.1HSW");
    }

    @Override // X.C1HSJ
    public void setEngineOption(int i, Object obj) {
        this.mTTVideoPlayer.LIZIZ(i, obj);
    }

    public void responseFrameDraw(int i, Map map) {
        IVideoPlayListener iVideoPlayListener = this.videoPlayListener;
        if (iVideoPlayListener != null) {
            iVideoPlayListener.onFrameDraw(this.videoStateInquirer, this.playEntity, i, map);
        }
    }

    @Override // X.C1HSR
    public void responseVideoSizeChanged(int i, int i2) {
        IVideoPlayListener iVideoPlayListener = this.videoPlayListener;
        if (iVideoPlayListener != null) {
            iVideoPlayListener.onVideoSizeChanged(this.videoStateInquirer, this.playEntity, i, i2);
        }
    }

    @Override // X.C1HSR
    public void responseVideoStreamBitrateChanged(Resolution resolution, int i) {
        IVideoPlayListener iVideoPlayListener = this.videoPlayListener;
        if (iVideoPlayListener != null) {
            iVideoPlayListener.onVideoStreamBitrateChanged(this.videoStateInquirer, this.playEntity, resolution, i);
        }
    }

    public void setResolution(int i, boolean z) {
        for (Resolution resolution : Resolution.values()) {
            if (i == resolution.getIndex()) {
                setResolution(resolution, z);
                return;
            }
        }
    }

    @Override // X.C1HSJ
    public void setVolume(float f, float f2) {
        C1HSI c1hsi = this.mTTVideoPlayer;
        if (c1hsi.LIZIZ != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setVolume left:");
            sb.append(f);
            sb.append(" right:");
            sb.append(f2);
            StringBuilderCache.release(sb);
            c1hsi.LIZIZ.setVolume(f, f2);
        }
    }

    @Override // X.C1HSJ
    public void setResolution(Resolution resolution, boolean z) {
        boolean z2;
        String title;
        if (resolution == null) {
            return;
        }
        C1HSS c1hss = this.videoInfoQuery;
        if (c1hss.LJI != resolution) {
            z2 = true;
        } else {
            z2 = false;
        }
        Resolution resolution2 = Resolution.Auto;
        if (resolution == resolution2) {
            c1hss.LJFF = true;
        }
        c1hss.LJI = resolution;
        IVideoPlayListener iVideoPlayListener = this.videoPlayListener;
        if (iVideoPlayListener != null && z2) {
            iVideoPlayListener.onResolutionChanged(this.videoStateInquirer, this.playEntity, resolution, z);
        }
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
        if (resolution == resolution2) {
            TTVideoEngine tTVideoEngine = this.mTTVideoPlayer.LIZIZ;
            if (tTVideoEngine != null) {
                tTVideoEngine.setIntOption(29, 1);
                return;
            }
            return;
        }
        TTVideoEngine tTVideoEngine2 = this.mTTVideoPlayer.LIZIZ;
        if (tTVideoEngine2 == null) {
            return;
        }
        tTVideoEngine2.configResolution(resolution);
    }

    private void updatePlayStatus(int i, Object obj) {
        C2362321HSp c2362321HSp = this.videoPlayStatusQuery;
        c2362321HSp.getClass();
        switch (i) {
            case 1:
                c2362321HSp.LIZLLL = true;
                if (c2362321HSp.LIZ()) {
                    c2362321HSp.LJII = 3;
                } else {
                    TTVideoEngine tTVideoEngine = c2362321HSp.LIZ;
                    if (tTVideoEngine != null && tTVideoEngine.getPlaybackState() == 2) {
                        c2362321HSp.LJII = 2;
                    } else if (c2362321HSp.LIZIZ && !c2362321HSp.LIZJ) {
                        c2362321HSp.LJII = 5;
                    } else if (c2362321HSp.LIZJ) {
                        c2362321HSp.LJII = 4;
                    } else {
                        c2362321HSp.LJII = 1;
                    }
                }
                c2362321HSp.LJFF = false;
                break;
            case 2:
                c2362321HSp.LJI = false;
                c2362321HSp.LIZIZ = true;
                break;
            case 3:
                c2362321HSp.LIZJ = true;
                break;
            case 4:
                c2362321HSp.LJ = true;
                c2362321HSp.LJI = false;
                break;
            case 5:
                c2362321HSp.LJFF = true;
                break;
            case 6:
                c2362321HSp.LJFF = false;
                break;
            case 7:
                boolean z = obj instanceof Error;
                c2362321HSp.LJI = true;
                c2362321HSp.LJFF = false;
                c2362321HSp.LIZJ = false;
                c2362321HSp.LIZIZ = false;
                c2362321HSp.LIZLLL = false;
                break;
        }
        C1HSS c1hss = this.videoInfoQuery;
        if (i != 5) {
            if (i != 7) {
                if (i != 8) {
                    c1hss.getClass();
                    return;
                } else {
                    c1hss.LIZJ(false);
                    return;
                }
            }
            c1hss.LIZIZ = 0;
            c1hss.LIZLLL = 0;
            return;
        }
        c1hss.LIZJ(true);
    }

    @Override // X.C1HSJ
    public void configResolutionByQuality(boolean z, String str, boolean z2, boolean z3, String str2) {
        boolean z4;
        if (z2 && !isDashSource()) {
            VideoModel videoModel = getVideoModelInfo().LIZ;
            if (videoModel != null) {
                if (!videoModel.isDashSource() && (!videoModel.isMp4Source() || !videoModel.isSupportBash())) {
                    return;
                }
            } else {
                return;
            }
        }
        boolean z5 = this.videoInfoQuery.LJFF;
        String currentQualityDesc = getCurrentQualityDesc();
        if (z5 != z2 || (!TextUtils.isEmpty(str) && !str.equals(currentQualityDesc))) {
            z4 = true;
        } else {
            z4 = false;
        }
        if (!z && this.videoPlayListener != null && ((z3 || !TextUtils.isEmpty(str)) && z4)) {
            this.videoPlayListener.onResolutionChangedByQuality(this.videoStateInquirer, this.playEntity, str, z2, z3);
        }
        this.videoInfoQuery.LJFF = z2;
        if (z2) {
            TTVideoEngine tTVideoEngine = this.mTTVideoPlayer.LIZIZ;
            if (tTVideoEngine != null) {
                tTVideoEngine.setIntOption(29, 1);
                return;
            }
            return;
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        C469680INf c469680INf = this.videoInfoBean.LIZ;
        c469680INf.getClass();
        Resolution resolutionLIZ = C469680INf.LIZ(str);
        this.videoInfoQuery.LJII = str;
        VideoModel videoModel2 = c469680INf.LIZ;
        if (videoModel2 != null && videoModel2.getVideoInfoList() != null) {
            for (VideoInfo videoInfo : c469680INf.LIZ.getVideoInfoList()) {
                if (videoInfo != null && !TextUtils.isEmpty(videoInfo.getValueStr(32))) {
                    C1HSI c1hsi = this.mTTVideoPlayer;
                    if (c1hsi.LIZIZ == null) {
                        return;
                    }
                    HashMap map = new HashMap();
                    map.put(32, str);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("configResolutionByQuality:");
                    sb.append(str);
                    StringBuilderCache.release(sb);
                    c1hsi.LIZIZ.configParams(resolutionLIZ, map);
                    return;
                }
            }
        }
        TTVideoEngine tTVideoEngine2 = this.mTTVideoPlayer.LIZIZ;
        if (tTVideoEngine2 == null) {
            return;
        }
        tTVideoEngine2.configResolution(resolutionLIZ);
    }
}
