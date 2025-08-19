package com.huawei.updatesdk.a.a.c.b;

import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;

/* loaded from: classes3.dex */
public class a {
    public static final Uri a = Uri.parse("content://telephony/carriers/preferapn");
    public static final Uri b = Uri.parse("content://telephony/carriers/preferapn/0");
    public static final Uri c = Uri.parse("content://telephony/carriers/preferapn/1");

    /* renamed from: com.huawei.updatesdk.a.a.c.b.a$a, reason: collision with other inner class name */
    public static class C0161a {
        public String a;
        public String b;
        public String c;

        public String a() {
            return this.a;
        }

        public void a(String str) {
            this.a = str;
        }

        public String b() {
            return this.b;
        }

        public void b(String str) {
            this.b = str;
        }

        public void c(String str) {
            this.c = str;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x006e A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x006f A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.huawei.updatesdk.a.a.c.b.a.C0161a a(android.content.Context r6) throws java.lang.Throwable {
        /*
            java.lang.String r3 = "ApnUtil"
            com.huawei.updatesdk.a.a.c.b.a$a r4 = new com.huawei.updatesdk.a.a.c.b.a$a
            r4.<init>()
            r5 = 0
            boolean r0 = com.huawei.updatesdk.a.a.c.b.a.b.b()     // Catch: java.lang.Exception -> L5c java.lang.SecurityException -> L70 java.lang.Throwable -> L77
            if (r0 == 0) goto L13
            android.database.Cursor r2 = d(r6)     // Catch: java.lang.Exception -> L5c java.lang.SecurityException -> L70 java.lang.Throwable -> L77
            goto L17
        L13:
            android.database.Cursor r2 = c(r6)     // Catch: java.lang.Exception -> L5c java.lang.SecurityException -> L70 java.lang.Throwable -> L77
        L17:
            if (r2 != 0) goto L1a
            return r5
        L1a:
            boolean r0 = r2.moveToNext()     // Catch: java.lang.Throwable -> L54 java.lang.Exception -> L57 java.lang.SecurityException -> L59
            if (r0 == 0) goto L50
            java.lang.String r0 = "_id"
            int r0 = m725x2b8b609d(r2, r0)     // Catch: java.lang.Throwable -> L54 java.lang.Exception -> L57 java.lang.SecurityException -> L59
            java.lang.String r0 = r2.getString(r0)     // Catch: java.lang.Throwable -> L54 java.lang.Exception -> L57 java.lang.SecurityException -> L59
            r4.a(r0)     // Catch: java.lang.Throwable -> L54 java.lang.Exception -> L57 java.lang.SecurityException -> L59
            java.lang.String r0 = "name"
            int r0 = m725x2b8b609d(r2, r0)     // Catch: java.lang.Throwable -> L54 java.lang.Exception -> L57 java.lang.SecurityException -> L59
            java.lang.String r0 = r2.getString(r0)     // Catch: java.lang.Throwable -> L54 java.lang.Exception -> L57 java.lang.SecurityException -> L59
            r4.c(r0)     // Catch: java.lang.Throwable -> L54 java.lang.Exception -> L57 java.lang.SecurityException -> L59
            java.lang.String r0 = "apn"
            int r0 = m725x2b8b609d(r2, r0)     // Catch: java.lang.Throwable -> L54 java.lang.Exception -> L57 java.lang.SecurityException -> L59
            java.lang.String r1 = r2.getString(r0)     // Catch: java.lang.Throwable -> L54 java.lang.Exception -> L57 java.lang.SecurityException -> L59
            java.util.Locale r0 = java.util.Locale.getDefault()     // Catch: java.lang.Throwable -> L54 java.lang.Exception -> L57 java.lang.SecurityException -> L59
            java.lang.String r0 = r1.toLowerCase(r0)     // Catch: java.lang.Throwable -> L54 java.lang.Exception -> L57 java.lang.SecurityException -> L59
            r4.b(r0)     // Catch: java.lang.Throwable -> L54 java.lang.Exception -> L57 java.lang.SecurityException -> L59
            goto L1a
        L50:
            r2.close()
            goto L68
        L54:
            r0 = move-exception
            r5 = r2
            goto L7d
        L57:
            r1 = move-exception
            goto L5e
        L59:
            r1 = move-exception
            r5 = r2
            goto L71
        L5c:
            r1 = move-exception
            r2 = r5
        L5e:
            java.lang.String r0 = "getDefaultAPN, Exception: "
            com.huawei.updatesdk.a.a.b.a.a.a.a(r3, r0, r1)     // Catch: java.lang.Throwable -> L79
            if (r2 == 0) goto L68
            r2.close()
        L68:
            java.lang.String r0 = r4.a()
            if (r0 != 0) goto L6f
            return r5
        L6f:
            return r4
        L70:
            r1 = move-exception
        L71:
            java.lang.String r0 = "getDefaultAPN, SecurityException: "
            com.huawei.updatesdk.a.a.b.a.a.a.a(r3, r0, r1)     // Catch: java.lang.Throwable -> L77
            throw r1     // Catch: java.lang.Throwable -> L77
        L77:
            r0 = move-exception
            goto L7b
        L79:
            r0 = move-exception
            r5 = r2
        L7b:
            if (r5 == 0) goto L80
        L7d:
            r5.close()
        L80:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.huawei.updatesdk.a.a.c.b.a.a(android.content.Context):com.huawei.updatesdk.a.a.c.b.a$a");
    }

    public static boolean b(Context context) {
        try {
            C0161a c0161aA = a(context);
            if (c0161aA == null) {
                return true;
            }
            if (c0161aA.b() != null) {
                if (c0161aA.b().contains("wap")) {
                    return true;
                }
            }
            return false;
        } catch (SecurityException e) {
            com.huawei.updatesdk.a.a.b.a.a.a.a("ApnUtil", "isWap(), SecurityException: ", e);
            return false;
        }
    }

    public static Cursor c(Context context) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(context.getContentResolver(), a, null, null, null, null);
    }

    /* renamed from: com_huawei_updatesdk_a_a_c_b_a_-114457034_android_database_Cursor_getColumnIndex, reason: not valid java name */
    public static int m725x2b8b609d(Cursor cursor, String str) {
        if (HeliosOptimize.shouldSkip(104503, cursor)) {
            return cursor.getColumnIndex(str);
        }
        Object[] objArr = {str};
        if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
            return cursor.getColumnIndex(str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
        extraInfo.setHashTokenValue(-114457034);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, "int", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Integer) resultPreInvoke.getReturnValue()).intValue();
        }
        int columnIndex = cursor.getColumnIndex(str);
        heliosApiHook.postInvoke(104503, "android/database/Cursor", "getColumnIndex", cursor, objArr, Integer.valueOf(columnIndex), extraInfo, true);
        return columnIndex;
    }

    public static Cursor d(Context context) {
        Cursor cursorF;
        if (com.huawei.updatesdk.a.a.c.b.a.b.a().a() == 0) {
            Cursor cursorF2 = f(context);
            if (cursorF2 != null) {
                return cursorF2;
            }
            cursorF = e(context);
        } else {
            Cursor cursorE = e(context);
            if (cursorE != null) {
                return cursorE;
            }
            cursorF = f(context);
        }
        return cursorF == null ? c(context) : cursorF;
    }

    public static Cursor e(Context context) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(context.getContentResolver(), c, null, null, null, null);
    }

    public static Cursor f(Context context) {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(context.getContentResolver(), b, null, null, null, null);
    }
}
