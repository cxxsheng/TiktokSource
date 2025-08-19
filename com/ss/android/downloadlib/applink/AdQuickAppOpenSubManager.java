package com.ss.android.downloadlib.applink;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.ss.android.download.api.download.DownloadModel;
import com.ss.android.download.api.runtime.IAdSDKSettingsProvider;
import com.ss.android.downloadad.api.model.NativeDownloadModel;
import com.ss.android.downloadlib.addownload.AdQuickAppManager;
import com.ss.android.downloadlib.addownload.DownloadAdRuntimeProvider;
import com.ss.android.downloadlib.event.AdEventHandler;
import com.ss.android.downloadlib.exception.TTDownloaderMonitor;
import com.ss.android.downloadlib.utils.DownloadSettingUtils;
import com.ss.android.downloadlib.utils.TTDownloaderLogger;
import com.ss.android.downloadlib.utils.ToolUtils;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class AdQuickAppOpenSubManager {
    public static final String TAG = "AdQuickAppOpenSubManager";

    public static class SingleTonHolder {
        public static AdQuickAppOpenSubManager INSTANCE = new AdQuickAppOpenSubManager();
    }

    public AdQuickAppOpenSubManager() {
    }

    public static AdQuickAppOpenSubManager getInstance() {
        return SingleTonHolder.INSTANCE;
    }

    public boolean shouldOpenQuickApp(DownloadModel downloadModel, DownloadInfo downloadInfo, Context context) {
        IAdSDKSettingsProvider iAdSDKSettingsProvider = (IAdSDKSettingsProvider) DownloadAdRuntimeProvider.getInnerService(IAdSDKSettingsProvider.class);
        if ((iAdSDKSettingsProvider != null && iAdSDKSettingsProvider.getTTDownloaderAdSettings().optInt("quick_app_enable_switch", 0) != 0) || downloadModel.getQuickAppModel() == null || TextUtils.isEmpty(downloadModel.getQuickAppModel().getQuickOpenUrl()) || !AdQuickAppManager.isDownloadTaskClean(downloadInfo) || (!ToolUtils.whetherNeedOptScopedStoragePermission() && !ToolUtils.isIntentAvailable(context, new Intent("android.intent.action.VIEW", Uri.parse(downloadModel.getQuickAppModel().getQuickOpenUrl()))))) {
            return false;
        }
        return true;
    }

    public boolean tryQuickAppOpen(int i, DownloadModel downloadModel, Context context, NativeDownloadModel nativeDownloadModel, Function1<Integer, Void> function1) throws JSONException {
        TTDownloaderLogger tTDownloaderLogger = TTDownloaderLogger.INSTANCE;
        String str = TAG;
        tTDownloaderLogger.innerLogD(str, "tryQuickAppOpen", "开始执行快应用调起的相关逻辑");
        JSONObject jSONObject = new JSONObject();
        AdQuickAppOpenProcessor adQuickAppOpenProcessor = new AdQuickAppOpenProcessor();
        int iBeforeHandleQuickAppOpen = adQuickAppOpenProcessor.beforeHandleQuickAppOpen(downloadModel, jSONObject, i, nativeDownloadModel);
        int type = adQuickAppOpenProcessor.realTryQuickAppOpen(downloadModel, downloadModel.getQuickAppModel().getQuickOpenUrl(), jSONObject, context).getType();
        if (type != 12) {
            if (type != 13) {
                TTDownloaderMonitor.inst().monitorDataError(false, "tryQuickAppOpen:调起结果返回值不符合预期，不拦截点击");
                return false;
            }
            tTDownloaderLogger.innerLogD(str, "tryQuickAppOpen", "快应用尝试调起失败");
            return false;
        }
        tTDownloaderLogger.innerLogD(str, "tryQuickAppOpen", "快应用尝试调起成功");
        AdEventHandler.getInstance().sendClickEvent(downloadModel.getId(), i);
        if (DownloadSettingUtils.getSetting(downloadModel).optInt("need_do_delay_check_for_quick_app") == 1) {
            AdQuickAppManager.getsInstance().check(function1, iBeforeHandleQuickAppOpen, downloadModel);
        }
        return true;
    }
}
