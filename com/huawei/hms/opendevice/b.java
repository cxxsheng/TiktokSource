package com.huawei.hms.opendevice;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.huawei.agconnect.config.AGConnectServicesConfig;
import com.huawei.hms.aaid.entity.DeleteTokenReq;
import com.huawei.hms.aaid.entity.TokenReq;
import com.huawei.hms.aaid.utils.PushPreferences;
import com.huawei.hms.support.log.HMSLog;
import com.huawei.hms.utils.Util;
import java.util.UUID;

/* loaded from: classes3.dex */
public class b {
    public static String d(Context context) {
        return AGConnectServicesConfig.fromContext(context).getString("client/project_id");
    }

    public static String a(Context context) {
        PushPreferences pushPreferences = new PushPreferences(context, "aaid");
        if (pushPreferences.containsKey("aaid")) {
            return pushPreferences.getString("aaid");
        }
        return null;
    }

    public static DeleteTokenReq b(Context context) {
        return a(context, null, null, null, null);
    }

    public static synchronized String c(Context context) {
        String string;
        PushPreferences pushPreferences = new PushPreferences(context, "aaid");
        if (pushPreferences.containsKey("aaid")) {
            string = pushPreferences.getString("aaid");
        } else {
            string = UUID.randomUUID().toString();
            pushPreferences.saveString("aaid", string);
            pushPreferences.saveLong("creationTime", Long.valueOf(System.currentTimeMillis()));
        }
        return string;
    }

    public static boolean e(Context context) {
        Bundle bundle;
        try {
            ApplicationInfo applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo(context.getPackageManager(), context.getPackageName(), 128);
            if (applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo != null && (bundle = applicationInfoCom_ss_android_ugc_aweme_lancet_PackageManagerLancet_getApplicationInfo.metaData) != null) {
                if (!TextUtils.isEmpty(bundle.getString("com.huawei.hms.client.service.name:base"))) {
                    return true;
                }
            }
            return false;
        } catch (PackageManager.NameNotFoundException unused) {
            HMSLog.e("HmsInstanceId", "isIntegratedBaseSdk failed.");
            return true;
        }
    }

    public static DeleteTokenReq a(Context context, String str) {
        return a(context, null, null, str, null);
    }

    public static TokenReq b(Context context, String str) {
        return b(context, null, null, str, null);
    }

    public static DeleteTokenReq a(Context context, String str, String str2) {
        return a(context, str, null, null, str2);
    }

    public static TokenReq b(Context context, String str, String str2) {
        return b(context, str, null, null, str2);
    }

    public static DeleteTokenReq a(Context context, String str, String str2, String str3, String str4) {
        DeleteTokenReq deleteTokenReq = new DeleteTokenReq();
        deleteTokenReq.setAppId(str);
        deleteTokenReq.setScope(str4);
        deleteTokenReq.setProjectId(str2);
        deleteTokenReq.setPkgName(context.getPackageName());
        deleteTokenReq.setSubjectId(str3);
        if (TextUtils.isEmpty(str)) {
            deleteTokenReq.setAppId(Util.getAppId(context));
        }
        if (TextUtils.isEmpty(str4)) {
            deleteTokenReq.setScope("HCM");
        }
        if (TextUtils.isEmpty(str2)) {
            deleteTokenReq.setProjectId(d(context));
        }
        return deleteTokenReq;
    }

    public static TokenReq b(Context context, String str, String str2, String str3, String str4) {
        TokenReq tokenReq = new TokenReq();
        tokenReq.setPackageName(context.getPackageName());
        tokenReq.setAppId(str);
        tokenReq.setScope(str4);
        tokenReq.setProjectId(str2);
        tokenReq.setSubjectId(str3);
        tokenReq.setMultiSender(false);
        if (TextUtils.isEmpty(str)) {
            tokenReq.setAppId(Util.getAppId(context));
        }
        if (TextUtils.isEmpty(str2)) {
            tokenReq.setProjectId(d(context));
        }
        if (TextUtils.isEmpty(str4)) {
            tokenReq.setScope("HCM");
        }
        i iVarA = i.a(context);
        if (!iVarA.getBoolean("hasRequestAgreement")) {
            tokenReq.setFirstTime(true);
            iVarA.saveBoolean("hasRequestAgreement", true);
            return tokenReq;
        }
        tokenReq.setFirstTime(false);
        return tokenReq;
    }
}
