package com.ss.ttvideoengine;

import O.O;
import X.C0H44;
import X.C0H49;
import X.C0HKR;
import X.C0HKT;
import X.C0IK5;
import X.C0IKW;
import X.C0IKX;
import X.C0ILQ;
import X.C0ILW;
import X.C0ILX;
import X.C0IM3;
import X.C0IM4;
import X.C0IM6;
import X.C0IM8;
import X.C0IMB;
import X.C0IMD;
import X.C0IME;
import X.C0IMF;
import X.C0IMG;
import X.C0IMI;
import X.C0IMJ;
import X.C0IMK;
import X.C0IML;
import X.C0IMM;
import X.C0IMN;
import X.C0IMR;
import X.C0IMS;
import X.C0IN3;
import X.C0IN5;
import X.C0INI;
import X.C0INJ;
import X.C0INO;
import X.C0INY;
import X.C0IOL;
import X.C0IOM;
import X.C0IOR;
import X.C0IOS;
import X.C0IOU;
import X.C0IOV;
import X.C0IOW;
import X.C0IOX;
import X.C0IOY;
import X.C0IPE;
import X.C0IQ1;
import X.C0IT3;
import X.C1281720jLj;
import X.C13SM;
import X.C13T7;
import X.C1A16;
import X.C1C7B;
import X.C20052813Rj;
import X.C20052913Rk;
import X.C21717019sD;
import X.C21717719sK;
import X.C2178741A8n;
import X.C2178751A8o;
import X.C2178761A8p;
import X.C2178771A8q;
import X.C2178811A8u;
import X.C2178831A8w;
import X.C2178841A8x;
import X.C2185631AZa;
import X.C2351041Gtn;
import X.C2370591HkE;
import X.C2371481Hlf;
import X.C2378241HwZ;
import X.C2378571Hx6;
import X.C434510Gu6;
import X.C445690HSy;
import X.C468760IJr;
import X.C468940IKj;
import X.C469020IKr;
import X.C469410IMe;
import X.C469470IMk;
import X.C469740INl;
import X.C469760INn;
import X.C469920IOd;
import X.C970610bFw;
import X.InterfaceC1095060eUf;
import X.InterfaceC1774120w9v;
import X.InterfaceC20052613Rh;
import X.InterfaceC20052713Ri;
import X.InterfaceC2178721A8l;
import X.InterfaceC2178781A8r;
import X.InterfaceC2178791A8s;
import X.InterfaceC2178801A8t;
import X.InterfaceC2178821A8v;
import X.InterfaceC2378251Hwa;
import X.InterfaceC434500Gu5;
import X.InterfaceC445700HSz;
import X.InterfaceC469190ILi;
import X.InterfaceC469200ILj;
import X.InterfaceC469210ILk;
import X.InterfaceC469220ILl;
import X.InterfaceC469440IMh;
import X.InterfaceC469970IOi;
import X.InterfaceC470380IPx;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Base64;
import android.util.SparseArray;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.View;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.bytedance.vcloud.cacheModule.PlaylistLoaderManager;
import com.bytedance.vcloud.networkpredictor.AwemeSpeedPredictor;
import com.bytedance.vcloud.networkpredictor.DefaultSpeedPredictor;
import com.bytedance.vcloud.networkpredictor.ISpeedPredictor;
import com.bytedance.vcloud.networkpredictor.ISpeedPredictorListener;
import com.bytedance.vcloud.networkpredictor.ISpeedPredictorMLConfig;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.model.DaspSignal;
import com.ss.android.ugc.playerkit.radar.SimRadar;
import com.ss.mediakit.fetcher.AVMDLURLFetcherBridge;
import com.ss.mediakit.medialoader.AVMDLCopyOperation;
import com.ss.mediakit.medialoader.AVMDLCopyOperationListener;
import com.ss.mediakit.medialoader.AVMDLDataLoader;
import com.ss.mediakit.medialoader.AVMDLDataLoaderConfigure;
import com.ss.mediakit.medialoader.AVMDLFileInfo;
import com.ss.mediakit.medialoader.LoaderListener;
import com.ss.mediakit.net.AVMDLCustomHTTPDNSParser;
import com.ss.mediakit.net.AVMDLCustomHTTPDNSParserResult;
import com.ss.mediakit.net.AVMDLDNSParser;
import com.ss.mediakit.net.AVMDLMultiNetwork;
import com.ss.texturerender.TextureRenderManager;
import com.ss.texturerender.VideoSurface;
import com.ss.texturerender.effect.EffectConfig;
import com.ss.ttm.player.AudioProcessor;
import com.ss.ttm.player.IMediaDataSource;
import com.ss.ttm.player.LoadControl;
import com.ss.ttm.player.MediaPlayer;
import com.ss.ttm.player.PlaybackParams;
import com.ss.ttm.player.TTPlayerConfiger;
import com.ss.ttm.player.TraitObject;
import com.ss.ttm.ttvideodecode.Native;
import com.ss.ttvideoengine.DataLoaderHelper;
import com.ss.ttvideoengine.log.IVideoEventLogger;
import com.ss.ttvideoengine.log.VideoEventManager;
import com.ss.ttvideoengine.model.IVideoModel;
import com.ss.ttvideoengine.model.VideoInfo;
import com.ss.ttvideoengine.model.VideoModel;
import com.ss.ttvideoengine.model.VideoRef;
import com.ss.ttvideoengine.net.TTHTTPNetwork;
import com.ss.ttvideoengine.net.TTVNetClient;
import com.ss.ttvideoengine.preloader.TTAVPreloaderItem;
import com.ss.ttvideoengine.selector.shift.BitrateNotMatchException;
import com.ss.ttvideoengine.selector.shift.Shift;
import com.ss.ttvideoengine.selector.strategy.IGearStrategyListener;
import com.ss.ttvideoengine.source.Source;
import com.ss.ttvideoengine.utils.Error;
import com.ss.ttvideoengine.utils.TTHelper;
import com.ss.ttvideoengine.utils.TTVideoEngineLog;
import com.xiaomi.camera.sdk.BuildConfig;
import com.xiaomi.mipush.sdk.Constants;
import java.io.FileDescriptor;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.locks.ReentrantLock;
import okhttp3.OkHttpClient;
import org.json.JSONObject;

/* loaded from: classes42.dex */
public class TTVideoEngine implements InterfaceC2178721A8l {
    public static boolean HTTP_DNS_FIRST = false;
    public static boolean mFallbackUseExoPlayer = false;
    public static boolean mForceUseLitePlayer = false;
    public static boolean mForceUsePluginPlayer = false;
    public static InterfaceC2178781A8r mHARInfo = null;
    public static int sABRAlgorithmType = 0;
    public static int sABRSpeedPredictInputType = 0;
    public static boolean sBuryDataOptimize = false;
    public static int sBuryDataOptimizeV2 = 0;
    public static boolean sColdStartOptimize = false;
    public static int sConfigCenterCheckDiff = 0;
    public static int[] sDNSType = null;
    public static boolean sDetectPrivateField = false;
    public static float sDeviceScore = 0.0f;
    public static int sEnableEncryptBuryData = 0;
    public static int sEnableGloablMuteFeature = 0;
    public static boolean sEngineCrosstalkCheck = true;
    public static int sFixBugGetQualityTypeInVideomodel = 0;
    public static int sGlobalMute = 0;
    public static int sIsReportTestSpeedInfo = 0;
    public static int sNetSpeedAbrPredictType = 0;
    public static int sRefactorFlag = 0;
    public static int sReportSpeedInfoMaxWindowSize = 100;
    public static int sResetConfigCenterWhenStop = 0;
    public static int sTestSpeedInterval = 0;
    public static int sTestSpeedSampleInterval = 500;
    public static int sUseConfigCenter;
    public final String mLogcatTag;
    public final InterfaceC2178721A8l mVideoEngine;
    public static String[] mQualityInfos = new String[0];
    public static List<InterfaceC469220ILl> sEngineStateListeners = new ArrayList();

    public static void addStrategySources(List<InterfaceC470380IPx> list) {
    }

    public static void clearAllStrategy() {
    }

    public static void enableEngineStrategy(int i, int i2) {
    }

    public static String getDeviceID() {
        return "";
    }

    public static String getEngineVersion() {
        return "1.10.174.1";
    }

    public static InterfaceC2178781A8r getHARInfo() {
        return null;
    }

    public static TTVideoEngine getPreRenderEngine(InterfaceC470380IPx interfaceC470380IPx) {
        return null;
    }

    public static TTVideoEngine getPreRenderEngine(String str) {
        return null;
    }

    public static void initAppLog() {
    }

    public static boolean isExpiredIpEnable() {
        return false;
    }

    public static boolean isUsingTTNETHttpDns() {
        return false;
    }

    public static void setDeviceInfo(C2178811A8u c2178811A8u) {
    }

    public static void setEngineStrategyListener(InterfaceC2178791A8s interfaceC2178791A8s) {
    }

    public static void setExpiredIpEnable(boolean z) {
    }

    public static void setSettingConfig(Context context, Map<String, Object> map) {
    }

    public static void setStrategySources(List<InterfaceC470380IPx> list) {
    }

    public static void setUsingTTNETHttpDns(boolean z) {
    }

    public void initEngine(Context context, int i) {
    }

    @Override // X.InterfaceC2178721A8l
    public void pause() {
        com_ss_ttvideoengine_TTVideoEngine_com_ss_android_ugc_aweme_simradar_lancet_TTVideoEngineLancet_pause(this);
    }

    @Override // X.InterfaceC2178721A8l
    public void play() {
        com_ss_ttvideoengine_TTVideoEngine_com_ss_android_ugc_aweme_simradar_lancet_TTVideoEngineLancet_play(this);
    }

    public void resetEngine() {
    }

    public void setDefaultFileCacheDir(String str) {
    }

    public void setFileCacheDir(String str) {
    }

    @Override // X.InterfaceC2178721A8l
    public void stop() {
        com_ss_ttvideoengine_TTVideoEngine_com_ss_android_ugc_aweme_simradar_lancet_TTVideoEngineLancet_stop(this);
    }

    public static String[] getAllQualityInfos() {
        return mQualityInfos;
    }

    public static int[] getDNSType() {
        return sDNSType;
    }

    public static C0IKX getGearStrategyConfig() {
        return C0IKW.LIZ;
    }

    public static int getSpeedPredictorInputType() {
        return sABRSpeedPredictInputType;
    }

    public static boolean isFallbackUseExoPlayer() {
        return mFallbackUseExoPlayer;
    }

    public static boolean isForceUseLitePlayer() {
        return mForceUseLitePlayer;
    }

    public static boolean isForceUsePluginPlayer() {
        return mForceUsePluginPlayer;
    }

    public static boolean isHttpDnsFirst() {
        return HTTP_DNS_FIRST;
    }

    public String logcatTag() {
        return this.mLogcatTag;
    }

    public static void addTask(String str, PreloaderVidItem preloaderVidItem) {
        int i = DataLoaderHelper.LJJLIL;
        DataLoaderHelper dataLoaderHelper = C0IQ1.LIZ;
        dataLoaderHelper.getClass();
        if (dataLoaderHelper.LIZJ == 0) {
            if (preloaderVidItem == null || TextUtils.isEmpty(preloaderVidItem.mVideoId)) {
                TTVideoEngineLog.e("DataLoaderHelper", "videoId invalid.");
                return;
            }
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                TTVideoEngineLog.i("DataLoaderHelper", String.format("addTask key is %s; videoId = %s", str, preloaderVidItem.mVideoId));
            }
            dataLoaderHelper.LJJIFFI.LIZJ(1);
            try {
                dataLoaderHelper.LIZLLL(str, preloaderVidItem.mVideoId, preloaderVidItem.mPreloadSize, preloaderVidItem, null, null);
            } finally {
                dataLoaderHelper.LJJIFFI.LJFF(1);
            }
        }
    }

    public static void addTask(PreloaderVidItem preloaderVidItem) {
        int i = DataLoaderHelper.LJJLIL;
        DataLoaderHelper dataLoaderHelper = C0IQ1.LIZ;
        if (preloaderVidItem == null) {
            dataLoaderHelper.getClass();
            return;
        }
        if (dataLoaderHelper.LIZJ == 0) {
            if (TextUtils.isEmpty(preloaderVidItem.mVideoId)) {
                TTVideoEngineLog.e("DataLoaderHelper", "videoId invalid.");
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(preloaderVidItem.mVideoId);
            sb.append("_");
            sb.append(preloaderVidItem.mResolution.toString(0));
            sb.append(preloaderVidItem.mCodecType);
            sb.append(preloaderVidItem.mDashEnable);
            sb.append(preloaderVidItem.mHlsEnable);
            sb.append(preloaderVidItem.mEncryptEnable);
            String strRelease = StringBuilderCache.release(sb);
            dataLoaderHelper.LJJIFFI.LIZJ(1);
            try {
                dataLoaderHelper.LIZLLL(strRelease, preloaderVidItem.mVideoId, preloaderVidItem.mPreloadSize, preloaderVidItem, null, null);
            } finally {
                dataLoaderHelper.LJJIFFI.LJFF(1);
            }
        }
    }

    public static void addTask(String str, String str2, String str3, long j) {
        int i = DataLoaderHelper.LJJLIL;
        DataLoaderHelper dataLoaderHelper = C0IQ1.LIZ;
        dataLoaderHelper.getClass();
        if (TextUtils.isEmpty(str3)) {
            TTVideoEngineLog.e("DataLoaderHelper", "[preload] url invalid.");
        } else {
            dataLoaderHelper.LJJ(new PreloaderURLItem(str, str2, j, new String[]{str3}));
        }
    }

    public static void addTask(String str, String str2, long j, C0IOL c0iol) {
        int i = DataLoaderHelper.LJJLIL;
        DataLoaderHelper dataLoaderHelper = C0IQ1.LIZ;
        dataLoaderHelper.getClass();
        if (c0iol == null) {
            TTVideoEngineLog.e("DataLoaderHelper", "provider invalid.");
        } else {
            dataLoaderHelper.LJJ(new PreloaderURLItem(str, str2, j, c0iol, (String) null));
        }
    }

    public static void addTask(String str, String str2, long j, C0IOL c0iol, String str3) {
        int i = DataLoaderHelper.LJJLIL;
        DataLoaderHelper dataLoaderHelper = C0IQ1.LIZ;
        dataLoaderHelper.getClass();
        if (c0iol == null) {
            TTVideoEngineLog.e("DataLoaderHelper", "provider invalid.");
        } else {
            dataLoaderHelper.LJJ(new PreloaderURLItem(str, str2, j, c0iol, str3));
        }
    }

    public static void addTask(String str, String str2, String[] strArr, long j, String str3) {
        int i = DataLoaderHelper.LJJLIL;
        DataLoaderHelper dataLoaderHelper = C0IQ1.LIZ;
        dataLoaderHelper.getClass();
        if (strArr == null || strArr.length == 0) {
            TTVideoEngineLog.e("DataLoaderHelper", "urls invalid.");
        } else {
            dataLoaderHelper.LJJ(new PreloaderURLItem(str, str2, j, strArr, str3));
        }
    }

    public static void cancelAllWaitReqs() {
        int i = DataLoaderHelper.LJJLIL;
        C0IQ1.LIZ.LJJIIZ();
    }

    public static boolean isGlobalMute() {
        if (sGlobalMute == 1) {
            return true;
        }
        return false;
    }

    public static boolean isStrategyCenterRunning() {
        return C0IOV.LIZ.LJIILJJIL();
    }

    public static void onPause() {
        TTVideoEngineLog.d("TTVideoEngine", "onPause");
    }

    public static void onResume() {
        TTVideoEngineLog.d("TTVideoEngine", "onResume");
    }

    @Override // X.InterfaceC2178721A8l
    public void autoReleaseInternal() {
        this.mVideoEngine.autoReleaseInternal();
    }

    @Override // X.InterfaceC2178721A8l
    public void clearTextureRef() {
        this.mVideoEngine.clearTextureRef();
    }

    public void com_ss_ttvideoengine_TTVideoEngine__pause$___twin___() {
        this.mVideoEngine.pause();
    }

    public void com_ss_ttvideoengine_TTVideoEngine__play$___twin___() {
        this.mVideoEngine.play();
    }

    public void com_ss_ttvideoengine_TTVideoEngine__stop$___twin___() {
        this.mVideoEngine.stop();
    }

    @Override // X.InterfaceC2178721A8l
    public void createPlayerAsync() {
        this.mVideoEngine.createPlayerAsync();
    }

    @Override // X.InterfaceC2178721A8l
    public void forceDraw() {
        this.mVideoEngine.forceDraw();
    }

    @Override // X.InterfaceC2178721A8l
    public String getAPIString() {
        return this.mVideoEngine.getAPIString();
    }

    @Override // X.InterfaceC2178721A8l
    public int getAudioLatencyTime() {
        return this.mVideoEngine.getAudioLatencyTime();
    }

    public int getAudioLatencytime() {
        return this.mVideoEngine.getAudioLatencyTime();
    }

    @Override // X.InterfaceC2178721A8l
    public int getBufferingType() {
        return this.mVideoEngine.getBufferingType();
    }

    @Override // X.InterfaceC2178721A8l
    public boolean getCacheControlEnabled() {
        return this.mVideoEngine.getCacheControlEnabled();
    }

    @Override // X.InterfaceC2178721A8l
    public List<String> getCacheKeys() {
        return this.mVideoEngine.getCacheKeys();
    }

    @Override // X.InterfaceC2178721A8l
    public Context getContext() {
        return this.mVideoEngine.getContext();
    }

    @Override // X.InterfaceC2178721A8l
    public String getCurrentPlayPath() {
        return this.mVideoEngine.getCurrentPlayPath();
    }

    @Override // X.InterfaceC2178721A8l
    public int getCurrentPlaybackTime() {
        return this.mVideoEngine.getCurrentPlaybackTime();
    }

    @Override // X.InterfaceC2178721A8l
    public int getCurrentPlaybackTimeAsync() {
        return this.mVideoEngine.getCurrentPlaybackTimeAsync();
    }

    @Override // X.InterfaceC2178721A8l
    public String getCurrentQualityDesc() {
        return this.mVideoEngine.getCurrentQualityDesc();
    }

    @Override // X.InterfaceC2178721A8l
    public int getCurrentQualityType() {
        return this.mVideoEngine.getCurrentQualityType();
    }

    @Override // X.InterfaceC2178721A8l
    public Resolution getCurrentResolution() {
        return this.mVideoEngine.getCurrentResolution();
    }

    @Override // X.InterfaceC2178721A8l
    public String getCurrentResolutionCodecType() {
        return this.mVideoEngine.getCurrentResolutionCodecType();
    }

    @Override // X.InterfaceC2178721A8l
    public String getDirectUrl() {
        return this.mVideoEngine.getDirectUrl();
    }

    @Override // X.InterfaceC2178721A8l
    public int getDuration() {
        return this.mVideoEngine.getDuration();
    }

    @Override // X.InterfaceC2178721A8l
    public String getEnterFrom() {
        return this.mVideoEngine.getEnterFrom();
    }

    @Override // X.InterfaceC2178721A8l
    public C0IKX getGearStrategyEngineConfig() {
        return this.mVideoEngine.getGearStrategyEngineConfig();
    }

    @Override // X.InterfaceC2178721A8l
    public String getGroupID() {
        return this.mVideoEngine.getGroupID();
    }

    @Override // X.InterfaceC2178721A8l
    public String getHash() {
        return this.mVideoEngine.getHash();
    }

    @Override // X.InterfaceC2178721A8l
    public IVideoModel getIVideoModel() {
        return this.mVideoEngine.getIVideoModel();
    }

    @Override // X.InterfaceC2178721A8l
    public int getLoadState() {
        return this.mVideoEngine.getLoadState();
    }

    @Override // X.InterfaceC2178721A8l
    public int getLoadedProgress() {
        return this.mVideoEngine.getLoadedProgress();
    }

    @Override // X.InterfaceC2178721A8l
    public IVideoEventLogger getLogger() {
        return this.mVideoEngine.getLogger();
    }

    @Override // X.InterfaceC2178721A8l
    public float getMaxVolume() {
        return this.mVideoEngine.getMaxVolume();
    }

    @Override // X.InterfaceC2178721A8l
    public C0ILQ[] getMediaTrackInfos() {
        return this.mVideoEngine.getMediaTrackInfos();
    }

    @Override // X.InterfaceC2178721A8l
    public boolean getMirrorHorizontal() {
        return this.mVideoEngine.getMirrorHorizontal();
    }

    @Override // X.InterfaceC2178721A8l
    public boolean getMirrorVertical() {
        return this.mVideoEngine.getMirrorVertical();
    }

    @Override // X.InterfaceC2178721A8l
    public TTVNetClient getNetClientSetByUser() {
        return this.mVideoEngine.getNetClientSetByUser();
    }

    @Override // X.InterfaceC2178721A8l
    public int getPlayAPIVersion() {
        return this.mVideoEngine.getPlayAPIVersion();
    }

    @Override // X.InterfaceC2178721A8l
    public JSONObject getPlayErrorInfo() {
        return this.mVideoEngine.getPlayErrorInfo();
    }

    @Override // X.InterfaceC2178721A8l
    public PlaybackParams getPlaybackParams() {
        return this.mVideoEngine.getPlaybackParams();
    }

    @Override // X.InterfaceC2178721A8l
    public int getPlaybackState() {
        return this.mVideoEngine.getPlaybackState();
    }

    @Override // X.InterfaceC2178721A8l
    public String getPlayerSessionId() {
        return this.mVideoEngine.getPlayerSessionId();
    }

    @Override // X.InterfaceC2178721A8l
    public String getQualityDescBeforeDowngrade() {
        return this.mVideoEngine.getQualityDescBeforeDowngrade();
    }

    @Override // X.InterfaceC2178721A8l
    public Resolution getResolutionBeforeDowngrade() {
        return this.mVideoEngine.getResolutionBeforeDowngrade();
    }

    @Override // X.InterfaceC2178721A8l
    public int getRotation() {
        return this.mVideoEngine.getRotation();
    }

    @Override // X.InterfaceC2178721A8l
    public InterfaceC470380IPx getStrategySource() {
        return this.mVideoEngine.getStrategySource();
    }

    @Override // X.InterfaceC2178721A8l
    public String getSubTag() {
        return this.mVideoEngine.getSubTag();
    }

    @Override // X.InterfaceC2178721A8l
    public Surface getSurface() {
        return this.mVideoEngine.getSurface();
    }

    @Override // X.InterfaceC2178721A8l
    public SurfaceHolder getSurfaceHolder() {
        return this.mVideoEngine.getSurfaceHolder();
    }

    @Override // X.InterfaceC2178721A8l
    public String getTag() {
        return this.mVideoEngine.getTag();
    }

    @Override // X.InterfaceC2178721A8l
    public VideoSurface getTextureSurface() {
        return this.mVideoEngine.getTextureSurface();
    }

    @Override // X.InterfaceC2178721A8l
    public String getTraceId() {
        return this.mVideoEngine.getTraceId();
    }

    @Override // X.InterfaceC2178721A8l
    public MediaPlayer.TrackInfo[] getTrackInfo() {
        return this.mVideoEngine.getTrackInfo();
    }

    @Override // X.InterfaceC2178721A8l
    public InterfaceC2378251Hwa getVideoEngineDataSource() {
        return this.mVideoEngine.getVideoEngineDataSource();
    }

    @Override // X.InterfaceC2178721A8l
    public C469020IKr getVideoFormatInfo() {
        return this.mVideoEngine.getVideoFormatInfo();
    }

    @Override // X.InterfaceC2178721A8l
    public int getVideoHeight() {
        return this.mVideoEngine.getVideoHeight();
    }

    @Override // X.InterfaceC2178721A8l
    public String getVideoID() {
        return this.mVideoEngine.getVideoID();
    }

    @Override // X.InterfaceC2178721A8l
    public VideoModel getVideoModel() {
        return this.mVideoEngine.getVideoModel();
    }

    @Override // X.InterfaceC2178721A8l
    public int getVideoWidth() {
        return this.mVideoEngine.getVideoWidth();
    }

    @Override // X.InterfaceC2178721A8l
    public float getVolume() {
        return this.mVideoEngine.getVolume();
    }

    @Override // X.InterfaceC2178721A8l
    public int getWatchedDuration() {
        return this.mVideoEngine.getWatchedDuration();
    }

    @Override // X.InterfaceC2178721A8l
    public boolean isDashSource() {
        return this.mVideoEngine.isDashSource();
    }

    @Override // X.InterfaceC2178721A8l
    public boolean isInHousePlayer() {
        return this.mVideoEngine.isInHousePlayer();
    }

    @Override // X.InterfaceC2178721A8l
    public boolean isLooping() {
        return this.mVideoEngine.isLooping();
    }

    @Override // X.InterfaceC2178721A8l
    public boolean isMute() {
        return this.mVideoEngine.isMute();
    }

    @Override // X.InterfaceC2178721A8l
    public boolean isOSPlayer() {
        return this.mVideoEngine.isOSPlayer();
    }

    @Override // X.InterfaceC2178721A8l
    public boolean isPrepared() {
        return this.mVideoEngine.isPrepared();
    }

    @Override // X.InterfaceC2178721A8l
    public boolean isReleased() {
        return this.mVideoEngine.isReleased();
    }

    @Override // X.InterfaceC2178721A8l
    public boolean isReportLogEnable() {
        return this.mVideoEngine.isReportLogEnable();
    }

    @Override // X.InterfaceC2178721A8l
    public boolean isShouldPlay() {
        return this.mVideoEngine.isShouldPlay();
    }

    @Override // X.InterfaceC2178721A8l
    public boolean isStarted() {
        return this.mVideoEngine.isStarted();
    }

    @Override // X.InterfaceC2178721A8l
    public boolean isSupportHDR() {
        return this.mVideoEngine.isSupportHDR();
    }

    @Override // X.InterfaceC2178721A8l
    public boolean isSupportSR() {
        return this.mVideoEngine.isSupportSR();
    }

    @Override // X.InterfaceC2178721A8l
    public boolean isSystemPlayer() {
        return this.mVideoEngine.isSystemPlayer();
    }

    @Override // X.InterfaceC2178721A8l
    public boolean isplaybackUsedSR() {
        return this.mVideoEngine.isplaybackUsedSR();
    }

    @Override // X.InterfaceC2178721A8l
    public void notifyCacheEnd() {
        this.mVideoEngine.notifyCacheEnd();
    }

    @Override // X.InterfaceC2178721A8l
    public void pauseByInterruption() {
        this.mVideoEngine.pauseByInterruption();
    }

    @Override // X.InterfaceC2178721A8l
    public void preDemux() {
        this.mVideoEngine.preDemux();
    }

    @Override // X.InterfaceC2178721A8l
    public void prepare() {
        this.mVideoEngine.prepare();
    }

    @Override // X.InterfaceC2178721A8l
    public void saveEvent() {
        this.mVideoEngine.saveEvent();
    }

    @Override // X.InterfaceC2178721A8l
    public Bitmap saveFrame() {
        return this.mVideoEngine.saveFrame();
    }

    @Override // X.InterfaceC2178721A8l
    public void start() {
        this.mVideoEngine.start();
    }

    @Override // X.InterfaceC2178721A8l
    public boolean supportByteVC1Playback() {
        return this.mVideoEngine.supportByteVC1Playback();
    }

    @Override // X.InterfaceC2178721A8l
    public boolean supportByteVC2Playback() {
        return this.mVideoEngine.supportByteVC2Playback();
    }

    @Override // X.InterfaceC2178721A8l
    public String[] supportedQualityInfos() {
        return this.mVideoEngine.supportedQualityInfos();
    }

    @Override // X.InterfaceC2178721A8l
    public Resolution[] supportedResolutionTypes() {
        return this.mVideoEngine.supportedResolutionTypes();
    }

    @Override // X.InterfaceC2178721A8l
    public List<C469740INl> supportedSubInfoList() {
        return this.mVideoEngine.supportedSubInfoList();
    }

    @Override // X.InterfaceC2178721A8l
    public int[] supportedSubtitleLangs() {
        return this.mVideoEngine.supportedSubtitleLangs();
    }

    public static void cancelAllPreloadTasks() {
        TTVideoEngineLog.d("TTVideoEngine", "<preload> cancel all preload task outside");
        int i = DataLoaderHelper.LJJLIL;
        C0IQ1.LIZ.LJJIIJ();
    }

    public static void clearAllCaches() {
        int i = DataLoaderHelper.LJJLIL;
        C0IQ1.LIZ.LJJIJIL(false);
    }

    public static boolean dataLoaderIsRunning() {
        int i = DataLoaderHelper.LJJLIL;
        return C0IQ1.LIZ.LJJJJZ();
    }

    public static String getAppSessionID() {
        if (!TextUtils.isEmpty(C2378241HwZ.LJLILLLLZI)) {
            return C2378241HwZ.LJLILLLLZI;
        }
        return null;
    }

    public static int getProbeIntervalMS() {
        int i = DataLoaderHelper.LJJLIL;
        C0IQ1.LIZ.getClass();
        return -1;
    }

    public static int getProbeType() {
        int i = DataLoaderHelper.LJJLIL;
        C0IQ1.LIZ.getClass();
        return 0;
    }

    public static float playTaskProgress() {
        int i = DataLoaderHelper.LJJLIL;
        C0IQ1.LIZ.getClass();
        return -1.0f;
    }

    public static void removeAllPreloadMedia() {
        removeAllPreloadMedia(null, 1);
    }

    @Override // X.InterfaceC2178721A8l
    public synchronized void createPlayer() {
        this.mVideoEngine.createPlayer();
    }

    @Override // X.InterfaceC2178721A8l
    public MediaPlayer getMediaPlayer() {
        InterfaceC2178721A8l interfaceC2178721A8l = this.mVideoEngine;
        if (interfaceC2178721A8l != null) {
            return interfaceC2178721A8l.getMediaPlayer();
        }
        return null;
    }

    @Override // X.InterfaceC2178721A8l
    public synchronized void release() {
        this.mVideoEngine.release();
    }

    @Override // X.InterfaceC2178721A8l
    public synchronized void releaseAsync() {
        this.mVideoEngine.releaseAsync();
    }

    public static int getPreloadRunningTask() {
        C0IOS c0ios = C0IOV.LIZ;
        if (!c0ios.LJIILJJIL() || !c0ios.LJIIIZ().isLoadLibrarySucceed()) {
            return -1;
        }
        return c0ios.LJIIIZ().getIntValue(1206, 0);
    }

    public static String getSelectPortraitNeed() {
        int i = DataLoaderHelper.LJJLIL;
        C0IQ1.LIZ.getClass();
        return C0IOV.LIZ.LJIIIZ().getStringValue(59004, "");
    }

    public static void releaseStartAndSelectGearSpeedPredictor() {
        if (C0IOV.LIZ.LJIILL(803) != 0) {
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                TTVideoEngineLog.i("TTVideoEngine", "releaseStartAndSelectGearSpeedPredictor, vod strategy speed predictor");
                return;
            }
            return;
        }
        C2178741A8n.LIZLLL.release();
    }

    public static synchronized void releaseTextureRender() {
        try {
            TextureRenderManager.getManager().release();
        } catch (NullPointerException e) {
            CatcherTrace.reportThrowable(e, "c.s.tt.ttv4", "reltexren", "java/lang/NullPointerException", ProfileManager.VERSION);
        }
    }

    public static void setPredictorDataLoaderListener() {
        if (C0IOV.LIZ.LJIILL(803) != 0) {
            TTVideoEngineLog.i("TTVideoEngine", "setPredictorDataLoaderListener, vod strategy speed predictor");
            return;
        }
        int i = DataLoaderHelper.LJJLIL;
        DataLoaderHelper dataLoaderHelper = C0IQ1.LIZ;
        dataLoaderHelper.LIZ.LIZIZ.addIfAbsent(new C0IN5() { // from class: X.0IN4
            @Override // X.C0IN5
            public final void LIZ(int i2, long j, long j2) {
                ISpeedPredictor iSpeedPredictor = C2178741A8n.LIZLLL;
                if (i2 == 2 && iSpeedPredictor != null) {
                    iSpeedPredictor.update(j, j2, SystemClock.elapsedRealtime());
                    if (j2 != 0 && TTVideoEngineLog.disableStringBuilderOptimize()) {
                        TTVideoEngineLog.d("TTVideoEngine", String.format(Locale.US, "[IESSpeedPredictor]: speedRecord:%f", Double.valueOf(j / j2)));
                    }
                }
            }
        });
    }

    public static void switchToCellularNetwork() {
        int i = DataLoaderHelper.LJJLIL;
        C0IQ1.LIZ.getClass();
        TTVideoEngineLog.d("multinetwork", "start do switch to cellular");
        AVMDLMultiNetwork.switchToCellularNetwork();
        TTVideoEngineLog.d("multinetwork", "end do switch to cellular");
    }

    public static void switchToDefaultNetwork() {
        int i = DataLoaderHelper.LJJLIL;
        C0IQ1.LIZ.getClass();
        TTVideoEngineLog.d("multinetwork", "start do switch to default");
        AVMDLMultiNetwork.switchToDefaultNetwork();
        TTVideoEngineLog.d("multinetwork", "end do switch to default");
    }

    public String getPlaybackStateStr() {
        int playbackState = getPlaybackState();
        if (playbackState != 0) {
            if (playbackState != 1) {
                if (playbackState != 2) {
                    if (playbackState != 3) {
                        return "STATE_UNKNOWN";
                    }
                    return "STATE_ERROR";
                }
                return "STATE_PAUSED";
            }
            return "STATE_PLAYING";
        }
        return "STATE_STOPPED";
    }

    public static void startDataLoaderPcdn() throws Exception {
        try {
            int i = DataLoaderHelper.LJJLIL;
            C0IQ1.LIZ.LJJLL();
            TTVideoEngineLog.d("TTVideoEngine", "DataLoader delay Start Pcdn");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.tt.ttv4", "startDataLoaderPcdn", "java/lang/Exception", ProfileManager.VERSION);
            TTVideoEngineLog.d("TTVideoEngine", "DataLoader delay Start Pcdn Fail");
            throw e;
        }
    }

    public String getStateStr() {
        switch (getIntOption(57)) {
            case 1:
                return "FETCHING_INFO";
            case 2:
                return "PARSING_DNS";
            case 3:
                return "PLAYER_RUNNING";
            case 4:
                return "ERROR";
            case 5:
                return "RELEASE";
            case 6:
                return "PLAYER_PRE_DEMUX";
            default:
                return "UNKNOWN";
        }
    }

    public static void closeDataLoader() {
        int i = DataLoaderHelper.LJJLIL;
        DataLoaderHelper dataLoaderHelper = C0IQ1.LIZ;
        dataLoaderHelper.LJJIFFI.LIZJ(1);
        try {
            if (dataLoaderHelper.LIZJ == 1) {
                TTVideoEngineLog.e("DataLoaderHelper", "DataLoader not started, not need close");
            } else {
                C2378571Hx6 c2378571Hx6 = dataLoaderHelper.LIZ;
                c2378571Hx6.LIZ = null;
                c2378571Hx6.LIZIZ.clear();
                dataLoaderHelper.LJIIIZ.close();
                dataLoaderHelper.LJJIIJZLJL();
                dataLoaderHelper.LJJLI(null, 1);
                dataLoaderHelper.LIZJ = 1;
                C445690HSy c445690HSyLJFF = C445690HSy.LJFF();
                WeakReference<InterfaceC445700HSz> weakReference = dataLoaderHelper.LJJIIJZLJL;
                if (weakReference == null) {
                    c445690HSyLJFF.getClass();
                } else {
                    ((ReentrantLock) c445690HSyLJFF.LIZJ).lock();
                    c445690HSyLJFF.LIZLLL.remove(weakReference);
                    ((ReentrantLock) c445690HSyLJFF.LIZJ).unlock();
                }
                C445690HSy.LJFF().LJIIJJI(dataLoaderHelper.LJIIL);
            }
        } finally {
            dataLoaderHelper.LJJIFFI.LJFF(1);
        }
    }

    public static float getNetworkSpeedFromPredictor() {
        float floatValue;
        C0IOS c0ios = C0IOV.LIZ;
        if (c0ios.LJIILL(803) != 0) {
            if (c0ios.LJJI == 0) {
                floatValue = c0ios.LJIIIZ().getFloatValue(20401, -1.0f);
            } else {
                c0ios.LJJIII.lock();
                try {
                    if (!c0ios.LJJIFFI && c0ios.LJJII > 0.0f) {
                        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("speed doesnt need to be updated, update: ");
                            sb.append(c0ios.LJJIFFI);
                            sb.append(", last: ");
                            sb.append(c0ios.LJJII);
                            TTVideoEngineLog.d("VCStrategy", StringBuilderCache.release(sb));
                        }
                        floatValue = c0ios.LJJII;
                    } else {
                        float floatValue2 = c0ios.LJIIIZ().getFloatValue(20401, -1.0f);
                        if (floatValue2 > 0.0f) {
                            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("speed update success, result: ");
                                sb2.append(floatValue2);
                                TTVideoEngineLog.d("VCStrategy", StringBuilderCache.release(sb2));
                            }
                            c0ios.LJJII = floatValue2;
                            c0ios.LJJIFFI = false;
                        }
                        floatValue = c0ios.LJJII;
                    }
                } finally {
                    c0ios.LJJIII.unlock();
                }
            }
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(" get network speed from vod strategy. info = ");
                sb3.append(floatValue);
                TTVideoEngineLog.i("TTVideoEngine", StringBuilderCache.release(sb3));
            }
            return floatValue;
        }
        ISpeedPredictor iSpeedPredictor = C2178741A8n.LIZLLL;
        if (iSpeedPredictor == null) {
            return -1.0f;
        }
        float predictSpeed = iSpeedPredictor.getPredictSpeed();
        String str = new DecimalFormat("#.000000000").format(predictSpeed);
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("[IESSpeedPredictor] get network speed:");
            sb4.append(str);
            TTVideoEngineLog.d("TTVideoEngine", StringBuilderCache.release(sb4));
        }
        return predictSpeed;
    }

    public static void configBoeSuffix(String str) {
        TTHelper.LIZIZ = str;
    }

    public static void enableTLSv1_2(boolean z) {
        TTHTTPNetwork.enableTLSv1_2(z);
    }

    public static void setAllQualityInfos(String[] strArr) {
        mQualityInfos = strArr;
    }

    public static void setDefaultABRAlgorithm(int i) {
        sABRAlgorithmType = i;
    }

    public static void setFallbackUseExoPlayer(boolean z) {
        mFallbackUseExoPlayer = z;
    }

    public static void setForceUseLitePlayer(boolean z) {
        mForceUseLitePlayer = z;
    }

    public static void setForceUsePluginPlayer(boolean z) {
        mForceUsePluginPlayer = z;
    }

    public static void setFormatProvider(InterfaceC434500Gu5 interfaceC434500Gu5) {
        C434510Gu6.LIZ = interfaceC434500Gu5;
    }

    public static void setGlobalNetworkClient(TTVNetClient tTVNetClient) {
        C0ILX.LIZ = tTVNetClient;
    }

    public static void setHTTPDNSFirst(boolean z) {
        HTTP_DNS_FIRST = z;
    }

    public static void setNativeThreadInterface(InterfaceC1095060eUf interfaceC1095060eUf) {
        C1281720jLj.LJIIIIZZ = interfaceC1095060eUf;
    }

    public static void setOkhttpCliet(OkHttpClient okHttpClient) {
        AVMDLDataLoader.setOkhttpClient(okHttpClient);
    }

    public static void setSpeedPredictorListener(ISpeedPredictorListener iSpeedPredictorListener) {
        C2178741A8n.LIZ = iSpeedPredictorListener;
    }

    public static void setSpeedPredictorMlConfig(ISpeedPredictorMLConfig iSpeedPredictorMLConfig) {
        C2178741A8n.LIZIZ = iSpeedPredictorMLConfig;
    }

    public static void setupNewSpeedPredictorConfigInfo(Map map) {
        C2178741A8n.LIZJ = map;
    }

    public TTVideoEngine(Context context) {
        this(context, 0);
    }

    public static void addEngineStateListener(InterfaceC469220ILl interfaceC469220ILl) {
        if (interfaceC469220ILl != null) {
            sEngineStateListeners.add(interfaceC469220ILl);
        }
    }

    public static void addPreloadModelMedia(C20052813Rj c20052813Rj) {
        int i = DataLoaderHelper.LJJLIL;
        C0IQ1.LIZ.LJIL(c20052813Rj);
    }

    public static void addPreloadURLMedia(C13SM c13sm) {
        int i = DataLoaderHelper.LJJLIL;
        C0IQ1.LIZ.getClass();
    }

    public static void addTask(PreloaderURLItem preloaderURLItem) {
        int i = DataLoaderHelper.LJJLIL;
        C0IQ1.LIZ.LJJ(preloaderURLItem);
    }

    public static void cancelPreloadTask(String str) {
        int i = DataLoaderHelper.LJJLIL;
        C0IQ1.LIZ.LJJIIZI(str);
    }

    public static void cancelPreloadTaskByVideoId(String str) {
        int i = DataLoaderHelper.LJJLIL;
        C0IQ1.LIZ.LJJIJ(str);
    }

    public static void clearAllCaches(boolean z) {
        int i = DataLoaderHelper.LJJLIL;
        C0IQ1.LIZ.LJJIJIL(z);
    }

    public static void forceRemoveCacheFile(String str) {
        int i = DataLoaderHelper.LJJLIL;
        C0IQ1.LIZ.LJJIZ(str);
    }

    public static String getEngineUniqueId(Context context) {
        throw new UnsupportedOperationException("tob only");
    }

    public static JSONObject getVodPreloadLabel(String str) {
        return C0IN3.LIZ.LIZLLL(str);
    }

    public static void onlyUseMediaLoader(boolean z) {
        EngineGlobalConfig.getInstance().LIZ = z;
    }

    public static void removeEngineStateListener(InterfaceC469220ILl interfaceC469220ILl) {
        sEngineStateListeners.remove(interfaceC469220ILl);
    }

    public static void removePriorityPreloadTask(String str) {
        int i = DataLoaderHelper.LJJLIL;
        C0IQ1.LIZ.LJJLIIIJ(str);
    }

    public static void setApplicationContext(Context context) {
        int i = DataLoaderHelper.LJJLIL;
        C0IQ1.LIZ.LJJLIIIJJIZ(context);
    }

    public static void setDataLoaderNetworkClient(TTVNetClient tTVNetClient) {
        int i = DataLoaderHelper.LJJLIL;
        C0IQ1.LIZ.getClass();
    }

    public static void setKVStorageProvider(C0IOY c0ioy) {
        C0IOV.LIZ.LJJ = c0ioy;
    }

    public static void setPlayTaskProgress(float f) {
        int i = DataLoaderHelper.LJJLIL;
        C0IQ1.LIZ.getClass();
    }

    public static void setPreloadTaskConfigs(List<Object> list) {
        int i = DataLoaderHelper.LJJLIL;
        C0IQ1.LIZ.getClass();
    }

    public static void setProbeIntervalMS(int i) {
        int i2 = DataLoaderHelper.LJJLIL;
        C0IQ1.LIZ.getClass();
    }

    public static void setProbeType(int i) {
        int i2 = DataLoaderHelper.LJJLIL;
        C0IQ1.LIZ.getClass();
    }

    public static void setProtectCacheDirsAvoidClear(String[] strArr) {
        int i = DataLoaderHelper.LJJLIL;
        C0IQ1.LIZ.LJJLIL(strArr);
    }

    public static void setStrategyEventListener(InterfaceC469970IOi interfaceC469970IOi) {
        C0IOV.LIZ.LIZLLL = interfaceC469970IOi;
    }

    public static void setStrategyStateSupplier(C0IOM c0iom) {
        C0IOV.LIZ.LIZIZ = c0iom;
    }

    public static void setVideoEventUploader(InterfaceC2178821A8v interfaceC2178821A8v) {
        VideoEventManager.instance.setUploader(interfaceC2178821A8v);
    }

    @Override // X.InterfaceC2178721A8l
    public void addVideoEngineCallback(VideoEngineCallback videoEngineCallback) {
        this.mVideoEngine.addVideoEngineCallback(videoEngineCallback);
    }

    @Override // X.InterfaceC2178721A8l
    public void asyncInitSR(boolean z) {
        this.mVideoEngine.asyncInitSR(z);
    }

    @Override // X.InterfaceC2178721A8l
    public void configResolution(Resolution resolution) {
        this.mVideoEngine.configResolution(resolution);
    }

    @Override // X.InterfaceC2178721A8l
    public void dynamicControlSR(boolean z) {
        this.mVideoEngine.dynamicControlSR(z);
    }

    @Override // X.InterfaceC2178721A8l
    public String getDubbedMemUrl(List<C0INY> list) {
        return this.mVideoEngine.getDubbedMemUrl(list);
    }

    @Override // X.InterfaceC2178721A8l
    public float getFloatOption(int i) {
        return this.mVideoEngine.getFloatOption(i);
    }

    @Override // X.InterfaceC2178721A8l
    public int getIntOption(int i) {
        return this.mVideoEngine.getIntOption(i);
    }

    @Override // X.InterfaceC2178721A8l
    public long getLongOption(int i) {
        return this.mVideoEngine.getLongOption(i);
    }

    @Override // X.InterfaceC2178721A8l
    public boolean getLooping(boolean z) {
        return this.mVideoEngine.getLooping(z);
    }

    @Override // X.InterfaceC2178721A8l
    public C0IMS getMetrics(int i) {
        return this.mVideoEngine.getMetrics(i);
    }

    @Override // X.InterfaceC2178721A8l
    public Map<String, Object> getStrategyLogData(String str) {
        return this.mVideoEngine.getStrategyLogData(str);
    }

    @Override // X.InterfaceC2178721A8l
    public String getStringOption(int i) {
        return this.mVideoEngine.getStringOption(i);
    }

    @Override // X.InterfaceC2178721A8l
    public String getSubtitleContentInfo(int i) {
        return this.mVideoEngine.getSubtitleContentInfo(i);
    }

    @Override // X.InterfaceC2178721A8l
    public void ignoreSRResolutionLimit(boolean z) {
        this.mVideoEngine.ignoreSRResolutionLimit(z);
    }

    @Override // X.InterfaceC2178721A8l
    public void initSRStrategyConfig(C0IK5 c0ik5) {
        this.mVideoEngine.initSRStrategyConfig(c0ik5);
    }

    @Override // X.InterfaceC2178721A8l
    public boolean isPlayerType(int i) {
        return this.mVideoEngine.isPlayerType(i);
    }

    @Override // X.InterfaceC2178721A8l
    public void putMediaExtraInfo(JSONObject jSONObject) {
        this.mVideoEngine.putMediaExtraInfo(jSONObject);
    }

    @Override // X.InterfaceC2178721A8l
    public void removeVideoEngineCallback(VideoEngineCallback videoEngineCallback) {
        this.mVideoEngine.removeVideoEngineCallback(videoEngineCallback);
    }

    @Override // X.InterfaceC2178721A8l
    public void setABRListener(C0IMD c0imd) {
        this.mVideoEngine.setABRListener(c0imd);
    }

    @Override // X.InterfaceC2178721A8l
    public void setAIBarrageInfoListener(C0IME c0ime) {
        this.mVideoEngine.setAIBarrageInfoListener(c0ime);
    }

    @Override // X.InterfaceC2178721A8l
    public void setAIBarrageUrl(String str) {
        this.mVideoEngine.setAIBarrageUrl(str);
    }

    @Override // X.InterfaceC2178721A8l
    public void setAdditionSubModel(InterfaceC469210ILk interfaceC469210ILk) {
        this.mVideoEngine.setAdditionSubModel(interfaceC469210ILk);
    }

    @Override // X.InterfaceC2178721A8l
    public void setAudioProcessor(AudioProcessor audioProcessor) {
        this.mVideoEngine.setAudioProcessor(audioProcessor);
    }

    @Override // X.InterfaceC2178721A8l
    public void setBarrageMaskHeadLen(int i) {
        this.mVideoEngine.setBarrageMaskHeadLen(i);
    }

    @Override // X.InterfaceC2178721A8l
    public void setBarrageMaskUrl(String str) {
        this.mVideoEngine.setBarrageMaskUrl(str);
    }

    @Override // X.InterfaceC2178721A8l
    public void setCacheControlEnabled(boolean z) {
        this.mVideoEngine.setCacheControlEnabled(z);
    }

    @Override // X.InterfaceC2178721A8l
    public void setCacheFilePathListener(C0IMI c0imi) {
        this.mVideoEngine.setCacheFilePathListener(c0imi);
    }

    @Override // X.InterfaceC2178721A8l
    public void setCustomStr(String str) {
        this.mVideoEngine.setCustomStr(str);
    }

    @Override // X.InterfaceC2178721A8l
    public void setDataSource(DataSource dataSource) {
        this.mVideoEngine.setDataSource(dataSource);
    }

    @Override // X.InterfaceC2178721A8l
    public void setDecryptionKey(String str) {
        this.mVideoEngine.setDecryptionKey(str);
    }

    @Override // X.InterfaceC2178721A8l
    public void setDirectURL(String str) {
        this.mVideoEngine.setDirectURL(str);
    }

    @Override // X.InterfaceC2178721A8l
    public void setDirectUrlUseDataLoader(C0ILW c0ilw) {
        this.mVideoEngine.setDirectUrlUseDataLoader(c0ilw);
    }

    @Override // X.InterfaceC2178721A8l
    public void setEffect(Bundle bundle) {
        this.mVideoEngine.setEffect(bundle);
    }

    @Override // X.InterfaceC2178721A8l
    public void setEncodedKey(String str) {
        this.mVideoEngine.setEncodedKey(str);
    }

    @Override // X.InterfaceC2178721A8l
    public void setEnterFrom(String str) {
        this.mVideoEngine.setEnterFrom(str);
    }

    @Override // X.InterfaceC2178721A8l
    public void setFFmpegProtocolObject(C0IMM c0imm) {
        InterfaceC2178721A8l interfaceC2178721A8l = this.mVideoEngine;
        if (interfaceC2178721A8l != null) {
            interfaceC2178721A8l.setFFmpegProtocolObject(c0imm);
        }
    }

    @Override // X.InterfaceC2178721A8l
    public void setGearStrategyEngineConfig(C0IKX c0ikx) {
        this.mVideoEngine.setGearStrategyEngineConfig(c0ikx);
    }

    @Override // X.InterfaceC2178721A8l
    public void setGroupID(String str) {
        this.mVideoEngine.setGroupID(str);
    }

    @Override // X.InterfaceC2178721A8l
    public void setGroupIdUseDataLoader(String str) {
        this.mVideoEngine.setGroupIdUseDataLoader(str);
    }

    @Override // X.InterfaceC2178721A8l
    public void setIsMute(boolean z) {
        this.mVideoEngine.setIsMute(z);
    }

    @Override // X.InterfaceC2178721A8l
    public void setLensParams(Bundle bundle) {
        this.mVideoEngine.setLensParams(bundle);
    }

    @Override // X.InterfaceC2178721A8l
    public void setListener(VideoEngineListener videoEngineListener) {
        this.mVideoEngine.setListener(videoEngineListener);
    }

    public void setLiveID(String str) {
        this.mVideoEngine.setVideoID(str);
    }

    @Override // X.InterfaceC2178721A8l
    public void setLoadControl(LoadControl loadControl) {
        this.mVideoEngine.setLoadControl(loadControl);
    }

    @Override // X.InterfaceC2178721A8l
    public void setLocalURL(String str) {
        this.mVideoEngine.setLocalURL(str);
    }

    @Override // X.InterfaceC2178721A8l
    public void setLooping(boolean z) {
        this.mVideoEngine.setLooping(z);
    }

    @Override // X.InterfaceC2178721A8l
    public void setMaskInfoListener(C0IM8 c0im8) {
        this.mVideoEngine.setMaskInfoListener(c0im8);
    }

    @Override // X.InterfaceC2178721A8l
    public void setMirrorHorizontal(boolean z) {
        this.mVideoEngine.setMirrorHorizontal(z);
    }

    @Override // X.InterfaceC2178721A8l
    public void setMirrorVertical(boolean z) {
        this.mVideoEngine.setMirrorVertical(z);
    }

    @Override // X.InterfaceC2178721A8l
    public void setNetworkClient(TTVNetClient tTVNetClient) {
        this.mVideoEngine.setNetworkClient(tTVNetClient);
    }

    @Override // X.InterfaceC2178721A8l
    public void setPlayAuthToken(String str) {
        this.mVideoEngine.setPlayAuthToken(str);
    }

    @Override // X.InterfaceC2178721A8l
    public void setPlayItem(TTVideoEnginePlayItem tTVideoEnginePlayItem) {
        this.mVideoEngine.setPlayItem(tTVideoEnginePlayItem);
    }

    @Override // X.InterfaceC2178721A8l
    public void setPlaybackParams(PlaybackParams playbackParams) {
        this.mVideoEngine.setPlaybackParams(playbackParams);
    }

    @Override // X.InterfaceC2178721A8l
    public void setPlayerEventListener(C0IM6 c0im6) {
        this.mVideoEngine.setPlayerEventListener(c0im6);
    }

    @Override // X.InterfaceC2178721A8l
    public void setPreloaderItem(TTAVPreloaderItem tTAVPreloaderItem) {
        this.mVideoEngine.setPreloaderItem(tTAVPreloaderItem);
    }

    @Override // X.InterfaceC2178721A8l
    public void setRadioMode(boolean z) {
        this.mVideoEngine.setRadioMode(z);
    }

    @Override // X.InterfaceC2178721A8l
    public void setReportLogEnable(boolean z) {
        this.mVideoEngine.setReportLogEnable(z);
    }

    @Override // X.InterfaceC2178721A8l
    public void setResolutionMap(HashMap<String, Resolution> map) {
        this.mVideoEngine.setResolutionMap(map);
    }

    @Override // X.InterfaceC2178721A8l
    public void setRotation(int i) {
        this.mVideoEngine.setRotation(i);
    }

    @Override // X.InterfaceC2178721A8l
    public void setSARChangeListener(C0IMF c0imf) {
        this.mVideoEngine.setSARChangeListener(c0imf);
    }

    public void setSource(Source source) {
        this.mVideoEngine.setStrategySource((InterfaceC470380IPx) source);
    }

    @Override // X.InterfaceC2178721A8l
    public void setSpeedShiftConfig(C0IMB c0imb) {
        this.mVideoEngine.setSpeedShiftConfig(c0imb);
    }

    @Override // X.InterfaceC2178721A8l
    public void setStartTime(int i) {
        this.mVideoEngine.setStartTime(i);
    }

    @Override // X.InterfaceC2178721A8l
    public void setStrategySource(InterfaceC470380IPx interfaceC470380IPx) {
        this.mVideoEngine.setStrategySource(interfaceC470380IPx);
    }

    @Override // X.InterfaceC2178721A8l
    public void setStreamInfoListener(InterfaceC469440IMh interfaceC469440IMh) {
        this.mVideoEngine.setStreamInfoListener(interfaceC469440IMh);
    }

    @Override // X.InterfaceC2178721A8l
    public void setSubAuthToken(String str) {
        this.mVideoEngine.setSubAuthToken(str);
    }

    @Override // X.InterfaceC2178721A8l
    public void setSubDesInfoModel(InterfaceC469200ILj interfaceC469200ILj) {
        this.mVideoEngine.setSubDesInfoModel(interfaceC469200ILj);
    }

    @Override // X.InterfaceC2178721A8l
    public void setSubInfoCallBack(C469410IMe c469410IMe) {
        this.mVideoEngine.setSubInfoCallBack(c469410IMe);
    }

    @Override // X.InterfaceC2178721A8l
    public void setSubInfoListener(C0IMJ c0imj) {
        this.mVideoEngine.setSubInfoListener(c0imj);
    }

    @Override // X.InterfaceC2178721A8l
    public void setSubTag(String str) {
        this.mVideoEngine.setSubTag(str);
    }

    @Override // X.InterfaceC2178721A8l
    public void setSurface(Surface surface) {
        this.mVideoEngine.setSurface(surface);
    }

    @Override // X.InterfaceC2178721A8l
    public void setSurfaceHolder(SurfaceHolder surfaceHolder) {
        this.mVideoEngine.setSurfaceHolder(surfaceHolder);
    }

    @Override // X.InterfaceC2178721A8l
    public void setSurfaceHolderSync(SurfaceHolder surfaceHolder) {
        this.mVideoEngine.setSurfaceHolderSync(surfaceHolder);
    }

    @Override // X.InterfaceC2178721A8l
    public void setSurfaceSync(Surface surface) {
        this.mVideoEngine.setSurfaceSync(surface);
    }

    @Override // X.InterfaceC2178721A8l
    public void setTTHlsDrmToken(String str) {
        this.mVideoEngine.setTTHlsDrmToken(str);
    }

    @Override // X.InterfaceC2178721A8l
    public void setTag(String str) {
        this.mVideoEngine.setTag(str);
    }

    @Override // X.InterfaceC2178721A8l
    public void setTokenUrlTemplate(String str) {
        this.mVideoEngine.setTokenUrlTemplate(str);
    }

    @Override // X.InterfaceC2178721A8l
    public void setUnSupportSampleRates(int[] iArr) {
        this.mVideoEngine.setUnSupportSampleRates(iArr);
    }

    @Override // X.InterfaceC2178721A8l
    public void setVideoBufferDetailListener(C0IMK c0imk) {
        this.mVideoEngine.setVideoBufferDetailListener(c0imk);
    }

    @Override // X.InterfaceC2178721A8l
    public void setVideoBufferListener(C0IML c0iml) {
        this.mVideoEngine.setVideoBufferListener(c0iml);
    }

    @Override // X.InterfaceC2178721A8l
    public void setVideoEngineCallback(VideoEngineCallback videoEngineCallback) {
        this.mVideoEngine.setVideoEngineCallback(videoEngineCallback);
    }

    @Override // X.InterfaceC2178721A8l
    public void setVideoEngineGetInfoListener(C0IM4 c0im4) {
        this.mVideoEngine.setVideoEngineGetInfoListener(c0im4);
    }

    @Override // X.InterfaceC2178721A8l
    public void setVideoEngineInfoListener(VideoEngineInfoListener videoEngineInfoListener) {
        this.mVideoEngine.setVideoEngineInfoListener(videoEngineInfoListener);
    }

    @Override // X.InterfaceC2178721A8l
    public void setVideoEngineSimpleCallback(C2351041Gtn c2351041Gtn) {
        this.mVideoEngine.setVideoEngineSimpleCallback(c2351041Gtn);
    }

    @Override // X.InterfaceC2178721A8l
    public void setVideoID(String str) {
        this.mVideoEngine.setVideoID(str);
    }

    @Override // X.InterfaceC2178721A8l
    public void setVideoInfoListener(VideoInfoListener videoInfoListener) {
        this.mVideoEngine.setVideoInfoListener(videoInfoListener);
    }

    @Override // X.InterfaceC2178721A8l
    public void setVideoModel(IVideoModel iVideoModel) {
        this.mVideoEngine.setVideoModel(iVideoModel);
    }

    @Override // X.InterfaceC2178721A8l
    public void setVideoURLRouteListener(C0IMN c0imn) {
        this.mVideoEngine.setVideoURLRouteListener(c0imn);
    }

    @Override // X.InterfaceC2178721A8l
    public void snapshot(InterfaceC469190ILi interfaceC469190ILi) {
        this.mVideoEngine.snapshot(interfaceC469190ILi);
    }

    @Override // X.InterfaceC2178721A8l
    public void snapshot2(InterfaceC469190ILi interfaceC469190ILi) {
        this.mVideoEngine.snapshot2(interfaceC469190ILi);
    }

    @Override // X.InterfaceC2178721A8l
    public void updateDaspSignal(DaspSignal daspSignal) {
        this.mVideoEngine.updateDaspSignal(daspSignal);
    }

    @Override // X.InterfaceC2178721A8l
    public void updateSRStrategyConfig(C0IK5 c0ik5) {
        this.mVideoEngine.updateSRStrategyConfig(c0ik5);
    }

    public static void addPreloadMedias(List<C20052913Rk> list) {
        int i = DataLoaderHelper.LJJLIL;
        C0IQ1.LIZ.LJIJJLI(list, null);
    }

    public static void addTask(PreloaderVideoModelItem preloaderVideoModelItem) {
        int i = DataLoaderHelper.LJJLIL;
        C0IQ1.LIZ.LJJI(preloaderVideoModelItem);
    }

    public static void cancelPreloadTaskByFilePath(String str) {
        int i = DataLoaderHelper.LJJLIL;
        DataLoaderHelper dataLoaderHelper = C0IQ1.LIZ;
        dataLoaderHelper.LJJIIZI(TTHelper.LJIIZILJ(dataLoaderHelper.LJIIL, str));
    }

    public static VideoInfo findMaxCacheInfo(IVideoModel iVideoModel) {
        return C0INO.LIZIZ(iVideoModel, -1);
    }

    public static DataLoaderHelper.DataLoaderCacheInfo getCacheInfo(String str) {
        int i = DataLoaderHelper.LJJLIL;
        return C0IQ1.LIZ.LJJJ(str);
    }

    public static String getStringValue(int i) {
        int i2 = DataLoaderHelper.LJJLIL;
        return C0IQ1.LIZ.LJJJJL(i);
    }

    public static void openBytedanceHTTPDNS(InterfaceC2178801A8t interfaceC2178801A8t) {
        new AVMDLCustomHTTPDNSParser() { // from class: X.1A8m
            {
                if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("new parser ");
                    sb.append((Object) null);
                    TTVideoEngineLog.d("BytedanceHTTPDNSParser", StringBuilderCache.release(sb));
                }
            }

            @Override // com.ss.mediakit.net.AVMDLCustomHTTPDNSParser
            public final AVMDLCustomHTTPDNSParserResult parseHost(String str) {
                throw new UnsupportedOperationException("tob only");
            }
        };
        EngineGlobalConfig.getInstance();
        throw new UnsupportedOperationException("tob only");
    }

    public static void removeMedia(String str) {
        int i = DataLoaderHelper.LJJLIL;
        C0IQ1.LIZ.LJJLIIIIJ(str, "");
    }

    public static void setDataLoaderListener(DataLoaderListener dataLoaderListener) {
        int i = DataLoaderHelper.LJJLIL;
        C0IQ1.LIZ.LIZ.LIZ = dataLoaderListener;
    }

    public static void setNetworkRTTLevelListener(InterfaceC20052713Ri interfaceC20052713Ri) {
        C0IT3.LIZ().LIZ.LJ = interfaceC20052713Ri;
    }

    public static void setTTDNSServerHost(String str) {
        synchronized (C0H44.class) {
            if (!TextUtils.isEmpty(str)) {
                C0H49.LJI = str;
            }
        }
    }

    public static void setVodSettingsNetClient(TTVNetClient tTVNetClient) {
        C21717019sD c21717019sD = C0IN3.LIZ;
        synchronized (c21717019sD) {
            c21717019sD.LJI = tTVNetClient;
        }
    }

    public static void uploadSavedEvent(Context context) {
        C2185631AZa.LIZ(context).LIZIZ(true);
    }

    @Override // X.InterfaceC2178721A8l
    public void setVideoModel(VideoModel videoModel) {
        this.mVideoEngine.setVideoModel(videoModel);
    }

    public static long getCacheFileSize(String str) {
        int i = DataLoaderHelper.LJJLIL;
        return C0IQ1.LIZ.LJJJI(str);
    }

    public static int getIODemandLevel(int i) {
        C0IOS c0ios = C0IOV.LIZ;
        if (!c0ios.LJIILJJIL() || !c0ios.LJIIIZ().isLoadLibrarySucceed()) {
            return -1;
        }
        return c0ios.LJIIIZ().getIntValue(1208, i);
    }

    public static Map<String, String> getPlayerAbility(int i) {
        HashMap map = new HashMap();
        if (i == 5 || i == 2) {
            map.put("unsupport_bytevc2", "true");
            map.put("unsupport_dash", "true");
        }
        return map;
    }

    public static long quickGetCacheFileSize(String str) {
        int i = DataLoaderHelper.LJJLIL;
        DataLoaderHelper dataLoaderHelper = C0IQ1.LIZ;
        long jLJJZ = dataLoaderHelper.LJJZ(str);
        if (jLJJZ == 0) {
            return dataLoaderHelper.LJJJI(str);
        }
        return jLJJZ;
    }

    public static void setGearStrategyConfig(C0IKX c0ikx) {
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[GearStrategy]setGearStrategyConfig config=");
            sb.append(c0ikx);
            TTVideoEngineLog.i("TTVideoEngine", StringBuilderCache.release(sb));
        }
        C0IKW.LJIIJ(c0ikx);
    }

    public static void setLoaderEventListener(LoaderListener loaderListener) {
        int i = DataLoaderHelper.LJJLIL;
        DataLoaderHelper dataLoaderHelper = C0IQ1.LIZ;
        dataLoaderHelper.LJJIFFI.LIZJ(0);
        try {
            AVMDLDataLoader.getInstance().setEventListener(loaderListener);
        } finally {
            dataLoaderHelper.LJJIFFI.LJFF(0);
        }
    }

    public static void setPlayerThreadPoolExecutor(ExecutorService executorService) {
        TTVideoEngineLog.i("TTVideoEngine", "set player threadpool");
        synchronized (C1A16.class) {
            C1A16.LIZ = executorService;
        }
    }

    public static void setThreadPoolExecutor(ThreadPoolExecutor threadPoolExecutor) {
        TTVideoEngineLog.i("TTVideoEngine", "set threadpool");
        ThreadPoolExecutor threadPoolExecutor2 = C1C7B.LIZ;
        synchronized (C1C7B.class) {
            C1C7B.LIZ = threadPoolExecutor;
        }
    }

    public static void setupSpeedPredictorInputType(int i) {
        sABRSpeedPredictInputType = i;
        if (i == 2) {
            int i2 = DataLoaderHelper.LJJLIL;
            C0IQ1.LIZ.LJJLIIIJLJLI(112, LivePhotoEditExperiments.DEFAULT);
        } else {
            int i3 = DataLoaderHelper.LJJLIL;
            C0IQ1.LIZ.LJJLIIIJLJLI(112, 0);
        }
    }

    @Override // X.InterfaceC2178721A8l
    public void setDataSource(IMediaDataSource iMediaDataSource) {
        this.mVideoEngine.setDataSource(iMediaDataSource);
    }

    public static void addPriorityPreloadTask(C20052813Rj c20052813Rj) {
        int i = DataLoaderHelper.LJJLIL;
        DataLoaderHelper dataLoaderHelper = C0IQ1.LIZ;
        if (c20052813Rj != null) {
            if (dataLoaderHelper.LJJIL != null) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(dataLoaderHelper);
                arrayList.add(c20052813Rj);
                dataLoaderHelper.LJJIL.LIZ(115, arrayList);
                return;
            }
            dataLoaderHelper.LJI(c20052813Rj);
            return;
        }
        dataLoaderHelper.getClass();
    }

    public static void cleanCacheDir(long j) {
        int i = DataLoaderHelper.LJJLIL;
        DataLoaderHelper dataLoaderHelper = C0IQ1.LIZ;
        if (dataLoaderHelper.LIZJ == 0) {
            dataLoaderHelper.LJJIFFI.LIZJ(1);
            try {
                AVMDLDataLoader aVMDLDataLoader = dataLoaderHelper.LJIIIZ;
                if (aVMDLDataLoader != null) {
                    aVMDLDataLoader.cleanCacheDir(j);
                }
            } finally {
                try {
                } finally {
                }
            }
        }
    }

    public static void com_ss_ttvideoengine_TTVideoEngine_com_ss_android_ugc_aweme_simradar_lancet_TTVideoEngineLancet_pause(TTVideoEngine tTVideoEngine) {
        tTVideoEngine.com_ss_ttvideoengine_TTVideoEngine__pause$___twin___();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(tTVideoEngine.getClass().getSimpleName());
        sb.append('@');
        sb.append(Integer.toHexString(tTVideoEngine.hashCode()));
        SimRadar.keyScan("TTVideoEngine", "pause", StringBuilderCache.release(sb));
    }

    public static void com_ss_ttvideoengine_TTVideoEngine_com_ss_android_ugc_aweme_simradar_lancet_TTVideoEngineLancet_play(TTVideoEngine tTVideoEngine) {
        tTVideoEngine.com_ss_ttvideoengine_TTVideoEngine__play$___twin___();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(tTVideoEngine.getClass().getSimpleName());
        sb.append('@');
        sb.append(Integer.toHexString(tTVideoEngine.hashCode()));
        SimRadar.keyScan("TTVideoEngine", "play", StringBuilderCache.release(sb));
    }

    public static void com_ss_ttvideoengine_TTVideoEngine_com_ss_android_ugc_aweme_simradar_lancet_TTVideoEngineLancet_stop(TTVideoEngine tTVideoEngine) {
        tTVideoEngine.com_ss_ttvideoengine_TTVideoEngine__stop$___twin___();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(tTVideoEngine.getClass().getSimpleName());
        sb.append('@');
        sb.append(Integer.toHexString(tTVideoEngine.hashCode()));
        SimRadar.keyScan("TTVideoEngine", "stop", StringBuilderCache.release(sb));
    }

    public static String computeMD5(String str) throws NoSuchAlgorithmException {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            messageDigest.update(str.getBytes());
            return new BigInteger(1, messageDigest.digest()).toString(16);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.tt.ttv4", "com8md5", "java/lang/Exception", ProfileManager.VERSION);
            return str;
        }
    }

    public static void disableAutoTrim(String str) {
        int i = DataLoaderHelper.LJJLIL;
        DataLoaderHelper dataLoaderHelper = C0IQ1.LIZ;
        dataLoaderHelper.getClass();
        if (!TextUtils.isEmpty(str) && dataLoaderHelper.LJIIIZ != null) {
            dataLoaderHelper.LJJIFFI.LIZJ(1);
            try {
                dataLoaderHelper.LJIIIZ.makeFileAutoDeleteFlag(str, 1);
            } finally {
                dataLoaderHelper.LJJIFFI.LJFF(1);
            }
        }
    }

    public static void enableAutoTrim(String str) {
        int i = DataLoaderHelper.LJJLIL;
        DataLoaderHelper dataLoaderHelper = C0IQ1.LIZ;
        dataLoaderHelper.getClass();
        if (!TextUtils.isEmpty(str) && dataLoaderHelper.LJIIIZ != null) {
            dataLoaderHelper.LJJIFFI.LIZJ(1);
            try {
                dataLoaderHelper.LJIIIZ.makeFileAutoDeleteFlag(str, 0);
            } finally {
                dataLoaderHelper.LJJIFFI.LJFF(1);
            }
        }
    }

    public static void enableNewMDLFetcher(boolean z) {
        try {
            if (z) {
                AVMDLURLFetcherBridge.setNewFetcherMaker(C469470IMk.LIZ());
            } else {
                AVMDLURLFetcherBridge.setNewFetcherMaker(null);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.tt.ttv4", "enanemdlfet1", "java/lang/Throwable", ProfileManager.VERSION);
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                TTVideoEngineLog.i("TTVideoEngine", "setFetcherMakerNew exception " + th);
            }
        }
    }

    public static void focusEngine(TTVideoEngine tTVideoEngine) {
        if (tTVideoEngine == null) {
            return;
        }
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[strategy] focus engine");
            sb.append(tTVideoEngine.getVideoID());
            TTVideoEngineLog.i("TTVideoEngine", StringBuilderCache.release(sb));
        }
        focusMedia(tTVideoEngine.getVideoID(), 1);
    }

    public static long getCacheFileSizeByFilePath(String str) {
        int i = DataLoaderHelper.LJJLIL;
        DataLoaderHelper dataLoaderHelper = C0IQ1.LIZ;
        dataLoaderHelper.LJJIFFI.LIZJ(1);
        long j = 0;
        try {
            if (dataLoaderHelper.LJIIIZ != null) {
                long cacheSize = dataLoaderHelper.LJIIIZ.getCacheSize(TTHelper.LJIIZILJ(dataLoaderHelper.LJIIL, str), str);
                if (cacheSize > 0) {
                    j = cacheSize;
                }
            }
        } finally {
            try {
                return j;
            } finally {
            }
        }
        return j;
    }

    public static void removeCacheFile(IVideoModel iVideoModel) {
        List<VideoInfo> videoInfoList;
        if (iVideoModel != null && iVideoModel.hasData() && (videoInfoList = iVideoModel.getVideoInfoList()) != null && videoInfoList.size() > 0) {
            for (VideoInfo videoInfo : videoInfoList) {
                int i = DataLoaderHelper.LJJLIL;
                C0IQ1.LIZ.LJJIZ(videoInfo.getValueStr(15));
            }
        }
    }

    public static void saveAllPlayEvent(Context context) {
        if (context == null) {
            return;
        }
        C2185631AZa.LIZ(context).getClass();
        Iterator it = ((ConcurrentHashMap) C468940IKj.LIZIZ().LIZ).entrySet().iterator();
        while (it.hasNext()) {
            TTVideoEngine tTVideoEngine = (TTVideoEngine) ((Reference) ((Map.Entry) it.next()).getValue()).get();
            if (tTVideoEngine != null) {
                tTVideoEngine.saveEvent();
            }
        }
    }

    public static void setHARInfo(InterfaceC2178781A8r interfaceC2178781A8r) {
        if (interfaceC2178781A8r == null) {
            TTVideoEngineLog.i("TTVideoEngine", "setHARInfo harInfo is null");
        } else if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            TTVideoEngineLog.i("TTVideoEngine", String.format("setHARInfo status=%d score=%d", Integer.valueOf(interfaceC2178781A8r.LIZ()), Integer.valueOf(interfaceC2178781A8r.LIZIZ())));
        }
    }

    public static void setPortraitService(C0IOX c0iox) {
        C0IOS c0ios = C0IOV.LIZ;
        c0ios.LJIILJJIL.lock();
        try {
            if (c0ios.LIZJ == null && c0iox != null) {
                c0ios.LJIIIZ().setAppServer(new C469920IOd(c0ios));
            }
            c0ios.LIZJ = c0iox;
        } finally {
            c0ios.LJIILJJIL.unlock();
        }
    }

    public static void startDataLoader(Context context) throws Exception {
        int i = DataLoaderHelper.LJJLIL;
        DataLoaderHelper dataLoaderHelper = C0IQ1.LIZ;
        dataLoaderHelper.LJJLIIIJJIZ(context);
        try {
            dataLoaderHelper.LJJLJ();
            TTVideoEngineLog.d("TTVideoEngine", "DataLoader Start");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.tt.ttv4", "stdloa1", "java/lang/Exception", ProfileManager.VERSION);
            TTVideoEngineLog.d("TTVideoEngine", "DataLoader Start Fail");
            throw e;
        }
    }

    public static long tryQuickQueryCacheFileSize(String str) {
        int i = DataLoaderHelper.LJJLIL;
        DataLoaderHelper dataLoaderHelper = C0IQ1.LIZ;
        long j = 0;
        if (dataLoaderHelper.LIZJ != 0) {
            return 0L;
        }
        dataLoaderHelper.LJJIFFI.LIZJ(1);
        try {
            AVMDLDataLoader aVMDLDataLoader = dataLoaderHelper.LJIIIZ;
            if (aVMDLDataLoader != null) {
                long jQuickQueryCacheSize = aVMDLDataLoader.quickQueryCacheSize(str);
                if (jQuickQueryCacheSize > 0) {
                    j = jQuickQueryCacheSize;
                }
            }
        } finally {
            try {
                return j;
            } finally {
            }
        }
        return j;
    }

    public static void copyDataLoaderCache(final C13T7 c13t7) {
        int i = DataLoaderHelper.LJJLIL;
        final DataLoaderHelper dataLoaderHelper = C0IQ1.LIZ;
        dataLoaderHelper.getClass();
        if (c13t7 != null) {
            AVMDLCopyOperation aVMDLCopyOperation = new AVMDLCopyOperation(c13t7.LIZ, c13t7.LIZIZ, c13t7.LIZLLL, c13t7.LIZJ, new AVMDLCopyOperationListener(dataLoaderHelper, c13t7) { // from class: X.14LG
                public final /* synthetic */ C13T7 LIZ;

                @Override // com.ss.mediakit.medialoader.AVMDLCopyOperationListener
                public final void onFileInfo(AVMDLFileInfo aVMDLFileInfo) {
                    C14LH c14lh = this.LIZ.LJ;
                    if (c14lh != null) {
                        DataLoaderHelper.DataLoaderCacheInfo dataLoaderCacheInfo = new DataLoaderHelper.DataLoaderCacheInfo();
                        dataLoaderCacheInfo.mMediaSize = aVMDLFileInfo.mContentLenght;
                        dataLoaderCacheInfo.mCacheSizeFromZero = aVMDLFileInfo.mCacheSize;
                        c14lh.LIZ(dataLoaderCacheInfo);
                    }
                }

                {
                    this.LIZ = c13t7;
                }

                @Override // com.ss.mediakit.medialoader.AVMDLCopyOperationListener
                public final void onCopyComplete(boolean z, int i2, String str) {
                    C14LH c14lh = this.LIZ.LJ;
                    if (c14lh != null) {
                        c14lh.onCopyComplete(z, i2, str);
                    }
                }
            });
            aVMDLCopyOperation.mCustomDir = null;
            if (dataLoaderHelper.LIZJ == 0) {
                dataLoaderHelper.LJJIFFI.LIZJ(1);
                try {
                    AVMDLDataLoader aVMDLDataLoader = dataLoaderHelper.LJIIIZ;
                    if (aVMDLDataLoader != null) {
                        aVMDLDataLoader.asyncCopyOperation(aVMDLCopyOperation);
                    }
                } finally {
                    try {
                    } finally {
                    }
                }
            }
        }
    }

    public static DataLoaderHelper.DataLoaderCacheInfo getCacheInfoByFilePath(String str) {
        int i = DataLoaderHelper.LJJLIL;
        DataLoaderHelper dataLoaderHelper = C0IQ1.LIZ;
        dataLoaderHelper.LJJIFFI.LIZJ(1);
        try {
            if (dataLoaderHelper.LJIIIZ != null) {
                return DataLoaderHelper.LJIILIIL(dataLoaderHelper.LJIIIZ.getStringCacheInfo(TTHelper.LJIIZILJ(dataLoaderHelper.LJIIL, str), str));
            }
        } finally {
            try {
                dataLoaderHelper.LJJIFFI.LJFF(1);
                return null;
            } finally {
            }
        }
        dataLoaderHelper.LJJIFFI.LJFF(1);
        return null;
    }

    public static long getIoWriteError(String str) {
        int i = DataLoaderHelper.LJJLIL;
        DataLoaderHelper dataLoaderHelper = C0IQ1.LIZ;
        dataLoaderHelper.getClass();
        if (TextUtils.isEmpty(str) || dataLoaderHelper.LIZJ != 0) {
            return -1L;
        }
        dataLoaderHelper.LJJIFFI.LIZJ(0);
        try {
            AVMDLDataLoader aVMDLDataLoader = dataLoaderHelper.LJIIIZ;
            if (aVMDLDataLoader != null) {
                long longValueByStr = aVMDLDataLoader.getLongValueByStr(str, 1013);
                if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                    TTVideoEngineLog.d("DataLoaderHelper", "get io write error code = " + longValueByStr);
                }
                return longValueByStr;
            }
        } finally {
            try {
                return -1L;
            } finally {
            }
        }
        return -1L;
    }

    public static void preConnect(String str) {
        int i = DataLoaderHelper.LJJLIL;
        DataLoaderHelper dataLoaderHelper = C0IQ1.LIZ;
        if (dataLoaderHelper.LIZJ == 0 && !TextUtils.isEmpty(str)) {
            dataLoaderHelper.LJJIFFI.LIZJ(1);
            try {
                Uri uri = Uri.parse(str);
                int port = uri.getPort();
                if (port == -1) {
                    if (str.startsWith("https")) {
                        port = 443;
                    } else {
                        port = 80;
                    }
                }
                AVMDLDataLoader aVMDLDataLoader = dataLoaderHelper.LJIIIZ;
                if (aVMDLDataLoader != null) {
                    aVMDLDataLoader.preConnectByHost(uri.getHost(), port);
                }
            } finally {
                dataLoaderHelper.LJJIFFI.LJFF(1);
            }
        }
    }

    public static void removeCacheFile(String str) {
        C2371481Hlf c2371481Hlf;
        PlaylistLoaderManager playlistLoaderManager;
        int i = DataLoaderHelper.LJJLIL;
        DataLoaderHelper dataLoaderHelper = C0IQ1.LIZ;
        if (!TextUtils.isEmpty(str)) {
            dataLoaderHelper.LJJIFFI.LIZJ(1);
            try {
                if (dataLoaderHelper.LJJJJZ == 1 && (playlistLoaderManager = (c2371481Hlf = dataLoaderHelper.LJIIJJI).LIZ) != null && playlistLoaderManager.isCacheKey(str)) {
                    c2371481Hlf.LIZ.removeFileCache(str);
                } else if (dataLoaderHelper.LJIIIZ == null) {
                    TTVideoEngineLog.e("DataLoaderHelper", "mInnerDataLoader == null");
                } else {
                    if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                        TTVideoEngineLog.i("DataLoaderHelper", O.C("remove mdl file. key ", str));
                    }
                    dataLoaderHelper.LJIIIZ.removeFileCache(str);
                }
            } finally {
                try {
                } finally {
                }
            }
        }
    }

    public static void setClassLoader(ClassLoader classLoader) {
        int i = DataLoaderHelper.LJJLIL;
        DataLoaderHelper dataLoaderHelper = C0IQ1.LIZ;
        if (classLoader == null) {
            dataLoaderHelper.getClass();
            TTVideoEngineLog.d("DataLoaderHelper", "class loader null");
            return;
        }
        dataLoaderHelper.LJJIFFI.LIZJ(2);
        try {
            if (dataLoaderHelper.LJIILIIL == null) {
                dataLoaderHelper.LJIILIIL = classLoader;
            }
            dataLoaderHelper.LJJIFFI.LJFF(2);
            if (!TTVideoEngineLog.disableStringBuilderOptimize()) {
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("set class loader end");
            sb.append(classLoader);
            TTVideoEngineLog.d("DataLoaderHelper", StringBuilderCache.release(sb));
        } catch (Throwable th) {
            dataLoaderHelper.LJJIFFI.LJFF(2);
            throw th;
        }
    }

    public static synchronized void setPlayerLibraryLoader(InterfaceC1774120w9v interfaceC1774120w9v) {
        try {
            Class<?> clsLJIIJ = TTHelper.LJIIJ(CameraPositionSearchWaitTime.DEFAULT, "com.ss.ttm.player.TTPlayerLibLoader");
            Method declaredMethod = clsLJIIJ.getDeclaredMethod("setLibraryLoader", InterfaceC1774120w9v.class);
            declaredMethod.setAccessible(true);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, clsLJIIJ, new Object[]{interfaceC1774120w9v});
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.tt.ttv4", "seplalibloa1", "java/lang/Throwable", ProfileManager.VERSION);
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("setPlayerLibraryLoader failed = ");
                sb.append(th);
                TTVideoEngineLog.e("TTVideoEngine", StringBuilderCache.release(sb));
            }
        }
    }

    public static void startIESSpeedPredictor(int i) {
        if (C0IOV.LIZ.LJIILL(803) != 0) {
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                TTVideoEngineLog.i("TTVideoEngine", "startIESSpeedPredictor, vod strategy speed predictor");
                return;
            }
            return;
        }
        if (C2178741A8n.LIZLLL != null) {
            return;
        }
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            TTVideoEngineLog.d("TTVideoEngine", String.format(Locale.US, "[IESSpeedPredictor] start speed predictor, type:%d", Integer.valueOf(i)));
        }
        if (i != 1 && i != 0 && i != 2 && i != 3) {
            try {
                AwemeSpeedPredictor awemeSpeedPredictor = new AwemeSpeedPredictor(C2178741A8n.LIZ);
                C2178741A8n.LIZLLL = awemeSpeedPredictor;
                awemeSpeedPredictor.setupAlgorithmTypeAndConfig(i, C2178741A8n.LIZIZ);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.tt.str1.str59", "cspe1pre20", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        } else {
            C2178741A8n.LIZLLL = new DefaultSpeedPredictor(i);
        }
        setPredictorDataLoaderListener();
    }

    public static void startStartAndSelectGearSpeedPredictor(int i) {
        if (C0IOV.LIZ.LJIILL(803) != 0) {
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                TTVideoEngineLog.i("TTVideoEngine", "startStartAndSelectGearSpeedPredictor ,vod strategy speed predictor");
            }
        } else {
            if (C2178741A8n.LIZLLL != null) {
                return;
            }
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                TTVideoEngineLog.d("TTVideoEngine", String.format(Locale.US, "[IESSpeedPredictor] start new speed predictor, type:%d", Integer.valueOf(i)));
            }
            DefaultSpeedPredictor defaultSpeedPredictor = new DefaultSpeedPredictor(i);
            C2178741A8n.LIZLLL = defaultSpeedPredictor;
            defaultSpeedPredictor.setConfigInfo(C2178741A8n.LIZJ);
            setPredictorDataLoaderListener();
        }
    }

    public static void addPreloadMedias(List<C20052913Rk> list, String str) {
        int i = DataLoaderHelper.LJJLIL;
        C0IQ1.LIZ.LJIJJLI(list, str);
    }

    public static void businessEvent(int i, String str) {
        C0IOV.LIZ.LJI(i, str);
    }

    public static void cleanSpecifiedCacheDir(String str, int i) {
        int i2 = DataLoaderHelper.LJJLIL;
        C0IQ1.LIZ.LJJIJIIJIL(str, i);
    }

    public static Resolution findDefaultResolution(VideoModel videoModel, Resolution resolution) {
        return C0INO.LIZ(videoModel, resolution);
    }

    public static VideoInfo findMaxCacheInfo(IVideoModel iVideoModel, int i) {
        return C0INO.LIZIZ(iVideoModel, i);
    }

    public static Resolution findMaxCacheResolution(VideoModel videoModel, Resolution resolution) {
        return C0INO.LIZJ(videoModel, resolution);
    }

    public static Resolution findMaxQualityResolution(VideoModel videoModel, Resolution resolution) {
        return C0INO.LIZLLL(videoModel, resolution);
    }

    public static void removeAllPreloadMedia(String str, int i) {
        int i2 = DataLoaderHelper.LJJLIL;
        C0IQ1.LIZ.LJJLI(str, i);
    }

    public static void removeMedia(String str, String str2) {
        int i = DataLoaderHelper.LJJLIL;
        C0IQ1.LIZ.LJJLIIIIJ(str, str2);
    }

    public static void removePreloadMedia(C20052913Rk c20052913Rk, String str) {
        int i = DataLoaderHelper.LJJLIL;
        C0IQ1.LIZ.getClass();
    }

    public static void startSpeedPredictor(int i, int i2) {
        startSpeedPredictor(i, i2, 0, 0);
    }

    @Override // X.InterfaceC2178721A8l
    public boolean clearSurface(Surface surface, boolean z) {
        return this.mVideoEngine.clearSurface(surface, z);
    }

    @Override // X.InterfaceC2178721A8l
    public void configFloatOptionToStrategy(int i, float f) {
        this.mVideoEngine.configFloatOptionToStrategy(i, f);
    }

    @Override // X.InterfaceC2178721A8l
    public void configIntOptionToStrategy(int i, int i2) {
        this.mVideoEngine.configIntOptionToStrategy(i, i2);
    }

    @Override // X.InterfaceC2178721A8l
    public void configJsonOptionToStrategy(int i, JSONObject jSONObject) {
        this.mVideoEngine.configJsonOptionToStrategy(i, jSONObject);
    }

    @Override // X.InterfaceC2178721A8l
    public void configParams(Resolution resolution, Map<Integer, String> map) {
        this.mVideoEngine.configParams(resolution, map);
    }

    @Override // X.InterfaceC2178721A8l
    public void configStringOptionToStrategy(int i, String str) {
        this.mVideoEngine.configStringOptionToStrategy(i, str);
    }

    @Override // X.InterfaceC2178721A8l
    public ArrayList<HashMap<String, Object>> crosstalkHappen(ArrayList<TTVideoEngine> arrayList, SparseArray<C0IPE> sparseArray) {
        return this.mVideoEngine.crosstalkHappen(arrayList, sparseArray);
    }

    @Override // X.InterfaceC2178721A8l
    public void openTextureSR(boolean z, boolean z2) {
        this.mVideoEngine.openTextureSR(z, z2);
    }

    @Override // X.InterfaceC2178721A8l
    public void seekTo(int i, SeekCompletionListener seekCompletionListener) {
        this.mVideoEngine.seekTo(i, seekCompletionListener);
    }

    @Override // X.InterfaceC2178721A8l
    public void setAsyncInit(boolean z, int i) {
        this.mVideoEngine.setAsyncInit(z, i);
    }

    @Override // X.InterfaceC2178721A8l
    public void setAutoRangeRead(int i, int i2) {
        this.mVideoEngine.setAutoRangeRead(i, i2);
    }

    @Override // X.InterfaceC2178721A8l
    public void setBarrageMaskUrlUseDataLoader(String str, String str2) {
        this.mVideoEngine.setBarrageMaskUrlUseDataLoader(str, str2);
    }

    @Override // X.InterfaceC2178721A8l
    public void setBufferThresholdControl(int i, int i2) {
        this.mVideoEngine.setBufferThresholdControl(i, i2);
    }

    @Override // X.InterfaceC2178721A8l
    public void setCacheInfoLists(String[] strArr, long[] jArr) {
        this.mVideoEngine.setCacheInfoLists(strArr, jArr);
    }

    @Override // X.InterfaceC2178721A8l
    public void setCustomHeader(String str, String str2) {
        this.mVideoEngine.setCustomHeader(str, str2);
    }

    @Override // X.InterfaceC2178721A8l
    public void setCustomHeaderSync(String str, String str2) {
        this.mVideoEngine.setCustomHeaderSync(str, str2);
    }

    @Override // X.InterfaceC2178721A8l
    public void setCustomInfo(IVideoEventLogger.VideoEventCustomInfo videoEventCustomInfo, Object obj) {
        this.mVideoEngine.setCustomInfo(videoEventCustomInfo, obj);
    }

    @Override // X.InterfaceC2178721A8l
    public void setDisplayMode(View view, int i) {
        this.mVideoEngine.setDisplayMode(view, i);
    }

    @Override // X.InterfaceC2178721A8l
    public void setExpectedParams(Resolution resolution, Map<Integer, String> map) {
        this.mVideoEngine.setExpectedParams(resolution, map);
    }

    @Override // X.InterfaceC2178721A8l
    public void setExternLogListener(C0IMR c0imr, String str) {
        this.mVideoEngine.setExternLogListener(c0imr, str);
    }

    @Override // X.InterfaceC2178721A8l
    public void setExtraSurface(Surface surface, int i) {
        this.mVideoEngine.setExtraSurface(surface, i);
    }

    @Override // X.InterfaceC2178721A8l
    public void setFloatOption(int i, float f) {
        this.mVideoEngine.setFloatOption(i, f);
    }

    @Override // X.InterfaceC2178721A8l
    public void setIntOption(int i, int i2) {
        this.mVideoEngine.setIntOption(i, i2);
    }

    @Override // X.InterfaceC2178721A8l
    public void setLoggerIntOption(int i, int i2) {
        this.mVideoEngine.setLoggerIntOption(i, i2);
    }

    @Override // X.InterfaceC2178721A8l
    public void setLoggerLongOption(int i, long j) {
        this.mVideoEngine.setLoggerLongOption(i, j);
    }

    @Override // X.InterfaceC2178721A8l
    public void setLongOption(int i, long j) {
        this.mVideoEngine.setLongOption(i, j);
    }

    @Override // X.InterfaceC2178721A8l
    public void setObjectOption(int i, Object obj) {
        this.mVideoEngine.setObjectOption(i, obj);
    }

    @Override // X.InterfaceC2178721A8l
    public void setPlayAPIVersion(int i, String str) {
        this.mVideoEngine.setPlayAPIVersion(i, str);
    }

    @Override // X.InterfaceC2178721A8l
    public void setPlayDoubleConfig(int i, double d) {
        this.mVideoEngine.setPlayDoubleConfig(i, d);
    }

    @Override // X.InterfaceC2178721A8l
    public void setPlayIntConfig(int i, int i2) {
        this.mVideoEngine.setPlayIntConfig(i, i2);
    }

    @Override // X.InterfaceC2178721A8l
    public void setQcomVpp(boolean z, int i) {
        this.mVideoEngine.setQcomVpp(z, i);
    }

    @Override // X.InterfaceC2178721A8l
    public void setSrMaxTextureSize(int i, int i2) {
        this.mVideoEngine.setSrMaxTextureSize(i, i2);
    }

    public void setSrMaxTexureSize(int i, int i2) {
        this.mVideoEngine.setSrMaxTextureSize(i, i2);
    }

    @Override // X.InterfaceC2178721A8l
    public void setStringOption(int i, String str) {
        this.mVideoEngine.setStringOption(i, str);
    }

    @Override // X.InterfaceC2178721A8l
    public void setTestSpeedEnable(int i, C0IMG c0img) {
        this.mVideoEngine.setTestSpeedEnable(i, c0img);
    }

    @Override // X.InterfaceC2178721A8l
    public void setTraitObject(int i, TraitObject traitObject) {
        this.mVideoEngine.setTraitObject(i, traitObject);
    }

    @Override // X.InterfaceC2178721A8l
    public void setVolume(float f, float f2) {
        this.mVideoEngine.setVolume(f, f2);
    }

    public TTVideoEngine(Context context, int i) {
        this(context, i, null);
    }

    public static void addPreloadModelMedia(C20052813Rj c20052813Rj, String str) {
        c20052813Rj.LIZLLL = str;
        int i = DataLoaderHelper.LJJLIL;
        C0IQ1.LIZ.LJIL(c20052813Rj);
    }

    public static Resolution findBestResolution(VideoModel videoModel, int i) {
        return findBestResolution(videoModel, Resolution.Standard, i, null);
    }

    public static long getCacheFileSize(VideoModel videoModel, Resolution resolution) {
        return getCacheFileSize((IVideoModel) videoModel, resolution);
    }

    @Override // X.InterfaceC2178721A8l
    public void setDirectURL(String str, String str2) {
        this.mVideoEngine.setDirectURL(str, str2);
    }

    @Override // X.InterfaceC2178721A8l
    public void setDirectUrlUseDataLoaderByFilePath(String str, String str2) {
        this.mVideoEngine.setDirectUrlUseDataLoaderByFilePath(str, str2);
    }

    public void setGearStrategyListener(IGearStrategyListener iGearStrategyListener, Object obj) {
        C0IKX gearStrategyEngineConfig = this.mVideoEngine.getGearStrategyEngineConfig();
        gearStrategyEngineConfig.LIZ = iGearStrategyListener;
        gearStrategyEngineConfig.LIZIZ = obj;
    }

    @Override // X.InterfaceC2178721A8l
    public void setPlayAuthToken(String str, int i) {
        this.mVideoEngine.setPlayAuthToken(str, i);
    }

    @Override // X.InterfaceC2178721A8l
    public void setSurfaceHolder(SurfaceHolder surfaceHolder, boolean z) {
        this.mVideoEngine.setSurfaceHolder(surfaceHolder, z);
    }

    @Override // X.InterfaceC2178721A8l
    public void setDirectUrlUseDataLoaderByFilePath(String[] strArr, String str) {
        this.mVideoEngine.setDirectUrlUseDataLoaderByFilePath(strArr, str);
    }

    @Override // X.InterfaceC2178721A8l
    public void setSurfaceSync(Surface surface, long j) {
        this.mVideoEngine.setSurfaceSync(surface, j);
    }

    public static void asyncBusinessEvent(int i, String str) {
        int i2 = DataLoaderHelper.LJJLIL;
        DataLoaderHelper dataLoaderHelper = C0IQ1.LIZ;
        if (dataLoaderHelper.LJJIL != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(dataLoaderHelper);
            arrayList.add(Integer.valueOf(i));
            arrayList.add(str);
            dataLoaderHelper.LJJIL.LIZ(120, arrayList);
            return;
        }
        C0IOV.LIZ.LJI(i, str);
    }

    public static void businessEvent(int i, int i2) {
        C0IOS c0ios = C0IOV.LIZ;
        if (c0ios.LJIIIZ().isRunning()) {
            c0ios.LJIIIZ().businessEvent(i, i2);
            return;
        }
        ((ConcurrentHashMap) c0ios.LJIJJLI).put(Integer.valueOf(i), Integer.valueOf(i2));
    }

    public static void focusMedia(String str, int i) {
        if (TextUtils.isEmpty(str)) {
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                TTVideoEngineLog.i("TTVideoEngine", "[strategy] focus media . videoId is null");
                return;
            }
            return;
        }
        int i2 = DataLoaderHelper.LJJLIL;
        DataLoaderHelper dataLoaderHelper = C0IQ1.LIZ;
        if (dataLoaderHelper.LJJIL != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(dataLoaderHelper);
            arrayList.add(str);
            arrayList.add(Integer.valueOf(i));
            dataLoaderHelper.LJJIL.LIZ(114, arrayList);
            return;
        }
        C0IOV.LIZ.LJIIIZ().focusMedia(str, i);
    }

    public static long getCacheFileSize(IVideoModel iVideoModel, Resolution resolution) {
        return getCacheFileSize(iVideoModel, resolution, (Map<Integer, String>) null);
    }

    public static void setAlgorithmJson(int i, String str) {
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[strategy] setAlgorithmJson key=");
            sb.append(i);
            sb.append(" jsonString");
            sb.append(str);
            TTVideoEngineLog.d("TTVideoEngine", StringBuilderCache.release(sb));
        }
        C0IOV.LIZ.LJIJJLI(i, str);
    }

    public static void setDNSType(int i, int i2) {
        sDNSType = new int[]{i, i2};
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setDNSType main:");
            sb.append(i);
            sb.append(" backup:");
            sb.append(i2);
            TTVideoEngineLog.i("TTVideoEngine", StringBuilderCache.release(sb));
        }
    }

    @Override // X.InterfaceC2178721A8l
    public void setDirectUrlUseDataLoader(String str, String str2) {
        this.mVideoEngine.setDirectUrlUseDataLoader(str, str2);
    }

    public static String encryptTimestamp(Context context, long j) {
        String engineUniqueId = getEngineUniqueId(context);
        String strValueOf = String.valueOf(j);
        if (!C0INJ.LIZ) {
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("library not load exception:");
                sb.append(C0INJ.LIZIZ);
                TTVideoEngineLog.d("JniUtils", StringBuilderCache.release(sb));
            }
        } else if (!TextUtils.isEmpty(strValueOf) && !TextUtils.isEmpty(engineUniqueId)) {
            byte[] bArrLIZ = Native.LIZ(strValueOf.getBytes(), engineUniqueId.getBytes());
            if (bArrLIZ.length > 0) {
                return new String(Base64.encode(bArrLIZ, 0));
            }
        }
        return "";
    }

    public static List<Resolution> findCachedResolutionList(VideoModel videoModel, Map<Integer, String> map) {
        Resolution[] supportResolutions;
        int i;
        ArrayList arrayList = new ArrayList();
        if (videoModel != null && (supportResolutions = videoModel.getSupportResolutions()) != null && supportResolutions.length >= 1) {
            String videoRefStr = videoModel.getVideoRefStr(7);
            if (TextUtils.isEmpty(videoRefStr) && videoRefStr.equals("audio")) {
                i = VideoRef.TYPE_AUDIO;
            } else {
                i = VideoRef.TYPE_VIDEO;
            }
            for (Resolution resolution : supportResolutions) {
                VideoInfo videoInfo = videoModel.getVideoInfo(resolution, i, map, false);
                if (videoInfo != null) {
                    int i2 = DataLoaderHelper.LJJLIL;
                    if (C0IQ1.LIZ.LJJJI(videoInfo.getValueStr(15)) > 0 && videoInfo.getResolution() != null) {
                        arrayList.add(videoInfo.getResolution());
                    }
                }
            }
        }
        return arrayList;
    }

    public static void setFloatValue(int i, float f) {
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("TTVideoEngine.setFloatValue key=");
            sb.append(i);
            sb.append(" value=");
            sb.append(f);
            TTVideoEngineLog.i("TTVideoEngine", StringBuilderCache.release(sb));
        }
        if (i != 738) {
            if (i == 739) {
                businessEvent(1004, Float.toString(f));
            }
        } else {
            if (f == Float.NaN || f <= 0.0f) {
                return;
            }
            sDeviceScore = f;
            C469760INn.LIZ.LIZIZ(Float.valueOf(f), "device_score");
            int i2 = DataLoaderHelper.LJJLIL;
            C0IQ1.LIZ.LJJLIIIJLJLI(123, (int) (f * 10.0f));
        }
    }

    public static void setReportLogByEngine(boolean z, Context context) {
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setReportLogByEngine ");
            sb.append(z);
            TTVideoEngineLog.i("TTVideoEngine", StringBuilderCache.release(sb));
        }
        if (context == null) {
            TTVideoEngineLog.e("TTVideoEngine", "setReportLogByEngine context is null");
            return;
        }
        Method method = C2178841A8x.LIZIZ;
        C2178841A8x c2178841A8x = C2178771A8q.LIZ;
        c2178841A8x.LIZ = context.getApplicationContext();
        if (z) {
            int i = DataLoaderHelper.LJJLIL;
            C0IQ1.LIZ.LJJLIIIJL(c2178841A8x);
            VideoEventManager.instance.setEngineUploader(c2178841A8x);
        } else {
            int i2 = DataLoaderHelper.LJJLIL;
            DataLoaderHelper dataLoaderHelper = C0IQ1.LIZ;
            synchronized (dataLoaderHelper) {
                dataLoaderHelper.LJIIZILJ = null;
            }
            VideoEventManager.instance.setEngineUploader(null);
        }
    }

    @Override // X.InterfaceC2178721A8l
    public void setDirectUrlUseDataLoader(String[] strArr, String str) {
        this.mVideoEngine.setDirectUrlUseDataLoader(strArr, str);
    }

    public static Map<String, Object> getImageStrategyResult(String str, Map<String, Object> map) {
        Object obj;
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[image] param url:");
            sb.append(str);
            TTVideoEngineLog.d("TTVideoEngine", StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("[image] param otherInfo:");
            if (map != null) {
                obj = map;
            } else {
                obj = "null";
            }
            sb2.append(obj);
            TTVideoEngineLog.d("TTVideoEngine", StringBuilderCache.release(sb2));
        }
        Map<String, Object> imageStrategyResult = C0IOV.LIZ.LJIIIZ().getImageStrategyResult(str, map);
        if (imageStrategyResult != null) {
            for (Map.Entry<String, Object> entry : imageStrategyResult.entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("[image] result Key: ");
                    sb3.append(key);
                    sb3.append(", Value: ");
                    sb3.append(value);
                    TTVideoEngineLog.d("TTVideoEngine", StringBuilderCache.release(sb3));
                }
            }
        } else if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            TTVideoEngineLog.d("TTVideoEngine", "[image] result is null.");
        }
        return imageStrategyResult;
    }

    public static void setAppInfo(Context context, Map map) {
        if (map != null && map.size() > 0) {
            try {
                TTPlayerConfiger.getAppFilesPath(context);
                if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                    TTVideoEngineLog.d("TTVideoEngine", O.C("setAppInfo:", map.toString()));
                }
                C21717719sK.LIZ = TTHelper.LJIJJ(map.get("appid"));
                C21717719sK.LIZIZ = (String) map.get("appname");
                C21717719sK.LIZJ = (String) map.get("appchannel");
                C21717719sK.LIZLLL = (String) map.get("appversion");
                if (map.containsKey("screen_height")) {
                    C21717719sK.LJII = ((Integer) map.get("screen_height")).intValue();
                }
                if (map.containsKey("screen_width")) {
                    C21717719sK.LJI = ((Integer) map.get("screen_width")).intValue();
                }
                if (map.containsKey("deviceid")) {
                    C21717719sK.LJ = (String) map.get("deviceid");
                }
                if (map.containsKey("region")) {
                    C21717719sK.LJFF = (String) map.get("region");
                }
                C0IOV.LIZ.LJIIIIZZ(C21717719sK.LIZ(), map);
                C21717019sD c21717019sD = C0IN3.LIZ;
                c21717019sD.LIZIZ();
                c21717019sD.LJI();
                if (TextUtils.isEmpty(C2378241HwZ.LJLILLLLZI)) {
                    C2378241HwZ.LJLILLLLZI = C0HKR.LIZ(C21717719sK.LJ);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.tt.ttv4", "seappi", "java/lang/Exception", ProfileManager.VERSION);
                TTVideoEngineLog.d("TTVideoEngine", e.toString());
            }
        }
    }

    public static void setIntValueSync(int i, int i2) {
        int i3 = DataLoaderHelper.LJJLIL;
        DataLoaderHelper dataLoaderHelper = C0IQ1.LIZ;
        dataLoaderHelper.LJJIFFI.LIZJ(1);
        if (dataLoaderHelper.LJIIIZ == null) {
            dataLoaderHelper.LJJIFFI.LJFF(1);
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                TTVideoEngineLog.d("DataLoaderHelper", "setIntValueSync failed, key = " + i + ", value = " + i2);
                return;
            }
            return;
        }
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            TTVideoEngineLog.d("DataLoaderHelper", "setIntValueSync key = " + i + ", value = " + i2);
        }
        try {
            try {
                if (i != 2103) {
                    if (i == 2105 && i2 >= 0) {
                        dataLoaderHelper.LJIIIZ.setIntValue(11005, i2);
                    }
                } else if (i2 >= 0) {
                    dataLoaderHelper.LJIIIZ.setIntValue(11003, i2);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.tt.dat2", "seint3vasy", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        } finally {
            dataLoaderHelper.LJJIFFI.LJFF(1);
        }
    }

    public static void setLongValue(int i, long j) {
        int i2;
        if (i == 217) {
            EngineGlobalConfig.getInstance().LJFF = j;
            return;
        }
        if (i == 745) {
            EngineGlobalConfig.getInstance().LJIIL = j;
            return;
        }
        int i3 = DataLoaderHelper.LJJLIL;
        DataLoaderHelper dataLoaderHelper = C0IQ1.LIZ;
        dataLoaderHelper.LJJIFFI.LIZJ(1);
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            TTVideoEngineLog.d("DataLoaderHelper", "setLongValue key = " + i + ", value = " + j);
        }
        try {
            try {
                if (i != 62) {
                    if (i != 1142) {
                        if (i != 1144) {
                            if (i != 1152) {
                                if (i == 1153) {
                                    dataLoaderHelper.LJIIJ.mMonitorMinAllowLoadSize = j;
                                } else {
                                    switch (i) {
                                        case MotionEventCompat.AXIS_GAS /* 22 */:
                                            i2 = 7210;
                                            break;
                                        case MotionEventCompat.AXIS_BRAKE /* 23 */:
                                            i2 = 7211;
                                            break;
                                        case 24:
                                            i2 = 7212;
                                            break;
                                        case MotionEventCompat.AXIS_TILT /* 25 */:
                                            i2 = 7213;
                                            break;
                                        case 26:
                                            i2 = 7214;
                                            break;
                                        case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                                            i2 = 7215;
                                            break;
                                        case 28:
                                            i2 = 7338;
                                            break;
                                    }
                                }
                            } else {
                                dataLoaderHelper.LJIIJ.mMonitorTimeInternal = j;
                            }
                        } else {
                            dataLoaderHelper.LJIIJ.mConnectPoolStragetyValue = j;
                        }
                    } else {
                        dataLoaderHelper.LJIIJ.mP2PStragetyLevel = j;
                    }
                    i2 = -1;
                } else {
                    i2 = 1100;
                }
                AVMDLDataLoader aVMDLDataLoader = dataLoaderHelper.LJIIIZ;
                if (aVMDLDataLoader != null) {
                    aVMDLDataLoader.setLongValue(i2, j);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.tt.dat2", "selonva", "java/lang/Exception", ProfileManager.VERSION);
                if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                    TTVideoEngineLog.e("DataLoaderHelper", "setLongValue failed, key: " + i + ", value: " + j);
                }
            }
        } finally {
            dataLoaderHelper.LJJIFFI.LJFF(1);
        }
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x006e -> B:24:0x007c). Please report as a decompilation issue!!! */
    public static void setStringValueSync(int i, String str) {
        int i2 = DataLoaderHelper.LJJLIL;
        DataLoaderHelper dataLoaderHelper = C0IQ1.LIZ;
        dataLoaderHelper.getClass();
        if (!TextUtils.isEmpty(str)) {
            dataLoaderHelper.LJJIFFI.LIZJ(1);
            if (dataLoaderHelper.LJIIIZ == null) {
                dataLoaderHelper.LJJIFFI.LJFF(1);
                TTVideoEngineLog.d("DataLoaderHelper", "setStringValueSync failed, key = " + i + ", value = " + str);
                return;
            }
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                TTVideoEngineLog.d("DataLoaderHelper", "setStringValueSync key = " + i + ", value = " + str);
            }
            try {
                try {
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.tt.dat2", "sestrvasy", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                if (i != 2030) {
                    if (i == 2106) {
                        dataLoaderHelper.LJIIIZ.setStringValue(11006, str);
                    }
                }
                dataLoaderHelper.LJIIIZ.setStringValue(7437, str);
            } finally {
                dataLoaderHelper.LJJIFFI.LJFF(1);
            }
        }
    }

    public static void setStringValue(int i, String str) {
        if (i > 50000) {
            if (i <= 59999) {
                C0IOS c0ios = C0IOV.LIZ;
                c0ios.getClass();
                if (c0ios.LJIIIZ().isLoadLibrarySucceed()) {
                    c0ios.LJIIIZ().setStringValue(i, str);
                } else {
                    ((ConcurrentHashMap) c0ios.LJIJI).put(Integer.valueOf(i), str);
                }
            }
        } else if (i == 40050) {
            MediaPlayerWrapper.setGlobalStringOptionForKey(40050, str);
        }
        C0IN3.LIZ.getClass();
        switch (i) {
            case 116:
                C970610bFw.LIZJ = str;
                break;
            case 117:
                C970610bFw.LIZIZ = str;
                break;
            case 118:
                C970610bFw.LIZ = str;
                break;
        }
        int i2 = DataLoaderHelper.LJJLIL;
        DataLoaderHelper dataLoaderHelper = C0IQ1.LIZ;
        dataLoaderHelper.getClass();
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            TTVideoEngineLog.d("DataLoaderHelper", "setStringValue key = " + i + ", value = " + str);
        }
        dataLoaderHelper.LJJIFFI.LIZJ(1);
        try {
            try {
                switch (i) {
                    case 0:
                        dataLoaderHelper.LJIIJ.mCacheDir = str;
                        break;
                    case 102:
                        dataLoaderHelper.LJIIJ.mNetCacheDir = str;
                        break;
                    case 107:
                        AVMDLDNSParser.setStringValue(8, str);
                        break;
                    case 108:
                        AVMDLDNSParser.setStringValue(9, str);
                        break;
                    case 111:
                        dataLoaderHelper.LJIIJ.mDownloadDir = str;
                        break;
                    case MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_EXPIRED_LICENSE /* 514 */:
                        dataLoaderHelper.LJIIJ.mLiveContainerString = str;
                        break;
                    case 1106:
                        dataLoaderHelper.LJIIJ.mVdpABTestId = str;
                        break;
                    case 1107:
                        dataLoaderHelper.LJIIJ.mVdpGroupId = str;
                        break;
                    case 1149:
                        dataLoaderHelper.LJIIJ.mNetSchedulerConfigStr = str;
                        break;
                    case 1165:
                        dataLoaderHelper.LJIIJ.mDynamicPreconnectConfigStr = str;
                        break;
                    case 1173:
                        dataLoaderHelper.LJIIJ.mSpeedEngineSetting = str;
                        break;
                    case 1500:
                        dataLoaderHelper.LJIIJ.mMdlExtensionOptsStr = str;
                        break;
                    case 1502:
                        dataLoaderHelper.LJIIJ.mTemporaryOptStr = str;
                        break;
                    case 1506:
                    case 1507:
                    case 1508:
                        if (!TextUtils.isEmpty(str)) {
                            if (TextUtils.isEmpty(dataLoaderHelper.LJIIJ.mCustomUA)) {
                                dataLoaderHelper.LJIIJ.mCustomUA = str;
                            } else {
                                StringBuilder sb = new StringBuilder();
                                AVMDLDataLoaderConfigure aVMDLDataLoaderConfigure = dataLoaderHelper.LJIIJ;
                                sb.append(aVMDLDataLoaderConfigure.mCustomUA);
                                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                                sb.append(str);
                                aVMDLDataLoaderConfigure.mCustomUA = sb.toString();
                            }
                        }
                        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                            TTVideoEngineLog.d("DataLoaderHelper", "cur custom UA" + dataLoaderHelper.LJIIJ.mCustomUA);
                            break;
                        }
                        break;
                    case 1510:
                        dataLoaderHelper.LJIIJ.mFileRingBufferOptStr = str;
                        break;
                    case 1511:
                        dataLoaderHelper.LJIIJ.mN80OptsStr = str;
                        break;
                    case 1512:
                        dataLoaderHelper.LJIIJ.mMdlTTQuicHeOptsStr = str;
                        break;
                    case 2007:
                        dataLoaderHelper.LJIIJ.mStoStrategyConfig = str;
                        break;
                    case 2029:
                        dataLoaderHelper.LJIIJ.mPrecisePreloadConfigStr = str;
                        break;
                    case 2101:
                        dataLoaderHelper.LJIIJ.mVdpExtGlobalInfo = str;
                        break;
                    case 9002:
                        dataLoaderHelper.LJIIJ.mSettingsDomain = str;
                        break;
                    case 9003:
                        dataLoaderHelper.LJIIJ.mDmDomain = str;
                        break;
                    case 9004:
                        dataLoaderHelper.LJIIJ.mForesightDomain = str;
                        break;
                    case 9005:
                        dataLoaderHelper.LJIIJ.mDomains = str;
                        break;
                    case 9006:
                        dataLoaderHelper.LJIIJ.mKeyDomain = str;
                        break;
                    case 9007:
                        dataLoaderHelper.LJIIJ.mKeyToken = str;
                        break;
                    case 9010:
                        dataLoaderHelper.LJIIJ.mSocketTraingCenterConfigStr = str;
                        break;
                    case 9012:
                        dataLoaderHelper.LJIIJ.mP2PConfigStr = str;
                        break;
                    case 9020:
                        for (String str2 : str.split(Constants.ACCEPT_TIME_SEPARATOR_SP)) {
                            if (!TextUtils.isEmpty(str2)) {
                                dataLoaderHelper.LJJLIIIIJ.add(Integer.valueOf(Integer.parseInt(str2)));
                            }
                        }
                        break;
                    case 9031:
                        ScheduledExecutorService scheduledExecutorService = C2370591HkE.LIZLLL;
                        C2178831A8w.LIZ.LIZIZ(str);
                        break;
                    case 12003:
                        dataLoaderHelper.LJIIJ.mFileKeyRule = str;
                        break;
                    case 80003:
                        AVMDLDNSParser.setStringValue(13, str);
                        break;
                    case 80004:
                        AVMDLDNSParser.setStringValue(14, str);
                        break;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.tt.dat2", "sestrva", "java/lang/Exception", ProfileManager.VERSION);
                TTVideoEngineLog.d(e);
            }
            dataLoaderHelper.LJJIFFI.LJFF(1);
            if (i == 122) {
                C2178751A8o c2178751A8o = C2178761A8p.LIZ;
                c2178751A8o.LIZ = str;
                C0IOS c0ios2 = C0IOV.LIZ;
                if (c0ios2.LJIILJJIL()) {
                    c0ios2.LJIIIZ().businessEvent(31207, c2178751A8o.LIZ);
                }
            }
        } catch (Throwable th) {
            dataLoaderHelper.LJJIFFI.LJFF(1);
            throw th;
        }
    }

    public static void setIntValue(int i, int i2) {
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("TTVideoEngine.setIntValue key=");
            sb.append(i);
            sb.append(" value=");
            sb.append(i2);
            TTVideoEngineLog.i("TTVideoEngine", StringBuilderCache.release(sb));
        }
        if (i == 672) {
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("do set static render type, value = ");
                sb2.append(i2);
                TTVideoEngineLog.i("TTVideoEngine", StringBuilderCache.release(sb2));
            }
            EngineGlobalConfig.getInstance().LIZIZ = i2;
            return;
        }
        if (i == 674) {
            TTVideoEngineLog.i("TTVideoEngine", "enable https for fetch");
            C0HKT.LIZ = i2;
            return;
        }
        boolean z = false;
        if (i == 112) {
            if (i2 > 0) {
                sABRSpeedPredictInputType = 2;
                int i3 = DataLoaderHelper.LJJLIL;
                C0IQ1.LIZ.LJJLIIIJLJLI(112, i2);
                return;
            } else {
                sABRSpeedPredictInputType = 1;
                int i4 = DataLoaderHelper.LJJLIL;
                C0IQ1.LIZ.LJJLIIIJLJLI(112, 0);
                return;
            }
        }
        if (i == 676) {
            ISpeedPredictor iSpeedPredictor = C2178741A8n.LIZLLL;
            if (iSpeedPredictor != null) {
                iSpeedPredictor.setSpeedQueueSize(i2);
            }
            businessEvent(1002, i2);
            return;
        }
        if (i == 702) {
            EngineGlobalConfig.getInstance().LIZJ = i2;
            if (!TTVideoEngineLog.disableStringBuilderOptimize()) {
                return;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("set log level:");
            sb3.append(i2);
            TTVideoEngineLog.d("TTVideoEngine", StringBuilderCache.release(sb3));
            return;
        }
        if (i == 1303) {
            EngineGlobalConfig.getInstance().LIZLLL = i2;
            if (!TTVideoEngineLog.disableStringBuilderOptimize()) {
                return;
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("set log level percise:");
            sb4.append(i2);
            TTVideoEngineLog.d("TTVideoEngine", StringBuilderCache.release(sb4));
            return;
        }
        if (i == 1304) {
            EngineGlobalConfig.getInstance().LJ = i2;
            if (!TTVideoEngineLog.disableStringBuilderOptimize()) {
                return;
            }
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("set alog level precise:");
            sb5.append(i2);
            TTVideoEngineLog.d("TTVideoEngine", StringBuilderCache.release(sb5));
            return;
        }
        if (i == 684) {
            sRefactorFlag = i2;
            return;
        }
        if (i == 960) {
            sEnableGloablMuteFeature = i2;
            SimRadar.keyScan("MTTVideoEngine", "setGlobalMute", Integer.valueOf(i2));
            MediaPlayerWrapper.setGlobalIntOptionForKey(1015, i2);
            return;
        }
        if (i == 961) {
            sGlobalMute = i2;
            MediaPlayerWrapper.setGlobalIntOptionForKey(1016, i2);
            return;
        }
        if (i == 974) {
            MediaPlayerWrapper.setGlobalIntOptionForKey(1359, i2);
            return;
        }
        if (i == 40003) {
            MediaPlayerWrapper.setGlobalIntOptionForKey(1360, i2);
            return;
        }
        if (i == 40004) {
            MediaPlayerWrapper.setGlobalIntOptionForKey(1361, i2);
            return;
        }
        if (i == 40005) {
            MediaPlayerWrapper.setGlobalIntOptionForKey(1306, i2);
            return;
        }
        if (i == 40006) {
            MediaPlayerWrapper.setGlobalIntOptionForKey(1307, i2);
            return;
        }
        if (i == 1356) {
            MediaPlayerWrapper.setGlobalIntOptionForKey(1356, i2);
            return;
        }
        if (i == 1357) {
            MediaPlayerWrapper.setGlobalIntOptionForKey(1357, i2);
            return;
        }
        if (i == 1358) {
            MediaPlayerWrapper.setGlobalIntOptionForKey(1358, i2);
            return;
        }
        if (i == 40002) {
            MediaPlayerWrapper.setGlobalIntOptionForKey(40002, i2);
            return;
        }
        if (i == 40007) {
            MediaPlayerWrapper.setGlobalIntOptionForKey(40007, i2);
            return;
        }
        if (i == 40013) {
            MediaPlayerWrapper.setGlobalIntOptionForKey(40013, i2);
            return;
        }
        if (i == 40014) {
            MediaPlayerWrapper.setGlobalIntOptionForKey(40014, i2);
            return;
        }
        if (i == 40015) {
            MediaPlayerWrapper.setGlobalIntOptionForKey(40015, i2);
            return;
        }
        if (i == 40016) {
            MediaPlayerWrapper.setGlobalIntOptionForKey(40016, i2);
            return;
        }
        if (i == 40017) {
            MediaPlayerWrapper.setGlobalIntOptionForKey(40017, i2);
            return;
        }
        if (i == 40018) {
            MediaPlayerWrapper.setGlobalIntOptionForKey(40018, i2);
            return;
        }
        if (i == 40019) {
            MediaPlayerWrapper.setGlobalIntOptionForKey(40019, i2);
            return;
        }
        if (i == 40020) {
            MediaPlayerWrapper.setGlobalIntOptionForKey(40020, i2);
            return;
        }
        if (i == 40021) {
            MediaPlayerWrapper.setGlobalIntOptionForKey(40021, i2);
            return;
        }
        if (i == 40022) {
            MediaPlayerWrapper.setGlobalIntOptionForKey(40022, i2);
            return;
        }
        if (i == 40023) {
            MediaPlayerWrapper.setGlobalIntOptionForKey(40023, i2);
            return;
        }
        if (i == 40024) {
            MediaPlayerWrapper.setGlobalIntOptionForKey(40024, i2);
            return;
        }
        if (i == 40025) {
            MediaPlayerWrapper.setGlobalIntOptionForKey(40025, i2);
            return;
        }
        if (i == 40026) {
            MediaPlayerWrapper.setGlobalIntOptionForKey(40026, i2);
            return;
        }
        if (i == 40027) {
            MediaPlayerWrapper.setGlobalIntOptionForKey(40027, i2);
            return;
        }
        if (i == 40028) {
            MediaPlayerWrapper.setGlobalIntOptionForKey(40028, i2);
            return;
        }
        if (i == 40029) {
            MediaPlayerWrapper.setGlobalIntOptionForKey(40029, i2);
            return;
        }
        if (i == 40030) {
            MediaPlayerWrapper.setGlobalIntOptionForKey(40030, i2);
            return;
        }
        if (i == 40031) {
            MediaPlayerWrapper.setGlobalIntOptionForKey(40031, i2);
            return;
        }
        if (i == 40034) {
            MediaPlayerWrapper.setGlobalIntOptionForKey(40034, i2);
            return;
        }
        if (i == 40035) {
            MediaPlayerWrapper.setGlobalIntOptionForKey(40035, i2);
            return;
        }
        if (i == 40036) {
            MediaPlayerWrapper.setGlobalIntOptionForKey(40036, i2);
            return;
        }
        if (i == 40051) {
            MediaPlayerWrapper.setGlobalIntOptionForKey(40051, i2);
            return;
        }
        if (i == 40052) {
            MediaPlayerWrapper.setGlobalIntOptionForKey(40052, i2);
            return;
        }
        if (i == 40037) {
            MediaPlayerWrapper.setGlobalIntOptionForKey(40037, i2);
            return;
        }
        if (i == 40038) {
            MediaPlayerWrapper.setGlobalIntOptionForKey(40038, i2);
            return;
        }
        if (i == 40039) {
            MediaPlayerWrapper.setGlobalIntOptionForKey(40039, i2);
            return;
        }
        if (i == 40040) {
            MediaPlayerWrapper.setGlobalIntOptionForKey(40040, i2);
            return;
        }
        if (i == 40041) {
            MediaPlayerWrapper.setGlobalIntOptionForKey(40041, i2);
            return;
        }
        if (i == 689) {
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("do set static enable cpp opt bvc1, value = ");
                sb6.append(i2);
                TTVideoEngineLog.i("TTVideoEngine", StringBuilderCache.release(sb6));
            }
            EngineGlobalConfig.getInstance().LJI = i2;
            return;
        }
        if (i == 719) {
            EngineGlobalConfig.getInstance().LJII = i2;
            if (!TTVideoEngineLog.disableStringBuilderOptimize()) {
                return;
            }
            StringBuilder sb7 = StringBuilderCache.get();
            sb7.append("enable bmf");
            sb7.append(i2);
            TTVideoEngineLog.d("TTVideoEngine", StringBuilderCache.release(sb7));
            return;
        }
        if (i == 40008) {
            EngineGlobalConfig.getInstance().LJIIIIZZ = i2;
            TextureRenderManager manager = TextureRenderManager.getManager();
            if (manager != null && EngineGlobalConfig.getInstance().LJIIIIZZ != 0) {
                manager.setAsyncRelaseSurfaceTexture(true);
            }
            if (!TTVideoEngineLog.disableStringBuilderOptimize()) {
                return;
            }
            StringBuilder sb8 = StringBuilderCache.get();
            sb8.append("enable async release texture offscreen surface");
            sb8.append(i2);
            TTVideoEngineLog.d("TTVideoEngine", StringBuilderCache.release(sb8));
            return;
        }
        if (i == 40009) {
            EngineGlobalConfig.getInstance().LJIJ = i2;
            TextureRenderManager manager2 = TextureRenderManager.getManager();
            if (manager2 != null && EngineGlobalConfig.getInstance().LJIJ != 0) {
                manager2.setEnableSetTRThreadPriority(true);
            }
            if (!TTVideoEngineLog.disableStringBuilderOptimize()) {
                return;
            }
            StringBuilder sb9 = StringBuilderCache.get();
            sb9.append("enable set texture thread priority");
            sb9.append(i2);
            TTVideoEngineLog.d("TTVideoEngine", StringBuilderCache.release(sb9));
            return;
        }
        if (i == 40010) {
            EngineGlobalConfig.getInstance().LJIJI = i2;
            TextureRenderManager manager3 = TextureRenderManager.getManager();
            if (manager3 != null && EngineGlobalConfig.getInstance().LJIJ != 0) {
                manager3.setTrThreadPriority(EngineGlobalConfig.getInstance().LJIJI);
            }
            if (!TTVideoEngineLog.disableStringBuilderOptimize()) {
                return;
            }
            StringBuilder sb10 = StringBuilderCache.get();
            sb10.append("set texture thread priority");
            sb10.append(i2);
            TTVideoEngineLog.d("TTVideoEngine", StringBuilderCache.release(sb10));
            return;
        }
        if (i == 40011) {
            EngineGlobalConfig.getInstance().LJIJJ = i2;
            TextureRenderManager manager4 = TextureRenderManager.getManager();
            if (manager4 != null) {
                manager4.setUpdateSurfaceWaitTimeOut(EngineGlobalConfig.getInstance().LJIJJ);
            }
            if (!TTVideoEngineLog.disableStringBuilderOptimize()) {
                return;
            }
            StringBuilder sb11 = StringBuilderCache.get();
            sb11.append("texture render update surface timeout");
            sb11.append(i2);
            TTVideoEngineLog.d("TTVideoEngine", StringBuilderCache.release(sb11));
            return;
        }
        if (i == 40012) {
            EngineGlobalConfig.getInstance().LJIJJLI = i2;
            TextureRenderManager manager5 = TextureRenderManager.getManager();
            if (manager5 != null && EngineGlobalConfig.getInstance().LJIJJLI != 0) {
                manager5.setEnableBmfOrLensAsyncInit(true);
            }
            if (!TTVideoEngineLog.disableStringBuilderOptimize()) {
                return;
            }
            StringBuilder sb12 = StringBuilderCache.get();
            sb12.append("texture render async init bmf or lens");
            sb12.append(i2);
            TTVideoEngineLog.d("TTVideoEngine", StringBuilderCache.release(sb12));
            return;
        }
        if (i == 720) {
            EngineGlobalConfig.getInstance().LJIIIZ = i2;
            if (!TTVideoEngineLog.disableStringBuilderOptimize()) {
                return;
            }
            StringBuilder sb13 = StringBuilderCache.get();
            sb13.append("set use realbitrate:");
            sb13.append(i2);
            TTVideoEngineLog.d("TTVideoEngine", StringBuilderCache.release(sb13));
            return;
        }
        if (i == 737) {
            EngineGlobalConfig.getInstance().LJIIJ = i2;
            if (!TTVideoEngineLog.disableStringBuilderOptimize()) {
                return;
            }
            StringBuilder sb14 = StringBuilderCache.get();
            sb14.append("set lazy load videodec:");
            sb14.append(i2);
            TTVideoEngineLog.d("TTVideoEngine", StringBuilderCache.release(sb14));
            return;
        }
        if (i == 750) {
            sUseConfigCenter = i2;
            return;
        }
        if (i == 753) {
            sResetConfigCenterWhenStop = i2;
            return;
        }
        if (i == 749) {
            sConfigCenterCheckDiff = i2;
            return;
        }
        if (i == 964) {
            sEnableEncryptBuryData = i2;
            return;
        }
        if (i == 34) {
            EngineGlobalConfig.getInstance().LJIIJJI = i2;
            int i5 = DataLoaderHelper.LJJLIL;
            C0IQ1.LIZ.LJJLIIIJLJLI(i, i2);
            if (!TTVideoEngineLog.disableStringBuilderOptimize()) {
                return;
            }
            StringBuilder sb15 = StringBuilderCache.get();
            sb15.append("set enablePcdnAuto:");
            sb15.append(i2);
            TTVideoEngineLog.d("TTVideoEngine", StringBuilderCache.release(sb15));
            return;
        }
        if (i == 965) {
            return;
        }
        if (i == 4027) {
            EngineGlobalConfig.getInstance().getClass();
            return;
        }
        if (i == 4026) {
            EngineGlobalConfig.getInstance().LJIILIIL = i2;
            return;
        }
        if (i == 4028) {
            EngineGlobalConfig.getInstance().LJIILJJIL = i2;
            return;
        }
        if (i == 966) {
            if (i2 > 0) {
                z = true;
            }
            C1C7B.LJ = z;
            return;
        }
        if (i == 967) {
            if (i2 > 0) {
                z = true;
            }
            ThreadPoolExecutor threadPoolExecutor = C1C7B.LIZ;
            synchronized (C1C7B.class) {
                C1C7B.LIZLLL = z;
            }
            return;
        }
        if (i == 968) {
            if (i2 == 1) {
                z = true;
            }
            sBuryDataOptimize = z;
            return;
        }
        if (i == 969) {
            if (i2 == 1) {
                z = true;
            }
            sEngineCrosstalkCheck = z;
            return;
        }
        if (i == 751) {
            EngineGlobalConfig.getInstance().LJIILL = i2;
            int i6 = DataLoaderHelper.LJJLIL;
            C0IQ1.LIZ.LJJIFFI.LJI(i2);
            return;
        }
        if (i == 752) {
            EngineGlobalConfig.getInstance().LJIILLIIL = i2;
            return;
        }
        if (i == 970) {
            if (i2 == 1) {
                z = true;
            }
            sColdStartOptimize = z;
            if (!z) {
                return;
            }
            sBuryDataOptimize = true;
            return;
        }
        if (i == 70002) {
            if (i2 == 1) {
                z = true;
            }
            sDetectPrivateField = z;
            return;
        }
        if (i == 70003) {
            EngineGlobalConfig.getInstance().LJIL = i2;
            return;
        }
        if (i == 971) {
            if (i2 == 1) {
                z = true;
            }
            C1281720jLj.LJI = z;
            if (!TTVideoEngineLog.disableStringBuilderOptimize()) {
                return;
            }
            StringBuilder sb16 = StringBuilderCache.get();
            sb16.append("TTVideoEngine.sCpuRefreshFix key=");
            sb16.append(z);
            TTVideoEngineLog.d("TTVideoEngine", StringBuilderCache.release(sb16));
            return;
        }
        if (i == 972) {
            if (i2 == 1) {
                z = true;
            }
            C1281720jLj.LJII = z;
            if (!TTVideoEngineLog.disableStringBuilderOptimize()) {
                return;
            }
            StringBuilder sb17 = StringBuilderCache.get();
            sb17.append("TTVideoEngine.sUseNativeThread key=");
            sb17.append(z);
            TTVideoEngineLog.d("TTVideoEngine", StringBuilderCache.release(sb17));
            return;
        }
        if (i == 973) {
            sBuryDataOptimizeV2 = i2;
            if (!TTVideoEngineLog.disableStringBuilderOptimize()) {
                return;
            }
            StringBuilder sb18 = StringBuilderCache.get();
            sb18.append("TTVideoEngine.sBuryDataOptimizeV2:");
            sb18.append(i2);
            TTVideoEngineLog.d("TTVideoEngine", StringBuilderCache.release(sb18));
            return;
        }
        if (i == 70001) {
            sFixBugGetQualityTypeInVideomodel = i2;
            if (!TTVideoEngineLog.disableStringBuilderOptimize()) {
                return;
            }
            StringBuilder sb19 = StringBuilderCache.get();
            sb19.append("TTVideoEngine.");
            sb19.append(i2);
            TTVideoEngineLog.d("TTVideoEngine", StringBuilderCache.release(sb19));
            return;
        }
        if (i == 761) {
            EngineGlobalConfig.getInstance().LJIIZILJ = i2;
            if (!TTVideoEngineLog.disableStringBuilderOptimize()) {
                return;
            }
            StringBuilder sb20 = StringBuilderCache.get();
            sb20.append("force close texturerender");
            sb20.append(i2);
            TTVideoEngineLog.d("TTVideoEngine", StringBuilderCache.release(sb20));
            return;
        }
        if (i == 40001) {
            TTPlayerConfiger.setValue(48, i2);
            if (!TTVideoEngineLog.disableStringBuilderOptimize()) {
                return;
            }
            StringBuilder sb21 = StringBuilderCache.get();
            sb21.append("mediacodec using codec2:");
            sb21.append(i2);
            TTVideoEngineLog.d("TTVideoEngine", StringBuilderCache.release(sb21));
            return;
        }
        if (i == 40032) {
            if (i2 == 1) {
                z = true;
            }
            EffectConfig.sTRUseVBO = z;
            StringBuilder sb22 = StringBuilderCache.get();
            sb22.append("TTVideoEngine.enable tr use vbo");
            sb22.append(i2);
            TTVideoEngineLog.d("TTVideoEngine", StringBuilderCache.release(sb22));
            return;
        }
        if (i == 40033) {
            if (i2 == 1) {
                z = true;
            }
            EffectConfig.sEnableEGLCheckSupportGL3V = z;
            StringBuilder sb23 = StringBuilderCache.get();
            sb23.append("TTVideoEngine.enable tr use elg check support gl3v");
            sb23.append(i2);
            TTVideoEngineLog.d("TTVideoEngine", StringBuilderCache.release(sb23));
            return;
        }
        int i7 = DataLoaderHelper.LJJLIL;
        C0IQ1.LIZ.LJJLIIIJLJLI(i, i2);
        if (i != 120) {
            if (i == 121) {
                C0IOW.LIZIZ = i2;
            }
        } else {
            C0IOW.LIZ = i2;
        }
        C0IOS c0ios = C0IOV.LIZ;
        c0ios.getClass();
        if (i <= 50000 || i >= 60000) {
            return;
        }
        if (i >= 58000 && i <= 58999 && i == 58001) {
            c0ios.LJJI = i2;
        }
        if (c0ios.LJIIIZ().isLoadLibrarySucceed()) {
            c0ios.LJIIIZ().setIntValue(i, i2);
        } else {
            ((ConcurrentHashMap) c0ios.LJIJ).put(Integer.valueOf(i), Integer.valueOf(i2));
        }
    }

    public static Resolution findBestResolution(VideoModel videoModel, Resolution resolution, int i) {
        return findBestResolution(videoModel, resolution, i, null);
    }

    public static long getCacheFileSize(VideoModel videoModel, Resolution resolution, Map<Integer, String> map) {
        return getCacheFileSize((IVideoModel) videoModel, resolution, map);
    }

    @Override // X.InterfaceC2178721A8l
    public void setDirectUrlUseDataLoaderByFilePath(String[] strArr, String str, String str2) {
        this.mVideoEngine.setDirectUrlUseDataLoaderByFilePath(strArr, str, str2);
    }

    @Override // X.InterfaceC2178721A8l
    public void setPlayerSurface(Surface surface, int i, int i2) {
        this.mVideoEngine.setPlayerSurface(surface, i, i2);
    }

    @Override // X.InterfaceC2178721A8l
    public void setDataSource(FileDescriptor fileDescriptor, long j, long j2) {
        this.mVideoEngine.setDataSource(fileDescriptor, j, j2);
    }

    @Override // X.InterfaceC2178721A8l
    public void setDirectUrlUseDataLoader(String str, String str2, String str3) {
        this.mVideoEngine.setDirectUrlUseDataLoader(str, str2, str3);
    }

    @Override // X.InterfaceC2178721A8l
    public void setSurfaceSync(Surface surface, long j, boolean z) {
        this.mVideoEngine.setSurfaceSync(surface, j, z);
    }

    public static void businessEvent(int i, int i2, int i3) {
        C0IOS c0ios = C0IOV.LIZ;
        if (c0ios.LJIIIZ().isRunning()) {
            c0ios.LJIIIZ().businessEvent(i, i2, i3);
        } else {
            c0ios.LJIL.add(new C0IOU(i, i2, i3));
        }
    }

    @Override // X.InterfaceC2178721A8l
    public void setDirectUrlUseDataLoader(String[] strArr, String str, String str2) {
        this.mVideoEngine.setDirectUrlUseDataLoader(strArr, str, str2);
    }

    public static void addTask(IVideoModel iVideoModel, Resolution resolution, long j) {
        int i = DataLoaderHelper.LJJLIL;
        DataLoaderHelper dataLoaderHelper = C0IQ1.LIZ;
        dataLoaderHelper.getClass();
        PreloaderVideoModelItem preloaderVideoModelItem = new PreloaderVideoModelItem(iVideoModel, resolution, j, (InterfaceC20052613Rh) null);
        preloaderVideoModelItem.mParams = null;
        dataLoaderHelper.LJJI(preloaderVideoModelItem);
    }

    public static long getContinueCacheSize(String str, int i, long j) {
        AVMDLDataLoader aVMDLDataLoader;
        int i2 = DataLoaderHelper.LJJLIL;
        DataLoaderHelper dataLoaderHelper = C0IQ1.LIZ;
        long j2 = 0;
        if (dataLoaderHelper.LIZJ != 0) {
            return 0L;
        }
        dataLoaderHelper.LJJIFFI.LIZJ(1);
        try {
            if (dataLoaderHelper.LJJJJZ != 1 && (aVMDLDataLoader = dataLoaderHelper.LJIIIZ) != null) {
                long continueCacheSize = aVMDLDataLoader.getContinueCacheSize(str, i, j);
                if (continueCacheSize > 0) {
                    j2 = continueCacheSize;
                }
            }
        } finally {
            try {
                return j2;
            } finally {
            }
        }
        return j2;
    }

    public TTVideoEngine(Context context, int i, Map map) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TTVideoEngine@");
        sb.append(Integer.toHexString(hashCode()));
        this.mLogcatTag = StringBuilderCache.release(sb);
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("init2, type:");
            sb2.append(i);
            sb2.append(", this:");
            sb2.append(this);
            sb2.append(", version:");
            sb2.append("1.10.174.1");
            TTVideoEngineLog.i("TTVideoEngine", StringBuilderCache.release(sb2));
        }
        InterfaceC2178721A8l interfaceC2178721A8lCreateEngine = createEngine(context, i, map, this);
        this.mVideoEngine = interfaceC2178721A8lCreateEngine;
        if (PlayerSettingCenter.getEngineInstanceCountReport()) {
            TTVideoEngineMonitor.getInstance(context).startObserve(interfaceC2178721A8lCreateEngine.getHash(), this);
        }
    }

    public static void addTask(VideoModel videoModel, Resolution resolution, long j) {
        int i = DataLoaderHelper.LJJLIL;
        DataLoaderHelper dataLoaderHelper = C0IQ1.LIZ;
        dataLoaderHelper.getClass();
        PreloaderVideoModelItem preloaderVideoModelItem = new PreloaderVideoModelItem(videoModel, resolution, j, (InterfaceC20052613Rh) null);
        preloaderVideoModelItem.mParams = null;
        dataLoaderHelper.LJJI(preloaderVideoModelItem);
    }

    public static void businessEvent(int i, int i2, String str) {
        C0IOS c0ios = C0IOV.LIZ;
        if (c0ios.LJIIIZ().isRunning()) {
            c0ios.LJIIIZ().businessEvent(i, i2, str);
        } else {
            c0ios.LJIL.add(new C0IOU(i, i2, str));
        }
    }

    public static long getCacheFileSize(IVideoModel iVideoModel, Resolution resolution, Map<Integer, String> map) {
        long jLJJJI = 0;
        if (iVideoModel == null || resolution == null) {
            return 0L;
        }
        VideoInfo videoInfo = iVideoModel.getVideoInfo(resolution, VideoRef.TYPE_VIDEO, map, false);
        if (videoInfo != null) {
            int i = DataLoaderHelper.LJJLIL;
            jLJJJI = 0 + C0IQ1.LIZ.LJJJI(videoInfo.getValueStr(15));
        }
        VideoInfo videoInfo2 = iVideoModel.getVideoInfo(resolution, VideoRef.TYPE_AUDIO, map, true);
        if (videoInfo2 != null) {
            int i2 = DataLoaderHelper.LJJLIL;
            return jLJJJI + C0IQ1.LIZ.LJJJI(videoInfo2.getValueStr(15));
        }
        return jLJJJI;
    }

    public static void getStringValueWithCallback(int i, String str, C0IOR<String> c0ior) {
        int i2 = DataLoaderHelper.LJJLIL;
        DataLoaderHelper dataLoaderHelper = C0IQ1.LIZ;
        if (i == 31302) {
            if (dataLoaderHelper.LJJIL != null) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(dataLoaderHelper);
                arrayList.add(Integer.valueOf(i));
                arrayList.add(str);
                arrayList.add(c0ior);
                dataLoaderHelper.LJJIL.LIZ(BuildConfig.VERSION_CODE, arrayList);
                return;
            }
            String stringValue = C0IOV.LIZ.LJIIIZ().getStringValue(i, str);
            if (c0ior == null) {
                return;
            }
            if (stringValue == null) {
                stringValue = "";
            }
            c0ior.callback(stringValue);
            return;
        }
        dataLoaderHelper.getClass();
    }

    public static void movePreloadMedia(String str, int i, int i2) {
        if (!TextUtils.isEmpty(str) && i >= 0 && i2 >= 0 && i != i2) {
            int i3 = DataLoaderHelper.LJJLIL;
            DataLoaderHelper dataLoaderHelper = C0IQ1.LIZ;
            dataLoaderHelper.getClass();
            if (!TextUtils.isEmpty(str) && i2 >= 1) {
                if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("[preload] move preload  mediaList ,fromPosition = ");
                    sb.append(i);
                    sb.append("toPosition = ");
                    sb.append(i2);
                    TTVideoEngineLog.i("DataLoaderHelper", StringBuilderCache.release(sb));
                }
                if (dataLoaderHelper.LJJIL != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(dataLoaderHelper);
                    arrayList.add(str);
                    arrayList.add(Integer.valueOf(i));
                    arrayList.add(Integer.valueOf(i2));
                    dataLoaderHelper.LJJIL.LIZ(118, arrayList);
                    return;
                }
                C0IOV.LIZ.LJIIIZ().moveMedia(str, i, i2);
            }
        }
    }

    public static void removePreloadMedia(String str, int i, int i2) {
        if (!TextUtils.isEmpty(str) && i >= 0 && i2 >= 1) {
            int i3 = DataLoaderHelper.LJJLIL;
            DataLoaderHelper dataLoaderHelper = C0IQ1.LIZ;
            dataLoaderHelper.getClass();
            if (!TextUtils.isEmpty(str)) {
                if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("[preload] remove preload  mediaList ,startPosition = ");
                    sb.append(i);
                    sb.append(",count = ");
                    sb.append(i2);
                    sb.append("sceneId = ");
                    sb.append(str);
                    TTVideoEngineLog.i("DataLoaderHelper", StringBuilderCache.release(sb));
                }
                if (dataLoaderHelper.LJJIL != null) {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(dataLoaderHelper);
                    arrayList.add(str);
                    arrayList.add(Integer.valueOf(i));
                    arrayList.add(Integer.valueOf(i2));
                    dataLoaderHelper.LJJIL.LIZ(117, arrayList);
                    return;
                }
                C0IOV.LIZ.LJIIIZ().removeMedia(str, i, i2);
            }
        }
    }

    @Override // X.InterfaceC2178721A8l
    public void setSRInitConfig(int i, String str, String str2, String str3) {
        this.mVideoEngine.setSRInitConfig(i, str, str2, str3);
    }

    public static void addTask(String[] strArr, String str, long j, String str2) {
        int i = DataLoaderHelper.LJJLIL;
        C0IQ1.LIZ.LJJIFFI(strArr, str, j, str2);
    }

    public static InterfaceC2178721A8l createEngine(Context context, int i, Map map, TTVideoEngine tTVideoEngine) {
        if (PlayerSettingCenter.getUseTTVideoEngineV2()) {
            return new C468760IJr(context, i, map, tTVideoEngine);
        }
        return new TTVideoEngineImpl(context, i, map, tTVideoEngine);
    }

    public static long getMissReason(int i, String str, String str2, String str3) {
        AVMDLDataLoaderConfigure aVMDLDataLoaderConfigure;
        int i2 = DataLoaderHelper.LJJLIL;
        DataLoaderHelper dataLoaderHelper = C0IQ1.LIZ;
        dataLoaderHelper.LJJIFFI.LIZJ(1);
        long j = 0;
        try {
            if (dataLoaderHelper.LJIIIZ != null && ((aVMDLDataLoaderConfigure = dataLoaderHelper.LJIIJ) == null || aVMDLDataLoaderConfigure.mEnableMissReason != 0)) {
                if (i == 0) {
                    str = TTHelper.LJIIZILJ(dataLoaderHelper.LJIIL, str);
                } else if (i == 1) {
                }
                if (str != null) {
                    if (dataLoaderHelper.LJIIJ.mEnableUseGroupId > 0 && !TextUtils.isEmpty(str3)) {
                        str2 = str3;
                    }
                    long missReason = dataLoaderHelper.LJIIIZ.getMissReason(str, str2);
                    if (missReason > 0) {
                        j = missReason;
                    }
                }
            }
        } finally {
            try {
                return j;
            } finally {
            }
        }
        return j;
    }

    public static void startSpeedPredictor(int i, int i2, int i3, int i4) {
        if (C2178741A8n.LJ != null) {
            return;
        }
        sNetSpeedAbrPredictType = i;
        sIsReportTestSpeedInfo = i3;
        sReportSpeedInfoMaxWindowSize = i4;
        if (sABRSpeedPredictInputType == 0) {
            sABRSpeedPredictInputType = 1;
        }
        if (i2 > 0) {
            sTestSpeedInterval = i2;
            sTestSpeedSampleInterval = i2;
        }
        if (TTVideoEngineLog.disableStringBuilderOptimize()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[ABR] abrSpeedPredictUpdateIntervalMs:");
            sb.append(i2);
            TTVideoEngineLog.d("TTVideoEngine", StringBuilderCache.release(sb));
        }
        if (C2178741A8n.LJ == null) {
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                TTVideoEngineLog.d("TTVideoEngine", String.format(Locale.US, "[ABR] start speed predictor, type:%d，intervalMs:%d", Integer.valueOf(i), Integer.valueOf(i2)));
            }
            C2178741A8n.LJ = new DefaultSpeedPredictor(i);
        }
    }

    /* JADX WARN: Type inference failed for: r4v0, types: [X.0INF] */
    public static Resolution findBestResolution(IVideoModel iVideoModel, Resolution resolution, int i, C0IMB c0imb) {
        double predictSpeed;
        Resolution resolutionLIZ = C0INO.LIZ(iVideoModel, resolution);
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        if (iVideoModel != null && resolutionLIZ != null) {
                            if (iVideoModel instanceof VideoModel) {
                                ((VideoModel) iVideoModel).setVideoRefStr(245, "{\"select_resolution\":[\"net_target_bitrate\"]}");
                            }
                            List<VideoInfo> videoInfoList = iVideoModel.getVideoInfoList();
                            if (videoInfoList != null && videoInfoList.size() != 0) {
                                C0IT3.LIZ().getClass();
                                double d = C0IT3.LIZJ;
                                if (d > 0.0d) {
                                    double d2 = 3.4028234663852886E38d;
                                    for (VideoInfo videoInfo : videoInfoList) {
                                        if (videoInfo != null) {
                                            double d3 = videoInfo.mBitrate;
                                            if (d3 <= d) {
                                                double d4 = d - d3;
                                                if (d4 < d2) {
                                                    resolutionLIZ = videoInfo.getResolution();
                                                    d2 = d4;
                                                }
                                            }
                                        }
                                    }
                                    return resolutionLIZ;
                                }
                                return resolutionLIZ;
                            }
                            return resolutionLIZ;
                        }
                        return Resolution.Standard;
                    }
                    return resolutionLIZ;
                }
                ISpeedPredictor iSpeedPredictor = C2178741A8n.LIZLLL;
                if (iSpeedPredictor != null) {
                    predictSpeed = (iSpeedPredictor.getPredictSpeed() / 8.0f) / 1024.0f;
                } else {
                    predictSpeed = -1.0d;
                }
                if (iVideoModel != null && resolutionLIZ != null && c0imb != null) {
                    ?? r4 = new Object() { // from class: X.0INF
                        public Shift[] LIZ;

                        public static C0IM3 LIZ(C0ING c0ing) throws BitrateNotMatchException {
                            if (c0ing != null) {
                                ArrayList arrayList = new ArrayList();
                                if (!arrayList.isEmpty()) {
                                    C0IM3 c0im3 = null;
                                    if (c0ing.LIZIZ) {
                                        double d5 = c0ing.LIZ;
                                        Iterator it = arrayList.iterator();
                                        while (it.hasNext()) {
                                            C0IM3 c0im32 = (C0IM3) it.next();
                                            if (c0im3 != null) {
                                                if (c0im3.getValueInt(3) > d5) {
                                                    if (c0im32.getValueInt(3) < c0im3.getValueInt(3)) {
                                                    }
                                                } else if (d5 < c0im32.getValueInt(3) || c0im32.getValueInt(3) < c0im3.getValueInt(3)) {
                                                }
                                            }
                                            c0im3 = c0im32;
                                        }
                                    } else {
                                        double d6 = c0ing.LIZ;
                                        Iterator it2 = arrayList.iterator();
                                        while (it2.hasNext()) {
                                            C0IM3 c0im33 = (C0IM3) it2.next();
                                            if (c0im3 == null || Math.abs(c0im33.getValueInt(3) - d6) < Math.abs(c0im3.getValueInt(3) - d6)) {
                                                c0im3 = c0im33;
                                            }
                                        }
                                    }
                                    return c0im3;
                                }
                                throw new BitrateNotMatchException(5, "Intersection bitrate list is empty.");
                            }
                            throw new BitrateNotMatchException(6, "gear config is null");
                        }

                        public final C0INH LIZIZ(IVideoModel iVideoModel2, Map<Integer, Object> map) throws NumberFormatException {
                            Shift[] shiftArr;
                            VideoInfo videoInfoLIZ;
                            if (iVideoModel2 == null) {
                                new Error("kTTVideoSelector", -7999, "null video model");
                                return new C0INH();
                            }
                            C0IOS c0ios = C0IOV.LIZ;
                            int i2 = 0;
                            C0ING c0ing = null;
                            videoInfo = null;
                            VideoInfo videoInfo2 = null;
                            c0ing = null;
                            c0ing = null;
                            c0ing = null;
                            c0ing = null;
                            if (c0ios.LJIILL(804) != 0) {
                                if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                                    TTVideoEngineLog.i("Selector", "[GearStrategy] SpeedShiftSelector native select enabled");
                                }
                                HashMap map2 = new HashMap();
                                C0IL2 c0il2 = new C0IL2();
                                c0il2.LIZJ = iVideoModel2;
                                c0il2.LIZ = new IGearStrategyListener() { // from class: X.0INB
                                    @Override // com.ss.ttvideoengine.selector.strategy.IGearStrategyListener
                                    public final void LIZIZ(IVideoModel iVideoModel3, Map<String, String> map3, int i3, Object obj) {
                                    }

                                    @Override // com.ss.ttvideoengine.selector.strategy.IGearStrategyListener
                                    public final /* synthetic */ Map selectBitrate(IVideoModel iVideoModel3, Map map3, int i3) {
                                        return IGearStrategyListener.CC.$default$selectBitrate(this, iVideoModel3, map3, i3);
                                    }

                                    @Override // com.ss.ttvideoengine.selector.strategy.IGearStrategyListener
                                    public final void LIZ(IVideoModel iVideoModel3, Map<String, String> map3, int i3, Object obj) {
                                        ((Map) obj).putAll(map3);
                                    }
                                };
                                c0il2.LIZIZ = map2;
                                Map<String, Integer> mapLJIJJ = c0ios.LJIJJ(iVideoModel2, 1, map2, c0il2);
                                String str = (String) map2.get("error_desc");
                                if (str != null && !str.isEmpty()) {
                                    try {
                                        i2 = Integer.parseInt((String) map2.get("error_code"));
                                    } catch (Exception e) {
                                        CatcherTrace.reportThrowable(e, "c.s.tt.sel.shi1.spe4", "sel", "java/lang/Exception", ProfileManager.VERSION);
                                    }
                                    new Error("kTTVideoSelector", i2, str);
                                    return new C0INH();
                                }
                                if (mapLJIJJ != null) {
                                    int iIntValue = mapLJIJJ.get(UGCMonitor.TYPE_VIDEO).intValue();
                                    try {
                                        Double.parseDouble((String) map2.get("video_calc_bitrate"));
                                    } catch (Exception e2) {
                                        CatcherTrace.reportThrowable(e2, "c.s.tt.sel.shi1.spe4", "sel", "java/lang/Exception", ProfileManager.VERSION);
                                    }
                                    List<VideoInfo> videoInfoList2 = iVideoModel2.getVideoInfoList();
                                    if (iIntValue > 0 && videoInfoList2 != null) {
                                        new HashMap();
                                        for (VideoInfo videoInfo3 : videoInfoList2) {
                                            if (videoInfo3 != null && videoInfo3.getMediatype() != VideoRef.TYPE_AUDIO && videoInfo3.getResolution() != null && videoInfo3.getValueInt(3) == iIntValue) {
                                                videoInfo2 = videoInfo3;
                                                break;
                                            }
                                        }
                                        new Error("kTTVideoSelector", -7999, "null video info fit bitrate");
                                    } else {
                                        new Error("kTTVideoSelector", -7999, "null video info fit bitrate");
                                    }
                                } else {
                                    new Error("kTTVideoSelector", -7997, "native select result null");
                                }
                                return new C0INH(videoInfo2);
                            }
                            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                                TTVideoEngineLog.i("Selector", "[GearStrategy] SpeedShiftSelector native select disabled");
                            }
                            List<VideoInfo> videoInfoList3 = iVideoModel2.getVideoInfoList();
                            if (videoInfoList3 != null && !videoInfoList3.isEmpty()) {
                                Object obj = ((HashMap) map).get(1);
                                if (obj != null) {
                                    try {
                                        double dDoubleValue = ((Double) obj).doubleValue();
                                        if (dDoubleValue > 0.0d && (shiftArr = this.LIZ) != null) {
                                            double d5 = Double.MAX_VALUE;
                                            Shift shift = null;
                                            for (Shift shift2 : shiftArr) {
                                                double dAbs = Math.abs(shift2.getMedianThreshold() - dDoubleValue);
                                                if (dAbs < d5) {
                                                    shift = shift2;
                                                    d5 = dAbs;
                                                }
                                            }
                                            if (shift != null) {
                                                c0ing = new C0ING(shift.mRate, false);
                                            }
                                        }
                                    } catch (ClassCastException e3) {
                                        CatcherTrace.reportThrowable(e3, "c.s.tt.sel.shi1.spe4", "sel", "java/lang/ClassCastException", ProfileManager.VERSION);
                                        TTVideoEngineLog.e("Selector", e3.getMessage());
                                    }
                                }
                                try {
                                    videoInfoLIZ = LIZ(c0ing);
                                } catch (BitrateNotMatchException e4) {
                                    CatcherTrace.reportThrowable(e4, "c.s.tt.sel.shi1.spe4", "sel", "com/ss/ttvideoengine/selector/shift/BitrateNotMatchException", ProfileManager.VERSION);
                                    new Error("kTTVideoSelector", -7998, e4.getMessage());
                                }
                                if (videoInfoLIZ == null) {
                                    videoInfoLIZ = videoInfoList3.get(0);
                                }
                                return new C0INH(videoInfoLIZ);
                            }
                            new Error("kTTVideoSelector", -7999, "bitrate list is empty...");
                            return new C0INH();
                        }
                    };
                    C0INI c0ini = new C0INI();
                    c0ini.LIZ = predictSpeed;
                    HashMap map = new HashMap();
                    map.put(1, Double.valueOf(c0ini.LIZ));
                    C0IM3 c0im3 = r4.LIZIZ(iVideoModel, map).LIZ;
                    if (c0im3 != null) {
                        return c0im3.getResolution();
                    }
                    return resolutionLIZ;
                }
                return resolutionLIZ;
            }
            return C0INO.LIZLLL(iVideoModel, resolutionLIZ);
        }
        return C0INO.LIZJ(iVideoModel, resolutionLIZ);
    }

    public static void insertPreloadMedia(String str, int i, int i2, List<C20052913Rk> list) {
        if (TextUtils.isEmpty(str) || i < 0 || list == null || list.isEmpty() || i2 != list.size()) {
            return;
        }
        int i3 = DataLoaderHelper.LJJLIL;
        DataLoaderHelper dataLoaderHelper = C0IQ1.LIZ;
        dataLoaderHelper.getClass();
        if (!TextUtils.isEmpty(str) && !list.isEmpty() && i2 == list.size()) {
            if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("[preload] insert preload  mediaList ,size = ");
                sb.append(list.size());
                sb.append("sceneId = ");
                sb.append(str);
                TTVideoEngineLog.i("DataLoaderHelper", StringBuilderCache.release(sb));
            }
            for (int i4 = 0; i4 < list.size(); i4++) {
                C20052913Rk c20052913Rk = list.get(i4);
                c20052913Rk.LIZLLL = str;
                if (!(c20052913Rk instanceof C13SM)) {
                    if (c20052913Rk instanceof C20052813Rj) {
                        if (dataLoaderHelper.LJJIL != null) {
                            dataLoaderHelper.LJJLIIIJL.countDown();
                            ArrayList arrayList = new ArrayList();
                            arrayList.add(dataLoaderHelper);
                            arrayList.add(c20052913Rk);
                            arrayList.add(str);
                            arrayList.add(Integer.valueOf(i + i4));
                            dataLoaderHelper.LJJIL.LIZ(119, arrayList);
                        } else {
                            dataLoaderHelper.LJII((C20052813Rj) c20052913Rk, str, i + i4);
                        }
                    } else if (TTVideoEngineLog.disableStringBuilderOptimize()) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("[preload] insert preload  mediaList ,size = ");
                        sb2.append(list.size());
                        sb2.append("sceneId = ");
                        sb2.append(str);
                        TTVideoEngineLog.i("DataLoaderHelper", StringBuilderCache.release(sb2));
                    }
                }
            }
        }
    }

    public static void addTask(VideoModel videoModel, Resolution resolution, Map<Integer, String> map, long j) {
        int i = DataLoaderHelper.LJJLIL;
        DataLoaderHelper dataLoaderHelper = C0IQ1.LIZ;
        dataLoaderHelper.getClass();
        PreloaderVideoModelItem preloaderVideoModelItem = new PreloaderVideoModelItem(videoModel, resolution, j, (InterfaceC20052613Rh) null);
        preloaderVideoModelItem.mParams = map;
        dataLoaderHelper.LJJI(preloaderVideoModelItem);
    }

    public static void addTask(String str, String str2, long j, String str3) {
        int i = DataLoaderHelper.LJJLIL;
        DataLoaderHelper dataLoaderHelper = C0IQ1.LIZ;
        dataLoaderHelper.getClass();
        if (TextUtils.isEmpty(str)) {
            TTVideoEngineLog.e("DataLoaderHelper", "url invalid.");
        } else {
            dataLoaderHelper.LJJIFFI(new String[]{str}, str2, j, str3);
        }
    }

    public static void addTask(String str, String str2, String[] strArr, long j) {
        int i = DataLoaderHelper.LJJLIL;
        DataLoaderHelper dataLoaderHelper = C0IQ1.LIZ;
        dataLoaderHelper.getClass();
        if (strArr != null && strArr.length != 0) {
            dataLoaderHelper.LJJ(new PreloaderURLItem(str, str2, j, strArr));
        } else {
            TTVideoEngineLog.e("DataLoaderHelper", "urls invalid.");
        }
    }

    public static String proxyUrl(String str, String str2, String[] strArr, Resolution resolution, String str3) {
        int i = DataLoaderHelper.LJJLIL;
        return C0IQ1.LIZ.LJIILL(str, str2, 0L, strArr, resolution, str3, null, null, null, false, false, null, -1);
    }

    public static int writeDataToFile(String str, long j, long j2, int i, byte[] bArr) {
        int i2 = DataLoaderHelper.LJJLIL;
        DataLoaderHelper dataLoaderHelper = C0IQ1.LIZ;
        if (dataLoaderHelper.LIZJ != 0) {
            TTVideoEngineLog.e("DataLoaderHelper", "not start");
            return -1;
        }
        int iWriteDataToFile = 0;
        if (dataLoaderHelper.LJJIFFI.LIZLLL()) {
            if (dataLoaderHelper.LJIIIZ != null) {
                TTVideoEngineLog.d("DataLoaderHelper", "start write");
                iWriteDataToFile = dataLoaderHelper.LJIIIZ.writeDataToFile(str, j, j2, i, bArr);
                TTVideoEngineLog.d("DataLoaderHelper", "end write");
            }
            dataLoaderHelper.LJJIFFI.LJFF(1);
        }
        if (!TTVideoEngineLog.disableStringBuilderOptimize()) {
            return iWriteDataToFile;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("write data to file ret:");
        sb.append(iWriteDataToFile);
        TTVideoEngineLog.d("DataLoaderHelper", StringBuilderCache.release(sb));
        return iWriteDataToFile;
    }

    public static void addTask(String str, String str2, VideoModel videoModel, Resolution resolution, long j) {
        int i = DataLoaderHelper.LJJLIL;
        DataLoaderHelper dataLoaderHelper = C0IQ1.LIZ;
        dataLoaderHelper.getClass();
        dataLoaderHelper.LJJI(new PreloaderVideoModelItem(videoModel, resolution, j, (InterfaceC20052613Rh) null));
    }

    public static String proxyUrl(String str, String str2, String[] strArr, Resolution resolution, String str3, String str4) {
        int i = DataLoaderHelper.LJJLIL;
        return C0IQ1.LIZ.LJJL(str, str2, strArr, resolution, str3, str4);
    }

    @Override // X.InterfaceC2178721A8l
    public void setSRInitConfig(int i, String str, String str2, String str3, int i2, int i3, int i4) {
        this.mVideoEngine.setSRInitConfig(i, str, str2, str3, i2, i3, i4);
    }
}
