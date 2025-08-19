package com.ss.android.ugc.aweme.video.simplayer;

import X.C01VX;
import X.C13OX;
import X.C13U1;
import X.C13UI;
import X.C13ZS;
import X.C20049013Px;
import X.C20053913Ru;
import X.C20058113Tk;
import X.C20059413Tx;
import X.C20099913dy;
import X.C20101313eC;
import X.C20101813eH;
import X.C334101Bg;
import X.C687002fR;
import X.InterfaceC20051613Qx;
import X.InterfaceC20099513du;
import Y.AObjectS131S0000000_40;
import Y.AObjectS44S0000000_40;
import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.jato.JatoXL;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ttnet.config.AppConfig;
import com.ss.android.common.applog.AppLog;
import com.ss.android.socialbase.downloader.constants.ListenerType;
import com.ss.android.socialbase.downloader.depend.AbsDownloadListener;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.awemeservice.api.IAwemeService;
import com.ss.android.ugc.aweme.download.component_api.AbsDownloadTask;
import com.ss.android.ugc.aweme.download.component_api.DownloadServiceManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.player.ab.PlayerTypeAbConfig;
import com.ss.android.ugc.aweme.player.sdk.v3.PlaySessionConfig;
import com.ss.android.ugc.aweme.simkit.config.SimPlayerConfig;
import com.ss.android.ugc.aweme.video.FileHelper;
import com.ss.android.ugc.aweme.video.config.SimPlayerConfigCenter;
import com.ss.android.ugc.playerkit.PlayerKitUtils;
import com.ss.android.ugc.playerkit.coldboot.Cbof;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.model.PlayerConfig;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideo;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.io.File;
import java.net.URI;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public class PlayerConfigImpl extends SimPlayerConfig {
    public String thumbCacheDirPath;

    @Override // com.ss.android.ugc.aweme.simkit.config.SimPlayerConfig, com.ss.android.ugc.aweme.video.config.ISimPlayerConfig
    public boolean perfEventEnabled() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.simkit.config.SimPlayerConfig, com.ss.android.ugc.aweme.video.config.ISimPlayerConfig
    public int getBitrateQuality() {
        return C13OX.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.video.config.ISimPlayerConfig
    public boolean isPluginApplied() {
        return C20101813eH.LIZ;
    }

    @Override // com.ss.android.ugc.aweme.video.config.ISimPlayerConfig
    public int getAverageSpeedInKBps() {
        return C20049013Px.LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.simkit.config.SimPlayerConfig, com.ss.android.ugc.aweme.video.config.ISimPlayerConfig
    public InterfaceC20051613Qx getBindCpuCore() {
        return new InterfaceC20051613Qx() { // from class: X.0iFj
            @Override // X.InterfaceC20051613Qx
            public final void bindBigCore() {
                try {
                    JatoXL.bindBigCore();
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.vi.sim1.PlayerConfigImpl$3", "bindBigCore", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }

            @Override // X.InterfaceC20051613Qx
            public final void resetCoreBind() {
                try {
                    JatoXL.resetCoreBind();
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.vi.sim1.PlayerConfigImpl$3", "resetCoreBind", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.simkit.config.SimPlayerConfig, com.ss.android.ugc.aweme.video.config.ISimPlayerConfig
    public InterfaceC20099513du surfaceOptimizer() {
        return new InterfaceC20099513du() { // from class: X.13eF
        };
    }

    @Override // com.ss.android.ugc.aweme.simkit.config.SimPlayerConfig, com.ss.android.ugc.aweme.video.config.ISimPlayerConfig
    public int getPlayerType() {
        return C334101Bg.LIZ.getValue().intValue();
    }

    @Override // com.ss.android.ugc.aweme.simkit.config.SimPlayerConfig, com.ss.android.ugc.aweme.video.config.ISimPlayerConfig
    public boolean isPlayerPreferchCaption() {
        PlayerTypeAbConfig playerTypeAbConfig = C20058113Tk.LIZ;
        return SimPlayerConfigCenter.instance().LIZ().isPlayerPreferchCaption();
    }

    @Override // com.ss.android.ugc.aweme.simkit.config.SimPlayerConfig, com.ss.android.ugc.aweme.video.config.ISimPlayerConfig
    public boolean enableByteVc1FailCheckCountPolicy() {
        if (ABManager.getInstance().getIntValue(true, "player_enable_bytevc1_fail_count_check_policy", 31744, 0) == 1) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.simkit.config.SimPlayerConfig, com.ss.android.ugc.aweme.video.config.ISimPlayerConfig
    public boolean enableForceUseH264CheckPolicy() {
        if (ABManager.getInstance().getIntValue(true, "player_enable_force_use_h264_check_policy", 31744, 0) == 1) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.simkit.config.SimPlayerConfig, com.ss.android.ugc.aweme.video.config.ISimPlayerConfig
    public boolean enableForceUseH264Global() {
        if (ABManager.getInstance().getIntValue(true, "player_enable_force_use_h264_global", 31744, 0) == 1) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.simkit.config.SimPlayerConfig, com.ss.android.ugc.aweme.video.config.ISimPlayerConfig
    public boolean ignoreExoReleaseState() {
        if (ABManager.getInstance().getIntValue(true, "player_exo_ignore_release_state", 31744, 0) == 1) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.simkit.config.SimPlayerConfig, com.ss.android.ugc.aweme.video.config.ISimPlayerConfig
    public boolean isUseLastNetworkSpeed() {
        return C01VX.LIZ().getConfig().getCommonConfig().isUseLastNetworkSpeed();
    }

    @Override // com.ss.android.ugc.aweme.simkit.config.SimPlayerConfig, com.ss.android.ugc.aweme.video.config.ISimPlayerConfig
    public boolean disableSleepResume(String str) {
        IAwemeService iAwemeServiceLJIJI = AwemeService.LJIJI();
        if (iAwemeServiceLJIJI != null && iAwemeServiceLJIJI.LJI(str) != null) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.video.config.ISimPlayerConfig
    public boolean isCache(SimVideoUrlModel simVideoUrlModel) {
        return C13U1.LIZ().isCache(simVideoUrlModel);
    }

    public static /* synthetic */ CallResult lambda$enableFileIoOpt$2(CallScope callScope) {
        callScope.on(2, new AObjectS44S0000000_40(6));
        return callScope.onDefault(new AObjectS44S0000000_40(7));
    }

    @Override // com.ss.android.ugc.aweme.simkit.config.SimPlayerConfig, com.ss.android.ugc.aweme.video.config.ISimPlayerConfig
    public String getThumbCacheDir(Context context) {
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir;
        String str;
        if (context == null) {
            return null;
        }
        if (PlayerSettingCenter.isThumbCacheDirOpt().booleanValue() && (str = this.thumbCacheDirPath) != null) {
            return str;
        }
        if (FileHelper.LJIILLIIL()) {
            fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir = FileHelper.getCacheDir(context);
        } else {
            fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(context);
        }
        File file = new File(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir, "cache/thumbs");
        if (!file.exists()) {
            file.mkdirs();
        }
        String absolutePath = file.getAbsolutePath();
        this.thumbCacheDirPath = absolutePath;
        return absolutePath;
    }

    @Override // com.ss.android.ugc.aweme.video.config.ISimPlayerConfig
    public boolean isHttpsVideoUrlModel(SimVideoUrlModel simVideoUrlModel) {
        List<String> urlList;
        if (simVideoUrlModel != null && (urlList = simVideoUrlModel.getUrlList()) != null && urlList.size() > 0) {
            Iterator<String> it = urlList.iterator();
            while (it.hasNext()) {
                if (!isCookieSharedUrl(C20059413Tx.LIZ, it.next())) {
                }
            }
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.simkit.config.SimPlayerConfig, com.ss.android.ugc.aweme.video.config.ISimPlayerConfig
    public boolean enableFileIoOpt(String str) {
        boolean z;
        Aweme awemeById;
        if (((Boolean) AwemePaasTargetUtilsKt.call(new AObjectS131S0000000_40(2))).booleanValue()) {
            return false;
        }
        ArrayList<Runnable> arrayList = Cbof.LIZ;
        if (PlayerSettingCenter.INSTANCE.getCOLD_BOOT_VIDEO_FILE_IO_OPT_DEGRADE() && !Cbof.LJI) {
            return false;
        }
        IAwemeService iAwemeServiceLJIJI = AwemeService.LJIJI();
        if (iAwemeServiceLJIJI != null && (awemeById = iAwemeServiceLJIJI.getAwemeById(str)) != null) {
            z = !awemeById.isAd();
        } else {
            z = false;
        }
        if (C01VX.LIZ().getSpeedInKBps() < ABManager.getInstance().getIntValue(true, "player_mdl_file_io_net_speed_threshold_exp", 31744, 0)) {
            return false;
        }
        return z;
    }

    @Override // com.ss.android.ugc.aweme.video.config.ISimPlayerConfig
    public PlaySessionConfig getISimPlayerPlaySessionConfig(boolean z) {
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        PlaySessionConfig playSessionConfig = new PlaySessionConfig();
        playSessionConfig.LIZ = z;
        if (PlayerSettingCenter.INSTANCE.getSESSION_REUSE_MTK_APPLY_RESTRICT()) {
            if (C20058113Tk.LJII()) {
                if (C20058113Tk.LJIIIIZZ()) {
                    C20099913dy.LIZIZ(playSessionConfig);
                }
            } else {
                C20099913dy.LIZ(playSessionConfig);
            }
        } else if (C20058113Tk.LJIIIIZZ() && C20058113Tk.LJII()) {
            C20099913dy.LIZIZ(playSessionConfig);
        } else {
            C20099913dy.LIZ(playSessionConfig);
        }
        boolean z6 = true;
        if (ABManager.getInstance().getIntValue(true, "player_v3_session_reuse_codec_type_enable", 31744, 0) != 1) {
            z2 = false;
        } else {
            z2 = true;
        }
        playSessionConfig.LIZJ = z2;
        if (ABManager.getInstance().getIntValue(true, "player_v3_single_reuse_h264_enable", 31744, 0) == 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        playSessionConfig.LJIIIIZZ = z3;
        if (playSessionConfig.LJI && ABManager.getInstance().getIntValue(true, "player_v3_prerender_session_reuse_dash_enable", 31744, 1) == 1) {
            z4 = true;
        } else {
            z4 = false;
        }
        playSessionConfig.LJII = z4;
        if (C20058113Tk.LJI() && ABManager.getInstance().getIntValue(true, "player_v3_session_reuse_image_enable", 31744, 0) == 1) {
            z5 = true;
        } else {
            z5 = false;
        }
        playSessionConfig.LJIIIZ = z5;
        if (ABManager.getInstance().getIntValue(true, "player_v3_session_reuse_refactor_enable", 31744, 0) != 1) {
            z6 = false;
        }
        playSessionConfig.LJIIJ = z6;
        if (C687002fR.LIZ()) {
            C13UI.LIZJ("SimPlayerBuilder", "PlayerManager con singleThreadMode:" + playSessionConfig.LIZ + ", maxPoolSize:" + playSessionConfig.LIZLLL + ", corePoolSize:" + playSessionConfig.LJ + ", enableSessionPool:" + playSessionConfig.LIZIZ + ", sessionPoolSize:" + playSessionConfig.LJFF + ", enableSameCodecSessionReuse:" + playSessionConfig.LIZJ + ", enableReuseForAudioOnly:" + playSessionConfig.LJIIIZ + ", enablePrerenderSessionReuse4Dash:" + playSessionConfig.LJII + ", enableH264SingleSessionReuse:" + playSessionConfig.LJIIIIZZ + ", enableSessionReuseRefactor:" + playSessionConfig.LJIIJ);
        }
        return playSessionConfig;
    }

    @Override // com.ss.android.ugc.aweme.simkit.config.SimPlayerConfig, com.ss.android.ugc.aweme.video.config.ISimPlayerConfig
    public boolean isCacheAboveOrComplete(SimVideoUrlModel simVideoUrlModel, int i) {
        return C13U1.LIZ().isCacheAboveOrComplete(simVideoUrlModel, i);
    }

    @Override // com.ss.android.ugc.aweme.video.config.ISimPlayerConfig
    public boolean shouldPlayInBytevc1(SimVideo simVideo, PlayerConfig.Type type) {
        if (PlayerKitUtils.LIZIZ(simVideo.getPlayAddrBytevc1()) && PlayerKitUtils.LIZ(type)) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.video.config.ISimPlayerConfig
    public SimVideoUrlModel getVideoPlayAddr(SimVideo simVideo, PlayerConfig.Type type) {
        if (simVideo != null) {
            if (!ABManager.getInstance().getBooleanValue(true, "player_refactor", 31744, false)) {
                if (shouldPlayInBytevc1(simVideo, type)) {
                    return simVideo.getPlayAddrBytevc1();
                }
                return simVideo.getPlayAddrH264();
            }
            if (shouldPlayInBytevc1(simVideo, type)) {
                return simVideo.getPlayAddrBytevc1();
            }
            return simVideo.getPlayAddrH264();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.video.config.ISimPlayerConfig
    public boolean isCookieSharedUrl(Context context, String str) {
        if (!TextUtils.isEmpty(str) && str.startsWith("https://")) {
            try {
                if (AppConfig.getInstance(context).LIZJ(URI.create(str).getHost()) == null) {
                    return false;
                }
                return true;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vi.sim1.pla112", "iscoosha1ur", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.video.config.ISimPlayerConfig
    public boolean shouldPlayInBytevc1(C13ZS c13zs, PlayerConfig.Type type) {
        if (PlayerKitUtils.LIZIZ(c13zs.LIZLLL()) && PlayerKitUtils.LIZ(type)) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.video.config.ISimPlayerConfig
    public SimVideoUrlModel getVideoPlayAddr(C13ZS c13zs, PlayerConfig.Type type) {
        if (c13zs != null) {
            if (!ABManager.getInstance().getBooleanValue(true, "player_refactor", 31744, false)) {
                if (shouldPlayInBytevc1(c13zs, type)) {
                    return c13zs.LIZLLL();
                }
                return c13zs.LJ();
            }
            if (shouldPlayInBytevc1(c13zs, type)) {
                return c13zs.LIZLLL();
            }
            return c13zs.LJ();
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.video.config.ISimPlayerConfig
    public void recordMiscLog(Context context, String str, JSONObject jSONObject) {
        AppLog.recordMiscLog(context, str, jSONObject);
    }

    @Override // com.ss.android.ugc.aweme.video.config.ISimPlayerConfig
    public PlayerConfig getPlayerConfig(PlayerConfig.Type type, boolean z, boolean z2) {
        return C20099913dy.LJIIIIZZ(type, z, z2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [X.13VK] */
    @Override // com.ss.android.ugc.aweme.video.config.ISimPlayerConfig
    public void downloadFile(final String str, String str2, String str3, String str4) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (C20053913Ru.LJFF.LIZJ.contains(Integer.valueOf(str.hashCode()))) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(" error, do not try!!!");
            C20101313eC.LIZ("VideoThumb", StringBuilderCache.release(sb));
            return;
        }
        AbsDownloadTask absDownloadTaskWith = DownloadServiceManager.INSTANCE.getDownloadService().with(str);
        absDownloadTaskWith.name(str2);
        absDownloadTaskWith.monitorScene(str4);
        absDownloadTaskWith.savePath(str3);
        absDownloadTaskWith.LIZIZ(str.hashCode(), new AbsDownloadListener() { // from class: X.13VK
            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
            public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
                if (baseException != null && baseException.getErrorCode() == 1047) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(str);
                    sb2.append(" download error!!!");
                    C20101313eC.LIZ("VideoThumb", StringBuilderCache.release(sb2));
                    C20053913Ru c20053913Ru = C20053913Ru.LJFF;
                    int iHashCode = str.hashCode();
                    c20053913Ru.getClass();
                    if (PlayerSettingCenter.INSTANCE.getRecordThumbError()) {
                        c20053913Ru.LIZJ.add(Integer.valueOf(iHashCode));
                    }
                }
            }
        }, ListenerType.SUB);
        absDownloadTaskWith.download();
    }
}
