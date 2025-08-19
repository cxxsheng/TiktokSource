package com.tt.miniapphost.ad.util;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.BdpBaseApp;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.ad.entity.AdSiteDxppModel;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpInfoService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.download.api.download.DownloadEventConfig;
import com.ss.android.download.api.model.DeepLink;
import com.ss.android.download.api.model.QuickAppModel;
import com.ss.android.downloadad.api.download.AdDownloadController;
import com.ss.android.downloadad.api.download.AdDownloadEventConfig;
import com.ss.android.downloadad.api.download.AdDownloadModel;
import com.ss.android.excitingvideo.model.BaseAd;
import com.ss.android.excitingvideo.model.ExcitingDownloadAdEventModel;
import com.tt.miniapp.ad.model.AdResultModel;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.tt.miniapphost.ad.support.AdDownloadModelProcessor;
import com.tt.miniapphost.util.JsonBuilder;
import java.net.URLEncoder;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public class TTAdUtils {
    public static AdDownloadModelProcessor sAdDownloadModelProcessor;

    public static int convertErrorCode(int i) {
        if (i == 20000) {
            return 1003;
        }
        if (i == 20001) {
            return 1001;
        }
        if (i == 30001) {
            return 1003;
        }
        switch (i) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 7:
                return 1000;
            case 5:
            case 6:
            case 8:
            case 9:
            case 10:
                return 1003;
            default:
                switch (i) {
                    case 50001:
                        return 1003;
                    case 50002:
                        return 1004;
                    default:
                        return i;
                }
        }
    }

    public static String getCurrentHost() {
        return "douyin";
    }

    public static Application getApplication() {
        return BdpBaseApp.getApplication();
    }

    public static boolean flavorIsDouyin() {
        return "douyin".equals(getCurrentHost());
    }

    public static boolean flavorIsTtLite() {
        return "ttlite".equals(getCurrentHost());
    }

    public static boolean flavorIsTtMain() {
        return "ttmain".equals(getCurrentHost());
    }

    public static boolean isNetworkAvailable() {
        ConnectivityManager connectivityManager;
        NetworkInfo networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo;
        Application application = getApplication();
        if (application == null || (connectivityManager = (ConnectivityManager) application.getSystemService("connectivity")) == null || (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo(connectivityManager)) == null || !networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.isConnected()) {
            return false;
        }
        return true;
    }

    public static void setAdDownloadModelProcessor(AdDownloadModelProcessor adDownloadModelProcessor) {
        sAdDownloadModelProcessor = adDownloadModelProcessor;
    }

    public static Context getActivityOrContext(Context context) {
        Activity activityIfNecessary = getActivityIfNecessary(context);
        if (activityIfNecessary != null) {
            return activityIfNecessary;
        }
        return context;
    }

    public static JSONObject buildDownloadModelJson(AdSiteDxppModel adSiteDxppModel) {
        return buildDownloadModel(adSiteDxppModel).toJson();
    }

    public static JSONObject buildDownloadEventConfigJson(BaseAd baseAd) throws JSONException {
        JSONObject json;
        if (baseAd.getDownloadEvent() != null) {
            json = baseAd.getDownloadEvent().toJson();
        } else {
            json = null;
        }
        BdpLogger.d("TTAdUtils", json);
        return json;
    }

    public static Activity getActivityIfNecessary(Context context) {
        if (context instanceof Activity) {
            return (Activity) context;
        }
        if (context instanceof ContextWrapper) {
            return getActivityIfNecessary(((ContextWrapper) context).getBaseContext());
        }
        return null;
    }

    public static void appendSubprocessFlag(AdDownloadModel adDownloadModel) throws JSONException {
        if (adDownloadModel == null) {
            return;
        }
        JSONObject extra = adDownloadModel.getExtra();
        if (extra == null) {
            extra = new JSONObject();
        }
        try {
            extra.put("subprocess", 1);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.tt.min1.ad.uti.tta", "apsub9fla", "org/json/JSONException", ProfileManager.VERSION);
        }
        adDownloadModel.setExtra(extra);
    }

    public static AdDownloadController buildDownloadController(JSONObject jSONObject) {
        BdpLogger.d("TTAdUtils", jSONObject);
        if (jSONObject == null) {
            return null;
        }
        AdDownloadController.Builder builder = new AdDownloadController.Builder();
        builder.setLinkMode(jSONObject.optInt("tt.ad.key.auto.open"));
        builder.setDownloadMode(jSONObject.optInt("tt.ad.key.download.mode"));
        builder.setIsEnableBackDialog(jSONObject.optBoolean("tt.ad.key.is.enable.back.dialog"));
        return builder.build();
    }

    public static JSONObject buildDownloadControllerJson(AdSiteDxppModel adSiteDxppModel) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("tt.ad.key.download.mode", adSiteDxppModel.downloadMode);
            jSONObject.put("tt.ad.key.auto.open", adSiteDxppModel.autoOpen);
            jSONObject.put("tt.ad.key.is.enable.back.dialog", true);
            return jSONObject;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.tt.min1.ad.uti.tta", "buildDownloadControllerJson", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static JSONObject buildDownloadEventControllerJson(BaseAd baseAd) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("tt.ad.key.auto.open", baseAd.getAutoOpen());
            jSONObject.put("tt.ad.key.download.mode", baseAd.getDownloadMode());
            jSONObject.put("tt.ad.key.is.enable.back.dialog", true);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.tt.min1.ad.uti.tta", "budowecon25j", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        BdpLogger.d("TTAdUtils", jSONObject);
        return jSONObject;
    }

    public static JSONObject buildDownloadEventConfigJson(AdSiteDxppModel adSiteDxppModel) throws JSONException {
        String str;
        if (!TextUtils.isEmpty(adSiteDxppModel.eventTag)) {
            str = adSiteDxppModel.eventTag;
        } else {
            str = "microapp_landing_page";
        }
        ExcitingDownloadAdEventModel.Builder builder = new ExcitingDownloadAdEventModel.Builder();
        builder.setClickButtonTag(str);
        builder.setClickItemTag(str);
        builder.setClickStartLabel("click_start_detail");
        builder.setClickPauseLabel("click_pause_detail");
        builder.setClickContinueLabel("click_continue_detail");
        builder.setClickInstallLabel("click_install_detail");
        builder.setClickOpenLabel("click_open_detail");
        builder.setDownloadScene(1);
        builder.setIsEnableClickEvent(false);
        builder.setIsEnableV3Event(false);
        JSONObject json = builder.build().toJson();
        try {
            json.put("mp_storageDenyLabel", "storage_deny_detail");
            JSONObject jSONObject = adSiteDxppModel.extra;
            if (jSONObject != null) {
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    json.put(next, jSONObject.opt(next));
                }
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.tt.min1.ad.uti.tta", "buildDownloadEventConfigJson", "org/json/JSONException", ProfileManager.VERSION);
        }
        return json;
    }

    public static AdDownloadModel buildDownloadModel(AdSiteDxppModel adSiteDxppModel) {
        boolean z;
        String strReplaceOpenUrlBackUrl = replaceOpenUrlBackUrl(adSiteDxppModel.openUrl, adSiteDxppModel.cid, adSiteDxppModel.logExtra);
        AdDownloadModel.Builder builder = new AdDownloadModel.Builder();
        builder.setAdId(adSiteDxppModel.cid);
        if (adSiteDxppModel.cid > 0) {
            z = true;
        } else {
            z = false;
        }
        builder.setIsAd(z);
        builder.setIsShowToast(false);
        builder.setAppName(adSiteDxppModel.appName);
        builder.setPackageName(adSiteDxppModel.packageName);
        builder.setAppIcon(adSiteDxppModel.sourceAvatar);
        builder.setDownloadUrl(adSiteDxppModel.downloadUrl);
        QuickAppModel.Builder builder2 = new QuickAppModel.Builder();
        builder2.setOpenUrl(adSiteDxppModel.quickAppUrl);
        builder.setQuickAppModel(builder2.build());
        builder.setDeepLink(new DeepLink(strReplaceOpenUrlBackUrl, adSiteDxppModel.webUrl, adSiteDxppModel.webTitle));
        builder.setLogExtra(adSiteDxppModel.logExtra);
        builder.setExtra(buildDownloadEventConfigJson(adSiteDxppModel));
        return builder.build();
    }

    public static DownloadEventConfig buildDownloadEventConfig(JSONObject jSONObject) {
        BdpLogger.d("TTAdUtils", jSONObject);
        if (jSONObject != null) {
            ExcitingDownloadAdEventModel excitingDownloadAdEventModelFromJson = ExcitingDownloadAdEventModel.fromJson(jSONObject);
            AdDownloadEventConfig.Builder builder = new AdDownloadEventConfig.Builder();
            builder.setClickButtonTag(excitingDownloadAdEventModelFromJson.getClickButtonTag());
            builder.setClickStartLabel(excitingDownloadAdEventModelFromJson.getClickStartLabel());
            builder.setClickPauseLabel(excitingDownloadAdEventModelFromJson.getClickPauseLabel());
            builder.setClickContinueLabel(excitingDownloadAdEventModelFromJson.getClickContinueLabel());
            builder.setClickInstallLabel(excitingDownloadAdEventModelFromJson.getClickInstallLabel());
            builder.setClickOpenLabel(excitingDownloadAdEventModelFromJson.getClickOpenLabel());
            builder.setClickTag(excitingDownloadAdEventModelFromJson.getClickTag());
            builder.setClickItemTag(excitingDownloadAdEventModelFromJson.getClickItemTag());
            builder.setClickStartTag(excitingDownloadAdEventModelFromJson.getClickStartTag());
            builder.setClickPauseTag(excitingDownloadAdEventModelFromJson.getClickPauseTag());
            builder.setClickContinueTag(excitingDownloadAdEventModelFromJson.getClickContinueTag());
            builder.setClickInstallTag(excitingDownloadAdEventModelFromJson.getClickInstallTag());
            builder.setClickOpenTag(excitingDownloadAdEventModelFromJson.getClickOpenTag());
            builder.setIsEnableClickEvent(excitingDownloadAdEventModelFromJson.isEnableClickEvent());
            builder.setIsEnableNoChargeClickEvent(excitingDownloadAdEventModelFromJson.isEnableNoChargeClickEvent());
            builder.setIsEnableV3Event(excitingDownloadAdEventModelFromJson.isEnableV3Event());
            builder.setExtraEventObject(excitingDownloadAdEventModelFromJson.getExtraEventObject());
            builder.setRefer(excitingDownloadAdEventModelFromJson.getClickRefer());
            builder.setStorageDenyLabel(jSONObject.optString("tt.ad.key.storage.deny.label"));
            builder.hasShowPkgInfo(excitingDownloadAdEventModelFromJson.getHasShowPkgInfo());
            builder.setAppPkgInfo(excitingDownloadAdEventModelFromJson.getAppPkgInfo());
            return builder.build();
        }
        AdDownloadEventConfig.Builder builder2 = new AdDownloadEventConfig.Builder();
        builder2.setClickButtonTag("landing_ad");
        builder2.setClickItemTag("landing_ad");
        builder2.setClickContinueLabel("click_continue");
        builder2.setClickInstallLabel("click_install");
        builder2.setClickPauseLabel("click_pause");
        return builder2.build();
    }

    public static JSONObject buildDownloadModelJson(BaseAd baseAd) throws JSONException {
        Object extraEventObject;
        ExcitingDownloadAdEventModel downloadEvent = baseAd.getDownloadEvent();
        JSONObject jSONObjectBuild = null;
        if (downloadEvent != null) {
            extraEventObject = downloadEvent.getExtraEventObject();
        } else {
            extraEventObject = null;
        }
        if (extraEventObject instanceof JSONObject) {
            jSONObjectBuild = (JSONObject) extraEventObject;
        } else if (extraEventObject instanceof CharSequence) {
            jSONObjectBuild = new JsonBuilder(extraEventObject.toString()).build();
        }
        String strReplaceOpenUrlBackUrl = replaceOpenUrlBackUrl(baseAd.getOpenUrl(), baseAd.getId(), baseAd.getLogExtra());
        AdDownloadModel.Builder builder = new AdDownloadModel.Builder();
        builder.setAdId(baseAd.getId());
        builder.setIsAd(true);
        builder.setLogExtra(baseAd.getLogExtra());
        builder.setDownloadUrl(baseAd.getDownloadUrl());
        builder.setPackageName(baseAd.getPackageName());
        builder.setAppName(baseAd.getAppName());
        builder.setIsShowToast(false);
        builder.setDeepLink(new DeepLink(strReplaceOpenUrlBackUrl, baseAd.getWebUrl(), baseAd.getWebTitle()));
        builder.setClickTrackUrl(baseAd.getClickTrackUrl());
        builder.setExtra(jSONObjectBuild);
        return builder.build().toJson();
    }

    public static AdResultModel convertCSJError(int i, String str) {
        BdpLogger.d("TTAdUtils", "errCode", Integer.valueOf(i), BgAudioManagerClient.API_CALLBACK_ERRMSG, str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("request ad failed @");
        sb.append(i);
        return new AdResultModel(1003, StringBuilderCache.release(sb), 6, "F");
    }

    public static AdResultModel convertError(int i, String str) {
        BdpLogger.d("TTAdUtils", "errCode", Integer.valueOf(i), BgAudioManagerClient.API_CALLBACK_ERRMSG, str);
        if ((i == 1 || i == 2) && !isNetworkAvailable()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("network is unavailable @");
            sb.append(i);
            return new AdResultModel(1003, StringBuilderCache.release(sb), 6, "F");
        }
        int iConvertErrorCode = convertErrorCode(i);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("request ad failed:");
        sb2.append(str);
        sb2.append(", serverCode=");
        sb2.append(i);
        return new AdResultModel(iConvertErrorCode, StringBuilderCache.release(sb2), 6, "F");
    }

    public static String replaceOpenUrlBackUrl(String str, long j, String str2) {
        if (j > 0 && !TextUtils.isEmpty(str)) {
            try {
                if (str.contains("__back_url__")) {
                    String appId = ((BdpInfoService) BdpManager.getInst().getService(BdpInfoService.class)).getHostInfo().getAppId();
                    Uri.Builder builder = new Uri.Builder();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("snssdk");
                    sb.append(appId);
                    builder.scheme(StringBuilderCache.release(sb));
                    builder.authority("openurlfeed");
                    builder.path("back_flow");
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(j);
                    sb2.append("");
                    builder.appendQueryParameter("adId", StringBuilderCache.release(sb2));
                    builder.appendQueryParameter("log_extra", str2);
                    str = str.replace("__back_url__", URLEncoder.encode(builder.toString(), "UTF-8"));
                    return str;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.tt.min1.ad.uti.tta", "repopurbacur", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return str;
    }
}
