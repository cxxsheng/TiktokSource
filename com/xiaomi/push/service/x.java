package com.xiaomi.push.service;

import O.O;
import android.app.Notification;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Icon;
import android.net.Uri;
import android.os.Build;
import android.service.notification.StatusBarNotification;
import android.text.TextUtils;
import android.util.Pair;
import android.widget.RemoteViews;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushMessage;
import com.xiaomi.push.ad;
import com.xiaomi.push.ds;
import com.xiaomi.push.dt;
import com.xiaomi.push.du;
import com.xiaomi.push.dv;
import com.xiaomi.push.g;
import com.xiaomi.push.ge;
import com.xiaomi.push.gr;
import com.xiaomi.push.ha;
import com.xiaomi.push.service.ae;
import java.net.MalformedURLException;
import java.net.URISyntaxException;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class x {
    public static long a;

    /* renamed from: a, reason: collision with other field name */
    public static volatile ab f1123a;

    /* renamed from: a, reason: collision with other field name */
    public static final LinkedList<Pair<Integer, ha>> f1124a = new LinkedList<>();

    /* renamed from: a, reason: collision with other field name */
    public static ExecutorService f1125a = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newCachedThreadPool();

    public static class b {
        public long a;

        /* renamed from: a, reason: collision with other field name */
        public Notification f1130a;
    }

    public static class c {
        public long a;

        /* renamed from: a, reason: collision with other field name */
        public String f1131a;

        /* renamed from: a, reason: collision with other field name */
        public boolean f1132a;
    }

    /* renamed from: a, reason: collision with other method in class */
    public static boolean m1835a(Context context, String str, boolean z) {
        return com.xiaomi.push.j.m1702a() && !z && m1834a(context, str);
    }

    /* renamed from: a, reason: collision with other method in class */
    public static c m1832a(Context context, ha haVar, byte[] bArr) {
        int iC;
        Map<String, String> mapM1571a;
        int i;
        c cVar = new c();
        g.b bVarA = com.xiaomi.push.g.a(context, a(haVar), true);
        gr grVarM1604a = haVar.m1604a();
        if (grVarM1604a != null) {
            iC = grVarM1604a.c();
            mapM1571a = grVarM1604a.m1571a();
        } else {
            iC = 0;
            mapM1571a = null;
        }
        final int iB = com.xiaomi.push.r.b(a(haVar), iC);
        if (com.xiaomi.push.j.m1703a(context) && bVarA == g.b.NOT_ALLOWED) {
            if (grVarM1604a != null) {
                ds dsVarA = ds.a(context.getApplicationContext());
                String strB = haVar.b();
                String strB2 = b(haVar);
                String strM1570a = grVarM1604a.m1570a();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("10:");
                sb.append(a(haVar));
                dsVarA.a(strB, strB2, strM1570a, StringBuilderCache.release(sb));
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Do not notify because user block ");
            sb2.append(a(haVar));
            sb2.append("‘s notification");
            com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb2));
            return cVar;
        }
        if (!com.xiaomi.push.j.m1703a(context) || f1123a == null || !f1123a.m1749a(context, iB, a(haVar), mapM1571a)) {
            RemoteViews remoteViewsA = a(context, haVar, bArr);
            PendingIntent pendingIntentA = a(context, haVar, haVar.b(), bArr, iB);
            if (pendingIntentA == null) {
                if (grVarM1604a != null) {
                    ds.a(context.getApplicationContext()).a(haVar.b(), b(haVar), grVarM1604a.m1570a(), "11");
                }
                com.xiaomi.channel.commonutils.logger.b.m1119a("The click PendingIntent is null. ");
                return cVar;
            }
            b bVarA2 = a(context, haVar, bArr, remoteViewsA, pendingIntentA, iB);
            cVar.a = bVarA2.a;
            cVar.f1131a = a(haVar);
            Notification notification = bVarA2.f1130a;
            if (com.xiaomi.push.j.m1702a()) {
                if (!TextUtils.isEmpty(grVarM1604a.m1570a())) {
                    notification.extras.putString("message_id", grVarM1604a.m1570a());
                }
                notification.extras.putString("local_paid", haVar.m1605a());
                ag.a(mapM1571a, notification.extras, "msg_busi_type");
                ag.a(mapM1571a, notification.extras, "disable_notification_flags");
                String str = grVarM1604a.m1576b() == null ? null : grVarM1604a.m1576b().get("score_info");
                if (!TextUtils.isEmpty(str)) {
                    notification.extras.putString("score_info", str);
                }
                notification.extras.putString("pushUid", a(grVarM1604a.f665a, "n_stats_expose"));
                if (c(haVar)) {
                    i = 1000;
                } else {
                    i = m1836a(haVar) ? 3000 : -1;
                }
                notification.extras.putString("eventMessageType", String.valueOf(i));
                notification.extras.putString("target_package", a(haVar));
            }
            String str2 = grVarM1604a.m1571a() != null ? grVarM1604a.m1571a().get("message_count") : null;
            if (com.xiaomi.push.j.m1702a() && str2 != null) {
                try {
                    ag.a(notification, Integer.parseInt(str2));
                } catch (NumberFormatException e) {
                    ds.a(context.getApplicationContext()).b(haVar.b(), b(haVar), grVarM1604a.m1570a(), "8");
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("fail to set message count. ");
                    sb3.append(e);
                    com.xiaomi.channel.commonutils.logger.b.d(StringBuilderCache.release(sb3));
                }
            }
            String strA = a(haVar);
            ag.m1767a(notification, strA);
            final af afVarA = af.a(context, strA);
            if (com.xiaomi.push.j.m1703a(context) && f1123a != null) {
                f1123a.a(haVar, grVarM1604a.m1571a(), iB, notification);
            }
            if (com.xiaomi.push.j.m1703a(context) && f1123a != null && f1123a.a(grVarM1604a.m1571a(), iB, notification)) {
                com.xiaomi.channel.commonutils.logger.b.b("consume this notificaiton by agent");
            } else {
                afVarA.a(iB, notification);
                cVar.f1132a = true;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("notification: ");
                sb4.append(grVarM1604a.m1570a());
                sb4.append(" is notifyied");
                com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb4));
            }
            if (com.xiaomi.push.j.m1702a() && com.xiaomi.push.j.m1703a(context)) {
                ad.a().a(context, iB, notification);
                bb.m1792a(context, strA, iB, grVarM1604a.m1570a(), notification);
            }
            if (m1836a(haVar)) {
                ds.a(context.getApplicationContext()).a(haVar.b(), b(haVar), grVarM1604a.m1570a(), 3002, null);
            }
            if (c(haVar)) {
                ds.a(context.getApplicationContext()).a(haVar.b(), b(haVar), grVarM1604a.m1570a(), 1002, null);
            }
            if (Build.VERSION.SDK_INT < 26) {
                String strM1570a2 = grVarM1604a.m1570a();
                com.xiaomi.push.ad adVarA = com.xiaomi.push.ad.a(context);
                int iA = a(grVarM1604a.m1571a());
                if (iA > 0 && !TextUtils.isEmpty(strM1570a2)) {
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("n_timeout_");
                    sb5.append(strM1570a2);
                    final String strRelease = StringBuilderCache.release(sb5);
                    adVarA.m1205a(strRelease);
                    adVarA.b(new ad.a() { // from class: com.xiaomi.push.service.x.1
                        public CallbackRunnable _d_p;

                        @Override // com.xiaomi.push.ad.a
                        /* renamed from: a */
                        public String mo1257a() {
                            return strRelease;
                        }

                        @Override // java.lang.Runnable
                        public void run() {
                            afVarA.a(iB);
                        }
                    }, iA);
                }
            }
            Pair<Integer, ha> pair = new Pair<>(Integer.valueOf(iB), haVar);
            LinkedList<Pair<Integer, ha>> linkedList = f1124a;
            synchronized (linkedList) {
                linkedList.add(pair);
                if (linkedList.size() > 100) {
                    linkedList.remove();
                }
            }
            return cVar;
        }
        if (grVarM1604a != null) {
            ds dsVarA2 = ds.a(context.getApplicationContext());
            String strB3 = haVar.b();
            String strB4 = b(haVar);
            String strM1570a3 = grVarM1604a.m1570a();
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("14:");
            sb6.append(a(haVar));
            dsVarA2.a(strB3, strB4, strM1570a3, StringBuilderCache.release(sb6));
        }
        com.xiaomi.channel.commonutils.logger.b.m1119a("Do not notify because card notification is canceled or sequence incorrect");
        return cVar;
    }

    public static PendingIntent a(Context context, ha haVar, String str, byte[] bArr, int i, int i2, boolean z) {
        int i3;
        Intent intent;
        if (c(haVar)) {
            i3 = 1000;
        } else {
            i3 = m1836a(haVar) ? 3000 : -1;
        }
        gr grVarM1604a = haVar.m1604a();
        String strM1570a = grVarM1604a != null ? grVarM1604a.m1570a() : "";
        boolean zM1836a = m1836a(haVar);
        if (grVarM1604a != null && !TextUtils.isEmpty(grVarM1604a.f674e)) {
            Intent intent2 = new Intent("android.intent.action.VIEW");
            intent2.setData(Uri.parse(grVarM1604a.f674e));
            try {
                String protocol = new URL(grVarM1604a.f674e).getProtocol();
                if ("http".equals(protocol) || "https".equals(protocol)) {
                    ag.a(context, str, intent2);
                } else {
                    intent2.setPackage(str);
                }
            } catch (MalformedURLException unused) {
                com.xiaomi.channel.commonutils.logger.b.m1119a(O.C("meet URL exception : ", grVarM1604a.f674e));
                intent2.setPackage(str);
            }
            intent2.addFlags(268435456);
            intent2.putExtra(MiPushMessage.KEY_MESSAGE_ID, strM1570a);
            intent2.putExtra("eventMessageType", i3);
            if (Build.VERSION.SDK_INT >= 31) {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity(context, 0, intent2, 167772160);
            }
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity(context, 0, intent2, 134217728);
        }
        if (zM1836a) {
            intent = new Intent();
            intent.setComponent(new ComponentName("com.xiaomi.xmsf", "com.xiaomi.mipush.sdk.PushMessageHandler"));
            intent.putExtra("mipush_payload", bArr);
            intent.putExtra("mipush_notified", true);
            intent.addCategory(String.valueOf(i));
            intent.addCategory(String.valueOf(strM1570a));
        } else {
            intent = new Intent("com.xiaomi.mipush.RECEIVE_MESSAGE");
            intent.setComponent(new ComponentName(str, "com.xiaomi.mipush.sdk.PushMessageHandler"));
            intent.putExtra("mipush_payload", bArr);
            intent.putExtra("mipush_notified", true);
            intent.addCategory(String.valueOf(i));
            intent.addCategory(String.valueOf(strM1570a));
        }
        intent.putExtra("notification_click_button", i2);
        intent.putExtra(MiPushMessage.KEY_MESSAGE_ID, strM1570a);
        intent.putExtra("eventMessageType", i3);
        if (!zM1836a && z) {
            Intent intent3 = new Intent();
            intent3.setComponent(a(str));
            intent3.addFlags(276824064);
            intent3.putExtra("mipush_serviceIntent", intent);
            intent3.addCategory(String.valueOf(i));
            intent3.addCategory(String.valueOf(strM1570a));
            intent3.addCategory(String.valueOf(i2));
            a(context, intent3, haVar, grVarM1604a, strM1570a, i2);
            if (Build.VERSION.SDK_INT >= 31) {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity(context, 0, intent3, 167772160);
            }
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity(context, 0, intent3, 134217728);
        }
        a(context, intent, haVar, grVarM1604a, strM1570a, i2);
        if (Build.VERSION.SDK_INT >= 31) {
            return PendingIntent.getService(context, 0, intent, 167772160);
        }
        return PendingIntent.getService(context, 0, intent, 134217728);
    }

    public static void a(Context context, Intent intent, ha haVar, gr grVar, String str, int i) {
        if (haVar == null || grVar == null || TextUtils.isEmpty(str)) {
            return;
        }
        String strA = a(grVar.m1571a(), i);
        if (TextUtils.isEmpty(strA)) {
            return;
        }
        if (an.a.equals(strA) || an.b.equals(strA) || an.c.equals(strA)) {
            intent.putExtra(MiPushMessage.KEY_MESSAGE_ID, str);
            intent.putExtra("local_paid", haVar.f753a);
            if (!TextUtils.isEmpty(haVar.f757b)) {
                intent.putExtra("target_package", haVar.f757b);
            }
            intent.putExtra("job_key", a(grVar.m1571a(), "jobkey"));
            StringBuilder sb = StringBuilderCache.get();
            sb.append(i);
            sb.append("_");
            sb.append("target_component");
            intent.putExtra(StringBuilderCache.release(sb), a(context, haVar.f757b, grVar.m1571a(), i));
        }
    }

    public static boolean a(Context context, ha haVar, String str) {
        if (haVar != null && haVar.m1604a() != null && haVar.m1604a().m1571a() != null && !TextUtils.isEmpty(str)) {
            return Boolean.parseBoolean(haVar.m1604a().m1571a().get("use_clicked_activity")) && j.a(context, a(str));
        }
        com.xiaomi.channel.commonutils.logger.b.m1119a("should clicked activity params are null.");
        return false;
    }

    public static ComponentName a(String str) {
        return new ComponentName(str, "com.xiaomi.mipush.sdk.NotificationClickedActivity");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0051 A[PHI: r1 r4
      0x0051: PHI (r1v10 java.lang.String) = (r1v9 java.lang.String), (r1v14 java.lang.String) binds: [B:20:0x007c, B:10:0x004f] A[DONT_GENERATE, DONT_INLINE]
      0x0051: PHI (r4v4 java.lang.String) = (r4v2 java.lang.String), (r4v5 java.lang.String) binds: [B:20:0x007c, B:10:0x004f] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String[] a(android.content.Context r5, com.xiaomi.push.gr r6) {
        /*
            java.lang.String r4 = r6.m1578c()
            java.lang.String r3 = r6.d()
            java.util.Map r2 = r6.m1571a()
            if (r2 == 0) goto L52
            android.content.res.Resources r0 = r5.getResources()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            int r1 = r0.widthPixels
            android.content.res.Resources r0 = r5.getResources()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            float r0 = r0.density
            float r1 = (float) r1
            float r1 = r1 / r0
            r0 = 1056964608(0x3f000000, float:0.5)
            float r1 = r1 + r0
            java.lang.Float r0 = java.lang.Float.valueOf(r1)
            int r1 = r0.intValue()
            r0 = 320(0x140, float:4.48E-43)
            if (r1 > r0) goto L5c
            java.lang.String r0 = "title_short"
            java.lang.Object r1 = r2.get(r0)
            java.lang.String r1 = (java.lang.String) r1
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 != 0) goto L43
            r4 = r1
        L43:
            java.lang.String r0 = "description_short"
            java.lang.Object r1 = r2.get(r0)
            java.lang.String r1 = (java.lang.String) r1
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 != 0) goto L52
        L51:
            r3 = r1
        L52:
            r0 = 2
            java.lang.String[] r1 = new java.lang.String[r0]
            r0 = 0
            r1[r0] = r4
            r0 = 1
            r1[r0] = r3
            return r1
        L5c:
            r0 = 360(0x168, float:5.04E-43)
            if (r1 <= r0) goto L52
            java.lang.String r0 = "title_long"
            java.lang.Object r1 = r2.get(r0)
            java.lang.String r1 = (java.lang.String) r1
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 != 0) goto L70
            r4 = r1
        L70:
            java.lang.String r0 = "description_long"
            java.lang.Object r1 = r2.get(r0)
            java.lang.String r1 = (java.lang.String) r1
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 != 0) goto L52
            goto L51
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.service.x.a(android.content.Context, com.xiaomi.push.gr):java.lang.String[]");
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x02c1  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:119:0x034c  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0366  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x03b7  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01aa  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.xiaomi.push.service.x.b a(android.content.Context r29, com.xiaomi.push.ha r30, byte[] r31, android.widget.RemoteViews r32, android.app.PendingIntent r33, int r34) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 1087
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.service.x.a(android.content.Context, com.xiaomi.push.ha, byte[], android.widget.RemoteViews, android.app.PendingIntent, int):com.xiaomi.push.service.x$b");
    }

    public static void a(du duVar, Context context, String str, ha haVar, byte[] bArr, int i) {
        PendingIntent pendingIntentA;
        PendingIntent pendingIntentA2;
        PendingIntent pendingIntentA3;
        PendingIntent pendingIntentA4;
        Map<String, String> mapM1571a = haVar.m1604a().m1571a();
        if (TextUtils.equals("3", mapM1571a.get("notification_style_type")) || TextUtils.equals("4", mapM1571a.get("notification_style_type"))) {
            return;
        }
        if (m1841b(mapM1571a)) {
            int i2 = 1;
            do {
                String str2 = mapM1571a.get(String.format("cust_btn_%s_n", Integer.valueOf(i2)));
                if (!TextUtils.isEmpty(str2) && (pendingIntentA4 = a(context, str, haVar, bArr, i, i2)) != null) {
                    duVar.addAction(0, str2, pendingIntentA4);
                }
                i2++;
            } while (i2 <= 3);
            return;
        }
        if (!TextUtils.isEmpty(mapM1571a.get("notification_style_button_left_name")) && (pendingIntentA3 = a(context, str, haVar, bArr, i, 1)) != null) {
            duVar.addAction(0, mapM1571a.get("notification_style_button_left_name"), pendingIntentA3);
        }
        if (!TextUtils.isEmpty(mapM1571a.get("notification_style_button_mid_name")) && (pendingIntentA2 = a(context, str, haVar, bArr, i, 2)) != null) {
            duVar.addAction(0, mapM1571a.get("notification_style_button_mid_name"), pendingIntentA2);
        }
        if (TextUtils.isEmpty(mapM1571a.get("notification_style_button_right_name")) || (pendingIntentA = a(context, str, haVar, bArr, i, 3)) == null) {
            return;
        }
        duVar.addAction(0, mapM1571a.get("notification_style_button_right_name"), pendingIntentA);
    }

    public static PendingIntent a(Context context, String str, ha haVar, byte[] bArr, int i, int i2) {
        Map<String, String> mapM1571a = haVar.m1604a().m1571a();
        if (mapM1571a == null) {
            return null;
        }
        boolean zA = a(context, haVar, str);
        if (zA) {
            return a(context, haVar, str, bArr, i, i2, zA);
        }
        Intent intentM1831a = m1831a(context, str, mapM1571a, i2);
        if (intentM1831a == null) {
            return null;
        }
        if (Build.VERSION.SDK_INT >= 31) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity(context, 0, intentM1831a, 167772160);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity(context, 0, intentM1831a, 134217728);
    }

    public static String a(Map<String, String> map, int i) {
        String str;
        if (i == 0) {
            str = "notify_effect";
        } else {
            str = m1841b(map) ? String.format("cust_btn_%s_ne", Integer.valueOf(i)) : i == 1 ? "notification_style_button_left_notify_effect" : i == 2 ? "notification_style_button_mid_notify_effect" : i == 3 ? "notification_style_button_right_notify_effect" : i == 4 ? "notification_colorful_button_notify_effect" : null;
        }
        if (map == null || str == null) {
            return null;
        }
        return map.get(str);
    }

    /* renamed from: a, reason: collision with other method in class */
    public static Intent m1831a(Context context, String str, Map<String, String> map, int i) {
        if (m1841b(map)) {
            return a(context, str, map, String.format("cust_btn_%s_ne", Integer.valueOf(i)), String.format("cust_btn_%s_iu", Integer.valueOf(i)), String.format("cust_btn_%s_ic", Integer.valueOf(i)), String.format("cust_btn_%s_wu", Integer.valueOf(i)));
        }
        if (i == 1) {
            return a(context, str, map, "notification_style_button_left_notify_effect", "notification_style_button_left_intent_uri", "notification_style_button_left_intent_class", "notification_style_button_left_web_uri");
        }
        if (i == 2) {
            return a(context, str, map, "notification_style_button_mid_notify_effect", "notification_style_button_mid_intent_uri", "notification_style_button_mid_intent_class", "notification_style_button_mid_web_uri");
        }
        if (i == 3) {
            return a(context, str, map, "notification_style_button_right_notify_effect", "notification_style_button_right_intent_uri", "notification_style_button_right_intent_class", "notification_style_button_right_web_uri");
        }
        if (i != 4) {
            return null;
        }
        return a(context, str, map, "notification_colorful_button_notify_effect", "notification_colorful_button_intent_uri", "notification_colorful_button_intent_class", "notification_colorful_button_web_uri");
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00fe  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.content.Intent a(android.content.Context r8, java.lang.String r9, java.util.Map<java.lang.String, java.lang.String> r10, java.lang.String r11, java.lang.String r12, java.lang.String r13, java.lang.String r14) throws java.net.URISyntaxException {
        /*
            Method dump skipped, instructions count: 335
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.service.x.a(android.content.Context, java.lang.String, java.util.Map, java.lang.String, java.lang.String, java.lang.String, java.lang.String):android.content.Intent");
    }

    public static du a(Context context, ha haVar, byte[] bArr, String str, int i) {
        PendingIntent pendingIntentA;
        Bitmap bitmapA;
        du duVarA;
        String strA = a(haVar);
        Map<String, String> mapM1571a = haVar.m1604a().m1571a();
        String str2 = mapM1571a.get("notification_style_type");
        if (com.xiaomi.push.j.m1703a(context) && f1123a != null && (duVarA = f1123a.a(context, i, strA, mapM1571a)) != null) {
            duVarA.a(mapM1571a);
            return duVarA;
        }
        if ("2".equals(str2)) {
            du duVar = new du(context);
            if (TextUtils.isEmpty(mapM1571a.get("notification_bigPic_uri")) || (bitmapA = a(context, mapM1571a.get("notification_bigPic_uri"), false)) == null) {
                com.xiaomi.channel.commonutils.logger.b.m1119a("can not get big picture.");
                return duVar;
            }
            Notification.BigPictureStyle bigPictureStyle = new Notification.BigPictureStyle(duVar);
            bigPictureStyle.bigPicture(bitmapA);
            bigPictureStyle.setSummaryText(str);
            bigPictureStyle.bigLargeIcon((Bitmap) null);
            duVar.setStyle(bigPictureStyle);
            return duVar;
        }
        if (ProfileManager.VERSION.equals(str2)) {
            du duVar2 = new du(context);
            duVar2.setStyle(new Notification.BigTextStyle().bigText(str));
            return duVar2;
        }
        if ("4".equals(str2) && com.xiaomi.push.j.m1702a()) {
            dt dtVar = new dt(context, strA);
            if (!TextUtils.isEmpty(mapM1571a.get("notification_banner_image_uri"))) {
                dtVar.a(a(context, mapM1571a.get("notification_banner_image_uri"), false));
            }
            if (!TextUtils.isEmpty(mapM1571a.get("notification_banner_icon_uri"))) {
                dtVar.b(a(context, mapM1571a.get("notification_banner_icon_uri"), false));
            }
            dtVar.a(mapM1571a);
            return dtVar;
        }
        if (!"3".equals(str2) || !com.xiaomi.push.j.m1702a()) {
            return new du(context);
        }
        dv dvVar = new dv(context, i, strA);
        if (!TextUtils.isEmpty(mapM1571a.get("notification_colorful_button_text")) && (pendingIntentA = a(context, strA, haVar, bArr, i, 4)) != null) {
            dvVar.a(mapM1571a.get("notification_colorful_button_text"), pendingIntentA);
            dvVar.mo1436a(mapM1571a.get("notification_colorful_button_bg_color"));
        }
        if (!TextUtils.isEmpty(mapM1571a.get("notification_colorful_bg_color"))) {
            dvVar.b(mapM1571a.get("notification_colorful_bg_color"));
        } else if (!TextUtils.isEmpty(mapM1571a.get("notification_colorful_bg_image_uri"))) {
            dvVar.a(a(context, mapM1571a.get("notification_colorful_bg_image_uri"), false));
        }
        dvVar.a(mapM1571a);
        return dvVar;
    }

    public static int a(Map<String, String> map) {
        String str = map == null ? null : map.get("timeout");
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        try {
            return Integer.parseInt(str);
        } catch (Exception unused) {
            return 0;
        }
    }

    public static RemoteViews a(Context context, ha haVar, byte[] bArr) throws PackageManager.NameNotFoundException {
        gr grVarM1604a = haVar.m1604a();
        String strA = a(haVar);
        if (grVarM1604a != null && grVarM1604a.m1571a() != null) {
            Map<String, String> mapM1571a = grVarM1604a.m1571a();
            String str = mapM1571a.get("layout_name");
            String str2 = mapM1571a.get("layout_value");
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                try {
                    Resources resourcesForApplication = context.getPackageManager().getResourcesForApplication(strA);
                    int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(resourcesForApplication, str, "layout", strA);
                    if (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier == 0) {
                        return null;
                    }
                    RemoteViews remoteViews = new RemoteViews(strA, iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier);
                    try {
                        JSONObject jSONObject = new JSONObject(str2);
                        if (jSONObject.has("text")) {
                            JSONObject jSONObject2 = JSONObjectProtectorUtils.getJSONObject(jSONObject, "text");
                            Iterator<String> itKeys = jSONObject2.keys();
                            while (itKeys.hasNext()) {
                                String next = itKeys.next();
                                String string = JSONObjectProtectorUtils.getString(jSONObject2, next);
                                int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(resourcesForApplication, next, "id", strA);
                                if (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier2 > 0) {
                                    remoteViews.setTextViewText(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier2, string);
                                }
                            }
                        }
                        if (jSONObject.has("image")) {
                            JSONObject jSONObject3 = JSONObjectProtectorUtils.getJSONObject(jSONObject, "image");
                            Iterator<String> itKeys2 = jSONObject3.keys();
                            while (itKeys2.hasNext()) {
                                String next2 = itKeys2.next();
                                String string2 = JSONObjectProtectorUtils.getString(jSONObject3, next2);
                                int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(resourcesForApplication, next2, "id", strA);
                                int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(resourcesForApplication, string2, "drawable", strA);
                                if (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier3 > 0) {
                                    remoteViews.setImageViewResource(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier3, iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier4);
                                }
                            }
                        }
                        if (jSONObject.has("time")) {
                            JSONObject jSONObject4 = JSONObjectProtectorUtils.getJSONObject(jSONObject, "time");
                            Iterator<String> itKeys3 = jSONObject4.keys();
                            while (itKeys3.hasNext()) {
                                String next3 = itKeys3.next();
                                String string3 = JSONObjectProtectorUtils.getString(jSONObject4, next3);
                                if (string3.length() == 0) {
                                    string3 = "yy-MM-dd hh:mm";
                                }
                                int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(resourcesForApplication, next3, "id", strA);
                                if (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier5 > 0) {
                                    remoteViews.setTextViewText(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier5, new SimpleDateFormat(string3).format(new Date(System.currentTimeMillis())));
                                }
                            }
                        }
                        return remoteViews;
                    } catch (JSONException e) {
                        com.xiaomi.channel.commonutils.logger.b.a(e);
                        return null;
                    }
                } catch (PackageManager.NameNotFoundException e2) {
                    com.xiaomi.channel.commonutils.logger.b.a(e2);
                }
            }
        }
        return null;
    }

    public static int a(Context context, String str, String str2) {
        if (str.equals(context.getPackageName())) {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(context.getResources(), str2, "drawable", str);
        }
        return 0;
    }

    public static Bitmap a(Drawable drawable) {
        if (drawable instanceof BitmapDrawable) {
            return ((BitmapDrawable) drawable).getBitmap();
        }
        int intrinsicWidth = drawable.getIntrinsicWidth();
        if (intrinsicWidth <= 0) {
            intrinsicWidth = 1;
        }
        int intrinsicHeight = drawable.getIntrinsicHeight();
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(intrinsicWidth, intrinsicHeight > 0 ? intrinsicHeight : 1, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
        drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        drawable.draw(canvas);
        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
    }

    public static Notification a(Notification notification) {
        Object objA = com.xiaomi.push.av.a(notification, "extraNotification");
        if (objA != null) {
            com.xiaomi.push.av.a(objA, "setCustomizedIcon", Boolean.TRUE);
        }
        return notification;
    }

    public static String a(ha haVar) {
        gr grVarM1604a;
        if ("com.xiaomi.xmsf".equals(haVar.f757b) && (grVarM1604a = haVar.m1604a()) != null && grVarM1604a.m1571a() != null) {
            String str = grVarM1604a.m1571a().get("miui_package_name");
            if (!TextUtils.isEmpty(str)) {
                return str;
            }
        }
        return haVar.f757b;
    }

    public static void a(Context context, String str, int i, int i2) {
        int iHashCode;
        if (context != null && !TextUtils.isEmpty(str) && i >= -1) {
            af afVarA = af.a(context, str);
            List<StatusBarNotification> listM1766b = afVarA.m1766b();
            if (com.xiaomi.push.r.a(listM1766b)) {
                return;
            }
            LinkedList linkedList = new LinkedList();
            boolean z = false;
            if (i == -1) {
                z = true;
                iHashCode = 0;
            } else {
                iHashCode = ((str.hashCode() / 10) * 10) + i;
            }
            Iterator<StatusBarNotification> it = listM1766b.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                StatusBarNotification next = it.next();
                if (!TextUtils.isEmpty(String.valueOf(next.getId()))) {
                    int id = next.getId();
                    if (z) {
                        linkedList.add(next);
                        afVarA.a(id);
                    } else if (iHashCode == id) {
                        d.a(context, next, i2);
                        linkedList.add(next);
                        afVarA.a(id);
                        break;
                    }
                }
            }
            a(context, (LinkedList<? extends Object>) linkedList);
        }
    }

    public static void a(Context context, String str, String str2, String str3) {
        if (context == null || TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            return;
        }
        af afVarA = af.a(context, str);
        List<StatusBarNotification> listM1766b = afVarA.m1766b();
        if (com.xiaomi.push.r.a(listM1766b)) {
            return;
        }
        LinkedList linkedList = new LinkedList();
        for (StatusBarNotification statusBarNotification : listM1766b) {
            Notification notification = statusBarNotification.getNotification();
            if (notification != null && !TextUtils.isEmpty(String.valueOf(statusBarNotification.getId()))) {
                int id = statusBarNotification.getId();
                String strA = ag.a(notification);
                String strB = ag.b(notification);
                if (!TextUtils.isEmpty(strA) && !TextUtils.isEmpty(strB) && a(strA, str2) && a(strB, str3)) {
                    linkedList.add(statusBarNotification);
                    afVarA.a(id);
                }
            }
        }
        a(context, (LinkedList<? extends Object>) linkedList);
    }

    public static boolean a(String str, String str2) {
        return TextUtils.isEmpty(str) || str2.contains(str);
    }

    public static void a(Context context, LinkedList<? extends Object> linkedList) {
        if (linkedList == null || linkedList.size() <= 0) {
            return;
        }
        az.a(context, "category_clear_notification", "clear_notification", linkedList.size(), "");
    }

    public static void b(Context context, String str, int i) {
        KevaSpAopHook.getSharedPreferences(context, "pref_notify_type", 0).edit().putInt(str, i).commit();
    }

    /* renamed from: a, reason: collision with other method in class */
    public static boolean m1837a(Map<String, String> map) {
        if (map == null || !map.containsKey("notify_foreground")) {
            return true;
        }
        return ProfileManager.VERSION.equals(map.get("notify_foreground"));
    }

    public static boolean a(gr grVar) {
        if (grVar == null) {
            return false;
        }
        String strM1570a = grVar.m1570a();
        return !TextUtils.isEmpty(strM1570a) && strM1570a.length() == 22 && "satuigmo".indexOf(strM1570a.charAt(0)) >= 0;
    }

    /* renamed from: a, reason: collision with other method in class */
    public static boolean m1836a(ha haVar) {
        gr grVarM1604a = haVar.m1604a();
        return a(grVarM1604a) && grVarM1604a.l();
    }

    /* renamed from: b, reason: collision with other method in class */
    public static boolean m1840b(ha haVar) {
        gr grVarM1604a = haVar.m1604a();
        return a(grVarM1604a) && grVarM1604a.f667b == 1 && !m1836a(haVar);
    }

    public static Bitmap a(Context context, String str, boolean z) {
        Future futureSubmit = f1125a.submit(new a(str, context, z));
        try {
            try {
                Bitmap bitmap = (Bitmap) futureSubmit.get(180L, TimeUnit.SECONDS);
                if (bitmap == null) {
                }
                return bitmap;
            } catch (InterruptedException e) {
                com.xiaomi.channel.commonutils.logger.b.a(e);
                futureSubmit.cancel(true);
                return null;
            } catch (ExecutionException e2) {
                com.xiaomi.channel.commonutils.logger.b.a(e2);
                futureSubmit.cancel(true);
                return null;
            } catch (TimeoutException e3) {
                com.xiaomi.channel.commonutils.logger.b.a(e3);
                futureSubmit.cancel(true);
                return null;
            }
        } finally {
            futureSubmit.cancel(true);
        }
    }

    public static String a(Context context, String str, Map<String, String> map) {
        if (map != null && !TextUtils.isEmpty(map.get("channel_name"))) {
            return map.get("channel_name");
        }
        return com.xiaomi.push.g.m1531b(context, str);
    }

    public static void a(Context context, String str, du duVar, Map<String, String> map) {
        int iA = a(context, str, "mipush_small_notification");
        int iA2 = a(context, str, "mipush_notification");
        if (com.xiaomi.push.j.m1703a(context)) {
            if (iA > 0 && iA2 > 0) {
                duVar.setSmallIcon(iA);
                duVar.setLargeIcon(a(context, iA2));
                return;
            } else {
                b(context, str, duVar, map);
                return;
            }
        }
        if (iA > 0) {
            duVar.setSmallIcon(iA);
        } else {
            b(context, str, duVar, map);
        }
        if (iA2 > 0) {
            duVar.setLargeIcon(a(context, iA2));
        }
    }

    public static class a implements Callable<Bitmap> {
        public Context a;

        /* renamed from: a, reason: collision with other field name */
        public String f1128a;

        /* renamed from: a, reason: collision with other field name */
        public boolean f1129a;

        @Override // java.util.concurrent.Callable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Bitmap call() {
            if (!TextUtils.isEmpty(this.f1128a)) {
                if (this.f1128a.startsWith("http")) {
                    ae.b bVarA = ae.a(this.a, this.f1128a, this.f1129a);
                    if (bVarA != null) {
                        return bVarA.f1013a;
                    }
                    com.xiaomi.channel.commonutils.logger.b.m1119a("Failed get online picture/icon resource");
                    return null;
                }
                Bitmap bitmapA = ae.a(this.a, this.f1128a);
                if (bitmapA != null) {
                    return bitmapA;
                }
                com.xiaomi.channel.commonutils.logger.b.m1119a("Failed get online picture/icon resource");
                return bitmapA;
            }
            com.xiaomi.channel.commonutils.logger.b.m1119a("Failed get online picture/icon resource cause picUrl is empty");
            return null;
        }

        public a(String str, Context context, boolean z) {
            this.a = context;
            this.f1128a = str;
            this.f1129a = z;
        }
    }

    public static boolean d(ha haVar) {
        if (haVar.a() == ge.Registration) {
            return true;
        }
        return false;
    }

    /* renamed from: b, reason: collision with other method in class */
    public static boolean m1841b(Map<String, String> map) {
        if (map == null) {
            com.xiaomi.channel.commonutils.logger.b.m1119a("meta extra is null");
            return false;
        }
        return "6".equals(map.get("notification_style_type"));
    }

    public static boolean c(ha haVar) {
        gr grVarM1604a = haVar.m1604a();
        if (a(grVarM1604a) && grVarM1604a.f667b == 0 && !m1836a(haVar)) {
            return true;
        }
        return false;
    }

    public static boolean e(ha haVar) {
        if (!m1836a(haVar) && !c(haVar) && !m1840b(haVar)) {
            return false;
        }
        return true;
    }

    public static String b(ha haVar) {
        if (m1836a(haVar)) {
            return "E100002";
        }
        if (c(haVar)) {
            return "E100000";
        }
        if (m1840b(haVar)) {
            return "E100001";
        }
        if (d(haVar)) {
            return "E100003";
        }
        return "";
    }

    public static int c(Map<String, String> map) throws NumberFormatException {
        int i = 0;
        if (map != null) {
            String str = map.get("notification_priority");
            if (!TextUtils.isEmpty(str)) {
                try {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("priority=");
                    sb.append(str);
                    com.xiaomi.channel.commonutils.logger.b.c(StringBuilderCache.release(sb));
                    i = Integer.parseInt(str);
                    return i;
                } catch (Exception e) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("parsing notification priority error: ");
                    sb2.append(e);
                    com.xiaomi.channel.commonutils.logger.b.d(StringBuilderCache.release(sb2));
                }
            }
        }
        return i;
    }

    public static int b(Map<String, String> map) throws NumberFormatException {
        int i = 3;
        if (map != null) {
            String str = map.get("channel_importance");
            if (!TextUtils.isEmpty(str)) {
                try {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("importance=");
                    sb.append(str);
                    com.xiaomi.channel.commonutils.logger.b.c(StringBuilderCache.release(sb));
                    i = Integer.parseInt(str);
                    return i;
                } catch (Exception e) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("parsing channel importance error: ");
                    sb2.append(e);
                    com.xiaomi.channel.commonutils.logger.b.d(StringBuilderCache.release(sb2));
                }
            }
        }
        return i;
    }

    public static void a(Intent intent) {
        if (intent == null) {
            return;
        }
        intent.setFlags(intent.getFlags() & (-2) & (-3) & (-65) & (-129));
    }

    /* renamed from: b, reason: collision with other method in class */
    public static boolean m1839b(Context context, String str) {
        return KevaSpAopHook.getSharedPreferences(context, "pref_notify_type", 0).contains(str);
    }

    /* renamed from: a, reason: collision with other method in class */
    public static boolean m1834a(Context context, String str) {
        return com.xiaomi.push.g.m1532b(context, str);
    }

    /* renamed from: a, reason: collision with other method in class */
    public static void m1833a(Context context, String str) {
        a(context, str, -1);
    }

    public static Bitmap a(Context context, int i) {
        return a(context.getResources().getDrawable(i));
    }

    public static void c(Context context, String str) {
        KevaSpAopHook.getSharedPreferences(context, "pref_notify_type", 0).edit().remove(str).commit();
    }

    public static int b(Context context, String str) {
        int iA = a(context, str, "mipush_notification");
        int iA2 = a(context, str, "mipush_small_notification");
        if (iA <= 0) {
            if (iA2 > 0) {
                return iA2;
            }
            iA = context.getApplicationInfo().icon;
            if (iA == 0) {
                return context.getApplicationInfo().logo;
            }
        }
        return iA;
    }

    public static String a(Map<String, String> map, String str) {
        if (map != null) {
            return map.get(str);
        }
        return null;
    }

    public static int a(Context context, String str) {
        return KevaSpAopHook.getSharedPreferences(context, "pref_notify_type", 0).getInt(str, UserPublishActiveness.INVALID_VALUE);
    }

    /* renamed from: b, reason: collision with other method in class */
    public static void m1838b(Context context, String str) {
        if (com.xiaomi.push.j.m1703a(context) && f1123a != null && !TextUtils.isEmpty(str)) {
            f1123a.a(str);
        }
    }

    public static void a(Context context, String str, int i) {
        a(context, str, i, -1);
    }

    public static int a(Context context, String str, Map<String, String> map, int i) throws URISyntaxException, NumberFormatException {
        ComponentName componentNameA;
        Intent intentB = b(context, str, map, i);
        if (intentB != null && (componentNameA = j.a(context, intentB)) != null) {
            return componentNameA.hashCode();
        }
        return 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x011c  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0135  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.content.Intent b(android.content.Context r9, java.lang.String r10, java.util.Map<java.lang.String, java.lang.String> r11, int r12) throws java.net.URISyntaxException, java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 393
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.service.x.b(android.content.Context, java.lang.String, java.util.Map, int):android.content.Intent");
    }

    public static void b(Context context, String str, du duVar, Map<String, String> map) {
        int iA;
        if (!com.xiaomi.push.j.m1703a(context)) {
            String strA = a(map, "fcm_icon_uri");
            String strA2 = a(map, "fcm_icon_color");
            if (!TextUtils.isEmpty(strA) && !TextUtils.isEmpty(strA2) && (iA = a(context, str, strA)) > 0) {
                duVar.setSmallIcon(iA);
                duVar.mo1436a(strA2);
                return;
            }
        }
        duVar.setSmallIcon(Icon.createWithResource(str, ag.a(context, str)));
    }

    public static PendingIntent a(Context context, ha haVar, String str, byte[] bArr, int i) {
        return a(context, haVar, str, bArr, i, 0, a(context, haVar, str));
    }
}
