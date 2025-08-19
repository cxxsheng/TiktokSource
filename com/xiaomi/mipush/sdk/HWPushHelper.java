package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class HWPushHelper {
    public static boolean a;

    public static boolean needConnect() {
        return a;
    }

    public static void convertMessage(Intent intent) {
        f.a(intent);
    }

    public static void setNeedConnect(boolean z) {
        a = z;
    }

    public static boolean hasNetwork(Context context) {
        return f.m1170a(context);
    }

    public static boolean isUserOpenHmsPush(Context context) {
        return MiPushClient.getOpenHmsPush(context);
    }

    public static void registerHuaWeiAssemblePush(Context context) {
        AbstractPushManager abstractPushManagerA = e.a(context).a(d.ASSEMBLE_PUSH_HUAWEI);
        if (abstractPushManagerA != null) {
            abstractPushManagerA.register();
        }
    }

    public static synchronized void setConnectTime(Context context) {
        KevaSpAopHook.getSharedPreferences(context, "mipush_extra", 0).edit().putLong("last_connect_time", System.currentTimeMillis()).commit();
    }

    public static synchronized void setGetTokenTime(Context context) {
        KevaSpAopHook.getSharedPreferences(context, "mipush_extra", 0).edit().putLong("last_get_token_time", System.currentTimeMillis()).commit();
    }

    public static boolean isHmsTokenSynced(Context context) {
        String strA = f.a(context, d.ASSEMBLE_PUSH_HUAWEI, false);
        String strA2 = p.a(context).a(v.UPLOAD_HUAWEI_TOKEN);
        if (TextUtils.isEmpty(strA) || TextUtils.isEmpty(strA2) || !"synced".equals(strA2)) {
            return false;
        }
        return true;
    }

    public static synchronized boolean shouldGetToken(Context context) {
        boolean z;
        z = false;
        if (Math.abs(System.currentTimeMillis() - KevaSpAopHook.getSharedPreferences(context, "mipush_extra", 0).getLong("last_get_token_time", -1L)) > 172800000) {
            z = true;
        }
        return z;
    }

    public static synchronized boolean shouldTryConnect(Context context) {
        boolean z;
        z = false;
        if (Math.abs(System.currentTimeMillis() - KevaSpAopHook.getSharedPreferences(context, "mipush_extra", 0).getLong("last_connect_time", -1L)) > 5000) {
            z = true;
        }
        return z;
    }

    public static void reportError(String str, int i) {
        f.a(str, i);
    }

    public static void uploadToken(Context context, String str) {
        f.m1169a(context, d.ASSEMBLE_PUSH_HUAWEI, str);
    }

    public static void notifyHmsPassThoughMessageArrived(Context context, String str) {
        String string = "";
        try {
            if (!TextUtils.isEmpty(str)) {
                JSONObject jSONObject = new JSONObject(str);
                if (jSONObject.has(MiPushMessage.KEY_CONTENT)) {
                    string = JSONObjectProtectorUtils.getString(jSONObject, MiPushMessage.KEY_CONTENT);
                }
            }
        } catch (Exception e) {
            com.xiaomi.channel.commonutils.logger.b.d(e.toString());
        }
        PushMessageReceiver pushMessageReceiverA = f.a(context);
        if (pushMessageReceiverA != null) {
            pushMessageReceiverA.onReceivePassThroughMessage(context, f.a(string));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0027, code lost:
    
        r1 = com.bytedance.mt.protector.impl.JSONObjectProtectorUtils.getString(r2, "pushMsg");
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void notifyHmsNotificationMessageClicked(android.content.Context r6, java.lang.String r7) {
        /*
            java.lang.String r5 = "pushMsg"
            boolean r0 = android.text.TextUtils.isEmpty(r7)
            java.lang.String r1 = ""
            if (r0 != 0) goto L37
            org.json.JSONArray r4 = new org.json.JSONArray     // Catch: java.lang.Exception -> L2f
            r4.<init>(r7)     // Catch: java.lang.Exception -> L2f
            int r0 = r4.length()     // Catch: java.lang.Exception -> L2f
            if (r0 <= 0) goto L37
            r3 = 0
        L17:
            int r0 = r4.length()     // Catch: java.lang.Exception -> L2f
            if (r3 >= r0) goto L37
            org.json.JSONObject r2 = com.bytedance.mt.protector.impl.JSONArrayProtectorUtils.getJSONObject(r4, r3)     // Catch: java.lang.Exception -> L2f
            boolean r0 = r2.has(r5)     // Catch: java.lang.Exception -> L2f
            if (r0 == 0) goto L2c
            java.lang.String r1 = com.bytedance.mt.protector.impl.JSONObjectProtectorUtils.getString(r2, r5)     // Catch: java.lang.Exception -> L2f
            goto L37
        L2c:
            int r3 = r3 + 1
            goto L17
        L2f:
            r0 = move-exception
            java.lang.String r0 = r0.toString()
            com.xiaomi.channel.commonutils.logger.b.d(r0)
        L37:
            com.xiaomi.mipush.sdk.PushMessageReceiver r3 = com.xiaomi.mipush.sdk.f.a(r6)
            if (r3 == 0) goto L51
            com.xiaomi.mipush.sdk.MiPushMessage r2 = com.xiaomi.mipush.sdk.f.a(r1)
            java.util.Map r1 = r2.getExtra()
            java.lang.String r0 = "notify_effect"
            boolean r0 = r1.containsKey(r0)
            if (r0 == 0) goto L4e
            return
        L4e:
            r3.onNotificationMessageClicked(r6, r2)
        L51:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.mipush.sdk.HWPushHelper.notifyHmsNotificationMessageClicked(android.content.Context, java.lang.String):void");
    }
}
