package com.xiaomi.push.service;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.coremedia.iso.boxes.UserBox;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.xiaomi.mipush.sdk.Constants;

/* loaded from: classes3.dex */
public class q {
    public static p a;

    /* renamed from: a, reason: collision with other field name */
    public static a f1104a;

    public interface a {
        void a();
    }

    public static void a(Context context, int i) {
        SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(context, "mipush_account", 0).edit();
        editorEdit.putInt("enc_req_fail_count", i);
        editorEdit.commit();
    }

    public static void a() {
        a aVar = f1104a;
        if (aVar != null) {
            aVar.a();
        }
    }

    public static void a(a aVar) {
        f1104a = aVar;
    }

    /* renamed from: a, reason: collision with other method in class */
    public static boolean m1823a(Context context) {
        return context.getPackageName().equals("com.xiaomi.xmsf");
    }

    public static int a(Context context) {
        return KevaSpAopHook.getSharedPreferences(context, "mipush_account", 0).getInt("enc_req_fail_count", 0);
    }

    /* renamed from: a, reason: collision with other method in class */
    public static String m1821a(Context context) {
        p pVarM1820a = m1820a(context);
        if (pVarM1820a != null && !TextUtils.isEmpty(pVarM1820a.f1103a)) {
            String[] strArrSplit = pVarM1820a.f1103a.split("@");
            if (strArrSplit.length > 0) {
                return strArrSplit[0];
            }
            return null;
        }
        return null;
    }

    /* renamed from: a, reason: collision with other method in class */
    public static synchronized p m1820a(Context context) {
        p pVar = a;
        if (pVar != null) {
            return pVar;
        }
        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(context, "mipush_account", 0);
        String string = sharedPreferences.getString(UserBox.TYPE, null);
        String string2 = sharedPreferences.getString("token", null);
        String string3 = sharedPreferences.getString("security", null);
        String string4 = sharedPreferences.getString(Constants.APP_ID, null);
        String string5 = sharedPreferences.getString("app_token", null);
        String string6 = sharedPreferences.getString(Constants.PACKAGE_NAME, null);
        String string7 = sharedPreferences.getString("device_id", null);
        int i = sharedPreferences.getInt("env_type", 1);
        if (!TextUtils.isEmpty(string7) && com.xiaomi.push.i.a(string7)) {
            string7 = com.xiaomi.push.i.g(context);
            sharedPreferences.edit().putString("device_id", string7).commit();
        }
        if (TextUtils.isEmpty(string) || TextUtils.isEmpty(string2) || TextUtils.isEmpty(string3)) {
            return null;
        }
        String strG = com.xiaomi.push.i.g(context);
        if (!"com.xiaomi.xmsf".equals(context.getPackageName()) && !TextUtils.isEmpty(strG) && !TextUtils.isEmpty(string7) && !string7.equals(strG)) {
            com.xiaomi.channel.commonutils.logger.b.m1119a("read_phone_state permission changes.");
        }
        p pVar2 = new p(string, string2, string3, string4, string5, string6, i);
        a = pVar2;
        return pVar2;
    }

    /* renamed from: a, reason: collision with other method in class */
    public static void m1822a(Context context) {
        KevaSpAopHook.getSharedPreferences(context, "mipush_account", 0).edit().clear().commit();
        a = null;
        a();
    }

    public static String a(Context context, boolean z) {
        String str;
        String strA = b.a(context).a();
        if (z) {
            str = "/pass/v2/register/encrypt";
        } else {
            str = "/pass/v2/register";
        }
        if (com.xiaomi.push.w.b()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("http://10.38.162.35:9085");
            sb.append(str);
            return StringBuilderCache.release(sb);
        }
        if (com.xiaomi.push.m.China.name().equals(strA)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("https://cn.register.xmpush.xiaomi.com");
            sb2.append(str);
            return StringBuilderCache.release(sb2);
        }
        return null;
    }

    public static void a(Context context, p pVar) {
        SharedPreferences.Editor editorEdit = KevaSpAopHook.getSharedPreferences(context, "mipush_account", 0).edit();
        editorEdit.putString(UserBox.TYPE, pVar.f1103a);
        editorEdit.putString("security", pVar.c);
        editorEdit.putString("token", pVar.b);
        editorEdit.putString(Constants.APP_ID, pVar.d);
        editorEdit.putString(Constants.PACKAGE_NAME, pVar.f);
        editorEdit.putString("app_token", pVar.e);
        editorEdit.putString("device_id", com.xiaomi.push.i.g(context));
        editorEdit.putInt("env_type", pVar.a);
        editorEdit.commit();
        a();
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0088 A[Catch: all -> 0x031c, TryCatch #7 {, blocks: (B:4:0x0009, B:6:0x001f, B:8:0x0027, B:10:0x003e, B:11:0x0048, B:14:0x0057, B:17:0x005f, B:20:0x0067, B:22:0x0074, B:27:0x0088, B:28:0x008e, B:30:0x00b8, B:32:0x00c4, B:33:0x00d6, B:35:0x00e0, B:37:0x00e6, B:38:0x00f9, B:40:0x00ff, B:41:0x0104, B:43:0x0128, B:44:0x0132, B:45:0x016a, B:47:0x0170, B:48:0x0176, B:50:0x0185, B:52:0x01b9, B:54:0x01da, B:56:0x01e0, B:58:0x01f7, B:64:0x0206, B:66:0x020c, B:68:0x0212, B:85:0x02c6, B:87:0x02dc, B:91:0x0306, B:93:0x030c, B:94:0x0315, B:89:0x02f1, B:24:0x0080), top: B:106:0x0009, inners: #1, #3, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00b8 A[Catch: all -> 0x031c, TryCatch #7 {, blocks: (B:4:0x0009, B:6:0x001f, B:8:0x0027, B:10:0x003e, B:11:0x0048, B:14:0x0057, B:17:0x005f, B:20:0x0067, B:22:0x0074, B:27:0x0088, B:28:0x008e, B:30:0x00b8, B:32:0x00c4, B:33:0x00d6, B:35:0x00e0, B:37:0x00e6, B:38:0x00f9, B:40:0x00ff, B:41:0x0104, B:43:0x0128, B:44:0x0132, B:45:0x016a, B:47:0x0170, B:48:0x0176, B:50:0x0185, B:52:0x01b9, B:54:0x01da, B:56:0x01e0, B:58:0x01f7, B:64:0x0206, B:66:0x020c, B:68:0x0212, B:85:0x02c6, B:87:0x02dc, B:91:0x0306, B:93:0x030c, B:94:0x0315, B:89:0x02f1, B:24:0x0080), top: B:106:0x0009, inners: #1, #3, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0128 A[Catch: all -> 0x031c, TryCatch #7 {, blocks: (B:4:0x0009, B:6:0x001f, B:8:0x0027, B:10:0x003e, B:11:0x0048, B:14:0x0057, B:17:0x005f, B:20:0x0067, B:22:0x0074, B:27:0x0088, B:28:0x008e, B:30:0x00b8, B:32:0x00c4, B:33:0x00d6, B:35:0x00e0, B:37:0x00e6, B:38:0x00f9, B:40:0x00ff, B:41:0x0104, B:43:0x0128, B:44:0x0132, B:45:0x016a, B:47:0x0170, B:48:0x0176, B:50:0x0185, B:52:0x01b9, B:54:0x01da, B:56:0x01e0, B:58:0x01f7, B:64:0x0206, B:66:0x020c, B:68:0x0212, B:85:0x02c6, B:87:0x02dc, B:91:0x0306, B:93:0x030c, B:94:0x0315, B:89:0x02f1, B:24:0x0080), top: B:106:0x0009, inners: #1, #3, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0170 A[Catch: all -> 0x031c, TRY_LEAVE, TryCatch #7 {, blocks: (B:4:0x0009, B:6:0x001f, B:8:0x0027, B:10:0x003e, B:11:0x0048, B:14:0x0057, B:17:0x005f, B:20:0x0067, B:22:0x0074, B:27:0x0088, B:28:0x008e, B:30:0x00b8, B:32:0x00c4, B:33:0x00d6, B:35:0x00e0, B:37:0x00e6, B:38:0x00f9, B:40:0x00ff, B:41:0x0104, B:43:0x0128, B:44:0x0132, B:45:0x016a, B:47:0x0170, B:48:0x0176, B:50:0x0185, B:52:0x01b9, B:54:0x01da, B:56:0x01e0, B:58:0x01f7, B:64:0x0206, B:66:0x020c, B:68:0x0212, B:85:0x02c6, B:87:0x02dc, B:91:0x0306, B:93:0x030c, B:94:0x0315, B:89:0x02f1, B:24:0x0080), top: B:106:0x0009, inners: #1, #3, #6 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x01b5  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0201 A[DONT_GENERATE] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0203  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0306 A[Catch: all -> 0x031c, TryCatch #7 {, blocks: (B:4:0x0009, B:6:0x001f, B:8:0x0027, B:10:0x003e, B:11:0x0048, B:14:0x0057, B:17:0x005f, B:20:0x0067, B:22:0x0074, B:27:0x0088, B:28:0x008e, B:30:0x00b8, B:32:0x00c4, B:33:0x00d6, B:35:0x00e0, B:37:0x00e6, B:38:0x00f9, B:40:0x00ff, B:41:0x0104, B:43:0x0128, B:44:0x0132, B:45:0x016a, B:47:0x0170, B:48:0x0176, B:50:0x0185, B:52:0x01b9, B:54:0x01da, B:56:0x01e0, B:58:0x01f7, B:64:0x0206, B:66:0x020c, B:68:0x0212, B:85:0x02c6, B:87:0x02dc, B:91:0x0306, B:93:0x030c, B:94:0x0315, B:89:0x02f1, B:24:0x0080), top: B:106:0x0009, inners: #1, #3, #6 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static synchronized com.xiaomi.push.service.p a(android.content.Context r19, java.lang.String r20, java.lang.String r21, java.lang.String r22) {
        /*
            Method dump skipped, instructions count: 799
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.service.q.a(android.content.Context, java.lang.String, java.lang.String, java.lang.String):com.xiaomi.push.service.p");
    }
}
