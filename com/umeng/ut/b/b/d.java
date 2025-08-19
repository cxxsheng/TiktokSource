package com.umeng.ut.b.b;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.umeng.mc.Util;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import java.util.Random;
import java.util.regex.Pattern;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: classes3.dex */
public class d {
    public static d b;
    public static Pattern d = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("[^0-9a-zA-Z=/+]+");
    public static final Object e = new Object();
    public Context a;
    public String c;
    public long f = -1;

    private boolean j() {
        try {
            return b("um_push_ut").getBoolean("v_r", true);
        } catch (Throwable unused) {
            return true;
        }
    }

    private String l() {
        try {
            return b("um_push_ut").getString("d_id", null);
        } catch (Throwable unused) {
            return null;
        }
    }

    public synchronized String a() {
        String str = this.c;
        if (str != null) {
            return str;
        }
        return f();
    }

    public boolean d() {
        try {
            return b("um_push_ut").getBoolean("t_f", false);
        } catch (Throwable unused) {
            return false;
        }
    }

    private String h() {
        try {
            SharedPreferences sharedPreferencesB = b("Agoo_AppStore");
            String string = sharedPreferencesB.getString("deviceId", null);
            if (string == null || string.length() <= 0) {
                return null;
            }
            return sharedPreferencesB.getString("utdid", null);
        } catch (Throwable unused) {
            return null;
        }
    }

    private void k() {
        try {
            b("um_push_ut").edit().remove("v_r").commit();
        } catch (Throwable unused) {
        }
    }

    public void e() {
        try {
            b("um_push_ut").edit().remove("t_id").remove("t_f").commit();
        } catch (Throwable unused) {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0021 A[PHI: r1
      0x0021: PHI (r1v1 long) = (r1v0 long), (r1v2 long) binds: [B:5:0x0018, B:7:0x001f] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private long i() {
        /*
            r5 = this;
            java.lang.String r0 = "um_push_ut"
            android.content.SharedPreferences r3 = r5.b(r0)     // Catch: java.lang.Throwable -> L12
            java.lang.String r2 = "v_i"
            r0 = 604800(0x93a80, double:2.98811E-318)
            long r3 = r3.getLong(r2, r0)     // Catch: java.lang.Throwable -> L12
            goto L14
        L12:
            r3 = 0
        L14:
            r1 = 600(0x258, double:2.964E-321)
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 < 0) goto L21
            r1 = 7776000(0x76a700, double:3.8418545E-317)
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 <= 0) goto L22
        L21:
            r3 = r1
        L22:
            r0 = 1000(0x3e8, double:4.94E-321)
            long r3 = r3 * r0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.umeng.ut.b.b.d.i():long");
    }

    public boolean b() {
        try {
            SharedPreferences sharedPreferencesB = b("um_push_ut");
            if (this.f == -1) {
                this.f = sharedPreferencesB.getLong("v_ts", 0L);
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (Math.abs(jCurrentTimeMillis - this.f) >= i()) {
                this.f = jCurrentTimeMillis;
                sharedPreferencesB.edit().putLong("v_ts", jCurrentTimeMillis).commit();
                return true;
            }
            return false;
        } catch (Throwable unused) {
            return false;
        }
    }

    public String c() {
        String string;
        try {
            string = b("um_push_ut").getString("t_id", null);
        } catch (Throwable unused) {
            string = null;
        }
        if (string == null || GeckoXAdapter.INVALID_BUCKET_ID.equals(string) || string.length() < 2 || string.length() > 128) {
            return null;
        }
        return string;
    }

    private synchronized String f() {
        boolean z;
        if (!j() && Util.isMainProcess(this.a)) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            String strL = l();
            this.c = strL;
            if (!com.umeng.ut.b.a.a.d.a(strL) && a(this.c)) {
                return this.c;
            }
            String strH = h();
            this.c = strH;
            if (!com.umeng.ut.b.a.a.d.a(strH) && a(this.c)) {
                a(this.c, false);
                return this.c;
            }
        }
        try {
            byte[] bArrG = g();
            if (bArrG != null) {
                String strA = com.umeng.ut.b.a.a.a.a(bArrG, 2);
                this.c = strA;
                a(strA, true);
                if (!z) {
                    k();
                }
                return this.c;
            }
        } catch (Exception e2) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
        return null;
    }

    private byte[] g() throws IOException {
        String strRelease;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        int iCurrentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        int iNextInt = new Random().nextInt();
        byte[] bArrA = com.umeng.ut.b.a.a.b.a(iCurrentTimeMillis);
        byte[] bArrA2 = com.umeng.ut.b.a.a.b.a(iNextInt);
        byteArrayOutputStream.write(bArrA, 0, 4);
        byteArrayOutputStream.write(bArrA2, 0, 4);
        byteArrayOutputStream.write(3);
        byteArrayOutputStream.write(0);
        try {
            strRelease = com.umeng.ut.b.a.a.c.a();
        } catch (Exception unused) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("");
            sb.append(new Random().nextInt());
            strRelease = StringBuilderCache.release(sb);
        }
        byteArrayOutputStream.write(com.umeng.ut.b.a.a.b.a(com.umeng.ut.b.a.a.d.b(strRelease)), 0, 4);
        byteArrayOutputStream.write(com.umeng.ut.b.a.a.b.a(com.umeng.ut.b.a.a.d.b(a(byteArrayOutputStream.toByteArray()))));
        return byteArrayOutputStream.toByteArray();
    }

    private SharedPreferences b(String str) {
        return KevaSpAopHook.getSharedPreferences(this.a, str, 0);
    }

    public d(Context context) {
        this.a = context.getApplicationContext();
        com.umeng.ut.a.a.a().a(this.a);
    }

    public static d a(Context context) {
        if (context != null && b == null) {
            synchronized (e) {
                if (b == null) {
                    b = new d(context);
                }
            }
        }
        return b;
    }

    public static String a(byte[] bArr) throws NoSuchAlgorithmException, InvalidKeyException {
        Mac mac = Mac.getInstance("HmacSHA1");
        mac.init(new SecretKeySpec(com.umeng.ut.a.c.b.a(new byte[]{69, 114, 116, -33, 125, -54, -31, 86, -11, 11, -78, -96, -17, -99, 64, 23, -95, -126, -82, -64, 113, 116, -16, -103, 49, -30, 9, -39, 33, -80, -68, -78, -117, 53, 30, -122, 64, -104, 74, -49, 106, 85, -38, -93}), mac.getAlgorithm()));
        return com.umeng.ut.b.a.a.a.a(mac.doFinal(bArr), 2);
    }

    private boolean a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (str.endsWith("\n")) {
            str = str.substring(0, str.length() - 1);
        }
        if (24 != str.length()) {
            return false;
        }
        return !d.matcher(str).find();
    }

    private void b(String str, boolean z) {
        try {
            b("um_push_ut").edit().putString("d_id", str).putBoolean("t_f", z).commit();
        } catch (Throwable unused) {
        }
    }

    private void a(String str, boolean z) {
        if (a(str)) {
            if (str.endsWith("\n")) {
                str = str.substring(0, str.length() - 1);
            }
            if (str.length() == 24) {
                b(str, z);
            }
        }
    }

    public void a(String str, long j) {
        boolean z;
        try {
            SharedPreferences.Editor editorEdit = b("um_push_ut").edit();
            if (j > 0) {
                editorEdit.putLong("v_i", j);
                editorEdit.putLong("v_ts", System.currentTimeMillis());
                z = true;
            } else {
                z = false;
            }
            if (str == null || GeckoXAdapter.INVALID_BUCKET_ID.equals(str) || str.length() < 2 || str.length() > 128) {
                if (!z) {
                    return;
                }
            } else {
                editorEdit.putString("t_id", str);
                editorEdit.putBoolean("v_r", false);
            }
            editorEdit.commit();
        } catch (Throwable unused) {
        }
    }
}
