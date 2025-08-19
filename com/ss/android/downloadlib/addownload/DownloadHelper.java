package com.ss.android.downloadlib.addownload;

import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.Message;
import android.provider.MediaStore;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.download.api.config.AbsDownloadStatusChangeListener;
import com.ss.android.download.api.config.IPermissionCallback;
import com.ss.android.download.api.download.DownloadController;
import com.ss.android.download.api.download.DownloadModel;
import com.ss.android.download.api.download.DownloadStatusChangeListener;
import com.ss.android.download.api.download.DownloadStatusChangeListener2;
import com.ss.android.download.api.model.ComplianceDataItem;
import com.ss.android.download.api.model.DownloadShortInfo;
import com.ss.android.download.api.runtime.IAdHostUIProvider;
import com.ss.android.download.api.runtime.IAdSDKSettingsProvider;
import com.ss.android.download.api.settings.TTDownloadSettingsAdapter;
import com.ss.android.download.api.settings.TTDownloadSettingsModel;
import com.ss.android.downloadad.api.download.AdDownloadModel;
import com.ss.android.downloadad.api.model.NativeDownloadModel;
import com.ss.android.downloadlib.DownloadDispatcher;
import com.ss.android.downloadlib.OrderDownloader;
import com.ss.android.downloadlib.addownload.DownloadHelper;
import com.ss.android.downloadlib.addownload.compliance.AdLpComplianceManager;
import com.ss.android.downloadlib.addownload.compliance.ComplianceResult;
import com.ss.android.downloadlib.addownload.model.ModelManager;
import com.ss.android.downloadlib.applink.MarketOnlineStatusChecker;
import com.ss.android.downloadlib.event.AdEventHandler;
import com.ss.android.downloadlib.event.ClickEventHelper;
import com.ss.android.downloadlib.exception.TTDownloaderMonitor;
import com.ss.android.downloadlib.utils.DirUtils;
import com.ss.android.downloadlib.utils.DownloadSettingUtils;
import com.ss.android.downloadlib.utils.PermissionUtils;
import com.ss.android.downloadlib.utils.TTDownloaderLogger;
import com.ss.android.downloadlib.utils.ToolUtils;
import com.ss.android.downloadlib.utils.WeakHandler;
import com.ss.android.socialbase.appdownloader.AppDownloadUtils;
import com.ss.android.socialbase.appdownloader.AppDownloader;
import com.ss.android.socialbase.appdownloader.util.RomUtils;
import com.ss.android.socialbase.downloader.constants.DownloadStatus;
import com.ss.android.socialbase.downloader.depend.AbsDownloadExtListener;
import com.ss.android.socialbase.downloader.downloader.DownloadComponentManager;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.file.DownloadFileUtils;
import com.ss.android.socialbase.downloader.model.DownloadCdnStats;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.setting.DownloadSetting;
import com.ss.android.socialbase.downloader.utils.DownloadDirUtils;
import com.ss.android.socialbase.downloader.utils.DownloadUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.lang.ref.SoftReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class DownloadHelper {
    public long adId;
    public JSONObject downloadExtraInfo = new JSONObject();
    public boolean mHasSendFileStatusEvent = false;
    public OnProgressReceivedListener mProgressReceivedListener;
    public OnReceiveRealStartDownloadReceivedListener mReceiveRealStartDownloadReceivedListener;
    public NativeDownloadModel nativeDownloadModel;

    public interface OnProgressReceivedListener {
        void onReceivedProgress(DownloadInfo downloadInfo, boolean z);
    }

    public interface OnReceiveRealStartDownloadReceivedListener {
        void onReceivedRealStartDownload(DownloadInfo downloadInfo, NativeDownloadModel nativeDownloadModel);
    }

    private void sendRealStartDownloadForNoWifi() {
        if (this.mReceiveRealStartDownloadReceivedListener == null) {
            this.mReceiveRealStartDownloadReceivedListener = new OnReceiveRealStartDownloadReceivedListener() { // from class: X.11Z3
                @Override // com.ss.android.downloadlib.addownload.DownloadHelper.OnReceiveRealStartDownloadReceivedListener
                public final void onReceivedRealStartDownload(DownloadInfo downloadInfo, NativeDownloadModel nativeDownloadModel) throws JSONException {
                    DownloadHelper.lambda$sendRealStartDownloadForNoWifi$1(downloadInfo, nativeDownloadModel);
                }
            };
        }
    }

    public void sendClickStartEventAfterReceivedProgress() {
        if (this.mProgressReceivedListener == null) {
            this.mProgressReceivedListener = new OnProgressReceivedListener() { // from class: X.11Z8
                @Override // com.ss.android.downloadlib.addownload.DownloadHelper.OnProgressReceivedListener
                public final void onReceivedProgress(DownloadInfo downloadInfo, boolean z) throws JSONException {
                    this.LIZ.lambda$sendClickStartEventAfterReceivedProgress$0(downloadInfo, z);
                }
            };
        }
    }

    public static class AppDownloadListener extends AbsDownloadExtListener {
        public WeakHandler mUiMessageHandler;

        public AppDownloadListener(WeakHandler weakHandler) {
            this.mUiMessageHandler = weakHandler;
        }

        @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
        public void onCanceled(DownloadInfo downloadInfo) {
            sendUiChangeMessage(downloadInfo, -4);
        }

        @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
        public void onPause(DownloadInfo downloadInfo) {
            sendUiChangeMessage(downloadInfo, -2);
        }

        @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
        public void onPrepare(DownloadInfo downloadInfo) {
            sendUiChangeMessage(downloadInfo, 1);
        }

        @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
        public void onProgress(DownloadInfo downloadInfo) {
            sendUiChangeMessage(downloadInfo, 4);
        }

        @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
        public void onStart(DownloadInfo downloadInfo) {
            sendUiChangeMessage(downloadInfo, 2);
        }

        @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
        public void onSuccessed(DownloadInfo downloadInfo) {
            sendUiChangeMessage(downloadInfo, -3);
        }

        @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadExtListener, com.ss.android.socialbase.downloader.depend.IDownloadExtListener
        public void onWaitingDownloadCompleteHandler(DownloadInfo downloadInfo) {
            sendUiChangeMessage(downloadInfo, 11);
        }

        @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
        public void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
            sendUiChangeMessage(downloadInfo, -1);
        }

        private void sendUiChangeMessage(DownloadInfo downloadInfo, int i) {
            Message messageObtain = Message.obtain();
            messageObtain.what = 3;
            messageObtain.obj = downloadInfo;
            messageObtain.arg1 = i;
            this.mUiMessageHandler.sendMessage(messageObtain);
        }
    }

    public void resetData(DownloadInfo downloadInfo) {
        this.mHasSendFileStatusEvent = false;
        sendClickStartWhenUnbind(downloadInfo);
    }

    public static boolean canOpenMarketJudgeByServer(ComplianceResult complianceResult) {
        if (complianceResult == null || complianceResult.getAppstorePermit() != 1 || !MarketOnlineStatusChecker.isApkInMarket(complianceResult.getMarketOnlineStatus())) {
            return false;
        }
        return true;
    }

    private boolean hasDownloadSuccessful(DownloadInfo downloadInfo) {
        if (downloadInfo != null && downloadInfo.getStatus() == -3 && DownloadUtils.isFileExist(downloadInfo.getSavePath(), downloadInfo.getName())) {
            return true;
        }
        return false;
    }

    public void setAdId(long j) {
        this.adId = j;
        NativeDownloadModel nativeDownloadModel = ModelManager.getInstance().getNativeDownloadModel(j);
        this.nativeDownloadModel = nativeDownloadModel;
        if (nativeDownloadModel == null || nativeDownloadModel.notValid()) {
            TTDownloaderMonitor.inst().monitorDataError("setAdId ModelBox notValid");
        }
    }

    public boolean shouldStartInstallView(DownloadInfo downloadInfo) {
        if (!ToolUtils.isInstalledApp(this.nativeDownloadModel.getModel()) && hasDownloadSuccessful(downloadInfo)) {
            return true;
        }
        return false;
    }

    private void checkPermission(final IPermissionCallback iPermissionCallback) {
        String str;
        if (DownloadFileUtils.isScopedStorage() && !PermissionUtils.hasPermission("android.permission.WRITE_EXTERNAL_STORAGE")) {
            if (PermissionUtils.whetherNeedOptReadWritePermission()) {
                if (ToolUtils.checkWritePermission(true)) {
                    if (iPermissionCallback != null) {
                        iPermissionCallback.onGranted();
                        return;
                    }
                    return;
                }
                str = "android.permission.READ_MEDIA_IMAGES";
            } else {
                str = "android.permission.READ_EXTERNAL_STORAGE";
            }
            PermissionUtils.request(new String[]{str}, new PermissionUtils.Listener() { // from class: com.ss.android.downloadlib.addownload.DownloadHelper.3
                @Override // com.ss.android.downloadlib.utils.PermissionUtils.Listener
                public void onGranted() {
                    IPermissionCallback iPermissionCallback2 = iPermissionCallback;
                    if (iPermissionCallback2 != null) {
                        iPermissionCallback2.onGranted();
                    }
                }

                @Override // com.ss.android.downloadlib.utils.PermissionUtils.Listener
                public void onDenied(String str2) {
                    IPermissionCallback iPermissionCallback2 = iPermissionCallback;
                    if (iPermissionCallback2 != null) {
                        iPermissionCallback2.onDenied(str2);
                    }
                }
            });
            return;
        }
        if (iPermissionCallback != null) {
            iPermissionCallback.onGranted();
        }
    }

    public void sendEventIfRecommend(DownloadInfo downloadInfo) {
        int i;
        if (DownloadInsideHelper.isRecommendAd(this.nativeDownloadModel.getModel()) && !this.mHasSendFileStatusEvent) {
            if (downloadInfo != null && ToolUtils.isDownloadFileExist(downloadInfo.getTargetFilePath())) {
                i = 1;
            } else {
                i = 2;
            }
            AdEventHandler.getInstance().sendRecommendEvent("file_status", i, this.nativeDownloadModel);
            this.mHasSendFileStatusEvent = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$startDownloadWithNewDownloader$2(DownloadCdnStats downloadCdnStats) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("cdn_is_ttnet", Boolean.valueOf(downloadCdnStats.isTTNet));
            jSONObject.putOpt("cdn_error_code", Integer.valueOf(downloadCdnStats.errorCode));
            jSONObject.putOpt("cdn_error_message", downloadCdnStats.errorMsg);
            jSONObject.putOpt("cdn_response_code", Integer.valueOf(downloadCdnStats.responseCode));
            jSONObject.putOpt("cdn_cache_hit", Boolean.valueOf(downloadCdnStats.cacheHit));
            jSONObject.putOpt("cdn_host", downloadCdnStats.host);
            jSONObject.putOpt("cdn_ip", downloadCdnStats.ip);
            AdEventHandler.getInstance().sendEvent("gamecp_cdn_performance", jSONObject, this.nativeDownloadModel);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dow1.add1.dow38", "lambda$startDownloadWithNewDownloader$2", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    private void sendStartDownloadToastAfterReceivedProgress(DownloadInfo downloadInfo) {
        if (downloadInfo != null) {
            boolean z = true;
            if (DownloadSetting.obtain(downloadInfo.getId()).optInt("delay_start_download_toast", 1) == 1) {
                if (downloadInfo.isIgnoreInterceptor() || downloadInfo.getInterceptFlag() != 0) {
                    z = false;
                }
                final IAdHostUIProvider iAdHostUIProvider = (IAdHostUIProvider) DownloadAdRuntimeProvider.getInnerService(IAdHostUIProvider.class);
                if (z && this.nativeDownloadModel.getModel() != null && this.nativeDownloadModel.getModel().isShowToast() && !TextUtils.isEmpty(this.nativeDownloadModel.getModel().getStartToast())) {
                    DownloadDispatcher.getInstance().getMainHandler().post(new Runnable() { // from class: com.ss.android.downloadlib.addownload.DownloadHelper.4
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            if (iAdHostUIProvider != null && !TextUtils.isEmpty(DownloadHelper.this.nativeDownloadModel.getModel().getStartToast())) {
                                iAdHostUIProvider.showToast(2, GlobalInfo.getContext(), DownloadHelper.this.nativeDownloadModel.getModel(), DownloadHelper.this.nativeDownloadModel.getModel().getStartToast(), null, 1);
                            }
                        }
                    });
                }
            }
        }
    }

    public void checkConditionBeforeDownload(final IPermissionCallback iPermissionCallback) {
        int iOptInt;
        JSONObject adSettingJson = DownloadSettingUtils.getAdSettingJson();
        if (adSettingJson != null) {
            iOptInt = adSettingJson.optInt("enable_request_permission_opt", 1);
        } else {
            iOptInt = 1;
        }
        if (TextUtils.isEmpty(this.nativeDownloadModel.getModel().getFilePath()) && iOptInt == 1) {
            iPermissionCallback.onGranted();
            return;
        }
        if (!TextUtils.isEmpty(this.nativeDownloadModel.getModel().getFilePath())) {
            String filePath = this.nativeDownloadModel.getModel().getFilePath();
            if (filePath.startsWith(Environment.getDataDirectory().getAbsolutePath())) {
                iPermissionCallback.onGranted();
                return;
            }
            try {
                if (filePath.startsWith(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(GlobalInfo.getContext()).getParent())) {
                    iPermissionCallback.onGranted();
                    return;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.dow1.add1.dow38", "checkConditionBeforeDownload", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        checkPermission(new IPermissionCallback() { // from class: com.ss.android.downloadlib.addownload.DownloadHelper.2
            @Override // com.ss.android.download.api.config.IPermissionCallback
            public void onGranted() {
                iPermissionCallback.onGranted();
            }

            @Override // com.ss.android.download.api.config.IPermissionCallback
            public void onDenied(final String str) {
                final IAdHostUIProvider iAdHostUIProvider = (IAdHostUIProvider) DownloadAdRuntimeProvider.getInnerService(IAdHostUIProvider.class);
                DownloadDispatcher.getInstance().getMainHandler().post(new Runnable() { // from class: com.ss.android.downloadlib.addownload.DownloadHelper.2.1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public void run() throws JSONException {
                        IAdHostUIProvider iAdHostUIProvider2 = iAdHostUIProvider;
                        if (iAdHostUIProvider2 != null) {
                            iAdHostUIProvider2.showToast(1, GlobalInfo.getContext(), DownloadHelper.this.nativeDownloadModel.getModel(), "您已禁止使用存储权限，请授权后再下载", null, 1);
                        }
                        AdEventHandler.getInstance().sendEvent(DownloadHelper.this.adId, 1);
                        iPermissionCallback.onDenied(str);
                    }
                });
            }
        });
    }

    public String getDefaultSavePath(NativeDownloadModel nativeDownloadModel) {
        try {
            if ((this.nativeDownloadModel.getModel().isAd() || DownloadInsideHelper.isGame(this.nativeDownloadModel.getModel())) && !DownloadFileUtils.isScopedStorage() && (DownloadSettingUtils.getSetting(nativeDownloadModel).optInt("fix_download_save_path_error", 0) == 0 || Build.VERSION.SDK_INT < 29)) {
                return DownloadDirUtils.getDefaultExtPublicPath();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dow1.add1.dow38", "getDefaultSavePath", "java/lang/Exception", ProfileManager.VERSION);
        }
        TTDownloadSettingsModel tTDownloadSettingsModel = TTDownloadSettingsAdapter.INSTANCE.get();
        if (this.nativeDownloadModel.getModel().isAd() && tTDownloadSettingsModel != null && tTDownloadSettingsModel.getEnableBusinessDownloadFile() == 1) {
            String businessPrivatePath = DirUtils.getBusinessPrivatePath();
            if (!TextUtils.isEmpty(businessPrivatePath)) {
                return businessPrivatePath;
            }
        }
        return DownloadDirUtils.getDefaultExtPrivatePath();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void sendClickStartWhenUnbind(com.ss.android.socialbase.downloader.model.DownloadInfo r8) {
        /*
            r7 = this;
            com.ss.android.downloadlib.addownload.model.ModelManager r0 = com.ss.android.downloadlib.addownload.model.ModelManager.getInstance()
            com.ss.android.downloadad.api.model.NativeDownloadModel r6 = r0.getNativeModelByInfo(r8)
            r5 = 1
            r4 = 0
            if (r8 == 0) goto L44
            boolean r0 = r8.isOnlyWifi()
            if (r0 == 0) goto L40
            boolean r0 = com.ss.android.downloadlib.utils.ToolUtils.checkWhetherWifi()
            if (r0 != 0) goto L40
            r1 = 1
        L19:
            if (r6 == 0) goto L44
            boolean r0 = r6.isFromGameUnionLive()
            if (r0 == 0) goto L44
            boolean r0 = r6.isEnableClickStartOptForGameUnion()
            if (r0 == 0) goto L44
            if (r1 == 0) goto L44
            com.ss.android.downloadlib.utils.TTDownloaderLogger r3 = com.ss.android.downloadlib.utils.TTDownloaderLogger.INSTANCE
            java.lang.String r2 = "sendClickStartWhenUnbind"
            java.lang.String r1 = "联运场景在unbind的时机发送click_start埋点,可能存在1013问题"
            java.lang.String r0 = "DownloadHelper"
            r3.innerLogD(r0, r2, r1)
            r7.sendRealStartDownloadForNoWifi()
            java.util.concurrent.atomic.AtomicBoolean r0 = r6.hasInterceptClickStartByNoWifi
            r0.compareAndSet(r4, r5)
        L3c:
            r7.doSendClickStartEvent(r8, r6, r5)
            return
        L40:
            r1 = 0
            if (r8 == 0) goto L44
            goto L19
        L44:
            r5 = 0
            goto L3c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.downloadlib.addownload.DownloadHelper.sendClickStartWhenUnbind(com.ss.android.socialbase.downloader.model.DownloadInfo):void");
    }

    public boolean shouldOpenWeb(boolean z) {
        IAdSDKSettingsProvider iAdSDKSettingsProvider = (IAdSDKSettingsProvider) DownloadAdRuntimeProvider.getInnerService(IAdSDKSettingsProvider.class);
        if (z) {
            if (this.nativeDownloadModel.getController().getDownloadMode() == 4) {
                TTDownloaderLogger.INSTANCE.innerLogD("DownloadHelper", "shouldOpenWeb", "广告本身的配置需要跳落地页");
                return true;
            }
            if (this.nativeDownloadModel.isAd() && !this.nativeDownloadModel.getEvent().hasShowPkgInfo() && DownloadSettingUtils.getSetting(this.nativeDownloadModel.getModel()).optInt("disable_feed_download") == 1 && this.nativeDownloadModel.getController().getDownloadMode() == 0) {
                TTDownloaderLogger.INSTANCE.innerLogD("DownloadHelper", "shouldOpenWeb", "外卡，未披露五要素，命中强管控开关需要跳落地页");
                return true;
            }
            if (this.nativeDownloadModel.getController().getDownloadMode() == 2 && iAdSDKSettingsProvider != null && iAdSDKSettingsProvider.getTTDownloaderAdSettings().optInt("disable_smartisan_market", 1) == 1 && RomUtils.isSmartisan()) {
                TTDownloaderLogger.INSTANCE.innerLogD("DownloadHelper", "shouldOpenWeb", "锤子手机的适配");
                return true;
            }
            if (this.nativeDownloadModel.isAd() && isMarketDownloadAd(this.nativeDownloadModel.getController(), this.nativeDownloadModel.getComplianceItem()) && !MarketOnlineStatusChecker.isApkInMarket(this.nativeDownloadModel.getComplianceItem().getMarketOnlineStatus())) {
                TTDownloaderLogger.INSTANCE.innerLogD("DownloadHelper", "shouldOpenWeb", "非落地页场景，商店直投类广告但应用未在应用商店上架，切换到渠道包下载");
                return true;
            }
            return false;
        }
        return false;
    }

    public String getFileSavePath(DownloadSetting downloadSetting) throws Throwable {
        boolean z;
        int i;
        DownloadInfo appDownloadInfo = AppDownloader.getInstance().getAppDownloadInfo(GlobalInfo.getContext(), this.nativeDownloadModel.getModel().getDownloadUrl());
        if (!TextUtils.isEmpty(this.nativeDownloadModel.getModel().getFilePath())) {
            if (!DownloadFileUtils.isScopedStorage() || (!DownloadFileUtils.isMediaUri(this.nativeDownloadModel.getModel().getFilePath()) && !DownloadFileUtils.isFilePathInExternalPublicDir(this.nativeDownloadModel.getModel().getFilePath()))) {
                return this.nativeDownloadModel.getModel().getFilePath();
            }
            if (DownloadFileUtils.checkUriInsert(this.nativeDownloadModel.getModel().getFilePath())) {
                return this.nativeDownloadModel.getModel().getFilePath();
            }
        }
        if (!DownloadFileUtils.isScopedStorage() && !ToolUtils.checkWritePermission()) {
            z = false;
        } else {
            z = true;
        }
        String defaultExtPrivatePath = DownloadDirUtils.getDefaultExtPrivatePath();
        TTDownloadSettingsModel tTDownloadSettingsModel = TTDownloadSettingsAdapter.INSTANCE.get();
        if (this.nativeDownloadModel.getModel().isAd() && tTDownloadSettingsModel != null && tTDownloadSettingsModel.getEnableBusinessDownloadFile() == 1) {
            String businessPrivatePath = DirUtils.getBusinessPrivatePath();
            if (!TextUtils.isEmpty(businessPrivatePath)) {
                defaultExtPrivatePath = businessPrivatePath;
            }
        }
        String validName = AppDownloadUtils.getValidName(this.nativeDownloadModel.getModel().getDownloadUrl(), this.nativeDownloadModel.getModel().getFileName(), this.nativeDownloadModel.getModel().getMimeType());
        if (appDownloadInfo != null && !TextUtils.isEmpty(appDownloadInfo.getSavePath())) {
            if (DownloadSettingUtils.getSetting(this.nativeDownloadModel).optInt("fix_existed_download_save_path_error", 0) == 1 && !DownloadFileUtils.checkUriInsert(appDownloadInfo.getSavePath()) && Build.VERSION.SDK_INT >= 29 && DownloadFileUtils.isFilePathInExternalPublicDir(appDownloadInfo.getSavePath())) {
                JSONObject jSONObject = new JSONObject();
                Downloader.getInstance(DownloadComponentManager.getAppContext()).cancel(appDownloadInfo.getId(), false);
                String defaultSavePath = getDefaultSavePath(this.nativeDownloadModel);
                ToolUtils.safePut(jSONObject, "existed_invalid_download_save_path", appDownloadInfo.getSavePath());
                AdEventHandler.getInstance().sendUserEvent("bdal_do_delete_invalid_download_task", jSONObject, this.nativeDownloadModel);
                return defaultSavePath;
            }
            String savePath = appDownloadInfo.getSavePath();
            if (Build.VERSION.SDK_INT >= 29 && z && DownloadFileUtils.isMediaUri(savePath)) {
                if (DownloadFileUtils.checkUriInsert(savePath)) {
                    return savePath;
                }
                Uri uriAtLeastQ = DownloadFileUtils.getUriAtLeastQ(MediaStore.Downloads.EXTERNAL_CONTENT_URI, Environment.DIRECTORY_DOWNLOADS, validName, DownloadInsideHelper.getMimeType(this.nativeDownloadModel.getModel()));
                if (uriAtLeastQ != null) {
                    return uriAtLeastQ.toString();
                }
            } else {
                if (z || savePath.startsWith(Environment.getDataDirectory().getAbsolutePath())) {
                    return savePath;
                }
                try {
                    if (!TextUtils.isEmpty(defaultExtPrivatePath)) {
                        if (savePath.startsWith(defaultExtPrivatePath)) {
                            return savePath;
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.dow1.add1.dow38", "getFileSavePath", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
            Downloader.getInstance(DownloadComponentManager.getAppContext()).cancel(appDownloadInfo.getId());
        }
        JSONObject jSONObject2 = new JSONObject();
        if (z) {
            i = 1;
        } else {
            i = 2;
        }
        try {
            jSONObject2.putOpt("ttdownloader_code", Integer.valueOf(i));
        } catch (JSONException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.dow1.add1.dow38", "getFileSavePath", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
        AdEventHandler.getInstance().sendUnityEvent("label_external_permission", jSONObject2, this.nativeDownloadModel);
        String defaultSavePath2 = getDefaultSavePath(this.nativeDownloadModel);
        int savePathType = DownloadSettingUtils.getSavePathType(downloadSetting);
        if (savePathType != 0) {
            if (savePathType == 4 || (!z && savePathType == 2)) {
                File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(GlobalInfo.getContext());
                if (!fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir.exists()) {
                    fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir.mkdirs();
                }
                if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir.exists()) {
                    return fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir.getAbsolutePath();
                }
            } else if ((savePathType == 3 || (!z && savePathType == 1)) && !TextUtils.isEmpty(defaultExtPrivatePath)) {
                return defaultExtPrivatePath;
            }
        }
        return defaultSavePath2;
    }

    private void getRealStartDownloadEvent(DownloadInfo downloadInfo, NativeDownloadModel nativeDownloadModel) {
        OnReceiveRealStartDownloadReceivedListener onReceiveRealStartDownloadReceivedListener = this.mReceiveRealStartDownloadReceivedListener;
        if (onReceiveRealStartDownloadReceivedListener != null) {
            onReceiveRealStartDownloadReceivedListener.onReceivedRealStartDownload(downloadInfo, nativeDownloadModel);
            this.mReceiveRealStartDownloadReceivedListener = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$sendClickStartEventAfterReceivedProgress$0(DownloadInfo downloadInfo, boolean z) throws JSONException {
        AdEventHandler.getInstance().sendEvent(this.adId, 2, downloadInfo, z);
        sendStartDownloadToastAfterReceivedProgress(downloadInfo);
    }

    public static /* synthetic */ void lambda$sendRealStartDownloadForNoWifi$1(DownloadInfo downloadInfo, NativeDownloadModel nativeDownloadModel) throws JSONException {
        AdEventHandler.getInstance().sendUnityEvent("real_start_download_for_no_wifi", new JSONObject(), nativeDownloadModel, 3);
    }

    public static boolean isMarketDownloadAd(DownloadController downloadController, ComplianceDataItem complianceDataItem) {
        if ((downloadController != null && downloadController.getDownloadMode() == 2) || (complianceDataItem != null && complianceDataItem.getAppStorePermit() == 1)) {
            return true;
        }
        return false;
    }

    public static void setPackageName(NativeDownloadModel nativeDownloadModel, String str) {
        DownloadModel downloadModel = ModelManager.getInstance().getDownloadModel(nativeDownloadModel.getId());
        if (downloadModel instanceof AdDownloadModel) {
            ((AdDownloadModel) downloadModel).setPackageName(str);
        }
        nativeDownloadModel.getModel().setPackageName(str);
    }

    public static <T> List<T> getDownloadListeners(Class<T> cls, Map<Integer, Object> map) {
        ArrayList arrayList = new ArrayList();
        if (map != null && !map.isEmpty()) {
            for (Object obj : map.values()) {
                if (cls.isInstance(obj)) {
                    arrayList.add(cls.cast(obj));
                } else if (obj instanceof SoftReference) {
                    SoftReference softReference = (SoftReference) obj;
                    if (cls.isInstance(softReference.get())) {
                        arrayList.add(cls.cast(softReference.get()));
                    }
                }
            }
        }
        return arrayList;
    }

    public void sendEventWithNewDownloader(DownloadInfo downloadInfo, boolean z) {
        if (this.nativeDownloadModel.getModel() != null && downloadInfo != null && downloadInfo.getId() != 0) {
            int status = downloadInfo.getStatus();
            if (status == -1 || status == -4 || DownloadInsideHelper.isRecommendAd(this.nativeDownloadModel.getModel())) {
                AdEventHandler.getInstance().sendClickEvent(this.adId, 2);
            } else if (z && ClickEventHelper.getInstance().sendClickEventWithClickButton() && (status == -2 || status == -3)) {
                AdEventHandler.getInstance().sendClickEvent(this.adId, 2);
            }
            NativeDownloadModel nativeModelByInfo = ModelManager.getInstance().getNativeModelByInfo(downloadInfo);
            switch (status) {
                case DownloadStatus.CANCELED /* -4 */:
                case -1:
                    sendClickStartEventAfterReceivedProgress();
                    DownloadInsideHelper.handleNoWifiErrorForGameUnion(downloadInfo, nativeModelByInfo, this, status);
                    break;
                case -3:
                    if (ToolUtils.isInstalledApp(this.nativeDownloadModel.getModel())) {
                        TTDownloaderMonitor.inst().monitorPathError("SUCCESSED isInstalledApp");
                        break;
                    } else {
                        AdEventHandler.getInstance().sendEvent(this.adId, 5, downloadInfo);
                        if (z && ClickEventHelper.getInstance().sendClicEventkWithIdAndReqId() && !ClickEventHelper.getInstance().hasClickRecord(this.adId, this.nativeDownloadModel.getModel().getLogExtra())) {
                            AdEventHandler.getInstance().sendClickEvent(this.adId, 2);
                            break;
                        }
                    }
                    break;
                case -2:
                    AdEventHandler.getInstance().sendEvent(this.adId, 4, downloadInfo);
                    if (z && ClickEventHelper.getInstance().sendClicEventkWithIdAndReqId() && !ClickEventHelper.getInstance().hasClickRecord(this.adId, this.nativeDownloadModel.getModel().getLogExtra())) {
                        AdEventHandler.getInstance().sendClickEvent(this.adId, 2);
                        break;
                    }
                    break;
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 7:
                case 8:
                    AdEventHandler.getInstance().sendEvent(this.adId, 3, downloadInfo);
                    break;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:133:0x04d5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public int startDownloadWithNewDownloader(android.content.Context r21, com.ss.android.socialbase.downloader.depend.IDownloadListener r22) {
        /*
            Method dump skipped, instructions count: 1301
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.downloadlib.addownload.DownloadHelper.startDownloadWithNewDownloader(android.content.Context, com.ss.android.socialbase.downloader.depend.IDownloadListener):int");
    }

    private void doSendClickStartEvent(DownloadInfo downloadInfo, NativeDownloadModel nativeDownloadModel, boolean z) {
        OnProgressReceivedListener onProgressReceivedListener = this.mProgressReceivedListener;
        if (onProgressReceivedListener != null) {
            onProgressReceivedListener.onReceivedProgress(downloadInfo, z);
            this.mProgressReceivedListener = null;
        }
    }

    public boolean handleOrderDownload(int i, boolean z, CommonDownloadHandler commonDownloadHandler) {
        final IAdHostUIProvider iAdHostUIProvider = (IAdHostUIProvider) DownloadAdRuntimeProvider.getInnerService(IAdHostUIProvider.class);
        boolean z2 = false;
        if (DownloadInsideHelper.shouldOrderDownload(i, this.nativeDownloadModel.getModel())) {
            TTDownloaderLogger tTDownloaderLogger = TTDownloaderLogger.INSTANCE;
            tTDownloaderLogger.innerLogD("DownloadHelper", "handleOrderDownload", "进入SDK内部的预约下载广告入口");
            NativeDownloadModel nativeDownloadModel = ModelManager.getInstance().getNativeDownloadModel(this.nativeDownloadModel.getId());
            if (this.nativeDownloadModel.getModel().getCallScene() != 9 && this.nativeDownloadModel.getModel().getCallScene() != 10 && (nativeDownloadModel == null || nativeDownloadModel.getDownloadFinishDate() == 0)) {
                z2 = true;
                if (z) {
                    tTDownloaderLogger.innerLogD("DownloadHelper", "handleOrderDownload", "预约的外卡场景");
                    if (DownloadSettingUtils.getSetting(this.nativeDownloadModel).optInt("change_order_feed_to_lp") != 1) {
                        if (this.nativeDownloadModel.isAd() && !this.nativeDownloadModel.getEvent().hasShowPkgInfo() && commonDownloadHandler != null && DownloadSettingUtils.getSetting(this.nativeDownloadModel).optInt("strict_feed_order", 1) == 1) {
                            AdEventHandler.getInstance().sendClickEvent(this.nativeDownloadModel.getId(), i);
                            commonDownloadHandler.openLandingPage();
                            tTDownloaderLogger.innerLogD("DownloadHelper", "handleOrderDownload", "预约处理case1，跳落地页");
                            return true;
                        }
                        tTDownloaderLogger.innerLogD("DownloadHelper", "handleOrderDownload", "外卡，命中SDK内预约处理逻辑");
                        OrderDownloader.getInstance().orderDownloadInSdk(this.nativeDownloadModel.getModel());
                        return true;
                    }
                    if (commonDownloadHandler != null) {
                        AdEventHandler.getInstance().sendClickEvent(this.nativeDownloadModel.getId(), i);
                        commonDownloadHandler.openLandingPage();
                        tTDownloaderLogger.innerLogD("DownloadHelper", "handleOrderDownload", "预约处理case2,跳落地页");
                        return true;
                    }
                } else {
                    tTDownloaderLogger.innerLogD("DownloadHelper", "handleOrderDownload", "预约的落地页场景");
                    if (commonDownloadHandler != null && AdLpComplianceManager.getInstance().shouldRequestComplianceInfo(commonDownloadHandler.getContext(), this.nativeDownloadModel.getModel(), this.nativeDownloadModel.getController(), this.nativeDownloadModel.getComplianceItem())) {
                        DownloadDispatcher.getInstance().getMainHandler().post(new Runnable() { // from class: com.ss.android.downloadlib.addownload.DownloadHelper.1
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public void run() {
                                IAdHostUIProvider iAdHostUIProvider2 = iAdHostUIProvider;
                                if (iAdHostUIProvider2 != null) {
                                    iAdHostUIProvider2.showToast(11, GlobalInfo.getContext(), null, "请点击界面内按钮进行预约", null, 0);
                                }
                            }
                        });
                        return true;
                    }
                    tTDownloaderLogger.innerLogD("DownloadHelper", "handleOrderDownload", "落地页，命中SDK内预约处理逻辑");
                    OrderDownloader.getInstance().orderDownloadInSdk(this.nativeDownloadModel.getModel());
                    return true;
                }
            }
        }
        return z2;
    }

    public void handleUiChangeMessage(Message message, DownloadShortInfo downloadShortInfo, Map<Integer, Object> map) {
        int curBytes;
        boolean z;
        if (message != null && message.what == 3) {
            DownloadInfo downloadInfo = (DownloadInfo) message.obj;
            int i = message.arg1;
            boolean z2 = false;
            if (i == 1) {
                TTDownloaderLogger.INSTANCE.innerLogD("DownloadHelper", "handleUiChangeMessage", "底层库回调状态为prepare");
            } else if (i == 6) {
                TTDownloaderLogger.INSTANCE.innerLogD("DownloadHelper", "handleUiChangeMessage", "底层库回调状态为first start");
            } else if (i == 2) {
                TTDownloaderLogger.INSTANCE.innerLogD("DownloadHelper", "handleUiChangeMessage", "底层库回调状态为start");
                if (downloadInfo.getIsFirstDownload()) {
                    DownloadDispatcher.getInstance().notifyDownloadStart(this.nativeDownloadModel.getModel(), this.nativeDownloadModel.getController(), this.nativeDownloadModel.getEvent());
                    downloadInfo.setFirstDownload(false);
                }
                AdEventHandler.getInstance().sendDownloadResumeEvent(downloadInfo);
            }
            downloadShortInfo.updateFromNewDownloadInfo(downloadInfo);
            NativeDownloadModel nativeModelByInfo = ModelManager.getInstance().getNativeModelByInfo(downloadInfo);
            if (nativeModelByInfo != null) {
                if (nativeModelByInfo.hasInterceptClickStartByNoWifi.get()) {
                    TTDownloaderLogger.INSTANCE.innerLogD("DownloadHelper", "handleUiChangeMessage", "检测到冷启之前,有因1013导致有click_start埋点但没有真正开始下载的场景,尝试注册监听");
                    sendRealStartDownloadForNoWifi();
                }
                downloadShortInfo.updateFromNativeDownloadModel(nativeModelByInfo);
            }
            DownloadPercentHelper.handleDownloadShortInfoSize(downloadShortInfo);
            int notificationType = AppDownloadUtils.getNotificationType(downloadInfo.getStatus());
            long totalBytes = downloadInfo.getTotalBytes();
            if (totalBytes > 0) {
                curBytes = (int) ((downloadInfo.getCurBytes() * 100) / totalBytes);
                downloadShortInfo.realPercent = curBytes;
            } else {
                curBytes = 0;
            }
            if (nativeModelByInfo != null && nativeModelByInfo.isFromGameUnionLive() && nativeModelByInfo.isEnableClickStartOptForGameUnion() && downloadInfo.isOnlyWifi() && !ToolUtils.checkWhetherWifi()) {
                TTDownloaderLogger.INSTANCE.innerLogD("DownloadHelper", "handleUiChangeMessage", "联运场景发送click_start埋点逻辑优化, 检测仅wifi允许下载但当前非wifi（1013）,回调该时机");
                sendRealStartDownloadForNoWifi();
                nativeModelByInfo.hasInterceptClickStartByNoWifi.compareAndSet(false, true);
                z = true;
            } else {
                z = false;
            }
            doSendClickStartEvent(downloadInfo, nativeModelByInfo, z);
            if (downloadInfo.getCurBytes() > 0 && nativeModelByInfo != null && nativeModelByInfo.hasRealStartDownload.compareAndSet(false, true) && nativeModelByInfo.isFromGameUnionLive() && nativeModelByInfo.isEnableClickStartOptForGameUnion()) {
                TTDownloaderLogger.INSTANCE.innerLogD("DownloadHelper", "handleUiChangeMessage", "联运场景发送click_start埋点逻辑优化,检测到因1013导致没有真正开始下载的任务,真正有了进度回调,可以认为是开始下载,回调该时机");
                getRealStartDownloadEvent(downloadInfo, nativeModelByInfo);
            }
            for (DownloadStatusChangeListener downloadStatusChangeListener : getDownloadListeners(DownloadStatusChangeListener.class, map)) {
                if (notificationType != 1) {
                    if (notificationType != 2) {
                        if (notificationType != 3) {
                            if (notificationType == 4 && (downloadStatusChangeListener instanceof AbsDownloadStatusChangeListener)) {
                                ((AbsDownloadStatusChangeListener) downloadStatusChangeListener).onPrepare(downloadShortInfo, DownloadPercentHelper.handlePercent(downloadInfo.getId(), curBytes, totalBytes));
                            }
                        } else if (downloadInfo.getStatus() == -4) {
                            downloadStatusChangeListener.onIdle();
                        } else if (downloadInfo.getStatus() == -1) {
                            downloadStatusChangeListener.onDownloadFailed(downloadShortInfo);
                            if (nativeModelByInfo != null && DownloadInsideHelper.checkTaskQueueOptOpen(nativeModelByInfo)) {
                                DownloadTaskQueueManagementManager.getInstance().handleDownloadFailed(nativeModelByInfo);
                            }
                        } else if (downloadInfo.getStatus() == -3) {
                            if (ToolUtils.isInstalledApp(this.nativeDownloadModel.getModel())) {
                                downloadStatusChangeListener.onInstalled(downloadShortInfo);
                            } else {
                                downloadStatusChangeListener.onDownloadFinished(downloadShortInfo);
                            }
                        }
                    } else {
                        downloadStatusChangeListener.onDownloadPaused(downloadShortInfo, DownloadPercentHelper.handlePercent(downloadInfo.getId(), curBytes, totalBytes));
                        if (nativeModelByInfo != null && downloadInfo.isPauseByNotification()) {
                            nativeModelByInfo.setIsActionManually(1);
                            boolean zCheckTaskQueueOptOpen = DownloadInsideHelper.checkTaskQueueOptOpen(nativeModelByInfo);
                            downloadInfo.setPauseByNotification(z2);
                            if (zCheckTaskQueueOptOpen) {
                                DownloadTaskQueueManagementManager.getInstance().handleDownloadPause(nativeModelByInfo);
                            }
                        }
                    }
                } else if (downloadInfo.getStatus() != 11) {
                    if (nativeModelByInfo != null && downloadInfo.getStatus() != 4 && DownloadInsideHelper.checkTaskQueueOptOpen(nativeModelByInfo) && nativeModelByInfo.getActionManually() != 0) {
                        DownloadTaskQueueManagementManager.getInstance().handleDownloadContinue(nativeModelByInfo);
                    }
                    downloadStatusChangeListener.onDownloadActive(downloadShortInfo, DownloadPercentHelper.handlePercent(downloadInfo.getId(), curBytes, totalBytes));
                } else {
                    Iterator it = getDownloadListeners(DownloadStatusChangeListener2.class, map).iterator();
                    while (it.hasNext()) {
                        ((DownloadStatusChangeListener2) it.next()).onWaitingDownloadCompleteHandler(downloadInfo);
                    }
                }
                z2 = false;
            }
        }
    }

    public void refreshUIFromDownloadInfo(DownloadInfo downloadInfo, DownloadShortInfo downloadShortInfo, List<DownloadStatusChangeListener> list, boolean z) {
        int curBytes;
        if (list.isEmpty()) {
            return;
        }
        if (downloadInfo != null && downloadShortInfo != null) {
            try {
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.dow1.add1.dow38", "refreshUIFromDownloadInfo", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            if (downloadInfo.getTotalBytes() > 0) {
                curBytes = (int) ((downloadInfo.getCurBytes() * 100) / downloadInfo.getTotalBytes());
                if (curBytes < 0) {
                    curBytes = 0;
                }
            } else {
                curBytes = 0;
            }
            downloadShortInfo.updateFromNewDownloadInfo(downloadInfo);
            DownloadPercentHelper.handleDownloadShortInfoSize(downloadShortInfo);
            NativeDownloadModel nativeModelByInfo = ModelManager.getInstance().getNativeModelByInfo(downloadInfo);
            if (nativeModelByInfo != null) {
                downloadShortInfo.updateFromNativeDownloadModel(nativeModelByInfo);
            }
            for (DownloadStatusChangeListener downloadStatusChangeListener : list) {
                switch (downloadInfo.getStatus()) {
                    case DownloadStatus.CANCELED /* -4 */:
                    case 0:
                        if (z) {
                            downloadShortInfo.status = -3;
                            downloadStatusChangeListener.onInstalled(downloadShortInfo);
                            break;
                        } else {
                            downloadStatusChangeListener.onIdle();
                            break;
                        }
                    case -3:
                        if (z) {
                            downloadStatusChangeListener.onInstalled(downloadShortInfo);
                            break;
                        } else {
                            downloadStatusChangeListener.onDownloadFinished(downloadShortInfo);
                            break;
                        }
                    case -2:
                        TTDownloadSettingsModel tTDownloadSettingsModel = TTDownloadSettingsAdapter.INSTANCE.get();
                        if (tTDownloadSettingsModel != null && tTDownloadSettingsModel.getEnableFixDownloadPause() == 1 && z) {
                            downloadStatusChangeListener.onInstalled(downloadShortInfo);
                            break;
                        } else {
                            downloadStatusChangeListener.onDownloadPaused(downloadShortInfo, DownloadPercentHelper.handlePercent(downloadInfo.getId(), curBytes, downloadInfo.getTotalBytes()));
                            if (nativeModelByInfo == null || !downloadInfo.isPauseByNotification()) {
                                break;
                            } else {
                                nativeModelByInfo.setIsActionManually(1);
                                boolean zCheckTaskQueueOptOpen = DownloadInsideHelper.checkTaskQueueOptOpen(nativeModelByInfo);
                                downloadInfo.setPauseByNotification(false);
                                if (zCheckTaskQueueOptOpen) {
                                    DownloadTaskQueueManagementManager.getInstance().handleDownloadPause(nativeModelByInfo);
                                    break;
                                } else {
                                    break;
                                }
                            }
                        }
                        break;
                    case -1:
                        downloadStatusChangeListener.onDownloadFailed(downloadShortInfo);
                        if (nativeModelByInfo != null && DownloadInsideHelper.checkTaskQueueOptOpen(nativeModelByInfo) && nativeModelByInfo.getActionManually() != 0) {
                            DownloadTaskQueueManagementManager.getInstance().handleDownloadFailed(nativeModelByInfo);
                            break;
                        } else {
                            break;
                        }
                        break;
                    case 1:
                    case 2:
                    case 3:
                    case 4:
                    case 5:
                    case 7:
                    case 8:
                        if (nativeModelByInfo != null && downloadInfo.getStatus() != 4 && DownloadInsideHelper.checkTaskQueueOptOpen(nativeModelByInfo) && nativeModelByInfo.getActionManually() != 0) {
                            DownloadTaskQueueManagementManager.getInstance().handleDownloadContinue(nativeModelByInfo);
                        }
                        downloadStatusChangeListener.onDownloadActive(downloadShortInfo, DownloadPercentHelper.handlePercent(downloadInfo.getId(), curBytes, downloadInfo.getTotalBytes()));
                        break;
                    case 11:
                        if (downloadStatusChangeListener instanceof DownloadStatusChangeListener2) {
                            ((DownloadStatusChangeListener2) downloadStatusChangeListener).onWaitingDownloadCompleteHandler(downloadInfo);
                            break;
                        } else {
                            downloadStatusChangeListener.onDownloadActive(downloadShortInfo, DownloadPercentHelper.handlePercent(downloadInfo.getId(), curBytes, downloadInfo.getTotalBytes()));
                            break;
                        }
                }
            }
            return;
        }
        Iterator<DownloadStatusChangeListener> it = list.iterator();
        while (it.hasNext()) {
            it.next().onIdle();
        }
    }
}
