package com.umeng.mc;

import android.content.Context;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseCorruptException;
import android.os.Build;
import android.text.TextUtils;
import android.util.Base64;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class o {
    public static Context a;
    public static String b;
    public List<String> c;
    public List<Integer> d;

    public enum a {
        BEGIN,
        END,
        NEWSESSION
    }

    /* renamed from: com_umeng_mc_o_-1664089469_android_database_Cursor_getColumnIndex, reason: not valid java name */
    public static int m1092x2a77466(Cursor cursor, String str) {
        if (HeliosOptimize.shouldSkip(104503, cursor)) {
            return cursor.getColumnIndex(str);
        }
        Object[] objArr = {str};
        if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
            return cursor.getColumnIndex(str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
        extraInfo.setHashTokenValue(-1664089469);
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

    public static int com_umeng_mc_o_990729985_android_database_Cursor_getColumnIndex(Cursor cursor, String str) {
        if (HeliosOptimize.shouldSkip(104503, cursor)) {
            return cursor.getColumnIndex(str);
        }
        Object[] objArr = {str};
        if (HeliosOptimize.shouldSkip(104503, cursor, objArr)) {
            return cursor.getColumnIndex(str);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;)I");
        extraInfo.setHashTokenValue(990729985);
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

    public static class b {
        public static final o a = new o();
    }

    public void b() {
        this.c.clear();
    }

    public static o a() {
        o oVar = b.a;
        if (a == null) {
            a = Util.a;
            oVar.c();
        }
        return oVar;
    }

    public o() {
        this.c = new ArrayList();
        this.d = new ArrayList();
    }

    private void c() {
        synchronized (this) {
            d();
            this.c.clear();
            this.d.clear();
        }
    }

    private void d() {
        try {
            if (TextUtils.isEmpty(b)) {
                SharedPreferences sharedPreferencesC = Util.c();
                String string = sharedPreferencesC.getString("ek__id", null);
                if (TextUtils.isEmpty(string)) {
                    string = Util.d();
                    sharedPreferencesC.edit().putString("ek__id", string).commit();
                }
                if (!TextUtils.isEmpty(string)) {
                    String strSubstring = string.substring(1, 9);
                    StringBuilder sb = new StringBuilder();
                    for (int i = 0; i < strSubstring.length(); i++) {
                        char cCharAt = strSubstring.charAt(i);
                        if (Character.isDigit(cCharAt)) {
                            if (Integer.parseInt(Character.toString(cCharAt)) == 0) {
                                sb.append(0);
                            } else {
                                sb.append(10 - Integer.parseInt(Character.toString(cCharAt)));
                            }
                        } else {
                            sb.append(cCharAt);
                        }
                    }
                    b = sb.toString();
                }
                if (!TextUtils.isEmpty(b)) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(b);
                    StringBuilder sb3 = new StringBuilder(b);
                    sb3.reverse();
                    sb2.append((Object) sb3);
                    b = StringBuilderCache.release(sb2);
                    String string2 = sharedPreferencesC.getString("ek_key", null);
                    if (TextUtils.isEmpty(string2)) {
                        sharedPreferencesC.edit().putString("ek_key", b("umeng+")).commit();
                    } else if (!"umeng+".equals(c(string2))) {
                        b(true);
                    }
                }
            }
        } catch (Throwable unused) {
        }
    }

    public JSONObject a(boolean z) {
        b();
        JSONObject jSONObject = new JSONObject();
        a(jSONObject, z);
        return jSONObject;
    }

    public String b(String str) {
        try {
            if (!TextUtils.isEmpty(b)) {
                return Base64.encodeToString(Util.a(str.getBytes(), b.getBytes()), 0);
            }
            return str;
        } catch (Exception unused) {
            return null;
        }
    }

    public String c(String str) {
        try {
            if (!TextUtils.isEmpty(b)) {
                return new String(Util.b(Base64.decode(str.getBytes(), 0), b.getBytes()));
            }
            return str;
        } catch (Exception unused) {
            if (Build.VERSION.SDK_INT >= 29 && !TextUtils.isEmpty(str)) {
                return str;
            }
            return null;
        }
    }

    public long a(String str) throws Throwable {
        SQLiteDatabase sQLiteDatabaseA;
        Cursor cursorA = null;
        long j = 0;
        try {
            try {
                sQLiteDatabaseA = m.a(a).a();
            } catch (Exception unused) {
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            sQLiteDatabaseA.beginTransaction();
            cursorA = a("__sd", sQLiteDatabaseA, new String[]{"__f"}, "__ii=? ", new String[]{str}, null, null, null, null);
            if (cursorA != null) {
                cursorA.moveToFirst();
                j = cursorA.getLong(com_umeng_mc_o_990729985_android_database_Cursor_getColumnIndex(cursorA, "__f"));
                cursorA.close();
            }
        } catch (Exception unused2) {
            if (cursorA != null) {
                cursorA.close();
            }
            if (sQLiteDatabaseA != null) {
            }
        } catch (Throwable th2) {
            th = th2;
            if (cursorA != null) {
                try {
                    cursorA.close();
                } catch (Exception unused3) {
                    m.a(a).b();
                    throw th;
                }
            }
            if (sQLiteDatabaseA != null) {
                sQLiteDatabaseA.endTransaction();
            }
            m.a(a).b();
            throw th;
        }
        sQLiteDatabaseA.endTransaction();
        m.a(a).b();
        return j;
    }

    public void b(boolean z) {
        SQLiteDatabase sQLiteDatabaseA = null;
        try {
            try {
                sQLiteDatabaseA = m.a(a).a();
                sQLiteDatabaseA.beginTransaction();
                if (!z) {
                    if (this.c.size() > 0) {
                        for (int i = 0; i < this.c.size(); i++) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("delete from __sd where __ii=\"");
                            sb.append(this.c.get(i));
                            sb.append("\"");
                            sQLiteDatabaseA.execSQL(StringBuilderCache.release(sb));
                        }
                    }
                } else {
                    sQLiteDatabaseA.execSQL("delete from __sd");
                }
                sQLiteDatabaseA.setTransactionSuccessful();
            } finally {
                if (sQLiteDatabaseA != null) {
                    try {
                        sQLiteDatabaseA.endTransaction();
                    } catch (Throwable unused) {
                    }
                }
                m.a(a).b();
            }
        } catch (SQLiteDatabaseCorruptException unused2) {
            n.a(a);
            if (sQLiteDatabaseA != null) {
            }
        } catch (Throwable unused3) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:67:0x0107 A[PHI: r1 r13 r14
      0x0107: PHI (r1v6 java.lang.String) = (r1v3 java.lang.String), (r1v4 java.lang.String), (r1v7 java.lang.String) binds: [B:44:0x00f3, B:51:0x0104, B:50:0x0102] A[DONT_GENERATE, DONT_INLINE]
      0x0107: PHI (r13v5 android.database.sqlite.SQLiteDatabase) = 
      (r13v3 android.database.sqlite.SQLiteDatabase)
      (r13v4 android.database.sqlite.SQLiteDatabase)
      (r13v6 android.database.sqlite.SQLiteDatabase)
     binds: [B:44:0x00f3, B:51:0x0104, B:50:0x0102] A[DONT_GENERATE, DONT_INLINE]
      0x0107: PHI (r14v4 android.database.Cursor) = (r14v2 android.database.Cursor), (r14v3 android.database.Cursor), (r14v5 android.database.Cursor) binds: [B:44:0x00f3, B:51:0x0104, B:50:0x0102] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0104 A[EXC_TOP_SPLITTER, PHI: r1 r13 r14
      0x0104: PHI (r1v4 java.lang.String) = (r1v3 java.lang.String), (r1v7 java.lang.String) binds: [B:44:0x00f3, B:50:0x0102] A[DONT_GENERATE, DONT_INLINE]
      0x0104: PHI (r13v4 android.database.sqlite.SQLiteDatabase) = (r13v3 android.database.sqlite.SQLiteDatabase), (r13v6 android.database.sqlite.SQLiteDatabase) binds: [B:44:0x00f3, B:50:0x0102] A[DONT_GENERATE, DONT_INLINE]
      0x0104: PHI (r14v3 android.database.Cursor) = (r14v2 android.database.Cursor), (r14v5 android.database.Cursor) binds: [B:44:0x00f3, B:50:0x0102] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private java.lang.String a(org.json.JSONObject r22, boolean r23) {
        /*
            Method dump skipped, instructions count: 294
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.umeng.mc.o.a(org.json.JSONObject, boolean):java.lang.String");
    }

    private void a(String str, JSONObject jSONObject, SQLiteDatabase sQLiteDatabase) {
        try {
            long jOptLong = jSONObject.optLong("__f");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("update  __sd set __f=\"");
            sb.append(String.valueOf(jOptLong));
            sb.append("\" where ");
            sb.append("__ii");
            sb.append("=\"");
            sb.append(str);
            sb.append("\"");
            sQLiteDatabase.execSQL(StringBuilderCache.release(sb));
        } catch (Throwable unused) {
        }
    }

    private void b(String str, JSONObject jSONObject, SQLiteDatabase sQLiteDatabase) {
        long jLongValue;
        try {
            long jLongValue2 = ((Long) jSONObject.opt("__f")).longValue();
            Object objOpt = jSONObject.opt("__g");
            if (objOpt != null && (objOpt instanceof Long)) {
                jLongValue = ((Long) objOpt).longValue();
            } else {
                jLongValue = 0;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("update __sd set __f=\"");
            sb.append(jLongValue2);
            sb.append("\", ");
            sb.append("__g");
            sb.append("=\"");
            sb.append(jLongValue);
            sb.append("\", ");
            sb.append("__ii");
            sb.append("=\"");
            sb.append(str);
            sb.append("\"");
            sQLiteDatabase.execSQL(StringBuilderCache.release(sb));
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x006a, code lost:
    
        if (r5 == null) goto L30;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean a(java.lang.String r9, org.json.JSONObject r10, com.umeng.mc.o.a r11) {
        /*
            r8 = this;
            java.lang.String r6 = "__e"
            r7 = 0
            if (r10 != 0) goto L6
            return r7
        L6:
            r5 = 0
            android.content.Context r0 = com.umeng.mc.o.a     // Catch: android.database.sqlite.SQLiteDatabaseCorruptException -> L51 java.lang.Throwable -> L6a
            com.umeng.mc.m r0 = com.umeng.mc.m.a(r0)     // Catch: android.database.sqlite.SQLiteDatabaseCorruptException -> L51 java.lang.Throwable -> L6a
            android.database.sqlite.SQLiteDatabase r4 = r0.a()     // Catch: android.database.sqlite.SQLiteDatabaseCorruptException -> L51 java.lang.Throwable -> L6a
            r4.beginTransaction()     // Catch: android.database.sqlite.SQLiteDatabaseCorruptException -> L50 java.lang.Throwable -> L69
            com.umeng.mc.o$a r0 = com.umeng.mc.o.a.BEGIN     // Catch: android.database.sqlite.SQLiteDatabaseCorruptException -> L50 java.lang.Throwable -> L69
            if (r11 != r0) goto L3c
            java.lang.Object r0 = r10.opt(r6)     // Catch: android.database.sqlite.SQLiteDatabaseCorruptException -> L50 java.lang.Throwable -> L69
            java.lang.Long r0 = (java.lang.Long) r0     // Catch: android.database.sqlite.SQLiteDatabaseCorruptException -> L50 java.lang.Throwable -> L69
            long r2 = r0.longValue()     // Catch: android.database.sqlite.SQLiteDatabaseCorruptException -> L50 java.lang.Throwable -> L69
            android.content.ContentValues r1 = new android.content.ContentValues     // Catch: android.database.sqlite.SQLiteDatabaseCorruptException -> L50 java.lang.Throwable -> L69
            r1.<init>()     // Catch: android.database.sqlite.SQLiteDatabaseCorruptException -> L50 java.lang.Throwable -> L69
            java.lang.String r0 = "__ii"
            r1.put(r0, r9)     // Catch: android.database.sqlite.SQLiteDatabaseCorruptException -> L50 java.lang.Throwable -> L69
            java.lang.String r0 = java.lang.String.valueOf(r2)     // Catch: android.database.sqlite.SQLiteDatabaseCorruptException -> L50 java.lang.Throwable -> L69
            r1.put(r6, r0)     // Catch: android.database.sqlite.SQLiteDatabaseCorruptException -> L50 java.lang.Throwable -> L69
            java.lang.String r0 = "__sd"
            r4.insert(r0, r5, r1)     // Catch: android.database.sqlite.SQLiteDatabaseCorruptException -> L50 java.lang.Throwable -> L69
        L38:
            r4.setTransactionSuccessful()     // Catch: android.database.sqlite.SQLiteDatabaseCorruptException -> L50 java.lang.Throwable -> L69
            goto L4c
        L3c:
            com.umeng.mc.o$a r0 = com.umeng.mc.o.a.END     // Catch: android.database.sqlite.SQLiteDatabaseCorruptException -> L50 java.lang.Throwable -> L69
            if (r11 != r0) goto L44
            r8.b(r9, r10, r4)     // Catch: android.database.sqlite.SQLiteDatabaseCorruptException -> L50 java.lang.Throwable -> L69
            goto L38
        L44:
            com.umeng.mc.o$a r0 = com.umeng.mc.o.a.NEWSESSION     // Catch: android.database.sqlite.SQLiteDatabaseCorruptException -> L50 java.lang.Throwable -> L69
            if (r11 != r0) goto L38
            r8.a(r9, r10, r4)     // Catch: android.database.sqlite.SQLiteDatabaseCorruptException -> L50 java.lang.Throwable -> L69
            goto L38
        L4c:
            r4.endTransaction()     // Catch: java.lang.Throwable -> L6f
            goto L6f
        L50:
            r5 = r4
        L51:
            android.content.Context r0 = com.umeng.mc.o.a     // Catch: java.lang.Throwable -> L59
            com.umeng.mc.n.a(r0)     // Catch: java.lang.Throwable -> L59
            if (r5 == 0) goto L6f
            goto L6c
        L59:
            r1 = move-exception
            if (r5 == 0) goto L5f
            r5.endTransaction()     // Catch: java.lang.Throwable -> L5f
        L5f:
            android.content.Context r0 = com.umeng.mc.o.a
            com.umeng.mc.m r0 = com.umeng.mc.m.a(r0)
            r0.b()
            throw r1
        L69:
            r5 = r4
        L6a:
            if (r5 == 0) goto L6f
        L6c:
            r5.endTransaction()     // Catch: java.lang.Throwable -> L6f
        L6f:
            android.content.Context r0 = com.umeng.mc.o.a
            com.umeng.mc.m r0 = com.umeng.mc.m.a(r0)
            r0.b()
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.umeng.mc.o.a(java.lang.String, org.json.JSONObject, com.umeng.mc.o$a):boolean");
    }

    private Cursor a(String str, SQLiteDatabase sQLiteDatabase, String[] strArr, String str2, String[] strArr2, String str3, String str4, String str5, String str6) {
        if (sQLiteDatabase == null) {
            return null;
        }
        try {
            if (!sQLiteDatabase.isOpen()) {
                return null;
            }
            return sQLiteDatabase.query(str, strArr, str2, strArr2, str3, str4, str5, str6);
        } catch (Throwable unused) {
            return null;
        }
    }
}
