package ms.bd.c;

import android.content.Context;
import android.util.DisplayMetrics;

/* loaded from: classes45.dex */
public final class r {
    public static int a;

    public static String a(Context context) {
        if (context != null) {
            try {
                new DisplayMetrics();
                a = context.getResources().getDisplayMetrics().densityDpi;
            } catch (Throwable unused) {
            }
        }
        return "" + a;
    }
}
