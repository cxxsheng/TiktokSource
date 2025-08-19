package com.ss.android.downloadlib.downloader;

import android.content.Context;
import com.ss.android.download.api.runtime.IAdDownloadCheckerProvider;
import com.ss.android.downloadad.api.model.NativeDownloadModel;
import com.ss.android.downloadlib.AdDownloadCompletedEventHandlerImpl;
import com.ss.android.downloadlib.DownloadDispatcher;
import com.ss.android.downloadlib.addownload.AdDelayTaskManager;
import com.ss.android.downloadlib.addownload.AdDownloadSecurityManager;
import com.ss.android.downloadlib.addownload.DownloadAdRuntimeProvider;
import com.ss.android.downloadlib.addownload.DownloadInsideHelper;
import com.ss.android.downloadlib.addownload.model.ModelManager;
import com.ss.android.downloadlib.event.AdEventHandler;
import com.ss.android.downloadlib.event.SlardarEventHandler;
import com.ss.android.downloadlib.utils.TTDownloaderLogger;
import com.ss.android.socialbase.appdownloader.depend.IAppDownloadEventHandler;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class NewDownloadCompletedEventDispatcher implements IAppDownloadEventHandler {
    public static final String TAG = "NewDownloadCompletedEventDispatcher";
    public Context mContext;

    @Override // com.ss.android.socialbase.appdownloader.depend.IAppDownloadEventHandler
    public boolean isForbidInvalidatePackageInstall() {
        return AdDownloadSecurityManager.inst().isEnableInvalidateDownloadFile();
    }

    public NewDownloadCompletedEventDispatcher(Context context) {
        this.mContext = context.getApplicationContext();
    }

    @Override // com.ss.android.socialbase.appdownloader.depend.IAppDownloadEventHandler
    public void handleDownloadCancel(DownloadInfo downloadInfo) {
        if (downloadInfo == null) {
            return;
        }
        DownloadDispatcher.getInstance().notifyDownloadCanceled(downloadInfo);
        NativeDownloadModel nativeModelByInfo = ModelManager.getInstance().getNativeModelByInfo(downloadInfo);
        if (nativeModelByInfo != null && !nativeModelByInfo.isForceCancelDownload()) {
            DownloadInsideHelper.sendDownloadCancelEvent(nativeModelByInfo, null, downloadInfo);
        }
    }

    @Override // com.ss.android.socialbase.appdownloader.depend.IAppDownloadEventHandler
    public void handleAppInstalled(Context context, String str) {
        TTDownloaderLogger.INSTANCE.innerLogD(TAG, "handleAppInstalled", "接收到了底层库返回的安装完成事件");
        AdDownloadCompletedEventHandlerImpl.getInstance().onAppInstalled(str, 1);
    }

    @Override // com.ss.android.socialbase.appdownloader.depend.IAppDownloadEventHandler
    public boolean installIntercept(int i, boolean z) {
        IAdDownloadCheckerProvider iAdDownloadCheckerProvider = (IAdDownloadCheckerProvider) DownloadAdRuntimeProvider.getInnerService(IAdDownloadCheckerProvider.class);
        if (iAdDownloadCheckerProvider != null && iAdDownloadCheckerProvider.installInterceptChecker(z)) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.socialbase.appdownloader.depend.IAppDownloadEventHandler
    public void handleAppInstallError(int i, int i2, String str, String str2, String str3) {
        DownloadInfo downloadInfo;
        Context context = this.mContext;
        if (context != null && (downloadInfo = Downloader.getInstance(context).getDownloadInfo(i)) != null && downloadInfo.getStatus() == -3) {
            downloadInfo.setPackageName(str2);
            AdDownloadSecurityManager.inst().dealInvalidateDownloadFile(this.mContext, downloadInfo);
        }
    }

    @Override // com.ss.android.socialbase.appdownloader.depend.IAppDownloadEventHandler
    public void handleDownloadEvent(int i, int i2, String str, int i3, long j) throws JSONException {
        DownloadInfo downloadInfo;
        NativeDownloadModel nativeModelByInfo;
        Context context = this.mContext;
        if (context == null || (downloadInfo = Downloader.getInstance(context).getDownloadInfo(i)) == null || downloadInfo.getStatus() == 0 || (nativeModelByInfo = ModelManager.getInstance().getNativeModelByInfo(downloadInfo)) == null) {
            return;
        }
        if (i2 != 1) {
            if (i2 != 3) {
                if (i2 != 5) {
                    if (i2 != 6) {
                        if (i2 == 7) {
                            AdEventHandler.getInstance().sendEvent("download_notification", "download_notification_click", nativeModelByInfo);
                            SlardarEventHandler.getInstance().sendSlardarDownloadNotificationClick(nativeModelByInfo);
                            return;
                        }
                        return;
                    }
                    AdEventHandler.getInstance().sendEvent("download_notification", "download_notification_continue", nativeModelByInfo);
                    SlardarEventHandler.getInstance().sendSlardarDownloadNotificationContinue(nativeModelByInfo);
                    return;
                }
                AdEventHandler.getInstance().sendEvent("download_notification", "download_notification_pause", nativeModelByInfo);
                SlardarEventHandler.getInstance().sendSlardarDownloadNotificationPause(nativeModelByInfo);
                return;
            }
            JSONObject jSONObject = new JSONObject();
            AdDownloadCompletedEventHandlerImpl.appendSpaceExtraInfo(jSONObject, downloadInfo);
            AdEventHandler.getInstance().sendEvent("download_notification", "download_notification_install", jSONObject, nativeModelByInfo);
            SlardarEventHandler.getInstance().sendSlardarDownloadNotificationInstall(jSONObject, nativeModelByInfo);
            return;
        }
        AdDownloadCompletedEventHandlerImpl.onDownloadFinish(downloadInfo, nativeModelByInfo);
        if ("application/vnd.android.package-archive".equals(downloadInfo.getMimeType())) {
            AdDelayTaskManager.inst().trySendDelayInstallMsg(downloadInfo, nativeModelByInfo.getId(), nativeModelByInfo.getExtValue(), nativeModelByInfo.getPackageName(), downloadInfo.getTitle(), nativeModelByInfo.getLogExtra(), downloadInfo.getTargetFilePath());
        }
    }
}
