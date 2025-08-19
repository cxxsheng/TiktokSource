package com.vivo.push.util;

import O.O;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.vivo.push.model.InsideNotificationItem;
import com.vivo.push.model.NotifyArriveCallbackByUser;
import java.security.PublicKey;
import java.util.HashMap;

/* loaded from: classes43.dex */
public abstract class b {
    public String a;
    public long b;
    public Context c;
    public NotifyArriveCallbackByUser d;

    public static String com_vivo_push_util_b_1935353046_android_content_ComponentName_getPackageName(ComponentName componentName) {
        if (HeliosOptimize.shouldSkip(101322, componentName)) {
            return componentName.getPackageName();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101322, componentName, objArr)) {
            return componentName.getPackageName();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(1935353046);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(101322, "android/content/ComponentName", "getPackageName", componentName, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(101322, "android/content/ComponentName", "getPackageName", componentName, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String packageName = componentName.getPackageName();
        heliosApiHook.postInvoke(101322, "android/content/ComponentName", "getPackageName", componentName, objArr, packageName, extraInfo, true);
        return packageName;
    }

    public abstract int a();

    public abstract PendingIntent a(Context context, Intent intent);

    public abstract Intent a(Context context, InsideNotificationItem insideNotificationItem, NotifyArriveCallbackByUser notifyArriveCallbackByUser);

    public final long b() {
        return this.b;
    }

    public static void a(Intent intent, Context context) {
        String strA;
        try {
            String strA2 = com.vivo.push.f.b.a().a(context).a("com.vivo.pushservice");
            PublicKey publicKeyA = com.vivo.push.f.b.a().a(context).a();
            if (TextUtils.isEmpty(strA2)) {
                strA2 = "com.vivo.pushservice";
            }
            intent.putExtra("security_avoid_pull_rsa", strA2);
            if (publicKeyA == null) {
                strA = "com.vivo.pushservice";
            } else {
                strA = aa.a(publicKeyA);
            }
            intent.putExtra("security_avoid_rsa_public_key", strA);
        } catch (Exception e) {
            t.a("BaseNotifyClickIntentParam", O.C("pushNotificationBySystem encrypt ：", e.getMessage()));
            intent.putExtra("security_avoid_pull_rsa", "com.vivo.pushservice");
            intent.putExtra("security_avoid_rsa_public_key", "com.vivo.pushservice");
        }
    }

    public final Intent a(Context context, String str, long j, InsideNotificationItem insideNotificationItem, NotifyArriveCallbackByUser notifyArriveCallbackByUser) {
        this.b = j;
        this.a = str;
        this.c = context;
        this.d = notifyArriveCallbackByUser;
        Intent intentA = a(context, insideNotificationItem, notifyArriveCallbackByUser);
        int iA = a();
        if (iA > 0) {
            HashMap map = new HashMap();
            map.put("messageID", String.valueOf(this.b));
            String strA = com.vivo.push.restructure.a.a().e().a();
            if (!TextUtils.isEmpty(strA)) {
                map.put("remoteAppId", strA);
            }
            map.put("ap", this.a);
            map.put("clientsdkver", String.valueOf(ag.c(this.c, this.a)));
            f.a(iA, (HashMap<String, String>) map);
            return null;
        }
        return intentA;
    }

    public static Intent a(Context context, String str, long j, Intent intent, InsideNotificationItem insideNotificationItem) {
        Intent intent2 = new Intent("com.vivo.pushservice.action.RECEIVE");
        intent2.setPackage(context.getPackageName());
        intent2.setClassName(context.getPackageName(), "com.vivo.push.sdk.service.CommandService");
        intent2.putExtra("command_type", "reflect_receiver");
        intent2.putExtras(intent.getExtras());
        a(intent2, context);
        com.vivo.push.b.p pVar = new com.vivo.push.b.p(str, j, insideNotificationItem);
        pVar.b(intent.getAction());
        if (intent.getComponent() != null) {
            pVar.c(com_vivo_push_util_b_1935353046_android_content_ComponentName_getPackageName(intent.getComponent()));
            pVar.d(intent.getComponent().getClassName());
        }
        if (intent.getData() != null) {
            pVar.a(intent.getData());
        }
        pVar.b(intent2);
        return intent2;
    }
}
