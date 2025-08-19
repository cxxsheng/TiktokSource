package com.ss.android.downloadlib.addownload.pause;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.downloadad.api.model.NativeDownloadModel;
import com.ss.android.downloadlib.activity.TTDelegateActivity;
import com.ss.android.downloadlib.addownload.DownloadPercentHelper;
import com.ss.android.downloadlib.addownload.dialog.ISelectOperationListener;
import com.ss.android.downloadlib.event.AdEventHandler;
import com.ss.android.downloadlib.utils.DownloadSettingUtils;
import com.ss.android.downloadlib.utils.ToolUtils;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.setting.DownloadSetting;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class ApkSizeInterceptor implements IPauseInterceptor {
    public static ISelectOperationListener sSelectOperationListener;

    public static ISelectOperationListener getSelectOperationListener() {
        return sSelectOperationListener;
    }

    private int getDetainApkSize(int i) {
        return DownloadSetting.obtain(i).optInt("pause_optimise_apk_size", 100) * 1024 * 1024;
    }

    private boolean enable(NativeDownloadModel nativeDownloadModel) {
        if (nativeDownloadModel.isFromGameUnionLive()) {
            JSONObject adSettingJson = DownloadSettingUtils.getAdSettingJson();
            if (adSettingJson != null) {
                if (adSettingJson.optInt("pause_optimise_apk_size_switch", 0) == 1) {
                    return true;
                }
                return false;
            }
            if (DownloadSettingUtils.getSetting(nativeDownloadModel).optInt("pause_optimise_apk_size_switch", 0) == 1) {
                return true;
            }
            return false;
        }
        if (DownloadSettingUtils.getSetting(nativeDownloadModel).optInt("pause_optimise_apk_size_switch", 0) == 1 && nativeDownloadModel.enableNewActivity()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.downloadlib.addownload.pause.IPauseInterceptor
    public boolean interceptor(final NativeDownloadModel nativeDownloadModel, int i, final IPauseCallback iPauseCallback, boolean z, Context context, DownloadInfo downloadInfo) {
        if (nativeDownloadModel == null || nativeDownloadModel.isShowApkSizeRetain() || !enable(nativeDownloadModel) || downloadInfo == null) {
            return false;
        }
        long currBytes = DownloadPercentHelper.getCurrBytes(downloadInfo.getId(), downloadInfo.getCurBytes(), downloadInfo.getTotalBytes());
        long totalBytes = downloadInfo.getTotalBytes();
        if (currBytes <= 0 || totalBytes <= 0 || totalBytes > getDetainApkSize(nativeDownloadModel.getDownloadId())) {
            return false;
        }
        sSelectOperationListener = new ISelectOperationListener() { // from class: com.ss.android.downloadlib.addownload.pause.ApkSizeInterceptor.1
            @Override // com.ss.android.downloadlib.addownload.dialog.ISelectOperationListener
            public void cancel() throws JSONException {
                ApkSizeInterceptor.sSelectOperationListener = null;
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.putOpt("pause_optimise_type", "apk_size");
                    jSONObject.putOpt("pause_optimise_action", "cancel");
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.dow1.add1.pau1.ApkSizeInterceptor$1", "can1", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                AdEventHandler.getInstance().sendUnityEvent("pause_optimise", jSONObject, nativeDownloadModel);
                iPauseCallback.pause(nativeDownloadModel);
            }

            @Override // com.ss.android.downloadlib.addownload.dialog.ISelectOperationListener
            public void confirm() throws JSONException {
                ApkSizeInterceptor.sSelectOperationListener = null;
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.putOpt("pause_optimise_type", "apk_size");
                    jSONObject.putOpt("pause_optimise_action", "confirm");
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.dow1.add1.pau1.ApkSizeInterceptor$1", "confirm", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                AdEventHandler.getInstance().sendUnityEvent("pause_optimise", jSONObject, nativeDownloadModel);
            }
        };
        TTDelegateActivity.showApkSizeRetainDialog(nativeDownloadModel, String.format("该下载任务仅需%s，即将下载完成，是否继续下载？", ToolUtils.getSizeStr(totalBytes - currBytes)), "继续", "暂停", z, context);
        nativeDownloadModel.setIsShowApkSizeRetain(true);
        return true;
    }
}
