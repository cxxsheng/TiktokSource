package com.ss.android.downloadlib.utils;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.download.api.download.DownloadModel;
import com.ss.android.download.api.utils.MarketUriUtils;
import com.ss.android.downloadad.api.model.NativeDownloadModel;
import com.ss.android.downloadlib.addownload.DownloadInsideHelper;
import com.ss.android.downloadlib.addownload.GlobalInfo;
import com.ss.android.downloadlib.addownload.model.ModelManager;
import com.ss.android.downloadlib.addownload.model.OpenAppResult;
import com.ss.android.socialbase.downloader.setting.DownloadSetting;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class InnerOpenAppUtils {
    public static Uri jointIgnoreInterceptInMarketScheme(Uri uri) {
        String packageNameFromUri;
        DownloadModel downloadModel;
        if (uri != null && DownloadSetting.obtainGlobal().optInt("joint_ignore_intercept_in_scheme", 0) == 1 && (packageNameFromUri = MarketUriUtils.getPackageNameFromUri(uri)) != null && (downloadModel = ModelManager.getInstance().getDownloadModel(packageNameFromUri)) != null && DownloadInsideHelper.callSceneIsAdComplianceData(downloadModel)) {
            return uri.buildUpon().appendQueryParameter("ignoreIntercept", ProfileManager.VERSION).build();
        }
        return uri;
    }

    public static OpenAppResult tryOpenByPackage(Context context, String str) throws JSONException {
        if (TextUtils.isEmpty(str)) {
            return new OpenAppResult(4, 11);
        }
        if (context == null) {
            context = GlobalInfo.getContext();
        }
        Intent launchIntentForPackage = ToolUtils.getLaunchIntentForPackage(context, str);
        if (launchIntentForPackage == null) {
            return new OpenAppResult(4, 22);
        }
        launchIntentForPackage.putExtra("start_only_for_android", true);
        if (DownloadSettingUtils.checkSpecialAppLinkPackageName(str) && DownloadSettingUtils.checkSpecialAppLinkOptOpen(null)) {
            JSONObject jSONObject = new JSONObject();
            ToolUtils.safePut(jSONObject, "taobao_applink_opt_scene", 7);
            DownloadInsideHelper.upgradeSpecialApplinkIntent(launchIntentForPackage, (NativeDownloadModel) null, jSONObject);
        }
        try {
            if (DownloadSettingUtils.enableBpeaCert(0L)) {
                GlobalInfo.getDownloadBpeaCertFactory().startActivityByBpea(context, launchIntentForPackage, 1);
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, launchIntentForPackage);
            }
            return new OpenAppResult(3);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.dow1.ut.InnerOpenAppUtils", "tryOpenByPackage", "java/lang/Exception", ProfileManager.VERSION);
            return new OpenAppResult(4, 23);
        }
    }

    public static boolean tryOpenByQuickAppUrl(Context context, String str) {
        if (context == null) {
            return false;
        }
        try {
            Uri uriJointIgnoreInterceptInMarketScheme = Uri.parse(str);
            if (com.ss.android.downloadlib.applink.MarketUriUtils.isMarketUri(uriJointIgnoreInterceptInMarketScheme)) {
                uriJointIgnoreInterceptInMarketScheme = jointIgnoreInterceptInMarketScheme(uriJointIgnoreInterceptInMarketScheme);
            }
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(uriJointIgnoreInterceptInMarketScheme);
            intent.addFlags(268435456);
            intent.putExtra("open_url", str);
            intent.putExtra("start_only_for_android", true);
            if (DownloadSettingUtils.enableBpeaCert(0L)) {
                GlobalInfo.getDownloadBpeaCertFactory().startActivityByBpea(context, intent, 1);
                return true;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
            return true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.dow1.ut.InnerOpenAppUtils", "tryOpenByQuickAppUrl", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return false;
        }
    }

    public static OpenAppResult tryOpenByUrl(Context context, String str) throws JSONException {
        if (TextUtils.isEmpty(str)) {
            return new OpenAppResult(2, 21);
        }
        if (context == null) {
            context = GlobalInfo.getContext();
        }
        Uri uriJointIgnoreInterceptInMarketScheme = Uri.parse(str);
        if (com.ss.android.downloadlib.applink.MarketUriUtils.isMarketUri(uriJointIgnoreInterceptInMarketScheme)) {
            uriJointIgnoreInterceptInMarketScheme = jointIgnoreInterceptInMarketScheme(Uri.parse(str));
        }
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(uriJointIgnoreInterceptInMarketScheme);
        intent.addFlags(268435456);
        intent.putExtra("open_url", str);
        intent.putExtra("start_only_for_android", true);
        intent.addFlags(67108864);
        if (DownloadSettingUtils.checkSpecialAppLinkOpenUrlScheme(uriJointIgnoreInterceptInMarketScheme.getScheme()) && DownloadSettingUtils.checkSpecialAppLinkOptOpen(null)) {
            JSONObject jSONObject = new JSONObject();
            ToolUtils.safePut(jSONObject, "taobao_applink_opt_scene", 8);
            DownloadInsideHelper.upgradeSpecialApplinkIntent(intent, (NativeDownloadModel) null, jSONObject);
        }
        if (ToolUtils.isInstalledApp(context, intent)) {
            try {
                if (DownloadSettingUtils.enableBpeaCert(0L)) {
                    GlobalInfo.getDownloadBpeaCertFactory().startActivityByBpea(context, intent, 1);
                } else {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
                }
                return new OpenAppResult(1);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.dow1.ut.InnerOpenAppUtils", "tryOpenByUrl", "java/lang/Exception", ProfileManager.VERSION);
                return new OpenAppResult(2);
            }
        }
        return new OpenAppResult(2, 24);
    }
}
