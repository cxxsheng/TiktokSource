package com.ss.android.excitingvideo.video;

import X.C21475518uM;
import X.C457320Hpn;
import com.bytedance.android.ad.rewarded.settings.BDARSettingsManager;
import com.bytedance.android.ad.rewarded.settings.BDARSettingsModel;
import com.bytedance.android.ad.rewarded.settings.PlayerConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.excitingvideo.model.SdkAbTestParams;
import com.ss.android.excitingvideo.model.VideoAd;
import com.ss.android.excitingvideo.model.VideoCacheModel;
import com.ss.android.excitingvideo.monitor.ExcitingSdkMonitorUtils;
import com.ss.android.excitingvideo.utils.RewardLogUtils;
import com.ss.android.excitingvideo.video.VideoPreloadManager;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.ttvideoengine.IPreLoaderItemCallBackListener;
import com.ss.ttvideoengine.PreLoaderItemCallBackInfo;
import com.ss.ttvideoengine.PreloaderVidItem;
import com.ss.ttvideoengine.PreloaderVidItemListener;
import com.ss.ttvideoengine.PreloaderVideoModelItem;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.VideoEngineInfoListener;
import com.ss.ttvideoengine.VideoEngineInfos;
import com.ss.ttvideoengine.model.VideoInfo;
import com.ss.ttvideoengine.model.VideoModel;
import com.ss.ttvideoengine.model.VideoRef;
import com.xiaomi.clientreport.data.Config;
import java.util.List;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class VideoPreloadManager {
    public static final VideoPreloadManager INSTANCE = new VideoPreloadManager();

    private final boolean enableVideoPreload(VideoAd videoAd, int i) {
        SdkAbTestParams sdkAbTestParams;
        SdkAbTestParams sdkAbTestParams2;
        if (i != 1) {
            if (i != 2 || videoAd == null || (sdkAbTestParams2 = videoAd.getSdkAbTestParams()) == null || sdkAbTestParams2.LJIILLIIL() != 1) {
                return false;
            }
        } else if (videoAd == null || (sdkAbTestParams = videoAd.getSdkAbTestParams()) == null || sdkAbTestParams.LJJ() != 1) {
            return false;
        }
        return true;
    }

    private final long getVideoPreloadSize(VideoAd videoAd, int i) {
        SdkAbTestParams sdkAbTestParams;
        long jLJJIJ;
        SdkAbTestParams sdkAbTestParams2;
        if (i != 1) {
            if (i != 2 || videoAd == null || (sdkAbTestParams2 = videoAd.getSdkAbTestParams()) == null) {
                return Config.DEFAULT_MAX_FILE_LENGTH;
            }
            jLJJIJ = sdkAbTestParams2.LJJIIZ();
            if (jLJJIJ <= 0) {
                return Config.DEFAULT_MAX_FILE_LENGTH;
            }
        } else {
            if (videoAd == null || (sdkAbTestParams = videoAd.getSdkAbTestParams()) == null) {
                return Config.DEFAULT_MAX_FILE_LENGTH;
            }
            jLJJIJ = sdkAbTestParams.LJJIJ();
            if (jLJJIJ <= 0) {
                return Config.DEFAULT_MAX_FILE_LENGTH;
            }
        }
        return jLJJIJ * 1024;
    }

    @JvmStatic
    public static final boolean preloadVideo(VideoCacheModel videoCacheModel, int i) {
        Intrinsics.checkNotNullParameter(videoCacheModel, "videoCacheModel");
        BDARSettingsModel settings = BDARSettingsManager.INSTANCE.getSettings();
        if (settings != null && settings.LJIIIIZZ()) {
            videoCacheModel.createVideoAgent();
            return true;
        }
        VideoAd videoAd = videoCacheModel.getVideoAd();
        if (videoAd != null) {
            preloadVideo(videoAd, i);
        }
        return false;
    }

    @JvmStatic
    public static final boolean preloadVideo(VideoAd videoAd, int i) throws JSONException {
        Intrinsics.checkNotNullParameter(videoAd, "videoAd");
        if (!INSTANCE.enableVideoPreload(videoAd, i)) {
            return false;
        }
        try {
            String videoModel = videoAd.getVideoModel();
            if (videoModel != null && videoModel.length() != 0) {
                preloadVideoByVideoModel(videoAd, i);
                return true;
            }
            preloadVideoByVid(videoAd, i);
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.exc.vi.vid201", "preloadVideo", "java/lang/Exception", ProfileManager.VERSION);
            ExcitingSdkMonitorUtils.monitorLogInfo(videoAd, 9, UGCMonitor.TYPE_VIDEO, e, i);
            return false;
        }
    }

    @JvmStatic
    public static final void preloadVideoByVid(final VideoAd videoAd, final int i) {
        boolean z;
        PlayerConfig playerConfig;
        String videoId = videoAd.getVideoId();
        if (videoId != null && videoId.length() != 0) {
            String videoId2 = videoAd.getVideoId();
            Intrinsics.checkNotNullExpressionValue(videoId2, "videoAd.videoId");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("videoPreload VideoPreloadManager preloadVideoByVid() called with: vid = [");
            sb.append(videoId2);
            sb.append(']');
            RewardLogUtils.debug(StringBuilderCache.release(sb));
            BDARSettingsModel settings = BDARSettingsManager.INSTANCE.getSettings();
            if (settings != null && (playerConfig = settings.getPlayerConfig()) != null && playerConfig.LJFF()) {
                z = true;
            } else {
                z = false;
            }
            PreloaderVidItem preloaderVidItem = new PreloaderVidItem(videoId2, C21475518uM.LIZ(videoAd), INSTANCE.getVideoPreloadSize(videoAd, i), z);
            preloaderVidItem.mPriorityLevel = 100;
            preloaderVidItem.setNetworkClient(new C457320Hpn());
            preloaderVidItem.mApiVersion = 1;
            preloaderVidItem.mListener = new PreloaderVidItemListener() { // from class: X.0IQ2
                @Override // com.ss.ttvideoengine.PreloaderVidItemListener
                public final void onUsingUrlInfos(List<? extends VideoInfo> urlInfos) {
                    Intrinsics.checkNotNullParameter(urlInfos, "urlInfos");
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("videoPreload VideoPreloadManager onUsingUrlInfos() called with: urlInfos = [");
                    sb2.append(urlInfos);
                    sb2.append(']');
                    RewardLogUtils.debug(StringBuilderCache.release(sb2));
                }

                @Override // com.ss.ttvideoengine.PreloaderVidItemListener
                public final String authString(String videoId3, int i2) {
                    Intrinsics.checkNotNullParameter(videoId3, "videoId");
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("videoPreload VideoPreloadManager authString() called with: videoId = [");
                    sb2.append(videoId3);
                    sb2.append("], apiVersion = [");
                    sb2.append(i2);
                    sb2.append(']');
                    RewardLogUtils.debug(StringBuilderCache.release(sb2));
                    return "";
                }

                @Override // com.ss.ttvideoengine.PreloaderVidItemListener
                public final String apiString(Map<String, String> param, String videoId3, int i2) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    Intrinsics.checkNotNullParameter(videoId3, "videoId");
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("videoPreload VideoPreloadManager apiString() called with: param = [");
                    sb2.append(param);
                    sb2.append("], videoId = [");
                    sb2.append(videoId3);
                    sb2.append("], apiVersion = [");
                    sb2.append(i2);
                    sb2.append(']');
                    RewardLogUtils.debug(StringBuilderCache.release(sb2));
                    String strLIZ = C19829712bU.LIZ(videoId3, param);
                    Intrinsics.checkNotNullExpressionValue(strLIZ, "getUrlWithVideoId(Defaul…DANCE_SP, videoId, param)");
                    return strLIZ;
                }
            };
            preloaderVidItem.setCallBackListener(new IPreLoaderItemCallBackListener() { // from class: X.18vA
                @Override // com.ss.ttvideoengine.IPreLoaderItemCallBackListener
                public final void preloadItemInfo(PreLoaderItemCallBackInfo preLoaderItemCallBackInfo) throws JSONException {
                    VideoPreloadManager.preloadVideoByVid$lambda$1(videoAd, i, preLoaderItemCallBackInfo);
                }
            });
            TTVideoEngine.addTask(preloaderVidItem);
        }
    }

    @JvmStatic
    public static final void preloadVideoByVideoModel(final VideoAd videoAd, final int i) {
        String videoModel = videoAd.getVideoModel();
        if (videoModel != null && videoModel.length() != 0) {
            VideoModel videoModel2 = new VideoModel();
            VideoRef videoRef = new VideoRef();
            videoRef.extractFields(new JSONObject(videoAd.getVideoModel()));
            videoModel2.setVideoRef(videoRef);
            PreloaderVideoModelItem preloaderVideoModelItem = new PreloaderVideoModelItem(videoModel2, C21475518uM.LIZ(videoAd), INSTANCE.getVideoPreloadSize(videoAd, i), false);
            preloaderVideoModelItem.setPriorityLevel(100);
            preloaderVideoModelItem.setCallBackListener(new IPreLoaderItemCallBackListener() { // from class: X.18v9
                @Override // com.ss.ttvideoengine.IPreLoaderItemCallBackListener
                public final void preloadItemInfo(PreLoaderItemCallBackInfo preLoaderItemCallBackInfo) throws JSONException {
                    VideoPreloadManager.preloadVideoByVideoModel$lambda$4(videoAd, i, preLoaderItemCallBackInfo);
                }
            });
            TTVideoEngine.addTask(preloaderVideoModelItem);
        }
    }

    @JvmStatic
    public static final void setPreloadOptions(TTVideoEngine tTVideoEngine, final VideoAd videoAd, final int i) {
        if (!INSTANCE.enableVideoPreload(videoAd, i)) {
            return;
        }
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        if (tTVideoEngine != null) {
            tTVideoEngine.setIntOption(BalanceExecutionNormalLow.ID, 1);
            tTVideoEngine.setIntOption(21, 1);
            tTVideoEngine.setIntOption(161, 1048576);
            tTVideoEngine.setVideoEngineInfoListener(new VideoEngineInfoListener() { // from class: X.18v8
                @Override // com.ss.ttvideoengine.VideoEngineInfoListener
                public final void onVideoEngineInfos(VideoEngineInfos videoEngineInfos) throws JSONException {
                    VideoPreloadManager.setPreloadOptions$lambda$5(booleanRef, videoAd, i, videoEngineInfos);
                }
            });
        }
    }

    public static final void preloadVideoByVid$lambda$1(VideoAd videoAd, int i, PreLoaderItemCallBackInfo preLoaderItemCallBackInfo) throws JSONException {
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(videoAd, "$videoAd");
        Integer numValueOf2 = null;
        if (preLoaderItemCallBackInfo != null) {
            numValueOf = Integer.valueOf(preLoaderItemCallBackInfo.getKey());
        } else {
            numValueOf = null;
        }
        if (numValueOf != null) {
            if (numValueOf.intValue() == 2) {
                ExcitingSdkMonitorUtils.monitorLogInfo(videoAd, 8, "videoId", null, i);
            } else if (numValueOf.intValue() == 3) {
                ExcitingSdkMonitorUtils.monitorLogInfo(videoAd, 9, "videoId", null, i);
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("videoPreload VideoPreloadManager preloadItemInfo ");
        if (preLoaderItemCallBackInfo != null) {
            numValueOf2 = Integer.valueOf(preLoaderItemCallBackInfo.getKey());
        }
        sb.append(numValueOf2);
        RewardLogUtils.debug(StringBuilderCache.release(sb));
    }

    public static final void preloadVideoByVideoModel$lambda$4(VideoAd videoAd, int i, PreLoaderItemCallBackInfo preLoaderItemCallBackInfo) throws JSONException {
        Integer numValueOf;
        Integer numValueOf2;
        Intrinsics.checkNotNullParameter(videoAd, "$videoAd");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("videoPreload VideoPreloadManager preloadVideoByVideoMode preloadItemInfo ");
        if (preLoaderItemCallBackInfo != null) {
            numValueOf = Integer.valueOf(preLoaderItemCallBackInfo.getKey());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        RewardLogUtils.debug(StringBuilderCache.release(sb));
        if (preLoaderItemCallBackInfo != null) {
            numValueOf2 = Integer.valueOf(preLoaderItemCallBackInfo.getKey());
        } else {
            numValueOf2 = null;
        }
        if (numValueOf2 != null) {
            if (numValueOf2.intValue() == 2) {
                ExcitingSdkMonitorUtils.monitorLogInfo(videoAd, 8, "videoModel", null, i);
            } else {
                if (numValueOf2.intValue() != 3) {
                    return;
                }
                ExcitingSdkMonitorUtils.monitorLogInfo(videoAd, 9, "videoModel", null, i);
            }
        }
    }

    public static final void setPreloadOptions$lambda$5(Ref.BooleanRef hasHitCache, VideoAd videoAd, int i, VideoEngineInfos videoEngineInfos) throws JSONException {
        String key;
        String usingMDLPlayTaskKey;
        Long lValueOf;
        Intrinsics.checkNotNullParameter(hasHitCache, "$hasHitCache");
        if (!hasHitCache.element && videoEngineInfos != null && (key = videoEngineInfos.getKey()) != null && key.equals("mdlhitcachesize")) {
            hasHitCache.element = true;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("usingMDLPlayTaskKey = ");
            if (videoEngineInfos != null) {
                usingMDLPlayTaskKey = videoEngineInfos.getUsingMDLPlayTaskKey();
            } else {
                usingMDLPlayTaskKey = null;
            }
            sb.append(usingMDLPlayTaskKey);
            sb.append(", usingMDLHitCacheSize = ");
            if (videoEngineInfos != null) {
                lValueOf = Long.valueOf(videoEngineInfos.getUsingMDLHitCacheSize());
            } else {
                lValueOf = null;
            }
            sb.append(lValueOf);
            String strRelease = StringBuilderCache.release(sb);
            ExcitingSdkMonitorUtils.monitorLogInfo(videoAd, 10, strRelease, null, i);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("videoPreload onVideoEngineInfos() called with: ");
            sb2.append(strRelease);
            RewardLogUtils.debug(StringBuilderCache.release(sb2));
        }
    }
}
