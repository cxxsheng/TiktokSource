package com.ss.android.downloadlib.addownload.compliance;

import com.ss.android.download.api.download.DownloadController;
import com.ss.android.download.api.download.DownloadEventConfig;
import com.ss.android.download.api.download.DownloadModel;
import com.ss.android.downloadad.api.download.AdDownloadController;
import com.ss.android.downloadlib.utils.DownloadSettingUtils;
import com.ss.android.downloadlib.utils.TTDownloaderLogger;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.utils.DownloadUtils;

/* loaded from: classes35.dex */
public final class AdComplianceChecker {
    public static final AdComplianceChecker INSTANCE = new AdComplianceChecker();

    public final int getDialogDownloadStatus(int i) {
        if (i != -4) {
            if (i == -3) {
                return 4;
            }
            if (i == -2) {
                return 3;
            }
            if (i != 0 && (i == 1 || i == 2 || i == 3 || i == 4 || i == 5 || i == 8 || i == 11)) {
                return 2;
            }
        }
        return 1;
    }

    public final int needShowComplianceDialogInFeed(boolean z, boolean z2, DownloadModel downloadModel, DownloadController downloadController, DownloadEventConfig downloadEventConfig, DownloadInfo downloadInfo, boolean z3) {
        if (z3 && (downloadEventConfig == null || downloadEventConfig.getRefer() == null || !downloadEventConfig.getRefer().equals("download_center"))) {
            if (DownloadSettingUtils.getSetting(downloadModel).optInt("enable_compliance_dialog_special_show", 0) == 1 && (downloadController instanceof AdDownloadController) && ((AdDownloadController) downloadController).isEnableSpecialShowComplianceDialog()) {
                if (downloadInfo != null && downloadInfo.getStatus() == -3 && !DownloadUtils.isDownloadSuccessAndFileNotExist(downloadInfo.getStatus(), downloadInfo.getSavePath(), downloadInfo.getName())) {
                    TTDownloaderLogger.INSTANCE.innerLogD("AdComplianceChecker", "needShowComplianceDialogInFeed", "不处于下载中状态，不进行处理");
                } else {
                    return 2;
                }
            }
            if (z && z2 && downloadModel.isAd() && downloadEventConfig != null && !downloadEventConfig.hasShowPkgInfo() && (downloadController instanceof AdDownloadController) && ((AdDownloadController) downloadController).isEnableShowComplianceDialogInFeed()) {
                return 1;
            }
        }
        return 0;
    }
}
