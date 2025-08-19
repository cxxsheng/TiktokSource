package com.vivo.push.util;

import android.content.Context;
import android.text.TextUtils;
import com.xiaomi.mipush.sdk.Constants;

/* loaded from: classes43.dex */
public final class y extends c {
    public Context b;

    public final String c() {
        String string;
        Context context = this.b;
        String packageName = context.getPackageName();
        Object objA = ag.a(context, packageName, "com.vivo.push.app_id");
        if (objA != null) {
            string = objA.toString();
        } else {
            Object objA2 = ag.a(context, packageName, Constants.APP_ID);
            if (objA2 == null) {
                string = "";
            } else {
                string = objA2.toString();
            }
        }
        if (TextUtils.isEmpty(string)) {
            return b("APP_APPID", "");
        }
        return string;
    }

    public final String d() {
        String string;
        Context context = this.b;
        String packageName = context.getPackageName();
        Object objA = ag.a(context, packageName, "com.vivo.push.api_key");
        if (objA != null) {
            string = objA.toString();
        } else {
            Object objA2 = ag.a(context, packageName, "api_key");
            if (objA2 == null) {
                string = "";
            } else {
                string = objA2.toString();
            }
        }
        if (TextUtils.isEmpty(string)) {
            return b("APP_APIKEY", "");
        }
        return string;
    }

    public y(Context context) {
        if (context != null) {
            this.b = context;
            a(context);
        }
    }

    private synchronized void a(Context context) {
        a(context, "com.vivo.push_preferences.appconfig_v1");
    }
}
