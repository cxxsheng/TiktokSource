package com.vivo.push.util;

import android.os.UserHandle;
import com.GlobalProxyLancet;
import java.lang.reflect.Method;

/* loaded from: classes3.dex */
public final class v {
    public static int a = -1;

    public static int a() throws NoSuchMethodException, SecurityException {
        int i = a;
        if (i != -1) {
            return i;
        }
        try {
            Method declaredMethod = UserHandle.class.getDeclaredMethod("myUserId", new Class[0]);
            declaredMethod.setAccessible(true);
            a = ((Integer) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, null, null)).intValue();
            t.d("MultiUserManager", "getMyUserId = " + a);
            return a;
        } catch (Exception e) {
            t.a("MultiUserManager", "getMyUserId error " + e.getMessage());
            return 0;
        }
    }
}
