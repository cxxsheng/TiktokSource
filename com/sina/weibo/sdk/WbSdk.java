package com.sina.weibo.sdk;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.text.TextUtils;
import com.sina.weibo.sdk.auth.AuthInfo;
import com.sina.weibo.sdk.auth.WbAppInfo;
import com.sina.weibo.sdk.network.intercept.CommonParamInterception;
import com.sina.weibo.sdk.sso.WeiboSsoManager;
import java.util.List;

/* loaded from: classes3.dex */
public class WbSdk {
    public static AuthInfo authInfo;
    public static boolean init;

    public static AuthInfo getAuthInfo() {
        checkInit();
        return authInfo;
    }

    public static void checkInit() {
        if (init) {
        } else {
            throw new RuntimeException("weibo sdk was not initall! please use: WbSdk.install() in your app Application or your main Activity. when you want to use weibo sdk function, make sure call WbSdk.install() before this function");
        }
    }

    public static boolean isWbInstall(Context context) {
        Intent intent = new Intent("com.sina.weibo.action.sdkidentity");
        intent.addCategory("android.intent.category.DEFAULT");
        List<ResolveInfo> listQueryIntentServices = context.getPackageManager().queryIntentServices(intent, 0);
        if (listQueryIntentServices == null || listQueryIntentServices.isEmpty()) {
            return false;
        }
        return true;
    }

    public static boolean supportMultiImage(Context context) {
        WbAppInfo wbAppInfo;
        if (!isWbInstall(context) || (wbAppInfo = WeiboAppManager.getInstance(context).getWbAppInfo()) == null || wbAppInfo.getSupportVersion() < 10772) {
            return false;
        }
        return true;
    }

    public static void install(Context context, AuthInfo authInfo2) {
        if (!init) {
            if (authInfo2 != null && !TextUtils.isEmpty(authInfo2.getAppKey()) && !TextUtils.isEmpty(authInfo2.getRedirectUrl())) {
                authInfo = authInfo2;
                CommonParamInterception.setAppKey(authInfo2.getAppKey());
                WeiboSsoManager.getInstance().init(context, authInfo2.getAppKey());
                init = true;
                return;
            }
            throw new RuntimeException("please set right app info (appKey,redirect");
        }
    }
}
