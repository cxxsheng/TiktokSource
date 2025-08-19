package com.umeng.mc;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.umeng.mc.e;
import com.umeng.mc.j;
import com.umeng.mc.o;
import com.umeng.message.common.UPLog;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class k implements e.a, j.a {
    public static String a;
    public static boolean b;
    public static long c;

    public static class a {
        public static final k a = new k();
    }

    public static k a() {
        return a.a;
    }

    public k() {
        j.a().a(this);
    }

    private String a(Context context) {
        String strB = j.a().b(context);
        try {
            c.a().a((Object) null);
        } catch (Throwable unused) {
        }
        return strB;
    }

    @Override // com.umeng.mc.e.a
    public void a(Object obj, int i) {
        if (i != 101) {
            if (i == 102) {
                b(Util.a, obj);
                return;
            }
            return;
        }
        a(Util.a, obj);
    }

    private void a(String str, long j) {
        SharedPreferences sharedPreferencesC = Util.c();
        if (sharedPreferencesC == null) {
            return;
        }
        long j2 = sharedPreferencesC.getLong("session_end_time", 0L);
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("__ii", str);
            jSONObject.put("__e", j);
            jSONObject.put("__f", j2);
            o.a().a(str, jSONObject, o.a.NEWSESSION);
        } catch (Throwable unused) {
        }
    }

    public void b(Context context, Object obj) {
        try {
            long jLongValue = ((Long) obj).longValue();
            SharedPreferences sharedPreferencesC = Util.c();
            if (sharedPreferencesC != null && sharedPreferencesC.getLong("a_start_time", 0L) != 0) {
                SharedPreferences.Editor editorEdit = sharedPreferencesC.edit();
                if (g.a()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("[SessionTracker] onEndSessionInternal: write activity end time = ");
                    sb.append(jLongValue);
                    UPLog.f("MC", StringBuilderCache.release(sb));
                }
                editorEdit.putLong("a_end_time", jLongValue);
                editorEdit.putLong("session_end_time", jLongValue);
                editorEdit.commit();
            }
        } catch (Throwable unused) {
        }
    }

    public void a(Context context, Object obj) {
        long jCurrentTimeMillis;
        SharedPreferences.Editor editorEdit;
        try {
            if (obj != null) {
                jCurrentTimeMillis = ((Long) obj).longValue();
            } else {
                jCurrentTimeMillis = System.currentTimeMillis();
            }
            SharedPreferences sharedPreferencesC = Util.c();
            if (sharedPreferencesC == null || (editorEdit = sharedPreferencesC.edit()) == null) {
                return;
            }
            c = sharedPreferencesC.getLong("a_end_time", 0L);
            if (j.a().c(context)) {
                b = true;
                editorEdit.putLong("session_start_time", jCurrentTimeMillis);
                editorEdit.commit();
                j.a().a(context);
            } else {
                b = false;
            }
            if (b) {
                b = false;
                a = a(context);
                if (g.a()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("[SessionTracker] Start new session: ");
                    sb.append(a);
                    UPLog.f("MC", StringBuilderCache.release(sb));
                    return;
                }
                return;
            }
            a = sharedPreferencesC.getString("session_id", null);
            editorEdit.putLong("a_start_time", jCurrentTimeMillis);
            editorEdit.putLong("a_end_time", 0L);
            editorEdit.commit();
            if (g.a()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[SessionTracker] Extend current session: ");
                sb2.append(a);
                UPLog.f("MC", StringBuilderCache.release(sb2));
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.umeng.mc.j.a
    public void a(String str, long j, long j2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        a(str, j);
    }

    private void a(Context context, String str, long j, long j2) throws JSONException {
        if (TextUtils.isEmpty(a)) {
            a = j.a().b();
        }
        if (!TextUtils.isEmpty(str) && !str.equals(a)) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("__e", j);
                o.a().a(str, jSONObject, o.a.BEGIN);
            } catch (Exception unused) {
            }
            a = str;
        }
    }

    @Override // com.umeng.mc.j.a
    public void a(String str, String str2, long j, long j2) throws JSONException {
        a(Util.a, str2, j, j2);
        if (g.a()) {
            UPLog.f("MC", "[SessionTracker] saveSessionToDB: complete.");
        }
    }
}
