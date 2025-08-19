package com.ss.android.downloadlib.applink;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.ss.android.download.api.model.DeepLink;
import com.ss.android.downloadad.api.model.NativeDownloadModel;
import com.ss.android.downloadlib.addownload.DownloadInsideHelper;
import com.ss.android.downloadlib.addownload.GlobalInfo;
import com.ss.android.downloadlib.addownload.model.OpenAppResult;
import com.ss.android.downloadlib.exception.TTDownloaderMonitor;
import com.ss.android.downloadlib.utils.TTDownloaderLogger;
import com.ss.android.downloadlib.utils.ToolUtils;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class AdInstalledAppOpenSubManager {
    public static final String TAG = "AdInstalledAppOpenSubManager";

    public static class SingleTonHolder {
        public static AdInstalledAppOpenSubManager INSTANCE = new AdInstalledAppOpenSubManager();
    }

    public AdInstalledAppOpenSubManager() {
    }

    public static AdInstalledAppOpenSubManager getInstance() {
        return SingleTonHolder.INSTANCE;
    }

    public boolean tryAppLink(NativeDownloadModel nativeDownloadModel, Context context) throws JSONException {
        String openUrl;
        DeepLink deepLink = nativeDownloadModel.getModel().getDeepLink();
        if (deepLink == null) {
            openUrl = null;
        } else {
            openUrl = deepLink.getOpenUrl();
        }
        JSONObject jSONObject = new JSONObject();
        AdInstalledAppOpenProcessor adInstalledAppOpenProcessor = new AdInstalledAppOpenProcessor();
        adInstalledAppOpenProcessor.beforeHandleAppLink(jSONObject, nativeDownloadModel, "click_by_sdk");
        if (!TextUtils.isEmpty(openUrl)) {
            return handleAppLinkByUrl(adInstalledAppOpenProcessor, nativeDownloadModel, openUrl, jSONObject, context, 1);
        }
        return handleAppLinkByPackage(adInstalledAppOpenProcessor, nativeDownloadModel, nativeDownloadModel.getPackageName(), jSONObject, context, 1);
    }

    public OpenAppResult tryOpenByPackage(Context context, String str) throws JSONException {
        TTDownloaderLogger.INSTANCE.innerLogD(TAG, "tryOpenByPackage", "执行外部接口的包名调起逻辑");
        AdInstalledAppOpenProcessor adInstalledAppOpenProcessor = new AdInstalledAppOpenProcessor();
        if (TextUtils.isEmpty(str)) {
            return new OpenAppResult(4, 11);
        }
        if (context == null) {
            context = GlobalInfo.getContext();
        }
        JSONObject jSONObject = new JSONObject();
        ToolUtils.safePut(jSONObject, "ttdownloader", 1);
        ToolUtils.safePut(jSONObject, "applink_source", "by_package_outside");
        return adInstalledAppOpenProcessor.tryOpenByPackage(str, context, jSONObject);
    }

    public OpenAppResult tryOpenByUrl(Context context, String str) throws JSONException {
        TTDownloaderLogger.INSTANCE.innerLogD(TAG, "tryOpenByPackage", "执行外部接口的url调起逻辑");
        AdInstalledAppOpenProcessor adInstalledAppOpenProcessor = new AdInstalledAppOpenProcessor();
        if (TextUtils.isEmpty(str)) {
            return new OpenAppResult(2, 21);
        }
        if (context == null) {
            context = GlobalInfo.getContext();
        }
        Uri uriJointIgnoreInterceptInMarketScheme = Uri.parse(str);
        if (MarketUriUtils.isMarketUri(uriJointIgnoreInterceptInMarketScheme)) {
            uriJointIgnoreInterceptInMarketScheme = ToolUtils.jointIgnoreInterceptInMarketScheme(Uri.parse(str));
        }
        JSONObject jSONObject = new JSONObject();
        ToolUtils.safePut(jSONObject, "ttdownloader", 1);
        ToolUtils.safePut(jSONObject, "applink_source", "by_url_outside");
        if (adInstalledAppOpenProcessor.checkOpenUrlValid(uriJointIgnoreInterceptInMarketScheme, str, context)) {
            return adInstalledAppOpenProcessor.tryOpenByUrl(str, context, jSONObject);
        }
        return new OpenAppResult(2, 20);
    }

    public boolean tryAppLink(NativeDownloadModel nativeDownloadModel, int i, String str, Context context) {
        String str2;
        String openUrl = nativeDownloadModel.getOpenUrl();
        JSONObject jSONObject = new JSONObject();
        AdInstalledAppOpenProcessor adInstalledAppOpenProcessor = new AdInstalledAppOpenProcessor();
        if (i != 2) {
            if (i != 3) {
                if (i != 4) {
                    if (i != 5) {
                        if (i != 6) {
                            TTDownloaderMonitor.inst().monitorDataError(false, "tryAppLink:appLinkScene的值不符合预期,不执行调起操作");
                            return false;
                        }
                        str2 = "ad_out_web_click";
                    } else {
                        str2 = "ad_compliance_click";
                    }
                } else {
                    str2 = "auto_click";
                }
            } else {
                str2 = "dialog_click_by_sdk";
            }
        } else {
            if (!DownloadInsideHelper.isAllowDeepLink(nativeDownloadModel) || (TextUtils.isEmpty(nativeDownloadModel.getOpenUrl()) && TextUtils.isEmpty(str))) {
                TTDownloaderLogger.INSTANCE.innerLogD(TAG, "tryAppLink", "不符合策略生效的前置条件,不执行自动调起");
                return false;
            }
            str2 = "notify_click_by_sdk";
        }
        adInstalledAppOpenProcessor.beforeHandleAppLink(jSONObject, nativeDownloadModel, str2);
        if (!TextUtils.isEmpty(openUrl)) {
            return handleAppLinkByUrl(adInstalledAppOpenProcessor, nativeDownloadModel, openUrl, jSONObject, context, i);
        }
        return handleAppLinkByPackage(adInstalledAppOpenProcessor, nativeDownloadModel, str, jSONObject, context, i);
    }

    private boolean handleAppLinkByPackage(AdInstalledAppOpenProcessor adInstalledAppOpenProcessor, NativeDownloadModel nativeDownloadModel, String str, JSONObject jSONObject, Context context, int i) throws JSONException {
        boolean z;
        OpenAppResult openAppResultTryOpenByPackage = adInstalledAppOpenProcessor.tryOpenByPackage(str, nativeDownloadModel, jSONObject, i, context);
        TTDownloaderLogger tTDownloaderLogger = TTDownloaderLogger.INSTANCE;
        String str2 = TAG;
        tTDownloaderLogger.innerLogD(str2, "handleAppLinkByPackage", "尝试在包名调起场景中发送click埋点");
        boolean zCheckSendClickEvent = adInstalledAppOpenProcessor.checkSendClickEvent(nativeDownloadModel, i);
        int type = openAppResultTryOpenByPackage.getType();
        if (type != 3) {
            z = false;
            if (type != 4) {
                TTDownloaderMonitor.inst().monitorDataError(false, "handleAppLinkByPackage:返回的调起结果值存在异常,不拦截点击操作");
            } else {
                tTDownloaderLogger.innerLogD(str2, "handleAppLinkByPackage", "最终调起的结果是失败了,不对点击进行拦截");
                return false;
            }
        } else {
            tTDownloaderLogger.innerLogD(str2, "handleAppLinkByPackage", "确实执行了包名调起操作且成功,需要拦截原有的点击行为");
            z = true;
            if (!zCheckSendClickEvent) {
                adInstalledAppOpenProcessor.backUpSendClickEvent(nativeDownloadModel);
                return true;
            }
        }
        return z;
    }

    private boolean handleAppLinkByUrl(AdInstalledAppOpenProcessor adInstalledAppOpenProcessor, NativeDownloadModel nativeDownloadModel, String str, JSONObject jSONObject, Context context, int i) throws JSONException {
        OpenAppResult openAppResultTryOpenByUrl = adInstalledAppOpenProcessor.tryOpenByUrl(str, nativeDownloadModel, jSONObject, i, context);
        TTDownloaderLogger tTDownloaderLogger = TTDownloaderLogger.INSTANCE;
        String str2 = TAG;
        tTDownloaderLogger.innerLogD(str2, "handleAppLinkByUrl", "尝试在url调起场景中发送click埋点");
        boolean zCheckSendClickEvent = adInstalledAppOpenProcessor.checkSendClickEvent(nativeDownloadModel, i);
        int type = openAppResultTryOpenByUrl.getType();
        if (type != 1) {
            if (type != 2 && type != 4) {
                TTDownloaderMonitor.inst().monitorDataError(false, "handleAppLinkByUrl:返回的调起结果值存在异常,不拦截点击操作");
            } else {
                tTDownloaderLogger.innerLogD(str2, "handleAppLinkByUrl", "最终调起的结果是失败了,不对点击进行拦截");
            }
            return false;
        }
        tTDownloaderLogger.innerLogD(str2, "handleAppLinkByUrl", "确实执行了url调起操作且成功,需要拦截原有的点击行为");
        if (zCheckSendClickEvent) {
            return true;
        }
        adInstalledAppOpenProcessor.backUpSendClickEvent(nativeDownloadModel);
        return true;
    }
}
