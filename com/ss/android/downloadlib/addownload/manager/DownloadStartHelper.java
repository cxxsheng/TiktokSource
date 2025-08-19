package com.ss.android.downloadlib.addownload.manager;

import android.content.Context;
import android.net.Uri;
import android.os.Message;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ad.applinksdk.model.BizLineType;
import com.ss.android.download.api.runtime.IAdSDKSettingsProvider;
import com.ss.android.downloadad.api.download.AdDownloadController;
import com.ss.android.downloadad.api.download.AdDownloadModel;
import com.ss.android.downloadad.api.model.NativeDownloadModel;
import com.ss.android.downloadlib.addownload.DownloadAdRuntimeProvider;
import com.ss.android.downloadlib.addownload.DownloadInsideHelper;
import com.ss.android.downloadlib.addownload.DownloadPackageClickIdInsertHelper;
import com.ss.android.downloadlib.addownload.model.RealChainInfo;
import com.ss.android.downloadlib.addownload.optimize.AppDownloadDiskSpaceHandler;
import com.ss.android.downloadlib.event.AdEventHandler;
import com.ss.android.downloadlib.utils.DownloadDataAdapterUtils;
import com.ss.android.downloadlib.utils.DownloadSettingUtils;
import com.ss.android.downloadlib.utils.TTDownloaderLogger;
import com.ss.android.downloadlib.utils.ToolUtils;
import com.ss.android.socialbase.appdownloader.AppTaskBuilder;
import com.ss.android.socialbase.downloader.depend.IDownloadCdnListener;
import com.ss.android.socialbase.downloader.depend.IDownloadListener;
import com.ss.android.socialbase.downloader.model.DownloadCdnStats;
import com.ss.android.socialbase.downloader.model.HttpHeader;
import com.ss.android.socialbase.downloader.setting.DownloadSetting;
import java.net.MalformedURLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class DownloadStartHelper {
    public static final DownloadStartHelper INSTANCE = new DownloadStartHelper();

    public final boolean isDownloadStarted(RealChainInfo realChainInfo) {
        if (realChainInfo.getDownloadInfo() != null && realChainInfo.getDownloadInfo().getStatus() != 0) {
            return true;
        }
        return false;
    }

    public final void sendUiChangeMessage(RealChainInfo realChainInfo) {
        Message messageObtain = Message.obtain();
        messageObtain.what = 3;
        messageObtain.obj = realChainInfo.getDownloadInfo();
        realChainInfo.getDownloadInfoChangeHandler().sendMessage(messageObtain);
    }

    private final boolean checkNeedAutoInstall(NativeDownloadModel nativeDownloadModel) {
        AdDownloadModel model = nativeDownloadModel.getModel();
        Intrinsics.checkExpressionValueIsNotNull(model, "nativeDownloadModel.model");
        boolean zIsAutoInstall = model.isAutoInstall();
        if (nativeDownloadModel.getModel() != null) {
            AdDownloadModel model2 = nativeDownloadModel.getModel();
            if (model2 != null) {
                if (model2.getIsOrderDownload() == 1 && DownloadSettingUtils.getSetting(nativeDownloadModel).optInt("order_download_push_retain_opt", 0) == 1) {
                    return false;
                }
                return zIsAutoInstall;
            }
            throw new TypeCastException("null cannot be cast to non-null type com.ss.android.downloadad.api.download.AdDownloadModel");
        }
        return zIsAutoInstall;
    }

    private final String generateDownloadExtraInfo(NativeDownloadModel nativeDownloadModel) throws JSONException {
        AdDownloadModel model = nativeDownloadModel.getModel();
        Intrinsics.checkExpressionValueIsNotNull(model, "nativeDownloadModel.model");
        String strValueOf = String.valueOf(model.getId());
        AdDownloadModel model2 = nativeDownloadModel.getModel();
        Intrinsics.checkExpressionValueIsNotNull(model2, "nativeDownloadModel.model");
        String notificationJumpUrl = model2.getNotificationJumpUrl();
        AdDownloadModel model3 = nativeDownloadModel.getModel();
        Intrinsics.checkExpressionValueIsNotNull(model3, "nativeDownloadModel.model");
        boolean zIsShowToast = model3.isShowToast();
        AdDownloadModel model4 = nativeDownloadModel.getModel();
        Intrinsics.checkExpressionValueIsNotNull(model4, "nativeDownloadModel.model");
        String strGenerateDownloadExtra = DownloadDataAdapterUtils.generateDownloadExtra(strValueOf, notificationJumpUrl, zIsShowToast, String.valueOf(model4.getModelType()));
        Intrinsics.checkExpressionValueIsNotNull(strGenerateDownloadExtra, "DownloadDataAdapterUtils…Type.toString()\n        )");
        return strGenerateDownloadExtra;
    }

    private final int generateExecutorGroup(NativeDownloadModel nativeDownloadModel) {
        AdDownloadModel model = nativeDownloadModel.getModel();
        Intrinsics.checkExpressionValueIsNotNull(model, "nativeDownloadModel.model");
        int executorGroup = model.getExecutorGroup();
        AdDownloadModel model2 = nativeDownloadModel.getModel();
        Intrinsics.checkExpressionValueIsNotNull(model2, "nativeDownloadModel.model");
        if (model2.isAd() || DownloadInsideHelper.isGame(nativeDownloadModel.getModel())) {
            executorGroup = 4;
        }
        if (DownloadInsideHelper.checkGameUnionCustomExecutorOpen(nativeDownloadModel.getModel())) {
            return 7;
        }
        return executorGroup;
    }

    private final List<HttpHeader> generateHeaderList(NativeDownloadModel nativeDownloadModel) throws JSONException {
        JSONObject tTDownloaderAdSettings;
        AdDownloadModel model = nativeDownloadModel.getModel();
        Intrinsics.checkExpressionValueIsNotNull(model, "nativeDownloadModel.model");
        Map<String, String> headers = model.getHeaders();
        ArrayList arrayList = new ArrayList();
        if (DownloadSettingUtils.checkIfOverrideEnabled(nativeDownloadModel)) {
            HttpHeader redirectUrlHeader = DownloadInsideHelper.getRedirectUrlHeader();
            Intrinsics.checkExpressionValueIsNotNull(redirectUrlHeader, "DownloadInsideHelper.getRedirectUrlHeader()");
            arrayList.add(redirectUrlHeader);
        } else if (DownloadSettingUtils.checkEnableGetRedirectDownloadUrl(nativeDownloadModel)) {
            HttpHeader redirectPartialUrlHeader = DownloadInsideHelper.getRedirectPartialUrlHeader();
            Intrinsics.checkExpressionValueIsNotNull(redirectPartialUrlHeader, "DownloadInsideHelper.getRedirectPartialUrlHeader()");
            arrayList.add(redirectPartialUrlHeader);
        }
        IAdSDKSettingsProvider iAdSDKSettingsProvider = (IAdSDKSettingsProvider) DownloadAdRuntimeProvider.getInnerService(IAdSDKSettingsProvider.class, null);
        if (iAdSDKSettingsProvider != null && (tTDownloaderAdSettings = iAdSDKSettingsProvider.getTTDownloaderAdSettings()) != null && tTDownloaderAdSettings.optInt("enable_send_click_id_in_apk", 1) == 1) {
            HttpHeader httpHeaderInsertClickId = DownloadPackageClickIdInsertHelper.getInstance().insertClickId(nativeDownloadModel);
            if (httpHeaderInsertClickId != null) {
                arrayList.add(httpHeaderInsertClickId);
                TTDownloaderLogger.INSTANCE.innerLogD("DownloadStartHelper", "startDownloadWithNewDownloader", "成功在HttpHeader中添加clickid信息");
            }
            HttpHeader httpHeaderInsertClickIdNature = DownloadPackageClickIdInsertHelper.getInstance().insertClickIdNature(nativeDownloadModel);
            if (httpHeaderInsertClickIdNature != null) {
                arrayList.add(httpHeaderInsertClickIdNature);
                TTDownloaderLogger.INSTANCE.innerLogD("DownloadStartHelper", "startDownloadWithNewDownloader", "成功在HttpHeader中添加clickid信息");
            }
        }
        if (headers != null) {
            for (Map.Entry<String, String> entry : headers.entrySet()) {
                arrayList.add(new HttpHeader(entry.getKey(), entry.getValue()));
            }
        }
        return arrayList;
    }

    private final String generateDownloadMonitorScene(NativeDownloadModel nativeDownloadModel, JSONObject jSONObject) {
        if (DownloadSettingUtils.checkEnableSegmentDownload(nativeDownloadModel.getModel(), jSONObject)) {
            return "ad_segment_download";
        }
        AdDownloadModel model = nativeDownloadModel.getModel();
        Intrinsics.checkExpressionValueIsNotNull(model, "nativeDownloadModel.model");
        return model.getSdkMonitorScene();
    }

    private final void setDownloadCdnListener(final NativeDownloadModel nativeDownloadModel, AppTaskBuilder appTaskBuilder) {
        if (DownloadInsideHelper.isGameUnionLive(nativeDownloadModel.getModel())) {
            appTaskBuilder.cdnListener(new IDownloadCdnListener() { // from class: com.ss.android.downloadlib.addownload.manager.DownloadStartHelper.setDownloadCdnListener.1
                @Override // com.ss.android.socialbase.downloader.depend.IDownloadCdnListener
                public final void onCollectStats(DownloadCdnStats downloadCdnStats) throws JSONException {
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.putOpt("cdn_is_ttnet", Boolean.valueOf(downloadCdnStats.isTTNet));
                        jSONObject.putOpt("cdn_error_code", Integer.valueOf(downloadCdnStats.errorCode));
                        jSONObject.putOpt("cdn_error_message", downloadCdnStats.errorMsg);
                        jSONObject.putOpt("cdn_response_code", Integer.valueOf(downloadCdnStats.responseCode));
                        jSONObject.putOpt("cdn_cache_hit", Boolean.valueOf(downloadCdnStats.cacheHit));
                        jSONObject.putOpt("cdn_host", downloadCdnStats.host);
                        jSONObject.putOpt("cdn_ip", downloadCdnStats.ip);
                        AdEventHandler.getInstance().sendEvent("gamecp_cdn_performance", jSONObject, nativeDownloadModel);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.dow1.add1.man.DownloadStartHelper$setDownloadCdnListener$1", "onCollectStats", "java/lang/Exception", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
            });
        }
    }

    private final void setDownloadDiskSpaceHandler(DownloadSetting downloadSetting, AppTaskBuilder appTaskBuilder) {
        if (downloadSetting.optInt("clear_space_use_disk_handler", 0) == 1) {
            appTaskBuilder.diskSpaceHandler(new AppDownloadDiskSpaceHandler());
        }
    }

    private final void setDownloadNotification(DownloadSetting downloadSetting, AppTaskBuilder appTaskBuilder) {
        if (downloadSetting.optInt("notification_opt_2", 0) == 1) {
            appTaskBuilder.showNotification(false);
            appTaskBuilder.autoInstallWithoutNotification(true);
        }
    }

    private final void setDownloadMimeType(NativeDownloadModel nativeDownloadModel, AppTaskBuilder appTaskBuilder) {
        AdDownloadModel model = nativeDownloadModel.getModel();
        Intrinsics.checkExpressionValueIsNotNull(model, "nativeDownloadModel.model");
        if (!TextUtils.isEmpty(model.getMimeType())) {
            AdDownloadModel model2 = nativeDownloadModel.getModel();
            Intrinsics.checkExpressionValueIsNotNull(model2, "nativeDownloadModel.model");
            appTaskBuilder.mimeType(model2.getMimeType());
            return;
        }
        appTaskBuilder.mimeType("application/vnd.android.package-archive");
    }

    private final void setDownloadTaskKey(NativeDownloadModel nativeDownloadModel, AppTaskBuilder appTaskBuilder) {
        if (nativeDownloadModel.getModel() != null) {
            AdDownloadModel model = nativeDownloadModel.getModel();
            Intrinsics.checkExpressionValueIsNotNull(model, "nativeDownloadModel.model");
            if (!TextUtils.isEmpty(model.getDownloadHandlerTaskKey())) {
                AdDownloadModel model2 = nativeDownloadModel.getModel();
                Intrinsics.checkExpressionValueIsNotNull(model2, "nativeDownloadModel.model");
                appTaskBuilder.taskKey(model2.getDownloadHandlerTaskKey());
            }
        }
    }

    private final JSONObject generateDownloadSettingJson(NativeDownloadModel nativeDownloadModel, DownloadSetting downloadSetting) throws JSONException {
        JSONObject taskSettingJson = DownloadSettingUtils.getTaskSettingJson(nativeDownloadModel.getModel());
        JSONObject jSONObjectCheckNonAdFailResumeDownload = DownloadSettingUtils.checkNonAdFailResumeDownload(nativeDownloadModel);
        if (jSONObjectCheckNonAdFailResumeDownload != null) {
            taskSettingJson = ToolUtils.mergeJson(taskSettingJson, jSONObjectCheckNonAdFailResumeDownload);
        }
        if (!nativeDownloadModel.getController().enableAH()) {
            taskSettingJson = ToolUtils.copyJson(taskSettingJson);
            ToolUtils.safePut(taskSettingJson, "ah_plans", new JSONArray());
        } else if (downloadSetting.optInt("enable_ah_plan_by_url", 0) == 1) {
            try {
                AdDownloadModel model = nativeDownloadModel.getModel();
                Intrinsics.checkExpressionValueIsNotNull(model, "nativeDownloadModel.model");
                Uri url = Uri.parse(model.getDownloadUrl());
                Intrinsics.checkExpressionValueIsNotNull(url, "url");
                if (!Intrinsics.areEqual("apps.bytesfield.com", url.getHost())) {
                    taskSettingJson = ToolUtils.copyJson(taskSettingJson);
                    ToolUtils.safePut(taskSettingJson, "ah_plans", new JSONArray());
                }
            } catch (MalformedURLException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.dow1.add1.man.DownloadStartHelper", "generateDownloadSettingJson", "java/net/MalformedURLException", ProfileManager.VERSION);
            }
        }
        if (DownloadInsideHelper.isGame(nativeDownloadModel.getModel())) {
            ToolUtils.safePut(taskSettingJson, "enable_replace_external_path", 0);
            return taskSettingJson;
        }
        if (downloadSetting.optInt("enable_external_ttdownload", 0) == 1) {
            ToolUtils.safePut(taskSettingJson, "enable_replace_external_path", 1);
            return taskSettingJson;
        }
        ToolUtils.safePut(taskSettingJson, "enable_replace_external_path", 0);
        return taskSettingJson;
    }

    private final void setDownloadPriority(NativeDownloadModel nativeDownloadModel, AppTaskBuilder appTaskBuilder, JSONObject jSONObject) {
        if (nativeDownloadModel.getModel() != null && DownloadSettingUtils.checkPackageDownloadPriority(nativeDownloadModel.getModel(), jSONObject)) {
            TTDownloaderLogger.INSTANCE.innerLogD("DownloadStartHelper", "startDownloadWithNewDownloader", "将当前下载任务的优先级调至最高");
            AdEventHandler.getInstance().sendUserEvent("bdal_ad_package_download_priority", jSONObject, nativeDownloadModel);
            appTaskBuilder.taskPriority(5);
        }
    }

    private final void setIgnoreIntercept(DownloadSetting downloadSetting, NativeDownloadModel nativeDownloadModel, AppTaskBuilder appTaskBuilder) {
        if ((DownloadInsideHelper.callSceneIsAdComplianceData(nativeDownloadModel.getModel()) || nativeDownloadModel.getModel().ignoreIntercept()) && downloadSetting.optInt("disable_download", 0) == 0) {
            appTaskBuilder.ignoreInterceptor(true);
        }
    }

    public final AppTaskBuilder generateAppTaskBuilder(Context context, NativeDownloadModel nativeDownloadModel, DownloadSetting downloadSetting, String str, IDownloadListener iDownloadListener, JSONObject jSONObject) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        String string;
        JSONObject jSONObjectGenerateDownloadSettingJson = generateDownloadSettingJson(nativeDownloadModel, downloadSetting);
        AdDownloadModel model = nativeDownloadModel.getModel();
        Intrinsics.checkExpressionValueIsNotNull(model, "nativeDownloadModel.model");
        AppTaskBuilder appTaskBuilder = new AppTaskBuilder(context, model.getDownloadUrl(), DownloadInsideHelper.getBpeaToken(nativeDownloadModel));
        AdDownloadModel model2 = nativeDownloadModel.getModel();
        Intrinsics.checkExpressionValueIsNotNull(model2, "nativeDownloadModel.model");
        appTaskBuilder.backUpUrls(model2.getBackupUrls());
        AdDownloadModel model3 = nativeDownloadModel.getModel();
        Intrinsics.checkExpressionValueIsNotNull(model3, "nativeDownloadModel.model");
        appTaskBuilder.name(model3.getName());
        appTaskBuilder.extra(generateDownloadExtraInfo(nativeDownloadModel));
        appTaskBuilder.headers(generateHeaderList(nativeDownloadModel));
        AdDownloadModel model4 = nativeDownloadModel.getModel();
        Intrinsics.checkExpressionValueIsNotNull(model4, "nativeDownloadModel.model");
        appTaskBuilder.showNotification(model4.isShowNotification());
        AdDownloadModel model5 = nativeDownloadModel.getModel();
        Intrinsics.checkExpressionValueIsNotNull(model5, "nativeDownloadModel.model");
        appTaskBuilder.needWifi(model5.isNeedWifi());
        AdDownloadModel model6 = nativeDownloadModel.getModel();
        Intrinsics.checkExpressionValueIsNotNull(model6, "nativeDownloadModel.model");
        appTaskBuilder.saveName(model6.getFileName());
        appTaskBuilder.savePath(str);
        AdDownloadModel model7 = nativeDownloadModel.getModel();
        Intrinsics.checkExpressionValueIsNotNull(model7, "nativeDownloadModel.model");
        appTaskBuilder.iconUrl(model7.getAppIcon());
        AdDownloadModel model8 = nativeDownloadModel.getModel();
        Intrinsics.checkExpressionValueIsNotNull(model8, "nativeDownloadModel.model");
        appTaskBuilder.md5(model8.getMd5());
        appTaskBuilder.monitorScene(generateDownloadMonitorScene(nativeDownloadModel, jSONObject));
        AdDownloadModel model9 = nativeDownloadModel.getModel();
        Intrinsics.checkExpressionValueIsNotNull(model9, "nativeDownloadModel.model");
        appTaskBuilder.expectFileLength(model9.getExpectFileLength());
        appTaskBuilder.mainThreadListener(iDownloadListener);
        boolean z6 = false;
        if (!nativeDownloadModel.getModel().needIndependentProcess() && downloadSetting.optInt("need_independent_process", 0) != 1) {
            z = false;
        } else {
            z = true;
        }
        appTaskBuilder.needIndependentProcess(z);
        AdDownloadModel model10 = nativeDownloadModel.getModel();
        Intrinsics.checkExpressionValueIsNotNull(model10, "nativeDownloadModel.model");
        appTaskBuilder.fileUriProvider(model10.getDownloadFileUriProvider());
        appTaskBuilder.autoInstallWithoutNotification(nativeDownloadModel.getModel().autoInstallWithoutNotification());
        AdDownloadModel model11 = nativeDownloadModel.getModel();
        Intrinsics.checkExpressionValueIsNotNull(model11, "nativeDownloadModel.model");
        appTaskBuilder.packageName(model11.getPackageName());
        appTaskBuilder.minProgressTimeMsInterval(1000);
        appTaskBuilder.maxProgressCount(100);
        appTaskBuilder.downloadSetting(jSONObjectGenerateDownloadSettingJson);
        appTaskBuilder.needDefaultHttpServiceBackUp(true);
        appTaskBuilder.needReuseFirstConnection(true);
        appTaskBuilder.retryCount(downloadSetting.optInt("retry_count", 5));
        appTaskBuilder.backUpUrlRetryCount(downloadSetting.optInt("backup_url_retry_count", 0));
        appTaskBuilder.needReuseFirstConnection(true);
        if (downloadSetting.optInt("need_head_connection", 0) == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        appTaskBuilder.headConnectionAvailable(z2);
        if (downloadSetting.optInt("need_https_to_http_retry", 0) == 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        appTaskBuilder.needHttpsToHttpRetry(z3);
        if (downloadSetting.optInt("need_chunk_downgrade_retry", 1) == 1) {
            z4 = true;
        } else {
            z4 = false;
        }
        appTaskBuilder.needChunkDowngradeRetry(z4);
        if (downloadSetting.optInt("need_retry_delay", 0) == 1) {
            z5 = true;
        } else {
            z5 = false;
        }
        appTaskBuilder.needRetryDelay(z5);
        appTaskBuilder.retryDelayTimeArray(downloadSetting.optString("retry_delay_time_array"));
        if (downloadSetting.optInt("need_reuse_runnable", 0) == 1) {
            z6 = true;
        }
        appTaskBuilder.needReuseChunkRunnable(z6);
        appTaskBuilder.executorGroup(generateExecutorGroup(nativeDownloadModel));
        appTaskBuilder.autoInstall(checkNeedAutoInstall(nativeDownloadModel));
        appTaskBuilder.distinctDirectory(nativeDownloadModel.getModel().distinctDir());
        AdDownloadModel model12 = nativeDownloadModel.getModel();
        Intrinsics.checkExpressionValueIsNotNull(model12, "nativeDownloadModel.model");
        BizLineType bizLineType = model12.getBizLineType();
        if (bizLineType != null) {
            string = bizLineType.toString();
        } else {
            string = null;
        }
        appTaskBuilder.installBizType(string);
        AdDownloadController controller = nativeDownloadModel.getController();
        Intrinsics.checkExpressionValueIsNotNull(controller, "nativeDownloadModel.controller");
        appTaskBuilder.installCertId(controller.getCertId());
        AdDownloadController controller2 = nativeDownloadModel.getController();
        Intrinsics.checkExpressionValueIsNotNull(controller2, "nativeDownloadModel.controller");
        appTaskBuilder.installBizParamsJson(controller2.getBizParamsJson());
        AdDownloadModel model13 = nativeDownloadModel.getModel();
        Intrinsics.checkExpressionValueIsNotNull(model13, "nativeDownloadModel.model");
        appTaskBuilder.throttleNetSpeed(model13.getThrottleNetSpeed());
        setDownloadMimeType(nativeDownloadModel, appTaskBuilder);
        setDownloadNotification(downloadSetting, appTaskBuilder);
        setIgnoreIntercept(downloadSetting, nativeDownloadModel, appTaskBuilder);
        setDownloadCdnListener(nativeDownloadModel, appTaskBuilder);
        setDownloadPriority(nativeDownloadModel, appTaskBuilder, jSONObject);
        setDownloadDiskSpaceHandler(downloadSetting, appTaskBuilder);
        setDownloadTaskKey(nativeDownloadModel, appTaskBuilder);
        return appTaskBuilder;
    }
}
