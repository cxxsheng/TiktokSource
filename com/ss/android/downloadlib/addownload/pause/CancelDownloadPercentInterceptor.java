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
public class CancelDownloadPercentInterceptor implements IPauseInterceptor {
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

    private int getDownloadPercentDetain(NativeDownloadModel nativeDownloadModel) {
        if (!nativeDownloadModel.isAd()) {
            JSONObject adSettingJson = DownloadSettingUtils.getAdSettingJson();
            if (adSettingJson == null) {
                return 50;
            }
            return adSettingJson.optInt("cancel_pause_optimise_download_percent_value", 50);
        }
        return DownloadSettingUtils.getSetting(nativeDownloadModel).optInt("cancel_pause_optimise_download_percent_value", 50);
    }

    private String getDeleteBtnText(NativeDownloadModel nativeDownloadModel) {
        String strOptString = DownloadSettingUtils.getSetting(nativeDownloadModel).optString("cancel_pause_optimise_new_button_text");
        IAdSDKSettingsProvider iAdSDKSettingsProvider = (IAdSDKSettingsProvider) DownloadAdRuntimeProvider.getInnerService(IAdSDKSettingsProvider.class);
        if (!TextUtils.isEmpty(strOptString)) {
            return strOptString;
        }
        if (iAdSDKSettingsProvider == null) {
            return "管理";
        }
        return iAdSDKSettingsProvider.getTTDownloaderAdSettings().optString("cancel_pause_optimise_new_button_text", "管理");
    }

    private boolean enable(NativeDownloadModel nativeDownloadModel) {
        IAdSDKSettingsProvider iAdSDKSettingsProvider = (IAdSDKSettingsProvider) DownloadAdRuntimeProvider.getInnerService(IAdSDKSettingsProvider.class);
        if (nativeDownloadModel.isFromGameUnionLive()) {
            JSONObject adSettingJson = DownloadSettingUtils.getAdSettingJson();
            if (adSettingJson != null) {
                if (adSettingJson.optInt("cancel_pause_optimise_download_percent_retain_switch", 0) == 1) {
                    return true;
                }
                return false;
            }
            if (DownloadSettingUtils.getSetting(nativeDownloadModel).optInt("cancel_pause_optimise_download_percent_retain_switch", 0) == 1) {
                return true;
            }
            return false;
        }
        if (!nativeDownloadModel.isAd()) {
            JSONObject adSettingJson2 = DownloadSettingUtils.getAdSettingJson();
            if (adSettingJson2 != null && adSettingJson2.optInt("cancel_pause_optimise_download_percent_retain_switch", 0) == 1) {
                return true;
            }
            return false;
        }
        if (((iAdSDKSettingsProvider != null && iAdSDKSettingsProvider.getTTDownloaderAdSettings().optInt("cancel_pause_optimise_download_percent_retain_switch", 0) == 1) || DownloadSettingUtils.getSetting(nativeDownloadModel).optInt("cancel_pause_optimise_download_percent_retain_switch", 0) == 1) && nativeDownloadModel.enableNewActivity()) {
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
        sendPauseCancelOptimiseEvent(i, i2, i3, nativeDownloadModel, "download_percent_cancel", "delete");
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
        sendPauseCancelOptimiseEvent(i, i2, i3, nativeDownloadModel, "download_percent_cancel", "delete");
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
            CatcherTrace.reportThrowable(e, "c.s.a.dow1.add1.pau1.can14", "senpaucan1opt11e", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        AdEventHandler.getInstance().sendUnityEvent("pause_cancel_optimise", jSONObject, nativeDownloadModel);
        AdEventHandler.getInstance().sendUserEvent("bdal_cancel_pause_retain_optimise", jSONObject, nativeDownloadModel);
    }

    @Override // com.ss.android.downloadlib.addownload.pause.IPauseInterceptor
    public boolean interceptor(final NativeDownloadModel nativeDownloadModel, int i, final IPauseCallback iPauseCallback, boolean z, final Context context, DownloadInfo downloadInfo) {
        boolean z2;
        boolean z3;
        String str;
        IDeleteBtnListener iDeleteBtnListener;
        if (nativeDownloadModel == null || !enable(nativeDownloadModel) || downloadInfo == null) {
            return false;
        }
        long curBytes = downloadInfo.getCurBytes();
        long totalBytes = downloadInfo.getTotalBytes();
        if (curBytes <= 0 || totalBytes <= 0) {
            return false;
        }
        final int iHandlePercent = DownloadPercentHelper.handlePercent(downloadInfo.getId(), (int) ((100 * curBytes) / totalBytes), totalBytes);
        final int i2 = (int) (curBytes / Config.DEFAULT_MAX_FILE_LENGTH);
        if (iHandlePercent > getDownloadPercentDetain(nativeDownloadModel)) {
            z2 = true;
        } else {
            z2 = false;
        }
        sSelectOperationListener = new ISelectOperationListener() { // from class: com.ss.android.downloadlib.addownload.pause.CancelDownloadPercentInterceptor.1
            @Override // com.ss.android.downloadlib.addownload.dialog.ISelectOperationListener
            public void cancel() throws JSONException {
                CancelDownloadPercentInterceptor.sSelectOperationListener = null;
                CancelDownloadPercentInterceptor.this.sendPauseCancelOptimiseEvent(iHandlePercent, i2, i2, nativeDownloadModel, "download_percent_cancel", "cancel");
                iPauseCallback.pause(nativeDownloadModel);
            }

            @Override // com.ss.android.downloadlib.addownload.dialog.ISelectOperationListener
            public void confirm() throws JSONException {
                CancelDownloadPercentInterceptor.sSelectOperationListener = null;
                CancelDownloadPercentInterceptor.this.sendPauseCancelOptimiseEvent(iHandlePercent, i2, i2, nativeDownloadModel, "download_percent_cancel", "confirm");
            }
        };
        long currBytes = DownloadPercentHelper.getCurrBytes(nativeDownloadModel.getDownloadId(), curBytes, totalBytes);
        String sizeStr = ToolUtils.getSizeStr(currBytes);
        ToolUtils.getSizeStr(totalBytes);
        if (z2) {
            String sizeStr2 = ToolUtils.getSizeStr(totalBytes - currBytes);
            z3 = true;
            str = String.format("该任务已下载%s，仅需%s即可下载完成，是否继续？", sizeStr, sizeStr2);
        } else {
            z3 = true;
            str = String.format("该任务已下载%s，即将下载完成，是否继续下载？", sizeStr);
        }
        TTDownloadSettingsModel tTDownloadSettingsModel = TTDownloadSettingsAdapter.INSTANCE.get();
        if (tTDownloadSettingsModel != null && tTDownloadSettingsModel.getFixSoftListener() == z3) {
            final WeakReference weakReference = new WeakReference(context);
            iDeleteBtnListener = new IDeleteBtnListener() { // from class: X.11a8
                @Override // com.ss.android.downloadlib.addownload.dialog.IDeleteBtnListener
                public final void delete() throws JSONException {
                    this.LIZ.lambda$interceptor$0(weakReference, nativeDownloadModel, iHandlePercent, i2, i2);
                }
            };
        } else {
            iDeleteBtnListener = new IDeleteBtnListener() { // from class: X.11aB
                @Override // com.ss.android.downloadlib.addownload.dialog.IDeleteBtnListener
                public final void delete() throws JSONException {
                    this.LIZ.lambda$interceptor$1(context, nativeDownloadModel, iHandlePercent, i2, i2);
                }
            };
        }
        setDeleteBtnListener(iDeleteBtnListener);
        TTDelegateActivity.showDownloadPercentRetainDialogWithCancel(nativeDownloadModel, str, "继续", "暂停", getDeleteBtnText(nativeDownloadModel), z, context);
        nativeDownloadModel.setHasShowPauseOptimiseDialogCount(nativeDownloadModel.getHasShowPauseOptimiseDialogCount() + 1);
        return z3;
    }
}
