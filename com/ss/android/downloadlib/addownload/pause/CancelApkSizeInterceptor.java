package com.ss.android.downloadlib.addownload.pause;

import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.download.api.runtime.IAdDownloadActionProvider;
import com.ss.android.download.api.runtime.IAdSDKSettingsProvider;
import com.ss.android.download.api.settings.TTDownloadSettingsAdapter;
import com.ss.android.download.api.settings.TTDownloadSettingsModel;
import com.ss.android.downloadad.api.model.NativeDownloadModel;
import com.ss.android.downloadlib.activity.TTDelegateActivity;
import com.ss.android.downloadlib.addownload.DownloadAdRuntimeProvider;
import com.ss.android.downloadlib.addownload.DownloadPercentHelper;
import com.ss.android.downloadlib.addownload.dialog.IDeleteBtnListener;
import com.ss.android.downloadlib.addownload.dialog.ISelectOperationListener;
import com.ss.android.downloadlib.event.AdEventHandler;
import com.ss.android.downloadlib.utils.DownloadSettingUtils;
import com.ss.android.downloadlib.utils.ToolUtils;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.xiaomi.clientreport.data.Config;
import java.lang.ref.WeakReference;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class CancelApkSizeInterceptor implements IPauseInterceptor {
    public static IDeleteBtnListener sDeleteBtnListener;
    public static ISelectOperationListener sSelectOperationListener;

    public static IDeleteBtnListener getDeleteBtnListener() {
        return sDeleteBtnListener;
    }

    public static ISelectOperationListener getSelectOperationListener() {
        return sSelectOperationListener;
    }

    public static void setDeleteBtnListener(IDeleteBtnListener iDeleteBtnListener) {
        sDeleteBtnListener = iDeleteBtnListener;
    }

    private String getDeleteBtnText(NativeDownloadModel nativeDownloadModel) {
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

    private int getDetainApkSize(NativeDownloadModel nativeDownloadModel) {
        int iOptInt = 100;
        if (!nativeDownloadModel.isAd()) {
            JSONObject adSettingJson = DownloadSettingUtils.getAdSettingJson();
            if (adSettingJson != null) {
                iOptInt = adSettingJson.optInt("cancel_pause_optimise_apk_size", 100);
            }
        } else {
            iOptInt = DownloadSettingUtils.getSetting(nativeDownloadModel).optInt("cancel_pause_optimise_apk_size", 100);
        }
        return iOptInt * 1024 * 1024;
    }

    private boolean enable(NativeDownloadModel nativeDownloadModel) {
        if (nativeDownloadModel.isFromGameUnionLive()) {
            JSONObject adSettingJson = DownloadSettingUtils.getAdSettingJson();
            if (adSettingJson != null) {
                if (adSettingJson.optInt("cancel_pause_optimise_apk_retain_switch", 0) == 1) {
                    return true;
                }
                return false;
            }
            if (DownloadSettingUtils.getSetting(nativeDownloadModel).optInt("cancel_pause_optimise_apk_retain_switch", 0) == 1) {
                return true;
            }
            return false;
        }
        IAdSDKSettingsProvider iAdSDKSettingsProvider = (IAdSDKSettingsProvider) DownloadAdRuntimeProvider.getInnerService(IAdSDKSettingsProvider.class);
        if (!nativeDownloadModel.isAd()) {
            JSONObject adSettingJson2 = DownloadSettingUtils.getAdSettingJson();
            if (adSettingJson2 != null && adSettingJson2.optInt("cancel_pause_optimise_apk_retain_switch", 0) == 1) {
                return true;
            }
            return false;
        }
        if (((iAdSDKSettingsProvider != null && iAdSDKSettingsProvider.getTTDownloaderAdSettings().optInt("cancel_pause_optimise_apk_retain_switch", 0) == 1) || DownloadSettingUtils.getSetting(nativeDownloadModel).optInt("cancel_pause_optimise_apk_retain_switch", 0) == 1) && nativeDownloadModel.enableNewActivity()) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$interceptor$1(Context context, NativeDownloadModel nativeDownloadModel, int i, int i2, int i3) throws JSONException {
        sSelectOperationListener = null;
        IDeleteBtnListener deleteBtnListener = CancelPauseInterceptorManager.getInstance().getDeleteBtnListener();
        if (deleteBtnListener != null) {
            deleteBtnListener.delete();
        } else {
            IAdDownloadActionProvider iAdDownloadActionProvider = (IAdDownloadActionProvider) DownloadAdRuntimeProvider.getInnerService(IAdDownloadActionProvider.class);
            if (iAdDownloadActionProvider != null) {
                iAdDownloadActionProvider.onJumpManagementPage(context, nativeDownloadModel.getModel(), nativeDownloadModel.getController(), nativeDownloadModel.getEvent());
            }
        }
        sendPauseCancelOptimiseEvent(i, i2, i3, nativeDownloadModel, "apk_size_cancel", "delete");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$interceptor$0(WeakReference weakReference, NativeDownloadModel nativeDownloadModel, int i, int i2, int i3) throws JSONException {
        sSelectOperationListener = null;
        IDeleteBtnListener deleteBtnListener = CancelPauseInterceptorManager.getInstance().getDeleteBtnListener();
        if (deleteBtnListener != null) {
            deleteBtnListener.delete();
        } else {
            IAdDownloadActionProvider iAdDownloadActionProvider = (IAdDownloadActionProvider) DownloadAdRuntimeProvider.getInnerService(IAdDownloadActionProvider.class);
            if (iAdDownloadActionProvider != null && weakReference != null && weakReference.get() != null) {
                iAdDownloadActionProvider.onJumpManagementPage((Context) weakReference.get(), nativeDownloadModel.getModel(), nativeDownloadModel.getController(), nativeDownloadModel.getEvent());
            }
        }
        sendPauseCancelOptimiseEvent(i, i2, i3, nativeDownloadModel, "apk_size_cancel", "delete");
    }

    public void sendPauseCancelOptimiseEvent(int i, int i2, int i3, NativeDownloadModel nativeDownloadModel, String str, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("pause_optimise_type", str);
            jSONObject.putOpt("pause_optimise_action", str2);
            jSONObject.putOpt("download_percent", Integer.valueOf(i));
            jSONObject.putOpt("download_current_bytes", Integer.valueOf(i2));
            jSONObject.putOpt("download_total_bytes", Integer.valueOf(i3));
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dow1.add1.pau1.can13", "senpaucan1opt11e", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        AdEventHandler.getInstance().sendUnityEvent("pause_cancel_optimise", jSONObject, nativeDownloadModel);
        AdEventHandler.getInstance().sendUserEvent("bdal_cancel_pause_retain_optimise", jSONObject, nativeDownloadModel);
    }

    @Override // com.ss.android.downloadlib.addownload.pause.IPauseInterceptor
    public boolean interceptor(final NativeDownloadModel nativeDownloadModel, int i, final IPauseCallback iPauseCallback, boolean z, final Context context, DownloadInfo downloadInfo) {
        IDeleteBtnListener iDeleteBtnListener;
        if (nativeDownloadModel == null || nativeDownloadModel.isShowCancelApkSizeRetain() || !enable(nativeDownloadModel) || downloadInfo == null) {
            return false;
        }
        long currBytes = DownloadPercentHelper.getCurrBytes(downloadInfo.getId(), downloadInfo.getCurBytes(), downloadInfo.getTotalBytes());
        long totalBytes = downloadInfo.getTotalBytes();
        if (currBytes <= 0 || totalBytes <= 0 || totalBytes > getDetainApkSize(nativeDownloadModel)) {
            return false;
        }
        final int iHandlePercent = DownloadPercentHelper.handlePercent(downloadInfo.getId(), (int) ((100 * currBytes) / totalBytes), totalBytes);
        final int i2 = (int) (currBytes / Config.DEFAULT_MAX_FILE_LENGTH);
        sSelectOperationListener = new ISelectOperationListener() { // from class: com.ss.android.downloadlib.addownload.pause.CancelApkSizeInterceptor.1
            @Override // com.ss.android.downloadlib.addownload.dialog.ISelectOperationListener
            public void cancel() throws JSONException {
                CancelApkSizeInterceptor.sSelectOperationListener = null;
                CancelApkSizeInterceptor.this.sendPauseCancelOptimiseEvent(iHandlePercent, i2, i2, nativeDownloadModel, "apk_size_cancel", "cancel");
                iPauseCallback.pause(nativeDownloadModel);
            }

            @Override // com.ss.android.downloadlib.addownload.dialog.ISelectOperationListener
            public void confirm() throws JSONException {
                CancelApkSizeInterceptor.sSelectOperationListener = null;
                CancelApkSizeInterceptor.this.sendPauseCancelOptimiseEvent(iHandlePercent, i2, i2, nativeDownloadModel, "apk_size_cancel", "confirm");
            }
        };
        String str = String.format("该下载任务仅需%s，即将下载完成，是否继续下载？", ToolUtils.getSizeStr(totalBytes - currBytes));
        TTDownloadSettingsModel tTDownloadSettingsModel = TTDownloadSettingsAdapter.INSTANCE.get();
        if (tTDownloadSettingsModel != null && tTDownloadSettingsModel.getFixSoftListener() == 1) {
            final WeakReference weakReference = new WeakReference(context);
            iDeleteBtnListener = new IDeleteBtnListener() { // from class: X.11a7
                @Override // com.ss.android.downloadlib.addownload.dialog.IDeleteBtnListener
                public final void delete() throws JSONException {
                    this.LIZ.lambda$interceptor$0(weakReference, nativeDownloadModel, iHandlePercent, i2, i2);
                }
            };
        } else {
            iDeleteBtnListener = new IDeleteBtnListener() { // from class: X.11aA
                @Override // com.ss.android.downloadlib.addownload.dialog.IDeleteBtnListener
                public final void delete() throws JSONException {
                    this.LIZ.lambda$interceptor$1(context, nativeDownloadModel, iHandlePercent, i2, i2);
                }
            };
        }
        setDeleteBtnListener(iDeleteBtnListener);
        TTDelegateActivity.showApkSizeRetainDialogWithCancel(nativeDownloadModel, str, "继续", "暂停", getDeleteBtnText(nativeDownloadModel), z, context);
        nativeDownloadModel.setIsShowCancelApkSizeRetain(true);
        nativeDownloadModel.setHasShowPauseOptimiseDialogCount(nativeDownloadModel.getHasShowPauseOptimiseDialogCount() + 1);
        return true;
    }
}
