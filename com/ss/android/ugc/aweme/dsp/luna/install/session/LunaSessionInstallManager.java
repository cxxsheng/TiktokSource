package com.ss.android.ugc.aweme.dsp.luna.install.session;

import X.C12OC;
import X.C12OY;
import X.C12P9;
import X.C1339440kqp;
import X.C19548311Ti;
import X.C684750Qmk;
import android.os.Build;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.ss.android.socialbase.appdownloader.AhUtils;
import com.ss.android.socialbase.appdownloader.AhUtilsImpl;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.setting.DownloadSetting;
import com.ss.android.ugc.aweme.dsp.abtest.MusicABTest;
import com.ss.android.ugc.aweme.dsp.common.utils.MusicKVUtils;
import com.ss.android.ugc.aweme.dsp.download.LunaAPKDownloadStatus;
import com.ss.android.ugc.aweme.dsp.download.LunaDownloadDelegate;
import com.ss.android.ugc.aweme.dsp.download.LunaDownloadUtils;
import com.ss.android.ugc.aweme.dsp.luna.GuideUseLunaUtils;
import com.ss.android.ugc.aweme.dsp.luna.install.session.LunaSessionInstallManager;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.LunaAPKInstallScene;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitTimerTask;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class LunaSessionInstallManager {
    public static PthreadTimer LIZ;
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(465));

    public static String LIZIZ() {
        if (C684750Qmk.LIZ().LJIIIIZZ()) {
            return "luna_session_install_failed_flag_v2";
        }
        return "luna_session_install_failed_flag";
    }

    public static void LIZLLL() {
        PthreadTimer pthreadTimer = LIZ;
        if (pthreadTimer != null) {
            pthreadTimer.cancel();
        }
        LIZ = new PthreadTimer("LunaSessionInstallManager");
        final long jCurrentTimeMillis = System.currentTimeMillis();
        int iOptInt = DownloadSetting.getGlobalSettings().optInt("app_install_detect_interval_ms", Constants.ASSEMBLE_PUSH_RETRY_INTERVAL);
        final long jOptInt = (DownloadSetting.getGlobalSettings().optInt("app_install_detect_count", 400) * iOptInt) + jCurrentTimeMillis;
        TransmitTimerTask transmitTimerTask = new TransmitTimerTask() { // from class: X.12P6
            public CallbackRunnable _d_p;

            @Override // java.util.TimerTask, java.lang.Runnable
            public final void run() {
                try {
                    StackCarrier.replay(this);
                    LIZ();
                } finally {
                    StackCarrier.restore(this);
                }
            }

            public final void LIZ() {
                DownloadInfo downloadInfoLIZIZ;
                if (!AppMonitor.INSTANCE.isAppBackground() && GuideUseLunaUtils.LJIL(false)) {
                    C12P9.LIZIZ = System.currentTimeMillis();
                    LunaAPKDownloadStatus lunaAPKDownloadStatus = LunaAPKDownloadStatus.InstalledDelay;
                    LunaDownloadUtils lunaDownloadUtils = LunaDownloadUtils.LIZ;
                    LunaDownloadDelegate lunaDownloadDelegate = LunaDownloadUtils.LJI;
                    if (lunaDownloadDelegate != null) {
                        downloadInfoLIZIZ = lunaDownloadDelegate.LIZIZ();
                    } else {
                        downloadInfoLIZIZ = null;
                    }
                    C12OC.LJIIJ(lunaAPKDownloadStatus, downloadInfoLIZIZ, C12P9.LIZ(C12P9.LJ), LunaDownloadUtils.LJIIIZ, null, null);
                    PthreadTimer pthreadTimer2 = LunaSessionInstallManager.LIZ;
                    if (pthreadTimer2 != null) {
                        pthreadTimer2.cancel();
                    }
                    LunaSessionInstallManager.LIZ = null;
                    return;
                }
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                if (jCurrentTimeMillis2 < jCurrentTimeMillis || jCurrentTimeMillis2 > jOptInt) {
                    ActivityStack.addAppBackGroundListener((C12P7) LunaSessionInstallManager.LIZIZ.getValue());
                    PthreadTimer pthreadTimer3 = LunaSessionInstallManager.LIZ;
                    if (pthreadTimer3 != null) {
                        pthreadTimer3.cancel();
                    }
                    LunaSessionInstallManager.LIZ = null;
                }
            }
        };
        PthreadTimer pthreadTimer2 = LIZ;
        if (pthreadTimer2 != null) {
            pthreadTimer2.schedule(transmitTimerTask, 0L, iOptInt);
        }
    }

    public static boolean LIZ(boolean z) {
        if (!MusicABTest.createIMusicABTestbyMonsterPlugin(false).isUseSessionInstall()) {
            return false;
        }
        if (Build.VERSION.SDK_INT < 29) {
            if (z) {
                C12OC.LJIILJJIL(new BaseException() { // from class: com.ss.android.ugc.aweme.dsp.download.LunaAPKSessionInstallError$SdkVersionTooLow
                });
            }
            return false;
        }
        Lazy lazy = MusicKVUtils.LIZ;
        if (((Boolean) MusicKVUtils.LIZLLL(LIZIZ(), Boolean.FALSE)).booleanValue() && !C12OY.LIZ().LIZ()) {
            if (z) {
                C12OC.LJIILJJIL(new BaseException() { // from class: com.ss.android.ugc.aweme.dsp.download.LunaAPKSessionInstallError$SessionInstallFailBefore
                });
            }
            return false;
        }
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        if ((AhUtilsImpl.isUnknownSourceEnabled(appContextManager.getApplicationContext()) && C19548311Ti.LIZ(C684750Qmk.LIZ().LJIIIZ())) || (!AhUtils.isUnknownSourceEnabled(appContextManager.getApplicationContext()) && C19548311Ti.LIZ(C684750Qmk.LIZ().LJI()))) {
            if (!C19548311Ti.LIZ(C684750Qmk.LIZ().LIZ())) {
                return true;
            }
            if (z) {
                C12OC.LJIILJJIL(new BaseException() { // from class: com.ss.android.ugc.aweme.dsp.download.LunaAPKSessionInstallError$InBlackList
                });
            }
            return false;
        }
        if (z) {
            C12OC.LJIILJJIL(new BaseException() { // from class: com.ss.android.ugc.aweme.dsp.download.LunaAPKSessionInstallError$NotInWhiteList
            });
        }
        return false;
    }

    public static boolean LIZJ(DownloadInfo downloadInfo, LunaAPKInstallScene installAPKInstallScene) {
        DownloadInfo downloadInfoLIZIZ;
        Intrinsics.checkNotNullParameter(installAPKInstallScene, "installAPKInstallScene");
        if (downloadInfo == null) {
            C12OC.LJIILJJIL(new BaseException() { // from class: com.ss.android.ugc.aweme.dsp.download.LunaAPKSessionInstallError$DownloadInfoError
            });
            return false;
        }
        LunaDownloadUtils lunaDownloadUtils = LunaDownloadUtils.LIZ;
        if (!LunaDownloadUtils.LJIIL()) {
            C12OC.LJIILJJIL(new BaseException() { // from class: com.ss.android.ugc.aweme.dsp.download.LunaAPKSessionInstallError$AppIsNoyExist
            });
            return false;
        }
        if (!LIZ(true)) {
            return false;
        }
        LunaAPKDownloadStatus lunaAPKDownloadStatus = LunaAPKDownloadStatus.Install;
        LunaDownloadDelegate lunaDownloadDelegate = LunaDownloadUtils.LJI;
        if (lunaDownloadDelegate != null) {
            downloadInfoLIZIZ = lunaDownloadDelegate.LIZIZ();
        } else {
            downloadInfoLIZIZ = null;
        }
        C12OC.LJIIJ(lunaAPKDownloadStatus, downloadInfoLIZIZ, C12P9.LIZ(installAPKInstallScene), LunaDownloadUtils.LJIIIZ, null, null);
        C1339440kqp.LJ(new ALambdaS870S0100000_39(downloadInfo, 497));
        return true;
    }
}
