package com.xiaomi.push.service;

import android.app.NotificationChannel;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.SparseArray;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.push.service.ag;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
public class f {
    public static final SparseArray<ag.a<String, String, String>> a;

    /* renamed from: a, reason: collision with other field name */
    public static final int[] f1078a = {1, 2, 4, 8, 16};
    public static final SparseArray<Integer> b;

    public static boolean a(int i, int i2) {
        return i >= 4 || (i2 & 2) > 0 || (i2 & 1) > 0 || (i2 & 8) > 0 || (i2 & 16) > 0;
    }

    public static int a(String str, String str2) {
        int i = m1795a(str, str2, 8) ? 8 : 0;
        if (m1795a(str, str2, 16)) {
            i |= 16;
        }
        if (m1795a(str, str2, 1)) {
            i |= 1;
        }
        if (m1795a(str, str2, 2)) {
            i |= 2;
        }
        return m1795a(str, str2, 4) ? i | 4 : i;
    }

    public static void a(Context context, String str, String str2, int i, String str3, boolean z, int i2) {
        if (com.xiaomi.push.j.m1703a(context) && !TextUtils.isEmpty(str3) && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str)) {
            int iA = com.xiaomi.push.r.a(str3, 0);
            boolean zA = a(i, iA);
            if (z) {
                a(str, str2, iA, i2);
                if (zA) {
                    synchronized (f.class) {
                        a(a(context), iA, str2);
                    }
                    return;
                }
                return;
            }
            synchronized (f.class) {
                SharedPreferences sharedPreferencesA = a(context);
                if (zA || sharedPreferencesA.contains(str2)) {
                    a(sharedPreferencesA, iA, str, str2, i2);
                    if (zA) {
                        a(sharedPreferencesA, iA, str2);
                    } else {
                        a(sharedPreferencesA, str2);
                    }
                }
            }
            return;
        }
        if (com.xiaomi.push.j.m1703a(context)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ChannelPC: can`t setup permission with permissionCode:");
            sb.append(String.valueOf(str3));
            sb.append(" channelId:");
            sb.append(String.valueOf(str2));
            sb.append(" targetPkg:");
            sb.append(str);
            com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb));
        }
    }

    public static void a(String str, String str2, int i, int i2) {
        for (int i3 : f1078a) {
            if ((b.get(i3).intValue() & i2) == 0) {
                a(str, str2, i3, (i & i3) > 0);
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("ChannelPermissions.grantPermission:");
                sb.append(str);
                sb.append(Constants.COLON_SEPARATOR);
                sb.append(str2);
                sb.append(": <");
                sb.append(i3);
                sb.append("> :stoped by userLock");
                com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb));
            }
        }
    }

    public static void a(String str, String str2, int i, boolean z) {
        boolean zA = ag.a(com.xiaomi.push.q.m1712a(), str, str2, a.get(i), z);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChannelPermissions.grantPermission:");
        sb.append(str);
        sb.append(Constants.COLON_SEPARATOR);
        sb.append(str2);
        sb.append(": <");
        sb.append(i);
        sb.append("=");
        sb.append(z);
        sb.append("> :");
        sb.append(zA);
        com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb));
    }

    /* renamed from: a, reason: collision with other method in class */
    public static boolean m1795a(String str, String str2, int i) {
        boolean z = ag.a(com.xiaomi.push.q.m1712a(), str, str2, a.get(i)) == 1;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ChannelPermissions.checkPermission:");
        sb.append(str);
        sb.append(Constants.COLON_SEPARATOR);
        sb.append(str2);
        sb.append(": <");
        sb.append(i);
        sb.append("=");
        sb.append(z);
        sb.append(">");
        com.xiaomi.channel.commonutils.logger.b.m1119a(StringBuilderCache.release(sb));
        return z;
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00a1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int a(android.content.Context r5, java.lang.String r6, android.app.NotificationChannel r7) {
        /*
            int r2 = android.os.Build.VERSION.SDK_INT
            r0 = 26
            r1 = 0
            if (r2 < r0) goto La9
            if (r5 == 0) goto La9
            boolean r0 = android.text.TextUtils.isEmpty(r6)
            if (r0 != 0) goto La9
            if (r7 == 0) goto La9
            int r0 = r7.getImportance()
            r4 = 1
            if (r0 == 0) goto La6
            r2 = 1
        L19:
            boolean r0 = com.xiaomi.push.service.ag.a()
            r3 = 16
            r5 = 4
            r1 = 8
            if (r0 == 0) goto L7d
            java.lang.String r0 = r7.getId()
            android.os.Bundle r4 = m1794a(r6, r0)
            com.xiaomi.push.service.ag$a<java.lang.String, java.lang.String, java.lang.String> r1 = com.xiaomi.push.service.ag.f
            T r0 = r1.c
            java.lang.String r0 = (java.lang.String) r0
            boolean r0 = r4.containsKey(r0)
            if (r0 == 0) goto L49
            T r0 = r1.c
            java.lang.String r0 = (java.lang.String) r0
            boolean r0 = r4.getBoolean(r0)
            if (r0 == 0) goto L7a
            int r0 = r7.getImportance()
            if (r0 < r5) goto L7a
        L48:
            r2 = r2 | r5
        L49:
            com.xiaomi.push.service.ag$a<java.lang.String, java.lang.String, java.lang.String> r1 = com.xiaomi.push.service.ag.e
            T r0 = r1.c
            java.lang.String r0 = (java.lang.String) r0
            boolean r0 = r4.containsKey(r0)
            if (r0 == 0) goto L62
            T r0 = r1.c
            java.lang.String r0 = (java.lang.String) r0
            boolean r0 = r4.getBoolean(r0)
            if (r0 != 0) goto L61
            r3 = 32
        L61:
            r2 = r2 | r3
        L62:
            android.net.Uri r0 = r7.getSound()
            if (r0 == 0) goto L77
            r1 = r2 | 64
        L6a:
            boolean r0 = r7.shouldVibrate()
            if (r0 == 0) goto L74
            r0 = 256(0x100, float:3.59E-43)
        L72:
            r1 = r1 | r0
            return r1
        L74:
            r0 = 512(0x200, float:7.175E-43)
            goto L72
        L77:
            r1 = r2 | 128(0x80, float:1.794E-43)
            goto L6a
        L7a:
            r5 = 8
            goto L48
        L7d:
            java.lang.String r0 = r7.getId()
            int r0 = a(r6, r0, r1)
            if (r0 != r4) goto L9c
            int r0 = r7.getImportance()
            if (r0 < r5) goto L9e
            r2 = r2 | 4
        L8f:
            java.lang.String r0 = r7.getId()
            int r0 = a(r6, r0, r3)
            if (r0 != r4) goto La1
            r2 = r2 | 16
            goto L62
        L9c:
            if (r0 != 0) goto L8f
        L9e:
            r2 = r2 | 8
            goto L8f
        La1:
            if (r0 != 0) goto L62
            r2 = r2 | 32
            goto L62
        La6:
            r2 = 2
            goto L19
        La9:
            java.lang.String r0 = "context|packageName|channel must not be null "
            com.xiaomi.channel.commonutils.logger.b.m1119a(r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.service.f.a(android.content.Context, java.lang.String, android.app.NotificationChannel):int");
    }

    public static void a(SharedPreferences sharedPreferences, List<String> list) {
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        Iterator<String> it = list.iterator();
        while (it.hasNext()) {
            editorEdit.remove(it.next());
        }
        editorEdit.commit();
    }

    static {
        int i = 5;
        a = new SparseArray<ag.a<String, String, String>>(i) { // from class: com.xiaomi.push.service.f.1
            {
                put(1, ag.b);
                put(2, ag.c);
                put(4, ag.d);
                put(8, ag.f);
                put(16, ag.e);
            }
        };
        b = new SparseArray<Integer>(i) { // from class: com.xiaomi.push.service.f.2
            {
                put(1, 32);
                put(2, 16);
                put(4, 8);
                put(8, 4);
                put(16, 2);
            }
        };
    }

    public static SharedPreferences a(Context context) {
        return KevaSpAopHook.getSharedPreferences(context, "ch_permission_cache_file", 0);
    }

    /* renamed from: a, reason: collision with other method in class */
    public static Bundle m1794a(String str, String str2) {
        return ag.a(com.xiaomi.push.q.m1712a(), str, str2);
    }

    public static void a(SharedPreferences sharedPreferences, String str) {
        a(sharedPreferences, new ArrayList<String>(str) { // from class: com.xiaomi.push.service.f.3
            public final /* synthetic */ String a;

            {
                this.a = str;
                add(str);
            }
        });
    }

    public static void a(Context context, String str) {
        List<NotificationChannel> listM1764a;
        if (com.xiaomi.push.j.m1703a(context) && !TextUtils.isEmpty(str) && (listM1764a = af.a(context, str).m1764a()) != null) {
            synchronized (f.class) {
                SharedPreferences sharedPreferencesA = a(context);
                ArrayList arrayList = new ArrayList();
                Iterator<NotificationChannel> it = listM1764a.iterator();
                while (it.hasNext()) {
                    String str2 = (String) com.xiaomi.push.av.a(it.next(), "mId");
                    if (!TextUtils.isEmpty(str2) && sharedPreferencesA.contains(str2)) {
                        arrayList.add(str2);
                    }
                }
                if (arrayList.size() > 0) {
                    a(sharedPreferencesA, arrayList);
                }
            }
        }
    }

    public static int a(String str, String str2, int i) {
        return ag.a(com.xiaomi.push.q.m1712a(), str, str2, a.get(i));
    }

    public static void a(SharedPreferences sharedPreferences, int i, String str) {
        sharedPreferences.edit().putInt(str, i).commit();
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0052  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int a(android.content.Context r4, java.lang.String r5, java.lang.String r6) {
        /*
            int r1 = android.os.Build.VERSION.SDK_INT
            r0 = 26
            r2 = 0
            if (r1 < r0) goto L63
            if (r4 == 0) goto L63
            boolean r0 = android.text.TextUtils.isEmpty(r5)
            if (r0 != 0) goto L63
            com.xiaomi.push.service.af r1 = com.xiaomi.push.service.af.a(r4, r5)
            if (r1 == 0) goto L5d
            java.lang.String r0 = r1.m1763a(r6)
            android.app.NotificationChannel r4 = r1.m1760a(r0)
            if (r4 == 0) goto L57
            int r0 = r4.getImportance()
            r3 = 1
            if (r0 == 0) goto L55
            r2 = 1
        L27:
            java.lang.String r1 = r4.getId()
            r0 = 8
            int r0 = a(r5, r1, r0)
            if (r0 != r3) goto L50
            int r1 = r4.getImportance()
            r0 = 4
            if (r1 < r0) goto L52
            r2 = r2 | 4
        L3c:
            java.lang.String r1 = r4.getId()
            r0 = 16
            int r0 = a(r5, r1, r0)
            if (r0 != r3) goto L4b
            r2 = r2 | 16
        L4a:
            return r2
        L4b:
            if (r0 != 0) goto L4a
            r2 = r2 | 32
            return r2
        L50:
            if (r0 != 0) goto L3c
        L52:
            r2 = r2 | 8
            goto L3c
        L55:
            r2 = 2
            goto L27
        L57:
            java.lang.String r0 = "Channel must not be null"
            com.xiaomi.channel.commonutils.logger.b.m1119a(r0)
            return r2
        L5d:
            java.lang.String r0 = "create NMHelper error"
            com.xiaomi.channel.commonutils.logger.b.m1119a(r0)
            return r2
        L63:
            java.lang.String r0 = "Must greater than or equal android O and context|packageName not be null"
            com.xiaomi.channel.commonutils.logger.b.m1119a(r0)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.service.f.a(android.content.Context, java.lang.String, java.lang.String):int");
    }

    public static void a(SharedPreferences sharedPreferences, int i, String str, String str2, int i2) {
        if (sharedPreferences.getInt(str2, 0) != i) {
            a(str, str2, i, i2);
        }
    }
}
