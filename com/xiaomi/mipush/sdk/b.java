package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class b {
    public static volatile b a;

    /* renamed from: a, reason: collision with other field name */
    public Context f142a;

    /* renamed from: a, reason: collision with other field name */
    public a f143a;

    /* renamed from: a, reason: collision with other field name */
    public String f144a;

    /* renamed from: a, reason: collision with other field name */
    public Map<String, a> f145a;

    /* renamed from: a, reason: collision with other method in class */
    public void m1150a(String str) {
        SharedPreferences.Editor editorEdit = a(this.f142a).edit();
        editorEdit.putString("vName", str);
        editorEdit.commit();
        this.f143a.e = str;
    }

    public a a(String str) {
        if (this.f145a.containsKey(str)) {
            return this.f145a.get(str);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hybrid_app_info_");
        sb.append(str);
        String strRelease = StringBuilderCache.release(sb);
        SharedPreferences sharedPreferencesA = a(this.f142a);
        if (!sharedPreferencesA.contains(strRelease)) {
            return null;
        }
        a aVarA = a.a(this.f142a, sharedPreferencesA.getString(strRelease, ""));
        this.f145a.put(strRelease, aVarA);
        return aVarA;
    }

    public void a(String str, a aVar) {
        this.f145a.put(str, aVar);
        String strA = a.a(aVar);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hybrid_app_info_");
        sb.append(str);
        a(this.f142a).edit().putString(StringBuilderCache.release(sb), strA).commit();
    }

    public void a(boolean z) {
        this.f143a.a(z);
        a(this.f142a).edit().putBoolean("paused", z).commit();
    }

    public void a(int i) {
        this.f143a.a(i);
        a(this.f142a).edit().putInt("envType", i).commit();
    }

    /* renamed from: c, reason: collision with other method in class */
    public String m1155c() {
        return this.f143a.c;
    }

    public String d() {
        return this.f143a.d;
    }

    /* renamed from: e, reason: collision with other method in class */
    public boolean m1158e() {
        return this.f143a.f149b;
    }

    public String f() {
        return this.f143a.h;
    }

    public static class a {

        /* renamed from: a, reason: collision with other field name */
        public Context f146a;

        /* renamed from: a, reason: collision with other field name */
        public String f147a;
        public String b;

        /* renamed from: b, reason: collision with other field name */
        public boolean f149b;
        public String c;
        public String d;
        public String e;
        public String f;
        public String g;
        public String h;

        /* renamed from: a, reason: collision with other field name */
        public boolean f148a = true;
        public int a = 1;

        private String a() {
            Context context = this.f146a;
            return com.xiaomi.push.g.m1527a(context, context.getPackageName());
        }

        /* renamed from: a, reason: collision with other method in class */
        public boolean m1161a() {
            return m1162a(this.f147a, this.b);
        }

        public void b() {
            this.f148a = false;
            b.a(this.f146a).edit().putBoolean("valid", this.f148a).commit();
        }

        /* renamed from: a, reason: collision with other method in class */
        public void m1160a() {
            b.a(this.f146a).edit().clear().commit();
            this.f147a = null;
            this.b = null;
            this.c = null;
            this.d = null;
            this.f = null;
            this.e = null;
            this.f148a = false;
            this.f149b = false;
            this.h = null;
            this.a = 1;
        }

        public void a(boolean z) {
            this.f149b = z;
        }

        public void a(int i) {
            this.a = i;
        }

        public a(Context context) {
            this.f146a = context;
        }

        public static String a(a aVar) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("appId", aVar.f147a);
                jSONObject.put("appToken", aVar.b);
                jSONObject.put("regId", aVar.c);
                jSONObject.put("regSec", aVar.d);
                jSONObject.put("devId", aVar.f);
                jSONObject.put("vName", aVar.e);
                jSONObject.put("valid", aVar.f148a);
                jSONObject.put("paused", aVar.f149b);
                jSONObject.put("envType", aVar.a);
                jSONObject.put("regResource", aVar.g);
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            } catch (Throwable th) {
                com.xiaomi.channel.commonutils.logger.b.a(th);
                return null;
            }
        }

        public void a(String str, String str2) {
            this.c = str;
            this.d = str2;
            this.f = com.xiaomi.push.i.h(this.f146a);
            this.e = a();
            this.f148a = true;
        }

        /* renamed from: a, reason: collision with other method in class */
        public boolean m1162a(String str, String str2) {
            boolean z;
            boolean zEquals = TextUtils.equals(this.f147a, str);
            boolean zEquals2 = TextUtils.equals(this.b, str2);
            boolean z2 = !TextUtils.isEmpty(this.c);
            boolean z3 = !TextUtils.isEmpty(this.d);
            if (!TextUtils.isEmpty(com.xiaomi.push.i.b(this.f146a)) && !TextUtils.equals(this.f, com.xiaomi.push.i.h(this.f146a)) && !TextUtils.equals(this.f, com.xiaomi.push.i.g(this.f146a))) {
                z = false;
            } else {
                z = true;
            }
            if (zEquals && zEquals2 && z2 && z3 && z) {
                return true;
            }
            com.xiaomi.channel.commonutils.logger.b.e(String.format("register invalid, aid=%s;atn=%s;rid=%s;rse=%s;did=%s", Boolean.valueOf(zEquals), Boolean.valueOf(zEquals2), Boolean.valueOf(z2), Boolean.valueOf(z3), Boolean.valueOf(z)));
            return false;
        }

        public static a a(Context context, String str) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                a aVar = new a(context);
                aVar.f147a = JSONObjectProtectorUtils.getString(jSONObject, "appId");
                aVar.b = JSONObjectProtectorUtils.getString(jSONObject, "appToken");
                aVar.c = JSONObjectProtectorUtils.getString(jSONObject, "regId");
                aVar.d = JSONObjectProtectorUtils.getString(jSONObject, "regSec");
                aVar.f = JSONObjectProtectorUtils.getString(jSONObject, "devId");
                aVar.e = JSONObjectProtectorUtils.getString(jSONObject, "vName");
                aVar.f148a = JSONObjectProtectorUtils.getBoolean(jSONObject, "valid");
                aVar.f149b = JSONObjectProtectorUtils.getBoolean(jSONObject, "paused");
                aVar.a = JSONObjectProtectorUtils.getInt(jSONObject, "envType");
                aVar.g = JSONObjectProtectorUtils.getString(jSONObject, "regResource");
                return aVar;
            } catch (Throwable th) {
                com.xiaomi.channel.commonutils.logger.b.a(th);
                return null;
            }
        }

        public void c(String str, String str2, String str3) {
            this.f147a = str;
            this.b = str2;
            this.g = str3;
        }

        public void b(String str, String str2, String str3) {
            this.c = str;
            this.d = str2;
            this.f = com.xiaomi.push.i.h(this.f146a);
            this.e = a();
            this.f148a = true;
            this.h = str3;
            SharedPreferences.Editor editorEdit = b.a(this.f146a).edit();
            editorEdit.putString("regId", str);
            editorEdit.putString("regSec", str2);
            editorEdit.putString("devId", this.f);
            editorEdit.putString("vName", a());
            editorEdit.putBoolean("valid", true);
            editorEdit.putString("appRegion", str3);
            editorEdit.commit();
        }

        public void a(String str, String str2, String str3) {
            this.f147a = str;
            this.b = str2;
            this.g = str3;
            SharedPreferences.Editor editorEdit = b.a(this.f146a).edit();
            editorEdit.putString("appId", this.f147a);
            editorEdit.putString("appToken", str2);
            editorEdit.putString("regResource", str3);
            editorEdit.commit();
        }
    }

    public String b() {
        return this.f143a.b;
    }

    /* renamed from: c, reason: collision with other method in class */
    public boolean m1156c() {
        return this.f143a.m1161a();
    }

    public String e() {
        return this.f143a.g;
    }

    /* renamed from: f, reason: collision with other method in class */
    public boolean m1159f() {
        return !this.f143a.f148a;
    }

    public int a() {
        return this.f143a.a;
    }

    /* renamed from: b, reason: collision with other method in class */
    public boolean m1154b() {
        if (!this.f143a.m1161a()) {
            com.xiaomi.channel.commonutils.logger.b.m1119a("Don't send message before initialization succeeded!");
            return false;
        }
        return true;
    }

    /* renamed from: a, reason: collision with other method in class */
    public String m1148a() {
        return this.f143a.f147a;
    }

    /* renamed from: b, reason: collision with other method in class */
    public void m1153b() {
        this.f143a.b();
    }

    /* renamed from: d, reason: collision with other method in class */
    public boolean m1157d() {
        if (!TextUtils.isEmpty(this.f143a.f147a) && !TextUtils.isEmpty(this.f143a.b) && !TextUtils.isEmpty(this.f143a.c) && !TextUtils.isEmpty(this.f143a.d)) {
            return true;
        }
        return false;
    }

    /* renamed from: a, reason: collision with other method in class */
    public boolean m1151a() {
        Context context = this.f142a;
        return !TextUtils.equals(com.xiaomi.push.g.m1527a(context, context.getPackageName()), this.f143a.e);
    }

    private void c() {
        this.f143a = new a(this.f142a);
        this.f145a = new HashMap();
        SharedPreferences sharedPreferencesA = a(this.f142a);
        this.f143a.f147a = sharedPreferencesA.getString("appId", null);
        this.f143a.b = sharedPreferencesA.getString("appToken", null);
        this.f143a.c = sharedPreferencesA.getString("regId", null);
        this.f143a.d = sharedPreferencesA.getString("regSec", null);
        this.f143a.f = sharedPreferencesA.getString("devId", null);
        if (!TextUtils.isEmpty(this.f143a.f) && com.xiaomi.push.i.a(this.f143a.f)) {
            this.f143a.f = com.xiaomi.push.i.h(this.f142a);
            sharedPreferencesA.edit().putString("devId", this.f143a.f).commit();
        }
        this.f143a.e = sharedPreferencesA.getString("vName", null);
        this.f143a.f148a = sharedPreferencesA.getBoolean("valid", true);
        this.f143a.f149b = sharedPreferencesA.getBoolean("paused", false);
        this.f143a.a = sharedPreferencesA.getInt("envType", 1);
        this.f143a.g = sharedPreferencesA.getString("regResource", null);
        this.f143a.h = sharedPreferencesA.getString("appRegion", null);
    }

    /* renamed from: a, reason: collision with other method in class */
    public void m1149a() {
        this.f143a.m1160a();
    }

    public b(Context context) {
        this.f142a = context;
        c();
    }

    public void b(String str) {
        this.f145a.remove(str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("hybrid_app_info_");
        sb.append(str);
        a(this.f142a).edit().remove(StringBuilderCache.release(sb)).commit();
    }

    public static SharedPreferences a(Context context) {
        return KevaSpAopHook.getSharedPreferences(context, "mipush", 0);
    }

    /* renamed from: a, reason: collision with other method in class */
    public static b m1147a(Context context) {
        if (a == null) {
            synchronized (b.class) {
                if (a == null) {
                    a = new b(context);
                }
            }
        }
        return a;
    }

    public boolean a(String str, String str2) {
        return this.f143a.m1162a(str, str2);
    }

    public void b(String str, String str2, String str3) {
        this.f143a.b(str, str2, str3);
    }

    public void a(String str, String str2, String str3) {
        this.f143a.a(str, str2, str3);
    }

    /* renamed from: a, reason: collision with other method in class */
    public boolean m1152a(String str, String str2, String str3) {
        a aVarA = a(str3);
        if (aVarA != null && TextUtils.equals(str, aVarA.f147a) && TextUtils.equals(str2, aVarA.b)) {
            return true;
        }
        return false;
    }
}
