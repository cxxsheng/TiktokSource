package com.ss.android.downloadlib.applink;

import X.C11ZY;
import X.C12VK;
import X.C19808412Vj;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ad.applinksdk.model.AppLinkEventConfig;
import com.ss.android.ad.applinksdk.model.AppLinkResult;
import com.ss.android.download.api.config.DownloadBusinessInterceptor;
import com.ss.android.download.api.model.AppLinkCallbackModel;
import com.ss.android.download.api.runtime.IAdDownloadCheckerProvider;
import com.ss.android.download.api.runtime.IAdSDKSettingsProvider;
import com.ss.android.downloadad.api.download.AdDownloadEventConfig;
import com.ss.android.downloadad.api.model.NativeDownloadModel;
import com.ss.android.downloadlib.addownload.DownloadAdRuntimeProvider;
import com.ss.android.downloadlib.addownload.DownloadInsideHelper;
import com.ss.android.downloadlib.addownload.GlobalInfo;
import com.ss.android.downloadlib.addownload.model.OpenAppResult;
import com.ss.android.downloadlib.event.AdEventHandler;
import com.ss.android.downloadlib.event.ClickEventHelper;
import com.ss.android.downloadlib.exception.TTDownloaderMonitor;
import com.ss.android.downloadlib.utils.DownloadSettingUtils;
import com.ss.android.downloadlib.utils.EventAppendUtils;
import com.ss.android.downloadlib.utils.TTDownloaderLogger;
import com.ss.android.downloadlib.utils.ToolUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class AdInstalledAppOpenProcessor {
    public static final String TAG = "AdInstalledAppOpenProcessor";

    public void backUpSendClickEvent(NativeDownloadModel nativeDownloadModel) {
        if ((ClickEventHelper.getInstance().sendClicEventkWithIdAndReqId() && !ClickEventHelper.getInstance().hasClickRecord(nativeDownloadModel.getId(), nativeDownloadModel.getLogExtra())) || ClickEventHelper.getInstance().sendClickEventWithClickButton()) {
            AdEventHandler.getInstance().sendClickEvent(nativeDownloadModel.getId(), 2);
        }
    }

    private void generatePackageNameAppLinkSource(JSONObject jSONObject, int i) throws JSONException {
        String str;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        TTDownloaderMonitor.inst().monitorDataError(false, "generatePackageNameAppLinkSource: 传递了无效的appLinkScene");
                        str = "";
                    } else {
                        str = "auto_by_package";
                    }
                } else {
                    str = "dialog_by_package";
                }
            } else {
                str = "notify_by_package";
            }
        } else {
            str = "by_package";
        }
        ToolUtils.safePut(jSONObject, "applink_source", str);
    }

    private void generateUrlAppLinkSource(JSONObject jSONObject, int i) throws JSONException {
        String str;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        TTDownloaderMonitor.inst().monitorDataError(false, "generateUrlAppLinkSource: 传递了无效的appLinkScene");
                        str = "";
                    } else {
                        str = "auto_by_url";
                    }
                } else {
                    str = "dialog_by_url";
                }
            } else {
                str = "notify_by_url";
            }
        } else {
            str = "by_url";
        }
        ToolUtils.safePut(jSONObject, "applink_source", str);
    }

    private boolean realDoOpenByPackage(JSONObject jSONObject, String str) throws JSONException {
        C12VK c12vkGeneratePackageNameAppLinkModel = AdAppLinkDataHelper.generatePackageNameAppLinkModel(null, str);
        if (DownloadSettingUtils.checkSpecialAppLinkPackageName(str) && DownloadSettingUtils.checkSpecialAppLinkOptOpen(null)) {
            JSONObject jSONObject2 = new JSONObject();
            ToolUtils.safePut(jSONObject2, "taobao_applink_opt_scene", 9);
            DownloadInsideHelper.upgradeSpecialApplinkIntent((NativeDownloadModel) null, c12vkGeneratePackageNameAppLinkModel, jSONObject2);
        }
        AppLinkEventConfig appLinkEventConfigGenerateCommonAppLinkEventConfig = AdAppLinkDataHelper.generateCommonAppLinkEventConfig(null, jSONObject);
        try {
            C19808412Vj.LIZ.getClass();
            int i = C19808412Vj.LIZJ(c12vkGeneratePackageNameAppLinkModel, appLinkEventConfigGenerateCommonAppLinkEventConfig, null, null).LIZ;
            AppLinkResult.Type.Companion.getClass();
            if (i == 1) {
                return true;
            }
            return false;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dow1.applink.AdInstalledAppOpenProcessor", "realDoOpenByPackage", "java/lang/Exception", ProfileManager.VERSION);
            TTDownloaderMonitor.inst().monitorException(false, e, "包名调起过程中抛出异常");
            ToolUtils.safePut(jSONObject, "open_package_name_applink_exception", 1);
            ToolUtils.safePut(jSONObject, "open_package_name_applink_exception_msg", e.getMessage());
            return false;
        }
    }

    public boolean checkSendClickEvent(NativeDownloadModel nativeDownloadModel, int i) {
        if (i == 4) {
            return false;
        }
        IAdSDKSettingsProvider iAdSDKSettingsProvider = (IAdSDKSettingsProvider) DownloadAdRuntimeProvider.getInnerService(IAdSDKSettingsProvider.class);
        AdDownloadEventConfig event = nativeDownloadModel.getEvent();
        if (event == null || event.getDownloadScene() != 0 || iAdSDKSettingsProvider == null || iAdSDKSettingsProvider.getTTDownloaderAdSettings().optInt("link_ad_click_event") != 1) {
            return false;
        }
        if (nativeDownloadModel.getModel() != null) {
            nativeDownloadModel.getModel().setFunnelType(4);
        }
        AdEventHandler.getInstance().sendClickEvent(nativeDownloadModel.getId(), 0);
        return true;
    }

    public static AppLinkCallbackModel generateAppLinkCallbackInfo(String str, String str2, int i) {
        return new AppLinkCallbackModel(i, str2, str);
    }

    private OpenAppResult generateOpenAppBeforeResult(int i, int i2, JSONObject jSONObject) {
        OpenAppResult openAppResult = new OpenAppResult(i);
        if (i2 > 0) {
            openAppResult.setMessage(i2);
        }
        if (jSONObject != null) {
            openAppResult.setExtJson(jSONObject);
        }
        return openAppResult;
    }

    public void beforeHandleAppLink(JSONObject jSONObject, NativeDownloadModel nativeDownloadModel, String str) throws JSONException {
        EventAppendUtils.appendAppLinkParams(jSONObject, nativeDownloadModel);
        ToolUtils.safePut(jSONObject, "applink_source", str);
        AdEventHandler.getInstance().sendUserEvent("bdal_download_applink_before_handle_click", jSONObject, nativeDownloadModel);
    }

    public OpenAppResult tryOpenByUrl(String str, Context context, JSONObject jSONObject) {
        if (realDoOpenByUrl(context, jSONObject, str)) {
            return new OpenAppResult(1);
        }
        return new OpenAppResult(2, 23);
    }

    private void sendRealOpenFailedUserEvent(JSONObject jSONObject, NativeDownloadModel nativeDownloadModel, AppLinkResult appLinkResult) throws JSONException {
        if (appLinkResult != null) {
            ToolUtils.safePut(jSONObject, "real_applink_result_message", Integer.valueOf(appLinkResult.LIZIZ));
        }
        ToolUtils.safePut(jSONObject, "open_installed_app_sign", 1);
        AdEventHandler.getInstance().sendUserEvent("bdal_download_app_link_result_failed", jSONObject, nativeDownloadModel);
    }

    public boolean checkOpenUrlValid(Uri uri, String str, Context context) {
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(uri);
        intent.addFlags(268435456);
        intent.putExtra("open_url", str);
        intent.putExtra("start_only_for_android", true);
        intent.addFlags(67108864);
        return ToolUtils.isInstalledApp(context, intent);
    }

    public OpenAppResult tryOpenByPackage(String str, Context context, JSONObject jSONObject) {
        if (ToolUtils.isInstalledApp(context, str)) {
            if (realDoOpenByPackage(jSONObject, str)) {
                return new OpenAppResult(3);
            }
            return new OpenAppResult(4, 23);
        }
        return new OpenAppResult(4, 20);
    }

    private boolean realDoOpenByUrl(Context context, JSONObject jSONObject, String str) throws JSONException {
        Uri uri = Uri.parse(str);
        C12VK c12vkGenerateOpenUrlAppLinkModel = AdAppLinkDataHelper.generateOpenUrlAppLinkModel(null, uri.toString());
        if (DownloadSettingUtils.checkSpecialAppLinkOpenUrlScheme(uri.getScheme()) && DownloadSettingUtils.checkSpecialAppLinkOptOpen(null)) {
            JSONObject jSONObject2 = new JSONObject();
            ToolUtils.safePut(jSONObject2, "taobao_applink_opt_scene", 10);
            DownloadInsideHelper.upgradeSpecialApplinkIntent((NativeDownloadModel) null, c12vkGenerateOpenUrlAppLinkModel, jSONObject2);
        }
        AppLinkEventConfig appLinkEventConfigGenerateCommonAppLinkEventConfig = AdAppLinkDataHelper.generateCommonAppLinkEventConfig(null, jSONObject);
        try {
            C19808412Vj.LIZ.getClass();
            int i = C19808412Vj.LJ(context, c12vkGenerateOpenUrlAppLinkModel, appLinkEventConfigGenerateCommonAppLinkEventConfig, null, null).LIZ;
            AppLinkResult.Type.Companion.getClass();
            if (i == 1) {
                return true;
            }
            return false;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dow1.applink.AdInstalledAppOpenProcessor", "realDoOpenByUrl", "java/lang/Exception", ProfileManager.VERSION);
            TTDownloaderMonitor.inst().monitorException(false, e, "url调起过程中抛出异常");
            ToolUtils.safePut(jSONObject, "open_url_applink_exception", 1);
            ToolUtils.safePut(jSONObject, "open_url_applink_exception_msg", e.getMessage());
            return false;
        }
    }

    private boolean realDoOpenByPackage(JSONObject jSONObject, NativeDownloadModel nativeDownloadModel, String str) throws JSONException {
        C11ZY c11zyGenerateCommonAppLinkActionConfig;
        C12VK c12vkGeneratePackageNameAppLinkModel = AdAppLinkDataHelper.generatePackageNameAppLinkModel(nativeDownloadModel, str);
        if (DownloadSettingUtils.checkSpecialAppLinkPackageName(nativeDownloadModel, str) && DownloadSettingUtils.checkSpecialAppLinkOptOpen(nativeDownloadModel)) {
            JSONObject jSONObject2 = new JSONObject();
            ToolUtils.safePut(jSONObject2, "taobao_applink_opt_scene", 5);
            DownloadInsideHelper.upgradeSpecialApplinkIntent(nativeDownloadModel, c12vkGeneratePackageNameAppLinkModel, jSONObject2);
        }
        AppLinkEventConfig appLinkEventConfigGenerateCommonAppLinkEventConfig = AdAppLinkDataHelper.generateCommonAppLinkEventConfig(nativeDownloadModel, jSONObject);
        if (DownloadSettingUtils.getSetting(nativeDownloadModel).optInt("open_package_mode") == 1 && nativeDownloadModel.enableNewActivity()) {
            c11zyGenerateCommonAppLinkActionConfig = AdAppLinkDataHelper.generateCommonAppLinkActionConfig(2, false, 0L);
        } else {
            c11zyGenerateCommonAppLinkActionConfig = null;
        }
        try {
            C19808412Vj.LIZ.getClass();
            AppLinkResult appLinkResultLIZJ = C19808412Vj.LIZJ(c12vkGeneratePackageNameAppLinkModel, appLinkEventConfigGenerateCommonAppLinkEventConfig, c11zyGenerateCommonAppLinkActionConfig, null);
            int i = appLinkResultLIZJ.LIZ;
            AppLinkResult.Type.Companion.getClass();
            if (i == 1) {
                return true;
            }
            TTDownloaderLogger.INSTANCE.innerLogD(TAG, "realDoOpenByPackage", "调起SDK接口返回了失败的结果");
            sendRealOpenFailedUserEvent(jSONObject, nativeDownloadModel, appLinkResultLIZJ);
            return false;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dow1.applink.AdInstalledAppOpenProcessor", "realDoOpenByPackage", "java/lang/Exception", ProfileManager.VERSION);
            TTDownloaderMonitor.inst().monitorException(false, e, "包名调起过程中抛出异常");
            ToolUtils.safePut(jSONObject, "open_package_name_applink_exception", 1);
            ToolUtils.safePut(jSONObject, "open_package_name_applink_exception_msg", e.getMessage());
            sendRealOpenFailedUserEvent(jSONObject, nativeDownloadModel, null);
            return false;
        }
    }

    public static void sendMarketOptResultEvent(boolean z, NativeDownloadModel nativeDownloadModel, int i, String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        ToolUtils.safePut(jSONObject, "bridge_activity_applink_opt_result", Integer.valueOf(z ? 1 : 0));
        ToolUtils.safePut(jSONObject, "bridge_activity_applink_opt_scene", Integer.valueOf(i));
        if (i == 2 && !TextUtils.isEmpty(str)) {
            ToolUtils.safePut(jSONObject, "open_url", str);
        }
        AdEventHandler.getInstance().sendUserEvent("bdal_market_click_id_applink_opt_success", jSONObject, nativeDownloadModel);
    }

    public void handleUrlAppLinkFailed(int i, OpenAppResult openAppResult, JSONObject jSONObject, NativeDownloadModel nativeDownloadModel) throws JSONException {
        String str;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        TTDownloaderMonitor.inst().monitorDataError(false, "handleUrlAppLinkFailed.appLinkScene的值有误");
                        str = "";
                    } else {
                        str = "auto_by_url";
                    }
                } else {
                    str = "dialog_by_url";
                }
            } else {
                str = "notify_by_url";
            }
        } else {
            str = "by_url";
        }
        ToolUtils.safePut(jSONObject, "applink_source", str);
        ToolUtils.safePut(jSONObject, "error_code", Integer.valueOf(openAppResult.getMessage()));
        AdEventHandler.getInstance().sendEvent("deeplink_url_open_fail", jSONObject, nativeDownloadModel);
    }

    private OpenAppResult realTryOpenByUrl(String str, NativeDownloadModel nativeDownloadModel, JSONObject jSONObject, Context context) {
        if (ToolUtils.isInstalledApp(context, nativeDownloadModel.getPackageName())) {
            if (realDoOpenByUrl(context, ToolUtils.mergeJson(ToolUtils.getBaseJson(nativeDownloadModel), jSONObject), nativeDownloadModel, str)) {
                TTDownloaderLogger.INSTANCE.innerLogD(TAG, "realTryOpenByUrl", "尝试用url调起成功");
                return generateOpenAppBeforeResult(1, 0, jSONObject);
            }
            TTDownloaderLogger.INSTANCE.innerLogD(TAG, "realTryOpenByUrl", "调起SDK闭环实现了包名调起兜底url调起的能力，在这里依然返回失败代表包名调起也已经失败了");
            return generateOpenAppBeforeResult(4, 23, jSONObject);
        }
        TTDownloaderLogger.INSTANCE.innerLogD(TAG, "realTryOpenByUrl", "目标app未安装,调起失败");
        return generateOpenAppBeforeResult(2, 20, jSONObject);
    }

    private boolean realDoOpenByUrl(Context context, JSONObject jSONObject, NativeDownloadModel nativeDownloadModel, String str) throws JSONException {
        C11ZY c11zyGenerateCommonAppLinkActionConfig;
        IAdSDKSettingsProvider iAdSDKSettingsProvider = (IAdSDKSettingsProvider) DownloadAdRuntimeProvider.getInnerService(IAdSDKSettingsProvider.class);
        Uri uriJointIgnoreInterceptInMarketScheme = Uri.parse(str);
        if (MarketUriUtils.isMarketUri(uriJointIgnoreInterceptInMarketScheme)) {
            TTDownloaderLogger.INSTANCE.innerLogD(TAG, "realDoOpenByUrl", "在调起场景传递了商店链接,不符合预期,但不阻塞");
            ToolUtils.safePut(jSONObject, "open_url_is_market_url", 1);
            uriJointIgnoreInterceptInMarketScheme = ToolUtils.jointIgnoreInterceptInMarketScheme(Uri.parse(str));
        }
        C12VK c12vkGenerateOpenUrlAppLinkModel = AdAppLinkDataHelper.generateOpenUrlAppLinkModel(nativeDownloadModel, uriJointIgnoreInterceptInMarketScheme.toString());
        if (DownloadSettingUtils.checkSpecialAppLinkOpenUrlScheme(nativeDownloadModel, uriJointIgnoreInterceptInMarketScheme.getScheme()) && DownloadSettingUtils.checkSpecialAppLinkOptOpen(nativeDownloadModel)) {
            JSONObject jSONObject2 = new JSONObject();
            ToolUtils.safePut(jSONObject2, "taobao_applink_opt_scene", 6);
            DownloadInsideHelper.upgradeSpecialApplinkIntent(nativeDownloadModel, c12vkGenerateOpenUrlAppLinkModel, jSONObject2);
        }
        TTDownloaderLogger tTDownloaderLogger = TTDownloaderLogger.INSTANCE;
        String str2 = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("触发调起接口时传入的extJson为:");
        sb.append(jSONObject);
        tTDownloaderLogger.innerLogD(str2, "realDoOpenByUrl", StringBuilderCache.release(sb));
        AppLinkEventConfig appLinkEventConfigGenerateCommonAppLinkEventConfig = AdAppLinkDataHelper.generateCommonAppLinkEventConfig(nativeDownloadModel, jSONObject);
        IAdDownloadCheckerProvider iAdDownloadCheckerProvider = (IAdDownloadCheckerProvider) DownloadAdRuntimeProvider.getInnerService(IAdDownloadCheckerProvider.class);
        if (iAdSDKSettingsProvider != null && iAdSDKSettingsProvider.getTTDownloaderAdSettings().optInt("open_url_mode") == 0 && iAdDownloadCheckerProvider != null && iAdDownloadCheckerProvider.isAppBackground() && Build.VERSION.SDK_INT >= 26 && nativeDownloadModel.enableNewActivity()) {
            c11zyGenerateCommonAppLinkActionConfig = AdAppLinkDataHelper.generateCommonAppLinkActionConfig(2, false, 0L);
        } else {
            c11zyGenerateCommonAppLinkActionConfig = AdAppLinkDataHelper.generateCommonAppLinkActionConfig(3, nativeDownloadModel.isCheckMarketSign(), 0L);
        }
        try {
            C19808412Vj.LIZ.getClass();
            AppLinkResult appLinkResultLJ = C19808412Vj.LJ(context, c12vkGenerateOpenUrlAppLinkModel, appLinkEventConfigGenerateCommonAppLinkEventConfig, c11zyGenerateCommonAppLinkActionConfig, null);
            int i = appLinkResultLJ.LIZ;
            AppLinkResult.Type.Companion.getClass();
            if (i == 1) {
                return true;
            }
            tTDownloaderLogger.innerLogD(str2, "realDoOpenByUrl", "调起SDK接口返回了失败的结果");
            sendRealOpenFailedUserEvent(jSONObject, nativeDownloadModel, appLinkResultLJ);
            return false;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dow1.applink.AdInstalledAppOpenProcessor", "realDoOpenByUrl", "java/lang/Exception", ProfileManager.VERSION);
            TTDownloaderMonitor.inst().monitorException(false, e, "url调起过程中抛出异常");
            ToolUtils.safePut(jSONObject, "open_url_applink_exception", 1);
            ToolUtils.safePut(jSONObject, "open_url_applink_exception_msg", e.getMessage());
            sendRealOpenFailedUserEvent(jSONObject, nativeDownloadModel, null);
            return false;
        }
    }

    private boolean realTryOpenBridgeActivity(Context context, JSONObject jSONObject, NativeDownloadModel nativeDownloadModel, Intent intent) throws JSONException {
        boolean z;
        int i = 1;
        ToolUtils.safePut(jSONObject, "bridge_activity_applink_opt_sigh", 1);
        C12VK c12vkGenerateIntentAppLinkModel = AdAppLinkDataHelper.generateIntentAppLinkModel(nativeDownloadModel, intent);
        AppLinkEventConfig appLinkEventConfigGenerateCommonAppLinkEventConfig = AdAppLinkDataHelper.generateCommonAppLinkEventConfig(nativeDownloadModel, jSONObject);
        TTDownloaderLogger tTDownloaderLogger = TTDownloaderLogger.INSTANCE;
        String str = TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("跳转中转Activity传递clickId场景,使用调起SDK完成调起操作并发送埋点 ");
        sb.append(ToolUtils.generateAppLinkDataReport(c12vkGenerateIntentAppLinkModel, appLinkEventConfigGenerateCommonAppLinkEventConfig));
        tTDownloaderLogger.innerLogD(str, "realTryOpenBridgeActivity", StringBuilderCache.release(sb));
        try {
            C19808412Vj.LIZ.getClass();
            AppLinkResult appLinkResultLIZIZ = C19808412Vj.LIZIZ(context, c12vkGenerateIntentAppLinkModel, appLinkEventConfigGenerateCommonAppLinkEventConfig, null);
            int i2 = appLinkResultLIZIZ.LIZ;
            AppLinkResult.Type.Companion.getClass();
            if (i2 == 1) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                i = 0;
            }
            ToolUtils.safePut(jSONObject, "bridge_activity_applink_opt_result", Integer.valueOf(i));
            if (!z) {
                tTDownloaderLogger.innerLogD(str, "realTryOpenBridgeActivity", "调起SDK接口返回了失败的结果");
                sendRealOpenFailedUserEvent(jSONObject, nativeDownloadModel, appLinkResultLIZIZ);
            }
            return z;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dow1.applink.AdInstalledAppOpenProcessor", "realTryOpenBridgeActivity", "java/lang/Exception", ProfileManager.VERSION);
            TTDownloaderMonitor.inst().monitorException(false, e, "调起中转Activity的过程中发生异常");
            ToolUtils.safePut(jSONObject, "bridge_activity_applink_opt_exception", 1);
            ToolUtils.safePut(jSONObject, "bridge_activity_applink_opt_exception_msg", e.getMessage());
            sendRealOpenFailedUserEvent(jSONObject, nativeDownloadModel, null);
            return false;
        }
    }

    private OpenAppResult realTryOpenByPackage(String str, NativeDownloadModel nativeDownloadModel, JSONObject jSONObject, Context context, int i) {
        if (ToolUtils.isInstalledApp(context, str)) {
            if (realDoOpenByPackage(ToolUtils.mergeJson(ToolUtils.getBaseJson(nativeDownloadModel), jSONObject), nativeDownloadModel, str)) {
                TTDownloaderLogger.INSTANCE.innerLogD(TAG, "realTryOpenByPackage", "尝试用包名调起成功");
                return generateOpenAppBeforeResult(3, 0, jSONObject);
            }
            TTDownloaderLogger.INSTANCE.innerLogD(TAG, "realTryOpenByPackage", "尝试用包名调起失败");
            return generateOpenAppBeforeResult(4, 23, jSONObject);
        }
        TTDownloaderLogger.INSTANCE.innerLogD(TAG, "realTryOpenByPackage", "目标app未安装，调起失败");
        return generateOpenAppBeforeResult(4, 20, jSONObject);
    }

    private Intent generateClickIdBridgeIntentInfo(Context context, NativeDownloadModel nativeDownloadModel, String str, int i, String str2) {
        if (nativeDownloadModel.isAd() && nativeDownloadModel.getModel() != null) {
            boolean z = false;
            if (DownloadSettingUtils.getSetting(nativeDownloadModel).optInt("app_link_market_open_add_info", 0) == 1) {
                if (DownloadSettingUtils.getSetting(nativeDownloadModel).optInt("allow_package_download_applink_jump_bridge_activity", 0) == 1 || (nativeDownloadModel.getController() != null && nativeDownloadModel.getController().getDownloadMode() == 2)) {
                    String clickIdFromLogExtra = DownloadInsideHelper.getClickIdFromLogExtra(nativeDownloadModel.getModel());
                    String intentExtraFromLogExtra = DownloadInsideHelper.getIntentExtraFromLogExtra(nativeDownloadModel.getModel());
                    Intent intent = new Intent();
                    intent.setClassName(str, "com.bytedance.ads.convert.BDBridgeActivity");
                    if ((DownloadSettingUtils.getSetting(nativeDownloadModel).optInt("market_applink_opt_bugfix_enable", 1) != 1 && ToolUtils.whetherNeedOptScopedStoragePermission()) || context.getPackageManager().resolveActivity(intent, 0) != null) {
                        z = true;
                    }
                    if (!TextUtils.isEmpty(clickIdFromLogExtra) && z) {
                        intent.setClassName(str, "com.bytedance.ads.convert.BDBridgeActivity");
                        intent.putExtra("click_id", clickIdFromLogExtra);
                        if (!(context instanceof Activity)) {
                            intent.setFlags(268435456);
                        }
                        if (!TextUtils.isEmpty(intentExtraFromLogExtra)) {
                            intent.putExtra("intent_extra", intentExtraFromLogExtra);
                        }
                        if (i == 2 && !TextUtils.isEmpty(str2)) {
                            intent.putExtra("open_url", str2);
                        }
                        return intent;
                    }
                    return null;
                }
                return null;
            }
            return null;
        }
        return null;
    }

    public OpenAppResult tryOpenByPackage(String str, NativeDownloadModel nativeDownloadModel, JSONObject jSONObject, int i, Context context) throws JSONException {
        Context context2 = context;
        DownloadBusinessInterceptor downloadBusinessInterceptor = GlobalInfo.getDownloadBusinessInterceptor();
        if (TextUtils.isEmpty(str)) {
            return generateOpenAppBeforeResult(4, 11, jSONObject);
        }
        if (context2 == null) {
            context2 = GlobalInfo.getContext();
        }
        Intent intentGenerateClickIdBridgeIntentInfo = generateClickIdBridgeIntentInfo(context2, nativeDownloadModel, nativeDownloadModel.getPackageName(), 1, null);
        generatePackageNameAppLinkSource(jSONObject, i);
        if (downloadBusinessInterceptor != null) {
            downloadBusinessInterceptor.onBeforeAppLink(generateAppLinkCallbackInfo(str, null, 1));
        }
        if (intentGenerateClickIdBridgeIntentInfo != null) {
            TTDownloaderLogger tTDownloaderLogger = TTDownloaderLogger.INSTANCE;
            String str2 = TAG;
            tTDownloaderLogger.innerLogD(str2, "tryOpenByPackage", "命中跳转中转Activity传递clickId的逻辑");
            if (DownloadSettingUtils.checkSpecialAppLinkPackageName(nativeDownloadModel, str) && DownloadSettingUtils.checkSpecialAppLinkOptOpen(nativeDownloadModel)) {
                JSONObject jSONObject2 = new JSONObject();
                ToolUtils.safePut(jSONObject2, "taobao_applink_opt_scene", 5);
                DownloadInsideHelper.upgradeSpecialApplinkIntent(intentGenerateClickIdBridgeIntentInfo, nativeDownloadModel, jSONObject2);
            }
            if (realTryOpenBridgeActivity(context2, jSONObject, nativeDownloadModel, intentGenerateClickIdBridgeIntentInfo)) {
                ToolUtils.safePut(jSONObject, "bridge_activity_applink_opt_scene", 2);
                tTDownloaderLogger.innerLogD(str2, "tryOpenByPackage", "成功跳转到中转Acticity,包名调起成功");
                sendMarketOptResultEvent(true, nativeDownloadModel, 2, null);
                return generateOpenAppBeforeResult(3, 0, jSONObject);
            }
            sendMarketOptResultEvent(false, nativeDownloadModel, 2, null);
            tTDownloaderLogger.innerLogD(str2, "tryOpenByPackage", "跳转中转Activity失败,广告主未接入转化SDK,回退正常调起逻辑");
            return realTryOpenByPackage(str, nativeDownloadModel, jSONObject, context2, i);
        }
        TTDownloaderLogger.INSTANCE.innerLogD(TAG, "tryOpenByPackage", "未命中跳转中转Activity传递clickId的逻辑,直接执行普通的包名调起逻辑");
        return realTryOpenByPackage(str, nativeDownloadModel, jSONObject, context2, i);
    }

    public OpenAppResult tryOpenByUrl(String str, NativeDownloadModel nativeDownloadModel, JSONObject jSONObject, int i, Context context) throws JSONException {
        Context context2 = context;
        DownloadBusinessInterceptor downloadBusinessInterceptor = GlobalInfo.getDownloadBusinessInterceptor();
        if (TextUtils.isEmpty(str)) {
            return generateOpenAppBeforeResult(2, 21, jSONObject);
        }
        if (context2 == null) {
            context2 = GlobalInfo.getContext();
        }
        generateUrlAppLinkSource(jSONObject, i);
        Intent intentGenerateClickIdBridgeIntentInfo = generateClickIdBridgeIntentInfo(context2, nativeDownloadModel, nativeDownloadModel.getPackageName(), 2, str);
        if (downloadBusinessInterceptor != null) {
            downloadBusinessInterceptor.onBeforeAppLink(generateAppLinkCallbackInfo(nativeDownloadModel.getPackageName(), str, 2));
        }
        if (intentGenerateClickIdBridgeIntentInfo != null) {
            TTDownloaderLogger tTDownloaderLogger = TTDownloaderLogger.INSTANCE;
            String str2 = TAG;
            tTDownloaderLogger.innerLogD(str2, "tryOpenByUrl", "命中跳转中转Activity传递clickId的逻辑");
            if (DownloadSettingUtils.checkSpecialAppLinkOpenUrlScheme(nativeDownloadModel, Uri.parse(str).getScheme()) && DownloadSettingUtils.checkSpecialAppLinkOptOpen(nativeDownloadModel)) {
                JSONObject jSONObject2 = new JSONObject();
                ToolUtils.safePut(jSONObject2, "taobao_applink_opt_scene", 6);
                DownloadInsideHelper.upgradeSpecialApplinkIntent(intentGenerateClickIdBridgeIntentInfo, nativeDownloadModel, jSONObject2);
            }
            if (realTryOpenBridgeActivity(context2, jSONObject, nativeDownloadModel, intentGenerateClickIdBridgeIntentInfo)) {
                ToolUtils.safePut(jSONObject, "bridge_activity_applink_opt_scene", 2);
                tTDownloaderLogger.innerLogD(str2, "tryOpenByUrl", "成功跳转到中转Acticity,url调起成功");
                sendMarketOptResultEvent(true, nativeDownloadModel, 2, str);
                return generateOpenAppBeforeResult(1, 0, jSONObject);
            }
            sendMarketOptResultEvent(false, nativeDownloadModel, 2, str);
            tTDownloaderLogger.innerLogD(str2, "tryOpenByUrl", "跳转中转Activity失败,广告主未接入转化SDK,回退正常调起逻辑");
            return realTryOpenByUrl(str, nativeDownloadModel, jSONObject, context2);
        }
        TTDownloaderLogger.INSTANCE.innerLogD(TAG, "tryOpenByUrl", "未命中跳转中转Activity传递clickId的逻辑,直接执行普通的url调起逻辑");
        return realTryOpenByUrl(str, nativeDownloadModel, jSONObject, context2);
    }
}
