package com.ss.android.downloadlib.addownload.chain.intercept;

import com.ss.android.download.api.ITTDownloadIntercept;
import com.ss.android.downloadad.api.download.AdDownloadController;
import com.ss.android.downloadad.api.download.AdDownloadModel;
import com.ss.android.downloadad.api.download.AppPkgInfo;
import com.ss.android.downloadlib.addownload.chain.tools.TTDownloadBusinessTool;
import com.ss.android.downloadlib.addownload.compliance.AdComplianceChecker;
import com.ss.android.downloadlib.addownload.compliance.AdLpComplianceManager;
import com.ss.android.downloadlib.addownload.model.RealChainInfo;
import com.ss.android.downloadlib.event.AdEventHandler;
import com.ss.android.downloadlib.utils.DownloadSettingUtils;
import com.ss.android.downloadlib.utils.TTDownloaderLogger;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.notification.DownloadNotificationManager;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class AdComplianceIntercept implements ITTDownloadIntercept {
    @Override // com.ss.android.download.api.ITTDownloadIntercept
    public String getTag() {
        return "COMPLIANCE";
    }

    private final void handleNotificationOpt(RealChainInfo realChainInfo) {
        int id;
        if (DownloadSettingUtils.getSetting(realChainInfo.getNativeDownloadModel()).optInt("notification_opt_2") == 1) {
            DownloadNotificationManager downloadNotificationManager = DownloadNotificationManager.getInstance();
            DownloadInfo downloadInfo = realChainInfo.getDownloadInfo();
            if (downloadInfo != null) {
                id = downloadInfo.getId();
            } else {
                id = 0;
            }
            downloadNotificationManager.cancelNotification(id);
        }
    }

    private final boolean needShowDialogInFeed(RealChainInfo realChainInfo) {
        AdDownloadController controller;
        if (realChainInfo.isNormalScene() && realChainInfo.getNativeDownloadModel().isAd() && realChainInfo.getNativeDownloadModel().hasShowPkgInfo() && (controller = realChainInfo.getNativeDownloadModel().getController()) != null && controller.isEnableShowComplianceDialogInFeed()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.download.api.ITTDownloadIntercept
    public void doProcess(ITTDownloadIntercept.Chain chain, int i) {
        ITTDownloadIntercept.ChainInfo info = chain.getInfo();
        if (info != null) {
            RealChainInfo realChainInfo = (RealChainInfo) info;
            TTDownloadBusinessTool tTDownloadBusinessTool = TTDownloadBusinessTool.INSTANCE;
            Boolean boolNeedSendClickEvent = tTDownloadBusinessTool.needSendClickEvent(realChainInfo);
            if (boolNeedSendClickEvent != null) {
                boolean zBooleanValue = boolNeedSendClickEvent.booleanValue();
                handleNotificationOpt(realChainInfo);
                boolean zNeedBeginDownload = tTDownloadBusinessTool.needBeginDownload(realChainInfo);
                AdComplianceChecker adComplianceChecker = AdComplianceChecker.INSTANCE;
                boolean zIsNormalScene = realChainInfo.isNormalScene();
                AdDownloadModel model = realChainInfo.getNativeDownloadModel().getModel();
                Intrinsics.checkExpressionValueIsNotNull(model, "realInfo.nativeDownloadModel.model");
                int iNeedShowComplianceDialogInFeed = adComplianceChecker.needShowComplianceDialogInFeed(zNeedBeginDownload, zIsNormalScene, model, realChainInfo.getNativeDownloadModel().getController(), realChainInfo.getNativeDownloadModel().getEvent(), realChainInfo.getDownloadInfo(), realChainInfo.getNeedCheckComplianceDialog());
                if (iNeedShowComplianceDialogInFeed > 0) {
                    TTDownloaderLogger tTDownloaderLogger = TTDownloaderLogger.INSTANCE;
                    tTDownloaderLogger.innerLogD(getTag(), "doProcess", "需要展示合规弹窗,拦截原有的点击操作");
                    JSONObject appPkgInfo = realChainInfo.getNativeDownloadModel().getAppPkgInfo();
                    Intrinsics.checkExpressionValueIsNotNull(appPkgInfo, "realInfo.nativeDownloadModel.appPkgInfo");
                    AppPkgInfo appPkgInfoObj = AppPkgInfo.getAppPkgInfoObject(appPkgInfo);
                    if (!AppPkgInfo.checkAppPkgInfoComplete(appPkgInfoObj)) {
                        if (zBooleanValue) {
                            AdEventHandler.getInstance().sendClickEvent(realChainInfo.getNativeDownloadModel().getId(), 2);
                        }
                        tTDownloaderLogger.innerLogD(getTag(), "performButtonClickWithNewDownloader", "六要素展示不全，走兜底落地页逻辑");
                        chain.proceed("LANDING_PAGE");
                        return;
                    }
                    Intrinsics.checkExpressionValueIsNotNull(appPkgInfoObj, "appPkgInfoObj");
                    appPkgInfoObj.setIconUrl(realChainInfo.getNativeDownloadModel().getAppIcon());
                    AdLpComplianceManager.getInstance().showAppInfoDialogInFeed(AppPkgInfo.generateAppPkgInfoJson(appPkgInfoObj), realChainInfo.getNativeDownloadModel().getModel(), realChainInfo.getDownloadInfo(), iNeedShowComplianceDialogInFeed);
                    return;
                }
                if (zNeedBeginDownload) {
                    if (!realChainInfo.isNormalScene() && AdLpComplianceManager.getInstance().shouldRequestComplianceInfo(realChainInfo.getContext(), realChainInfo.getNativeDownloadModel().getModel(), realChainInfo.getNativeDownloadModel().getController(), realChainInfo.getNativeDownloadModel().getComplianceItem())) {
                        AdLpComplianceManager.getInstance().requestComplianceData(realChainInfo.getNativeDownloadModel(), realChainInfo.getContext());
                        return;
                    } else {
                        chain.proceed(i);
                        return;
                    }
                }
                chain.proceed(i);
                return;
            }
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.ss.android.downloadlib.addownload.model.RealChainInfo");
    }
}
