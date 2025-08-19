package com.sina.weibo.sdk;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.content.pm.ServiceInfo;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.sina.weibo.sdk.auth.WbAppInfo;
import com.sina.weibo.sdk.utils.LogUtil;
import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class WeiboAppManager {
    public static final String TAG = WeiboAppManager.class.getName();
    public static WeiboAppManager sInstance;
    public Context mContext;
    public WbAppInfo wbAppInfo;

    public synchronized WbAppInfo getWbAppInfo() {
        return queryWbInfoInternal(this.mContext);
    }

    public boolean hasWbInstall() {
        Intent intent = new Intent("com.sina.weibo.action.sdkidentity");
        intent.addCategory("android.intent.category.DEFAULT");
        List<ResolveInfo> listQueryIntentServices = this.mContext.getPackageManager().queryIntentServices(intent, 0);
        if (listQueryIntentServices == null || listQueryIntentServices.isEmpty()) {
            return false;
        }
        return true;
    }

    public static WbAppInfo queryWbInfoInternal(Context context) {
        return queryWbInfoByAsset(context);
    }

    public WeiboAppManager(Context context) {
        this.mContext = context.getApplicationContext();
    }

    public static synchronized WeiboAppManager getInstance(Context context) {
        if (sInstance == null) {
            sInstance = new WeiboAppManager(context);
        }
        return sInstance;
    }

    public static WbAppInfo queryWbInfoByAsset(Context context) throws IOException {
        Intent intent = new Intent("com.sina.weibo.action.sdkidentity");
        intent.addCategory("android.intent.category.DEFAULT");
        List<ResolveInfo> listQueryIntentServices = context.getPackageManager().queryIntentServices(intent, 0);
        WbAppInfo wbAppInfo = null;
        if (listQueryIntentServices != null && !listQueryIntentServices.isEmpty()) {
            for (ResolveInfo resolveInfo : listQueryIntentServices) {
                ServiceInfo serviceInfo = resolveInfo.serviceInfo;
                if (serviceInfo != null && serviceInfo.applicationInfo != null && !TextUtils.isEmpty(serviceInfo.packageName)) {
                    String str = resolveInfo.serviceInfo.packageName;
                    WbAppInfo wbInfoByAsset = parseWbInfoByAsset(context, str);
                    if (wbInfoByAsset != null) {
                        wbAppInfo = wbInfoByAsset;
                    }
                    if ("com.sina.weibo".equals(str) || "com.sina.weibog3".equals(str)) {
                        break;
                    }
                }
            }
        }
        return wbAppInfo;
    }

    public static WbAppInfo parseWbInfoByAsset(Context context, String str) throws IOException {
        InputStream inputStreamOpen;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            byte[] bArr = new byte[4096];
            inputStreamOpen = context.createPackageContext(str, 2).getAssets().open("weibo_for_sdk.json");
            try {
                try {
                    StringBuilder sb = new StringBuilder();
                    while (true) {
                        int i = inputStreamOpen.read(bArr, 0, 4096);
                        if (i == -1) {
                            break;
                        }
                        sb.append(new String(bArr, 0, i));
                    }
                    if (!TextUtils.isEmpty(sb.toString())) {
                        ApiUtils.validateWeiboSign(context, str);
                    }
                    JSONObject jSONObject = new JSONObject(sb.toString());
                    int iOptInt = jSONObject.optInt("support_api", -1);
                    String strOptString = jSONObject.optString("authActivityName", null);
                    if (iOptInt != -1 && !TextUtils.isEmpty(strOptString)) {
                        WbAppInfo wbAppInfo = new WbAppInfo();
                        wbAppInfo.setPackageName(str);
                        wbAppInfo.setSupportVersion(iOptInt);
                        wbAppInfo.setAuthActivityName(strOptString);
                        try {
                            inputStreamOpen.close();
                            return wbAppInfo;
                        } catch (IOException e) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            return wbAppInfo;
                        }
                    }
                    try {
                        inputStreamOpen.close();
                        return null;
                    } catch (IOException e2) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                        return null;
                    }
                } catch (Exception e3) {
                    e = e3;
                    LogUtil.e(TAG, e.getMessage());
                    if (inputStreamOpen != null) {
                        try {
                            inputStreamOpen.close();
                            return null;
                        } catch (IOException e4) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e4);
                            return null;
                        }
                    }
                    return null;
                }
            } catch (Throwable th) {
                if (inputStreamOpen != null) {
                    try {
                        inputStreamOpen.close();
                        throw th;
                    } catch (IOException e5) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e5);
                        throw th;
                    }
                }
                throw th;
            }
        } catch (Exception e6) {
            e = e6;
            inputStreamOpen = null;
        } catch (Throwable th2) {
            throw th2;
        }
    }
}
