package com.ss.android.downloadlib.event;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.download.api.download.DownloadController;
import com.ss.android.download.api.download.DownloadEventConfig;
import com.ss.android.download.api.download.DownloadModel;
import com.ss.android.download.api.model.DownloadEventModel;
import com.ss.android.download.api.runtime.IAdEventProvider;
import com.ss.android.downloadad.api.download.AdDownloadEventConfig;
import com.ss.android.downloadad.api.model.NativeDownloadModel;
import com.ss.android.downloadlib.AdDownloadCompletedEventHandlerImpl;
import com.ss.android.downloadlib.DownloadAdRuntimeInitializer;
import com.ss.android.downloadlib.addownload.DownloadAdRuntimeProvider;
import com.ss.android.downloadlib.addownload.DownloadInsideHelper;
import com.ss.android.downloadlib.addownload.GlobalInfo;
import com.ss.android.downloadlib.addownload.model.ModelManager;
import com.ss.android.downloadlib.addownload.model.SharedPrefsManager;
import com.ss.android.downloadlib.downloader.NotificationPermissionHelperKt;
import com.ss.android.downloadlib.exception.TTDownloaderMonitor;
import com.ss.android.downloadlib.utils.EventAppendUtils;
import com.ss.android.downloadlib.utils.TTDownloaderLogger;
import com.ss.android.downloadlib.utils.ToolUtils;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.utils.DownloadUtils;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class AdEventHandler {
    public static final String TAG = "AdEventHandler";

    public static class SingleTonHolder {
        public static AdEventHandler INSTANCE = new AdEventHandler();
    }

    public AdEventHandler() {
    }

    public static AdEventHandler getInstance() {
        return SingleTonHolder.INSTANCE;
    }

    public void sendEvent(long j, int i, DownloadInfo downloadInfo, boolean z) throws JSONException {
        String notEmptyStr;
        NativeDownloadModel nativeDownloadModel = ModelManager.getInstance().getNativeDownloadModel(j);
        if (nativeDownloadModel == null || nativeDownloadModel.notValid()) {
            TTDownloaderMonitor.inst().monitorDataError("sendEvent ModelBox notValid");
            return;
        }
        JSONObject jSONObject = new JSONObject();
        NativeDownloadModel nativeModelByInfo = ModelManager.getInstance().getNativeModelByInfo(downloadInfo);
        EventAppendUtils.appendRollbackPackageDownloadInfo(jSONObject, nativeModelByInfo);
        if (i == 1) {
            notEmptyStr = ToolUtils.getNotEmptyStr(nativeDownloadModel.getEvent().getStorageDenyLabel(), "storage_deny");
            SlardarEventHandler.getInstance().sendSlardarStorageDenyEvent(nativeDownloadModel);
        } else if (i == 2) {
            notEmptyStr = ToolUtils.getNotEmptyStr(nativeDownloadModel.getEvent().getClickStartLabel(), "click_start");
            if (nativeModelByInfo != null) {
                EventAppendUtils.appendDownloadWebUrl(nativeModelByInfo.getWebUrl(), jSONObject);
            }
            EventAppendUtils.appendClickStartInfo(downloadInfo, jSONObject, z);
            if (nativeModelByInfo != null && DownloadInsideHelper.checkTaskQueueOptOpen(nativeModelByInfo)) {
                EventAppendUtils.appendDownloadTaskManagerInfo(jSONObject);
            }
            SlardarEventHandler.getInstance().sendSlardarClickStartEvent(jSONObject, nativeDownloadModel, downloadInfo);
        } else if (i == 3) {
            notEmptyStr = ToolUtils.getNotEmptyStr(nativeDownloadModel.getEvent().getClickPauseLabel(), "click_pause");
            if (nativeModelByInfo != null) {
                EventAppendUtils.appendDownloadWebUrl(nativeModelByInfo.getWebUrl(), jSONObject);
            }
            EventAppendUtils.appendClickPauseInfo(downloadInfo, jSONObject);
            if (nativeModelByInfo != null && DownloadInsideHelper.checkTaskQueueOptOpen(nativeModelByInfo)) {
                EventAppendUtils.appendDownloadTaskManagerInfo(jSONObject);
            }
            SlardarEventHandler.getInstance().sendSlardarClickPauseEvent(jSONObject, nativeDownloadModel, downloadInfo);
        } else if (i == 4) {
            notEmptyStr = ToolUtils.getNotEmptyStr(nativeDownloadModel.getEvent().getClickContinueLabel(), "click_continue");
            if (nativeModelByInfo != null) {
                EventAppendUtils.appendDownloadWebUrl(nativeModelByInfo.getWebUrl(), jSONObject);
                EventAppendUtils.appendClickContinueInfo(downloadInfo, jSONObject, nativeModelByInfo);
            }
            EventAppendUtils.appendInfoJson(downloadInfo, jSONObject);
            if (nativeModelByInfo != null && DownloadInsideHelper.checkTaskQueueOptOpen(nativeModelByInfo)) {
                EventAppendUtils.appendDownloadTaskManagerInfo(jSONObject);
            }
            SlardarEventHandler.getInstance().sendSlardarClickContinueEvent(nativeDownloadModel, downloadInfo);
        } else if (i != 5) {
            notEmptyStr = null;
        } else {
            EventAppendUtils.appendClickInstallInfo(downloadInfo, jSONObject, nativeModelByInfo);
            notEmptyStr = ToolUtils.getNotEmptyStr(nativeDownloadModel.getEvent().getClickInstallLabel(), "click_install");
            SlardarEventHandler.getInstance().sendSlardarClickInstallEvent(jSONObject, nativeDownloadModel);
        }
        onEvent(null, notEmptyStr, jSONObject, 0L, 1, nativeDownloadModel, z ? 2 : 0);
    }

    public void sendEvent(String str, long j) throws JSONException {
        NativeDownloadModel nativeDownloadModel = ModelManager.getInstance().getNativeDownloadModel(j);
        if (nativeDownloadModel != null) {
            sendEvent(str, nativeDownloadModel);
        }
    }

    public void sendDownloadResumeEvent(DownloadInfo downloadInfo) {
        NativeDownloadModel nativeModelByInfo = ModelManager.getInstance().getNativeModelByInfo(downloadInfo);
        if (nativeModelByInfo == null) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            EventAppendUtils.appendInfoJson(downloadInfo, jSONObject);
            nativeModelByInfo.setRecentDownloadResumeTime(System.currentTimeMillis());
            sendEvent(nativeModelByInfo.getEventTag(), "download_resume", jSONObject, nativeModelByInfo);
            SharedPrefsManager.getInstance().saveNativeDownloadModel(nativeModelByInfo);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.dow1.ev.AdEventHandler", "sendDownloadResumeEvent", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public void sendCleanEvent(String str, long j) throws JSONException {
        sendCleanEvent(str, j, null);
    }

    public void sendContentProviderClickIdClearEvent(JSONObject jSONObject, NativeDownloadModel nativeDownloadModel) {
        sendUserEvent("bdal_click_id_content_provider_clear_result", jSONObject, nativeDownloadModel);
    }

    public void sendContentProviderClickIdEvent(JSONObject jSONObject, NativeDownloadModel nativeDownloadModel) {
        sendUserEvent("bdal_click_id_content_provider_opt_result", jSONObject, nativeDownloadModel);
    }

    public void sendDownloadExceptionEvent(long j, BaseException baseException) throws JSONException {
        sendDownloadExceptionEvent(j, baseException, null);
    }

    public void sendEvent(long j, int i) throws JSONException {
        sendEvent(j, i, (DownloadInfo) null);
    }

    public void sendInstallCorrectEvent(JSONObject jSONObject, NativeDownloadModel nativeDownloadModel) throws JSONException {
        sendEvent(nativeDownloadModel.getEventTag(), "install_correct", jSONObject, nativeDownloadModel);
    }

    public void sendUnityEvent(String str, long j) throws JSONException {
        sendUnityEvent(str, (JSONObject) null, j);
    }

    public void sendUnityEvent(String str, NativeDownloadModel nativeDownloadModel) throws JSONException {
        sendUnityEvent(str, (JSONObject) null, nativeDownloadModel);
    }

    private void onEvent(DownloadEventModel downloadEventModel, int i) {
        IAdEventProvider iAdEventProvider = (IAdEventProvider) DownloadAdRuntimeProvider.getInnerService(IAdEventProvider.class);
        if (iAdEventProvider == null) {
            TTDownloaderLogger.INSTANCE.innerLogE(TAG, "onEvent", "未获取到发送埋点能力的实例");
            return;
        }
        if (i > 0 && GlobalInfo.getDownloadEventInterceptFactory() != null) {
            TTDownloaderLogger.INSTANCE.innerLogE(TAG, "onEvent", "对原有发埋点操作进行拦截,交给业务方进行个性化处理,但是不影响原有埋点的发送");
            GlobalInfo.getDownloadEventInterceptFactory().interceptDownloadEvent(downloadEventModel, i, null);
        }
        if (downloadEventModel.isV3()) {
            iAdEventProvider.onAdV3Event(downloadEventModel);
        } else {
            iAdEventProvider.onAdEvent(downloadEventModel);
        }
    }

    public void sendAppLinkFailedUserEvent(int i, String str) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("inner_applink_failed_reason", Integer.valueOf(i));
            jSONObject.putOpt("inner_applink_failed_message", str);
            sendUserEvent("bdal_inner_applink_failed", jSONObject, null);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dow1.ev.AdEventHandler", "sendAppLinkFailedUserEvent", "java/lang/Exception", ProfileManager.VERSION);
            TTDownloaderMonitor.inst().monitorException(e, "sendApplinkFailedUserEvent");
        }
    }

    public void sendDownloadCancelEvent(JSONObject jSONObject, NativeDownloadModel nativeDownloadModel) throws JSONException {
        sendEvent(nativeDownloadModel.getEventTag(), "download_cancel", jSONObject, nativeDownloadModel);
        SlardarEventHandler.getInstance().sendSlardarDownloadCancelEvent(jSONObject, nativeDownloadModel, Downloader.getInstance(GlobalInfo.getContext()).getDownloadInfo(nativeDownloadModel.getDownloadId()));
    }

    public void sendDownloadFailedFinallyEvent(JSONObject jSONObject, NativeDownloadModel nativeDownloadModel) throws JSONException {
        sendEvent(nativeDownloadModel.getEventTag(), "download_failed_finally", jSONObject, nativeDownloadModel);
        SlardarEventHandler.getInstance().sendSlardarDownloadFailedFinallyEvent(jSONObject, nativeDownloadModel, Downloader.getInstance(GlobalInfo.getContext()).getDownloadInfo(nativeDownloadModel.getDownloadId()));
    }

    public void sendInstallFinishEvent(JSONObject jSONObject, NativeDownloadModel nativeDownloadModel) throws JSONException {
        EventAppendUtils.appendRollbackPackageDownloadInfo(jSONObject, nativeDownloadModel);
        sendEvent(nativeDownloadModel.getEventTag(), "install_finish", jSONObject, nativeDownloadModel);
        SlardarEventHandler.getInstance().sendSlardarInstallFinishEvent(jSONObject, nativeDownloadModel, Downloader.getInstance(GlobalInfo.getContext()).getDownloadInfo(nativeDownloadModel.getDownloadId()));
    }

    public void sendOpenWebEvent(String str, long j) throws JSONException {
        NativeDownloadModel nativeDownloadModel = ModelManager.getInstance().getNativeDownloadModel(j);
        if (nativeDownloadModel == null) {
            TTDownloaderMonitor.inst().monitorDataError("sendOpenWebEvent NativeDownloadModel notValid");
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("web_url", nativeDownloadModel.getWebUrl());
            jSONObject.putOpt("download_mode", Integer.valueOf(nativeDownloadModel.getController().getDownloadMode()));
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dow1.ev.AdEventHandler", "sendOpenWebEvent", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        getInstance().sendUnityEvent("open_web", jSONObject, nativeDownloadModel);
    }

    public void sendClickEvent(long j, int i) {
        String clickButtonTag;
        int i2;
        NativeDownloadModel nativeDownloadModel = ModelManager.getInstance().getNativeDownloadModel(j);
        if (nativeDownloadModel != null && nativeDownloadModel.getEvent().isEnableClickEvent()) {
            int i3 = 1;
            AdDownloadEventConfig event = nativeDownloadModel.getEvent();
            if (i == 1) {
                clickButtonTag = event.getClickItemTag();
            } else {
                clickButtonTag = event.getClickButtonTag();
            }
            String notEmptyStr = ToolUtils.getNotEmptyStr(nativeDownloadModel.getEvent().getClickLabel(), "click");
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.putOpt("download_click_type", Integer.valueOf(i));
                if (NotificationPermissionHelperKt.isNotificationEnabled()) {
                    i2 = 1;
                } else {
                    i2 = 2;
                }
                jSONObject.putOpt("permission_notification", Integer.valueOf(i2));
                if (!DownloadUtils.isNetworkConnected(GlobalInfo.getContext())) {
                    i3 = 2;
                }
                jSONObject.putOpt("network_available", Integer.valueOf(i3));
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.dow1.ev.AdEventHandler", "sencle", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            sendEvent(clickButtonTag, notEmptyStr, jSONObject, nativeDownloadModel);
            SlardarEventHandler.getInstance().sendSlardarClickEvent(jSONObject, nativeDownloadModel);
            if ("click".equals(notEmptyStr) && nativeDownloadModel.getModel() != null) {
                ClickEventHelper.getInstance().recordClick(j, nativeDownloadModel.getModel().getLogExtra());
            }
        }
    }

    public void sendDownloadFailedEvent(long j, BaseException baseException) throws JSONException {
        NativeDownloadModel nativeDownloadModel = ModelManager.getInstance().getNativeDownloadModel(j);
        if (nativeDownloadModel != null && !nativeDownloadModel.notValid()) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.putOpt("download_time", 0);
                if (baseException != null) {
                    jSONObject.putOpt("fail_status", Integer.valueOf(baseException.getErrorCode()));
                    jSONObject.putOpt("fail_msg", baseException.getErrorMessage());
                }
                nativeDownloadModel.setDownloadFailedSendCount(nativeDownloadModel.getDownloadFailedSendCount() + 1);
                jSONObject.putOpt("download_failed_send_count", Integer.valueOf(nativeDownloadModel.getDownloadFailedSendCount()));
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.dow1.ev.AdEventHandler", "sendDownloadFailedEvent", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            if (DownloadInsideHelper.checkTaskQueueOptOpen(nativeDownloadModel)) {
                EventAppendUtils.appendDownloadTaskManagerInfo(jSONObject);
            }
            sendEvent("download_failed", jSONObject, nativeDownloadModel);
            SlardarEventHandler.getInstance().sendSlardarDownloadFailedEvent(jSONObject, nativeDownloadModel, Downloader.getInstance(GlobalInfo.getContext()).getDownloadInfo(nativeDownloadModel.getDownloadId()));
            return;
        }
        TTDownloaderMonitor.inst().monitorDataError("sendDownloadFailedEvent NativeDownloadModel notValid");
    }

    public void sendEvent(String str, NativeDownloadModel nativeDownloadModel) throws JSONException {
        sendEvent((String) null, str, nativeDownloadModel);
    }

    public void sendDownloadFailedEvent(DownloadInfo downloadInfo, BaseException baseException) {
        int i;
        if (downloadInfo == null) {
            return;
        }
        NativeDownloadModel nativeModelByInfo = ModelManager.getInstance().getNativeModelByInfo(downloadInfo);
        if (nativeModelByInfo == null) {
            TTDownloaderMonitor.inst().monitorDataError("sendDownloadFailedEvent nativeModel null");
            return;
        }
        if (nativeModelByInfo.hasSendInstallFinish.get()) {
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            EventAppendUtils.appendInfoJson(downloadInfo, jSONObject);
            AdDownloadCompletedEventHandlerImpl.monitorDownloadInfo(jSONObject, downloadInfo);
            if (baseException != null) {
                jSONObject.putOpt("fail_status", Integer.valueOf(baseException.getErrorCode()));
                jSONObject.putOpt("fail_msg", baseException.getErrorMessage());
                nativeModelByInfo.setLastFailedErrCode(baseException.getErrorCode());
                nativeModelByInfo.setLastFailedErrMsg(baseException.getErrorMessage());
            }
            nativeModelByInfo.increaseDownloadFailedTimes();
            jSONObject.put("download_failed_times", nativeModelByInfo.getDownloadFailedTimes());
            if (downloadInfo.getTotalBytes() > 0) {
                jSONObject.put("download_percent", downloadInfo.getCurBytes() / downloadInfo.getTotalBytes());
            }
            int i2 = 2;
            if (nativeModelByInfo.hasSendDownloadFailedFinally.get()) {
                i = 1;
            } else {
                i = 2;
            }
            jSONObject.put("has_send_download_failed_finally", i);
            EventAppendUtils.appendPatchApplyArgJson(nativeModelByInfo, jSONObject);
            if (nativeModelByInfo.isUpdateDownload()) {
                i2 = 1;
            }
            jSONObject.put("is_update_download", i2);
            nativeModelByInfo.setDownloadFailedSendCount(nativeModelByInfo.getDownloadFailedSendCount() + 1);
            jSONObject.putOpt("download_failed_send_count", Integer.valueOf(nativeModelByInfo.getDownloadFailedSendCount()));
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dow1.ev.AdEventHandler", "sendDownloadFailedEvent", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        if (DownloadInsideHelper.checkTaskQueueOptOpen(nativeModelByInfo)) {
            EventAppendUtils.appendDownloadTaskManagerInfo(jSONObject);
        }
        if (nativeModelByInfo.isFromGameUnionLive() && !nativeModelByInfo.hasRealStartDownload.get() && nativeModelByInfo.isEnableClickStartOptForGameUnion() && baseException != null && baseException.getErrorCode() == 1013) {
            TTDownloaderLogger.INSTANCE.innerLogD(TAG, "sendDownloadFailedEvent", "命中游戏联运的埋点优化逻辑,后续埋点操作由业务方处理");
            sendEvent(nativeModelByInfo.getEventTag(), "download_failed", jSONObject, nativeModelByInfo, 1);
        } else {
            sendEvent(nativeModelByInfo.getEventTag(), "download_failed", jSONObject, nativeModelByInfo);
        }
        SlardarEventHandler.getInstance().sendSlardarDownloadFailedEvent(jSONObject, nativeModelByInfo, downloadInfo);
        SharedPrefsManager.getInstance().saveNativeDownloadModel(nativeModelByInfo);
    }

    public void sendUnityEvent(String str, JSONObject jSONObject, NativeDownloadModel nativeDownloadModel) throws JSONException {
        sendUnityEvent(str, jSONObject, nativeDownloadModel, 0);
    }

    public void sendRecommendEvent(String str, int i, NativeDownloadModel nativeDownloadModel) throws JSONException {
        onEvent(null, str, null, i, 0, nativeDownloadModel, 0);
    }

    public void sendEvent(long j, int i, DownloadInfo downloadInfo) throws JSONException {
        sendEvent(j, i, downloadInfo, false);
    }

    public void sendCleanEvent(String str, long j, JSONObject jSONObject) throws JSONException {
        NativeDownloadModel nativeDownloadModel = ModelManager.getInstance().getNativeDownloadModel(j);
        if (j <= 0 || nativeDownloadModel == null) {
            Iterator<NativeDownloadModel> it = ModelManager.getInstance().getAllNativeModels().values().iterator();
            while (true) {
                if (it.hasNext()) {
                    NativeDownloadModel next = it.next();
                    if (next != null) {
                        nativeDownloadModel = next;
                        break;
                    }
                } else if (nativeDownloadModel == null) {
                    return;
                }
            }
        }
        sendUnityEvent(str, jSONObject, nativeDownloadModel);
    }

    public void sendDownloadExceptionEvent(long j, BaseException baseException, JSONObject jSONObject) throws JSONException {
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        if (baseException != null) {
            try {
                jSONObject.putOpt("error_code", Integer.valueOf(baseException.getErrorCode()));
                jSONObject.putOpt("ttdownloader_message", baseException.getErrorMessage());
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.dow1.ev.AdEventHandler", "sendDownloadExceptionEvent", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        sendUnityEvent("download_sdk_error", jSONObject, j);
    }

    public void sendEvent(String str, String str2, NativeDownloadModel nativeDownloadModel) throws JSONException {
        sendEvent(str, str2, (JSONObject) null, nativeDownloadModel);
    }

    public void sendUnityEvent(String str, JSONObject jSONObject, long j) throws JSONException {
        NativeDownloadModel nativeDownloadModel = ModelManager.getInstance().getNativeDownloadModel(j);
        if (nativeDownloadModel != null) {
            sendUnityEvent(str, jSONObject, nativeDownloadModel);
        }
    }

    public void sendEvent(String str, JSONObject jSONObject, NativeDownloadModel nativeDownloadModel) {
        sendEvent((String) null, str, jSONObject, nativeDownloadModel);
    }

    public void sendQuickAppEvent(long j, boolean z, int i) throws JSONException {
        String str;
        NativeDownloadModel nativeDownloadModel = ModelManager.getInstance().getNativeDownloadModel(j);
        if (nativeDownloadModel == null) {
            TTDownloaderMonitor.inst().monitorDataError("sendQuickAppEvent NativeDownloadModel notValid");
            return;
        }
        if (nativeDownloadModel.getModel().getQuickAppModel() == null) {
            return;
        }
        if (nativeDownloadModel.getModel() != null) {
            nativeDownloadModel.getModel().setFunnelType(3);
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("download_click_type", Integer.valueOf(i));
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dow1.ev.AdEventHandler", "sendQuickAppEvent", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        if (z) {
            str = "deeplink_quickapp_success";
        } else {
            str = "deeplink_quickapp_failed";
        }
        sendEvent(str, jSONObject, nativeDownloadModel);
    }

    public void sendDownloadCancelEvent(DownloadInfo downloadInfo, JSONObject jSONObject, boolean z) {
        NativeDownloadModel nativeModelByInfo;
        int i;
        int i2;
        int i3;
        int i4;
        if (downloadInfo == null || (nativeModelByInfo = ModelManager.getInstance().getNativeModelByInfo(downloadInfo)) == null || nativeModelByInfo.hasSendInstallFinish.get()) {
            return;
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        try {
            AdDownloadCompletedEventHandlerImpl.monitorDownloadInfo(jSONObject, downloadInfo);
            jSONObject.putOpt("fail_status", Integer.valueOf(nativeModelByInfo.getLastFailedErrCode()));
            jSONObject.putOpt("fail_msg", nativeModelByInfo.getLastFailedErrMsg());
            jSONObject.put("download_failed_times", nativeModelByInfo.getDownloadFailedTimes());
            if (downloadInfo.getTotalBytes() > 0) {
                jSONObject.put("download_percent", downloadInfo.getCurBytes() / downloadInfo.getTotalBytes());
            }
            jSONObject.put("download_status", downloadInfo.getRealStatus());
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (nativeModelByInfo.getTimeStamp() > 0) {
                jSONObject.put("time_from_start_download", jCurrentTimeMillis - nativeModelByInfo.getTimeStamp());
            }
            if (nativeModelByInfo.getRecentDownloadResumeTime() > 0) {
                jSONObject.put("time_from_download_resume", jCurrentTimeMillis - nativeModelByInfo.getRecentDownloadResumeTime());
            }
            int i5 = 1;
            if (nativeModelByInfo.isUpdateDownload()) {
                i = 1;
            } else {
                i = 2;
            }
            jSONObject.put("is_update_download", i);
            if (NotificationPermissionHelperKt.isNotificationEnabled()) {
                i2 = 1;
            } else {
                i2 = 2;
            }
            jSONObject.put("can_show_notification", i2);
            if (nativeModelByInfo.hasSendDownloadFailedFinally.get()) {
                i3 = 1;
            } else {
                i3 = 2;
            }
            jSONObject.put("has_send_download_failed_finally", i3);
            if (nativeModelByInfo.getDownloadFinishDate() == 0) {
                i4 = 1;
            } else {
                i4 = 2;
            }
            jSONObject.put("whether_cancel_in_downloading", i4);
            if (!z) {
                i5 = 2;
            }
            jSONObject.putOpt("is_cancel_from_dialog", Integer.valueOf(i5));
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dow1.ev.AdEventHandler", "sendDownloadCancelEvent", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        sendDownloadCancelEvent(jSONObject, nativeModelByInfo);
    }

    public void sendUserEvent(String str, JSONObject jSONObject, NativeDownloadModel nativeDownloadModel) {
        int i;
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        if (nativeDownloadModel == null) {
            TTDownloaderLogger.INSTANCE.innerLogE(TAG, "sendUserEvent", "sendUserEvent data is null");
        } else if (nativeDownloadModel.notValid()) {
            TTDownloaderLogger.INSTANCE.innerLogE(TAG, "sendUserEvent", "sendUserEvent NativeDownloadModel notValid");
            return;
        }
        IAdEventProvider iAdEventProvider = (IAdEventProvider) DownloadAdRuntimeProvider.getInnerService(IAdEventProvider.class);
        if (iAdEventProvider == null) {
            TTDownloaderLogger.INSTANCE.innerLogE(TAG, "sendUserEvent", "未获取到用户侧埋点发送能力的实例");
            return;
        }
        try {
            if (nativeDownloadModel != null) {
                JSONObject jSONObject2 = new JSONObject();
                EventAppendUtils.appendAppInfoForUserEvents(jSONObject2);
                if (DownloadAdRuntimeInitializer.INSTANCE.getEnableRuntimeForUserEvent().get()) {
                    i = 1;
                } else {
                    i = 2;
                }
                jSONObject2.putOpt("enable_normal_runtime_event", Integer.valueOf(i));
                ToolUtils.copyJson(jSONObject, jSONObject2);
                iAdEventProvider.sendUserEvent(str, ToolUtils.mergeJson(ToolUtils.getBaseJson(nativeDownloadModel), jSONObject2));
                return;
            }
            jSONObject.putOpt("bdal_no_basic_info", 1);
            iAdEventProvider.sendUserEvent(str, jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dow1.ev.AdEventHandler", "sendUserEvent", "java/lang/Exception", ProfileManager.VERSION);
            TTDownloaderMonitor.inst().monitorException(false, false, e, "sendUserEvent error");
        }
    }

    public void sendEvent(String str, String str2, JSONObject jSONObject, NativeDownloadModel nativeDownloadModel) throws JSONException {
        sendEvent(str, str2, jSONObject, nativeDownloadModel, 0);
    }

    public void sendUnityEvent(String str, JSONObject jSONObject, NativeDownloadModel nativeDownloadModel, int i) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        ToolUtils.safePut(jSONObject2, "unity_label", str);
        ToolUtils.copyJson(jSONObject, jSONObject2);
        sendEvent("embeded_ad", "ttdownloader_unity", jSONObject2, nativeDownloadModel, i);
    }

    public void sendEvent(String str, DownloadModel downloadModel, DownloadEventConfig downloadEventConfig, DownloadController downloadController) throws JSONException {
        sendEvent(str, new NativeDownloadModel(downloadModel, downloadEventConfig, downloadController));
    }

    public void sendEvent(String str, String str2, JSONObject jSONObject, NativeDownloadModel nativeDownloadModel, int i) throws JSONException {
        onEvent(str, str2, jSONObject, 0L, 0, nativeDownloadModel, i);
    }

    public void sendEvent(String str, String str2, JSONObject jSONObject, DownloadModel downloadModel, DownloadEventConfig downloadEventConfig, DownloadController downloadController) {
        sendEvent(str, str2, jSONObject, new NativeDownloadModel(downloadModel, downloadEventConfig, downloadController));
    }

    private void onEvent(String str, String str2, JSONObject jSONObject, long j, int i, NativeDownloadModel nativeDownloadModel, int i2) throws JSONException {
        String notEmptyStr;
        DownloadEventModel.Builder builder;
        String eventRefer;
        if (nativeDownloadModel == null) {
            TTDownloaderMonitor.inst().monitorDataError("onEvent data null");
            return;
        }
        if (nativeDownloadModel.notValid()) {
            TTDownloaderMonitor.inst().monitorDataError(false, false, "onEvent NativeDownloadModel notValid");
            return;
        }
        try {
            int i3 = 2;
            if (nativeDownloadModel.getExtra() == null) {
                notEmptyStr = ToolUtils.getNotEmptyStr(str, nativeDownloadModel.getEventTag(), "embeded_ad");
            } else {
                notEmptyStr = ToolUtils.getNotEmptyStr(str, nativeDownloadModel.getEventTag(), nativeDownloadModel.getExtra().optString("tag"), "embeded_ad");
            }
            JSONObject baseJson = ToolUtils.getBaseJson(nativeDownloadModel);
            baseJson.putOpt("original_tag", notEmptyStr);
            builder = new DownloadEventModel.Builder();
            builder.setTag(ToolUtils.getTagValue(str, str2, nativeDownloadModel));
            builder.setLabel(str2);
            builder.setIsAd(nativeDownloadModel.isAd());
            builder.setAdId(nativeDownloadModel.getId());
            builder.setLogExtra(nativeDownloadModel.getLogExtra());
            if (j <= 0) {
                j = nativeDownloadModel.getExtValue();
            }
            builder.setExtValue(j);
            if (nativeDownloadModel.getExtra() != null) {
                eventRefer = ToolUtils.getNotEmptyStr(nativeDownloadModel.getEventRefer(), nativeDownloadModel.getExtra().optString("refer"));
            } else {
                eventRefer = nativeDownloadModel.getEventRefer();
            }
            builder.setRefer(eventRefer);
            builder.setClickTrackUrl(nativeDownloadModel.getClickTrackUrl());
            builder.setExtJson(ToolUtils.mergeJson(baseJson, jSONObject));
            builder.setParamsJson(nativeDownloadModel.getParamsJson());
            builder.setExtraObject(nativeDownloadModel.getExtraEventObject());
            builder.setAdExtraDataObject(nativeDownloadModel.getEvent().getAdExtraDataObject());
            if (i > 0) {
                i3 = i;
            }
            builder.setEventSource(i3);
            builder.setIsV3(nativeDownloadModel.isV3Event());
        } catch (Exception e) {
            e = e;
        }
        try {
            onEvent(builder.build(), i2);
        } catch (Exception e2) {
            e = e2;
            CatcherTrace.reportThrowable(e, "c.s.a.dow1.ev.AdEventHandler", "oe", "java/lang/Exception", ProfileManager.VERSION);
            TTDownloaderMonitor.inst().monitorException(e, "onEvent");
        }
    }
}
