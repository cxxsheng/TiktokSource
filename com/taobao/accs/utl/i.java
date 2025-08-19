package com.taobao.accs.utl;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import com.GlobalProxyLancet;

/* loaded from: classes3.dex */
public class i {
    public static int a = -1;

    public static boolean a(Context context) {
        if (context == null) {
            return false;
        }
        if (a == -1) {
            a = context.getApplicationInfo().targetSdkVersion;
        }
        if (a < 26 || Build.VERSION.SDK_INT < 26) {
            return false;
        }
        return true;
    }

    public static boolean a(Object obj, Object obj2) {
        if (obj != obj2) {
            if (obj != null && obj.equals(obj2)) {
                return true;
            }
            return false;
        }
        return true;
    }

    public static void a(Context context, Class<?> cls) {
        try {
            Context applicationContext = context.getApplicationContext();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_bindService(applicationContext, new Intent(applicationContext, cls), new j(), 1);
        } catch (Throwable unused) {
        }
    }
}
