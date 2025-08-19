package com.xiaomi.push.service;

import android.content.Context;
import android.util.Log;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.push.ge;
import com.xiaomi.push.go;
import com.xiaomi.push.hd;
import com.xiaomi.push.ho;
import com.xiaomi.push.service.XMPushService;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes3.dex */
public class bd implements XMPushService.n {
    public static Context a;

    /* renamed from: a, reason: collision with other field name */
    public static final boolean f1073a = Log.isLoggable("UNDatas", 3);

    /* renamed from: a, reason: collision with other field name */
    public static final Map<Integer, Map<String, List<String>>> f1072a = new HashMap();

    @Override // com.xiaomi.push.service.XMPushService.n
    /* renamed from: a */
    public void mo1523a() {
        Map<Integer, Map<String, List<String>>> map = f1072a;
        if (map.size() > 0) {
            synchronized (map) {
                b();
            }
        }
    }

    public static void b() {
        HashMap map = new HashMap();
        map.putAll(f1072a);
        if (map.size() > 0) {
            for (Object obj : map.keySet()) {
                Map map2 = (Map) map.get(obj);
                if (map2 != null && map2.size() > 0) {
                    StringBuilder sb = new StringBuilder();
                    for (String str : map2.keySet()) {
                        sb.append(str);
                        sb.append(Constants.COLON_SEPARATOR);
                        List list = (List) map2.get(str);
                        if (!com.xiaomi.push.r.a(list)) {
                            for (int i = 0; i < list.size(); i++) {
                                if (i != 0) {
                                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                                }
                                sb.append((String) list.get(i));
                            }
                        }
                        sb.append(";");
                    }
                    hd hdVarA = a(null, aj.a(), go.NotificationRemoved.f630a, null);
                    hdVarA.a("removed_reason", String.valueOf(obj));
                    hdVarA.a("all_delete_msgId_appId", sb.toString());
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("UNDatas upload all removed messages reason: ");
                    sb2.append(obj);
                    sb2.append(" allIds: ");
                    sb2.append(sb.toString());
                    com.xiaomi.channel.commonutils.logger.b.b(StringBuilderCache.release(sb2));
                    a(a, hdVarA);
                }
                f1072a.remove(obj);
            }
        }
    }

    public bd(Context context) {
        a = context;
    }

    public static void a(Context context, final hd hdVar) {
        if (f1073a) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("UNDatas upload message notification:");
            sb.append(hdVar);
            com.xiaomi.channel.commonutils.logger.b.b(StringBuilderCache.release(sb));
        }
        com.xiaomi.push.ad.a(context).a(new Runnable() { // from class: com.xiaomi.push.service.bd.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public void run() {
                byte[] bArrA = ho.a(w.a(hdVar.d(), hdVar.b(), hdVar, ge.Notification));
                if (bd.a instanceof XMPushService) {
                    ((XMPushService) bd.a).a(hdVar.d(), bArrA, true);
                } else {
                    com.xiaomi.channel.commonutils.logger.b.m1119a("UNDatas UploadNotificationDatas failed because not xmsf");
                }
            }
        });
    }

    public static hd a(String str, String str2, String str3, String str4) {
        hd hdVar = new hd();
        if (str3 != null) {
            hdVar.c(str3);
        }
        if (str != null) {
            hdVar.b(str);
        }
        if (str2 != null) {
            hdVar.a(str2);
        }
        if (str4 != null) {
            hdVar.d(str4);
        }
        hdVar.a(false);
        return hdVar;
    }
}
