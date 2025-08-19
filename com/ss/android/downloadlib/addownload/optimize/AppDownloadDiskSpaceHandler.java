package com.ss.android.downloadlib.addownload.optimize;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.download.api.config.DownloadClearSpaceListener;
import com.ss.android.downloadlib.AdDownloadCompletedEventHandlerImpl;
import com.ss.android.downloadlib.addownload.GlobalInfo;
import com.ss.android.downloadlib.utils.TLogger;
import com.ss.android.downloadlib.utils.ToolUtils;
import com.ss.android.socialbase.downloader.depend.IDownloadDiskSpaceCallback;
import com.ss.android.socialbase.downloader.depend.IDownloadDiskSpaceHandler;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.setting.DownloadSetting;

/* loaded from: classes35.dex */
public class AppDownloadDiskSpaceHandler implements IDownloadDiskSpaceHandler {
    public int mDownloadId;

    private void doSpaceClean() {
        DownloadClearSpaceListener downloadClearSpaceListener = GlobalInfo.getDownloadClearSpaceListener();
        if (downloadClearSpaceListener != null) {
            downloadClearSpaceListener.clearStorageSpace();
        }
        ClearSpaceUtil.clearUnCompleteApk();
        ClearSpaceUtil.clearCompleteApk();
    }

    public void setDownloadId(int i) {
        this.mDownloadId = i;
    }

    private boolean canCleanSpace(DownloadSetting downloadSetting) {
        if (downloadSetting.optInt("clear_space_use_disk_handler", 0) != 1) {
            return false;
        }
        if (System.currentTimeMillis() - DownloadOptimizationManager.getInstance().getLastClearSpaceTime() < downloadSetting.optLong("clear_space_min_time_interval", 600000L)) {
            return false;
        }
        return true;
    }

    private long trySleepToWaitCleanDone(DownloadSetting downloadSetting) throws InterruptedException {
        long jOptLong = downloadSetting.optLong("clear_space_sleep_time", 0L);
        if (jOptLong <= 0) {
            return 0L;
        }
        if (jOptLong > 5000) {
            jOptLong = 5000;
        }
        TLogger.d("AppDownloadDiskSpaceHandler", "waiting for space clear, sleepTime = " + jOptLong, null);
        try {
            Thread.sleep(jOptLong);
        } catch (InterruptedException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dow1.add1.opt.AppDownloadDiskSpaceHandler", "trySleepToWaitCleanDone", "java/lang/InterruptedException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        TLogger.d("AppDownloadDiskSpaceHandler", "waiting end!", null);
        return jOptLong;
    }

    @Override // com.ss.android.socialbase.downloader.depend.IDownloadDiskSpaceHandler
    public boolean cleanUpDisk(long j, long j2, IDownloadDiskSpaceCallback iDownloadDiskSpaceCallback) throws InterruptedException {
        long jTrySleepToWaitCleanDone;
        DownloadSetting downloadSettingObtain = DownloadSetting.obtain(this.mDownloadId);
        if (!canCleanSpace(downloadSettingObtain)) {
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        DownloadOptimizationManager.getInstance().updateLastClearSpaceTime();
        long externalAvailableSpaceBytes = ToolUtils.getExternalAvailableSpaceBytes(0L);
        doSpaceClean();
        long externalAvailableSpaceBytes2 = ToolUtils.getExternalAvailableSpaceBytes(0L);
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        if (externalAvailableSpaceBytes2 < j2) {
            jTrySleepToWaitCleanDone = trySleepToWaitCleanDone(downloadSettingObtain);
            if (jTrySleepToWaitCleanDone > 0) {
                externalAvailableSpaceBytes2 = ToolUtils.getExternalAvailableSpaceBytes(0L);
            }
        } else {
            jTrySleepToWaitCleanDone = 0;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cleanUpDisk, byteRequired = ");
        sb.append(j2);
        sb.append(", byteAvailableAfter = ");
        sb.append(externalAvailableSpaceBytes2);
        sb.append(", cleaned = ");
        sb.append(externalAvailableSpaceBytes2 - externalAvailableSpaceBytes);
        TLogger.d("AppDownloadDiskSpaceHandler", StringBuilderCache.release(sb), null);
        sendClearSpaceEvent(externalAvailableSpaceBytes, externalAvailableSpaceBytes2, j2, jCurrentTimeMillis2, jTrySleepToWaitCleanDone);
        if (externalAvailableSpaceBytes2 < j2) {
            return false;
        }
        if (iDownloadDiskSpaceCallback != null) {
            iDownloadDiskSpaceCallback.onDiskCleaned();
            return true;
        }
        return true;
    }

    private void sendClearSpaceEvent(long j, long j2, long j3, long j4, long j5) {
        boolean z;
        DownloadInfo downloadInfo = Downloader.getInstance(GlobalInfo.getContext()).getDownloadInfo(this.mDownloadId);
        if (downloadInfo == null) {
            return;
        }
        if (j2 > j3) {
            z = true;
        } else {
            z = false;
        }
        try {
            AdDownloadCompletedEventHandlerImpl.getInstance().trySendClearSpaceEvent(downloadInfo, j, j2, j3, j4, j5, z);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dow1.add1.opt.AppDownloadDiskSpaceHandler", "sendClearSpaceEvent", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
