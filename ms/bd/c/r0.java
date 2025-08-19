package ms.bd.c;

import ms.bd.c.u0;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public abstract class r0 extends u0.a {
    public static r0 c;

    public static class a {
        public long a;
        public String b;

        public final void a(String str) {
            this.b = str;
            this.a = System.currentTimeMillis();
        }

        public final void a(String str, int i) {
            r0 r0VarA = r0.a();
            if (r0VarA == null) {
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j = this.a;
            r0VarA.a(jCurrentTimeMillis - j, j, this.b, str, i);
        }

        public final void b(String str, int i) {
            r0 r0VarA = r0.a();
            if (r0VarA == null) {
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j = this.a;
            r0VarA.b(jCurrentTimeMillis - j, j, this.b, str, i);
        }
    }

    public static synchronized r0 a() {
        return c;
    }

    public static synchronized void a(u1 u1Var) {
        c = u1Var;
    }

    @Override // ms.bd.c.u0.a
    public final Object a(int i, int i2, long j, String str, Object obj) {
        if (i == 131073) {
            if (str == null || !a(str)) {
                return null;
            }
            return com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "86aa2c", new byte[]{6, 31});
        }
        if (i == 131074) {
            String[] strArr = (String[]) obj;
            if (str != null && strArr != null && strArr.length != 0) {
                a(str, new JSONObject(strArr[0]), new JSONObject(strArr[1]), new JSONObject(strArr[2]));
            }
        }
        return null;
    }

    public abstract void a(long j, long j2, String str, String str2, int i);

    public abstract void a(String str, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3);

    public abstract boolean a(String str);

    public abstract void b(long j, long j2, String str, String str2, int i);
}
