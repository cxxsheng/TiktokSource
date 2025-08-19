package com.xiaomi.push.service;

import android.app.Notification;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.service.notification.StatusBarNotification;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.push.ad;
import com.xiaomi.push.du;
import java.util.List;
import java.util.Map;

/* loaded from: classes3.dex */
public class bb {
    public static int a(Map<String, String> map) {
        return Math.max(0, com.xiaomi.push.r.a(map.get("notification_top_period"), 0));
    }

    public static int b(Map<String, String> map) {
        return Math.max(0, com.xiaomi.push.r.a(map.get("notification_top_frequency"), 0));
    }

    /* renamed from: a, reason: collision with other method in class */
    public static boolean m1793a(Map<String, String> map) {
        String str = map.get("notification_top_repeat");
        if (!TextUtils.isEmpty(str)) {
            boolean z = Boolean.parseBoolean(str);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("top notification' repeat is ");
            sb.append(z);
            com.xiaomi.channel.commonutils.logger.b.c(StringBuilderCache.release(sb));
            return z;
        }
        return false;
    }

    public static String b(int i, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("n_top_update_");
        sb.append(i);
        sb.append("_");
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    public static Notification a(Notification notification, int i, String str, af afVar) {
        if (notification != null) {
            if (!str.equals(notification.extras.getString("message_id"))) {
                return null;
            }
            return notification;
        }
        List<StatusBarNotification> listM1766b = afVar.m1766b();
        if (listM1766b != null) {
            for (StatusBarNotification statusBarNotification : listM1766b) {
                Notification notification2 = statusBarNotification.getNotification();
                String string = notification2.extras.getString("message_id");
                if (i == statusBarNotification.getId() && str.equals(string)) {
                    return notification2;
                }
            }
        }
        return null;
    }

    public static void a(Context context, Map<String, String> map, du duVar, long j) {
        if (map != null && duVar != null && com.xiaomi.push.j.m1703a(context) && m1793a(map)) {
            int iA = a(map);
            int iB = b(map);
            if (iA > 0 && iB <= iA) {
                duVar.setPriority(2);
                Bundle bundle = new Bundle();
                bundle.putLong("mipush_org_when", j);
                bundle.putBoolean("mipush_n_top_flag", true);
                if (iB > 0) {
                    bundle.putInt("mipush_n_top_fre", iB);
                }
                bundle.putInt("mipush_n_top_prd", iA);
                duVar.a(bundle);
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("set top notification failed - period:");
            sb.append(iA);
            sb.append(" frequency:");
            sb.append(iB);
            com.xiaomi.channel.commonutils.logger.b.d(StringBuilderCache.release(sb));
        }
    }

    public static ad.a a(final Context context, final String str, final int i, final String str2, final Notification notification) {
        return new ad.a() { // from class: com.xiaomi.push.service.bb.1
            public CallbackRunnable _d_p;

            @Override // com.xiaomi.push.ad.a
            /* renamed from: a */
            public String mo1257a() {
                return bb.b(i, str2);
            }

            @Override // java.lang.Runnable
            public void run() {
                bb.c(context, str, i, str2, notification);
            }
        };
    }

    /* renamed from: a, reason: collision with other method in class */
    public static void m1792a(Context context, String str, int i, String str2, Notification notification) {
        if (com.xiaomi.push.j.m1703a(context) && notification != null && notification.extras.getBoolean("mipush_n_top_flag", false)) {
            c(context, str, i, str2, notification);
        }
    }

    public static void c(Context context, String str, int i, String str2, Notification notification) {
        af afVarA;
        Notification notificationA;
        boolean z;
        if (context != null && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && Build.VERSION.SDK_INT >= 26 && (notificationA = a(notification, i, str2, (afVarA = af.a(context, str)))) != null) {
            if (notification != null) {
                z = true;
            } else {
                z = false;
            }
            if (notificationA.getGroupAlertBehavior() != 1) {
                com.xiaomi.push.av.a((Object) notificationA, "mGroupAlertBehavior", (Object) 1);
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j = notificationA.extras.getLong("mipush_org_when", 0L);
            int i2 = notificationA.extras.getInt("mipush_n_top_fre", 0);
            int iMin = notificationA.extras.getInt("mipush_n_top_prd", 0);
            if (iMin > 0 && iMin >= i2) {
                long j2 = (iMin * 1000) + j;
                if (j < jCurrentTimeMillis && jCurrentTimeMillis < j2) {
                    if (i2 > 0) {
                        iMin = (int) Math.min((j2 - jCurrentTimeMillis) / 1000, i2);
                    }
                } else {
                    iMin = 0;
                }
                if (!z) {
                    if (iMin > 0) {
                        notificationA.when = jCurrentTimeMillis;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("update top notification: ");
                        sb.append(str2);
                        com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb));
                        afVarA.a(i, notificationA);
                    } else {
                        Notification.Builder builderRecoverBuilder = Notification.Builder.recoverBuilder(context, notificationA);
                        builderRecoverBuilder.setPriority(0);
                        builderRecoverBuilder.setWhen(jCurrentTimeMillis);
                        Bundle extras = builderRecoverBuilder.getExtras();
                        if (extras != null) {
                            extras.remove("mipush_n_top_flag");
                            extras.remove("mipush_org_when");
                            extras.remove("mipush_n_top_fre");
                            extras.remove("mipush_n_top_prd");
                            builderRecoverBuilder.setExtras(extras);
                        }
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("update top notification to common: ");
                        sb2.append(str2);
                        com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb2));
                        afVarA.a(i, builderRecoverBuilder.build());
                        return;
                    }
                } else if (iMin <= 0) {
                    return;
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("schedule top notification next update delay: ");
                sb3.append(iMin);
                com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb3));
                com.xiaomi.push.ad.a(context).m1205a(b(i, str2));
                com.xiaomi.push.ad.a(context).b(a(context, str, i, str2, (Notification) null), iMin);
            }
        }
    }
}
