package com.umeng.mc;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Base64;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.umeng.message.common.UPLog;
import com.umeng.message.common.UPushHelper;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class c {
    public static final Map<String, String> a = new HashMap();
    public static final Object b = new Object();

    public enum b {
        A,
        PR,
        PL
    }

    public c() {
    }

    public static class a {
        public static final c a = new c();
    }

    public static c a() {
        return a.a;
    }

    private boolean i() {
        try {
            SharedPreferences sharedPreferencesC = Util.c();
            if (sharedPreferencesC != null) {
                if (sharedPreferencesC.getLong("ana_is_f", -1L) != 0) {
                    return true;
                }
                return false;
            }
            return false;
        } catch (Throwable unused) {
            return false;
        }
    }

    private void h() {
        SharedPreferences sharedPreferencesC;
        try {
            if (i() && (sharedPreferencesC = Util.c()) != null && sharedPreferencesC.getLong("first_activate_time", 0L) == 0) {
                sharedPreferencesC.edit().putLong("first_activate_time", System.currentTimeMillis()).commit();
            }
        } catch (Throwable unused) {
        }
    }

    public void c() {
        JSONObject jSONObjectG = g();
        if (jSONObjectG.has("ss") || jSONObjectG.has("activate_msg")) {
            if (a((JSONObject) null, jSONObjectG, b.A)) {
                o.a().b(false);
            }
            o.a().b();
        }
    }

    public long d() {
        long jCurrentTimeMillis = 0;
        try {
            SharedPreferences sharedPreferencesC = Util.c();
            if (sharedPreferencesC != null) {
                long j = sharedPreferencesC.getLong("first_activate_time", 0L);
                if (j == 0) {
                    try {
                        jCurrentTimeMillis = System.currentTimeMillis();
                        sharedPreferencesC.edit().putLong("first_activate_time", jCurrentTimeMillis).commit();
                        return jCurrentTimeMillis;
                    } catch (Throwable unused) {
                    }
                }
                return j;
            }
        } catch (Throwable unused2) {
        }
        return jCurrentTimeMillis;
    }

    private JSONObject e() {
        JSONObject jSONObject;
        FileInputStream fileInputStream = null;
        jSONObject = null;
        JSONObject jSONObject2 = null;
        try {
            if (!new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(Util.a), ".imprint").exists()) {
                UPushHelper.safeClose(null);
                return null;
            }
            FileInputStream fileInputStreamOpenFileInput = Util.a.openFileInput(".imprint");
            try {
                byte[] bArrA = Util.a(fileInputStreamOpenFileInput);
                if (bArrA != null && bArrA.length > 1) {
                    jSONObject = new JSONObject();
                    try {
                        jSONObject.put("im", Base64.encodeToString(bArrA, 0));
                        jSONObject2 = jSONObject;
                    } catch (Throwable unused) {
                        fileInputStream = fileInputStreamOpenFileInput;
                        UPushHelper.safeClose(fileInputStream);
                        return jSONObject;
                    }
                }
                UPushHelper.safeClose(fileInputStreamOpenFileInput);
                return jSONObject2;
            } catch (Throwable unused2) {
                jSONObject = null;
            }
        } catch (Throwable unused3) {
            jSONObject = null;
        }
    }

    public JSONObject b() {
        JSONObject jSONObject;
        File file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(Util.a), ".mc_imp");
        synchronized (b) {
            FileInputStream fileInputStream = null;
            if (!file.exists()) {
                return null;
            }
            try {
                FileInputStream fileInputStreamOpenFileInput = Util.a.openFileInput(".mc_imp");
                try {
                    byte[] bArrA = Util.a(fileInputStreamOpenFileInput);
                    com.umeng.mc.p.f.a(bArrA, Util.b.getBytes());
                    jSONObject = new JSONObject(new String(bArrA));
                } catch (Throwable unused) {
                    jSONObject = null;
                }
                try {
                    Map<String, String> map = a;
                    map.clear();
                    Util.a(jSONObject, map);
                    UPushHelper.safeClose(fileInputStreamOpenFileInput);
                } catch (Throwable unused2) {
                    fileInputStream = fileInputStreamOpenFileInput;
                    UPushHelper.safeClose(fileInputStream);
                    return jSONObject;
                }
            } catch (Throwable unused3) {
                jSONObject = null;
            }
            return jSONObject;
        }
    }

    private JSONObject f() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("db", Util.g);
            jSONObject.put("dm", Util.h);
            jSONObject.put("boa", Util.i);
            jSONObject.put("mant", Util.j);
            jSONObject.put("os", "Android");
            jSONObject.put("ov", Util.k);
            jSONObject.put("al", Util.l);
            jSONObject.put("lang", Util.f14195m);
            jSONObject.put("tz", Util.n);
            jSONObject.put("ct", Util.o);
            jSONObject.put("ak", Util.b);
            jSONObject.put("chn", Util.c);
            jSONObject.put("av", Util.e);
            if (!TextUtils.isEmpty(Util.f)) {
                jSONObject.put("pkg", Util.f);
            }
            if (!TextUtils.isEmpty(Util.p)) {
                jSONObject.put("disn", Util.p);
            }
            if (!TextUtils.isEmpty(Util.q)) {
                jSONObject.put("zta", Util.q);
            }
            jSONObject.put("sv", "9.5.1.douyin");
            jSONObject.put("cv", "9.5.1.douyin");
            jSONObject.put("sdt", "Android");
            jSONObject.put("hl", Util.z);
            if (Util.z == 0) {
                Util.z = 1;
            }
            jSONObject.put("ac", Util.r);
            jSONObject.put("ast", Util.s);
            jSONObject.put("network_type", Util.y);
        } catch (Throwable unused) {
        }
        return jSONObject;
    }

    private JSONObject g() {
        SharedPreferences sharedPreferencesC;
        JSONObject jSONObjectA = null;
        if (TextUtils.isEmpty(j.a().b(Util.a))) {
            return null;
        }
        try {
            jSONObjectA = o.a().a(false);
        } catch (Throwable unused) {
        }
        if (jSONObjectA == null) {
            return new JSONObject();
        }
        if (jSONObjectA.has("ss") && g.a()) {
            UPLog.f("MC", "[CoreImpl] 上报 session 数据.");
        }
        if (i() && (sharedPreferencesC = Util.c()) != null) {
            long jD = d();
            if (jD != 0) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("ts", jD);
                jSONObjectA.put("activate_msg", jSONObject);
                if (g.a()) {
                    UPLog.f("MC", "[CoreImpl] 上报 ACTIVATE_MSG 数据");
                }
                sharedPreferencesC.edit().putLong("ana_is_f", 0L).commit();
                return jSONObjectA;
            }
        }
        return jSONObjectA;
    }

    public void a(Object obj) {
        h();
        a(true);
    }

    public void a(byte[] bArr) {
        synchronized (b) {
            if (bArr != null) {
                if (bArr.length > 1) {
                    try {
                        Util.a(new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(Util.a), ".mc_imp"), bArr);
                    } catch (Throwable unused) {
                    }
                    com.umeng.mc.p.f.a(bArr, Util.b.getBytes());
                    try {
                        JSONObject jSONObject = new JSONObject(new String(bArr));
                        Map<String, String> map = a;
                        map.clear();
                        Util.a(jSONObject, map);
                    } catch (Exception unused2) {
                    }
                }
            }
        }
    }

    public void a(boolean z) {
        if (z && a(Util.a, b.A)) {
            if (g.a()) {
                UPLog.f("MC", "[CoreImpl] constructMessage()");
            }
            c();
        }
    }

    private boolean a(Context context, b bVar) {
        boolean zC = Util.c(context);
        int iA = Util.a(context);
        if (bVar == b.A) {
            if (zC) {
                if (iA > 10) {
                    h.a();
                } else {
                    return true;
                }
            }
            return false;
        }
        return true;
    }

    public String a(String str, String str2) {
        synchronized (b) {
            Map<String, String> map = a;
            if (map.containsKey(str)) {
                return map.get(str);
            }
            return str2;
        }
    }

    private int a(Context context, String str, byte[] bArr) {
        String str2;
        String strRelease;
        File file;
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context).getAbsolutePath());
            str2 = File.separator;
            sb.append(str2);
            sb.append(".mc_packet");
            strRelease = StringBuilderCache.release(sb);
            file = new File(strRelease);
        } catch (Throwable unused) {
        }
        if (!file.exists() && !file.mkdir()) {
            if (g.a()) {
                UPLog.f("MC", "[CoreImpl] Create packet Directory failed!!!");
            }
            return 1;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append(str2);
        sb2.append(str);
        File file2 = new File(StringBuilderCache.release(sb2));
        FileOutputStream fileOutputStream = null;
        try {
            FileOutputStream fileOutputStream2 = new FileOutputStream(file2);
            try {
                fileOutputStream2.write(bArr);
                fileOutputStream2.close();
                h.a();
                return 0;
            } catch (IOException unused2) {
                fileOutputStream = fileOutputStream2;
                try {
                    fileOutputStream.close();
                } catch (Throwable unused3) {
                }
                return 2;
            } catch (Throwable th) {
                try {
                    fileOutputStream2.close();
                    throw th;
                } catch (Throwable unused4) {
                    throw th;
                }
            }
        } catch (IOException unused5) {
            if (0 != 0) {
            }
            return 2;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x00e6 A[Catch: all -> 0x0122, TryCatch #3 {all -> 0x0122, blocks: (B:51:0x00d1, B:53:0x00e6, B:59:0x00ff, B:61:0x0105, B:62:0x010a, B:64:0x0110, B:65:0x0115, B:67:0x011b, B:54:0x00ec, B:56:0x00f0, B:57:0x00f7), top: B:89:0x00d1 }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00ec A[Catch: all -> 0x0122, TryCatch #3 {all -> 0x0122, blocks: (B:51:0x00d1, B:53:0x00e6, B:59:0x00ff, B:61:0x0105, B:62:0x010a, B:64:0x0110, B:65:0x0115, B:67:0x011b, B:54:0x00ec, B:56:0x00f0, B:57:0x00f7), top: B:89:0x00d1 }] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0110 A[Catch: all -> 0x0122, TryCatch #3 {all -> 0x0122, blocks: (B:51:0x00d1, B:53:0x00e6, B:59:0x00ff, B:61:0x0105, B:62:0x010a, B:64:0x0110, B:65:0x0115, B:67:0x011b, B:54:0x00ec, B:56:0x00f0, B:57:0x00f7), top: B:89:0x00d1 }] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x011b A[Catch: all -> 0x0122, TRY_LEAVE, TryCatch #3 {all -> 0x0122, blocks: (B:51:0x00d1, B:53:0x00e6, B:59:0x00ff, B:61:0x0105, B:62:0x010a, B:64:0x0110, B:65:0x0115, B:67:0x011b, B:54:0x00ec, B:56:0x00f0, B:57:0x00f7), top: B:89:0x00d1 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean a(org.json.JSONObject r12, java.lang.Object r13, com.umeng.mc.c.b r14) {
        /*
            Method dump skipped, instructions count: 369
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.umeng.mc.c.a(org.json.JSONObject, java.lang.Object, com.umeng.mc.c$b):boolean");
    }
}
