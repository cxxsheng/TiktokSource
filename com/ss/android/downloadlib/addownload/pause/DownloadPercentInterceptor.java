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
public class DownloadPercentInterceptor implements IPauseInterceptor {
    public static ISelectOperationListener sSelectOperationListener;

    public static ISelectOperationListener getSelectOperationListener() {
        return sSelectOperationListener;
    }

    private int getDownloadPercentDetain(int i) {
        return DownloadSetting.obtain(i).optInt("pause_optimise_download_percent", 50);
    }

    private boolean enable(NativeDownloadModel nativeDownloadModel) {
        if (nativeDownloadModel.isFromGameUnionLive()) {
            JSONObject adSettingJson = DownloadSettingUtils.getAdSettingJson();
            if (adSettingJson != null) {
                if (adSettingJson.optInt("pause_optimise_download_percent_switch", 0) == 1 && nativeDownloadModel.enableNewActivity()) {
                    return true;
                }
                return false;
            }
            if (DownloadSettingUtils.getSetting(nativeDownloadModel).optInt("pause_optimise_download_percent_switch", 0) == 1 && nativeDownloadModel.enableNewActivity()) {
                return true;
            }
            return false;
        }
        if (DownloadSettingUtils.getSetting(nativeDownloadModel).optInt("pause_optimise_download_percent_switch", 0) == 1 && nativeDownloadModel.enableNewActivity()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.downloadlib.addownload.pause.IPauseInterceptor
    public boolean interceptor(final NativeDownloadModel nativeDownloadModel, int i, final IPauseCallback iPauseCallback, boolean z, Context context, DownloadInfo downloadInfo) {
        final int iHandlePercent;
        String str;
        if (nativeDownloadModel == null || nativeDownloadModel.isIsShowDownloadPercentRetain() || !enable(nativeDownloadModel) || downloadInfo == null) {
            return false;
        }
        long curBytes = downloadInfo.getCurBytes();
        long totalBytes = downloadInfo.getTotalBytes();
        if (curBytes <= 0 || totalBytes <= 0 || (iHandlePercent = DownloadPercentHelper.handlePercent(downloadInfo.getId(), (int) ((100 * curBytes) / totalBytes), totalBytes)) <= getDownloadPercentDetain(nativeDownloadModel.getDownloadId())) {
            return false;
        }
        sSelectOperationListener = new ISelectOperationListener() { // from class: com.ss.android.downloadlib.addownload.pause.DownloadPercentInterceptor.1
            @Override // com.ss.android.downloadlib.addownload.dialog.ISelectOperationListener
            public void confirm() throws JSONException {
                DownloadPercentInterceptor.sSelectOperationListener = null;
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.putOpt("pause_optimise_type", "download_percent");
                    jSONObject.putOpt("pause_optimise_action", "confirm");
                    jSONObject.putOpt("download_percent", Integer.valueOf(iHandlePercent));
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.dow1.add1.pau1.DownloadPercentInterceptor$1", "confirm", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                AdEventHandler.getInstance().sendUnityEvent("pause_optimise", jSONObject, nativeDownloadModel);
            }

            @Override // com.ss.android.downloadlib.addownload.dialog.ISelectOperationListener
            public void cancel() throws JSONException {
                DownloadPercentInterceptor.sSelectOperationListener = null;
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.putOpt("pause_optimise_type", "download_percent");
                    jSONObject.putOpt("pause_optimise_action", "cancel");
                    jSONObject.putOpt("download_percent", Integer.valueOf(iHandlePercent));
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.dow1.add1.pau1.DownloadPercentInterceptor$1", "can1", "org/json/JSONException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
                AdEventHandler.getInstance().sendUnityEvent("pause_optimise", jSONObject, nativeDownloadModel);
                iPauseCallback.pause(nativeDownloadModel);
            }
        };
        String sizeStr = ToolUtils.getSizeStr(DownloadPercentHelper.getCurrBytes(nativeDownloadModel.getDownloadId(), curBytes, totalBytes));
        String sizeStr2 = ToolUtils.getSizeStr(totalBytes - curBytes);
        if (nativeDownloadModel.isFromGameUnionLive()) {
            str = String.format("该任务已下载%s，仅需%s即可下载完成，是否继续？", sizeStr, sizeStr2);
        } else {
            str = String.format("已下载%s%%，即将下载完成，是否继续下载？", Integer.valueOf(iHandlePercent));
        }
        TTDelegateActivity.showDownloadPercentRetainDialog(nativeDownloadModel, str, "继续", "暂停", z, context);
        nativeDownloadModel.setIsShowDownloadPercentRetain(true);
        return true;
    }
}
