package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import java.util.Map;

/* loaded from: classes3.dex */
public class FTOSPushHelper {
    public static long a;

    /* renamed from: a, reason: collision with other field name */
    public static volatile boolean f125a;

    public static boolean getNeedRegister() {
        return f125a;
    }

    public static void setNeedRegister(boolean z) {
        f125a = z;
    }

    public static boolean hasNetwork(Context context) {
        return f.m1170a(context);
    }

    public static void a(Context context) {
        AbstractPushManager abstractPushManagerA = e.a(context).a(d.ASSEMBLE_PUSH_FTOS);
        if (abstractPushManagerA != null) {
            com.xiaomi.channel.commonutils.logger.b.m1119a("ASSEMBLE_PUSH :  register fun touch os when network change!");
            abstractPushManagerA.register();
        }
    }

    public static void doInNetworkChange(Context context) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (getNeedRegister()) {
            long j = a;
            if (j <= 0 || j + Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL <= jElapsedRealtime) {
                a = jElapsedRealtime;
                a(context);
            }
        }
    }

    public static void uploadToken(Context context, String str) {
        f.m1169a(context, d.ASSEMBLE_PUSH_FTOS, str);
    }

    public static void notifyFTOSNotificationClicked(Context context, Map<String, String> map) {
        PushMessageReceiver pushMessageReceiverA;
        if (map != null && map.containsKey("pushMsg")) {
            String str = map.get("pushMsg");
            if (!TextUtils.isEmpty(str) && (pushMessageReceiverA = f.a(context)) != null) {
                MiPushMessage miPushMessageA = f.a(str);
                if (miPushMessageA.getExtra().containsKey("notify_effect")) {
                    return;
                }
                pushMessageReceiverA.onNotificationMessageClicked(context, miPushMessageA);
            }
        }
    }
}
