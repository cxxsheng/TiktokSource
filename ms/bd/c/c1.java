package ms.bd.c;

import android.content.Context;
import com.GlobalProxyLancet;
import ms.bd.c.p;

/* loaded from: classes3.dex */
public final class c1 {
    public static volatile c1 b;
    public String a = null;

    public class a implements p.a {
        public a() {
        }

        @Override // ms.bd.c.p.a
        public final void a(String str) {
            c1.this.a = str;
        }
    }

    public c1(Context context) {
        try {
            new p(new a()).a(context);
        } catch (Throwable unused) {
            com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "b1dda6", new byte[]{124, 38, 20});
        }
    }

    public static c1 a(Context context) {
        if (b == null) {
            synchronized (c1.class) {
                if (b == null) {
                    b = new c1(context);
                }
            }
        }
        return b;
    }

    public static boolean a(Context context, String str) {
        try {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), str, 128) != null;
        } catch (Exception unused) {
            return false;
        }
    }

    public final String a() {
        return this.a;
    }
}
