package com.loc;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import android.text.TextUtils;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.coremedia.iso.boxes.AuthorBox;
import com.loc.n;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.tt.miniapp.audio.background.BgAudioManagerClient;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public final class fu {
    public static volatile boolean i = false;
    public static boolean j = true;
    public static int k = 1000;
    public static int l = 200;

    /* renamed from: m, reason: collision with root package name */
    public static boolean f8260m = false;
    public static int n = 20;
    public static int o = 0;
    public static volatile int p = 0;
    public static boolean q = true;
    public static boolean r = false;
    public static int s = -1;

    /* renamed from: t, reason: collision with root package name */
    public static long f8261t;
    public static ArrayList<String> u = new ArrayList<>();
    public static ArrayList<String> v = new ArrayList<>();
    public static volatile boolean w = false;
    public static boolean x = true;
    public static long y = Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL;
    public static boolean z = false;
    public static double A = 0.618d;
    public static boolean B = true;
    public static int C = 80;
    public static int D = 5;
    public static long a = 3600000;
    public static boolean E = false;
    public static boolean F = true;
    public static boolean G = false;
    public static volatile long b = 0;
    public static boolean c = false;
    public static boolean H = true;
    public static long I = -1;

    /* renamed from: J, reason: collision with root package name */
    public static boolean f8258J = true;
    public static int K = 1;
    public static boolean L = false;
    public static int M = 5;
    public static boolean N = false;

    /* renamed from: O, reason: collision with root package name */
    public static String f8259O = "CMjAzLjEwNy4xLjEvMTU0MDgxL2Q";
    public static long P = 0;
    public static boolean d = false;
    public static boolean e = false;
    public static int f = 20480;
    public static int g = 10800000;
    public static boolean h = false;

    public static void a(final Context context) {
        if (i) {
            return;
        }
        i = true;
        n.a(context, fv.c(), fv.d(), new n.a() { // from class: com.loc.fu.1
            @Override // com.loc.n.a
            public final void a(n.b bVar) {
                fu.a(context, bVar);
            }
        });
    }

    public static void a(Context context, JSONObject jSONObject, SharedPreferences.Editor editor) {
        try {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("13S");
            if (jSONObjectOptJSONObject != null) {
                try {
                    long jOptInt = jSONObjectOptJSONObject.optInt("at", 123) * 60 * 1000;
                    a = jOptInt;
                    gc.a(editor, "13S_at", jOptInt);
                } catch (Throwable th) {
                    fv.a(th, "AuthUtil", "requestSdkAuthInterval");
                }
                e(jSONObjectOptJSONObject, editor);
                try {
                    boolean zA = n.a(jSONObjectOptJSONObject.optString("nla"), true);
                    F = zA;
                    gc.a(editor, "13S_nla", zA);
                } catch (Throwable unused) {
                }
                try {
                    boolean zA2 = n.a(jSONObjectOptJSONObject.optString("asw"), true);
                    H = zA2;
                    gc.a(editor, "asw", zA2);
                } catch (Throwable unused2) {
                }
                try {
                    JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("mlpl");
                    if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0 || context == null) {
                        G = false;
                        gc.a(editor, "13S_mlpl");
                    } else {
                        gc.a(editor, "13S_mlpl", y.b(jSONArrayOptJSONArray.toString()));
                        G = a(context, jSONArrayOptJSONArray);
                    }
                } catch (Throwable unused3) {
                }
            }
        } catch (Throwable th2) {
            fv.a(th2, "AuthUtil", "loadConfigAbleStatus");
        }
    }

    public static void a(n.b bVar, SharedPreferences.Editor editor) {
        try {
            n.b.a aVar = bVar.g;
            if (aVar != null) {
                boolean z2 = aVar.a;
                j = z2;
                gc.a(editor, BgAudioManagerClient.API_CALLBACK_EXCEPTION, z2);
                JSONObject jSONObject = aVar.c;
                if (jSONObject != null) {
                    k = jSONObject.optInt("fn", k);
                    int iOptInt = jSONObject.optInt("mpn", l);
                    l = iOptInt;
                    if (iOptInt > 500) {
                        l = LivePhotoEditExperiments.DEFAULT;
                    }
                    if (l < 30) {
                        l = 30;
                    }
                    f8260m = n.a(jSONObject.optString("igu"), false);
                    n = jSONObject.optInt("ms", n);
                    p = jSONObject.optInt("rot", 0);
                    o = jSONObject.optInt("pms", 0);
                }
                ca.a(k, f8260m, n, o);
                cc.a(f8260m, o);
                gc.a(editor, "fn", k);
                gc.a(editor, "mpn", l);
                gc.a(editor, "igu", f8260m);
                gc.a(editor, "ms", n);
                gc.a(editor, "rot", p);
                gc.a(editor, "pms", o);
            }
        } catch (Throwable th) {
            fv.a(th, "AuthUtil", "loadConfigDataUploadException");
        }
    }

    public static void a(JSONObject jSONObject, SharedPreferences.Editor editor) {
        try {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("11G");
            if (jSONObjectOptJSONObject != null) {
                boolean zA = n.a(jSONObjectOptJSONObject.optString("able"), true);
                x = zA;
                if (zA) {
                    y = jSONObjectOptJSONObject.optInt("c", 300) * 1000;
                }
                z = n.a(jSONObjectOptJSONObject.optString("fa"), false);
                A = Math.min(1.0d, Math.max(0.2d, jSONObjectOptJSONObject.optDouble("ms", 0.618d)));
                gc.a(editor, "ca", x);
                gc.a(editor, "ct", y);
                gc.a(editor, "11G_fa", z);
                gc.a(editor, "11G_ms", String.valueOf(A));
            }
        } catch (Throwable th) {
            fv.a(th, "AuthUtil", "loadConfigDataCacheAble");
        }
    }

    public static boolean a() {
        return j;
    }

    public static boolean a(long j2) {
        if (!x) {
            return false;
        }
        long jA = gd.a() - j2;
        long j3 = y;
        return j3 < 0 || jA < j3;
    }

    public static boolean a(Context context, n.b bVar) {
        try {
            SharedPreferences.Editor editorA = gc.a(context, "pref");
            try {
                a(bVar, editorA);
                c(context);
                JSONObject jSONObject = bVar.f;
                if (jSONObject == null) {
                    if (editorA != null) {
                        try {
                            gc.a(editorA);
                        } catch (Throwable unused) {
                        }
                    }
                    return true;
                }
                a(context, jSONObject, editorA);
                a(jSONObject, editorA);
                d(jSONObject, editorA);
                f(jSONObject, editorA);
                h(jSONObject, editorA);
                g(jSONObject, editorA);
                i(jSONObject, editorA);
                b(jSONObject, editorA);
                c(jSONObject, editorA);
                if (editorA != null) {
                    try {
                        gc.a(editorA);
                    } catch (Throwable unused2) {
                    }
                }
                return true;
            } catch (Throwable unused3) {
                if (editorA == null) {
                    return false;
                }
                gc.a(editorA);
                return false;
            }
        } catch (Throwable unused4) {
            return false;
        }
    }

    public static boolean a(Context context, JSONArray jSONArray) {
        if (jSONArray != null) {
            try {
                if (jSONArray.length() > 0 && context != null) {
                    for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                        if (gd.b(context, JSONArrayProtectorUtils.getString(jSONArray, i2))) {
                            return true;
                        }
                    }
                }
            } catch (Throwable unused) {
            }
        }
        return false;
    }

    public static int b() {
        return l;
    }

    public static void b(Context context) {
        if (w) {
            return;
        }
        w = true;
        try {
            j = gc.a(context, "pref", BgAudioManagerClient.API_CALLBACK_EXCEPTION, j);
            c(context);
        } catch (Throwable th) {
            fv.a(th, "AuthUtil", "loadLastAbleState p1");
        }
        try {
            k = gc.a(context, "pref", "fn", k);
            l = gc.a(context, "pref", "mpn", l);
            f8260m = gc.a(context, "pref", "igu", f8260m);
            n = gc.a(context, "pref", "ms", n);
            p = gc.a(context, "pref", "rot", 0);
            int iA = gc.a(context, "pref", "pms", 0);
            o = iA;
            ca.a(k, f8260m, n, iA);
            cc.a(f8260m, o);
        } catch (Throwable th2) {
            fv.a(th2, "AuthUtil", "loadLastAbleState p2");
        }
        try {
            x = gc.a(context, "pref", "ca", x);
            y = gc.a(context, "pref", "ct", y);
            z = gc.a(context, "pref", "11G_fa", z);
            double dDoubleValue = Double.valueOf(gc.a(context, "pref", "11G_ms", String.valueOf(A))).doubleValue();
            A = dDoubleValue;
            A = Math.max(0.2d, dDoubleValue);
        } catch (Throwable th3) {
            fv.a(th3, "AuthUtil", "loadLastAbleState p3");
        }
        try {
            c = gc.a(context, "pref", "fr", c);
        } catch (Throwable th4) {
            fv.a(th4, "AuthUtil", "loadLastAbleState p4");
        }
        try {
            H = gc.a(context, "pref", "asw", H);
        } catch (Throwable th5) {
            fv.a(th5, "AuthUtil", "loadLastAbleState p5");
        }
        try {
            I = gc.a(context, "pref", "awsi", I);
        } catch (Throwable th6) {
            fv.a(th6, "AuthUtil", "loadLastAbleState p6");
        }
        try {
            f8258J = gc.a(context, "pref", "15ua", f8258J);
            K = gc.a(context, "pref", "15un", K);
            P = gc.a(context, "pref", "15ust", P);
        } catch (Throwable th7) {
            fv.a(th7, "AuthUtil", "loadLastAbleState p7");
        }
        try {
            L = gc.a(context, "pref", "ok9", L);
            M = gc.a(context, "pref", "ok10", M);
            f8259O = gc.a(context, "pref", "ok11", f8259O);
        } catch (Throwable th8) {
            fv.a(th8, "AuthUtil", "loadLastAbleState p8");
        }
        try {
            d = gc.a(context, "pref", "17ya", false);
            e = gc.a(context, "pref", "17ym", false);
            g = gc.a(context, "pref", "17yi", 2) * 60 * 60 * 1000;
            f = gc.a(context, "pref", "17yx", 100) * 1024;
        } catch (Throwable th9) {
            fv.a(th9, "AuthUtil", "loadLastAbleState p9");
        }
        try {
            b = gd.b();
            a = gc.a(context, "pref", "13S_at", a);
            F = gc.a(context, "pref", "13S_nla", F);
            B = gc.a(context, "pref", "13J_able", B);
            C = gc.a(context, "pref", "13J_c", C);
            D = gc.a(context, "pref", "13J_t", D);
        } catch (Throwable th10) {
            fv.a(th10, "AuthUtil", "loadLastAbleState p10");
        }
        n.b(context);
        try {
            String strA = gc.a(context, "pref", "13S_mlpl", (String) null);
            if (!TextUtils.isEmpty(strA)) {
                G = a(context, new JSONArray(y.c(strA)));
            }
        } catch (Throwable th11) {
            fv.a(th11, "AuthUtil", "loadLastAbleState p11");
        }
        try {
            boolean zA = gc.a(context, "pref", "197a", false);
            String strA2 = gc.a(context, "pref", "197dv", "");
            String strA3 = gc.a(context, "pref", "197tv", "");
            if (zA && fv.a.equals(strA2)) {
                for (String str : fv.b) {
                    if (str.equals(strA3)) {
                        fv.a = strA3;
                    }
                }
            }
        } catch (Throwable th12) {
            fv.a(th12, "AuthUtil", "loadLastAbleState p12");
        }
        try {
            h = gc.a(context, "pref", "1A6", h);
        } catch (Throwable th13) {
            fv.a(th13, "AuthUtil", "loadSdkEnableConfig p13");
        }
    }

    public static void b(JSONObject jSONObject, SharedPreferences.Editor editor) {
        if (jSONObject == null) {
            return;
        }
        try {
            JSONObject jSONObject2 = JSONObjectProtectorUtils.getJSONObject(jSONObject, "197");
            if (jSONObject2 != null) {
                boolean zA = n.a(jSONObject2.optString("able"), false);
                gc.a(editor, "197a", zA);
                if (zA) {
                    gc.a(editor, "197dv", jSONObject2.optString("sv", ""));
                    gc.a(editor, "197tv", jSONObject2.optString("tv", ""));
                } else {
                    gc.a(editor, "197dv", "");
                    gc.a(editor, "197tv", "");
                }
            }
        } catch (Throwable unused) {
        }
    }

    public static int c() {
        if (p < 0) {
            p = 0;
        }
        return p;
    }

    public static void c(Context context) {
        try {
            x xVarC = fv.c();
            xVarC.a(j);
            aw.a(context, xVarC);
        } catch (Throwable unused) {
        }
    }

    public static void c(JSONObject jSONObject, SharedPreferences.Editor editor) {
        if (jSONObject == null) {
            return;
        }
        try {
            JSONObject jSONObject2 = JSONObjectProtectorUtils.getJSONObject(jSONObject, "1A6");
            if (jSONObject2 != null) {
                boolean zA = n.a(jSONObject2.optString("ic"), false);
                gc.a(editor, "1A6", zA);
                h = zA;
            }
        } catch (Throwable unused) {
        }
    }

    public static long d() {
        return y;
    }

    public static void d(JSONObject jSONObject, SharedPreferences.Editor editor) {
        try {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("13J");
            if (jSONObjectOptJSONObject != null) {
                boolean zA = n.a(jSONObjectOptJSONObject.optString("able"), true);
                B = zA;
                if (zA) {
                    C = jSONObjectOptJSONObject.optInt("c", C);
                    D = jSONObjectOptJSONObject.optInt("t", D);
                }
                gc.a(editor, "13J_able", B);
                gc.a(editor, "13J_c", C);
                gc.a(editor, "13J_t", D);
            }
        } catch (Throwable th) {
            fv.a(th, "AuthUtil", "loadConfigDataGpsGeoAble");
        }
    }

    public static void e(JSONObject jSONObject, SharedPreferences.Editor editor) {
        if (jSONObject == null) {
            return;
        }
        try {
            boolean zA = n.a(jSONObject.optString("re"), false);
            c = zA;
            gc.a(editor, "fr", zA);
        } catch (Throwable th) {
            fv.a(th, "AuthUtil", "checkReLocationAble");
        }
    }

    public static boolean e() {
        return x;
    }

    public static void f(JSONObject jSONObject, SharedPreferences.Editor editor) {
        JSONArray jSONArrayOptJSONArray;
        try {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("15O");
            if (jSONObjectOptJSONObject != null) {
                if (n.a(jSONObjectOptJSONObject.optString("able"), false) && ((jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("fl")) == null || jSONArrayOptJSONArray.length() <= 0 || jSONArrayOptJSONArray.toString().contains(Build.MANUFACTURER))) {
                    I = jSONObjectOptJSONObject.optInt("iv", 30) * 1000;
                } else {
                    I = -1L;
                }
                gc.a(editor, "awsi", I);
            }
        } catch (Throwable unused) {
        }
    }

    public static boolean f() {
        return z;
    }

    public static double g() {
        return A;
    }

    public static void g(JSONObject jSONObject, SharedPreferences.Editor editor) {
        if (jSONObject == null) {
            return;
        }
        try {
            JSONObject jSONObject2 = JSONObjectProtectorUtils.getJSONObject(jSONObject, "17Y");
            if (jSONObject2 != null) {
                boolean zA = n.a(jSONObject2.optString("able"), false);
                d = zA;
                gc.a(editor, "17ya", zA);
                boolean zA2 = n.a(jSONObject2.optString("mup"), false);
                e = zA2;
                gc.a(editor, "17ym", zA2);
                int iOptInt = jSONObject2.optInt("max", 20);
                if (iOptInt > 0) {
                    gc.a(editor, "17yx", iOptInt);
                    f = iOptInt * 1024;
                }
                int iOptInt2 = jSONObject2.optInt("inv", 3);
                if (iOptInt2 > 0) {
                    gc.a(editor, "17yi", iOptInt2);
                    g = iOptInt2 * 60 * 60 * 1000;
                }
            }
        } catch (Throwable unused) {
        }
    }

    public static void h(JSONObject jSONObject, SharedPreferences.Editor editor) {
        try {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("15U");
            if (jSONObjectOptJSONObject != null) {
                boolean zA = n.a(jSONObjectOptJSONObject.optString("able"), true);
                int iOptInt = jSONObjectOptJSONObject.optInt("yn", K);
                P = jSONObjectOptJSONObject.optLong("sysTime", P);
                gc.a(editor, "15ua", zA);
                gc.a(editor, "15un", iOptInt);
                gc.a(editor, "15ust", P);
            }
        } catch (Throwable unused) {
        }
    }

    public static boolean h() {
        return B;
    }

    public static int i() {
        return C;
    }

    public static void i(JSONObject jSONObject, SharedPreferences.Editor editor) {
        int i2;
        if (jSONObject == null) {
            return;
        }
        try {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("17J");
            if (jSONObjectOptJSONObject != null) {
                boolean zA = n.a(jSONObjectOptJSONObject.optString("able"), false);
                L = zA;
                gc.a(editor, "ok9", zA);
                if (zA) {
                    String strOptString = jSONObjectOptJSONObject.optString(AuthorBox.TYPE);
                    String strOptString2 = jSONObjectOptJSONObject.optString("ht");
                    f8259O = strOptString2;
                    gc.a(editor, "ok11", strOptString2);
                    n.a(strOptString, false);
                    N = n.a(jSONObjectOptJSONObject.optString("nr"), false);
                    String strOptString3 = jSONObjectOptJSONObject.optString("tm");
                    if (TextUtils.isEmpty(strOptString3) || (i2 = Integer.parseInt(strOptString3)) <= 0 || i2 >= 20) {
                        return;
                    }
                    M = i2;
                    gc.a(editor, "ok10", i2);
                }
            }
        } catch (Throwable unused) {
        }
    }

    public static int j() {
        return D;
    }

    public static boolean k() {
        return F;
    }

    public static boolean l() {
        return G;
    }

    public static boolean m() {
        return c;
    }

    public static boolean n() {
        return H;
    }

    public static long o() {
        return I;
    }

    public static boolean p() {
        return N;
    }

    public static boolean q() {
        return L;
    }

    public static String r() {
        return y.c(f8259O);
    }

    public static boolean s() {
        return f8258J && K > 0;
    }

    public static int t() {
        return K;
    }

    public static long u() {
        return P;
    }
}
