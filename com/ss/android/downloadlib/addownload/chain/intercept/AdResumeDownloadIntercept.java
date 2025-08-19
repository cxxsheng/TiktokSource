package com.ss.android.downloadlib.addownload.chain.intercept;

import com.ss.android.download.api.ITTDownloadIntercept;
import com.ss.android.downloadlib.addownload.DownloadInsideHelper;
import com.ss.android.downloadlib.addownload.model.RealChainInfo;
import com.ss.android.downloadlib.event.AdEventHandler;
import com.ss.android.downloadlib.event.ClickEventHelper;
import com.ss.android.downloadlib.utils.TTDownloaderLogger;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import kotlin.TypeCastException;
import org.json.JSONException;

/* loaded from: classes35.dex */
public final class AdResumeDownloadIntercept implements ITTDownloadIntercept {
    @Override // com.ss.android.download.api.ITTDownloadIntercept
    public String getTag() {
        return "RESUME_DOWNLOAD_APP";
    }

    private final void handleDownloadResumeEvent(RealChainInfo realChainInfo, int i) throws JSONException {
        boolean zBooleanValue;
        Boolean sendClickEvent = realChainInfo.getSendClickEvent();
        if (sendClickEvent != null) {
            zBooleanValue = sendClickEvent.booleanValue();
        } else {
            zBooleanValue = false;
        }
        if (i == -1) {
            AdEventHandler.getInstance().sendClickEvent(realChainInfo.getNativeDownloadModel().getId(), 2);
        } else {
            if (DownloadInsideHelper.isRecommendAd(realChainInfo.getNativeDownloadModel().getModel())) {
                AdEventHandler.getInstance().sendClickEvent(realChainInfo.getNativeDownloadModel().getId(), 2);
            } else {
                if (zBooleanValue && ClickEventHelper.getInstance().sendClickEventWithClickButton() && i == -2) {
                    AdEventHandler.getInstance().sendClickEvent(realChainInfo.getNativeDownloadModel().getId(), 2);
                }
                AdEventHandler.getInstance().sendEvent(realChainInfo.getNativeDownloadModel().getId(), 4, realChainInfo.getDownloadInfo());
                if (zBooleanValue || !ClickEventHelper.getInstance().sendClicEventkWithIdAndReqId() || ClickEventHelper.getInstance().hasClickRecord(realChainInfo.getNativeDownloadModel().getId(), realChainInfo.getNativeDownloadModel().getLogExtra())) {
                    return;
                }
                AdEventHandler.getInstance().sendClickEvent(realChainInfo.getNativeDownloadModel().getId(), 2);
                return;
            }
            if (i != -1) {
                if (i != -2) {
                    return;
                }
                AdEventHandler.getInstance().sendEvent(realChainInfo.getNativeDownloadModel().getId(), 4, realChainInfo.getDownloadInfo());
                if (zBooleanValue) {
                    return;
                } else {
                    return;
                }
            }
        }
        realChainInfo.getHelper().sendClickStartEventAfterReceivedProgress();
        DownloadInsideHelper.handleNoWifiErrorForGameUnion(realChainInfo.getDownloadInfo(), realChainInfo.getNativeDownloadModel(), realChainInfo.getHelper(), i);
    }

    @Override // com.ss.android.download.api.ITTDownloadIntercept
    public void doProcess(ITTDownloadIntercept.Chain chain, int i) throws JSONException {
        Integer numValueOf;
        int id;
        ITTDownloadIntercept.ChainInfo info = chain.getInfo();
        if (info != null) {
            RealChainInfo realChainInfo = (RealChainInfo) info;
            if (realChainInfo.getDownloadInfo() == null) {
                chain.proceed(i);
            }
            DownloadInfo downloadInfo = realChainInfo.getDownloadInfo();
            if (downloadInfo != null) {
                numValueOf = Integer.valueOf(downloadInfo.getStatus());
            } else {
                numValueOf = null;
            }
            DownloadInfo downloadInfo2 = realChainInfo.getDownloadInfo();
            if (downloadInfo2 != null) {
                id = downloadInfo2.getId();
            } else {
                id = 0;
            }
            if (numValueOf != null && (numValueOf.intValue() == -2 || numValueOf.intValue() == -1)) {
                TTDownloaderLogger.INSTANCE.innerLogD(getTag(), "performButtonClickWithNewDownloader", "当前状态为下载暂停/失败,再次点击需要尝试恢复下载");
                handleDownloadResumeEvent(realChainInfo, numValueOf.intValue());
                realChainInfo.getNativeDownloadModel().setClickDownloadTime(System.currentTimeMillis());
                realChainInfo.getNativeDownloadModel().setClickDownloadSize(realChainInfo.getDownloadInfo().getCurBytes());
                realChainInfo.getDownloadInfo().setDownloadFromReserveWifi(false);
                if (numValueOf.intValue() == -1) {
                    Downloader.getInstance(realChainInfo.getContext()).restart(id);
                    return;
                } else {
                    if (numValueOf.intValue() != -2) {
                        return;
                    }
                    Downloader.getInstance(realChainInfo.getContext()).resume(id);
                    return;
                }
            }
            chain.proceed(i);
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.ss.android.downloadlib.addownload.model.RealChainInfo");
    }
}
