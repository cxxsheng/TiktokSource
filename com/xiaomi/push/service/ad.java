package com.xiaomi.push.service;

import android.app.Notification;
import android.app.NotificationChannel;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.drawable.Icon;
import android.os.Build;
import android.os.Bundle;
import android.service.notification.StatusBarNotification;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.util.DisplayMetrics;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.xiaomi.push.gj;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes3.dex */
public class ad {
    public static ad a = new ad();

    /* renamed from: a, reason: collision with other field name */
    public SpannableString f1007a;

    public static ad a() {
        return a;
    }

    private boolean a(Context context) {
        if (b(context) && af.m1758a(context)) {
            return ah.a(context).a(gj.LatestNotificationNotIntoGroupSwitch.a(), false);
        }
        return false;
    }

    public String a(Context context, Notification.Builder builder, String str) {
        if (!m1752a() || !a(context)) {
            return str;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        Bundle extras = builder.getExtras();
        extras.putString("push_src_group_name", str);
        extras.putLong("push_src_group_time", jCurrentTimeMillis);
        return String.format("pushmask_%s_%s", Long.valueOf(jCurrentTimeMillis), str);
    }

    private void a(Map<String, a> map, StatusBarNotification statusBarNotification) {
        String strB = b(statusBarNotification.getNotification());
        a aVar = map.get(strB);
        if (aVar == null) {
            aVar = new a();
            map.put(strB, aVar);
        }
        b bVar = new b(statusBarNotification.getId(), statusBarNotification.getNotification());
        if (m1753a(statusBarNotification.getNotification())) {
            aVar.b.add(bVar);
        } else {
            aVar.f1008a.add(bVar);
        }
    }

    private void a(Context context, String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("group cancel summary:");
        sb.append(str2);
        com.xiaomi.channel.commonutils.logger.b.b(StringBuilderCache.release(sb));
        af.a(context, str).a(a(str, str2));
    }

    private int a(String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GroupSummary");
        sb.append(str);
        sb.append(str2);
        return StringBuilderCache.release(sb).hashCode();
    }

    private List<StatusBarNotification> a(af afVar) {
        List<StatusBarNotification> listM1766b;
        if (afVar == null || (listM1766b = afVar.m1766b()) == null || listM1766b.size() == 0) {
            return null;
        }
        return listM1766b;
    }

    public class b {
        public int a;

        /* renamed from: a, reason: collision with other field name */
        public Notification f1009a;

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("id:");
            sb.append(this.a);
            return StringBuilderCache.release(sb);
        }

        public b(int i, Notification notification) {
            this.a = i;
            this.f1009a = notification;
        }
    }

    /* renamed from: a, reason: collision with other method in class */
    private boolean m1752a() {
        if (Build.VERSION.SDK_INT >= 24) {
            return true;
        }
        return false;
    }

    private String a(Notification notification) {
        Bundle bundle;
        if (notification != null && (bundle = notification.extras) != null) {
            return bundle.getString("push_src_group_name");
        }
        return null;
    }

    private boolean b(Context context) {
        return ah.a(context).a(gj.NotificationAutoGroupSwitch.a(), true);
    }

    public class a {

        /* renamed from: a, reason: collision with other field name */
        public List<b> f1008a;
        public List<b> b;

        public a() {
            this.f1008a = new ArrayList();
            this.b = new ArrayList();
        }
    }

    private String b(Notification notification) {
        if (notification == null) {
            return null;
        }
        String group = notification.getGroup();
        if (m1754b(notification)) {
            return a(notification);
        }
        return group;
    }

    /* renamed from: a, reason: collision with other method in class */
    private boolean m1753a(Notification notification) {
        if (notification != null) {
            Object objA = com.xiaomi.push.av.a((Object) notification, "isGroupSummary", (Object[]) null);
            if (objA instanceof Boolean) {
                return ((Boolean) objA).booleanValue();
            }
            return false;
        }
        return false;
    }

    /* renamed from: b, reason: collision with other method in class */
    private boolean m1754b(Notification notification) {
        Bundle bundle;
        if (notification == null || notification.getGroup() == null || (bundle = notification.extras) == null) {
            return false;
        }
        return notification.getGroup().equals(String.format("pushmask_%s_%s", Long.valueOf(bundle.getLong("push_src_group_time")), a(notification)));
    }

    /* renamed from: a, reason: collision with other method in class */
    private SpannableString m1751a(Context context, String str) {
        int i;
        Resources resources;
        DisplayMetrics displayMetrics;
        int iMax;
        if (this.f1007a == null) {
            if (context != null && (resources = context.getResources()) != null && (displayMetrics = resources.getDisplayMetrics()) != null && (iMax = Math.max(displayMetrics.heightPixels, displayMetrics.widthPixels)) > 0) {
                i = iMax / 16;
            } else {
                i = CameraPositionSearchWaitTime.DEFAULT;
            }
            if (TextUtils.isEmpty(str)) {
                str = "新消息";
            }
            StringBuilder sb = new StringBuilder(str.length() + i + 12);
            sb.append(str);
            for (int i2 = 0; i2 < i; i2++) {
                sb.append(' ');
            }
            sb.append("GroupSummary");
            SpannableString spannableString = new SpannableString(sb.toString());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ForegroundColorSpan(0), str.length(), sb.length(), 33);
            this.f1007a = spannableString;
        }
        return this.f1007a;
    }

    private PendingIntent a(Context context, String str) {
        if (context == null && TextUtils.isEmpty(str)) {
            com.xiaomi.channel.commonutils.logger.b.m1119a("ctx or pkg must not be null in getting launch intent");
            return null;
        }
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null) {
                com.xiaomi.channel.commonutils.logger.b.m1119a("pm must not be null in getting launch intent");
                return null;
            }
            Intent intentCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage(packageManager, str);
            if (intentCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage == null) {
                com.xiaomi.channel.commonutils.logger.b.m1119a("targetIntent must not be null in getting launch intent");
                return null;
            }
            intentCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage.addFlags(268435456);
            if (Build.VERSION.SDK_INT >= 31) {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity(context, 0, intentCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage, com.huawei.updatesdk.service.appmgr.bean.a.PARSE_IS_REMOVABLE_PREINSTALLED_APK);
            }
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PendingIntentLancet_getActivity(context, 0, intentCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage, 0);
        } catch (Throwable th) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("error occurred during getting launch pendingIntent. exception:");
            sb.append(th);
            com.xiaomi.channel.commonutils.logger.b.d(StringBuilderCache.release(sb));
            return null;
        }
    }

    private void b(Context context, int i, Notification notification) {
        String strC = ag.c(notification);
        if (TextUtils.isEmpty(strC)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("group restore not extract pkg from notification:");
            sb.append(i);
            com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb));
            return;
        }
        af afVarA = af.a(context, strC);
        List<StatusBarNotification> listA = a(afVarA);
        if (listA == null) {
            com.xiaomi.channel.commonutils.logger.b.m1119a("group restore not get notifications");
            return;
        }
        for (StatusBarNotification statusBarNotification : listA) {
            Notification notification2 = statusBarNotification.getNotification();
            if (notification2 != null && m1754b(notification2) && statusBarNotification.getId() != i) {
                Notification.Builder builderRecoverBuilder = Notification.Builder.recoverBuilder(context, statusBarNotification.getNotification());
                builderRecoverBuilder.setGroup(a(notification2));
                ag.a(builderRecoverBuilder, m1753a(notification2));
                afVarA.a(statusBarNotification.getId(), builderRecoverBuilder.build());
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("group restore notification:");
                sb2.append(statusBarNotification.getId());
                com.xiaomi.channel.commonutils.logger.b.b(StringBuilderCache.release(sb2));
            }
        }
    }

    public void a(Context context, int i, Notification notification) {
        if (!m1752a()) {
            return;
        }
        if (a(context)) {
            try {
                b(context, i, notification);
            } catch (Exception e) {
                com.xiaomi.channel.commonutils.logger.b.m1119a("group notify handle restore error " + e);
            }
        }
        if (b(context)) {
            try {
                a(context, i, notification, true);
            } catch (Exception e2) {
                com.xiaomi.channel.commonutils.logger.b.m1119a("group notify handle auto error " + e2);
            }
        }
    }

    private void a(Context context, int i, Notification notification, boolean z) {
        Notification notification2;
        String strC = ag.c(notification);
        if (TextUtils.isEmpty(strC)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("group auto not extract pkg from notification:");
            sb.append(i);
            com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb));
            return;
        }
        List<StatusBarNotification> listA = a(af.a(context, strC));
        if (listA == null) {
            com.xiaomi.channel.commonutils.logger.b.m1119a("group auto not get notifications");
            return;
        }
        String strB = b(notification);
        HashMap map = new HashMap();
        for (StatusBarNotification statusBarNotification : listA) {
            if (statusBarNotification.getNotification() != null && statusBarNotification.getId() != i) {
                a(map, statusBarNotification);
            }
        }
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            if (!TextUtils.isEmpty(str)) {
                a aVar = (a) entry.getValue();
                if (z && str.equals(strB) && !m1754b(notification)) {
                    b bVar = new b(i, notification);
                    if (m1753a(notification)) {
                        aVar.b.add(bVar);
                    } else {
                        aVar.f1008a.add(bVar);
                    }
                }
                int size = aVar.f1008a.size();
                if (aVar.b.size() <= 0) {
                    if (z && size >= 2) {
                        a(context, strC, str, aVar.f1008a.get(0).f1009a);
                    }
                } else if (size <= 0) {
                    a(context, strC, str);
                } else if (ah.a(context).a(gj.NotificationGroupUpdateTimeSwitch.a(), false) && (notification2 = aVar.b.get(0).f1009a) != null) {
                    notification2.when = System.currentTimeMillis();
                    a(context, strC, str, notification2);
                }
            }
        }
    }

    private void a(Context context, String str, String str2, Notification notification) {
        Notification.Builder defaults;
        try {
            if (TextUtils.isEmpty(str2)) {
                com.xiaomi.channel.commonutils.logger.b.m1119a("group show summary group is null");
                return;
            }
            int iA = ag.a(context, str);
            if (iA == 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("group show summary not get icon from ");
                sb.append(str);
                com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb));
                return;
            }
            af afVarA = af.a(context, str);
            int i = Build.VERSION.SDK_INT;
            if (i >= 26) {
                String strC = afVarA.c(notification.getChannelId(), "groupSummary");
                NotificationChannel notificationChannelM1760a = afVarA.m1760a(strC);
                if ("groupSummary".equals(strC) && notificationChannelM1760a == null) {
                    afVarA.a(new NotificationChannel(strC, "group_summary", 3));
                }
                defaults = new Notification.Builder(context, strC);
            } else {
                defaults = new Notification.Builder(context).setPriority(0).setDefaults(-1);
            }
            ag.a(defaults, true);
            Notification notificationBuild = defaults.setContentTitle(m1751a(context, "新消息")).setContentText("你有一条新消息").setSmallIcon(Icon.createWithResource(str, iA)).setAutoCancel(true).setGroup(str2).setGroupSummary(true).build();
            if (i >= 31) {
                notificationBuild.contentIntent = a(context, str);
            }
            if (!com.xiaomi.push.j.m1707c() && "com.xiaomi.xmsf".equals(context.getPackageName())) {
                ag.m1767a(notificationBuild, str);
            }
            int iA2 = a(str, str2);
            afVarA.a(iA2, notificationBuild);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("group show summary notify:");
            sb2.append(iA2);
            com.xiaomi.channel.commonutils.logger.b.b(StringBuilderCache.release(sb2));
        } catch (Exception e) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("group show summary error ");
            sb3.append(e);
            com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb3));
        }
    }
}
