package ms.bd.c;

import android.content.Context;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* loaded from: classes3.dex */
public final class o implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ Context a;
    public final /* synthetic */ p b;

    public o(p pVar, Context context) {
        this.b = pVar;
        this.a = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        String strA;
        while (!((Boolean) com.bytedance.mobsec.matrix.a.a(67108868, 0, 0L, null, null)).booleanValue()) {
            try {
                Thread.sleep(500L);
            } catch (Throwable unused) {
                return;
            }
        }
        if (((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "cfbd5d", new byte[]{83, 87, 36, 35})).equals(p.a(this.b).toUpperCase())) {
            new a(this.a).a(this.b.a);
            return;
        }
        this.b.getClass();
        if (!p.a() && !((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "f55e2f", new byte[]{95, 2, 103, 38, 40, 88})).equals(p.a(this.b).toUpperCase()) && !((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "f542f2", new byte[]{95, 30, 105, 105, 111, 4})).equals(p.a(this.b).toUpperCase())) {
            if (((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "956199", new byte[]{0, 24, 107, 106, 52})).equals(p.a(this.b).toUpperCase())) {
                new b0(this.a).a(this.b.a);
                return;
            }
            if (!((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "577a77", new byte[]{11, 5, 116, 58})).equals(p.a(this.b).toUpperCase()) && !((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "536fcf", new byte[]{22, 20, 100, 62, 113, 84})).equals(p.a(this.b).toUpperCase()) && !((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "5c96a9", new byte[]{11, 79, 111, 114, 114, 27, 5})).equals(p.a(this.b).toUpperCase())) {
                if (((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "be04b3", new byte[]{64, 70, 110, 115, 104, 10, 70})).equals(p.a(this.b).toUpperCase())) {
                    new o1(this.a).a(this.b.a);
                    return;
                }
                if (((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "2c86a7", new byte[]{15, 68, 101, 109, 104, 15})).equals(p.a(this.b).toUpperCase()) || ((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "f94729", new byte[]{90, 20, 115, 108, 33, 1, 87, 57})).equals(p.a(this.b).toUpperCase())) {
                    f0 f0Var = new f0(this.a);
                    f0Var.a(this.b.a);
                    return;
                }
                if (((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "2e4787", new byte[]{13, 82, 101, 106, 38})).equals(p.a(this.b).toUpperCase())) {
                    strA = new b1(this.a).a();
                } else if (((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "b3e74e", new byte[]{69, 24, 32, 108})).equals(p.a(this.b).toUpperCase())) {
                    strA = new d2(this.a).a();
                } else {
                    if (((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "48f724", new byte[]{8, 31, 60, 121, 56})).equals(p.a(this.b).toUpperCase())) {
                        new w0(this.a).a(this.b.a);
                        return;
                    }
                    this.b.getClass();
                    if (!p.b() && !((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "fefccb", new byte[]{79, 78, 52, 56, 113, 92})).equals(p.a(this.b).toUpperCase()) && !((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "f4324c", new byte[]{69, 19, 100, 107, 34})).equals(p.a(this.b).toUpperCase()) && !((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "5c8fde", new byte[]{6, 77, 106, 49, 112, 65, 30, 99, 91, 29})).equals(p.a(this.b).toUpperCase())) {
                        new l(this.a).a(this.b.a);
                        return;
                    }
                    strA = new e2(this.a).a();
                }
                if (strA != null && this.b.a != null) {
                    this.b.a.a(strA);
                    return;
                }
                return;
            }
            new d1(this.a).a(this.b.a);
            return;
        }
        new y(this.a).a(this.b.a);
    }
}
