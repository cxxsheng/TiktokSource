package com.xiaomi.push.service;

import android.app.Notification;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.provider.Settings;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;

/* loaded from: classes3.dex */
public class ag {
    public static final a<String, String, String> a;

    /* renamed from: a, reason: collision with other field name */
    public static Boolean f1018a;

    /* renamed from: a, reason: collision with other field name */
    public static String f1019a;

    /* renamed from: a, reason: collision with other field name */
    public static final String[] f1020a = {"com.mi.globalbrowser", "com.android.browser"};
    public static final a<String, String, String> b;
    public static final a<String, String, String> c;
    public static final a<String, String, String> d;
    public static final a<String, String, String> e;
    public static final a<String, String, String> f;
    public static final a<String, String, String> g;
    public static final a<String, String, String> h;

    public static boolean a() {
        Bundle bundleM1794a;
        if (f1018a == null) {
            if (Build.VERSION.SDK_INT < 30 || (bundleM1794a = f.m1794a("com.xiaomi.xmsf", (String) null)) == null || bundleM1794a.isEmpty()) {
                f1018a = Boolean.FALSE;
            } else {
                f1018a = Boolean.TRUE;
            }
        }
        return f1018a.booleanValue();
    }

    public static String a(Notification notification) {
        Bundle bundle = notification.extras;
        if (bundle == null) {
            return "";
        }
        CharSequence charSequence = bundle.getCharSequence("android.title");
        if (TextUtils.isEmpty(charSequence)) {
            charSequence = notification.extras.getCharSequence("android.title.big");
        }
        if (TextUtils.isEmpty(charSequence)) {
            charSequence = notification.extras.getCharSequence("mipush.customTitle");
        }
        return charSequence != null ? charSequence.toString() : "";
    }

    /* renamed from: a, reason: collision with other method in class */
    public static Notification.Action[] m1769a(Notification notification) {
        Parcelable[] parcelableArray;
        Notification.Action[] actionArr = notification.actions;
        if (actionArr != null) {
            return actionArr;
        }
        Bundle bundle = notification.extras;
        if (bundle == null || (parcelableArray = bundle.getParcelableArray("mipush.customActions")) == null) {
            return null;
        }
        return (Notification.Action[]) Arrays.copyOf(parcelableArray, parcelableArray.length, Notification.Action[].class);
    }

    public static void a(Map<String, String> map, Bundle bundle, String str) {
        if (map == null || bundle == null || TextUtils.isEmpty(str)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("cp map to b fail:");
            sb.append(str);
            com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb));
            return;
        }
        if (TextUtils.isEmpty(map.get(str))) {
            bundle.remove(str);
        } else {
            bundle.putString(str, map.get(str));
        }
    }

    /* renamed from: a, reason: collision with other method in class */
    public static void m1767a(Notification notification, String str) {
        try {
            Bundle bundle = notification.extras;
            if (bundle != null) {
                bundle.putString("target_package", str);
            }
            Object objA = com.xiaomi.push.av.a(notification, "extraNotification");
            if (objA != null) {
                com.xiaomi.push.av.a(objA, "setTargetPkg", str);
            }
        } catch (Exception unused) {
        }
    }

    public static void a(Notification notification, boolean z) {
        try {
            Bundle bundle = notification.extras;
            if (bundle != null) {
                bundle.putBoolean("miui.enableFloat", z);
            }
            Object objA = com.xiaomi.push.av.a(notification, "extraNotification");
            if (objA != null) {
                com.xiaomi.push.av.a(objA, "setEnableFloat", Boolean.valueOf(z));
            }
        } catch (Exception unused) {
        }
    }

    public static void a(Notification notification, int i) {
        try {
            Bundle bundle = notification.extras;
            if (bundle != null) {
                bundle.putInt("miui.messageCount", i);
            }
            Object objA = com.xiaomi.push.av.a(notification, "extraNotification");
            if (objA != null) {
                com.xiaomi.push.av.a(objA, "setMessageCount", Integer.valueOf(i));
            }
        } catch (Exception unused) {
        }
    }

    public static <T> T a(Object obj, String str, T t2) {
        Object obj2 = null;
        try {
            if (obj instanceof Notification) {
                obj2 = (T) a((Notification) obj, str);
            } else if (obj instanceof Map) {
                obj2 = ((Map) obj).get(str);
            } else if (obj instanceof Bundle) {
                obj2 = ((Bundle) obj).get(str);
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("not support get value from classType:");
                sb.append(obj);
                com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb));
            }
        } catch (Exception e2) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("get value error ");
            sb2.append(e2);
            com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb2));
        }
        return obj2 != null ? (T) obj2 : t2;
    }

    public static int a(ContentResolver contentResolver) {
        try {
            return Settings.Global.getInt(contentResolver, "user_aggregate", 0);
        } catch (Exception e2) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("get user aggregate failed, ");
            sb.append(e2);
            com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb));
            return 0;
        }
    }

    public static int a(Context context, String str, String str2, a<String, String, String> aVar) {
        if (aVar == null) {
            return -1;
        }
        try {
            Bundle bundleA = a(context, aVar.b, str, str2, (Bundle) null);
            if (bundleA == null || !bundleA.containsKey(aVar.c)) {
                return -1;
            }
            return bundleA.getBoolean(aVar.c) ? 1 : 0;
        } catch (Exception unused) {
            return -1;
        }
    }

    public static Bundle a(Context context, String str, String str2) {
        try {
            return a(context, a.b, str, str2, (Bundle) null);
        } catch (Exception unused) {
            return null;
        }
    }

    public static boolean a(Context context, String str, String str2, a<String, String, String> aVar, boolean z) {
        if (aVar == null) {
            return false;
        }
        try {
            Bundle bundle = new Bundle();
            bundle.putBoolean(aVar.c, z);
            a(context, aVar.a, str, str2, bundle);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    static {
        String str = "getNotificationSettings";
        a = new a<>(str, str, str);
        String str2 = "canSound";
        b = new a<>("setSound", str2, str2);
        String str3 = "canVibrate";
        c = new a<>("setVibrate", str3, str3);
        String str4 = "canLights";
        d = new a<>("setLights", str4, str4);
        String str5 = "canShowOnKeyguard";
        e = new a<>("setShowOnKeyguard", str5, str5);
        f = new a<>("setFloat", "canFloat", "canShowFloat");
        String str6 = "canShowBadge";
        g = new a<>("setShowBadge", str6, str6);
        String str7 = "canShowOngoing";
        h = new a<>("setShowOngoing", str7, str7);
    }

    public static String a(Object obj) {
        return (String) a(obj, "msg_busi_type", "");
    }

    public static boolean a(Map<String, String> map) {
        return Boolean.parseBoolean((String) a(map, "not_suppress", "true"));
    }

    public static String b(Notification notification) {
        Bundle bundle = notification.extras;
        if (bundle != null) {
            CharSequence charSequence = bundle.getCharSequence("android.text");
            if (TextUtils.isEmpty(charSequence)) {
                charSequence = notification.extras.getCharSequence("android.bigText");
            }
            if (TextUtils.isEmpty(charSequence)) {
                charSequence = notification.extras.getCharSequence("mipush.customContent");
            }
            if (charSequence != null) {
                return charSequence.toString();
            }
            return "";
        }
        return "";
    }

    public static String c(Notification notification) {
        Object objA;
        String string = null;
        try {
            Bundle bundle = notification.extras;
            if (bundle != null) {
                string = bundle.getString("target_package");
            }
            if (TextUtils.isEmpty(string) && (objA = com.xiaomi.push.av.a(notification, "extraNotification")) != null) {
                return (String) com.xiaomi.push.av.a(objA, "getTargetPkg", new Object[0]);
            }
        } catch (Exception unused) {
        }
        return string;
    }

    /* renamed from: a, reason: collision with other method in class */
    public static boolean m1768a(ContentResolver contentResolver) {
        int iA = a(contentResolver);
        if (iA == 1 || iA == 2) {
            return true;
        }
        return false;
    }

    public static int a(Context context, String str) {
        return com.xiaomi.push.g.b(context, str);
    }

    public static <T> T a(Notification notification, String str) {
        Bundle bundle = notification.extras;
        if (bundle != null) {
            try {
                return (T) bundle.get(str);
            } catch (Exception unused) {
                return null;
            }
        }
        return null;
    }

    public static boolean a(Notification.Builder builder, boolean z) {
        int i;
        if (Build.VERSION.SDK_INT >= 26) {
            if (z) {
                i = 2;
            } else {
                i = 1;
            }
            builder.setGroupAlertBehavior(i);
            return true;
        }
        com.xiaomi.channel.commonutils.logger.b.b("not support setGroupAlertBehavior");
        return false;
    }

    public static void b(Notification notification, boolean z) {
        try {
            Bundle bundle = notification.extras;
            if (bundle != null) {
                bundle.putBoolean("miui.enableKeyguard", z);
            }
            Object objA = com.xiaomi.push.av.a(notification, "extraNotification");
            if (objA != null) {
                com.xiaomi.push.av.a(objA, "setEnableKeyguard", Boolean.valueOf(z));
            }
        } catch (Exception unused) {
        }
    }

    public static class a<F, S, T> {
        public F a;
        public S b;
        public T c;

        public a(F f, S s, T t2) {
            this.a = f;
            this.b = s;
            this.c = t2;
        }
    }

    public static void a(Notification notification, int i, int i2) {
        if (notification != null) {
            if (notification.extras == null) {
                notification.extras = new Bundle();
            }
            notification.extras.putInt("is_priority", i);
            notification.extras.putInt("mipush_class", i2);
        }
    }

    public static void a(Context context, String str, Intent intent) {
        if (intent == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        if (!TextUtils.isEmpty(str)) {
            arrayList.add(str);
        }
        arrayList.addAll(Arrays.asList(f1020a));
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            String str2 = (String) arrayList.get(i);
            if (!TextUtils.isEmpty(str2)) {
                Intent intent2 = new Intent(intent);
                intent2.setPackage(str2);
                try {
                    if (context.getPackageManager().resolveActivity(intent2, LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP) != null) {
                        intent.setPackage(str2);
                        break;
                    }
                    continue;
                } catch (Exception e2) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("can't match url intent. ");
                    sb.append(e2);
                    com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb));
                }
            }
        }
        intent.setPackage(intent.getPackage());
    }

    public static Bundle a(Context context, String str, String str2, String str3, Bundle bundle) {
        if (context != null && !TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            Bundle bundle2 = new Bundle();
            bundle2.putString("package", str2);
            if (!TextUtils.isEmpty(str3)) {
                bundle2.putString("channel_id", str3);
            }
            if (bundle != null) {
                bundle2.putAll(bundle);
            }
            return GlobalProxyLancet.com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_call(context.getContentResolver(), Uri.parse("content://statusbar.notification"), str, null, bundle2);
        }
        throw new IllegalArgumentException("call notification provider failed!");
    }
}
