package com.ss.android.socialbase.downloader.cleaner;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.downloader.DownloadComponentManager;
import com.ss.android.socialbase.downloader.logger.Logger;
import com.ss.android.socialbase.downloader.setting.DownloadSetting;
import com.ss.android.socialbase.downloader.utils.DownloadDirUtils;
import com.ss.android.socialbase.downloader.utils.DownloadHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.util.concurrent.TimeUnit;

/* loaded from: classes35.dex */
public class FastDownloadCleaner {
    public static void start() {
        int iOptInt = DownloadSetting.obtainGlobal().optInt("fast_download_clean_temp_path_delay_time_S", 0);
        if (Logger.debug()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("DelayTime: ");
            sb.append(iOptInt);
            Logger.globalDebug("FastDownloadCleaner", "start", StringBuilderCache.release(sb));
        }
        if (iOptInt <= 0) {
            return;
        }
        DownloadComponentManager.submitScheduleTask(new Runnable() { // from class: com.ss.android.socialbase.downloader.cleaner.FastDownloadCleaner.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                if (Logger.debug()) {
                    Logger.globalDebug("FastDownloadCleaner", "run", "Run");
                }
                try {
                    DownloadHelper.deleteDir(new File(DownloadDirUtils.getDownloadFastTempPath()).getParent(), String.valueOf(DownloadDirUtils.CALL_TIME));
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.soc26.dow.cle9.FastDownloadCleaner$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                    Logger.globalError("FastDownloadCleaner", "run", "Exception: " + th);
                }
            }
        }, iOptInt, TimeUnit.SECONDS);
    }
}
