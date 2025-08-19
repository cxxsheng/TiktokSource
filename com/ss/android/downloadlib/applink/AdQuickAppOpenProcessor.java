package com.ss.android.downloadlib.applink;

import X.C12VK;
import X.C19808412Vj;
import android.content.Context;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ad.applinksdk.model.AppLinkEventConfig;
import com.ss.android.ad.applinksdk.model.AppLinkResult;
import com.ss.android.download.api.download.DownloadModel;
import com.ss.android.downloadad.api.download.AdDownloadModel;
import com.ss.android.downloadad.api.model.NativeDownloadModel;
import com.ss.android.downloadlib.addownload.model.ModelManager;
import com.ss.android.downloadlib.addownload.model.OpenAppResult;
import com.ss.android.downloadlib.event.AdEventHandler;
import com.ss.android.downloadlib.exception.TTDownloaderMonitor;
import com.ss.android.downloadlib.utils.TTDownloaderLogger;
import com.ss.android.downloadlib.utils.ToolUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class AdQuickAppOpenProcessor {
    public static final String TAG = "AdQuickAppOpenProcessor";

    private void sendRealOpenFailedUserEvent(JSONObject jSONObject, NativeDownloadModel nativeDownloadModel, AppLinkResult appLinkResult) throws JSONException {
        if (appLinkResult != null) {
            ToolUtils.safePut(jSONObject, "real_applink_result_message", Integer.valueOf(appLinkResult.LIZIZ));
        }
        AdEventHandler.getInstance().sendUserEvent("bdal_download_app_link_result_failed", jSONObject, nativeDownloadModel);
    }

    public int beforeHandleQuickAppOpen(DownloadModel downloadModel, JSONObject jSONObject, int i, NativeDownloadModel nativeDownloadModel) throws JSONException {
        int i2;
        if (downloadModel instanceof AdDownloadModel) {
            ((AdDownloadModel) downloadModel).setFunnelType(3);
        }
        if (i != 1) {
            if (i != 2) {
                i2 = -1;
            } else {
                i2 = 4;
            }
        } else {
            i2 = 5;
        }
        ToolUtils.safePut(jSONObject, "quick_app_open_sign", 1);
        ToolUtils.safePut(jSONObject, "applink_source", "quick_url_applink");
        AdEventHandler.getInstance().sendUserEvent("bdal_download_applink_before_handle_click", jSONObject, nativeDownloadModel);
        return i2;
    }

    private boolean realDoQuickAppOpen(DownloadModel downloadModel, String str, JSONObject jSONObject, Context context) throws JSONException {
        TTDownloaderLogger.INSTANCE.innerLogD(TAG, "realDoQuickAppOpen", "调用调起SDK的接口,实现快应用调起能力");
        C12VK c12vkGenerateQuickAppOpenAppLinkModel = AdAppLinkDataHelper.generateQuickAppOpenAppLinkModel(downloadModel, str);
        NativeDownloadModel nativeDownloadModel = ModelManager.getInstance().getNativeDownloadModel(downloadModel.getId());
        AppLinkEventConfig appLinkEventConfigGenerateCommonAppLinkEventConfig = AdAppLinkDataHelper.generateCommonAppLinkEventConfig(nativeDownloadModel, ToolUtils.mergeJson(ToolUtils.getBaseJson(nativeDownloadModel), jSONObject));
        try {
            C19808412Vj.LIZ.getClass();
            AppLinkResult appLinkResultLJ = C19808412Vj.LJ(context, c12vkGenerateQuickAppOpenAppLinkModel, appLinkEventConfigGenerateCommonAppLinkEventConfig, null, null);
            int i = appLinkResultLJ.LIZ;
            AppLinkResult.Type.Companion.getClass();
            if (i == 1) {
                return true;
            }
            sendRealOpenFailedUserEvent(jSONObject, nativeDownloadModel, appLinkResultLJ);
            return false;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dow1.applink.AdQuickAppOpenProcessor", "realDoQuickAppOpen", "java/lang/Exception", ProfileManager.VERSION);
            TTDownloaderMonitor.inst().monitorException(false, e, "快应用调起过程中抛出了异常");
            ToolUtils.safePut(jSONObject, "quick_app_applink_exception", 1);
            ToolUtils.safePut(jSONObject, "quick_app_applink_exception_msg", e.getMessage());
            sendRealOpenFailedUserEvent(jSONObject, nativeDownloadModel, null);
            return false;
        }
    }

    public OpenAppResult realTryQuickAppOpen(DownloadModel downloadModel, String str, JSONObject jSONObject, Context context) throws JSONException {
        if (TextUtils.isEmpty(str)) {
            TTDownloaderLogger.INSTANCE.innerLogD(TAG, "realTryQuickAppOpen", "快应用链接不存在,不执行调起操作");
            return new OpenAppResult(13, 40);
        }
        ToolUtils.safePut(jSONObject, "quick_app_open_url", str);
        if (realDoQuickAppOpen(downloadModel, str, jSONObject, context)) {
            TTDownloaderLogger.INSTANCE.innerLogD(TAG, "realTryQuickAppOpen", "尝试执行快应用调起成功");
            return new OpenAppResult(12, 0);
        }
        TTDownloaderLogger.INSTANCE.innerLogD(TAG, "realTryQuickAppOpen", "尝试执行快应用调起失败");
        return new OpenAppResult(13, 41);
    }
}
