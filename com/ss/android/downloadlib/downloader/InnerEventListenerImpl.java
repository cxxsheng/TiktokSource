package com.ss.android.downloadlib.downloader;

import android.text.TextUtils;
import com.ss.android.downloadad.api.model.NativeDownloadModel;
import com.ss.android.downloadlib.AdDownloadCompletedEventHandlerImpl;
import com.ss.android.downloadlib.addownload.GlobalInfo;
import com.ss.android.downloadlib.addownload.model.ModelManager;
import com.ss.android.downloadlib.event.AdEventHandler;
import com.ss.android.downloadlib.utils.AntiHijackUtils;
import com.ss.android.downloadlib.utils.ToolUtils;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.monitor.InnerEventListener;
import com.ss.android.socialbase.downloader.setting.DownloadSetting;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class InnerEventListenerImpl implements InnerEventListener {
    @Override // com.ss.android.socialbase.downloader.monitor.InnerEventListener
    public void onUnityEvent(int i, String str, JSONObject jSONObject) throws JSONException {
        NativeDownloadModel nativeModelByInfo;
        DownloadInfo downloadInfo = Downloader.getInstance(GlobalInfo.getContext()).getDownloadInfo(i);
        if (downloadInfo == null || (nativeModelByInfo = ModelManager.getInstance().getNativeModelByInfo(downloadInfo)) == null) {
            return;
        }
        AdEventHandler.getInstance().sendUnityEvent(str, jSONObject, nativeModelByInfo);
    }

    @Override // com.ss.android.socialbase.downloader.monitor.InnerEventListener
    public void onEvent(int i, String str, JSONObject jSONObject) throws JSONException {
        NativeDownloadModel nativeModelByInfo;
        DownloadInfo downloadInfo = Downloader.getInstance(GlobalInfo.getContext()).getDownloadInfo(i);
        if (downloadInfo == null || (nativeModelByInfo = ModelManager.getInstance().getNativeModelByInfo(downloadInfo)) == null) {
            return;
        }
        if ("install_view_result".equals(str)) {
            jSONObject = ToolUtils.copyJson(jSONObject);
            AdDownloadCompletedEventHandlerImpl.monitorDownloadInfo(jSONObject, downloadInfo);
            AdDownloadCompletedEventHandlerImpl.checkPackageNameSame(downloadInfo, nativeModelByInfo, jSONObject);
            if (DownloadSetting.obtain(downloadInfo.getId()).optInt("install_view_result_check_ttmd5", 1) == 1) {
                String string = KevaSpAopHook.getSharedPreferences(GlobalInfo.getContext(), "sp_ttdownloader_md5", 0).getString(String.valueOf(nativeModelByInfo.getId()), null);
                if (TextUtils.isEmpty(string)) {
                    string = AntiHijackUtils.computeFileTTMd5(downloadInfo.getTargetFilePath());
                }
                ToolUtils.safePut(jSONObject, "ttmd5_status", Integer.valueOf(AntiHijackUtils.checkTTMd5(string, downloadInfo.getTargetFilePath())));
            }
            ToolUtils.safePut(jSONObject, "model_id", Long.valueOf(nativeModelByInfo.getId()));
        }
        if ("install_prepare_view_result".equals(str)) {
            jSONObject = ToolUtils.copyJson(jSONObject);
            AdDownloadCompletedEventHandlerImpl.monitorDownloadInfo(jSONObject, downloadInfo);
            if (jSONObject.optInt("by_user") == 1) {
                ToolUtils.safePut(jSONObject, "install_way", "manual_install");
            } else {
                ToolUtils.safePut(jSONObject, "install_way", "auto_install");
            }
            ToolUtils.safePut(jSONObject, "model_id", Long.valueOf(nativeModelByInfo.getId()));
        }
        AdEventHandler.getInstance().sendEvent(str, jSONObject, nativeModelByInfo);
    }
}
