package ms.bd.c;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;

/* loaded from: classes3.dex */
public final class l0 {
    public static volatile i0 a;
    public static boolean b;

    public static String a(Intent intent) {
        Bundle bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra = GlobalProxyLancet.com_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra(intent, (String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "34c5f2", new byte[]{46, 63, 6, 68, 102, 49, 53, 6}));
        if (bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra == null) {
            return null;
        }
        CharSequence charSequence = bundleCom_bytedance_sysoptimizer_BadParcelableLancet_getBundleExtra.getCharSequence((String) com.bytedance.mobsec.matrix.a.a(16777217, 0, 0L, "da9c46", new byte[]{116, 115, 90, 62, 47}));
        if (TextUtils.isEmpty(charSequence)) {
            return null;
        }
        return charSequence.toString();
    }

    public static void a() {
        if (a == null || !b) {
            return;
        }
        a.c();
        b = false;
    }

    public static String b() {
        return a != null ? a.a() : "";
    }

    public static synchronized void b(Context context, Intent intent) {
        a(context, intent);
        if (!b) {
            a.b();
            b = true;
        }
    }

    public static void a(Context context, Intent intent) {
        if (a == null) {
            synchronized (i0.class) {
                if (a == null) {
                    a = new i0(new k0(context), a(intent));
                }
            }
        }
    }
}
