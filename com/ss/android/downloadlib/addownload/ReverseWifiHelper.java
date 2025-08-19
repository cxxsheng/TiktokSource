package com.ss.android.downloadlib.addownload;

import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.download.api.runtime.IAdDownloadActionProvider;
import com.ss.android.download.api.runtime.IAdSDKSettingsProvider;
import com.ss.android.downloadad.api.model.NativeDownloadModel;
import com.ss.android.downloadlib.activity.TTDelegateActivity;
import com.ss.android.downloadlib.addownload.ReverseWifiHelper;
import com.ss.android.downloadlib.addownload.dialog.IDeleteBtnListener;
import com.ss.android.downloadlib.addownload.dialog.ISelectOperationListener;
import com.ss.android.downloadlib.addownload.pause.CancelPauseInterceptorManager;
import com.ss.android.downloadlib.addownload.pause.IPauseCallback;
import com.ss.android.downloadlib.event.AdEventHandler;
import com.ss.android.downloadlib.exception.TTDownloaderMonitor;
import com.ss.android.downloadlib.utils.DownloadSettingUtils;
import com.ss.android.downloadlib.utils.TTDownloaderLogger;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.socialbase.downloader.impls.RetryScheduler;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.utils.DownloadUtils;
import com.xiaomi.clientreport.data.Config;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class ReverseWifiHelper {
    public static final String TAG = "ReverseWifiHelper";
    public static IDeleteBtnListener sDeleteBtnListener;
    public static ISelectOperationListener sReverseWifiListener;

    public static boolean willPause(int i) {
        return i == 1 || i == 2 || i == 3 || i == 4 || i == 5 || i == 7 || i == 8;
    }

    public static IDeleteBtnListener getDeleteBtnListener() {
        return sDeleteBtnListener;
    }

    public static ISelectOperationListener getReverseWifiListener() {
        return sReverseWifiListener;
    }

    public static void setDeleteBtnListener(IDeleteBtnListener iDeleteBtnListener) {
        sDeleteBtnListener = iDeleteBtnListener;
    }

    public static void setReverseWifiListener(ISelectOperationListener iSelectOperationListener) {
        sReverseWifiListener = iSelectOperationListener;
    }

    public static String getDeleteBtnText(NativeDownloadModel nativeDownloadModel) {
        IAdSDKSettingsProvider iAdSDKSettingsProvider = (IAdSDKSettingsProvider) DownloadAdRuntimeProvider.getInnerService(IAdSDKSettingsProvider.class);
        String strOptString = DownloadSettingUtils.getSetting(nativeDownloadModel).optString("cancel_pause_optimise_new_button_text");
        if (!TextUtils.isEmpty(strOptString)) {
            return strOptString;
        }
        if (iAdSDKSettingsProvider == null) {
            return "管理";
        }
        return iAdSDKSettingsProvider.getTTDownloaderAdSettings().optString("cancel_pause_optimise_new_button_text", "管理");
    }

    public static /* synthetic */ void lambda$tryReverseWifi$0(Context context, NativeDownloadModel nativeDownloadModel, int i, int i2, int i3) throws JSONException {
        IDeleteBtnListener deleteBtnListener = CancelPauseInterceptorManager.getInstance().getDeleteBtnListener();
        if (deleteBtnListener != null) {
            deleteBtnListener.delete();
        } else {
            IAdDownloadActionProvider iAdDownloadActionProvider = (IAdDownloadActionProvider) DownloadAdRuntimeProvider.getInnerService(IAdDownloadActionProvider.class);
            if (iAdDownloadActionProvider != null) {
                iAdDownloadActionProvider.onJumpManagementPage(context, nativeDownloadModel.getModel(), nativeDownloadModel.getController(), nativeDownloadModel.getEvent());
            }
        }
        AdEventHandler.getInstance().sendUnityEvent("cancel_pause_reserve_wifi_delete", nativeDownloadModel);
        sendReserveWifiCancelUserEvent(i, i2, i3, nativeDownloadModel, "delete");
    }

    public static void sendReserveWifiCancelUserEvent(int i, int i2, int i3, NativeDownloadModel nativeDownloadModel, String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("pause_optimise_type", "reserve_wifi");
            jSONObject.putOpt("pause_optimise_action", str);
            jSONObject.putOpt("download_percent", Integer.valueOf(i));
            jSONObject.putOpt("download_current_bytes", Integer.valueOf(i2));
            jSONObject.putOpt("download_total_bytes", Integer.valueOf(i3));
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dow1.add1.rev15", "senres15wifcan1use", "org/json/JSONException", ProfileManager.VERSION);
            TTDownloaderLogger.INSTANCE.innerLogE(TAG, "sendReserveWifiCancelUserEvent", "在生成JSONObject的过程中发生了异常");
        }
        AdEventHandler.getInstance().sendUserEvent("bdal_cancel_pause_retain_optimise", jSONObject, nativeDownloadModel);
    }

    public static boolean tryReverseWifi(final NativeDownloadModel nativeDownloadModel, DownloadInfo downloadInfo, int i, final IPauseCallback iPauseCallback, final boolean z, boolean z2, final Context context) throws JSONException {
        boolean zPauseReserveOnWifiIsOpen;
        int i2;
        if (nativeDownloadModel == null) {
            TTDownloaderMonitor.inst().monitorDataError("tryReverseWifi nativeModel null");
            return false;
        }
        if (downloadInfo == null) {
            TTDownloaderMonitor.inst().monitorDataError("tryReverseWifi info null");
            return false;
        }
        final int id = downloadInfo.getId();
        if (z) {
            zPauseReserveOnWifiIsOpen = DownloadSettingUtils.pauseCancelReserveOnWifiIsOpen(nativeDownloadModel);
        } else {
            zPauseReserveOnWifiIsOpen = DownloadSettingUtils.pauseReserveOnWifiIsOpen(nativeDownloadModel);
        }
        JSONObject jSONObject = new JSONObject();
        if (zPauseReserveOnWifiIsOpen) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        try {
            jSONObject.putOpt("switch_status", Integer.valueOf(i2));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dow1.add1.rev15", "trrevwif", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        if (z) {
            AdEventHandler.getInstance().sendUnityEvent("cancel_pause_reserve_wifi_switch_status", jSONObject, nativeDownloadModel);
        } else {
            AdEventHandler.getInstance().sendUnityEvent("pause_reserve_wifi_switch_status", jSONObject, nativeDownloadModel);
        }
        if (!zPauseReserveOnWifiIsOpen || !willPause(i) || DownloadUtils.isWifi(GlobalInfo.getContext()) || downloadInfo.hasPauseReservedOnWifi()) {
            return false;
        }
        long currBytes = DownloadPercentHelper.getCurrBytes(downloadInfo.getId(), downloadInfo.getCurBytes(), downloadInfo.getTotalBytes());
        long totalBytes = downloadInfo.getTotalBytes();
        if (totalBytes == 0) {
            return false;
        }
        final int iHandlePercent = DownloadPercentHelper.handlePercent(downloadInfo.getId(), (int) ((100 * currBytes) / totalBytes), totalBytes);
        final int i3 = (int) (currBytes / Config.DEFAULT_MAX_FILE_LENGTH);
        setReverseWifiListener(new ISelectOperationListener() { // from class: com.ss.android.downloadlib.addownload.ReverseWifiHelper.1
            @Override // com.ss.android.downloadlib.addownload.dialog.ISelectOperationListener
            public void cancel() throws JSONException {
                ReverseWifiHelper.setReverseWifiListener(null);
                DownloadInfo downloadInfo2 = Downloader.getInstance(GlobalInfo.getContext()).getDownloadInfo(id);
                if (downloadInfo2 != null) {
                    downloadInfo2.stopPauseReserveOnWifi();
                }
                if (z) {
                    AdEventHandler.getInstance().sendUnityEvent("cancel_pause_reserve_wifi_cancel", nativeDownloadModel);
                    ReverseWifiHelper.sendReserveWifiCancelUserEvent(iHandlePercent, i3, i3, nativeDownloadModel, "cancel");
                } else {
                    AdEventHandler.getInstance().sendEvent("pause_reserve_wifi_cancel", nativeDownloadModel);
                }
                iPauseCallback.pause(nativeDownloadModel);
            }

            @Override // com.ss.android.downloadlib.addownload.dialog.ISelectOperationListener
            public void confirm() throws JSONException {
                ReverseWifiHelper.setReverseWifiListener(null);
                DownloadInfo downloadInfo2 = Downloader.getInstance(GlobalInfo.getContext()).getDownloadInfo(id);
                if (downloadInfo2 != null) {
                    downloadInfo2.startPauseReserveOnWifi();
                    RetryScheduler.getInstance().tryStartScheduleRetry(downloadInfo2);
                    if (z) {
                        AdEventHandler.getInstance().sendUnityEvent("cancel_pause_reserve_wifi_confirm", nativeDownloadModel);
                        ReverseWifiHelper.sendReserveWifiCancelUserEvent(iHandlePercent, i3, i3, nativeDownloadModel, "confirm");
                    } else {
                        AdEventHandler.getInstance().sendEvent("pause_reserve_wifi_confirm", nativeDownloadModel);
                    }
                }
                iPauseCallback.pause(nativeDownloadModel);
            }
        });
        setDeleteBtnListener(new IDeleteBtnListener() { // from class: X.11a9
            @Override // com.ss.android.downloadlib.addownload.dialog.IDeleteBtnListener
            public final void delete() throws JSONException {
                ReverseWifiHelper.lambda$tryReverseWifi$0(context, nativeDownloadModel, iHandlePercent, i3, i3);
            }
        });
        if (z) {
            TTDelegateActivity.shownReverseWifiDialogWithCancel(nativeDownloadModel, getDeleteBtnText(nativeDownloadModel), z2, context);
        } else {
            TTDelegateActivity.showReverseWifiDialog(nativeDownloadModel, z2, context);
        }
        nativeDownloadModel.setHasShowPauseOptimiseDialogCount(nativeDownloadModel.getHasShowPauseOptimiseDialogCount() + 1);
        return true;
    }
}
