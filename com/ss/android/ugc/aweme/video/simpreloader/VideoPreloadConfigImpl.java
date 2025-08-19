package com.ss.android.ugc.aweme.video.simpreloader;

import X.C011J;
import X.C01VX;
import X.C13OG;
import X.C13OM;
import X.C13OX;
import X.C13Q1;
import X.C13RT;
import X.C13UY;
import X.C13V6;
import X.C13V7;
import X.C20058113Tk;
import X.C20063513Vm;
import X.C20124313hu;
import X.C454710Hla;
import X.C687002fR;
import X.InterfaceC20052013Rb;
import X.InterfaceC20052513Rg;
import X.InterfaceC20054113Rw;
import X.InterfaceC20060113Ue;
import X.InterfaceC20062213Uz;
import X.InterfaceC454720Hlb;
import X.InterfaceC702602hx;
import android.content.Context;
import android.text.TextUtils;
import bytekn.foundation.logger.Log;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.aweme.plugin.service.IPluginService;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ttnet.TTNetInit;
import com.ss.android.common.applog.AppLog;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.music.service.IMusicService;
import com.ss.android.ugc.aweme.player.PlayerHelper;
import com.ss.android.ugc.aweme.player.ab.PlayerTypeAbConfig;
import com.ss.android.ugc.aweme.player.ab.abs.BufferPreloadStrategyConfigExp;
import com.ss.android.ugc.aweme.player.ab.abs.EnableOneSurfaceViewPhase1PagesExp;
import com.ss.android.ugc.aweme.player.ab.abs.EnableSurfaceViewExp;
import com.ss.android.ugc.aweme.player.sdk.api.INetClient;
import com.ss.android.ugc.aweme.player.sdk.api.ISensitiveSceneTransmitter;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.simkit.config.SimPreloaderConfig;
import com.ss.android.ugc.aweme.video.VideoBitRateABManager;
import com.ss.android.ugc.aweme.video.config.SimPlayerConfigCenter;
import com.ss.android.ugc.aweme.video.preload.CacheHelper;
import com.ss.android.ugc.aweme.video.preload.api.IPreloaderExperiment;
import com.ss.android.ugc.aweme.video.simpreloader.VideoPreloadConfigImpl;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;
import com.ss.android.ugc.playerkit.utils.ThreadUtil;
import com.ss.android.ugc.playerkit.videoview.VideoSurfaceHolderImpl;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public class VideoPreloadConfigImpl extends SimPreloaderConfig {
    public static /* synthetic */ Integer lambda$getMLServiceSpeedModel$0(int i) {
        return null;
    }

    public static /* synthetic */ int lambda$getMusicService$1() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.simkit.config.SimPreloaderConfig, com.ss.android.ugc.aweme.video.preload.IVideoPreloadConfig
    public int getBitrateQuality() {
        return C13OX.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.simkit.config.SimPreloaderConfig, com.ss.android.ugc.aweme.video.preload.IVideoPreloadConfig
    public InterfaceC454720Hlb getQOSSpeedUpService() {
        return C454710Hla.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadConfig
    public InterfaceC20052013Rb getAppLog() {
        return new InterfaceC20052013Rb() { // from class: X.13Tf
            @Override // X.InterfaceC20052013Rb
            public final String getCurrentSessionId() {
                return AppLog.getCurrentSessionId();
            }

            @Override // X.InterfaceC20052013Rb
            public final String getServerDeviceId() {
                return AppLog.getServerDeviceId();
            }

            @Override // X.InterfaceC20052013Rb
            public final void recordMiscLog(Context context, String str, JSONObject jSONObject) {
                AppLog.recordMiscLog(context, str, jSONObject);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadConfig
    public InterfaceC20062213Uz getCacheHelper() {
        return new InterfaceC20062213Uz() { // from class: X.13Nd
            @Override // X.InterfaceC20062213Uz
            public final boolean isEnabled() {
                return CacheHelper.LIZ;
            }

            @Override // X.InterfaceC20062213Uz
            public final boolean LIZ(String str) {
                return CacheHelper.LIZIZ(str);
            }

            @Override // X.InterfaceC20062213Uz
            public final String LIZIZ(String str) {
                return CacheHelper.LIZ(str);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadConfig
    public IPreloaderExperiment getExperiment() {
        return new PreloaderExperiment();
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadConfig
    public C13UY getMLServiceSpeedModel() {
        return new C13UY() { // from class: X.13Tg
            @Override // X.C13UY
            public final Integer getRefreshInterval() {
                return VideoPreloadConfigImpl.lambda$getMLServiceSpeedModel$0(LivePhotoEditExperiments.DEFAULT);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadConfig
    public INetClient getNetClient() {
        return C20063513Vm.LJII();
    }

    @Override // com.ss.android.ugc.aweme.simkit.config.SimPreloaderConfig, com.ss.android.ugc.aweme.video.preload.IVideoPreloadConfig
    public int getNetworkType() {
        return TTNetInit.getEffectiveConnectionType();
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadConfig
    public InterfaceC20060113Ue getPlayerCommonParamManager() {
        return new InterfaceC20060113Ue() { // from class: X.02hs
            @Override // X.InterfaceC20060113Ue
            public final boolean LIZ() {
                PlayerHelper.LIZ.getClass();
                return ((Boolean) PlayerHelper.LIZIZ.getValue()).booleanValue();
            }

            @Override // X.InterfaceC20060113Ue
            public final boolean LIZJ() {
                PlayerHelper.LIZ.getClass();
                return ((Boolean) PlayerHelper.LIZJ.getValue()).booleanValue();
            }

            @Override // X.InterfaceC20060113Ue
            public final JSONObject LIZIZ(JSONObject jSONObject) {
                return C702002hr.LIZ(jSONObject);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadConfig
    public InterfaceC20054113Rw getPlayerEventReportService() {
        return new PlayEventReportServiceImpl();
    }

    @Override // com.ss.android.ugc.aweme.simkit.config.SimPreloaderConfig, com.ss.android.ugc.aweme.video.preload.IVideoPreloadConfig
    public InterfaceC702602hx getPreloadStrategy() {
        return new InterfaceC702602hx() { // from class: X.02ht
            @Override // X.InterfaceC702602hx
            public final List<C702702hy> LIZIZ() {
                return C702302hu.LIZIZ();
            }

            @Override // X.InterfaceC702602hx
            public final int LIZ(int i, long j, long j2) {
                long duration;
                C01HC c01hc = (C01HC) BufferPreloadStrategyConfigExp.LIZ.getValue();
                if (c01hc == null) {
                    return C702302hu.LIZ(j, j2, i);
                }
                String uri = null;
                long duration2 = 0;
                if (c01hc.LIZIZ() == 1) {
                    if (j2 < j) {
                        SimVideoUrlModel simVideoUrlModelLJJII = ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).LJJII();
                        if (simVideoUrlModelLJJII != null) {
                            duration = (long) simVideoUrlModelLJJII.getDuration();
                        } else {
                            duration = 0;
                        }
                        C01HB c01hbLIZ = c01hc.LIZ(duration);
                        if (c01hbLIZ == null) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("configBasedPreload cannot find proper buffer threshold duration ");
                            sb.append(duration);
                            sb.append(" id ");
                            SimVideoUrlModel simVideoUrlModelLJJII2 = ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).LJJII();
                            if (simVideoUrlModelLJJII2 != null) {
                                uri = simVideoUrlModelLJJII2.getUri();
                            }
                            sb.append(uri);
                            StringBuilderCache.release(sb);
                            return 0;
                        }
                        long jLJFF = c01hbLIZ.LJFF();
                        long jLJ = c01hbLIZ.LJ();
                        if (j2 <= 0 || j <= 0) {
                            return 0;
                        }
                        long j3 = (duration * j2) / j;
                        if (j3 >= c01hbLIZ.LIZLLL() + jLJ) {
                            jLJ += c01hbLIZ.LIZLLL();
                        } else if (j3 >= jLJ - c01hbLIZ.LIZLLL()) {
                            jLJ = j3 + c01hbLIZ.LIZLLL();
                        }
                        long currentPosition = j3 - ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getCurrentPosition();
                        if (currentPosition <= jLJ) {
                            if (currentPosition < jLJFF) {
                                return -1;
                            }
                            return 0;
                        }
                        return 1;
                    }
                    return 1;
                }
                if (c01hc.LIZIZ() == 2) {
                    if (j2 >= j) {
                        return 1;
                    }
                    SimVideoUrlModel simVideoUrlModelLJJII3 = ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).LJJII();
                    if (simVideoUrlModelLJJII3 != null) {
                        duration2 = (long) simVideoUrlModelLJJII3.getDuration();
                    }
                    C01HB c01hbLIZ2 = c01hc.LIZ(duration2);
                    if (c01hbLIZ2 == null) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("netSpeedBasedPreload cannot find proper config duration ");
                        sb2.append(duration2);
                        sb2.append(" id ");
                        SimVideoUrlModel simVideoUrlModelLJJII4 = ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).LJJII();
                        if (simVideoUrlModelLJJII4 != null) {
                            uri = simVideoUrlModelLJJII4.getUri();
                        }
                        sb2.append(uri);
                        StringBuilderCache.release(sb2);
                        return 0;
                    }
                    long currentPosition2 = ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getCurrentPosition();
                    float fLIZIZ = c01hbLIZ2.LIZIZ();
                    if (C01VX.LIZ().getSpeedInKBps() <= 0) {
                        return 0;
                    }
                    if (duration2 - currentPosition2 <= ((j - j2) / r0) * fLIZIZ) {
                        return -1;
                    }
                    return 1;
                }
                return C702302hu.LIZ(j, j2, i);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.simkit.config.SimPreloaderConfig, com.ss.android.ugc.aweme.video.preload.IVideoPreloadConfig
    public ISensitiveSceneTransmitter getSensitiveSceneTransmitter() {
        return new C20124313hu();
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadConfig
    public C13RT getSpeedManager() {
        return new C13Q1();
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadConfig
    public C13V7 getStorageManager() {
        return new C13V7() { // from class: X.13Tj
            @Override // X.C13V7
            public final void LIZ() {
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadConfig
    public InterfaceC20052513Rg getVideoCachePlugin() {
        return new InterfaceC20052513Rg() { // from class: X.13W3
            @Override // X.InterfaceC20052513Rg
            public final boolean LIZIZ() {
                C13W7.LIZ.getClass();
                return C13W7.LIZIZ;
            }

            @Override // X.InterfaceC20052513Rg
            public final boolean LIZ(final String soName) {
                C13W7 c13w7 = C13W7.LIZ;
                Intrinsics.checkNotNullParameter(soName, "soName");
                Log log = Log.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("loadlib so name = ");
                sb.append(soName);
                sb.append(' ');
                log.d("VideoCachePluginUtils", StringBuilderCache.release(sb));
                if (PlayerSettingCenter.getRepeatLoadSoOpt() && Intrinsics.areEqual(((ConcurrentHashMap) C13W7.LIZJ).get(soName), Boolean.TRUE)) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(soName);
                    sb2.append(" so has been loaded!!!");
                    log.d("VideoCachePluginUtils", StringBuilderCache.release(sb2));
                    return true;
                }
                boolean zLoadLibrary = false;
                if (StringsKt__StringsJVMKt.startsWith$default(soName, "avmdlp2p", false, 2, null) && PlayerSettingCenter.getLoadP2PSoOpt()) {
                    ThreadUtil.LIZ().postDelayed(new Runnable() { // from class: X.13W4
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C13W7 c13w72 = C13W7.LIZ;
                            String str = soName;
                            c13w72.getClass();
                            C13W7.LIZ(str);
                        }
                    }, PlayerSettingCenter.getDelayLoadP2PLib());
                    return false;
                }
                IPluginService iPluginService = C13W7.LJ;
                if (iPluginService != null) {
                    zLoadLibrary = iPluginService.loadLibrary("com.ss.android.ugc.aweme.videocache_v2", soName);
                }
                ((ConcurrentHashMap) C13W7.LIZJ).put(soName, Boolean.valueOf(zLoadLibrary));
                return zLoadLibrary;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadConfig
    public boolean isPreloadV3Enabled() {
        return C20058113Tk.LJIIIZ();
    }

    @Override // com.ss.android.ugc.aweme.simkit.config.SimPreloaderConfig, com.ss.android.ugc.aweme.video.preload.IVideoPreloadConfig
    public String preloadConfigJsonInScene() {
        return C20058113Tk.LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.simkit.config.SimPreloaderConfig, com.ss.android.ugc.aweme.video.preload.IVideoPreloadConfig
    public boolean useSyncPreloadStyle() {
        boolean z = C011J.LIZ;
        return C011J.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadConfig
    public boolean isDashABREnabled() {
        PlayerTypeAbConfig playerTypeAbConfig = C20058113Tk.LIZ;
        return SimPlayerConfigCenter.instance().LIZ().isDashABREnabled();
    }

    @Override // com.ss.android.ugc.aweme.simkit.config.SimPreloaderConfig, com.ss.android.ugc.aweme.video.preload.IVideoPreloadConfig
    public boolean isPlayerPreferchCaption() {
        PlayerTypeAbConfig playerTypeAbConfig = C20058113Tk.LIZ;
        return SimPlayerConfigCenter.instance().LIZ().isPlayerPreferchCaption();
    }

    @Override // com.ss.android.ugc.aweme.simkit.config.SimPreloaderConfig, com.ss.android.ugc.aweme.video.preload.IVideoPreloadConfig
    public boolean isPlayerPreferchTtsAudio() {
        PlayerTypeAbConfig playerTypeAbConfig = C20058113Tk.LIZ;
        return SimPlayerConfigCenter.instance().LIZ().isPlayerPreferchTtsAudio();
    }

    @Override // com.ss.android.ugc.aweme.simkit.config.SimPreloaderConfig, com.ss.android.ugc.aweme.video.preload.IVideoPreloadConfig
    public float playerPreferchCaptionSize() {
        PlayerTypeAbConfig playerTypeAbConfig = C20058113Tk.LIZ;
        return SimPlayerConfigCenter.instance().LIZ().playerPreferchCaptionSize();
    }

    @Override // com.ss.android.ugc.aweme.simkit.config.SimPreloaderConfig, com.ss.android.ugc.aweme.video.preload.IVideoPreloadConfig
    public float playerPreferchTtsAudioSize() {
        PlayerTypeAbConfig playerTypeAbConfig = C20058113Tk.LIZ;
        return SimPlayerConfigCenter.instance().LIZ().playerPreferchTtsAudioSize();
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadConfig
    public boolean canPreload() {
        if (!AppMonitor.INSTANCE.isAppBackground() || ABManager.getInstance().getIntValue(true, "enable_preload_background", 31744, 1) == 1) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadConfig
    public C13V6 getMusicService() {
        final IMusicService iMusicService = (IMusicService) ServiceManagerExt.getOrNull(IMusicService.class);
        if (iMusicService == null) {
            return new C13V6() { // from class: X.13Ti
                @Override // X.C13V6
                public final int LJI() {
                    return VideoPreloadConfigImpl.lambda$getMusicService$1();
                }
            };
        }
        return new C13V6() { // from class: X.13Th
            @Override // X.C13V6
            public final int LJI() {
                return iMusicService.LJI();
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.simkit.config.SimPreloaderConfig, com.ss.android.ugc.aweme.video.preload.IVideoPreloadConfig
    public int getNetworkRttMs() {
        try {
            return TTNetInit.getNetworkQuality().LIZ;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vi.sim21.vid149", "gnetrttms", "java/lang/Exception", ProfileManager.VERSION);
            return -1;
        }
    }

    @Override // com.ss.android.ugc.aweme.simkit.config.SimPreloaderConfig, com.ss.android.ugc.aweme.video.preload.IVideoPreloadConfig
    public boolean isUseLastNetworkSpeed() {
        return C01VX.LIZ().getConfig().getCommonConfig().isUseLastNetworkSpeed();
    }

    @Override // com.ss.android.ugc.aweme.simkit.config.SimPreloaderConfig, com.ss.android.ugc.aweme.video.preload.IVideoPreloadConfig
    public Map<String, String> getRequestHeader(String str) {
        return C20063513Vm.LJI(str);
    }

    @Override // com.ss.android.ugc.aweme.simkit.config.SimPreloaderConfig, com.ss.android.ugc.aweme.video.preload.IVideoPreloadConfig
    public boolean enableSurfaceView(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if ((!EnableSurfaceViewExp.LIZ(str) && !EnableOneSurfaceViewPhase1PagesExp.LIZ(str)) || !VideoSurfaceHolderImpl.LJIILIIL()) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.video.preload.IVideoPreloadConfig
    public C13OG getProperBitrateForDash(SimVideoUrlModel simVideoUrlModel, C13OM c13om, boolean z, int i) {
        VideoBitRateABManager videoBitRateABManager = VideoBitRateABManager.f;
        videoBitRateABManager.getClass();
        if (C687002fR.LIZJ() && videoBitRateABManager.c) {
            return C01VX.LIZ().getBitrateManager().LIZ(simVideoUrlModel, c13om, z, ManualResolution.Manual_Auto, i);
        }
        return null;
    }
}
