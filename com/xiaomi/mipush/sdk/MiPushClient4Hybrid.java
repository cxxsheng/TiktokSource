package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.xiaomi.mipush.sdk.b;
import com.xiaomi.push.BuildConfig;
import com.xiaomi.push.ba;
import com.xiaomi.push.ec;
import com.xiaomi.push.g;
import com.xiaomi.push.ge;
import com.xiaomi.push.go;
import com.xiaomi.push.gr;
import com.xiaomi.push.gs;
import com.xiaomi.push.gu;
import com.xiaomi.push.hd;
import com.xiaomi.push.he;
import com.xiaomi.push.hf;
import com.xiaomi.push.hk;
import com.xiaomi.push.hl;
import com.xiaomi.push.ho;
import com.xiaomi.push.service.aj;
import com.xiaomi.push.service.au;
import com.xiaomi.push.service.x;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;

/* loaded from: classes3.dex */
public class MiPushClient4Hybrid {
    public static MiPushCallback sCallback;
    public static Map<String, b.a> dataMap = new HashMap();
    public static Map<String, Long> sRegisterTimeMap = new HashMap();

    public static class MiPushCallback {
        public void onCommandResult(String str, MiPushCommandMessage miPushCommandMessage) {
        }

        public void onReceiveRegisterResult(String str, MiPushCommandMessage miPushCommandMessage) {
        }

        public void onReceiveUnregisterResult(String str, MiPushCommandMessage miPushCommandMessage) {
        }
    }

    public static void setCallback(MiPushCallback miPushCallback) {
        sCallback = miPushCallback;
    }

    public static void reportMessageClicked(Context context, MiPushMessage miPushMessage) {
        MiPushClient.reportMessageClicked(context, miPushMessage);
    }

    public static void uploadClearMessageData(Context context, LinkedList<? extends Object> linkedList) {
        x.a(context, linkedList);
    }

    public static boolean isRegistered(Context context, String str) {
        if (b.m1147a(context).a(str) != null) {
            return true;
        }
        return false;
    }

    public static void onReceiveUnregisterResult(Context context, hl hlVar) {
        MiPushCommandMessage miPushCommandMessageGenerateCommandMessage = PushMessageHelper.generateCommandMessage(ec.COMMAND_UNREGISTER.f457a, null, hlVar.f891a, hlVar.f899d, null, null);
        String strA = hlVar.a();
        MiPushCallback miPushCallback = sCallback;
        if (miPushCallback != null) {
            miPushCallback.onReceiveUnregisterResult(strA, miPushCommandMessageGenerateCommandMessage);
        }
    }

    public static void addPullNotificationTime(Context context, String str) {
        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(context, "mipush_extra", 0);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("last_pull_notification_");
        sb.append(str);
        sharedPreferences.edit().putLong(StringBuilderCache.release(sb), System.currentTimeMillis()).commit();
    }

    public static short getDeviceStatus(MiPushMessage miPushMessage, boolean z) {
        String str;
        int iA;
        if (miPushMessage.getExtra() == null) {
            str = "";
        } else {
            str = miPushMessage.getExtra().get(Constants.EXTRA_KEY_HYBRID_DEVICE_STATUS);
        }
        if (!TextUtils.isEmpty(str)) {
            iA = Integer.valueOf(str).intValue();
        } else {
            iA = 0;
        }
        if (!z) {
            iA = (iA & (-4)) + g.b.NOT_ALLOWED.a();
        }
        return (short) iA;
    }

    public static void removeDuplicateCache(Context context, MiPushMessage miPushMessage) {
        String messageId;
        if (miPushMessage.getExtra() != null) {
            messageId = miPushMessage.getExtra().get("jobkey");
        } else {
            messageId = null;
        }
        if (TextUtils.isEmpty(messageId)) {
            messageId = miPushMessage.getMessageId();
        }
        t.a(context, messageId);
    }

    public static boolean shouldPullNotification(Context context, String str) {
        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(context, "mipush_extra", 0);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("last_pull_notification_");
        sb.append(str);
        if (Math.abs(System.currentTimeMillis() - sharedPreferences.getLong(StringBuilderCache.release(sb), -1L)) <= Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL) {
            return false;
        }
        return true;
    }

    public static void onReceiveRegisterResult(Context context, hf hfVar) {
        ArrayList arrayList;
        b.a aVar;
        String strC = hfVar.c();
        if (hfVar.a() == 0 && (aVar = dataMap.get(strC)) != null) {
            aVar.a(hfVar.f825e, hfVar.f826f);
            b.m1147a(context).a(strC, aVar);
        }
        if (!TextUtils.isEmpty(hfVar.f825e)) {
            arrayList = new ArrayList();
            arrayList.add(hfVar.f825e);
        } else {
            arrayList = null;
        }
        MiPushCommandMessage miPushCommandMessageGenerateCommandMessage = PushMessageHelper.generateCommandMessage(ec.COMMAND_REGISTER.f457a, arrayList, hfVar.f813a, hfVar.f824d, null, null);
        MiPushCallback miPushCallback = sCallback;
        if (miPushCallback != null) {
            miPushCallback.onReceiveRegisterResult(strC, miPushCommandMessageGenerateCommandMessage);
        }
    }

    public static void unregisterPush(Context context, String str) {
        sRegisterTimeMap.remove(str);
        b.a aVarA = b.m1147a(context).a(str);
        if (aVarA == null) {
            return;
        }
        hk hkVar = new hk();
        hkVar.a(aj.a());
        hkVar.d(str);
        hkVar.b(aVarA.f147a);
        hkVar.c(aVarA.c);
        hkVar.e(aVarA.b);
        hd hdVar = new hd();
        hdVar.c(go.HybridUnregister.f630a);
        hdVar.b(b.m1147a(context).m1148a());
        hdVar.d(context.getPackageName());
        hdVar.a(ho.a(hkVar));
        hdVar.a(aj.a());
        u.a(context).a((u) hdVar, ge.Notification, (gr) null);
        b.m1147a(context).b(str);
    }

    public static void reportMessageArrived(Context context, MiPushMessage miPushMessage, boolean z) {
        if (miPushMessage != null && miPushMessage.getExtra() != null) {
            try {
                gu guVar = new gu();
                guVar.b(b.m1147a(context).m1148a());
                guVar.a(miPushMessage.getMessageId());
                guVar.a(Long.valueOf(miPushMessage.getExtra().get(Constants.EXTRA_KEY_HYBRID_MESSAGE_TS)).longValue());
                guVar.a(getDeviceStatus(miPushMessage, z));
                if (!TextUtils.isEmpty(miPushMessage.getTopic())) {
                    guVar.c(miPushMessage.getTopic());
                }
                gr grVarGenerateMessage = PushMessageHelper.generateMessage(miPushMessage);
                au.a(grVarGenerateMessage);
                u.a(context).a((u) guVar, ge.AckMessage, false, grVarGenerateMessage);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("MiPushClient4Hybrid ack mina message, messageId is ");
                sb.append(miPushMessage.getMessageId());
                com.xiaomi.channel.commonutils.logger.b.b(StringBuilderCache.release(sb));
            } finally {
                try {
                    return;
                } finally {
                }
            }
            return;
        }
        com.xiaomi.channel.commonutils.logger.b.m1119a("do not ack message, message is null");
    }

    public static void registerPush(Context context, String str, String str2, String str3) {
        long jLongValue;
        if (b.m1147a(context).m1152a(str2, str3, str)) {
            ArrayList arrayList = new ArrayList();
            b.a aVarA = b.m1147a(context).a(str);
            if (aVarA != null) {
                arrayList.add(aVarA.c);
                MiPushCommandMessage miPushCommandMessageGenerateCommandMessage = PushMessageHelper.generateCommandMessage(ec.COMMAND_REGISTER.f457a, arrayList, 0L, null, null, null);
                MiPushCallback miPushCallback = sCallback;
                if (miPushCallback != null) {
                    miPushCallback.onReceiveRegisterResult(str, miPushCommandMessageGenerateCommandMessage);
                }
            }
            if (shouldPullNotification(context, str)) {
                hd hdVar = new hd();
                hdVar.b(str2);
                hdVar.c(go.PullOfflineMessage.f630a);
                hdVar.a(aj.a());
                hdVar.a(false);
                u.a(context).a(hdVar, ge.Notification, false, true, null, false, str, str2);
                com.xiaomi.channel.commonutils.logger.b.b("MiPushClient4Hybrid pull offline pass through message");
                addPullNotificationTime(context, str);
                return;
            }
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (sRegisterTimeMap.get(str) != null) {
            jLongValue = sRegisterTimeMap.get(str).longValue();
        } else {
            jLongValue = 0;
        }
        if (Math.abs(jCurrentTimeMillis - jLongValue) < 5000) {
            com.xiaomi.channel.commonutils.logger.b.m1119a("MiPushClient4Hybrid  Could not send register message within 5s repeatedly.");
            return;
        }
        sRegisterTimeMap.put(str, Long.valueOf(jCurrentTimeMillis));
        String strA = ba.a(6);
        b.a aVar = new b.a(context);
        aVar.c(str2, str3, strA);
        dataMap.put(str, aVar);
        he heVar = new he();
        heVar.a(aj.a());
        heVar.b(str2);
        heVar.e(str3);
        heVar.d(str);
        heVar.f(strA);
        heVar.c(com.xiaomi.push.g.m1527a(context, context.getPackageName()));
        heVar.b(com.xiaomi.push.g.a(context, context.getPackageName()));
        heVar.h(BuildConfig.VERSION_NAME);
        heVar.a(BuildConfig.VERSION_CODE);
        heVar.a(gs.Init);
        if (!com.xiaomi.push.j.m1708d()) {
            String strD = com.xiaomi.push.i.d(context);
            if (!TextUtils.isEmpty(strD)) {
                heVar.i(ba.a(strD));
            }
        }
        int iA = com.xiaomi.push.i.a();
        if (iA >= 0) {
            heVar.c(iA);
        }
        hd hdVar2 = new hd();
        hdVar2.c(go.HybridRegister.f630a);
        hdVar2.b(b.m1147a(context).m1148a());
        hdVar2.d(context.getPackageName());
        hdVar2.a(ho.a(heVar));
        hdVar2.a(aj.a());
        u.a(context).a((u) hdVar2, ge.Notification, (gr) null);
    }
}
