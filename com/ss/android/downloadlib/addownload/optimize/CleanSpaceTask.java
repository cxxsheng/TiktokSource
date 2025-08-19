package com.ss.android.downloadlib.addownload.optimize;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.downloadad.api.model.NativeDownloadModel;
import com.ss.android.downloadlib.addownload.GlobalInfo;
import com.ss.android.downloadlib.addownload.model.ModelManager;
import com.ss.android.downloadlib.addownload.model.SharedPrefsManager;
import com.ss.android.downloadlib.event.AdEventHandler;
import com.ss.android.downloadlib.utils.DownloadSettingUtils;
import com.ss.android.downloadlib.utils.ToolUtils;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class CleanSpaceTask implements Runnable {
    public CallbackRunnable _d_p;
    public DownloadInfo info;

    @Override // java.lang.Runnable
    public void run() throws JSONException {
        final NativeDownloadModel nativeModelByInfo;
        boolean z;
        if (this.info == null || (nativeModelByInfo = ModelManager.getInstance().getNativeModelByInfo(this.info)) == null) {
            return;
        }
        AdEventHandler.getInstance().sendUnityEvent("cleanspace_task", nativeModelByInfo);
        long jLongValue = Double.valueOf((DownloadSettingUtils.minInstallSize(this.info.getId()) + 1.0d) * this.info.getTotalBytes()).longValue() - this.info.getCurBytes();
        long externalAvailableSpaceBytes = ToolUtils.getExternalAvailableSpaceBytes(0L);
        if (GlobalInfo.getCleanManager() != null) {
            GlobalInfo.getCleanManager().clearStorageSpace();
        }
        ClearSpaceUtil.clearUnCompleteApk();
        ClearSpaceUtil.clearCompleteApk();
        if (DownloadSettingUtils.cleanAppCacheDir(nativeModelByInfo.getDownloadId())) {
            ClearSpaceUtil.clearAppCacheDir(GlobalInfo.getContext());
        }
        long externalAvailableSpaceBytes2 = ToolUtils.getExternalAvailableSpaceBytes(0L);
        if (externalAvailableSpaceBytes2 >= jLongValue) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            nativeModelByInfo.setDownloadFinishReason(ProfileManager.VERSION);
            SharedPrefsManager.getInstance().saveNativeDownloadModel(nativeModelByInfo);
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.putOpt("quite_clean_size", Long.valueOf(externalAvailableSpaceBytes2 - externalAvailableSpaceBytes));
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.dow1.add1.opt.CleanSpaceTask", "ru", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            AdEventHandler.getInstance().sendUnityEvent("cleanspace_download_after_quite_clean", jSONObject, nativeModelByInfo);
            Downloader.getInstance(GlobalInfo.getContext()).restart(this.info.getId());
            return;
        }
        if (GlobalInfo.getCleanManager() != null) {
            nativeModelByInfo.setIsCleanSpaceBeforeDownload(false);
            DownloadOptimizationManager.getInstance().setCleanResultListener(nativeModelByInfo.getDownloadUrl(), new ICleanSpaceResultListener() { // from class: com.ss.android.downloadlib.addownload.optimize.CleanSpaceTask.1
                @Override // com.ss.android.downloadlib.addownload.optimize.ICleanSpaceResultListener
                public void onCleanSpaceEnd(boolean z2, String str) {
                    nativeModelByInfo.setDownloadFinishReason(str);
                    SharedPrefsManager.getInstance().saveNativeDownloadModel(nativeModelByInfo);
                    Downloader.getInstance(GlobalInfo.getContext()).restart(CleanSpaceTask.this.info.getId());
                    DownloadOptimizationManager.getInstance().removeCleanResultListener(nativeModelByInfo.getDownloadUrl());
                }
            });
            if (GlobalInfo.getCleanManager().handleCleanSpace(this.info.getId(), this.info.getUrl(), true, jLongValue)) {
                nativeModelByInfo.setHandleNoEnoughSpaceDownload(true);
                return;
            }
            return;
        }
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.putOpt("show_dialog_result", 3);
        } catch (JSONException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.dow1.add1.opt.CleanSpaceTask", "ru", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
        AdEventHandler.getInstance().sendUnityEvent("cleanspace_window_show", jSONObject2, nativeModelByInfo);
    }

    public CleanSpaceTask(DownloadInfo downloadInfo) {
        this.info = downloadInfo;
    }
}
