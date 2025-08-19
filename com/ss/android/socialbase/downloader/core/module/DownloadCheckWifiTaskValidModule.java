package com.ss.android.socialbase.downloader.core.module;

import com.ss.android.socialbase.downloader.core.AbsDownloadModule;
import com.ss.android.socialbase.downloader.core.IDownloadModule;
import com.ss.android.socialbase.downloader.core.IDownloadModuleChain;
import com.ss.android.socialbase.downloader.exception.DownloadOnlyWifiException;
import com.ss.android.socialbase.downloader.exception.DownloadPauseReserveWifiException;
import com.ss.android.socialbase.downloader.logger.Logger;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.network.DeviceBandwidthSampler;

/* loaded from: classes35.dex */
public class DownloadCheckWifiTaskValidModule extends AbsDownloadModule {
    @Override // com.ss.android.socialbase.downloader.core.AbsDownloadModule, com.ss.android.socialbase.downloader.core.IDownloadModule
    public IDownloadModule init(DownloadCommonParams downloadCommonParams) {
        if (downloadCommonParams.mDownloadInfo.isFastDownload()) {
            return null;
        }
        super.init(downloadCommonParams);
        return this;
    }

    @Override // com.ss.android.socialbase.downloader.core.IDownloadModule
    public void proceed(IDownloadModuleChain iDownloadModuleChain) throws DownloadOnlyWifiException, DownloadPauseReserveWifiException {
        if (Logger.debugScene(this.mDownloadInfo)) {
            Logger.taskDebug("DownloadCheckWifiTaskValidModule", this.mDownloadInfo, "proceed", "Run");
        }
        checkWifiTaskValid(this.mDownloadInfo);
        iDownloadModuleChain.proceed();
    }

    public static void checkWifiTaskValid(DownloadInfo downloadInfo) throws DownloadOnlyWifiException, DownloadPauseReserveWifiException {
        if (!downloadInfo.isFastDownload() && !DeviceBandwidthSampler.isWifi()) {
            if (downloadInfo.isOnlyWifi()) {
                DeviceBandwidthSampler.updateNetworkStatus();
                if (DeviceBandwidthSampler.isMobileNet()) {
                    throw new DownloadOnlyWifiException();
                }
            }
            if (downloadInfo.isDownloadFromReserveWifi() && downloadInfo.isPauseReserveOnWifi()) {
                DeviceBandwidthSampler.updateNetworkStatus();
                if (DeviceBandwidthSampler.isMobileNet()) {
                    throw new DownloadPauseReserveWifiException();
                }
            }
        }
    }
}
