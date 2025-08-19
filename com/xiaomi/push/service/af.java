package com.xiaomi.push.service;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.content.Context;
import android.os.Build;
import android.service.notification.StatusBarNotification;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.push.gj;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.WeakHashMap;

/* loaded from: classes3.dex */
public class af {
    public static Context a;

    /* renamed from: a, reason: collision with other field name */
    public static Object f1014a;

    /* renamed from: a, reason: collision with other field name */
    public static WeakHashMap<Integer, af> f1015a = new WeakHashMap<>();

    /* renamed from: a, reason: collision with other field name */
    public static boolean f1016a;

    /* renamed from: a, reason: collision with other field name */
    public String f1017a;
    public String b;

    /* renamed from: a, reason: collision with other method in class */
    public String m1762a() {
        return this.f1017a;
    }

    public static af a(Context context, String str) {
        a(context);
        int iHashCode = str.hashCode();
        af afVar = f1015a.get(Integer.valueOf(iHashCode));
        if (afVar != null) {
            return afVar;
        }
        af afVar2 = new af(str);
        f1015a.put(Integer.valueOf(iHashCode), afVar2);
        return afVar2;
    }

    public static String a(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        String strA = a("mipush|%s|%s", str2, "");
        return str.startsWith(strA) ? a("mipush_%s_%s", str2, str.replace(strA, "")) : str;
    }

    public static void a(Context context) {
        if (a == null) {
            a = context.getApplicationContext();
            NotificationManager notificationManagerA = a();
            Boolean bool = (Boolean) com.xiaomi.push.av.a((Object) notificationManagerA, "isSystemConditionProviderEnabled", "xmsf_fake_condition_provider_path");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("fwk is support.init:");
            sb.append(bool);
            m1756a(StringBuilderCache.release(sb));
            boolean zBooleanValue = bool != null ? bool.booleanValue() : false;
            f1016a = zBooleanValue;
            if (zBooleanValue) {
                f1014a = com.xiaomi.push.av.a((Object) notificationManagerA, "getService", new Object[0]);
            }
        }
    }

    /* renamed from: a, reason: collision with other method in class */
    public static boolean m1757a() {
        if (com.xiaomi.push.j.m1702a() && ah.a(a).a(gj.NotificationBelongToAppSwitch.a(), true)) {
            return f1016a;
        }
        return false;
    }

    public static int a(String str) {
        if (Build.VERSION.SDK_INT < 24) {
            return -1;
        }
        try {
            return a.getPackageManager().getPackageUid(str, 0);
        } catch (Exception unused) {
            return -1;
        }
    }

    public static <T> T a(Object obj) {
        if (obj == null) {
            return null;
        }
        try {
            return (T) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(obj.getClass().getMethod("getList", new Class[0]), obj, new Object[0]);
        } catch (Exception unused) {
            return null;
        }
    }

    public static String a(String str, String str2, String str3) {
        return TextUtils.isEmpty(str) ? "" : String.format(str, str2, str3);
    }

    /* renamed from: a, reason: collision with other method in class */
    public boolean m1765a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.startsWith(b(""));
    }

    /* renamed from: a, reason: collision with other method in class */
    public String m1763a(String str) {
        if (TextUtils.isEmpty(str)) {
            return b();
        }
        return com.xiaomi.push.j.m1703a(m1761a()) ? b(str) : str;
    }

    public void a(NotificationChannel notificationChannel, boolean z) {
        String str = this.f1017a;
        try {
            if (z) {
                int iA = a(str);
                if (iA != -1) {
                    com.xiaomi.push.av.b(f1014a, "updateNotificationChannelForPackage", str, Integer.valueOf(iA), notificationChannel);
                    return;
                }
                return;
            }
            a(notificationChannel);
        } catch (Exception e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateNotificationChannel error ");
            sb.append(e);
            m1756a(StringBuilderCache.release(sb));
        }
    }

    public void a(int i, Notification notification) {
        String str = this.f1017a;
        NotificationManager notificationManagerA = a();
        try {
            int i2 = Build.VERSION.SDK_INT;
            if (m1757a()) {
                notification.extras.putString("xmsf_target_package", str);
                if (i2 >= 29) {
                    notificationManagerA.notifyAsPackage(str, null, i, notification);
                    return;
                } else {
                    notificationManagerA.notify(i, notification);
                    return;
                }
            }
            notificationManagerA.notify(i, notification);
        } catch (Exception unused) {
        }
    }

    /* renamed from: a, reason: collision with other method in class */
    public static void m1756a(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NMHelper:");
        sb.append(str);
        com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb));
    }

    /* renamed from: a, reason: collision with other method in class */
    public Context m1761a() {
        return a;
    }

    public static NotificationManager a() {
        return (NotificationManager) a.getSystemService("notification");
    }

    public String b() {
        if (TextUtils.isEmpty(this.b)) {
            this.b = b("default");
        }
        return this.b;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NotificationManagerHelper{");
        sb.append(this.f1017a);
        sb.append("}");
        return StringBuilderCache.release(sb);
    }

    /* renamed from: b, reason: collision with other method in class */
    public List<StatusBarNotification> m1766b() {
        String str = this.f1017a;
        NotificationManager notificationManagerA = a();
        ArrayList arrayList = null;
        try {
            if (m1757a()) {
                int iA = com.xiaomi.push.i.a();
                if (iA != -1) {
                    return (List) a(com.xiaomi.push.av.a(f1014a, "getAppActiveNotifications", str, Integer.valueOf(iA)));
                }
            } else {
                StatusBarNotification[] activeNotifications = notificationManagerA.getActiveNotifications();
                if (activeNotifications != null && activeNotifications.length > 0) {
                    ArrayList arrayList2 = new ArrayList();
                    try {
                        for (StatusBarNotification statusBarNotification : activeNotifications) {
                            if (str.equals(ag.c(statusBarNotification.getNotification()))) {
                                arrayList2.add(statusBarNotification);
                            }
                        }
                        return arrayList2;
                    } catch (Throwable th) {
                        th = th;
                        arrayList = arrayList2;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("getActiveNotifications error ");
                        sb.append(th);
                        m1756a(StringBuilderCache.release(sb));
                        return arrayList;
                    }
                }
            }
            return null;
        } catch (Throwable th2) {
            th = th2;
        }
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    /* renamed from: a, reason: collision with other method in class */
    public List<NotificationChannel> m1764a() {
        String str;
        String str2 = this.f1017a;
        List<NotificationChannel> notificationChannels = null;
        try {
            if (m1757a()) {
                int iA = a(str2);
                if (iA != -1) {
                    Object obj = f1014a;
                    Object[] objArr = {str2, Integer.valueOf(iA), Boolean.FALSE};
                    str = "mipush|%s|%s";
                    notificationChannels = (List) a(com.xiaomi.push.av.a(obj, "getNotificationChannelsForPackage", objArr));
                } else {
                    str = null;
                }
            } else {
                notificationChannels = a().getNotificationChannels();
                str = "mipush_%s_%s";
            }
            if (com.xiaomi.push.j.m1702a() && notificationChannels != null) {
                ArrayList arrayList = new ArrayList();
                String strA = a(str, str2, "");
                for (NotificationChannel notificationChannel : notificationChannels) {
                    if (notificationChannel.getId().startsWith(strA)) {
                        arrayList.add(notificationChannel);
                    }
                }
                return arrayList;
            }
        } catch (Exception e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getNotificationChannels error ");
            sb.append(e);
            m1756a(StringBuilderCache.release(sb));
        }
        return notificationChannels;
    }

    /* renamed from: a, reason: collision with other method in class */
    private StatusBarNotification[] m1759a() {
        if (com.xiaomi.push.j.m1703a(m1761a())) {
            try {
                Object objA = com.xiaomi.push.av.a(f1014a, "getActiveNotifications", m1761a().getPackageName());
                if (objA instanceof StatusBarNotification[]) {
                    return (StatusBarNotification[]) objA;
                }
            } catch (Throwable th) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getAllNotifications error ");
                sb.append(th);
                m1756a(StringBuilderCache.release(sb));
            }
        }
        return null;
    }

    public af(String str) {
        this.f1017a = str;
    }

    private String b(String str) {
        return b(this.f1017a, str);
    }

    /* renamed from: a, reason: collision with other method in class */
    public static boolean m1758a(Context context) {
        a(context);
        return m1757a();
    }

    public static Object a(List list) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.content.pm.ParceledListSlice").getConstructor(List.class).newInstance(list);
    }

    /* renamed from: a, reason: collision with other method in class */
    public NotificationChannel m1760a(String str) {
        try {
            if (m1757a()) {
                List<NotificationChannel> listM1764a = m1764a();
                if (listM1764a != null) {
                    for (NotificationChannel notificationChannel : listM1764a) {
                        if (str.equals(notificationChannel.getId())) {
                            return notificationChannel;
                        }
                    }
                }
                return null;
            }
            return a().getNotificationChannel(str);
        } catch (Exception e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getNotificationChannel error");
            sb.append(e);
            m1756a(StringBuilderCache.release(sb));
            return null;
        }
    }

    public void a(int i) {
        String str = this.f1017a;
        try {
            if (m1757a()) {
                int iA = com.xiaomi.push.i.a();
                String packageName = m1761a().getPackageName();
                if (Build.VERSION.SDK_INT < 30) {
                    com.xiaomi.push.av.b(f1014a, "cancelNotificationWithTag", str, null, Integer.valueOf(i), Integer.valueOf(iA));
                } else {
                    com.xiaomi.push.av.b(f1014a, "cancelNotificationWithTag", str, packageName, null, Integer.valueOf(i), Integer.valueOf(iA));
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("cancel succ:");
                sb.append(i);
                m1756a(StringBuilderCache.release(sb));
                return;
            }
            a().cancel(i);
        } catch (Exception e) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("cancel error");
            sb2.append(e);
            m1756a(StringBuilderCache.release(sb2));
        }
    }

    public void a(NotificationChannel notificationChannel) {
        String str = this.f1017a;
        try {
            if (m1757a()) {
                int iA = a(str);
                if (iA != -1) {
                    com.xiaomi.push.av.b(f1014a, "createNotificationChannelsForPackage", str, Integer.valueOf(iA), a(Arrays.asList(notificationChannel)));
                    return;
                }
                return;
            }
            a().createNotificationChannel(notificationChannel);
        } catch (Exception e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("createNotificationChannel error");
            sb.append(e);
            m1756a(StringBuilderCache.release(sb));
        }
    }

    public String c(String str, String str2) {
        if (!m1757a()) {
            return str2;
        }
        return str;
    }

    public static String b(String str, String str2) {
        String str3;
        if (m1757a()) {
            str3 = "mipush|%s|%s";
        } else {
            str3 = "mipush_%s_%s";
        }
        return a(str3, str, str2);
    }
}
