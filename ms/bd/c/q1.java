package ms.bd.c;

import android.text.TextUtils;
import android.view.Display;
import com.GlobalProxyLancet;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class q1 {
    public static q1 j;
    public long a;
    public long b;
    public long c;
    public int d = 1;
    public long e;
    public String f;
    public String g;
    public String h;
    public boolean i;

    public static Object a(Object obj, String str) {
        Field field;
        try {
            Method declaredMethod = Class.class.getDeclaredMethod((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "4bcd8b", new byte[]{34, 101, 4, 52, 2, 118, 59, 66, 32, 49, 33, 70, 25, 21, 11, 113}), String.class);
            if (declaredMethod == null || (field = (Field) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, obj.getClass(), new Object[]{str})) == null) {
                return null;
            }
            field.setAccessible(true);
            return field.get(obj);
        } catch (Throwable unused) {
            return null;
        }
    }

    public static String a(Display[] displayArr) {
        try {
            StringBuilder sb = new StringBuilder();
            for (Display display : displayArr) {
                StringBuilder sb2 = new StringBuilder();
                Object objA = a(display, (String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "fcc31b", new byte[]{122, 69, 25, 84, 30, 121, 100, 91, 27, 109, 113, 110}));
                sb2.append(a(objA, (String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "17ea2b", new byte[]{47, 34, 24, 16, 31, 69, 51, 21, 63, 48, 39, 48, 56, 20, 0, 112})));
                sb2.append((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "603705", new byte[]{107}));
                sb2.append(a(objA, (String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "b9d3a2", new byte[]{117, 55, 22, 64, 77})));
                sb2.append((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "28d2cb", new byte[]{111}));
                sb2.append(a(objA, (String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "56a283", new byte[]{42, 53, 31, 67})));
                sb2.append((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "b60917", new byte[]{63}));
                sb2.append(a(objA, (String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "6a8f9c", new byte[]{51, 122, 91, 23})));
                if (!sb.toString().contains(sb2.toString())) {
                    if (sb.length() > 0) {
                        sb.append((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "5cf92f", new byte[]{Byte.MAX_VALUE}));
                    }
                    sb.append((CharSequence) sb2);
                }
            }
            if (sb.length() > 0) {
                return sb.toString();
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public static q1 a() {
        if (j == null) {
            j = new q1();
        }
        return j;
    }

    public static String b(Display[] displayArr) {
        try {
            StringBuilder sb = new StringBuilder();
            for (Display display : displayArr) {
                Object objA = a(display, (String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "f6f58c", new byte[]{122, 27, 2, 79, 2, 102, 85, 22, 52, 110, 118, 51, 16, 111, 6, 121, 96}));
                if (objA != null && !sb.toString().contains(objA.toString())) {
                    sb.append(objA);
                    sb.append((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "21476b", new byte[]{120}));
                }
            }
            if (sb.length() > 0) {
                return sb.toString();
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public final void a(int i) {
        if (this.d != i) {
            this.e = System.currentTimeMillis() / 1000;
        }
        this.d = i;
    }

    public final void a(long j2) {
        this.a = j2;
        this.f = (String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "64fb25", new byte[]{38, 50, 17});
    }

    public final void a(String str) {
        this.h = str;
    }

    public final JSONObject b() throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "32be92", new byte[]{35, 36}), this.a);
            jSONObject.put((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "89ee8a", new byte[]{59, 47}), this.b);
            jSONObject.put((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "ac7b72", new byte[]{116, 108}), this.d);
            jSONObject.put((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "1c6282", new byte[]{36, 117}), this.e);
            jSONObject.put((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "1657f9", new byte[]{35, 53, 66}), this.i ? 1 : 0);
            jSONObject.put((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "953a25", new byte[]{37, 51}), this.f);
            if (!TextUtils.isEmpty(this.g)) {
                jSONObject.put((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "349689", new byte[]{50, 61}), this.g);
            }
            if (!TextUtils.isEmpty(this.h)) {
                jSONObject.put((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "60d782", new byte[]{35, 59}), this.h);
            }
            this.c = System.currentTimeMillis();
            jSONObject.put((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "f9b0cb", new byte[]{116, 47}), this.c / 1000);
            if (jSONObject.length() > 0) {
                return jSONObject;
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    public final void b(long j2) {
        this.b = j2;
        this.f = (String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "f809de", new byte[]{101, 63, 78, 66, 77, 119});
    }

    public final void b(String str) {
        this.g = str;
    }

    public final boolean c() {
        return this.a > 0 || this.b > 0 || this.e > 0;
    }

    public final void d() {
        this.i = true;
    }
}
