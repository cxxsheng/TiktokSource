package com.ss.android.downloadlib.addownload;

import com.ss.android.download.api.ActionUnitDecisionApi;
import com.ss.android.downloadlib.applink.AdMarketOpenSubManager;
import com.ss.android.downloadlib.utils.ToolUtils;
import com.ss.android.socialbase.downloader.model.DownloadInfo;

/* loaded from: classes35.dex */
public class ActionUnitDecisionImpl implements ActionUnitDecisionApi {
    public int actionType;
    public CommonDownloadHandler handler;
    public DownloadHelper helper;
    public AdMarketOpenSubManager marketManager = AdMarketOpenSubManager.getInstance();

    @Override // com.ss.android.download.api.ActionUnitDecisionApi
    public boolean unitShouldBeginDownload() {
        return this.handler.needBeginDownload();
    }

    @Override // com.ss.android.download.api.ActionUnitDecisionApi
    public boolean unitShouldAppLink() {
        return ToolUtils.isInstalledApp(this.helper.nativeDownloadModel.getModel());
    }

    @Override // com.ss.android.download.api.ActionUnitDecisionApi
    public boolean unitShouldInstallApp() {
        return this.helper.shouldStartInstallView(this.handler.mDownloadInfo);
    }

    @Override // com.ss.android.download.api.ActionUnitDecisionApi
    public boolean unitShouldOpenMarket() {
        return this.marketManager.shouldOpenMarket(this.helper.nativeDownloadModel, this.actionType, null);
    }

    @Override // com.ss.android.download.api.ActionUnitDecisionApi
    public boolean unitShouldContinueDownload() {
        DownloadInfo downloadInfo = this.handler.mDownloadInfo;
        if (downloadInfo == null || downloadInfo.getStatus() != -2) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.download.api.ActionUnitDecisionApi
    public boolean unitShouldOpenWeb() {
        if (this.actionType == 2 && this.helper.shouldOpenWeb(this.handler.mIsNormalScene)) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.download.api.ActionUnitDecisionApi
    public boolean unitShouldPauseDownload() {
        DownloadInfo downloadInfo = this.handler.mDownloadInfo;
        if (downloadInfo == null) {
            return false;
        }
        return ReverseWifiHelper.willPause(downloadInfo.getStatus());
    }

    public ActionUnitDecisionImpl(CommonDownloadHandler commonDownloadHandler, int i) {
        this.handler = commonDownloadHandler;
        this.helper = commonDownloadHandler.mHelper;
        this.actionType = i;
        this.helper.setAdId(commonDownloadHandler.mCurrentId);
    }
}
