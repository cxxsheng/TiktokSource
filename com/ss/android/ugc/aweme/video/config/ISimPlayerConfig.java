package com.ss.android.ugc.aweme.video.config;

import X.C13UB;
import X.C13ZS;
import X.InterfaceC20047513Pi;
import X.InterfaceC20051613Qx;
import X.InterfaceC20097413dZ;
import X.InterfaceC20099513du;
import android.content.Context;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.player.sdk.v3.PlaySessionConfig;
import com.ss.android.ugc.playerkit.model.PlayerConfig;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideo;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public interface ISimPlayerConfig {
    InterfaceC20047513Pi createVideoUrlProcessor();

    boolean disableSleepResume(String str);

    void downloadFile(String str, String str2, String str3, String str4);

    boolean enableByteVc1FailCheckCountPolicy();

    boolean enableFileIoOpt(String str);

    boolean enableForceUseH264CheckPolicy();

    boolean enableForceUseH264Global();

    int getAverageSpeedInKBps();

    InterfaceC20051613Qx getBindCpuCore();

    int getBitrateQuality();

    C13UB getGlobalPlayListener();

    PlaySessionConfig getISimPlayerPlaySessionConfig(boolean z);

    PlayerConfig getPlayerConfig(PlayerConfig.Type type, boolean z, boolean z2);

    int getPlayerType();

    InterfaceC20097413dZ getPreRenderConfig();

    int getTTPlayerPlan();

    String getThumbCacheDir(Context context);

    SimVideoUrlModel getVideoPlayAddr(C13ZS c13zs, PlayerConfig.Type type);

    SimVideoUrlModel getVideoPlayAddr(SimVideo simVideo, PlayerConfig.Type type);

    boolean ignoreExoReleaseState();

    boolean isCache(SimVideoUrlModel simVideoUrlModel);

    boolean isCacheAboveOrComplete(SimVideoUrlModel simVideoUrlModel, int i);

    boolean isCookieSharedUrl(Context context, String str);

    boolean isHttpsVideoUrlModel(SimVideoUrlModel simVideoUrlModel);

    boolean isPlayerPreferchCaption();

    boolean isPluginApplied();

    boolean isUseLastNetworkSpeed();

    void onRecordFirstFrameTime(String str, long j, String str2, boolean z, int i);

    void onRecordFirstFrameTime(String str, long j, String str2, boolean z, boolean z2);

    void onRecordPrepareTime(String str, long j, String str2, boolean z, int i);

    void onRecordPrepareTime(String str, long j, String str2, boolean z, boolean z2);

    boolean perfEventEnabled();

    boolean perfEventEnabledInPlayRequest();

    void recordMiscLog(Context context, String str, JSONObject jSONObject);

    boolean shouldPlayInBytevc1(C13ZS c13zs, PlayerConfig.Type type);

    boolean shouldPlayInBytevc1(SimVideo simVideo, PlayerConfig.Type type);

    InterfaceC20099513du surfaceOptimizer();

    /* renamed from: com.ss.android.ugc.aweme.video.config.ISimPlayerConfig$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        public static InterfaceC20047513Pi $default$createVideoUrlProcessor(ISimPlayerConfig iSimPlayerConfig) {
            return null;
        }

        public static boolean $default$disableSleepResume(ISimPlayerConfig iSimPlayerConfig, String str) {
            return false;
        }

        public static boolean $default$enableByteVc1FailCheckCountPolicy(ISimPlayerConfig iSimPlayerConfig) {
            return false;
        }

        public static boolean $default$enableFileIoOpt(ISimPlayerConfig iSimPlayerConfig, String str) {
            return false;
        }

        public static boolean $default$enableForceUseH264CheckPolicy(ISimPlayerConfig iSimPlayerConfig) {
            return true;
        }

        public static boolean $default$enableForceUseH264Global(ISimPlayerConfig iSimPlayerConfig) {
            return false;
        }

        public static int $default$getBitrateQuality(ISimPlayerConfig iSimPlayerConfig) {
            return 1;
        }

        public static C13UB $default$getGlobalPlayListener(ISimPlayerConfig iSimPlayerConfig) {
            return null;
        }

        public static int $default$getPlayerType(ISimPlayerConfig iSimPlayerConfig) {
            return 0;
        }

        public static int $default$getTTPlayerPlan(ISimPlayerConfig iSimPlayerConfig) {
            return 0;
        }

        public static boolean $default$ignoreExoReleaseState(ISimPlayerConfig iSimPlayerConfig) {
            return true;
        }

        public static boolean $default$isCacheAboveOrComplete(ISimPlayerConfig iSimPlayerConfig, SimVideoUrlModel simVideoUrlModel, int i) {
            return false;
        }

        public static boolean $default$isPlayerPreferchCaption(ISimPlayerConfig iSimPlayerConfig) {
            return false;
        }

        public static boolean $default$isUseLastNetworkSpeed(ISimPlayerConfig iSimPlayerConfig) {
            return true;
        }

        public static void $default$onRecordFirstFrameTime(ISimPlayerConfig iSimPlayerConfig, String str, long j, String str2, boolean z, int i) {
        }

        public static void $default$onRecordFirstFrameTime(ISimPlayerConfig iSimPlayerConfig, String str, long j, String str2, boolean z, boolean z2) {
        }

        public static void $default$onRecordPrepareTime(ISimPlayerConfig iSimPlayerConfig, String str, long j, String str2, boolean z, int i) {
        }

        public static void $default$onRecordPrepareTime(ISimPlayerConfig iSimPlayerConfig, String str, long j, String str2, boolean z, boolean z2) {
        }

        public static boolean $default$perfEventEnabled(ISimPlayerConfig iSimPlayerConfig) {
            return false;
        }

        public static boolean $default$perfEventEnabledInPlayRequest(ISimPlayerConfig iSimPlayerConfig) {
            return false;
        }

        public static InterfaceC20099513du $default$surfaceOptimizer(ISimPlayerConfig iSimPlayerConfig) {
            return null;
        }

        public static InterfaceC20097413dZ $default$getPreRenderConfig(final ISimPlayerConfig iSimPlayerConfig) {
            return new InterfaceC20097413dZ() { // from class: X.13eE
            };
        }

        public static String $default$getThumbCacheDir(ISimPlayerConfig iSimPlayerConfig, Context context) {
            if (context == null) {
                return null;
            }
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(context).toString();
        }
    }
}
