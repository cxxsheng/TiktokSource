package com.ss.android.downloadlib.addownload;

import X.C12VK;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.MediaStore;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.download.api.download.DownloadModel;
import com.ss.android.download.api.runtime.IAdHostUIProvider;
import com.ss.android.download.api.runtime.IAdSDKSettingsProvider;
import com.ss.android.downloadad.api.download.AdDownloadModel;
import com.ss.android.downloadad.api.model.NativeDownloadModel;
import com.ss.android.downloadlib.DownloadDispatcher;
import com.ss.android.downloadlib.addownload.model.ModelManager;
import com.ss.android.downloadlib.downloader.ApkModifyNameManager;
import com.ss.android.downloadlib.downloader.ApkParseManager;
import com.ss.android.downloadlib.event.AdEventHandler;
import com.ss.android.downloadlib.exception.TTDownloaderMonitor;
import com.ss.android.downloadlib.utils.DownloadSettingUtils;
import com.ss.android.downloadlib.utils.TTDownloaderLogger;
import com.ss.android.downloadlib.utils.ToolUtils;
import com.ss.android.socialbase.appdownloader.AhUtils;
import com.ss.android.socialbase.appdownloader.AppDownloadUtils;
import com.ss.android.socialbase.appdownloader.AppDownloader;
import com.ss.android.socialbase.appdownloader.AppTaskBuilder;
import com.ss.android.socialbase.appdownloader.DownloadHandlerService;
import com.ss.android.socialbase.appdownloader.depend.IAppDownloadEventHandler;
import com.ss.android.socialbase.downloader.downloader.DownloadComponentManager;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.file.DownloadFileUtils;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.model.HttpHeader;
import com.ss.android.socialbase.downloader.setting.DownloadSetting;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapphost.AppbrandHostConstants;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.regex.Matcher;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class DownloadInsideHelper {
    public static final String TAG = "DownloadInsideHelper";
    public static final ArrayList<String> appLinkWhiteList = new ArrayList<>();

    public static boolean isAllowDeepLinkOnly(int i) {
        return i == 2;
    }

    public static boolean isAllowNormalLink(int i) {
        return i == 0 || i == 1;
    }

    public static boolean checkProgressOptOpen() {
        IAdSDKSettingsProvider iAdSDKSettingsProvider = (IAdSDKSettingsProvider) DownloadAdRuntimeProvider.getInnerService(IAdSDKSettingsProvider.class);
        if (iAdSDKSettingsProvider == null || iAdSDKSettingsProvider.getTTDownloaderAdSettings().optInt("enable_download_progress_handle", 0) != 1) {
            return false;
        }
        return true;
    }

    public static HttpHeader getRedirectPartialUrlHeader() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("url", "enable");
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dow1.add1.DownloadInsideHelper", "getRedirectPartialUrlHeader", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return new HttpHeader("extra_ttnet_save_redirect_partial_url", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
    }

    public static HttpHeader getRedirectUrlHeader() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, "enable");
            jSONObject.put("query", "append");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.dow1.add1.DownloadInsideHelper", "getRedirectUrlHeader", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        return new HttpHeader("extra_ttnet_save_redirect_partial_url", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
    }

    public static void processWhenWebUrlNull() {
        TTDownloaderMonitor.inst().monitorDataError("open_web_null");
        final IAdHostUIProvider iAdHostUIProvider = (IAdHostUIProvider) DownloadAdRuntimeProvider.getInnerService(IAdHostUIProvider.class);
        DownloadDispatcher.getInstance().getMainHandler().post(new Runnable() { // from class: com.ss.android.downloadlib.addownload.DownloadInsideHelper.2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                IAdHostUIProvider iAdHostUIProvider2 = iAdHostUIProvider;
                if (iAdHostUIProvider2 != null) {
                    iAdHostUIProvider2.showToast(10, GlobalInfo.getContext(), null, "资源信息获取不全[001]", null, 0);
                }
            }
        });
    }

    public static boolean canAddToDownloadManage(NativeDownloadModel nativeDownloadModel) {
        if (nativeDownloadModel != null && nativeDownloadModel.getController().isAddToDownloadManage()) {
            return true;
        }
        return false;
    }

    public static boolean checkDownloadPretendNewStrategyEnable(NativeDownloadModel nativeDownloadModel) {
        if (DownloadSettingUtils.getSetting(nativeDownloadModel).optInt("whether_open_percent_pretend_new_strategy", 0) != 1) {
            return false;
        }
        return true;
    }

    public static String getClickIdHeaderFromExtra(JSONObject jSONObject) {
        if (jSONObject != null) {
            return jSONObject.optString("clickid");
        }
        return null;
    }

    public static int getDownloadPretendNewFirstHalfStrategy(NativeDownloadModel nativeDownloadModel) {
        return DownloadSettingUtils.getSetting(nativeDownloadModel).optInt("percent_pretend_new_strategy_first_half_value", 0);
    }

    public static int getDownloadPretendNewSecondHalfStrategy(NativeDownloadModel nativeDownloadModel) {
        return DownloadSettingUtils.getSetting(nativeDownloadModel).optInt("percent_pretend_new_strategy_second_half_value", 0);
    }

    public static int getDownloadPretendNewStrategy(NativeDownloadModel nativeDownloadModel) {
        return DownloadSettingUtils.getSetting(nativeDownloadModel).optInt("percent_pretend_new_strategy_value", 0);
    }

    public static int getDownloadPretendNewStrategyFirstHalfRoundsValue(NativeDownloadModel nativeDownloadModel) {
        return DownloadSettingUtils.getSetting(nativeDownloadModel).optInt("percent_pretend_new_strategy_first_half_rounds_value", 0);
    }

    public static int getDownloadPretendNewStrategyRoundsValue(NativeDownloadModel nativeDownloadModel) {
        return DownloadSettingUtils.getSetting(nativeDownloadModel).optInt("percent_pretend_new_strategy_rounds_value", 0);
    }

    public static int getRandomClickStartPercentStrategy(NativeDownloadModel nativeDownloadModel) {
        return DownloadSettingUtils.getSetting(nativeDownloadModel).optInt("random_click_start_percent_strategy_value", 0);
    }

    public static boolean isAppLinkAd(long j) {
        if (ModelManager.getInstance().getNativeDownloadModelForAppLink(j) == null) {
            return true;
        }
        return false;
    }

    public static boolean isGame(DownloadModel downloadModel) {
        if (downloadModel != null && downloadModel.getModelType() == 2) {
            return true;
        }
        return false;
    }

    public static boolean isGameDownload(DownloadModel downloadModel) {
        if (downloadModel == null || downloadModel.getCallScene() != 8) {
            return false;
        }
        return true;
    }

    public static boolean shouldAddToDownloadManage(NativeDownloadModel nativeDownloadModel) {
        if (isDownloadDataValid(nativeDownloadModel) && canAddToDownloadManage(nativeDownloadModel)) {
            return true;
        }
        return false;
    }

    public static boolean callSceneIsAdComplianceData(DownloadModel downloadModel) {
        if (downloadModel == null) {
            return false;
        }
        if (downloadModel.getCallScene() <= 0 && !downloadModel.isAd() && TextUtils.isEmpty(downloadModel.getComplianceData())) {
            return false;
        }
        return true;
    }

    public static String getGameNameFromExtra(JSONObject jSONObject) {
        if (jSONObject != null) {
            try {
                return jSONObject.optString("game_name");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.dow1.add1.DownloadInsideHelper", "getGameNameFromExtra", "java/lang/Exception", ProfileManager.VERSION);
                TTDownloaderMonitor.inst().monitorException(e, "get game name error");
                return null;
            }
        }
        return null;
    }

    public static String getMimeType(DownloadModel downloadModel) {
        if (!TextUtils.isEmpty(downloadModel.getMimeType())) {
            return downloadModel.getMimeType();
        }
        return "application/vnd.android.package-archive";
    }

    public static boolean isAllowDeepLink(NativeDownloadModel nativeDownloadModel) {
        if (nativeDownloadModel.getController().getLinkMode() == 2 || nativeDownloadModel.getController().getLinkMode() == 1) {
            return true;
        }
        return checkPackageNameInAppLinkWhiteList(nativeDownloadModel);
    }

    public static boolean isRecommendAd(DownloadModel downloadModel) {
        if (downloadModel.isAd() && (downloadModel instanceof AdDownloadModel) && downloadModel.getModelType() == 1) {
            return true;
        }
        return false;
    }

    public static boolean checkGameUnionCustomExecutorOpen(DownloadModel downloadModel) {
        IAdSDKSettingsProvider iAdSDKSettingsProvider = (IAdSDKSettingsProvider) DownloadAdRuntimeProvider.getInnerService(IAdSDKSettingsProvider.class);
        if (!isGameUnionLive(downloadModel)) {
            return false;
        }
        if (DownloadSettingUtils.getSetting(downloadModel).optInt("enable_game_union_custom_executor", 0) != 1 && (iAdSDKSettingsProvider == null || iAdSDKSettingsProvider.getTTDownloaderAdSettings().optInt("enable_game_union_custom_executor", 0) != 1)) {
            return false;
        }
        return true;
    }

    public static boolean checkProgressOptOpen(NativeDownloadModel nativeDownloadModel) {
        IAdSDKSettingsProvider iAdSDKSettingsProvider = (IAdSDKSettingsProvider) DownloadAdRuntimeProvider.getInnerService(IAdSDKSettingsProvider.class);
        if (!isGameUnionLive(nativeDownloadModel.getModel())) {
            return false;
        }
        if (DownloadSetting.obtain(nativeDownloadModel.getDownloadId()).optInt("enable_download_progress_handle", 0) != 1 && (iAdSDKSettingsProvider == null || iAdSDKSettingsProvider.getTTDownloaderAdSettings().optInt("enable_download_progress_handle", 0) != 1)) {
            return false;
        }
        return true;
    }

    public static boolean checkTaskQueueOptOpen(NativeDownloadModel nativeDownloadModel) {
        IAdSDKSettingsProvider iAdSDKSettingsProvider = (IAdSDKSettingsProvider) DownloadAdRuntimeProvider.getInnerService(IAdSDKSettingsProvider.class);
        if (!isGameUnionLive(nativeDownloadModel.getModel())) {
            return false;
        }
        if ((DownloadSetting.obtain(nativeDownloadModel.getDownloadId()).optInt("enable_download_task_queue", 0) != 1 && (iAdSDKSettingsProvider == null || iAdSDKSettingsProvider.getTTDownloaderAdSettings().optInt("enable_download_task_queue", 0) != 1)) || !checkGameUnionCustomExecutorOpen(nativeDownloadModel.getModel())) {
            return false;
        }
        return true;
    }

    public static String getClickIdFromLogExtra(DownloadModel downloadModel) {
        try {
            if (!TextUtils.isEmpty(downloadModel.getLogExtra())) {
                return new JSONObject(downloadModel.getLogExtra()).optString("clickid");
            }
            return null;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dow1.add1.DownloadInsideHelper", "getClickIdFromLogExtra", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public static String getClickIdHeaderFromLogExtra(String str) {
        try {
            if (!TextUtils.isEmpty(str)) {
                return new JSONObject(str).optString("clickid");
            }
            return null;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dow1.add1.DownloadInsideHelper", "getClickIdHeaderFromLogExtra", "org/json/JSONException", ProfileManager.VERSION);
            GlobalInfo.getTTMonitor().monitorException(e, "parseLogExtra Error");
            return null;
        }
    }

    public static String getGameIdFromExtra(JSONObject jSONObject) {
        if (jSONObject != null) {
            try {
                return jSONObject.optJSONObject("dygame_info").optString("game_id");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.dow1.add1.DownloadInsideHelper", "ggaidfex", "java/lang/Exception", ProfileManager.VERSION);
                TTDownloaderMonitor.inst().monitorException(e, "get game id error");
                return null;
            }
        }
        return null;
    }

    public static String getIntentExtraFromLogExtra(DownloadModel downloadModel) {
        try {
            if (!TextUtils.isEmpty(downloadModel.getLogExtra())) {
                return new JSONObject(downloadModel.getLogExtra()).optString("intent_extra");
            }
            return null;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dow1.add1.DownloadInsideHelper", "getIntentExtraFromLogExtra", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public static String getNotificationJumpUrl(DownloadInfo downloadInfo) {
        if (downloadInfo == null) {
            return null;
        }
        try {
            String extra = downloadInfo.getExtra();
            if (!TextUtils.isEmpty(extra)) {
                return new JSONObject(extra).optString("notification_jump_url", null);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dow1.add1.DownloadInsideHelper", "getNotificationJumpUrl", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return null;
    }

    public static int isActionManuallyInGameUnion(JSONObject jSONObject) {
        if (jSONObject != null) {
            try {
                return jSONObject.optJSONObject("dygame_info").optJSONObject("fresh_extra").optInt("is_action_manually", 1);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.dow1.add1.DownloadInsideHelper", "isActionManuallyInGameUnion", "java/lang/Exception", ProfileManager.VERSION);
                TTDownloaderMonitor.inst().monitorException(e, "get game id error");
            }
        }
        return 1;
    }

    public static boolean isAdDownload(DownloadModel downloadModel) {
        if (downloadModel == null || isGameDownload(downloadModel)) {
            return false;
        }
        if (downloadModel.getCallScene() <= 0 && !downloadModel.isAd() && TextUtils.isEmpty(downloadModel.getComplianceData())) {
            return false;
        }
        return true;
    }

    public static boolean isDownloadDataValid(NativeDownloadModel nativeDownloadModel) {
        if (nativeDownloadModel != null && nativeDownloadModel.getModel() != null && !TextUtils.isEmpty(nativeDownloadModel.getModel().getPackageName()) && !TextUtils.isEmpty(nativeDownloadModel.getModel().getDownloadUrl())) {
            return true;
        }
        return false;
    }

    public static boolean isGameUnionLive(DownloadModel downloadModel) {
        if (downloadModel != null && downloadModel.getExtra() != null && TextUtils.equals(downloadModel.getExtra().optString("product_type"), "live_union")) {
            if (downloadModel.getCallScene() == 8 || downloadModel.getCallScene() == 9 || downloadModel.getCallScene() == 10) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static boolean isOrderDownload(DownloadModel downloadModel) {
        if (downloadModel != null && !TextUtils.isEmpty(downloadModel.getLogExtra())) {
            try {
                if (new JSONObject(downloadModel.getLogExtra()).optInt("external_action") != 173) {
                    return false;
                }
                return true;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.dow1.add1.DownloadInsideHelper", "isOrderDownload", "java/lang/Exception", ProfileManager.VERSION);
                GlobalInfo.getTTMonitor().monitorException(e, "external_action did not get");
            }
        }
        return false;
    }

    public static boolean checkPackageNameInAppLinkWhiteList(NativeDownloadModel nativeDownloadModel) {
        if (appLinkWhiteList.isEmpty()) {
            String strOptString = DownloadSettingUtils.getSetting(nativeDownloadModel).optString("app_link_white_list");
            if (!TextUtils.isEmpty(strOptString)) {
                for (String str : strOptString.split(Constants.ACCEPT_TIME_SEPARATOR_SP)) {
                    ArrayList<String> arrayList = appLinkWhiteList;
                    if (!arrayList.contains(str)) {
                        arrayList.add(str);
                    }
                }
            }
        }
        ArrayList<String> arrayList2 = appLinkWhiteList;
        if (arrayList2.isEmpty() || !arrayList2.contains(nativeDownloadModel.getPackageName())) {
            return false;
        }
        return true;
    }

    public static int getAntihijackErrorCode(NativeDownloadModel nativeDownloadModel) {
        JSONObject jSONObjectOptJSONObject = DownloadSettingUtils.getSetting(nativeDownloadModel).optJSONObject("download_dir");
        if (jSONObjectOptJSONObject != null && !TextUtils.isEmpty(jSONObjectOptJSONObject.optString("dir_name"))) {
            String mimeType = nativeDownloadModel.getModel().getMimeType();
            if (TextUtils.isEmpty(mimeType)) {
                mimeType = "application/vnd.android.package-archive";
            }
            String strCreateTTDownloaderFileName = createTTDownloaderFileName(nativeDownloadModel, mimeType, true);
            DownloadInfo appDownloadInfo = AppDownloader.getInstance().getAppDownloadInfo(GlobalInfo.getContext(), nativeDownloadModel.getDownloadUrl());
            if (appDownloadInfo != null) {
                if (appDownloadInfo.isSavePathRedirected()) {
                    return 0;
                }
                return 8;
            }
            if ("application/vnd.android.package-archive".equalsIgnoreCase(AppDownloader.getInstance().getMimeType(strCreateTTDownloaderFileName, mimeType))) {
                return AhUtils.getSavePathRedirectedCode(DownloadSettingUtils.getSetting(nativeDownloadModel));
            }
            return 9;
        }
        return -1;
    }

    public static Object getBpeaToken(NativeDownloadModel nativeDownloadModel) {
        if (GlobalInfo.getDownloadCertManager() != null && nativeDownloadModel != null) {
            if (isGameDownload(nativeDownloadModel.getModel())) {
                return GlobalInfo.getDownloadCertManager().getGameDownloadCert(nativeDownloadModel.getModel(), nativeDownloadModel.getController(), nativeDownloadModel.getEvent());
            }
            if (isAdDownload(nativeDownloadModel.getModel())) {
                return GlobalInfo.getDownloadCertManager().getAdDownloadCert(nativeDownloadModel.getModel(), nativeDownloadModel.getController(), nativeDownloadModel.getEvent());
            }
            return GlobalInfo.getDownloadCertManager().getCommonDownloadCert(nativeDownloadModel.getModel(), nativeDownloadModel.getController(), nativeDownloadModel.getEvent());
        }
        return null;
    }

    public static String getOffsetString(String str) {
        String strGroup = null;
        if (str != null) {
            try {
                Matcher matcher = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(".*_offset_(\\d+)\\.apk").matcher(str);
                if (matcher.find()) {
                    strGroup = matcher.group(1);
                    return strGroup;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.dow1.add1.DownloadInsideHelper", "goff1str", "java/lang/Exception", ProfileManager.VERSION);
                TTDownloaderLogger tTDownloaderLogger = TTDownloaderLogger.INSTANCE;
                String str2 = TAG;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("提取注入信息时抛出异常:");
                sb.append(e.getMessage());
                tTDownloaderLogger.innerLogE(str2, "getOffsetString", StringBuilderCache.release(sb));
            }
        }
        return strGroup;
    }

    public static String getPackageNameFromComplianceData(DownloadModel downloadModel) {
        JSONObject jSONObjectOptJSONObject;
        if (downloadModel != null) {
            try {
                if (downloadModel.getComplianceData() != null) {
                    JSONObject jSONObject = new JSONObject(downloadModel.getComplianceData());
                    if (TextUtils.equals(jSONObject.optString("biz_type"), "ad") && (jSONObjectOptJSONObject = jSONObject.optJSONObject("ad")) != null) {
                        return jSONObjectOptJSONObject.optString(Constants.PACKAGE_NAME);
                    }
                    return null;
                }
                return null;
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.dow1.add1.DownloadInsideHelper", "getPackageNameFromComplianceData", "org/json/JSONException", ProfileManager.VERSION);
                TTDownloaderMonitor.inst().monitorException(e, "从合规数据中获取兜底包名时异常");
                return null;
            }
        }
        return null;
    }

    public static boolean shouldResponseItemClick(boolean z, NativeDownloadModel nativeDownloadModel) {
        if (!z && nativeDownloadModel.getController().getDownloadMode() == 1) {
            return true;
        }
        return false;
    }

    public static boolean shouldOrderDownload(int i, DownloadModel downloadModel) {
        boolean zIsOrderAndShelved;
        if (i == 1) {
            return false;
        }
        if (downloadModel instanceof AdDownloadModel) {
            zIsOrderAndShelved = ((AdDownloadModel) downloadModel).isOrderAndShelved();
        } else {
            zIsOrderAndShelved = false;
        }
        if (!isOrderDownload(downloadModel) || zIsOrderAndShelved) {
            return false;
        }
        return true;
    }

    public static void addDownloadExtraInfo(NativeDownloadModel nativeDownloadModel, JSONObject jSONObject) {
        boolean z;
        boolean z2;
        if (jSONObject != null && nativeDownloadModel != null) {
            int iOptInt = jSONObject.optInt("quick_app_applink_failed_sign");
            int iOptInt2 = jSONObject.optInt("market_off_shelf_sign");
            boolean z3 = false;
            if (iOptInt <= 0 && iOptInt2 != 1) {
                z = false;
            } else {
                z = true;
            }
            nativeDownloadModel.setPackageDownloadFromRollback(z);
            nativeDownloadModel.setPackageDownloadRollbackScene(iOptInt);
            if (jSONObject.optInt("market_jump_rollback_rolling_page_result") == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            nativeDownloadModel.setJumpRollbackLandingPageResult(z2);
            if (iOptInt2 == 1) {
                z3 = true;
            }
            nativeDownloadModel.setMarketDownloadOffShelf(z3);
        }
    }

    public static boolean checkEnableRandomClickStartPercent(NativeDownloadModel nativeDownloadModel, long j) {
        if (DownloadSettingUtils.getSetting(nativeDownloadModel).optInt("enable_random_click_start_percent", 0) != 1 || j < DownloadSettingUtils.getSetting(nativeDownloadModel).optInt("enable_random_click_start_percent_package_size", 100) * 1024 * 1024) {
            return false;
        }
        return true;
    }

    public static void recordInstallFailedCodeInNativeModel(NativeDownloadModel nativeDownloadModel, int i) {
        StringBuilder sb = new StringBuilder();
        sb.append(nativeDownloadModel.getBeforeInstallFailedCodes());
        sb.append(i);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
        if (sb.length() > 0) {
            nativeDownloadModel.setBeforeInstallFailedCodes(sb.substring(0, sb.length() - 1));
        }
    }

    public static NativeDownloadModel createNativeDownloadModel(NativeDownloadModel nativeDownloadModel, int i) {
        NativeDownloadModel nativeDownloadModel2 = new NativeDownloadModel(nativeDownloadModel.getModel(), nativeDownloadModel.getEvent(), nativeDownloadModel.getController(), i);
        if (DownloadSetting.obtain(i).optInt("download_event_opt", 1) > 1) {
            try {
                String packageName = nativeDownloadModel.getModel().getPackageName();
                if (!TextUtils.isEmpty(packageName)) {
                    boolean z = false;
                    if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(GlobalInfo.getContext().getPackageManager(), packageName, 0) != null) {
                        z = true;
                    }
                    nativeDownloadModel2.setIsUpdateDownload(z);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.dow1.add1.DownloadInsideHelper", "createNativeDownloadModel", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        if (ToolUtils.isGameUnionLive(nativeDownloadModel2.getExtra(), nativeDownloadModel.getModel().getId())) {
            nativeDownloadModel2.setIsFromGameUnionLive(true);
        }
        TTDownloaderLogger tTDownloaderLogger = TTDownloaderLogger.INSTANCE;
        String str = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("当前的下载任务是否来自游戏联运?");
        sb.append(nativeDownloadModel2.isFromGameUnionLive());
        tTDownloaderLogger.innerLogD(str, "createNativeDownloadModel", StringBuilderCache.release(sb));
        return nativeDownloadModel2;
    }

    public static int redirectSavePathIfPossible(AppTaskBuilder appTaskBuilder, String str) {
        int savePathRedirectedCode;
        DownloadSetting downloadSettingObtain = DownloadSetting.obtain(appTaskBuilder.getDownloadSetting());
        JSONObject jSONObjectOptJSONObject = downloadSettingObtain.optJSONObject("download_dir");
        if (jSONObjectOptJSONObject != null && !TextUtils.isEmpty(jSONObjectOptJSONObject.optString("dir_name"))) {
            String strCreateFileName = AppDownloadUtils.createFileName(appTaskBuilder, true);
            String name = appTaskBuilder.getName();
            if (TextUtils.isEmpty(name)) {
                name = strCreateFileName;
            }
            String savePath = appTaskBuilder.getSavePath();
            DownloadInfo appDownloadInfo = AppDownloader.getInstance().getAppDownloadInfo(appTaskBuilder.getContext(), str);
            if (appDownloadInfo != null) {
                if (appDownloadInfo.isSavePathRedirected()) {
                    if (DownloadFileUtils.isScopedStorage() && DownloadFileUtils.isMediaUri(appDownloadInfo.getSavePath()) && DownloadFileUtils.checkUriInsert(appDownloadInfo.getSavePath())) {
                        appTaskBuilder.savePath(appDownloadInfo.getSavePath());
                    } else {
                        appTaskBuilder.savePath(getRedirectSavePath(appTaskBuilder.getSavePath(), name, strCreateFileName, downloadSettingObtain));
                    }
                    try {
                        appTaskBuilder.downloadSetting(new JSONObject(appDownloadInfo.getDownloadSettingString()));
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.dow1.add1.DownloadInsideHelper", "redirectSavePathIfPossible", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                    savePathRedirectedCode = 0;
                } else {
                    return 8;
                }
            } else if ("application/vnd.android.package-archive".equalsIgnoreCase(AppDownloader.getInstance().getMimeType(strCreateFileName, appTaskBuilder.getMimeType()))) {
                savePathRedirectedCode = AhUtils.getSavePathRedirectedCode(downloadSettingObtain);
                if (savePathRedirectedCode == 0) {
                    appTaskBuilder.savePath(getRedirectSavePath(appTaskBuilder.getSavePath(), name, strCreateFileName, downloadSettingObtain));
                } else {
                    return savePathRedirectedCode;
                }
            } else {
                return 9;
            }
            if (DownloadFileUtils.isMediaUri(savePath)) {
                try {
                    if (!savePath.equals(appTaskBuilder.getSavePath())) {
                        DownloadFileUtils.deleteUri(Uri.parse(savePath));
                        return savePathRedirectedCode;
                    }
                    return savePathRedirectedCode;
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.s.a.dow1.add1.DownloadInsideHelper", "redirectSavePathIfPossible", "java/lang/Throwable", ProfileManager.VERSION);
                    return savePathRedirectedCode;
                }
            }
            return savePathRedirectedCode;
        }
        return -1;
    }

    /* JADX WARN: Code restructure failed: missing block: B:67:0x002f, code lost:
    
        continue;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:45:0x008c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean showUnknownSource(com.ss.android.socialbase.downloader.setting.DownloadSetting r11, int r12) {
        /*
            java.lang.String r0 = "ah_plans"
            org.json.JSONArray r6 = r11.optJSONArray(r0)
            r10 = 0
            if (r6 == 0) goto Lb6
            int r0 = r6.length()
            if (r0 == 0) goto Lb6
            int r5 = r6.length()
            r3 = 0
            r4 = 0
            r2 = r3
        L16:
            r1 = 1
            if (r4 >= r5) goto L94
            org.json.JSONObject r7 = r6.optJSONObject(r4)
            if (r7 == 0) goto L2f
            java.lang.String r0 = "type"
            java.lang.String r8 = r7.optString(r0)
            java.lang.String r9 = "plan_c"
            if (r8 == r9) goto L32
            boolean r0 = com.ss.android.socialbase.appdownloader.util.AnUtils.checkAnConfig(r7)
            if (r0 != 0) goto L32
        L2f:
            int r4 = r4 + 1
            goto L16
        L32:
            r8.getClass()
            int r0 = r8.hashCode()
            switch(r0) {
                case -985763637: goto L83;
                case -985763636: goto L7a;
                case -985763635: goto L72;
                case -985763634: goto L69;
                case -985763633: goto L60;
                case -985763632: goto L57;
                case -985763631: goto L3d;
                case -985763630: goto L4e;
                default: goto L3c;
            }
        L3c:
            goto L2f
        L3d:
            java.lang.String r0 = "plan_g"
            boolean r0 = r8.equals(r0)
            if (r0 == 0) goto L2f
            com.ss.android.socialbase.appdownloader.AhAttempt r0 = com.ss.android.socialbase.appdownloader.AhUtils.checkBrowserInstallConfig(r7, r11)
            int r0 = r0.error_code
            if (r0 != 0) goto L2f
            goto L94
        L4e:
            java.lang.String r0 = "plan_h"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L94
            goto L2f
        L57:
            java.lang.String r0 = "plan_f"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L8c
            goto L2f
        L60:
            java.lang.String r0 = "plan_e"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L8c
            goto L2f
        L69:
            java.lang.String r0 = "plan_d"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L94
            goto L2f
        L72:
            boolean r0 = r8.equals(r9)
            if (r0 == 0) goto L2f
            r2 = r7
            goto L2f
        L7a:
            java.lang.String r0 = "plan_b"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L8c
            goto L2f
        L83:
            java.lang.String r0 = "plan_a"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto L8c
            goto L2f
        L8c:
            com.ss.android.socialbase.appdownloader.AhAttempt r0 = com.ss.android.socialbase.appdownloader.AhUtils.checkJumpFileManagerConfig(r7, r11)
            int r0 = r0.error_code
            if (r0 != 0) goto L2f
        L94:
            if (r2 == 0) goto Lb6
            java.lang.String r0 = "show_unknown_source_on_startup"
            int r0 = r2.optInt(r0)
            if (r0 != r1) goto Lb6
            android.content.Context r0 = com.ss.android.socialbase.downloader.downloader.DownloadComponentManager.getAppContext()
            boolean r0 = com.ss.android.socialbase.appdownloader.AhUtils.enableJumpUnKnownSource(r0, r2)
            if (r0 == 0) goto Lb6
            android.content.Context r1 = com.ss.android.socialbase.downloader.downloader.DownloadComponentManager.getAppContext()
            com.ss.android.socialbase.appdownloader.AhAttempt r0 = new com.ss.android.socialbase.appdownloader.AhAttempt
            r0.<init>()
            boolean r0 = com.ss.android.socialbase.appdownloader.AhUtils.tryShowUnknownSource(r1, r3, r2, r12, r0)
            return r0
        Lb6:
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.downloadlib.addownload.DownloadInsideHelper.showUnknownSource(com.ss.android.socialbase.downloader.setting.DownloadSetting, int):boolean");
    }

    public static void upgradeSpecialApplinkIntent(Intent intent, NativeDownloadModel nativeDownloadModel, JSONObject jSONObject) {
        TTDownloaderLogger.INSTANCE.innerLogD(TAG, "upgradeIntentForTaoBao", "进入淘宝调起特殊能力适配逻辑");
        intent.setFlags(805339136);
        AdEventHandler.getInstance().sendUserEvent("bdal_taobao_applink_opt_sign", jSONObject, nativeDownloadModel);
    }

    public static String createTTDownloaderFileName(NativeDownloadModel nativeDownloadModel, String str, boolean z) {
        String downloadUrl = nativeDownloadModel.getDownloadUrl();
        String fileName = nativeDownloadModel.getModel().getFileName();
        String name = nativeDownloadModel.getModel().getName();
        if (TextUtils.isEmpty(fileName)) {
            fileName = AppDownloadUtils.getValidName(downloadUrl, name, str, z);
        }
        if (fileName.length() > 255) {
            return fileName.substring(fileName.length() - 255);
        }
        return fileName;
    }

    public static void upgradeSpecialApplinkIntent(NativeDownloadModel nativeDownloadModel, C12VK c12vk, JSONObject jSONObject) {
        TTDownloaderLogger.INSTANCE.innerLogD(TAG, "upgradeIntentForTaoBao", "进入淘宝调起特殊能力适配逻辑, 针对融合后的包名与url调起场景");
        c12vk.LJIILJJIL = 805339136;
        AdEventHandler.getInstance().sendUserEvent("bdal_taobao_applink_opt_sign", jSONObject, nativeDownloadModel);
    }

    public static void sendDownloadCancelEvent(NativeDownloadModel nativeDownloadModel, JSONObject jSONObject, DownloadInfo downloadInfo) {
        JSONObject jSONObject2;
        if (DownloadSetting.obtain(downloadInfo.getId()).optInt("report_download_cancel", 1) == 1) {
            if (jSONObject != null) {
                AdEventHandler.getInstance().sendDownloadCancelEvent(downloadInfo, jSONObject, false);
                return;
            }
            AdEventHandler adEventHandler = AdEventHandler.getInstance();
            if (nativeDownloadModel != null) {
                jSONObject2 = nativeDownloadModel.getCancelDownloadExtraJson();
            } else {
                jSONObject2 = new JSONObject();
            }
            adEventHandler.sendDownloadCancelEvent(downloadInfo, jSONObject2, true);
            return;
        }
        AdEventHandler.getInstance().sendDownloadFailedEvent(downloadInfo, new BaseException(1012, ""));
    }

    public static boolean insertInfoInApk(long j, String str, DownloadInfo downloadInfo, JSONObject jSONObject) throws JSONException, IOException {
        try {
            RandomAccessFile randomAccessFile = new RandomAccessFile(downloadInfo.getTargetFilePath(), "rw");
            randomAccessFile.seek(j);
            randomAccessFile.write(str.getBytes(StandardCharsets.UTF_8));
            return true;
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dow1.add1.DownloadInsideHelper", "insertInfoInApk", "java/io/IOException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            ToolUtils.safePut(jSONObject, "append_insert_exception_message", e.getMessage());
            return false;
        }
    }

    public static void handleNoWifiErrorForGameUnion(DownloadInfo downloadInfo, NativeDownloadModel nativeDownloadModel, DownloadHelper downloadHelper, int i) {
        boolean z;
        if (downloadInfo.isOnlyWifi() && !ToolUtils.checkWhetherWifi()) {
            z = true;
        } else {
            z = false;
        }
        if (nativeDownloadModel != null && i == -1 && z && nativeDownloadModel.isFromGameUnionLive() && nativeDownloadModel.isEnableClickStartOptForGameUnion() && GlobalInfo.getDownloadSettings().optInt("enable_not_recreate_native_data_for_no_wifi_failed", 1) == 1) {
            TTDownloaderLogger.INSTANCE.innerLogD(TAG, "sendEventWithNewDownloader", "游戏联运埋点优化需求,针对无wifi的错误码不重新创建NativeDownloadModel");
        } else {
            ModelManager.getInstance().putNativeModel(new NativeDownloadModel(downloadHelper.nativeDownloadModel.getModel(), downloadHelper.nativeDownloadModel.getEvent(), downloadHelper.nativeDownloadModel.getController(), downloadInfo.getId()));
        }
    }

    public static int addDownloadTaskWithNewDownloader(NativeDownloadModel nativeDownloadModel, boolean z, final AppTaskBuilder appTaskBuilder, JSONObject jSONObject) {
        int iRedirectSavePathIfPossible;
        String str;
        if (appTaskBuilder != null && !TextUtils.isEmpty(appTaskBuilder.getUrl()) && appTaskBuilder.getContext() != null) {
            try {
                iRedirectSavePathIfPossible = redirectSavePathIfPossible(appTaskBuilder, appTaskBuilder.getUrl());
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.dow1.add1.DownloadInsideHelper", "addDownloadTaskWithNewDownloader", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalInfo.getTTMonitor().monitorException(th, "redirectSavePathIfPossible");
                iRedirectSavePathIfPossible = 4;
            }
            appTaskBuilder.setAntiHijackErrorCode(iRedirectSavePathIfPossible);
            if (iRedirectSavePathIfPossible == 0) {
                appTaskBuilder.addDownloadCompleteHandler(new ApkModifyNameManager());
            }
            if (!appTaskBuilder.isAutoInstall()) {
                appTaskBuilder.addDownloadCompleteHandler(new ApkParseManager());
            }
            int iAddDownloadTask = AppDownloader.getInstance().addDownloadTask(appTaskBuilder);
            NativeDownloadModel nativeDownloadModelCreateNativeDownloadModel = createNativeDownloadModel(nativeDownloadModel, iAddDownloadTask);
            addDownloadExtraInfo(nativeDownloadModelCreateNativeDownloadModel, jSONObject);
            ModelManager.getInstance().putNativeModel(nativeDownloadModelCreateNativeDownloadModel);
            nativeDownloadModelCreateNativeDownloadModel.setDownloadId(iAddDownloadTask);
            nativeDownloadModelCreateNativeDownloadModel.setClickDownloadTime(System.currentTimeMillis());
            nativeDownloadModelCreateNativeDownloadModel.setClickDownloadSize(0L);
            nativeDownloadModelCreateNativeDownloadModel.setFunnelType(1);
            DownloadSetting downloadSettingObtain = DownloadSetting.obtain(appTaskBuilder.getDownloadSetting());
            final IAdHostUIProvider iAdHostUIProvider = (IAdHostUIProvider) DownloadAdRuntimeProvider.getInnerService(IAdHostUIProvider.class);
            if (!showUnknownSource(downloadSettingObtain, iAddDownloadTask) && nativeDownloadModel.getModel().isShowToast()) {
                final String startToast = nativeDownloadModel.getModel().getStartToast();
                if (z) {
                    str = "已开始下载，可在\"我的\"里查看管理";
                } else {
                    str = "已开始下载";
                }
                TTDownloaderLogger.INSTANCE.innerLogD(TAG, "addDownloadTaskWithNewDownloader", "展示开始下载的toast信息");
                if (TextUtils.isEmpty(startToast)) {
                    startToast = downloadSettingObtain.optString("download_start_toast_text", str);
                }
                if (nativeDownloadModel.getModel() != null && !nativeDownloadModel.getModel().isFromDownloadManagement() && (callSceneIsAdComplianceData(nativeDownloadModel.getModel()) || downloadSettingObtain.optInt("delay_start_download_toast", 1) == 0)) {
                    final AdDownloadModel model = nativeDownloadModel.getModel();
                    DownloadDispatcher.getInstance().getMainHandler().post(new Runnable() { // from class: com.ss.android.downloadlib.addownload.DownloadInsideHelper.1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public void run() {
                            IAdHostUIProvider iAdHostUIProvider2 = iAdHostUIProvider;
                            if (iAdHostUIProvider2 != null) {
                                iAdHostUIProvider2.showToast(2, appTaskBuilder.getContext(), model, startToast, null, 0);
                            }
                        }
                    });
                }
                if (nativeDownloadModel.getModel() != null) {
                    nativeDownloadModel.getModel().setStartToast(startToast);
                }
            }
            return iAddDownloadTask;
        }
        return 0;
    }

    public static String getRedirectSavePath(String str, String str2, String str3, DownloadSetting downloadSetting) throws Throwable {
        if (TextUtils.isEmpty(str) || DownloadFileUtils.isMediaUri(str)) {
            str = AppDownloadUtils.getAppDownloadPath();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        String str4 = File.separator;
        sb.append(str4);
        sb.append(AppDownloadUtils.getRedirectDir(str2, downloadSetting));
        String strRelease = StringBuilderCache.release(sb);
        JSONObject jSONObjectOptJSONObject = downloadSetting.optJSONObject("download_dir");
        if (Build.VERSION.SDK_INT >= 29) {
            if (jSONObjectOptJSONObject.optInt("save_location", 1) == 0) {
                boolean zCheckWritePermission = ToolUtils.checkWritePermission();
                if (DownloadFileUtils.isScopedStorage() || zCheckWritePermission) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(Environment.DIRECTORY_DOWNLOADS);
                    sb2.append(str4);
                    sb2.append(AppDownloadUtils.getRedirectDir(str2, downloadSetting));
                    Uri uriAtLeastQ = DownloadFileUtils.getUriAtLeastQ(MediaStore.Downloads.EXTERNAL_CONTENT_URI, StringBuilderCache.release(sb2), str3, "application/vnd.android.package-archive");
                    if (uriAtLeastQ != null) {
                        return uriAtLeastQ.toString();
                    }
                    return strRelease;
                }
                return strRelease;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(GlobalInfo.getContext(), Environment.DIRECTORY_DOWNLOADS).getAbsolutePath());
            sb3.append(str4);
            sb3.append(AppDownloadUtils.getRedirectDir(str2, downloadSetting));
            return StringBuilderCache.release(sb3);
        }
        return strRelease;
    }

    public static void handleCancelDownload(NativeDownloadModel nativeDownloadModel, DownloadInfo downloadInfo, boolean z, JSONObject jSONObject, DownloadModel downloadModel) {
        if (downloadInfo != null) {
            if (nativeDownloadModel != null) {
                nativeDownloadModel.setIsForceCancelDownload(z);
            }
            if (z) {
                IAppDownloadEventHandler appDownloadEventHandler = AppDownloader.getInstance().getAppDownloadEventHandler();
                if (appDownloadEventHandler != null) {
                    appDownloadEventHandler.handleDownloadCancel(downloadInfo);
                }
                sendDownloadCancelEvent(nativeDownloadModel, jSONObject, downloadInfo);
                if ((nativeDownloadModel != null && (nativeDownloadModel.getCallScene() == 10 || nativeDownloadModel.getCallScene() == 9)) || (downloadModel.getCallScene() == 10 || downloadModel.getCallScene() == 9 ? nativeDownloadModel != null : !(nativeDownloadModel == null || !isGameUnionLive(nativeDownloadModel.getModel())))) {
                    if (checkTaskQueueOptOpen(nativeDownloadModel)) {
                        nativeDownloadModel.setIsActionManually(1);
                        DownloadTaskQueueManagementManager.getInstance().handleDownloadCancel(nativeDownloadModel);
                    }
                    ModelManager.getInstance().removeNativeModel(nativeDownloadModel);
                    if (GlobalInfo.getDownloadSettings().optInt("enable_deep_clean_for_download_management", 0) == 1) {
                        ModelManager.getInstance().removeMemoryCaches(nativeDownloadModel.getId());
                    }
                }
                Downloader.getInstance(DownloadComponentManager.getAppContext()).cancel(downloadInfo.getId(), true);
                return;
            }
            Intent intent = new Intent(GlobalInfo.getContext(), (Class<?>) DownloadHandlerService.class);
            intent.setAction("android.ss.intent.action.DOWNLOAD_DELETE");
            intent.putExtra("extra_click_download_ids", downloadInfo.getId());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_startService(GlobalInfo.getContext(), intent);
        }
    }
}
