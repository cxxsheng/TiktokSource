package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Base64;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.xiaomi.push.ge;
import com.xiaomi.push.ha;
import com.xiaomi.push.hh;
import com.xiaomi.push.ho;
import com.xiaomi.push.service.an;
import com.xiaomi.push.service.x;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes3.dex */
public class FCMPushHelper {
    public static void reportFCMMessageDelete() {
        MiTinyDataClient.upload(f.c(d.ASSEMBLE_PUSH_FCM), "fcm", 1L, "some fcm messages was deleted ");
    }

    public static void convertMessage(Intent intent) {
        f.a(intent);
    }

    public static void clearToken(Context context) {
        f.m1168a(context, d.ASSEMBLE_PUSH_FCM);
    }

    public static boolean b(Context context) {
        return KevaSpAopHook.getSharedPreferences(context, "mipush_extra", 0).getBoolean("is_xmsf_sup_decrypt", false);
    }

    /* renamed from: a, reason: collision with other method in class */
    public static boolean m1139a(Context context) {
        if (com.xiaomi.push.j.b(context) >= 50002000 && b(context)) {
            return true;
        }
        return false;
    }

    public static boolean isFCMSwitchOpen(Context context) {
        if (f.m1171a(context, d.ASSEMBLE_PUSH_FCM) && MiPushClient.getOpenFCMPush(context)) {
            return true;
        }
        return false;
    }

    public static Map<String, String> a(Context context) {
        HashMap map = new HashMap();
        map.put("actionType", String.valueOf(ge.AckMessage.a()));
        map.put("deviceStatus", String.valueOf((int) ho.a(context, context.getPackageName())));
        map.put("mat", Long.toString(System.currentTimeMillis()));
        return map;
    }

    public static void persistIfXmsfSupDecrypt(Context context) {
        boolean z = false;
        SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(context, "mipush_extra", 0).edit();
        if (com.xiaomi.push.j.b(context) >= 50002000) {
            z = true;
        }
        editorEdit.putBoolean("is_xmsf_sup_decrypt", z).apply();
    }

    public static void uploadToken(Context context, String str) {
        f.m1169a(context, d.ASSEMBLE_PUSH_FCM, str);
    }

    public static void notifyFCMNotificationCome(Context context, Map<String, String> map) {
        PushMessageReceiver pushMessageReceiverA;
        String str = map.get("pushMsg");
        if (!TextUtils.isEmpty(str) && (pushMessageReceiverA = f.a(context)) != null) {
            pushMessageReceiverA.onNotificationMessageArrived(context, f.a(str));
        }
    }

    public static void a(Context context, ha haVar) {
        try {
            MiPushMessage miPushMessageGenerateMessage = PushMessageHelper.generateMessage((hh) r.a(context, haVar), haVar.m1604a(), false);
            PushMessageReceiver pushMessageReceiverA = f.a(context);
            if (pushMessageReceiverA != null) {
                pushMessageReceiverA.onNotificationMessageArrived(context, miPushMessageGenerateMessage);
            }
        } catch (Throwable th) {
            com.xiaomi.channel.commonutils.logger.b.a("fcm broadcast notification come error ", th);
        }
    }

    public static Map<String, String> notifyFCMPassThoughMessageCome(Context context, Map<String, String> map) {
        PushMessageReceiver pushMessageReceiverA;
        String str = map.get("pushMsg");
        if (!TextUtils.isEmpty(str) && (pushMessageReceiverA = f.a(context)) != null) {
            pushMessageReceiverA.onReceivePassThroughMessage(context, f.a(str));
        }
        String str2 = map.get("mipushContainer");
        if (!TextUtils.isEmpty(str2)) {
            try {
                byte[] bArrDecode = Base64.decode(str2, 2);
                a(context, com.xiaomi.push.service.u.a(bArrDecode));
                a(context, bArrDecode);
            } catch (Throwable th) {
                com.xiaomi.channel.commonutils.logger.b.a("fcm notify notification error ", th);
            }
            return a(context);
        }
        return new HashMap();
    }

    public static void a(Context context, byte[] bArr) {
        boolean zM1193a = u.a(context).m1193a();
        boolean z = !"com.xiaomi.xmsf".equals(context.getPackageName());
        boolean zM1139a = m1139a(context);
        if (zM1193a && z && zM1139a) {
            bArr = com.xiaomi.push.service.l.a(bArr, b.m1147a(context).d());
            if (bArr == null) {
                com.xiaomi.channel.commonutils.logger.b.m1119a("fcm message encrypt failed");
            } else {
                String strEncodeToString = Base64.encodeToString(bArr, 2);
                if (TextUtils.isEmpty(strEncodeToString)) {
                    com.xiaomi.channel.commonutils.logger.b.m1119a("fcm message buf base64 encode failed");
                } else {
                    Intent intent = new Intent(an.n);
                    intent.setPackage("com.xiaomi.xmsf");
                    intent.setClassName("com.xiaomi.xmsf", "com.xiaomi.push.service.XMPushService");
                    intent.putExtra("ext_fcm_container_buffer", strEncodeToString);
                    intent.putExtra("mipush_app_package", context.getPackageName());
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_startService(context, intent);
                    com.xiaomi.channel.commonutils.logger.b.m1119a("fcm message reroute to xmsf");
                    return;
                }
            }
        } else {
            com.xiaomi.channel.commonutils.logger.b.m1119a(String.format("xmsf can not receive fcm msg - shouldUseMIUIPush=%s;isNotXmsf=%s;xmsfSupport=%s", Boolean.valueOf(zM1193a), Boolean.valueOf(z), Boolean.valueOf(zM1139a)));
        }
        com.xiaomi.channel.commonutils.logger.b.b("fcm message post local");
        x.m1832a(context, com.xiaomi.push.service.u.a(bArr), bArr);
    }
}
