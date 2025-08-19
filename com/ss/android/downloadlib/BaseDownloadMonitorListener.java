package com.ss.android.downloadlib;

import android.os.Environment;
import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.download.api.download.DownloadModel;
import com.ss.android.download.api.runtime.IAdHostUIProvider;
import com.ss.android.download.api.runtime.IAdSDKSettingsProvider;
import com.ss.android.downloadad.api.model.NativeDownloadModel;
import com.ss.android.downloadlib.addownload.CleanSpaceHelper;
import com.ss.android.downloadlib.addownload.DownloadAdRuntimeProvider;
import com.ss.android.downloadlib.addownload.GlobalInfo;
import com.ss.android.downloadlib.addownload.model.ModelManager;
import com.ss.android.downloadlib.addownload.optimize.CleanSpaceTask;
import com.ss.android.downloadlib.event.AdEventHandler;
import com.ss.android.downloadlib.utils.DownloadSettingUtils;
import com.ss.android.downloadlib.utils.EventAppendUtils;
import com.ss.android.downloadlib.utils.TLogger;
import com.ss.android.downloadlib.utils.TTDownloaderLogger;
import com.ss.android.downloadlib.utils.ToolUtils;
import com.ss.android.socialbase.appdownloader.depend.IAppDownloadMonitorListener;
import com.ss.android.socialbase.downloader.common.AppStatusManager;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.setting.DownloadSetting;
import com.ss.android.socialbase.downloader.utils.DownloadUtils;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class BaseDownloadMonitorListener implements IAppDownloadMonitorListener {
    public static String TAG = "BaseDownloadMonitorListener";
    public Handler mMainHandler;

    public BaseDownloadMonitorListener() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "BaseDownloadMonitorListener_<init>_mMainHandler");
        this.mMainHandler = transmitHandler;
    }

    private void tryClearStorageSpace(DownloadInfo downloadInfo) {
        if (!DownloadSettingUtils.cleanSpaceEnable(downloadInfo.getId())) {
            return;
        }
        DownloadComponentManager.getInstance().submitIOTask(new CleanSpaceTask(downloadInfo));
    }

    private void showCleanDialogAfterInstallFailedByNoEnoughSpace(final DownloadInfo downloadInfo, final NativeDownloadModel nativeDownloadModel) {
        final long availableSpaceBytes = ToolUtils.getAvailableSpaceBytes(Environment.getDataDirectory(), -1L);
        long jMin = Math.min(524288000L, ToolUtils.getTotalSpaceBytes(Environment.getDataDirectory()) / 10);
        final long totalBytes = downloadInfo.getTotalBytes();
        final double d = (totalBytes * 2.5d) + jMin;
        if (availableSpaceBytes > -1 && totalBytes > -1) {
            double d2 = availableSpaceBytes;
            if (d2 < d && d - d2 > CleanSpaceHelper.getLastScanSpaceSize()) {
                CleanSpaceHelper.startScan(downloadInfo.getId());
            }
        }
        AppStatusManager.getInstance().registerAppSwitchListener(new AppStatusManager.AppStatusChangeListener() { // from class: com.ss.android.downloadlib.BaseDownloadMonitorListener.3
            @Override // com.ss.android.socialbase.downloader.common.AppStatusManager.AppStatusChangeListener
            public void onAppBackground() {
            }

            @Override // com.ss.android.socialbase.downloader.common.AppStatusManager.AppStatusChangeListener
            public void onAppForeground() throws JSONException {
                if (!ToolUtils.isInstalledApp(nativeDownloadModel)) {
                    long j = availableSpaceBytes;
                    if (j > -1 && totalBytes > -1 && j < d) {
                        AdEventHandler.getInstance().sendUnityEvent("clean_space_install", CleanSpaceHelper.getInstallExtJson("install_no_enough_space"), nativeDownloadModel);
                        if (CleanSpaceHelper.tryShowInstallFailCleanDialog(downloadInfo, ((long) d) - availableSpaceBytes)) {
                            AppStatusManager.getInstance().unregisterAppSwitchListener(this);
                            nativeDownloadModel.setHandleNoEnoughSpaceInstall(true);
                            return;
                        }
                        return;
                    }
                    return;
                }
                AppStatusManager.getInstance().unregisterAppSwitchListener(this);
            }
        });
    }

    @Override // com.ss.android.socialbase.appdownloader.depend.IAppDownloadMonitorListener
    public void onAppDownloadMonitorSend(DownloadInfo downloadInfo, BaseException baseException, int i) {
        BaseException baseException2;
        final DownloadModel downloadModel;
        if (downloadInfo == null) {
            return;
        }
        if (i == -1 && baseException != null) {
            JSONObject jSONObject = new JSONObject();
            EventAppendUtils.appendInfoJson(downloadInfo, jSONObject);
            AdDownloadCompletedEventHandlerImpl.monitorDownloadInfo(jSONObject, downloadInfo);
            ToolUtils.safePut(jSONObject, "fail_status", Integer.valueOf(baseException.getErrorCode()));
            ToolUtils.safePut(jSONObject, "fail_msg", baseException.getErrorMessage());
            TLogger.e("download_failed", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            TTDownloaderLogger.INSTANCE.innerLogE(TAG, "onAppDownloadMonitorSend", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        }
        NativeDownloadModel nativeModelByInfo = ModelManager.getInstance().getNativeModelByInfo(downloadInfo);
        if (nativeModelByInfo == null) {
            return;
        }
        final IAdHostUIProvider iAdHostUIProvider = (IAdHostUIProvider) DownloadAdRuntimeProvider.getInnerService(IAdHostUIProvider.class);
        IAdSDKSettingsProvider iAdSDKSettingsProvider = (IAdSDKSettingsProvider) DownloadAdRuntimeProvider.getInnerService(IAdSDKSettingsProvider.class);
        try {
            if (i == -1) {
                if (baseException != null) {
                    if (DownloadSetting.obtain(downloadInfo.getId()).optInt("toast_without_network", 0) == 1 && baseException.getErrorCode() == 1049) {
                        this.mMainHandler.post(new Runnable() { // from class: com.ss.android.downloadlib.BaseDownloadMonitorListener.1
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public void run() {
                                IAdHostUIProvider iAdHostUIProvider2 = iAdHostUIProvider;
                                if (iAdHostUIProvider2 != null) {
                                    iAdHostUIProvider2.showToast(5, GlobalInfo.getContext(), null, "无网络，请检查网络设置", null, 0);
                                }
                            }
                        });
                    }
                    if (DownloadUtils.isInsufficientSpaceError(baseException)) {
                        if (GlobalInfo.getCleanManager() != null) {
                            GlobalInfo.getCleanManager().setModelId(nativeModelByInfo.getId());
                        }
                        AdEventHandler.getInstance().sendUnityEvent("download_failed_for_space", nativeModelByInfo);
                        if (!nativeModelByInfo.isHandleNoEnoughSpaceDownload()) {
                            AdEventHandler.getInstance().sendUnityEvent("download_can_restart", nativeModelByInfo);
                            tryClearStorageSpace(downloadInfo);
                        }
                        if ((GlobalInfo.getCleanManager() == null || !GlobalInfo.getCleanManager().enableShowDownloadCleanDialog()) && (downloadModel = ModelManager.getInstance().getDownloadModel(nativeModelByInfo.getId())) != null && downloadModel.isShowToast()) {
                            final DownloadSetting downloadSettingObtain = DownloadSetting.obtain(downloadInfo.getId());
                            if (downloadSettingObtain.optInt("show_no_enough_space_toast", 0) == 1) {
                                this.mMainHandler.post(new Runnable() { // from class: com.ss.android.downloadlib.BaseDownloadMonitorListener.2
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public void run() {
                                        String strOptString = downloadSettingObtain.optString("no_enough_space_toast_text", "您的存储空间不足，请清理后再试");
                                        IAdHostUIProvider iAdHostUIProvider2 = iAdHostUIProvider;
                                        if (iAdHostUIProvider2 != null) {
                                            iAdHostUIProvider2.showToast(2, GlobalInfo.getContext(), downloadModel, strOptString, null, 0);
                                        }
                                    }
                                });
                            }
                        }
                    }
                    int iOptInt = LivePhotoEditExperiments.DEFAULT;
                    if (iAdSDKSettingsProvider != null) {
                        iOptInt = iAdSDKSettingsProvider.getTTDownloaderAdSettings().optInt("exception_msg_length", LivePhotoEditExperiments.DEFAULT);
                    }
                    baseException2 = new BaseException(baseException.getErrorCode(), ToolUtils.getFixLengthString(baseException.getMessage(), iOptInt));
                } else {
                    baseException2 = null;
                }
                AdEventHandler.getInstance().sendDownloadFailedEvent(downloadInfo, baseException2);
                DownloadDispatcher.getInstance().notifyDownloadFailed(downloadInfo, baseException, "");
                return;
            }
            if (i == -3) {
                AdDownloadCompletedEventHandlerImpl.onDownloadFinish(downloadInfo, nativeModelByInfo);
                return;
            }
            if (i == 2001) {
                AdDownloadCompletedEventHandlerImpl.getInstance().onAppJumpInstall(downloadInfo, nativeModelByInfo, 2001, baseException);
            } else if (i == 11) {
                AdDownloadCompletedEventHandlerImpl.getInstance().onAppJumpInstall(downloadInfo, nativeModelByInfo, Constants.ASSEMBLE_PUSH_RETRY_INTERVAL);
                if (!nativeModelByInfo.isHandleNoEnoughSpaceInstall()) {
                    showCleanDialogAfterInstallFailedByNoEnoughSpace(downloadInfo, nativeModelByInfo);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dow1.BaseDownloadMonitorListener", "oappdowmosen", "java/lang/Exception", ProfileManager.VERSION);
            GlobalInfo.getTTMonitor().monitorException(e, "onAppDownloadMonitorSend");
        }
    }
}
